package polaris.utils.render.post.fogblur;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.lwjgl.system.MemoryStack;
import polaris.utils.render.RenderSampler;
import polaris.utils.render.color.ColorUtil;

public final class FogBlurRenderer {
    private static final int COMPOSITE_UNIFORM_SIZE = 48;
    private static final int KAWASE_UNIFORM_SIZE = 48;
    private static final int MAX_BLUR_ITERATIONS = 4;
    private static final Identifier KAWASE_DOWN_PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/fogblur/kawase_down");
    private static final Identifier KAWASE_UP_PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/fogblur/kawase_up");
    private static final Identifier COMPOSITE_PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/fogblur/composite");
    private static final Identifier KAWASE_VERTEX = Identifier.of((String)"cataclysm", (String)"post/fogblur/kawase");
    private static final Identifier KAWASE_DOWN_SHADER = Identifier.of((String)"cataclysm", (String)"ui/kawase/down");
    private static final Identifier KAWASE_UP_SHADER = Identifier.of((String)"cataclysm", (String)"ui/kawase/up");
    private static final Identifier COMPOSITE_SHADER = Identifier.of((String)"cataclysm", (String)"post/fogblur/composite");
    private static float fallbackRed = 0.55f;
    private static float fallbackGreen = 0.65f;
    private static float fallbackBlue = 0.78f;
    private static RenderPipeline kawaseDownPipeline;
    private static RenderPipeline kawaseUpPipeline;
    private static RenderPipeline compositePipeline;
    private static GpuBuffer compositeUniformBuffer;
    private static GpuBuffer kawaseUniformBuffer;
    private static GpuTexture sceneCopyTexture;
    private static GpuTextureView sceneCopyTextureView;
    private static GpuTexture depthCopyTexture;
    private static GpuTextureView depthCopyTextureView;
    private static final SimpleFramebuffer[] downTargets;
    private static final SimpleFramebuffer[] upTargets;
    private static int sceneWidth;
    private static int sceneHeight;
    private static int blurWidth;
    private static int blurHeight;
    private static int allocatedPasses;
    private static boolean disabledAfterError;

    private FogBlurRenderer() {
    }

    public static boolean isDisabledAfterError() {
        return disabledAfterError;
    }

    public static GpuTextureView getGuiSourceTextureView(int width, int height) {
        if (disabledAfterError || sceneCopyTextureView == null) {
            return null;
        }
        if (sceneWidth != width || sceneHeight != height) {
            return null;
        }
        return sceneCopyTextureView;
    }

    public static void setFallbackColor(float red, float green, float blue) {
        if (!(Float.isFinite(red) && Float.isFinite(green) && Float.isFinite(blue))) {
            return;
        }
        fallbackRed = FogBlurRenderer.clamp(red, 0.0f, 1.0f);
        fallbackGreen = FogBlurRenderer.clamp(green, 0.0f, 1.0f);
        fallbackBlue = FogBlurRenderer.clamp(blue, 0.0f, 1.0f);
    }

    public static void clear() {
        FogBlurRenderer.closeTargets();
    }

    public static void apply(Framebuffer renderTarget, float strength, float distanceBlocks, float opacityPercent, float renderScale, int maxPasses) {
        if (disabledAfterError || renderTarget == null || renderTarget.getColorAttachment() == null || renderTarget.getColorAttachmentView() == null || renderTarget.getDepthAttachment() == null) {
            return;
        }
        if (renderTarget.textureWidth <= 0 || renderTarget.textureHeight <= 0) {
            return;
        }
        FogBlurRenderer.init();
        if (kawaseDownPipeline == null || kawaseUpPipeline == null || compositePipeline == null || compositeUniformBuffer == null || kawaseUniformBuffer == null) {
            return;
        }
        int passes = FogBlurRenderer.computePasses(strength, maxPasses);
        if (!FogBlurRenderer.ensureTargets(renderTarget.textureWidth, renderTarget.textureHeight, renderScale, passes)) {
            return;
        }
        try {
            CommandEncoder copyEncoder = RenderSystem.getDevice().createCommandEncoder();
            copyEncoder.copyTextureToTexture(renderTarget.getColorAttachment(), sceneCopyTexture, 0, 0, 0, 0, 0, renderTarget.textureWidth, renderTarget.textureHeight);
            copyEncoder.copyTextureToTexture(renderTarget.getDepthAttachment(), depthCopyTexture, 0, 0, 0, 0, 0, renderTarget.textureWidth, renderTarget.textureHeight);
            float offsetScale = FogBlurRenderer.clamp(0.85f + strength * 0.06f, 0.85f, 2.0f);
            GpuTextureView blurred = FogBlurRenderer.renderBlurChain(sceneCopyTextureView, renderTarget.textureWidth, renderTarget.textureHeight, passes, offsetScale);
            float farPlane = FogBlurRenderer.viewDistance();
            float maxStartDistance = Math.max(1.0f, farPlane * 0.96f);
            float startDistance = FogBlurRenderer.clamp(distanceBlocks, 1.0f, maxStartDistance);
            float fadeDistance = FogBlurRenderer.clamp(32.0f + strength * 1.8f, 36.0f, 72.0f);
            float minThreshold = FogBlurRenderer.clamp(startDistance / farPlane, 0.0f, 0.995f);
            float maxThreshold = FogBlurRenderer.clamp((startDistance + fadeDistance) / farPlane, minThreshold + 0.002f, 1.0f);
            float opacity = FogBlurRenderer.clamp(opacityPercent / 100.0f, 0.0f, 1.0f);
            FogBlurRenderer.composite(renderTarget.getColorAttachmentView(), sceneCopyTextureView, blurred, depthCopyTextureView, opacity, farPlane, minThreshold, maxThreshold);
        }
        catch (Throwable throwable) {
            disabledAfterError = true;
            throwable.printStackTrace();
            FogBlurRenderer.closeTargets();
            FogBlurRenderer.closeCompositeBuffer();
            FogBlurRenderer.closeKawaseBuffer();
        }
    }

    private static void init() {
        if (disabledAfterError) {
            return;
        }
        try {
            if (kawaseDownPipeline == null) {
                kawaseDownPipeline = RenderPipelines.register((RenderPipeline)RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(KAWASE_DOWN_PIPELINE_ID).withVertexShader(KAWASE_VERTEX).withFragmentShader(KAWASE_DOWN_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("KawaseParams", UniformType.UNIFORM_BUFFER).withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
            }
            if (kawaseUpPipeline == null) {
                kawaseUpPipeline = RenderPipelines.register((RenderPipeline)RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(KAWASE_UP_PIPELINE_ID).withVertexShader(KAWASE_VERTEX).withFragmentShader(KAWASE_UP_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("KawaseParams", UniformType.UNIFORM_BUFFER).withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
            }
            if (compositePipeline == null) {
                compositePipeline = RenderPipelines.register((RenderPipeline)RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(COMPOSITE_PIPELINE_ID).withVertexShader(Identifier.of((String)"cataclysm", (String)"post/fogblur/fogblur")).withFragmentShader(COMPOSITE_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("FogBlurData", UniformType.UNIFORM_BUFFER).withSampler("SceneSampler").withSampler("BlurSampler").withSampler("DepthSampler").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
            }
            if (compositeUniformBuffer == null || compositeUniformBuffer.isClosed() || compositeUniformBuffer.size() < 48L) {
                FogBlurRenderer.closeCompositeBuffer();
                compositeUniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:fog_blur_uniforms", 136, 48L);
            }
            if (kawaseUniformBuffer == null || kawaseUniformBuffer.isClosed() || kawaseUniformBuffer.size() < 48L) {
                FogBlurRenderer.closeKawaseBuffer();
                kawaseUniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:fog_blur_kawase_uniforms", 136, 48L);
            }
        }
        catch (Throwable throwable) {
            disabledAfterError = true;
            throwable.printStackTrace();
            kawaseDownPipeline = null;
            kawaseUpPipeline = null;
            compositePipeline = null;
            FogBlurRenderer.closeCompositeBuffer();
            FogBlurRenderer.closeKawaseBuffer();
        }
    }

    private static boolean ensureTargets(int width, int height, float renderScale, int passes) {
        GpuDevice device = RenderSystem.tryGetDevice();
        if (device == null) {
            return false;
        }
        int targetWidth = Math.max(1, Math.round((float)width * FogBlurRenderer.clamp(renderScale, 0.25f, 0.75f)));
        int targetHeight = Math.max(1, Math.round((float)height * FogBlurRenderer.clamp(renderScale, 0.25f, 0.75f)));
        if (sceneCopyTexture != null && depthCopyTexture != null && sceneWidth == width && sceneHeight == height && blurWidth == targetWidth && blurHeight == targetHeight && allocatedPasses >= passes) {
            return true;
        }
        FogBlurRenderer.closeTargets();
        sceneCopyTexture = device.createTexture(() -> "cataclysm:fog_blur_scene_copy", 5, TextureFormat.RGBA8, width, height, 1, 1);
        sceneCopyTextureView = device.createTextureView(sceneCopyTexture);
        depthCopyTexture = device.createTexture(() -> "cataclysm:fog_blur_depth_copy", 5, TextureFormat.DEPTH32, width, height, 1, 1);
        depthCopyTextureView = device.createTextureView(depthCopyTexture);
        int currentWidth = targetWidth;
        int currentHeight = targetHeight;
        for (int i = 0; i < passes; ++i) {
            FogBlurRenderer.downTargets[i] = FogBlurRenderer.ensureTarget(downTargets[i], "cataclysm_fog_blur_down_" + i, currentWidth, currentHeight);
            if (i < passes - 1) {
                FogBlurRenderer.upTargets[i] = FogBlurRenderer.ensureTarget(upTargets[i], "cataclysm_fog_blur_up_" + i, currentWidth, currentHeight);
            }
            currentWidth = Math.max(currentWidth / 2, 1);
            currentHeight = Math.max(currentHeight / 2, 1);
        }
        sceneWidth = width;
        sceneHeight = height;
        blurWidth = targetWidth;
        blurHeight = targetHeight;
        allocatedPasses = passes;
        return true;
    }

    private static SimpleFramebuffer ensureTarget(SimpleFramebuffer target, String name, int width, int height) {
        if (target == null) {
            return new SimpleFramebuffer(name, width, height, false);
        }
        if (target.textureWidth != width || target.textureHeight != height) {
            target.resize(width, height);
        }
        return target;
    }

    private static GpuTextureView renderBlurChain(GpuTextureView source, int sourceWidth, int sourceHeight, int passes, float offsetScale) {
        SimpleFramebuffer target;
        int i;
        if (source == null) {
            return null;
        }
        GpuTextureView currentSource = source;
        int currentWidth = sourceWidth;
        int currentHeight = sourceHeight;
        GpuSampler sampler = RenderSampler.linear();
        for (i = 0; i < passes; ++i) {
            target = downTargets[i];
            FogBlurRenderer.renderKawasePass(kawaseDownPipeline, currentSource, currentWidth, currentHeight, target, offsetScale, 0.0f, 0.0f, 1.0f, 1.0f, sampler);
            currentSource = target.getColorAttachmentView();
            currentWidth = target.textureWidth;
            currentHeight = target.textureHeight;
        }
        for (i = passes - 2; i >= 0; --i) {
            target = upTargets[i];
            FogBlurRenderer.renderKawasePass(kawaseUpPipeline, currentSource, currentWidth, currentHeight, target, offsetScale, 0.0f, 0.0f, 1.0f, 1.0f, sampler);
            currentSource = target.getColorAttachmentView();
            currentWidth = target.textureWidth;
            currentHeight = target.textureHeight;
        }
        return currentSource;
    }

    private static void renderKawasePass(RenderPipeline pipeline, GpuTextureView source, int sourceWidth, int sourceHeight, SimpleFramebuffer target, float offsetScale, float sourceX, float sourceY, float sourceW, float sourceH, GpuSampler sampler) {
        if (source == null || target == null || target.getColorAttachmentView() == null) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer data = stack.calloc(48);
            data.putFloat(0, sourceX);
            data.putFloat(4, sourceY);
            data.putFloat(8, sourceW);
            data.putFloat(12, sourceH);
            data.putFloat(16, offsetScale / (float)Math.max(sourceWidth, 1));
            data.putFloat(20, offsetScale / (float)Math.max(sourceHeight, 1));
            data.putFloat(32, fallbackRed);
            data.putFloat(36, fallbackGreen);
            data.putFloat(40, fallbackBlue);
            data.putFloat(44, 1.0f);
            data.position(0);
            encoder.writeToBuffer(kawaseUniformBuffer.slice(0L, 48L), data);
            try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:fog_blur_kawase", target.getColorAttachmentView(), OptionalInt.of(ColorUtil.TRANSPARENT));){
                renderPass.setPipeline(pipeline);
                renderPass.bindTexture("Sampler0", source, sampler);
                renderPass.setUniform("KawaseParams", kawaseUniformBuffer);
                renderPass.draw(0, 6);
            }
        }
    }

    private static void composite(GpuTextureView target, GpuTextureView scene, GpuTextureView blur, GpuTextureView depth, float opacity, float farPlane, float minThreshold, float maxThreshold) {
        if (target == null || scene == null || blur == null || depth == null || opacity <= 0.0f) {
            return;
        }
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        FogBlurRenderer.writeCompositeUniform(encoder, 0.0f, 0.0f, 0.0f, opacity, 0.05f, farPlane, minThreshold, maxThreshold);
        try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:fog_blur_composite", target, OptionalInt.empty());){
            renderPass.setPipeline(compositePipeline);
            renderPass.setUniform("FogBlurData", compositeUniformBuffer);
            renderPass.bindTexture("SceneSampler", scene, RenderSampler.linear());
            renderPass.bindTexture("BlurSampler", blur, RenderSampler.linear());
            renderPass.bindTexture("DepthSampler", depth, RenderSampler.nearest());
            renderPass.draw(0, 6);
        }
    }

    private static void writeCompositeUniform(CommandEncoder encoder, float texelX, float texelY, float offset, float opacity, float nearPlane, float farPlane, float minThreshold, float maxThreshold) {
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer data = stack.calloc(48);
            data.putFloat(0, texelX);
            data.putFloat(4, texelY);
            data.putFloat(8, offset);
            data.putFloat(12, opacity);
            data.putFloat(16, nearPlane);
            data.putFloat(20, farPlane);
            data.putFloat(24, minThreshold);
            data.putFloat(28, maxThreshold);
            data.putFloat(32, 0.0f);
            data.putFloat(36, 0.0f);
            data.putFloat(40, 0.0f);
            data.putFloat(44, 0.0f);
            data.position(0);
            encoder.writeToBuffer(compositeUniformBuffer.slice(0L, 48L), data);
        }
    }

    private static int computePasses(float strength, int maxPasses) {
        int requested = strength >= 14.0f ? 4 : (strength >= 8.0f ? 3 : (strength >= 3.0f ? 2 : 1));
        return Math.clamp((long)requested, 1, Math.max(1, maxPasses));
    }

    private static float viewDistance() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.options == null) {
            return 192.0f;
        }
        return Math.max(96.0f, (float)((Integer)minecraft.options.getViewDistance().getValue() + 1) * 16.0f);
    }

    private static void closeTargets() {
        if (sceneCopyTextureView != null) {
            sceneCopyTextureView.close();
            sceneCopyTextureView = null;
        }
        if (sceneCopyTexture != null) {
            sceneCopyTexture.close();
            sceneCopyTexture = null;
        }
        if (depthCopyTextureView != null) {
            depthCopyTextureView.close();
            depthCopyTextureView = null;
        }
        if (depthCopyTexture != null) {
            depthCopyTexture.close();
            depthCopyTexture = null;
        }
        for (int i = 0; i < 4; ++i) {
            if (downTargets[i] != null) {
                downTargets[i].delete();
                FogBlurRenderer.downTargets[i] = null;
            }
            if (upTargets[i] == null) continue;
            upTargets[i].delete();
            FogBlurRenderer.upTargets[i] = null;
        }
        sceneWidth = -1;
        sceneHeight = -1;
        blurWidth = -1;
        blurHeight = -1;
        allocatedPasses = 0;
    }

    private static void closeCompositeBuffer() {
        if (compositeUniformBuffer != null) {
            compositeUniformBuffer.close();
            compositeUniformBuffer = null;
        }
    }

    private static void closeKawaseBuffer() {
        if (kawaseUniformBuffer != null) {
            kawaseUniformBuffer.close();
            kawaseUniformBuffer = null;
        }
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    static {
        downTargets = new SimpleFramebuffer[4];
        upTargets = new SimpleFramebuffer[4];
        sceneWidth = -1;
        sceneHeight = -1;
        blurWidth = -1;
        blurHeight = -1;
    }
}

