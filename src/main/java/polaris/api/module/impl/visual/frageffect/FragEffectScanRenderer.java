package polaris.api.module.impl.visual.frageffect;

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
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;
import polaris.api.module.impl.visual.frageffect.FragEffectEasing;
import polaris.utils.render.FullscreenQuadBuffer;
import polaris.utils.render.RenderSampler;
import polaris.utils.render.color.ColorUtil;

public final class FragEffectScanRenderer {
    private static final int MAX_ACTIVE_WAVES = 4;
    private static final int UNIFORM_SIZE = 256;
    private static final float INITIAL_RADIUS = 1.0f;
    private static final float BASE_GROWTH_DURATION = 6400.0f;
    private static final float FLICK_DURATION_MULTIPLIER = 0.5f;
    private static final Identifier PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/effects/frag_effect_scan");
    private static final Identifier VERTEX_SHADER = Identifier.of((String)"cataclysm", (String)"effects/frag_effect_scan/frag_effect_scan");
    private static final Identifier FRAGMENT_SHADER = Identifier.of((String)"cataclysm", (String)"effects/frag_effect_scan/frag_effect_scan");
    private static final MinecraftClient MINECRAFT = MinecraftClient.getInstance();
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuTexture depthCopyTexture;
    private static GpuTextureView depthCopyTextureView;
    private static int depthCopyWidth;
    private static int depthCopyHeight;
    private static boolean disabledAfterError;
    private static final Matrix4f projectionScratch;
    private static final Matrix4f viewScratch;
    private static final Matrix4f inverseProjectionScratch;
    private static final Matrix4f inverseViewScratch;
    private static final ArrayDeque<WavePulse> activeWaves;

    private FragEffectScanRenderer() {
    }

    public static void ping(Vec3d position, float speedMultiplier) {
        FragEffectScanRenderer.ping(position, speedMultiplier, 1.0f, false);
    }

    public static void pingMenuOpen(Vec3d position) {
        activeWaves.removeIf(w -> w.menuOnly);
        FragEffectScanRenderer.ping(position, 2.0f, 0.28f, true);
    }

    public static void ping(Vec3d position, float speedMultiplier, float durationScale, boolean menuOnly) {
        if (position == null) {
            return;
        }
        while (activeWaves.size() >= 4) {
            activeWaves.removeFirst();
        }
        activeWaves.addLast(new WavePulse(position, System.currentTimeMillis(), Math.clamp(speedMultiplier, 0.25f, 2.0f), Math.clamp(durationScale, 0.08f, 1.0f), menuOnly));
    }

    public static boolean isDisabledAfterError() {
        return disabledAfterError;
    }

    public static boolean hasActiveWaves() {
        if (activeWaves.isEmpty()) {
            return false;
        }
        return FragEffectScanRenderer.cleanupExpiredWaves();
    }

    public static void clearMenuWaves() {
        activeWaves.removeIf(w -> w.menuOnly);
        if (activeWaves.isEmpty()) {
            FragEffectScanRenderer.closeDepthCopyTexture();
        }
    }

    public static void clear() {
        activeWaves.clear();
        FragEffectScanRenderer.closeDepthCopyTexture();
    }

    public static void render(Framebuffer renderTarget, Matrix4f projectionMatrix, Matrix4f positionMatrix, Vec3d cameraPos, float speedMultiplier, int baseOuterColor, int baseMidColor, int baseInnerColor, int baseScanlineColor, int flickOuterColor, int flickMidColor, int flickInnerColor, int flickScanlineColor) {
        if (disabledAfterError || activeWaves.isEmpty()) {
            return;
        }
        if (!FragEffectScanRenderer.cleanupExpiredWaves()) {
            return;
        }
        if (pipeline == null) {
            FragEffectScanRenderer.init();
        }
        if (pipeline == null || uniformBuffer == null) {
            return;
        }
        if (renderTarget == null || renderTarget.getColorAttachmentView() == null || renderTarget.getDepthAttachment() == null) {
            return;
        }
        if (!FragEffectScanRenderer.ensureDepthCopyTexture(renderTarget.textureWidth, renderTarget.textureHeight)) {
            return;
        }
        try {
            Matrix4f projection = projectionScratch.set((Matrix4fc)projectionMatrix);
            Matrix4f view = viewScratch.set((Matrix4fc)positionMatrix);
            Matrix4f inverseProjection = inverseProjectionScratch.set((Matrix4fc)projection).invert();
            Matrix4f inverseView = inverseViewScratch.set((Matrix4fc)view).invert();
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(renderTarget.getDepthAttachment(), depthCopyTexture, 0, 0, 0, 0, 0, renderTarget.textureWidth, renderTarget.textureHeight);
            for (WavePulse wavePulse : activeWaves) {
                float growthDuration = FragEffectScanRenderer.scaleDuration(6400.0f, wavePulse.speedMultiplier) * wavePulse.durationScale;
                float baseRadius = FragEffectScanRenderer.computeRadius(wavePulse.startedAt, growthDuration);
                float flickRadius = FragEffectScanRenderer.computeFlickRadius(wavePulse.startedAt, growthDuration, 0.5f);
                float baseProgress = FragEffectScanRenderer.timeProgress(wavePulse.startedAt, growthDuration);
                float baseAlphaProgress = 1.0f - baseProgress;
                float baseWave = Math.min(FragEffectScanRenderer.wave(baseAlphaProgress) * 1.75f, 1.0f);
                FragEffectScanRenderer.renderWave(encoder, renderTarget.getColorAttachmentView(), depthCopyTextureView, inverseProjection, inverseView, cameraPos, wavePulse.center, baseRadius, baseRadius, 30.0f, baseProgress, 0.0f, FragEffectScanRenderer.scaleColor(baseOuterColor, baseWave), FragEffectScanRenderer.scaleColor(baseMidColor, baseWave), FragEffectScanRenderer.scaleColor(baseInnerColor, baseWave), FragEffectScanRenderer.scaleColor(baseScanlineColor, baseWave));
                float flickProgress = FragEffectScanRenderer.timeProgress(wavePulse.startedAt, growthDuration * 0.5f);
                float flickAlphaProgress = 1.0f - flickProgress;
                float flickWave = Math.min(FragEffectScanRenderer.wave(flickAlphaProgress) * 2.0f, 1.0f);
                FragEffectScanRenderer.renderWave(encoder, renderTarget.getColorAttachmentView(), depthCopyTextureView, inverseProjection, inverseView, cameraPos, wavePulse.center, flickRadius, flickRadius / 1.5f, 40.0f, flickProgress, 1.0f, FragEffectScanRenderer.scaleColor(flickOuterColor, flickAlphaProgress), FragEffectScanRenderer.scaleColor(flickMidColor, flickWave), FragEffectScanRenderer.scaleColor(flickInnerColor, flickWave), FragEffectScanRenderer.scaleColor(flickScanlineColor, flickWave));
            }
        }
        catch (Throwable ignored) {
            disabledAfterError = true;
            ignored.printStackTrace();
            FragEffectScanRenderer.closeDepthCopyTexture();
        }
    }

    private static void init() {
        try {
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(PIPELINE_ID).withVertexShader(VERTEX_SHADER).withFragmentShader(FRAGMENT_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withSampler("DepthSampler").withBlend(BlendFunction.ADDITIVE).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withDepthWrite(false).build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:frag_effect_scan_uniforms", 136, 256L);
        }
        catch (Throwable ignored) {
            disabledAfterError = true;
            ignored.printStackTrace();
            pipeline = null;
            uniformBuffer = null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void renderWave(CommandEncoder encoder, GpuTextureView colorTexture, GpuTextureView depthTexture, Matrix4f inverseProjection, Matrix4f inverseView, Vec3d cameraPos, Vec3d center, float radius, float width, float sharpness, float progress, float flick, int outerColor, int midColor, int innerColor, int scanlineColor) {
        GpuBuffer quadBuffer = FullscreenQuadBuffer.getOrCreate();
        if (colorTexture == null || depthTexture == null || quadBuffer == null) {
            return;
        }
        ByteBuffer buffer = MemoryUtil.memAlloc((int)256);
        try {
            FragEffectScanRenderer.putMatrix(buffer, inverseProjection);
            FragEffectScanRenderer.putMatrix(buffer, inverseView);
            FragEffectScanRenderer.putVec4(buffer, (float)cameraPos.x, (float)cameraPos.y, (float)cameraPos.z, radius);
            FragEffectScanRenderer.putVec4(buffer, (float)center.x, (float)center.y, (float)center.z, Math.max(width, 1.0E-4f));
            FragEffectScanRenderer.putColor(buffer, outerColor);
            FragEffectScanRenderer.putColor(buffer, midColor);
            FragEffectScanRenderer.putColor(buffer, innerColor);
            FragEffectScanRenderer.putColor(buffer, scanlineColor);
            FragEffectScanRenderer.putVec4(buffer, sharpness, progress, flick, 0.0f);
            while (buffer.position() < 256) {
                buffer.put((byte)0);
            }
            buffer.flip();
            encoder.writeToBuffer(uniformBuffer.slice(), buffer);
            try (RenderPass pass = encoder.createRenderPass(() -> "cataclysm:frag_effect_scan", colorTexture, OptionalInt.empty());){
                pass.setPipeline(pipeline);
                pass.setVertexBuffer(0, quadBuffer);
                pass.setUniform("Uniforms", uniformBuffer);
                pass.bindTexture("DepthSampler", depthTexture, RenderSampler.nearest());
                pass.draw(0, 6);
            }
        }
        finally {
            MemoryUtil.memFree((Buffer)buffer);
        }
    }

    private static boolean ensureDepthCopyTexture(int width, int height) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        if (depthCopyTexture != null && depthCopyTextureView != null && depthCopyWidth == width && depthCopyHeight == height) {
            return true;
        }
        FragEffectScanRenderer.closeDepthCopyTexture();
        GpuDevice device = RenderSystem.tryGetDevice();
        if (device == null) {
            return false;
        }
        depthCopyTexture = device.createTexture(() -> "cataclysm:frag_effect_depth_copy", 5, TextureFormat.DEPTH32, width, height, 1, 1);
        depthCopyTextureView = device.createTextureView(depthCopyTexture);
        depthCopyWidth = width;
        depthCopyHeight = height;
        return true;
    }

    private static boolean cleanupExpiredWaves() {
        Iterator<WavePulse> iterator = activeWaves.iterator();
        long now = System.currentTimeMillis();
        while (iterator.hasNext()) {
            WavePulse wavePulse = iterator.next();
            float growthDuration = FragEffectScanRenderer.scaleDuration(6400.0f, wavePulse.speedMultiplier) * wavePulse.durationScale;
            if (!((float)(now - wavePulse.startedAt) >= growthDuration)) continue;
            iterator.remove();
        }
        return !activeWaves.isEmpty();
    }

    private static void closeDepthCopyTexture() {
        if (depthCopyTextureView != null) {
            depthCopyTextureView.close();
            depthCopyTextureView = null;
        }
        if (depthCopyTexture != null) {
            depthCopyTexture.close();
            depthCopyTexture = null;
        }
        depthCopyWidth = -1;
        depthCopyHeight = -1;
    }

    private static void putMatrix(ByteBuffer buffer, Matrix4f matrix) {
        buffer.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        buffer.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        buffer.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        buffer.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
    }

    private static void putVec4(ByteBuffer buffer, float x, float y, float z, float w) {
        buffer.putFloat(x).putFloat(y).putFloat(z).putFloat(w);
    }

    private static void putColor(ByteBuffer buffer, int color) {
        buffer.putFloat((float)ColorUtil.getRed(color) / 255.0f);
        buffer.putFloat((float)ColorUtil.getGreen(color) / 255.0f);
        buffer.putFloat((float)ColorUtil.getBlue(color) / 255.0f);
        buffer.putFloat((float)ColorUtil.getAlpha(color) / 255.0f);
    }

    private static int scaleColor(int color, float factor) {
        float clamped = Math.clamp(factor, 0.0f, 1.0f);
        return ColorUtil.rgba(Math.round((float)ColorUtil.getRed(color) * clamped), Math.round((float)ColorUtil.getGreen(color) * clamped), Math.round((float)ColorUtil.getBlue(color) * clamped), Math.round(255.0f * clamped));
    }

    private static float wave(float value) {
        float clamped = Math.clamp(value, 0.0f, 1.0f);
        return clamped > 0.5f ? (1.0f - clamped) * 2.0f : clamped * 2.0f;
    }

    private static float scaleDuration(float duration, float speedMultiplier) {
        float speed = Math.clamp(speedMultiplier, 0.25f, 2.0f);
        return Math.max(280.0f, duration / speed);
    }

    private static float computeRadius(long start, float duration) {
        float progress = FragEffectEasing.quintOut(FragEffectScanRenderer.timeProgress(start, duration));
        return 1.0f + (FragEffectScanRenderer.viewDistance() - 1.0f) * progress;
    }

    private static float computeFlickRadius(long start, float duration, float multiplier) {
        float progress = FragEffectEasing.expoInOut(FragEffectScanRenderer.timeProgress(start, duration * multiplier));
        return 1.0f + (FragEffectScanRenderer.viewDistance() - 1.0f) * progress;
    }

    private static float timeProgress(long start, float duration) {
        return Math.clamp((float)(System.currentTimeMillis() - start) / duration, 0.0f, 1.0f);
    }

    private static float viewDistance() {
        return Math.max(96.0f, (float)((Integer)FragEffectScanRenderer.MINECRAFT.options.getViewDistance().getValue() + 1) * 16.0f);
    }

    static {
        depthCopyWidth = -1;
        depthCopyHeight = -1;
        projectionScratch = new Matrix4f();
        viewScratch = new Matrix4f();
        inverseProjectionScratch = new Matrix4f();
        inverseViewScratch = new Matrix4f();
        activeWaves = new ArrayDeque();
    }

    private record WavePulse(Vec3d center, long startedAt, float speedMultiplier, float durationScale, boolean menuOnly) {
        private WavePulse(Vec3d center, long startedAt, float speedMultiplier) {
            this(center, startedAt, speedMultiplier, 1.0f, false);
        }
    }
}

