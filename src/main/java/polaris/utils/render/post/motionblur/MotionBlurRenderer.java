package polaris.utils.render.post.motionblur;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.logging.LogUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import polaris.utils.render.RenderSampler;

public final class MotionBlurRenderer {
    private static final Identifier PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/motionblur");
    private static final Identifier VERTEX_SHADER = Identifier.of((String)"cataclysm", (String)"post/motionblur/motionblur");
    private static final Identifier FRAGMENT_SHADER = Identifier.of((String)"cataclysm", (String)"post/motionblur/motionblur");
    private static final int UNIFORM_SIZE = 16;
    private static final ByteBuffer DATA_BUFFER = MemoryUtil.memAlloc((int)16);
    private static RenderPipeline pipeline;
    private static GpuBuffer dummyVertexBuffer;
    private static GpuBuffer uniformBuffer;
    private static GpuTexture sceneTexture;
    private static GpuTextureView sceneTextureView;
    private static GpuTexture historyTexture;
    private static GpuTextureView historyTextureView;
    private static int lastWidth;
    private static int lastHeight;
    private static boolean historyValid;
    private static boolean disabledAfterError;
    private static int consecutiveFailures;
    private static final int FAILURE_LIMIT = 3;
    private static final Logger LOGGER;

    private MotionBlurRenderer() {
    }

    public static boolean isDisabledAfterError() {
        return disabledAfterError;
    }

    public static void reset() {
        historyValid = false;
    }

    public static void clearError() {
        disabledAfterError = false;
        consecutiveFailures = 0;
        historyValid = false;
    }

    public static void apply(float blend, float threshold) {
        block14: {
            if (disabledAfterError || !MotionBlurRenderer.init()) {
                return;
            }
            if (!Float.isFinite(blend) || blend <= 0.001f) {
                historyValid = false;
                return;
            }
            MinecraftClient client = MinecraftClient.getInstance();
            if (client == null || client.getFramebuffer() == null) {
                return;
            }
            int width = client.getFramebuffer().textureWidth;
            int height = client.getFramebuffer().textureHeight;
            if (width <= 0 || height <= 0) {
                return;
            }
            try {
                MotionBlurRenderer.ensureTextures(width, height);
                GpuTexture main = client.getFramebuffer().getColorAttachment();
                if (!historyValid) {
                    RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(main, historyTexture, 0, 0, 0, 0, 0, width, height);
                    historyValid = true;
                    return;
                }
                RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(main, sceneTexture, 0, 0, 0, 0, 0, width, height);
                DATA_BUFFER.clear();
                DATA_BUFFER.putFloat(Math.clamp(blend, 0.0f, 0.95f));
                DATA_BUFFER.putFloat(Math.max(0.001f, threshold));
                DATA_BUFFER.putFloat(0.0f);
                DATA_BUFFER.putFloat(0.0f);
                DATA_BUFFER.flip();
                CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                encoder.writeToBuffer(uniformBuffer.slice(), DATA_BUFFER);
                GpuTextureView targetView = client.getFramebuffer().getColorAttachmentView();
                try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:motionblur_pass", targetView, OptionalInt.empty());){
                    renderPass.setPipeline(pipeline);
                    renderPass.setVertexBuffer(0, dummyVertexBuffer);
                    renderPass.bindTexture("Sampler0", sceneTextureView, RenderSampler.linear());
                    renderPass.bindTexture("Sampler1", historyTextureView, RenderSampler.linear());
                    renderPass.setUniform("MotionBlurData", uniformBuffer.slice());
                    renderPass.draw(0, 6);
                }
                RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(main, historyTexture, 0, 0, 0, 0, 0, width, height);
                consecutiveFailures = 0;
            }
            catch (Throwable throwable) {
                historyValid = false;
                LOGGER.error("[Polaris] MotionBlur pass failed ({}/{})", new Object[]{++consecutiveFailures, 3, throwable});
                if (consecutiveFailures < 3) break block14;
                disabledAfterError = true;
                LOGGER.error("[Polaris] MotionBlur disabled after {} consecutive failures", (Object)3);
            }
        }
    }

    private static boolean init() {
        if (pipeline != null) {
            return true;
        }
        try {
            pipeline = RenderPipelines.register((RenderPipeline)RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(PIPELINE_ID).withVertexShader(VERTEX_SHADER).withFragmentShader(FRAGMENT_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("MotionBlurData", UniformType.UNIFORM_BUFFER).withSampler("Sampler0").withSampler("Sampler1").withoutBlend().withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            try {
                dummyData.putInt(0);
                dummyData.flip();
                dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:motionblur_dummy_vertex", 40, dummyData);
            }
            finally {
                MemoryUtil.memFree((Buffer)dummyData);
            }
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:motionblur_uniform", 136, 16L);
            return true;
        }
        catch (Throwable throwable) {
            LOGGER.error("[Polaris] MotionBlur pipeline could not be built", throwable);
            disabledAfterError = true;
            pipeline = null;
            return false;
        }
    }

    private static void ensureTextures(int width, int height) {
        if (sceneTexture != null && historyTexture != null && width == lastWidth && height == lastHeight) {
            return;
        }
        MotionBlurRenderer.closeTextures();
        lastWidth = -1;
        lastHeight = -1;
        historyValid = false;
        sceneTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:motionblur_scene", 13, TextureFormat.RGBA8, width, height, 1, 1);
        sceneTextureView = RenderSystem.getDevice().createTextureView(sceneTexture);
        historyTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:motionblur_history", 13, TextureFormat.RGBA8, width, height, 1, 1);
        historyTextureView = RenderSystem.getDevice().createTextureView(historyTexture);
        lastWidth = width;
        lastHeight = height;
    }

    private static void closeTextures() {
        if (sceneTextureView != null) {
            sceneTextureView.close();
            sceneTextureView = null;
        }
        if (sceneTexture != null) {
            sceneTexture.close();
            sceneTexture = null;
        }
        if (historyTextureView != null) {
            historyTextureView.close();
            historyTextureView = null;
        }
        if (historyTexture != null) {
            historyTexture.close();
            historyTexture = null;
        }
    }

    static {
        lastWidth = -1;
        lastHeight = -1;
        LOGGER = LogUtils.getLogger();
    }
}

