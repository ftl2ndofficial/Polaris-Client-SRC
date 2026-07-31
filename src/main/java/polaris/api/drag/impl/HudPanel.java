package polaris.api.drag.impl;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import polaris.api.drag.core.ElementComponent;
import polaris.api.drag.core.ElementManager;
import polaris.api.drag.core.ElementScreen;
import polaris.api.drag.core.HudElement;
import polaris.api.drag.impl.HudRenderCompat;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.impl.visual.Hud;
import polaris.api.settings.bind.KeyBind;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public abstract class HudPanel
implements HudElement {
    protected static final FontType TITLE_FONT = FontType.BOLD;
    protected static final FontType TEXT_FONT = FontType.BOLD;
    protected static final int BG_PRIMARY = ColorUtil.rgba(18, 18, 18, 235);
    protected static final int BG_SECONDARY = ColorUtil.rgba(18, 18, 18, 235);
    protected static final int BORDER_COLOR = ColorUtil.rgba(70, 70, 70, 235);
    protected static final int TEXT_COLOR = ColorUtil.rgba(255, 255, 255, 255);
    protected static final int TEXT_SECONDARY = ColorUtil.rgba(155, 155, 155, 255);
    protected static final int TEXT_TERTIARY = ColorUtil.rgba(165, 165, 165, 255);
    protected static final int BAR_BG = ColorUtil.rgba(45, 45, 45, 255);
    protected static final float CORNER_LARGE = 8.0f;
    protected static final float CORNER_MEDIUM = 5.0f;
    protected static final float CORNER_SMALL = 3.0f;
    protected static final float CORNER_TINY = 2.0f;
    protected static final float OUTLINE_THICKNESS = 0.5f;
    protected static final int MUTED_COLOR = ColorUtil.rgba(155, 155, 155, 215);
    private static final float CONTENT_ANIM = 0.24f;
    private static final String[] ASCII_CHARS = new String[128];
    protected final MinecraftClient mc = MinecraftClient.getInstance();
    protected final ElementComponent drag;
    private final String elementName;
    private float animatedWidth;
    private float animatedHeight;
    private long lastFrameMs = System.currentTimeMillis();
    private final SmoothAnimation contentAnimation = new SmoothAnimation();
    private boolean enabled = true;
    protected static final float ROW_APPEAR = 0.36f;
    protected static final float ROW_LEAVE = 0.28f;
    protected static final float ROW_MOVE = 0.32f;
    protected static final float ROW_SLIDE_IN = 16.0f;
    protected static final float ROW_SLIDE_OUT = 10.0f;
    protected static final float ROW_SPAWN_Y = 12.0f;

    protected static int accentColor() {
        return HudTheme.current().accentColor;
    }

    protected HudPanel(String id, String title, float defaultX, float defaultY, float width, float height) {
        this.elementName = title;
        this.drag = ElementManager.getInstance().register("hud." + id, title, defaultX, defaultY).minimumSize(12.0f, 12.0f);
        this.animatedWidth = width;
        this.animatedHeight = height;
    }

    public String elementName() {
        return this.elementName;
    }

    public void setHudVisible(boolean visible) {
        this.enabled = visible;
        this.drag.visible(visible);
    }

    protected boolean selected() {
        return this.enabled;
    }

    protected void contentVisible(boolean visible) {
        this.drag.visible(this.enabled && visible);
    }

    protected float contentAlpha(boolean targetVisible) {
        this.contentAnimation.update();
        this.contentAnimation.run(targetVisible ? 1.0 : 0.0, 0.24f, targetVisible ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        float alpha = this.contentAnimation.get();
        this.contentVisible(targetVisible || alpha > 0.01f || this.contentAnimation.isAlive());
        return alpha;
    }

    protected boolean editPreview() {
        return this.mc.currentScreen instanceof ChatScreen;
    }

    protected void size(float targetWidth, float targetHeight) {
        float delta = this.deltaSeconds();
        float wSpeed = targetWidth > this.animatedWidth ? 10.0f : 8.0f;
        float hSpeed = targetHeight > this.animatedHeight ? 11.0f : 8.5f;
        this.animatedWidth = HudPanel.smooth(this.animatedWidth, targetWidth, delta, wSpeed);
        this.animatedHeight = HudPanel.smooth(this.animatedHeight, targetHeight, delta, hSpeed);
        if (Math.abs(this.animatedWidth - targetWidth) < 0.2f) {
            this.animatedWidth = targetWidth;
        }
        if (Math.abs(this.animatedHeight - targetHeight) < 0.2f) {
            this.animatedHeight = targetHeight;
        }
        this.drag.size((float)Math.ceil(this.animatedWidth), (float)Math.ceil(this.animatedHeight));
        this.drag.clamp(ElementScreen.current());
    }

    protected static float rowAppearLift(float alpha) {
        float a = Math.max(0.0f, Math.min(1.0f, alpha));
        return (1.0f - a) * 6.0f;
    }

    protected String trimToWidth(String text, FontType font, float size, float width) {
        if (text == null) {
            return "";
        }
        if (Render2D.textWidth(font, text, size) <= width) {
            return text;
        }
        String suffix = "..";
        if (Render2D.textWidth(font, suffix, size) > width) {
            return suffix;
        }
        int low = 0;
        int high = text.length();
        int best = 0;
        while (low <= high) {
            int mid = low + high >>> 1;
            String candidate = text.substring(0, mid) + suffix;
            if (Render2D.textWidth(font, candidate, size) <= width) {
                best = mid;
                low = mid + 1;
                continue;
            }
            high = mid - 1;
        }
        return best <= 0 ? suffix : text.substring(0, best) + suffix;
    }

    protected String formatDurationTicks(int ticks) {
        if (ticks < 0) {
            return "inf";
        }
        int totalSeconds = Math.max(0, ticks / 20);
        return totalSeconds / 60 + ":" + HudPanel.twoDigits(totalSeconds % 60);
    }

    protected static String twoDigits(int value) {
        int safe = Math.max(0, Math.min(99, value));
        return ASCII_CHARS[48 + safe / 10] + ASCII_CHARS[48 + safe % 10];
    }

    protected static String timerText(int ticks) {
        if (ticks < 0) {
            return "**:**";
        }
        int totalSeconds = Math.max(0, ticks / 20);
        int minutes = Math.min(99, totalSeconds / 60);
        int seconds = totalSeconds % 60;
        return HudPanel.twoDigits(minutes) + ":" + HudPanel.twoDigits(seconds);
    }

    protected static String charText(char c) {
        return c < ASCII_CHARS.length ? ASCII_CHARS[c] : Character.toString(c);
    }

    protected String shortBind(KeyBind bind) {
        if (bind == null || !bind.isBound()) {
            return "None";
        }
        return bind.getDisplayName().replace("MOUSE ", "M").replace("L SHIFT", "LSH").replace("R SHIFT", "RSH").replace("L CTRL", "LCT").replace("R CTRL", "RCT").replace("SPACE", "SPC");
    }

    protected static float smooth(float current, float target, float deltaSeconds, float speed) {
        float factor = (float)(1.0 - Math.pow(0.001, Math.max(0.0f, deltaSeconds) * speed));
        return current + (target - current) * factor;
    }

    protected static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    protected static void drawPanel(float x, float y, float width, float height, int alpha, float radius) {
        HudPanel.drawGlow(x, y, width, height, alpha, radius);
        HudPanel.drawBackground(x, y, width, height, alpha, radius);
        HudPanel.drawShine(x, y, width, height, radius, (float)Math.max(0, Math.min(255, alpha)) / 255.0f);
        HudPanel.drawOutline(x, y, width, height, 0.5f, alpha, radius);
    }

    protected static void drawGlow(float x, float y, float width, float height, int alpha, float radius) {
        int layers;
        if (alpha <= 0 || width <= 1.0f || height <= 1.0f) {
            return;
        }
        if (!Hud.isGlowEnabled()) {
            return;
        }
        float glowSize = Hud.themeGlowSize();
        float glowIntensity = Hud.themeGlowIntensity();
        if (glowSize <= 0.01f || glowIntensity <= 0.001f) {
            return;
        }
        int accent = HudPanel.accentColor();
        int aR = accent >> 16 & 0xFF;
        int aG = accent >> 8 & 0xFF;
        int aB = accent & 0xFF;
        float r = HudPanel.themedRadius(radius);
        for (int i = layers = 5; i >= 1; --i) {
            float expand = glowSize * ((float)i / (float)layers);
            float layerAlpha = glowIntensity * (1.0f - (float)(i - 1) / (float)layers) * 0.55f;
            int la = Math.min(255, Math.max(0, Math.round(layerAlpha * 255.0f * ((float)alpha / 255.0f))));
            int color = ColorUtil.rgba(aR, aG, aB, la);
            Render2D.rect(x - expand, y - expand, width + expand * 2.0f, height + expand * 2.0f, r + expand, color);
        }
    }

    protected static void drawShine(float x, float y, float width, float height, float radius, float alpha) {
        if (alpha <= 0.01f || width <= 1.0f || height <= 1.0f) {
            return;
        }
        if (!Hud.isShineEnabled()) {
            return;
        }
        float intensity = Hud.themeShineIntensity();
        if (intensity <= 0.001f) {
            return;
        }
        long period = 3600L;
        float progress = (float)(System.currentTimeMillis() % period) / (float)period;
        float r = HudPanel.themedRadius(radius);
        Render2D.shine(x, y, width, height, r, 1.2f, progress, -1.0f, -1.0f, 0.32f, alpha * intensity, -1);
    }

    protected static void drawBackground(float x, float y, float width, float height, int alpha, float radius) {
        int clampedAlpha = Math.max(0, Math.min(255, alpha));
        HudTheme theme = HudTheme.current();
        int themedAlpha = Math.round((float)clampedAlpha * theme.hudOpacity);
        int color = theme.backgroundWithAlpha(themedAlpha);
        HudRenderCompat.background(x, y, width, height, HudPanel.themedRadius(radius), HudTheme.BLUR_RADIUS, 1.2f, color);
    }

    protected static void drawOutline(float x, float y, float width, float height, float thickness, int alpha, float radius) {
        if (Hud.isGlassMode()) {
            return;
        }
        int outlineAlpha = Math.max(0, Math.min(255, alpha));
        float th = Math.max(thickness, 0.0f);
        if (th <= 0.0f) {
            return;
        }
        int color = HudTheme.current().outlineWithAlpha((int)((float)outlineAlpha * 0.55f));
        Render2D.outline(x, y, width, height, HudPanel.themedRadius(radius), th, color);
    }

    protected static int withAlpha(int baseColor, int alpha) {
        return baseColor & 0xFFFFFF | Math.max(0, Math.min(255, alpha)) << 24;
    }

    protected static void drawPanelHeader(float x, float y, float w, String title, String menuIcon, int alpha) {
        float titleSize = 8.0f;
        float padL = 8.0f;
        float padR = 8.0f;
        float headerH = 20.0f;
        float titleY = y + 6.5f;
        Render2D.text(TEXT_FONT, title, x + padL, titleY, titleSize, HudPanel.withAlpha(TEXT_COLOR, alpha));
        if (menuIcon != null && !menuIcon.isEmpty()) {
            float iconSize = 8.5f;
            float iconW = Render2D.textWidth(FontType.MAINMENUSCREEN, menuIcon, iconSize);
            float iconX = x + w - padR - iconW;
            float iconY = y + (headerH - iconSize) * 0.5f + 0.4f;
            Render2D.text(FontType.MAINMENUSCREEN, menuIcon, iconX, iconY, iconSize, HudPanel.withAlpha(HudPanel.accentColor(), alpha));
        }
        float lineY = y + headerH - 1.0f;
        float lineH = 0.7f;
        int lineA = Math.max(0, Math.min(255, Math.round((float)alpha * 0.14f)));
        Render2D.rect(x, lineY, w, lineH, 0.0f, ColorUtil.rgba(255, 255, 255, lineA));
    }

    protected static void drawIosIndicator(float panelX, float panelY, float panelWidth, float panelHeight, int alpha) {
        float w = Math.min(40.0f, panelWidth * 0.32f);
        float h = 2.2f;
        float x = panelX + (panelWidth - w) / 2.0f;
        float y = panelY + panelHeight - h - 1.5f;
        int color = HudTheme.current().accentWithAlpha(Math.max(0, Math.min(255, alpha)));
        Render2D.rect(x, y, w, h, h / 2.0f, color);
    }

    private float deltaSeconds() {
        long now = System.currentTimeMillis();
        float delta = Math.min(0.1f, Math.max(0.0f, (float)(now - this.lastFrameMs) / 1000.0f));
        this.lastFrameMs = now;
        return delta;
    }

    private static float themedRadius(float fallback) {
        float themeRadius = HudTheme.current().hudRounding;
        return themeRadius <= 0.0f ? fallback : themeRadius;
    }

    static {
        for (int i = 0; i < ASCII_CHARS.length; ++i) {
            HudPanel.ASCII_CHARS[i] = Character.toString((char)i);
        }
    }
}

