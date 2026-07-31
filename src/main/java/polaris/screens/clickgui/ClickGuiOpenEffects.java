package polaris.screens.clickgui;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.joml.Matrix4f;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.misc.ClickGuiModule;
import polaris.api.module.impl.visual.frageffect.FragEffectScanRenderer;
import polaris.manager.Manager;
import polaris.utils.render.RenderCompatibility;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.post.holoblur.HoloBlurRenderer;
import polaris.utils.render.ui.Render2D;

public final class ClickGuiOpenEffects {
    public static final float CAMERA_MODIFIER = 4.0f;
    public static final float OPEN_SCALE_START = 0.5f;
    public static final int DARKNESS_MAX_ALPHA = 128;
    private static final float SCAN_SPEED = 2.0f;
    private static float backdropProgress;
    private static float backdropCenterX;
    private static float backdropCenterY;
    private static long backdropFrameMs;

    private ClickGuiOpenEffects() {
    }

    public static ClickGuiModule module() {
        ModuleManager modules = Manager.getModules();
        if (modules == null) {
            return null;
        }
        return modules.getByType(ClickGuiModule.class).orElse(null);
    }

    public static boolean openScaleEnabled() {
        ClickGuiModule m = ClickGuiOpenEffects.module();
        return m == null || Boolean.TRUE.equals(m.openScaleSetting().getValue());
    }

    public static boolean openDarknessEnabled() {
        ClickGuiModule m = ClickGuiOpenEffects.module();
        return m == null || Boolean.TRUE.equals(m.openDarknessSetting().getValue());
    }

    public static boolean openCameraEnabled() {
        ClickGuiModule m = ClickGuiOpenEffects.module();
        return m == null || Boolean.TRUE.equals(m.openCameraSetting().getValue());
    }

    public static void reportBackdrop(float progress) {
        backdropProgress = ClickGuiOpenEffects.clamp01(progress);
        backdropFrameMs = System.currentTimeMillis();
    }

    public static void captureBackdropCenter() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null || mc.mouse == null) {
            backdropCenterX = 0.5f;
            backdropCenterY = 0.5f;
            return;
        }
        int w = mc.getWindow().getWidth();
        int h = mc.getWindow().getHeight();
        backdropCenterX = w <= 0 ? 0.5f : ClickGuiOpenEffects.clamp01((float)(mc.mouse.getX() / (double)w));
        backdropCenterY = h <= 0 ? 0.5f : ClickGuiOpenEffects.clamp01((float)(mc.mouse.getY() / (double)h));
    }

    public static void renderBackdrop() {
        ClickGuiModule module = ClickGuiOpenEffects.module();
        if (module == null || !module.isHologramBackground() || HoloBlurRenderer.isDisabledAfterError()) {
            return;
        }
        if (System.currentTimeMillis() - backdropFrameMs > 120L || backdropProgress <= 0.01f) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null || mc.mouse == null) {
            return;
        }
        int w = mc.getWindow().getWidth();
        int h = mc.getWindow().getHeight();
        float mouseX = w <= 0 ? 0.5f : ClickGuiOpenEffects.clamp01((float)(mc.mouse.getX() / (double)w));
        float mouseY = h <= 0 ? 0.5f : ClickGuiOpenEffects.clamp01((float)(mc.mouse.getY() / (double)h));
        float time = (float)(System.currentTimeMillis() % 3600000L) / 1000.0f;
        HoloBlurRenderer.apply(mouseX, mouseY, backdropProgress, backdropCenterX, backdropCenterY, time, module.holoShaderParams(backdropProgress));
    }

    public static boolean hologramBackdropActive() {
        ClickGuiModule module = ClickGuiOpenEffects.module();
        return module != null && module.isHologramBackground() && !HoloBlurRenderer.isDisabledAfterError();
    }

    public static boolean moduleAppearEnabled() {
        ClickGuiModule m = ClickGuiOpenEffects.module();
        return m == null || Boolean.TRUE.equals(m.moduleAppearSetting().getValue());
    }

    public static boolean openScanEnabled() {
        ClickGuiModule m = ClickGuiOpenEffects.module();
        return m != null && Boolean.TRUE.equals(m.openScanSetting().getValue());
    }

    public static void onGuiOpening() {
        if (ClickGuiOpenEffects.openScanEnabled()) {
            ClientPlayerEntity player;
            MinecraftClient mc = MinecraftClient.getInstance();
            ClientPlayerEntity clientPlayerEntity2 = player = mc != null ? mc.player : null;
            if (player != null && !RenderCompatibility.shouldDisableFragEffectScanShader() && !FragEffectScanRenderer.isDisabledAfterError()) {
                Vec3d center = player.getEntityPos().add(0.0, 0.12, 0.0);
                FragEffectScanRenderer.pingMenuOpen(center);
            }
        } else {
            FragEffectScanRenderer.clearMenuWaves();
        }
    }

    public static void onGuiClosing() {
        FragEffectScanRenderer.clearMenuWaves();
    }

    public static void renderScanIfNeeded(Framebuffer target, Matrix4f projection, Matrix4f view, Vec3d cameraPos) {
        if (RenderCompatibility.shouldDisableFragEffectScanShader() || FragEffectScanRenderer.isDisabledAfterError()) {
            return;
        }
        if (!FragEffectScanRenderer.hasActiveWaves()) {
            return;
        }
        int accent = HudTheme.current().accentColor;
        int outer = ClickGuiOpenEffects.lighten(accent, 0.45f);
        int mid = ClickGuiOpenEffects.lighten(accent, 0.18f);
        int inner = ClickGuiOpenEffects.darken(accent, 0.18f);
        int scanline = ClickGuiOpenEffects.lighten(accent, 0.6f);
        int flickOuter = ClickGuiOpenEffects.lighten(accent, 0.7f);
        int flickMid = ColorUtil.interpolateColor(accent, ColorUtil.WHITE, 0.28f);
        int flickInner = ClickGuiOpenEffects.darken(accent, 0.08f);
        int flickScan = ClickGuiOpenEffects.darken(accent, 0.35f);
        FragEffectScanRenderer.render(target, projection, view, cameraPos, 2.0f, outer, mid, inner, scanline, flickOuter, flickMid, flickInner, flickScan);
    }

    private static int lighten(int color, float amount) {
        float c = Math.max(0.0f, Math.min(1.0f, amount));
        int r = ColorUtil.getRed(color);
        int g = ColorUtil.getGreen(color);
        int b = ColorUtil.getBlue(color);
        return ColorUtil.rgba(Math.round((float)r + (float)(255 - r) * c), Math.round((float)g + (float)(255 - g) * c), Math.round((float)b + (float)(255 - b) * c), 255);
    }

    private static int darken(int color, float amount) {
        float c = Math.max(0.0f, Math.min(1.0f, amount));
        return ColorUtil.rgba(Math.round((float)ColorUtil.getRed(color) * (1.0f - c)), Math.round((float)ColorUtil.getGreen(color) * (1.0f - c)), Math.round((float)ColorUtil.getBlue(color) * (1.0f - c)), 255);
    }

    public static float openScale(float progress) {
        float p = ClickGuiOpenEffects.clamp01(progress);
        if (!ClickGuiOpenEffects.openScaleEnabled()) {
            return 1.0f;
        }
        return 0.5f + 0.5f * p;
    }

    public static int darknessAlpha(float progress) {
        if (!ClickGuiOpenEffects.openDarknessEnabled()) {
            return 0;
        }
        float p = ClickGuiOpenEffects.clamp01(progress);
        float ease = p * p * (3.0f - 2.0f * p);
        return Math.round(128.0f * ease);
    }

    public static void renderDarkness(float progress, float width, float height) {
        int alpha = ClickGuiOpenEffects.darknessAlpha(progress);
        if (ClickGuiOpenEffects.hologramBackdropActive()) {
            alpha = Math.round(14.0f * ClickGuiOpenEffects.clamp01(progress));
        }
        if (alpha <= 1) {
            return;
        }
        Render2D.rect(-5.0f, -5.0f, width + 10.0f, height + 10.0f, 0.0f, ColorUtil.rgba(0, 0, 0, alpha));
    }

    public static float[] captureLook() {
        ClientPlayerEntity player;
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity clientPlayerEntity2 = player = mc != null ? mc.player : null;
        if (player == null) {
            return new float[]{0.0f, 0.0f};
        }
        return new float[]{player.getYaw(), player.getPitch()};
    }

    public static float cameraOffsetX(float baseYaw) {
        ClientPlayerEntity player;
        if (!ClickGuiOpenEffects.openCameraEnabled()) {
            return 0.0f;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity clientPlayerEntity2 = player = mc != null ? mc.player : null;
        if (player == null) {
            return 0.0f;
        }
        return (baseYaw - player.getYaw()) * 4.0f;
    }

    public static float cameraOffsetY(float basePitch) {
        ClientPlayerEntity player;
        if (!ClickGuiOpenEffects.openCameraEnabled()) {
            return 0.0f;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        ClientPlayerEntity clientPlayerEntity2 = player = mc != null ? mc.player : null;
        if (player == null) {
            return 0.0f;
        }
        return (basePitch - player.getPitch()) * 4.0f;
    }

    public static double unprojectX(double mouseX, float camX, float centerX, float scale) {
        float s = scale <= 1.0E-4f ? 1.0f : scale;
        return (mouseX - (double)camX - (double)centerX) / (double)s + (double)centerX;
    }

    public static double unprojectY(double mouseY, float camY, float centerY, float scale) {
        float s = scale <= 1.0E-4f ? 1.0f : scale;
        return (mouseY - (double)camY - (double)centerY) / (double)s + (double)centerY;
    }

    private static float clamp01(float v) {
        if (v < 0.0f) {
            return 0.0f;
        }
        if (v > 1.0f) {
            return 1.0f;
        }
        return v;
    }

    static {
        backdropCenterX = 0.5f;
        backdropCenterY = 0.5f;
    }
}

