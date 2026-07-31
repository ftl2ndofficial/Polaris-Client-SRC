package polaris.utils.render.world.skyshader;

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
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class SkyShader3D {
    private static final int UNIFORM_SIZE = 112;
    private static final int VERTEX_COUNT = 6;
    private static final int VERTEX_SIZE = 24;
    private static final float[] QUAD = new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f};
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer vertexBuffer;
    private static boolean disabledAfterError;
    private static final Matrix4f combined;
    private static double animationTime;
    private static long lastNanos;

    private SkyShader3D() {
    }

    private static void init() {
        if (pipeline != null) {
            return;
        }
        try {
            VertexFormat format = VertexFormat.builder().add("inPosition", VertexFormatElement.POSITION).add("inColor", VertexFormatElement.COLOR).add("inUV", VertexFormatElement.UV).build();
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(Identifier.of((String)"cataclysm", (String)"pipeline/world/skyshader")).withVertexShader(Identifier.of((String)"cataclysm", (String)"world/skyshader/fullscreen")).withFragmentShader(Identifier.of((String)"cataclysm", (String)"world/skyshader/skyshader")).withVertexFormat(format, VertexFormat.DrawMode.TRIANGLES).withUniform("SkyData", UniformType.UNIFORM_BUFFER).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "SkyShader3D Uniforms", 136, 112L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "SkyShader3D Vertices", 40, 144L);
            ByteBuffer vertexData = MemoryUtil.memAlloc((int)144);
            for (int i = 0; i < 6; ++i) {
                int offset = i * 4;
                vertexData.putFloat(QUAD[offset]).putFloat(QUAD[offset + 1]).putFloat(1.0f);
                vertexData.putInt(-1);
                vertexData.putFloat(QUAD[offset + 2]).putFloat(QUAD[offset + 3]);
            }
            vertexData.flip();
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(vertexBuffer.slice(), vertexData);
            MemoryUtil.memFree((Buffer)vertexData);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            disabledAfterError = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void render(Matrix4f projection, Matrix4f modelView, Framebuffer target, int style, int colorA, int colorB, float speed, float opacity) {
        if (disabledAfterError) {
            return;
        }
        if (pipeline == null) {
            SkyShader3D.init();
        }
        if (pipeline == null || uniformBuffer == null || vertexBuffer == null) {
            return;
        }
        if (target == null || target.getColorAttachmentView() == null || target.getDepthAttachmentView() == null) {
            return;
        }
        long now = System.nanoTime();
        if (lastNanos != 0L) {
            double delta = (double)(now - lastNanos) / 1.0E9;
            animationTime += Math.clamp(delta, 0.0, 0.1) * (double)Math.max(speed, 0.0f);
        }
        lastNanos = now;
        float time = (float)animationTime;
        combined.set((Matrix4fc)projection).mul((Matrix4fc)modelView);
        Matrix4f invViewProj = new Matrix4f((Matrix4fc)combined);
        try {
            invViewProj.invert();
        }
        catch (Throwable throwable) {
            return;
        }
        if (!SkyShader3D.isFiniteMatrix(invViewProj)) {
            return;
        }
        ByteBuffer uniformData = MemoryUtil.memAlloc((int)112);
        SkyShader3D.putMatrix(uniformData, invViewProj);
        float ar = (float)(colorA >> 16 & 0xFF) / 255.0f;
        float ag = (float)(colorA >> 8 & 0xFF) / 255.0f;
        float ab = (float)(colorA & 0xFF) / 255.0f;
        uniformData.putFloat(ar).putFloat(ag).putFloat(ab).putFloat(1.0f);
        float br = (float)(colorB >> 16 & 0xFF) / 255.0f;
        float bg = (float)(colorB >> 8 & 0xFF) / 255.0f;
        float bb = (float)(colorB & 0xFF) / 255.0f;
        uniformData.putFloat(br).putFloat(bg).putFloat(bb).putFloat(1.0f);
        uniformData.putFloat(time).putFloat(style).putFloat(Math.clamp(opacity, 0.0f, 1.0f)).putFloat(0.0f);
        uniformData.flip();
        try {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(), uniformData);
            try (RenderPass pass = encoder.createRenderPass(() -> "SkyShader3D", target.getColorAttachmentView(), OptionalInt.empty(), target.getDepthAttachmentView(), OptionalDouble.empty());){
                pass.setPipeline(pipeline);
                pass.setUniform("SkyData", uniformBuffer);
                pass.setVertexBuffer(0, vertexBuffer);
                pass.draw(0, 6);
            }
        }
        catch (Throwable throwable) {
            disabledAfterError = true;
        }
        finally {
            MemoryUtil.memFree((Buffer)uniformData);
        }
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
        combined = new Matrix4f();
    }
}

