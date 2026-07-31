package polaris.utils.render.world.blockoutline;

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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class BlockOutline3D {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static final int UNIFORM_SIZE = 128;
    private static final int OUTLINE_DATA_SIZE = 32;
    private static final int MAX_VERTICES = 8192;
    private static final int VERTEX_SIZE = 24;
    private static final int VERTEX_STRIDE = 5;
    private static final float[] vertices = new float[40960];
    private static int vertexCount;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer outlineDataBuffer;
    private static GpuBuffer vertexBuffer;
    private static final Matrix4f projectionMatrix;
    private static final Matrix4f viewMatrix;
    private static final Matrix4f combinedMatrix;
    private static final Matrix4f identityMatrix;
    private static double animationTime;
    private static long lastNanos;
    private static boolean disabledAfterError;

    private BlockOutline3D() {
    }

    public static void init() {
        if (pipeline != null) {
            return;
        }
        try {
            VertexFormat format = VertexFormat.builder().add("inPosition", VertexFormatElement.POSITION).add("inColor", VertexFormatElement.COLOR).add("inUV", VertexFormatElement.UV).build();
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(Identifier.of((String)"cataclysm", (String)"pipeline/world/blockoutline")).withVertexShader(Identifier.of((String)"cataclysm", (String)"world/shared/particle_billboard")).withFragmentShader(Identifier.of((String)"cataclysm", (String)"world/blockoutline/blockoutline")).withVertexFormat(format, VertexFormat.DrawMode.TRIANGLES).withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withUniform("OutlineData", UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Uniforms", 136, 128L);
            outlineDataBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Data", 136, 32L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Vertices", 40, 196608L);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            disabledAfterError = true;
        }
    }

    public static void setMatrices(Matrix4f projection, Matrix4f view) {
        projectionMatrix.set((Matrix4fc)projection);
        viewMatrix.set((Matrix4fc)view);
    }

    public static void begin() {
        if (disabledAfterError) {
            return;
        }
        if (pipeline == null) {
            BlockOutline3D.init();
        }
        vertexCount = 0;
    }

    public static void box(Box box) {
        float x1 = (float)box.minX;
        float y1 = (float)box.minY;
        float z1 = (float)box.minZ;
        float x2 = (float)box.maxX;
        float y2 = (float)box.maxY;
        float z2 = (float)box.maxZ;
        Vec3d cam = BlockOutline3D.mc.gameRenderer.getCamera().getCameraPos();
        float rx1 = (float)((double)x1 - cam.x);
        float ry1 = (float)((double)y1 - cam.y);
        float rz1 = (float)((double)z1 - cam.z);
        float rx2 = (float)((double)x2 - cam.x);
        float ry2 = (float)((double)y2 - cam.y);
        float rz2 = (float)((double)z2 - cam.z);
        BlockOutline3D.quad(rx1, ry1, rz1, rx2, ry1, rz1, rx2, ry1, rz2, rx1, ry1, rz2);
        BlockOutline3D.quad(rx1, ry2, rz1, rx1, ry2, rz2, rx2, ry2, rz2, rx2, ry2, rz1);
        BlockOutline3D.quad(rx1, ry1, rz1, rx1, ry2, rz1, rx2, ry2, rz1, rx2, ry1, rz1);
        BlockOutline3D.quad(rx1, ry1, rz2, rx2, ry1, rz2, rx2, ry2, rz2, rx1, ry2, rz2);
        BlockOutline3D.quad(rx1, ry1, rz1, rx1, ry1, rz2, rx1, ry2, rz2, rx1, ry2, rz1);
        BlockOutline3D.quad(rx2, ry1, rz1, rx2, ry2, rz1, rx2, ry2, rz2, rx2, ry1, rz2);
    }

    private static void quad(float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
        BlockOutline3D.addVertex(x1, y1, z1, 0.0f, 0.0f);
        BlockOutline3D.addVertex(x2, y2, z2, 1.0f, 0.0f);
        BlockOutline3D.addVertex(x3, y3, z3, 1.0f, 1.0f);
        BlockOutline3D.addVertex(x1, y1, z1, 0.0f, 0.0f);
        BlockOutline3D.addVertex(x3, y3, z3, 1.0f, 1.0f);
        BlockOutline3D.addVertex(x4, y4, z4, 0.0f, 1.0f);
    }

    private static void addVertex(float x, float y, float z, float u, float v) {
        if (!(vertexCount < 8192 && Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(z))) {
            return;
        }
        int offset = vertexCount++ * 5;
        BlockOutline3D.vertices[offset] = x;
        BlockOutline3D.vertices[offset + 1] = y;
        BlockOutline3D.vertices[offset + 2] = z;
        BlockOutline3D.vertices[offset + 3] = u;
        BlockOutline3D.vertices[offset + 4] = v;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void end(float opacity, float speed, int tintColor, float tintAmount) {
        if (disabledAfterError) {
            return;
        }
        if (pipeline == null || vertexCount == 0 || uniformBuffer == null || outlineDataBuffer == null || vertexBuffer == null) {
            vertexCount = 0;
            return;
        }
        long now = System.nanoTime();
        if (lastNanos != 0L) {
            double delta = (double)(now - lastNanos) / 1.0E9;
            animationTime += Math.clamp(delta, 0.0, 0.1) * (double)Math.max(speed, 0.0f);
        }
        lastNanos = now;
        int count = Math.min(vertexCount, 8192);
        Matrix4f combined = combinedMatrix.set((Matrix4fc)projectionMatrix).mul((Matrix4fc)viewMatrix);
        if (!BlockOutline3D.isFiniteMatrix(combined)) {
            vertexCount = 0;
            return;
        }
        ByteBuffer uniformData = MemoryUtil.memAlloc((int)128);
        BlockOutline3D.putMatrix(uniformData, combined);
        BlockOutline3D.putMatrix(uniformData, identityMatrix);
        uniformData.flip();
        Framebuffer framebuffer = mc.getFramebuffer();
        float resW = framebuffer != null ? (float)framebuffer.textureWidth : 1920.0f;
        float resH = framebuffer != null ? (float)framebuffer.textureHeight : 1080.0f;
        ByteBuffer outlineData = MemoryUtil.memAlloc((int)32);
        outlineData.putFloat(resW).putFloat(resH).putFloat((float)animationTime).putFloat(Math.clamp(opacity, 0.0f, 1.0f));
        float tr = (float)(tintColor >> 16 & 0xFF) / 255.0f;
        float tg = (float)(tintColor >> 8 & 0xFF) / 255.0f;
        float tb = (float)(tintColor & 0xFF) / 255.0f;
        outlineData.putFloat(tr).putFloat(tg).putFloat(tb).putFloat(Math.clamp(tintAmount, 0.0f, 1.0f));
        outlineData.flip();
        ByteBuffer vertexData = MemoryUtil.memAlloc((int)(count * 24));
        for (int i = 0; i < count; ++i) {
            int offset = i * 5;
            vertexData.putFloat(vertices[offset]).putFloat(vertices[offset + 1]).putFloat(vertices[offset + 2]);
            vertexData.putInt(-1);
            vertexData.putFloat(vertices[offset + 3]).putFloat(vertices[offset + 4]);
        }
        vertexData.flip();
        try {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(), uniformData);
            encoder.writeToBuffer(outlineDataBuffer.slice(), outlineData);
            encoder.writeToBuffer(vertexBuffer.slice(), vertexData);
            if (framebuffer == null || framebuffer.getColorAttachmentView() == null || framebuffer.getDepthAttachmentView() == null) {
                vertexCount = 0;
                return;
            }
            try (RenderPass pass = encoder.createRenderPass(() -> "BlockOutline3D", framebuffer.getColorAttachmentView(), OptionalInt.empty(), framebuffer.getDepthAttachmentView(), OptionalDouble.empty());){
                pass.setPipeline(pipeline);
                pass.setUniform("Uniforms", uniformBuffer);
                pass.setUniform("OutlineData", outlineDataBuffer);
                pass.setVertexBuffer(0, vertexBuffer);
                pass.draw(0, count);
            }
        }
        catch (Throwable throwable) {
            disabledAfterError = true;
        }
        finally {
            MemoryUtil.memFree((Buffer)uniformData);
            MemoryUtil.memFree((Buffer)outlineData);
            MemoryUtil.memFree((Buffer)vertexData);
        }
        vertexCount = 0;
    }

    private static boolean isFiniteMatrix(Matrix4f m) {
        return Float.isFinite(m.m00()) && Float.isFinite(m.m01()) && Float.isFinite(m.m02()) && Float.isFinite(m.m03()) && Float.isFinite(m.m10()) && Float.isFinite(m.m11()) && Float.isFinite(m.m12()) && Float.isFinite(m.m13()) && Float.isFinite(m.m20()) && Float.isFinite(m.m21()) && Float.isFinite(m.m22()) && Float.isFinite(m.m23()) && Float.isFinite(m.m30()) && Float.isFinite(m.m31()) && Float.isFinite(m.m32()) && Float.isFinite(m.m33());
    }

    private static void putMatrix(ByteBuffer buffer, Matrix4f matrix) {
        buffer.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        buffer.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        buffer.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        buffer.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
    }

    static {
        projectionMatrix = new Matrix4f();
        viewMatrix = new Matrix4f();
        combinedMatrix = new Matrix4f();
        identityMatrix = new Matrix4f();
    }
}

