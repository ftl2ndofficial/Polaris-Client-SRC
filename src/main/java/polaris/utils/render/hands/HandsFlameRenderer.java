package polaris.utils.render.hands;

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
import polaris.utils.render.color.ColorUtil;

public final class HandsFlameRenderer {
    private static final Identifier TRAIL_PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/effects/hands_flame_trail");
    private static final Identifier COMPOSITE_PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/effects/hands_flame_composite");
    private static final Identifier FULLSCREEN_VERTEX_SHADER = Identifier.of((String)"cataclysm", (String)"effects/hands_flame/fullscreen");
    private static final Identifier TRAIL_FRAGMENT_SHADER = Identifier.of((String)"cataclysm", (String)"effects/hands_flame/trail");
    private static final Identifier COMPOSITE_FRAGMENT_SHADER = Identifier.of((String)"cataclysm", (String)"effects/hands_flame/composite");
    private static final int UNIFORM_BYTES = 64;
    private static boolean flameEnabled;
    private static float flameStrength;
    private static float flameRiseSpeed;
    private static float flameWobble;
    private static float flameLength;
    private static float flameBrightness;
    private static int flameColorMode;
    private static int flameColor;
    private static boolean flameItemsOnly;
    private static RenderPipeline trailPipeline;
    private static RenderPipeline compositePipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer dummyVertexBuffer;
    private static ByteBuffer dataBuffer;
    private static GpuTexture beforeTexture;
    private static GpuTexture sceneTexture;
    private static GpuTexture trailTextureA;
    private static GpuTexture trailTextureB;
    private static GpuTextureView beforeTextureView;
    private static GpuTextureView sceneTextureView;
    private static GpuTextureView trailTextureViewA;
    private static GpuTextureView trailTextureViewB;
    private static boolean useTrailAAsHistory;
    private static boolean capturedBeforeHands;
    private static int lastWidth;
    private static int lastHeight;
    private static boolean disabledAfterError;

    private HandsFlameRenderer() {
    }

    public static void captureBeforeHandRender() {
        capturedBeforeHands = false;
        if (!HandsFlameRenderer.shouldRenderFlame()) {
            return;
        }
        Framebuffer target = MinecraftClient.getInstance().getFramebuffer();
        if (!HandsFlameRenderer.isUsable(target)) {
            return;
        }
        if (!HandsFlameRenderer.ensureReady(target.textureWidth, target.textureHeight)) {
            return;
        }
        try {
            RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(target.getColorAttachment(), beforeTexture, 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
            capturedBeforeHands = true;
        }
        catch (Throwable throwable) {
            HandsFlameRenderer.disableAfterError(throwable);
        }
    }

    public static void renderCapturedHandsFlame() {
        if (!capturedBeforeHands) {
            return;
        }
        capturedBeforeHands = false;
        if (!HandsFlameRenderer.shouldRenderFlame()) {
            return;
        }
        Framebuffer target = MinecraftClient.getInstance().getFramebuffer();
        if (!HandsFlameRenderer.isUsable(target) || !HandsFlameRenderer.ensureReady(target.textureWidth, target.textureHeight)) {
            return;
        }
        try {
            HandsFlameRenderer.writeUniforms(target.textureWidth, target.textureHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(0L, (long)dataBuffer.remaining()), dataBuffer);
            HandsFlameRenderer.renderTrail(encoder, target);
            HandsFlameRenderer.swapTrailHistory();
            encoder.copyTextureToTexture(target.getColorAttachment(), sceneTexture, 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
            HandsFlameRenderer.renderComposite(encoder, target);
        }
        catch (Throwable throwable) {
            HandsFlameRenderer.disableAfterError(throwable);
        }
    }

    public static boolean hasCapturedHands() {
        return capturedBeforeHands;
    }

    public static void resetTrail() {
        capturedBeforeHands = false;
        if (trailTextureA == null || trailTextureB == null) {
            return;
        }
        try {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.clearColorTexture(trailTextureA, 0);
            encoder.clearColorTexture(trailTextureB, 0);
        }
        catch (Throwable throwable) {
            HandsFlameRenderer.disableAfterError(throwable);
        }
    }

    public static void shutdown() {
        HandsFlameRenderer.closeTextures();
        if (uniformBuffer != null) {
            uniformBuffer.close();
        }
        if (dummyVertexBuffer != null) {
            dummyVertexBuffer.close();
        }
        if (dataBuffer != null) {
            MemoryUtil.memFree((Buffer)dataBuffer);
        }
        uniformBuffer = null;
        dummyVertexBuffer = null;
        dataBuffer = null;
        trailPipeline = null;
        compositePipeline = null;
        capturedBeforeHands = false;
    }

    public static void setFlameEnabled(boolean enabled) {
        flameEnabled = enabled;
        if (!enabled) {
            HandsFlameRenderer.resetTrail();
        }
    }

    public static void configure(float strength, float riseSpeed, float wobble, float length, float brightness, int colorMode, int color, boolean itemsOnly) {
        flameStrength = HandsFlameRenderer.clamp(strength, 0.0f, 2.0f);
        flameRiseSpeed = HandsFlameRenderer.clamp(riseSpeed, 0.0f, 2.0f);
        flameWobble = HandsFlameRenderer.clamp(wobble, 0.0f, 2.0f);
        flameLength = HandsFlameRenderer.clamp(length, 0.1f, 2.5f);
        flameBrightness = HandsFlameRenderer.clamp(brightness, 0.0f, 2.0f);
        flameColorMode = Math.max(0, Math.min(2, colorMode));
        flameColor = color;
        flameItemsOnly = itemsOnly;
    }

    public static boolean shouldRenderFlame() {
        if (!flameEnabled || disabledAfterError) {
            return false;
        }
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft == null || minecraft.player == null || minecraft.world == null) {
            return false;
        }
        return !flameItemsOnly || !minecraft.player.getMainHandStack().isEmpty() || !minecraft.player.getOffHandStack().isEmpty();
    }

    private static boolean ensureReady(int width, int height) {
        if (trailPipeline == null || compositePipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
            HandsFlameRenderer.initPipelines();
        }
        HandsFlameRenderer.ensureTextures(width, height);
        return trailPipeline != null && compositePipeline != null && uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null && beforeTexture != null && sceneTexture != null && trailTextureA != null && trailTextureB != null && beforeTextureView != null && sceneTextureView != null && trailTextureViewA != null && trailTextureViewB != null;
    }

    private static void initPipelines() {
        try {
            trailPipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(TRAIL_PIPELINE_ID).withVertexShader(FULLSCREEN_VERTEX_SHADER).withFragmentShader(TRAIL_FRAGMENT_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER).withSampler("BeforeSampler").withSampler("AfterSampler").withSampler("PrevTrailSampler").withSampler("DepthSampler").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            compositePipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(COMPOSITE_PIPELINE_ID).withVertexShader(FULLSCREEN_VERTEX_SHADER).withFragmentShader(COMPOSITE_FRAGMENT_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("HandsFlameData", UniformType.UNIFORM_BUFFER).withSampler("SceneSampler").withSampler("BeforeSampler").withSampler("TrailSampler").withSampler("DepthSampler").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            dataBuffer = MemoryUtil.memAlloc((int)64);
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:hands_flame_uniform", 136, 64L);
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            dummyData.putInt(0);
            dummyData.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:hands_flame_dummy_vertex", 40, dummyData);
            MemoryUtil.memFree((Buffer)dummyData);
        }
        catch (Throwable throwable) {
            HandsFlameRenderer.disableAfterError(throwable);
        }
    }

    private static void ensureTextures(int width, int height) {
        if (beforeTexture != null && width == lastWidth && height == lastHeight) {
            return;
        }
        HandsFlameRenderer.closeTextures();
        int trailWidth = width;
        int trailHeight = height;
        beforeTexture = HandsFlameRenderer.createTexture("cataclysm:hands_flame_before", width, height, 5);
        sceneTexture = HandsFlameRenderer.createTexture("cataclysm:hands_flame_scene", width, height, 5);
        trailTextureA = HandsFlameRenderer.createTexture("cataclysm:hands_flame_trail_a", trailWidth, trailHeight, 13);
        trailTextureB = HandsFlameRenderer.createTexture("cataclysm:hands_flame_trail_b", trailWidth, trailHeight, 13);
        beforeTextureView = RenderSystem.getDevice().createTextureView(beforeTexture);
        sceneTextureView = RenderSystem.getDevice().createTextureView(sceneTexture);
        trailTextureViewA = RenderSystem.getDevice().createTextureView(trailTextureA);
        trailTextureViewB = RenderSystem.getDevice().createTextureView(trailTextureB);
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.clearColorTexture(trailTextureA, 0);
        encoder.clearColorTexture(trailTextureB, 0);
        useTrailAAsHistory = true;
        lastWidth = width;
        lastHeight = height;
    }

    private static GpuTexture createTexture(String label, int width, int height, int usage) {
        return RenderSystem.getDevice().createTexture(() -> label, usage, TextureFormat.RGBA8, width, height, 1, 1);
    }

    private static void writeUniforms(int width, int height) {
        int color = flameColor;
        float alpha = (float)ColorUtil.getAlpha(color) / 255.0f;
        dataBuffer.clear();
        dataBuffer.putFloat((float)ColorUtil.getRed(color) / 255.0f);
        dataBuffer.putFloat((float)ColorUtil.getGreen(color) / 255.0f);
        dataBuffer.putFloat((float)ColorUtil.getBlue(color) / 255.0f);
        dataBuffer.putFloat(alpha);
        dataBuffer.putFloat(flameStrength);
        dataBuffer.putFloat(flameRiseSpeed);
        dataBuffer.putFloat(flameWobble);
        dataBuffer.putFloat(flameLength);
        dataBuffer.putFloat(flameBrightness);
        dataBuffer.putFloat(HandsFlameRenderer.flameTime());
        dataBuffer.putFloat((float)flameColorMode + (flameItemsOnly ? 10.0f : 0.0f));
        dataBuffer.putFloat(alpha);
        dataBuffer.putFloat(width);
        dataBuffer.putFloat(height);
        dataBuffer.putFloat(1.0f / (float)Math.max(width, 1));
        dataBuffer.putFloat(1.0f / (float)Math.max(height, 1));
        dataBuffer.flip();
    }

    private static void renderTrail(CommandEncoder encoder, Framebuffer target) {
        try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:hands_flame_trail", HandsFlameRenderer.nextTrailView(), OptionalInt.empty(), null, OptionalDouble.empty());){
            renderPass.setPipeline(trailPipeline);
            renderPass.setVertexBuffer(0, dummyVertexBuffer);
            renderPass.bindTexture("BeforeSampler", beforeTextureView, RenderSampler.linear());
            renderPass.bindTexture("AfterSampler", target.getColorAttachmentView(), RenderSampler.linear());
            renderPass.bindTexture("PrevTrailSampler", HandsFlameRenderer.historyTrailView(), RenderSampler.linear());
            renderPass.bindTexture("DepthSampler", target.getDepthAttachmentView(), RenderSampler.nearest());
            renderPass.setUniform("HandsFlameData", uniformBuffer.slice());
            renderPass.draw(0, 6);
        }
    }

    private static void renderComposite(CommandEncoder encoder, Framebuffer target) {
        try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:hands_flame_composite", target.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());){
            renderPass.setPipeline(compositePipeline);
            renderPass.setVertexBuffer(0, dummyVertexBuffer);
            renderPass.bindTexture("SceneSampler", sceneTextureView, RenderSampler.linear());
            renderPass.bindTexture("BeforeSampler", beforeTextureView, RenderSampler.linear());
            renderPass.bindTexture("TrailSampler", HandsFlameRenderer.historyTrailView(), RenderSampler.linear());
            renderPass.bindTexture("DepthSampler", target.getDepthAttachmentView(), RenderSampler.nearest());
            renderPass.setUniform("HandsFlameData", uniformBuffer.slice());
            renderPass.draw(0, 6);
        }
    }

    private static GpuTextureView historyTrailView() {
        return useTrailAAsHistory ? trailTextureViewA : trailTextureViewB;
    }

    private static GpuTextureView nextTrailView() {
        return useTrailAAsHistory ? trailTextureViewB : trailTextureViewA;
    }

    private static void swapTrailHistory() {
        useTrailAAsHistory = !useTrailAAsHistory;
    }

    private static boolean isUsable(Framebuffer target) {
        return target != null && target.getColorAttachment() != null && target.getColorAttachmentView() != null && target.getDepthAttachmentView() != null && target.textureWidth > 0 && target.textureHeight > 0;
    }

    private static float flameTime() {
        return (float)(System.nanoTime() % 180000000000L) / 1.0E9f;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static void disableAfterError(Throwable throwable) {
        disabledAfterError = true;
        throwable.printStackTrace();
        HandsFlameRenderer.shutdown();
    }

    private static void closeTextures() {
        if (beforeTextureView != null) {
            beforeTextureView.close();
        }
        if (sceneTextureView != null) {
            sceneTextureView.close();
        }
        if (trailTextureViewA != null) {
            trailTextureViewA.close();
        }
        if (trailTextureViewB != null) {
            trailTextureViewB.close();
        }
        if (beforeTexture != null) {
            beforeTexture.close();
        }
        if (sceneTexture != null) {
            sceneTexture.close();
        }
        if (trailTextureA != null) {
            trailTextureA.close();
        }
        if (trailTextureB != null) {
            trailTextureB.close();
        }
        beforeTextureView = null;
        sceneTextureView = null;
        trailTextureViewA = null;
        trailTextureViewB = null;
        beforeTexture = null;
        sceneTexture = null;
        trailTextureA = null;
        trailTextureB = null;
        lastWidth = -1;
        lastHeight = -1;
    }

    static {
        flameStrength = 0.85f;
        flameWobble = 0.65f;
        flameLength = 0.95f;
        flameBrightness = 0.9f;
        flameColor = ColorUtil.rgba(255, 255, 255, 230);
        useTrailAAsHistory = true;
        lastWidth = -1;
        lastHeight = -1;
    }
}

