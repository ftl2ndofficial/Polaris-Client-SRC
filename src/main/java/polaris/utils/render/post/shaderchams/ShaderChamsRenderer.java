package polaris.utils.render.post.shaderchams;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;
import polaris.utils.render.RenderSampler;

public final class ShaderChamsRenderer {
    private static final Identifier PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/shaderchams_composite");
    private static final Identifier VS = Identifier.of((String)"cataclysm", (String)"post/shaderchams/fullscreen");
    private static final Identifier FS = Identifier.of((String)"cataclysm", (String)"post/shaderchams/composite");
    private static final int UNIFORM_BYTES = 96;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer dummyVertexBuffer;
    private static ByteBuffer dataBuffer;
    private static boolean disabledAfterError;
    private static long lastNanos;
    private static float animTime;

    private ShaderChamsRenderer() {
    }

    public static boolean isDisabledAfterError() {
        return disabledAfterError;
    }

    public static void clear() {
        lastNanos = -1L;
        animTime = 0.0f;
    }

    public static void apply(Framebuffer target, Framebuffer mask, int mode, float speed, int playerColor, int mobColor, int otherColor, float outlineWidth, float glowRadius, float glowStrength, float fillOpacity, float rainbowScale) {
        if (disabledAfterError || target == null || target.getColorAttachment() == null || mask == null || mask.getColorAttachment() == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null || mc.world == null) {
            return;
        }
        if (!ShaderChamsRenderer.ensureReady()) {
            return;
        }
        try {
            ShaderChamsRenderer.tickTime(speed);
            ShaderChamsRenderer.writeUniforms(mode, playerColor, mobColor, otherColor, outlineWidth, glowRadius, glowStrength, fillOpacity, rainbowScale, mask.textureWidth, mask.textureHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(0L, (long)dataBuffer.remaining()), dataBuffer);
            try (RenderPass pass = encoder.createRenderPass(() -> "cataclysm:shaderchams", target.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());){
                pass.setPipeline(pipeline);
                pass.bindTexture("MaskSampler", mask.getColorAttachmentView(), RenderSampler.linear());
                pass.setUniform("ShaderChamsData", uniformBuffer.slice());
                pass.setVertexBuffer(0, dummyVertexBuffer);
                pass.draw(0, 6);
            }
        }
        catch (Throwable t) {
            disabledAfterError = true;
            t.printStackTrace();
        }
    }

    private static void tickTime(float speed) {
        long now = System.nanoTime();
        if (lastNanos < 0L) {
            lastNanos = now;
            return;
        }
        float dt = Math.min((float)(now - lastNanos) / 1.0E9f, 0.1f);
        lastNanos = now;
        animTime = (animTime + dt * Math.max(0.0f, speed)) % 10000.0f;
    }

    private static void writeUniforms(int mode, int player, int mob, int other, float outlineWidth, float glowRadius, float glowStrength, float fillOpacity, float rainbowScale, int width, int height) {
        dataBuffer.clear();
        ShaderChamsRenderer.putColor(player);
        ShaderChamsRenderer.putColor(mob);
        ShaderChamsRenderer.putColor(other);
        dataBuffer.putFloat(mode);
        dataBuffer.putFloat(animTime);
        dataBuffer.putFloat(outlineWidth);
        dataBuffer.putFloat(glowRadius);
        dataBuffer.putFloat(fillOpacity);
        dataBuffer.putFloat(glowStrength);
        dataBuffer.putFloat(1.0f / (float)Math.max(1, width));
        dataBuffer.putFloat(1.0f / (float)Math.max(1, height));
        dataBuffer.putFloat(rainbowScale);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(0.0f);
        dataBuffer.flip();
    }

    private static void putColor(int argb) {
        dataBuffer.putFloat((float)(argb >> 16 & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb >> 8 & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb >> 24 & 0xFF) / 255.0f);
    }

    private static boolean ensureReady() {
        if (pipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
            ShaderChamsRenderer.init();
        }
        return pipeline != null && uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null;
    }

    private static void init() {
        try {
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(PIPELINE_ID).withVertexShader(VS).withFragmentShader(FS).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("ShaderChamsData", UniformType.UNIFORM_BUFFER).withSampler("MaskSampler").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            dataBuffer = MemoryUtil.memAlloc((int)96);
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderchams_uniform", 136, 96L);
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            dummyData.putInt(0);
            dummyData.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderchams_dummy_vb", 40, dummyData);
            MemoryUtil.memFree((Buffer)dummyData);
        }
        catch (Throwable t) {
            disabledAfterError = true;
            t.printStackTrace();
        }
    }

    static {
        lastNanos = -1L;
    }
}

