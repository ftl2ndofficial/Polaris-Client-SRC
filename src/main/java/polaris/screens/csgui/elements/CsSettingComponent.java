package polaris.screens.csgui.elements;

import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.csgui.elements.CsBindSetting;
import polaris.screens.csgui.elements.CsBooleanSetting;
import polaris.screens.csgui.elements.CsButtonSetting;
import polaris.screens.csgui.elements.CsColorSetting;
import polaris.screens.csgui.elements.CsModeSetting;
import polaris.screens.csgui.elements.CsMultiModeSetting;
import polaris.screens.csgui.elements.CsNumberSetting;
import polaris.screens.csgui.elements.CsStringSetting;
import polaris.screens.csgui.elements.SimpleLinearAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public abstract class CsSettingComponent<T extends Setting<?>> {
    protected final T setting;
    protected float width;
    protected float height;
    protected final SimpleLinearAnimation hoverAnimation = new SimpleLinearAnimation(150L);
    protected final SimpleLinearAnimation visibilityAnim = new SimpleLinearAnimation(300L);
    protected boolean lastVisible = true;
    protected boolean visibilityInit = false;
    public static boolean suppressVisibilityAnim = false;
    private static int suppressFramesRemaining = 0;
    public static CsSettingComponent<?> listeningBooleanComp = null;
    public static CsSettingComponent<?> listeningBindComp = null;
    public static int themeAccent = -8866561;
    public static float layoutScale = 1.0f;
    protected static final long MARQUEE_PAUSE_MS = 3000L;
    protected static final float MARQUEE_SPEED_PX_PER_SEC = 28.0f;
    protected static final float MARQUEE_GAP = 24.0f;
    protected long hoverStartTime = 0L;
    protected boolean wasHovered = false;
    public static final String ICON_BOOLEAN = "Z";
    public static final String ICON_NUMBER = "H";
    public static final String ICON_MODE = "b";
    public static final String ICON_MULTI = "I";
    public static final String ICON_BIND = "a";
    public static final String ICON_STRING = "S";
    public static final String ICON_COLOR = "R";
    public static final String ICON_BUTTON = "U";
    protected static final float SETTING_ICON_SIZE = 8.0f;
    protected static final float SETTING_ICON_GAP = 3.0f;
    protected static final float SETTING_ROW_PAD = 2.5f;
    protected static final float BIND_ICON_SIZE = 7.0f;

    public static void requestSuppressVisibility(int frames) {
        suppressFramesRemaining = Math.max(suppressFramesRemaining, frames);
        suppressVisibilityAnim = true;
    }

    public static void tickSuppressVisibility() {
        if (suppressFramesRemaining > 0 && --suppressFramesRemaining <= 0) {
            suppressVisibilityAnim = false;
        }
    }

    public static void setLayoutScale(float scale) {
        if (!Float.isFinite(scale) || scale <= 0.0f) {
            layoutScale = 1.0f;
            return;
        }
        layoutScale = Math.max(0.5f, Math.min(2.0f, scale));
    }

    public static float sc(float value) {
        return value * layoutScale;
    }

    public static int themeAccent(int alpha) {
        return CsSettingComponent.withAlpha(themeAccent, alpha);
    }

    protected CsSettingComponent(T setting, float width) {
        this.setting = setting;
        this.width = width;
        this.height = 16.0f;
    }

    public T getSetting() {
        return this.setting;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return this.height;
    }

    public static CsSettingComponent<?> create(Setting<?> setting, float width) {
        return switch (setting.getType()) {
            default -> throw new MatchException(null, null);
            case SettingType.BOOLEAN -> new CsBooleanSetting((BooleanSetting)setting, width);
            case SettingType.NUMBER -> new CsNumberSetting((NumberSetting)setting, width);
            case SettingType.MODE -> new CsModeSetting((ModeSetting)setting, width);
            case SettingType.MULTI_MODE -> new CsMultiModeSetting((MultiModeSetting)setting, width);
            case SettingType.BIND -> new CsBindSetting((BindSetting)setting, width);
            case SettingType.STRING -> new CsStringSetting((StringSetting)setting, width);
            case SettingType.COLOR -> new CsColorSetting((ColorSetting)setting, width);
            case SettingType.BUTTON -> new CsButtonSetting((ButtonSetting)setting, width);
        };
    }

    public abstract void draw(float var1, float var2, int var3, int var4, int var5);

    public abstract void mouseClicked(double var1, double var3, int var5, float var6, float var7);

    public boolean hovered(float x, float y, int mouseX, int mouseY) {
        return (float)mouseX >= x && (float)mouseX <= x + this.width && (float)mouseY >= y && (float)mouseY <= y + this.height;
    }

    public static float textWidth(FontType font, String text, float size) {
        return Render2D.textWidth(font, text, size);
    }

    protected float iconSize() {
        return CsSettingComponent.sc(8.0f);
    }

    protected float iconGap() {
        return CsSettingComponent.sc(3.0f);
    }

    protected float rowPad() {
        return CsSettingComponent.sc(2.5f);
    }

    protected float bindIconSize() {
        return CsSettingComponent.sc(7.0f);
    }

    protected float contentX(float x) {
        return x + this.rowPad() + this.iconSize() + this.iconGap();
    }

    protected float contentWidth() {
        return Math.max(CsSettingComponent.sc(8.0f), this.width - (this.rowPad() + this.iconSize() + this.iconGap()) - this.rowPad());
    }

    protected void drawSettingIcon(String icon, float x, float y, float rowH, int alpha) {
        this.drawSettingIcon(icon, x, y, rowH, alpha, this.iconSize());
    }

    protected void drawSettingIcon(String icon, float x, float y, float rowH, int alpha, float size) {
        this.drawSettingIcon(icon, x, y, rowH, alpha, size, FontType.MAINMENUSCREEN);
    }

    protected void drawSettingIcon(String icon, float x, float y, float rowH, int alpha, float size, FontType font) {
        float iy = y + (rowH - size) * 0.5f + CsSettingComponent.sc(1.0f);
        int col = CsSettingComponent.withAlpha(-7696744, alpha);
        Render2D.text(font, icon, x + this.rowPad(), iy, size, col);
    }

    protected static void drawClippedText(FontType font, String text, float x, float y, float maxW, float size, int color) {
        if (text == null || text.isEmpty() || maxW <= 2.0f) {
            return;
        }
        float tw = CsSettingComponent.textWidth(font, text, size);
        if (tw <= maxW) {
            Render2D.text(font, text, x, y, size, color);
            return;
        }
        String ell = "\u2026";
        float ew = CsSettingComponent.textWidth(font, ell, size);
        if (ew >= maxW) {
            return;
        }
        String cut = text;
        while (cut.length() > 1 && CsSettingComponent.textWidth(font, cut, size) + ew > maxW) {
            cut = cut.substring(0, cut.length() - 1);
        }
        Render2D.text(font, cut + ell, x, y, size, color);
    }

    protected static float drawKeycap(String key, float right, float midY, int alpha, boolean accented, boolean listening) {
        String display = listening ? "..." : (key == null || key.isEmpty() || key.equalsIgnoreCase("NONE") || key.equalsIgnoreCase("None") ? "\u2014" : key);
        float textSize = CsSettingComponent.sc(8.0f);
        float padX = CsSettingComponent.sc(5.0f);
        float boxH = CsSettingComponent.sc(14.0f);
        float tw = CsSettingComponent.textWidth(FontType.INTER_SEMI, display, textSize);
        float boxW = Math.max(boxH, tw + padX * 2.0f);
        float boxX = right - boxW;
        float boxY = midY - boxH * 0.5f;
        float radius = CsSettingComponent.sc(3.5f);
        boolean empty = display.equals("\u2014");
        int bg = listening ? CsSettingComponent.themeAccent(Math.round((float)alpha * 0.88f)) : (accented ? CsSettingComponent.themeAccent(Math.round((float)alpha * 0.5f)) : CsSettingComponent.rgba(255, 255, 255, Math.round((float)alpha * 0.08f)));
        Render2D.rect(boxX, boxY, boxW, boxH, radius, bg);
        int outlineCol = listening ? CsSettingComponent.rgba(255, 255, 255, Math.round((float)alpha * 0.55f)) : CsSettingComponent.rgba(255, 255, 255, Math.round((float)alpha * (empty ? 0.28f : 0.22f)));
        Render2D.outline(boxX, boxY, boxW, boxH, radius, 1.0f, outlineCol);
        int tc = listening || accented ? CsSettingComponent.rgba(255, 255, 255, alpha) : (empty ? CsSettingComponent.withAlpha(-8749432, alpha) : CsSettingComponent.withAlpha(-3091750, alpha));
        Render2D.text(FontType.INTER_SEMI, display, boxX + (boxW - tw) * 0.5f, boxY + (boxH - textSize) * 0.5f, textSize, tc);
        return boxW;
    }

    protected void drawAnimatedSettingText(FontType font, String text, float x, float y, float availableWidth, float size, int color) {
        float textW = CsSettingComponent.textWidth(font, text, size);
        if (textW <= availableWidth) {
            Render2D.text(font, text, x, y, size, color);
            return;
        }
        float offset = this.getMarqueeOffset(textW, availableWidth);
        Render2D.pushScissor(null, x, y, availableWidth, size * 1.5f);
        Render2D.text(font, text, x - offset, y, size, color);
        if (offset > 0.0f) {
            Render2D.text(font, text, x - offset + textW + 24.0f, y, size, color);
        }
        Render2D.popScissor(null);
    }

    protected float getMarqueeOffset(float textWidth, float availableWidth) {
        if (textWidth <= availableWidth) {
            return 0.0f;
        }
        long elapsed = System.currentTimeMillis() - this.hoverStartTime;
        if (elapsed < 3000L) {
            return 0.0f;
        }
        float scrollTime = (float)(elapsed - 3000L) / 1000.0f;
        float totalScroll = textWidth + 24.0f;
        float offset = scrollTime * 28.0f;
        return offset % totalScroll;
    }

    public void updateHoverState(boolean hovered) {
        if (hovered) {
            this.hoverAnimation.show();
            if (!this.wasHovered) {
                this.wasHovered = true;
                this.hoverStartTime = System.currentTimeMillis();
            }
        } else {
            this.hoverAnimation.hide();
            this.wasHovered = false;
        }
    }

    public void updateVisibility(boolean visible) {
        if (!this.visibilityInit) {
            this.visibilityInit = true;
            this.lastVisible = visible;
            if (suppressVisibilityAnim) {
                this.visibilityAnim.setImmediate(visible);
            } else if (visible) {
                this.visibilityAnim.show();
            } else {
                this.visibilityAnim.hide();
            }
            return;
        }
        if (visible != this.lastVisible) {
            this.lastVisible = visible;
            if (suppressVisibilityAnim) {
                this.visibilityAnim.setImmediate(visible);
            } else if (visible) {
                this.visibilityAnim.show();
            } else {
                this.visibilityAnim.hide();
            }
        }
    }

    public float getVisibilityAlpha() {
        return this.visibilityAnim.getProgress();
    }

    public static int rgba(int r, int g, int b, int a) {
        return ColorUtil.rgba(r, g, b, a);
    }

    public static int withAlpha(int color, int alpha) {
        return ColorUtil.withAlpha(color, alpha);
    }

    public static int scaleAlpha(int color, float alphaMultiplier) {
        return ColorUtil.scaleAlpha(color, alphaMultiplier);
    }

    public static int blend(int first, int second, float factor) {
        return ColorUtil.lerpColor(first, second, factor);
    }

    protected static void drawCheckMark(float boxX, float boxY, float boxW, float boxH, int color) {
        float minSide = Math.min(boxW, boxH);
        if (minSide < 4.0f) {
            return;
        }
        float x1 = boxX + boxW * 0.22f;
        float y1 = boxY + boxH * 0.52f;
        float x2 = boxX + boxW * 0.42f;
        float y2 = boxY + boxH * 0.7f;
        float x3 = boxX + boxW * 0.78f;
        float y3 = boxY + boxH * 0.3f;
        float thickness = Math.max(1.35f, minSide * 0.16f);
        CsSettingComponent.drawThickSegment(x1, y1, x2, y2, thickness, color);
        CsSettingComponent.drawThickSegment(x2, y2, x3, y3, thickness, color);
    }

    private static void drawThickSegment(float x1, float y1, float x2, float y2, float thickness, int color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float len = (float)Math.sqrt(dx * dx + dy * dy);
        if (len < 0.01f) {
            return;
        }
        int steps = Math.max(8, Math.round(len * 2.2f));
        float r = thickness * 0.5f;
        for (int i = 0; i <= steps; ++i) {
            float t = (float)i / (float)steps;
            float px = x1 + dx * t;
            float py = y1 + dy * t;
            Render2D.rect(px - r, py - r, thickness, thickness, r, color);
        }
    }
}

