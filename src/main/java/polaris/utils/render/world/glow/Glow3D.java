package polaris.utils.render.world.glow;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class Glow3D {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private static final int UNIFORM_SIZE = 128;
    private static final int MAX_GLOWS = 512;
    private static final int VERTEX_SIZE = 24;
    private static final int GLOW_STRIDE = 9;
    private static final float[] QUAD_UVS = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f};
    private static final float[] glows = new float[4608];
    private static int glowCount;
    private static RenderPipeline pipeline;
    private static RenderPipeline pipelineNoDepth;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer vertexBuffer;
    private static final Matrix4f projectionMatrix;
    private static final Matrix4f viewMatrix;
    private static final Matrix4f combinedMatrix;
    private static final Matrix4f viewInvMatrix;
    private static boolean ignoreDepth;

    private Glow3D() {
    }

    public static void init() {
        if (pipeline != null) {
            return;
        }
        VertexFormat format = VertexFormat.builder().add("inPosition", VertexFormatElement.POSITION).add("inColor", VertexFormatElement.COLOR).add("inUV", VertexFormatElement.UV).build();
        pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(Identifier.of((String)"cataclysm", (String)"pipeline/world/glow3d")).withVertexShader(Identifier.of((String)"cataclysm", (String)"world/glow3d/glow3d")).withFragmentShader(Identifier.of((String)"cataclysm", (String)"world/glow3d/glow3d")).withVertexFormat(format, VertexFormat.DrawMode.TRIANGLES).withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        pipelineNoDepth = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(Identifier.of((String)"cataclysm", (String)"pipeline/world/glow3d_nodepth")).withVertexShader(Identifier.of((String)"cataclysm", (String)"world/glow3d/glow3d")).withFragmentShader(Identifier.of((String)"cataclysm", (String)"world/glow3d/glow3d")).withVertexFormat(format, VertexFormat.DrawMode.TRIANGLES).withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "Glow3D Uniforms", 136, 128L);
        vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "Glow3D Vertices", 40, 73728L);
    }

    public static void setMatrices(Matrix4f projection, Matrix4f view) {
        projectionMatrix.set((Matrix4fc)projection);
        viewMatrix.set((Matrix4fc)view);
    }

    public static Vec3d getCameraPos() {
        Camera camera = Glow3D.MC.gameRenderer.getCamera();
        return camera.getCameraPos();
    }

    public static void begin() {
        Glow3D.begin(false);
    }

    public static void begin(boolean ignore) {
        if (pipeline == null) {
            Glow3D.init();
        }
        glowCount = 0;
        ignoreDepth = ignore;
    }

    public static void glow(double x, double y, double z, float size, int color, float alpha) {
        Glow3D.glow(x, y, z, size, color, alpha, 1.0f);
    }

    public static void glow(double x, double y, double z, float size, int color, float alpha, float intensity) {
        if (glowCount >= 512) {
            return;
        }
        Vec3d cam = Glow3D.getCameraPos();
        float rx = (float)(x - cam.x);
        float ry = (float)(y - cam.y);
        float rz = (float)(z - cam.z);
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        Glow3D.putGlow(rx, ry, rz, size, r, g, b, alpha * intensity, 0.0f);
    }

    public static void core(double x, double y, double z, float size, int color, float alpha) {
        if (glowCount >= 512) {
            return;
        }
        Vec3d cam = Glow3D.getCameraPos();
        float rx = (float)(x - cam.x);
        float ry = (float)(y - cam.y);
        float rz = (float)(z - cam.z);
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        Glow3D.putGlow(rx, ry, rz, size * 1.8f, r, g, b, alpha, 1.0f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void end() {
        Framebuffer framebuffer;
        CommandEncoder encoder;
        int count;
        ByteBuffer vertexData;
        ByteBuffer uniformData;
        block15: {
            if (pipeline == null || uniformBuffer == null || vertexBuffer == null || glowCount == 0) {
                return;
            }
            Matrix4f combined = combinedMatrix.set((Matrix4fc)projectionMatrix).mul((Matrix4fc)viewMatrix);
            Matrix4f viewInv = viewInvMatrix.set((Matrix4fc)viewMatrix).invert();
            float rightX = viewInv.m00();
            float rightY = viewInv.m01();
            float rightZ = viewInv.m02();
            float upX = viewInv.m10();
            float upY = viewInv.m11();
            float upZ = viewInv.m12();
            uniformData = MemoryUtil.memAlloc((int)128);
            vertexData = null;
            try {
                Glow3D.putMatrix(uniformData, combined);
                uniformData.flip();
                count = Math.min(glowCount, 512);
                vertexData = MemoryUtil.memAlloc((int)(count * 6 * 24));
                for (int i = 0; i < count; ++i) {
                    int offset = i * 9;
                    float cx = glows[offset];
                    float cy = glows[offset + 1];
                    float cz = glows[offset + 2];
                    float size = glows[offset + 3];
                    float r = glows[offset + 4];
                    float g = glows[offset + 5];
                    float b = glows[offset + 6];
                    float a = glows[offset + 7];
                    float isCore = glows[offset + 8];
                    float alphaWithCore = isCore > 0.5f ? Math.min(1.0f, a * 1.5f) : a;
                    for (int v = 0; v < 6; ++v) {
                        int uvOffset = v * 2;
                        float u = QUAD_UVS[uvOffset];
                        float vv = QUAD_UVS[uvOffset + 1];
                        vertexData.putFloat(cx + (rightX * u + upX * vv) * size);
                        vertexData.putFloat(cy + (rightY * u + upY * vv) * size);
                        vertexData.putFloat(cz + (rightZ * u + upZ * vv) * size);
                        vertexData.put((byte)(r * 255.0f)).put((byte)(g * 255.0f)).put((byte)(b * 255.0f)).put((byte)(alphaWithCore * 255.0f));
                        vertexData.putFloat(u).putFloat(vv);
                    }
                }
                vertexData.flip();
                encoder = RenderSystem.getDevice().createCommandEncoder();
                encoder.writeToBuffer(uniformBuffer.slice(), uniformData);
                encoder.writeToBuffer(vertexBuffer.slice(), vertexData);
                framebuffer = MC.getFramebuffer();
                if (framebuffer != null && framebuffer.getColorAttachmentView() != null && framebuffer.getDepthAttachmentView() != null) break block15;
            }
            catch (Throwable throwable) {
                MemoryUtil.memFree((Buffer)uniformData);
                if (vertexData != null) {
                    MemoryUtil.memFree(vertexData);
                }
                glowCount = 0;
                throw throwable;
            }
            MemoryUtil.memFree((Buffer)uniformData);
            if (vertexData != null) {
                MemoryUtil.memFree((Buffer)vertexData);
            }
            glowCount = 0;
            return;
        }
        try (RenderPass pass = encoder.createRenderPass(() -> "Glow3D", framebuffer.getColorAttachmentView(), OptionalInt.empty(), framebuffer.getDepthAttachmentView(), OptionalDouble.empty());){
            pass.setPipeline(ignoreDepth ? pipelineNoDepth : pipeline);
            pass.setUniform("Uniforms", uniformBuffer);
            pass.setVertexBuffer(0, vertexBuffer);
            pass.draw(0, count * 6);
        }
        MemoryUtil.memFree((Buffer)uniformData);
        if (vertexData != null) {
            MemoryUtil.memFree((Buffer)vertexData);
        }
        glowCount = 0;
    }

    private static void putGlow(float x, float y, float z, float size, float r, float g, float b, float alpha, float core) {
        int offset = glowCount++ * 9;
        Glow3D.glows[offset] = x;
        Glow3D.glows[offset + 1] = y;
        Glow3D.glows[offset + 2] = z;
        Glow3D.glows[offset + 3] = size;
        Glow3D.glows[offset + 4] = r;
        Glow3D.glows[offset + 5] = g;
        Glow3D.glows[offset + 6] = b;
        Glow3D.glows[offset + 7] = alpha;
        Glow3D.glows[offset + 8] = core;
    }

    private static void putMatrix(ByteBuffer buffer, Matrix4f matrix) {
        buffer.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        buffer.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        buffer.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        buffer.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
    }

    public static void shutdown() {
        if (uniformBuffer != null) {
            uniformBuffer.close();
            uniformBuffer = null;
        }
        if (vertexBuffer != null) {
            vertexBuffer.close();
            vertexBuffer = null;
        }
        pipeline = null;
    }

    static {
        projectionMatrix = new Matrix4f();
        viewMatrix = new Matrix4f();
        combinedMatrix = new Matrix4f();
        viewInvMatrix = new Matrix4f();
    }
}

