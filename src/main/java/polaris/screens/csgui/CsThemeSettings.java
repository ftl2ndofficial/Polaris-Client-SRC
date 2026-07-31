package polaris.screens.csgui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import polaris.api.drag.impl.HudTheme;
import polaris.screens.csgui.CsMenuAssets;
import polaris.screens.csgui.CsStyle;
import polaris.theme.ThemeManager;
import polaris.theme.ThemePreset;
import polaris.theme.ThemeState;
import polaris.theme.ThemeStyle;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsThemeSettings {
    private static final FontType FONT = FontType.INTER_SEMI;
    private static final FontType FONT_BOLD = FontType.INTER_BOLD;
    private static final Color[] BG_SWATCHES = new Color[]{new Color(7, 7, 9), new Color(12, 12, 16), new Color(15, 15, 18), new Color(18, 20, 28), new Color(22, 24, 32), new Color(28, 28, 34)};
    private static final float CARD_R_BASE = 8.0f;
    private static final float GAP_BASE = 7.0f;
    private static final float PRESET_H_BASE = 34.0f;
    private static final float SWATCH_BASE = 15.0f;
    private float s = 1.0f;
    private float scroll;
    private float targetScroll;
    private float contentH;
    private float pendingScroll = -1.0f;
    private float viewX;
    private float viewY;
    private float viewW;
    private float viewH;
    private final List<HitPreset> presetHits = new ArrayList<HitPreset>();
    private final List<HitRect> actionHits = new ArrayList<HitRect>();
    private final List<HitBg> bgHits = new ArrayList<HitBg>();
    private final float[] sliderX = new float[7];
    private final float[] sliderY = new float[7];
    private final float[] sliderW = new float[7];
    private float modeBlurX;
    private float modeGlassX;
    private float modeY;
    private float modeW;
    private float modeH;
    private float palX;
    private float palY;
    private float palW;
    private float palH;
    private float hueX;
    private float hueW;
    private float shineX;
    private float shineY;
    private float shineW;
    private float shineH;
    private float glowX;
    private float glowY;
    private float glowW;
    private float glowH;
    private int draggingSlider = -1;
    private boolean draggingPalette;
    private boolean draggingHue;

    private float u(float v) {
        return v * this.s;
    }

    private float cardR() {
        return this.u(8.0f);
    }

    private float gap() {
        return this.u(7.0f);
    }

    private float presetH() {
        return this.u(34.0f);
    }

    private float swatch() {
        return this.u(15.0f);
    }

    public void reset() {
        this.targetScroll = 0.0f;
        this.scroll = 0.0f;
        this.mouseReleased();
    }

    public float getScroll() {
        return this.targetScroll;
    }

    public void setScroll(float value) {
        this.scroll = this.targetScroll = Math.max(0.0f, value);
        this.pendingScroll = this.scroll > 0.0f ? this.scroll : -1.0f;
    }

    public void mouseReleased() {
        this.draggingSlider = -1;
        this.draggingPalette = false;
        this.draggingHue = false;
    }

    public boolean mouseScrolled(double amount) {
        this.pendingScroll = -1.0f;
        this.targetScroll = Math.max(0.0f, this.targetScroll - (float)amount * this.u(28.0f));
        return true;
    }

    public void render(DrawContext g, float x, float y, float w, float h, float alpha, float scale, int mouseX, int mouseY) {
        float sx;
        this.s = Math.max(0.5f, Math.min(2.0f, scale));
        ThemeManager tm = ThemeManager.get();
        ThemeState state = tm.active();
        this.viewX = x;
        this.viewY = y;
        this.viewW = w;
        this.viewH = h;
        if (this.contentH > 0.0f) {
            float maxScroll = Math.max(0.0f, this.contentH - h);
            if (this.pendingScroll >= 0.0f) {
                this.targetScroll = this.scroll = Math.min(this.pendingScroll, maxScroll);
                this.pendingScroll = -1.0f;
            }
            this.targetScroll = Math.max(0.0f, Math.min(this.targetScroll, maxScroll));
        }
        this.scroll = Math.abs(this.targetScroll - this.scroll) < 0.15f ? this.targetScroll : (this.scroll += (this.targetScroll - this.scroll) * 0.22f);
        if (this.draggingPalette) {
            this.applyPalette(mouseX, mouseY);
            state = tm.active();
        } else if (this.draggingHue) {
            this.applyHue(mouseY);
            state = tm.active();
        } else if (this.draggingSlider >= 0) {
            this.applySlider(this.draggingSlider, mouseX);
            state = tm.active();
        }
        for (int i = 0; i < this.sliderX.length; ++i) {
            this.sliderX[i] = -9999.0f;
            this.sliderY[i] = -9999.0f;
            this.sliderW[i] = 0.0f;
        }
        this.presetHits.clear();
        this.actionHits.clear();
        this.bgHits.clear();
        Render2D.pushScissor(g, x, y, Math.max(1.0f, w), Math.max(1.0f, h));
        float cy = y - this.scroll;
        float cardW = w;
        Render2D.rect(x + this.u(2.0f), cy + this.u(2.0f), this.u(2.5f), this.u(13.0f), this.u(1.2f), CsStyle.accentAlpha(CsThemeSettings.accent(), 235, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 235, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 70, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 70, alpha));
        float badgeIcon = this.u(13.0f);
        CsMenuAssets.icon("cataclysm:icons/menu/new/brush.png", x + this.u(10.0f), cy + this.u(2.0f), badgeIcon, ColorUtil.withAlpha(CsThemeSettings.accent(), Math.round(230.0f * alpha)));
        Render2D.text(FONT_BOLD, "\u0422\u0435\u043c\u044b", x + this.u(10.0f) + badgeIcon + this.u(6.0f), cy + this.u(3.0f), this.u(11.0f), CsThemeSettings.text(alpha));
        Render2D.text(FONT, "\u041f\u0440\u0435\u0441\u0435\u0442\u044b \u0438 live-\u0440\u0435\u0434\u0430\u043a\u0442\u043e\u0440", x + this.u(10.0f), cy + this.u(20.0f), this.u(9.5f), CsThemeSettings.muted(alpha));
        CsStyle.divider(x + this.u(2.0f), cy + this.u(34.0f), cardW - this.u(4.0f), alpha);
        List<ThemePreset> builtins = tm.builtins();
        float presetsH = this.u(28.0f) + (float)builtins.size() * (this.presetH() + this.u(4.0f)) + this.u(8.0f);
        this.drawCard(x, cy += this.u(40.0f), cardW, presetsH, alpha, false);
        this.label(x + this.u(10.0f), cy + this.u(8.0f), "\u041f\u0440\u0435\u0441\u0435\u0442\u044b", alpha);
        this.hint(x + this.u(10.0f), cy + this.u(20.0f), "\u041b\u041a\u041c \u2014 \u043f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c", alpha);
        float rowY = cy + this.u(34.0f);
        for (ThemePreset p : builtins) {
            this.drawPresetRow(x + this.u(8.0f), rowY, cardW - this.u(16.0f), p, tm.activePresetId(), alpha);
            rowY += this.presetH() + this.u(4.0f);
        }
        List<ThemePreset> customs = tm.customs();
        float customBody = (float)Math.max(1, customs.size()) * (this.presetH() + this.u(4.0f));
        float customH = this.u(28.0f) + customBody + this.u(8.0f);
        this.drawCard(x, cy += presetsH + this.gap(), cardW, customH, alpha, false);
        this.label(x + this.u(10.0f), cy + this.u(8.0f), "\u0421\u0432\u043e\u0438 \u0442\u0435\u043c\u044b", alpha);
        this.hint(x + this.u(10.0f), cy + this.u(20.0f), customs.isEmpty() ? "\u0421\u043e\u0445\u0440\u0430\u043d\u0438 \u0442\u0435\u043a\u0443\u0449\u0443\u044e \u0432 \u0440\u0435\u0434\u0430\u043a\u0442\u043e\u0440\u0435" : "\u041b\u041a\u041c \u2014 \u043f\u0440\u0438\u043c\u0435\u043d\u0438\u0442\u044c \u00b7 \u041f\u041a\u041c \u2014 \u0443\u0434\u0430\u043b\u0438\u0442\u044c", alpha);
        rowY = cy + this.u(34.0f);
        if (customs.isEmpty()) {
            Render2D.text(FONT, "\u041f\u043e\u043a\u0430 \u043f\u0443\u0441\u0442\u043e", x + this.u(12.0f), rowY + this.u(8.0f), this.u(9.0f), CsThemeSettings.muted(alpha));
        } else {
            for (ThemePreset p : customs) {
                this.drawPresetRow(x + this.u(8.0f), rowY, cardW - this.u(16.0f), p, tm.activePresetId(), alpha);
                rowY += this.presetH() + this.u(4.0f);
            }
        }
        float actH = this.u(40.0f);
        this.drawCard(x, cy += customH + this.gap(), cardW, actH, alpha, false);
        float btnW = (cardW - this.u(28.0f)) * 0.5f;
        float btnY = cy + this.u(10.0f);
        float btnH = this.u(20.0f);
        float saveX = x + this.u(10.0f);
        float resetX = saveX + btnW + this.u(8.0f);
        this.drawAction(saveX, btnY, btnW, btnH, "\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c", true, alpha);
        this.drawAction(resetX, btnY, btnW, btnH, "\u0421\u0431\u0440\u043e\u0441", false, alpha);
        HitRect save = new HitRect();
        save.x = saveX;
        save.y = btnY;
        save.w = btnW;
        save.h = btnH;
        save.action = 0;
        HitRect reset = new HitRect();
        reset.x = resetX;
        reset.y = btnY;
        reset.w = btnW;
        reset.h = btnH;
        reset.action = 1;
        this.actionHits.add(save);
        this.actionHits.add(reset);
        boolean glass = state.style == ThemeStyle.GLASS;
        float editorH = this.estimateEditorHeight(glass);
        this.drawCard(x, cy += actH + this.gap(), cardW, editorH, alpha, true);
        float ey = cy + this.u(10.0f);
        float innerX = x + this.u(10.0f);
        float innerW = cardW - this.u(20.0f);
        this.label(innerX, ey, "\u0420\u0435\u0434\u0430\u043a\u0442\u043e\u0440", alpha);
        this.hint(innerX, ey += this.u(16.0f), "\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b", alpha);
        this.modeH = this.u(18.0f);
        this.modeY = ey += this.u(12.0f);
        this.modeW = (innerW - this.u(8.0f)) * 0.5f;
        this.modeBlurX = innerX;
        this.modeGlassX = this.modeBlurX + this.modeW + this.u(8.0f);
        this.drawSeg(this.modeBlurX, this.modeY, this.modeW, this.modeH, "\u0411\u043b\u044e\u0440", !glass, alpha);
        this.drawSeg(this.modeGlassX, this.modeY, this.modeW, this.modeH, "\u0421\u0442\u0435\u043a\u043b\u043e", glass, alpha);
        this.label(innerX, ey += this.modeH + this.u(12.0f), "\u0410\u043a\u0446\u0435\u043d\u0442", alpha);
        ey += this.u(14.0f);
        float hueBar = this.u(12.0f);
        float gap = this.u(6.0f);
        this.palW = Math.max(this.u(40.0f), innerW - hueBar - gap);
        this.palH = this.u(72.0f);
        this.palX = innerX;
        this.palY = ey;
        this.hueX = this.palX + this.palW + gap;
        this.hueW = hueBar;
        this.drawPalette(state.accent, alpha);
        this.label(innerX, ey += this.palH + this.u(12.0f), "\u0424\u043e\u043d", alpha);
        ey += this.u(14.0f);
        for (int i = 0; i < BG_SWATCHES.length && !((sx = innerX + (float)i * (this.swatch() + this.u(5.0f))) + this.swatch() > innerX + innerW); ++i) {
            boolean sel = CsThemeSettings.colorsClose(BG_SWATCHES[i], state.background);
            if (sel) {
                CsStyle.glow(sx, ey, this.swatch(), this.swatch(), 4.0f, CsThemeSettings.accent(), 1.0f, alpha);
            }
            Render2D.rect(sx, ey, this.swatch(), this.swatch(), 4.0f, CsThemeSettings.withAlpha(BG_SWATCHES[i].getRGB() | 0xFF000000, alpha));
            Render2D.rect(sx, ey, this.swatch(), this.swatch() * 0.5f, 4.0f, 4.0f, 0.0f, 0.0f, ColorUtil.rgba(255, 255, 255, Math.round(30.0f * alpha)), ColorUtil.rgba(255, 255, 255, Math.round(30.0f * alpha)), ColorUtil.rgba(255, 255, 255, 0), ColorUtil.rgba(255, 255, 255, 0));
            if (sel) {
                Render2D.outline(sx, ey, this.swatch(), this.swatch(), 4.0f, 1.3f, ColorUtil.withAlpha(CsThemeSettings.accent(), Math.round(245.0f * alpha)));
                CsMenuAssets.iconCentered("cataclysm:icons/menu/new/checkmark.png", sx + this.swatch() * 0.5f, ey + this.swatch() * 0.5f, 8.0f, ColorUtil.rgba(255, 255, 255, Math.round(235.0f * alpha)));
            } else {
                Render2D.outline(sx, ey, this.swatch(), this.swatch(), 4.0f, 0.7f, CsStyle.hairline(alpha));
            }
            HitBg hb = new HitBg();
            hb.x = sx;
            hb.y = ey;
            hb.color = BG_SWATCHES[i];
            this.bgHits.add(hb);
        }
        ey += this.swatch() + this.u(12.0f);
        if (glass) {
            ey = this.drawSlider(0, "\u0421\u0438\u043b\u0430 \u0441\u0442\u0435\u043a\u043b\u0430", state.glassStrength, 1.0f, 100.0f, false, innerX, ey, innerW, alpha);
            ey = this.drawSlider(1, "\u0418\u0441\u043a\u0430\u0436\u0435\u043d\u0438\u0435", state.glassDistortion, -0.2f, 0.2f, false, innerX, ey, innerW, alpha);
        } else {
            ey = this.drawSlider(0, "\u0421\u0438\u043b\u0430 \u0431\u043b\u044e\u0440\u0430", state.blurRadius, 0.0f, 60.0f, false, innerX, ey, innerW, alpha);
        }
        ey = this.drawSlider(2, "\u041f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u043e\u0441\u0442\u044c", state.opacity * 100.0f, 20.0f, 100.0f, true, innerX, ey, innerW, alpha);
        ey = this.drawSlider(3, "\u0421\u043a\u0440\u0443\u0433\u043b\u0435\u043d\u0438\u0435", state.rounding, 0.0f, 16.0f, false, innerX, ey, innerW, alpha);
        this.shineW = (innerW - this.u(8.0f)) * 0.5f;
        this.shineH = this.u(20.0f);
        this.shineX = innerX;
        this.shineY = ey;
        this.glowX = this.shineX + this.shineW + this.u(8.0f);
        this.glowY = ey;
        this.glowW = this.shineW;
        this.glowH = this.shineH;
        this.drawToggle(this.shineX, this.shineY, this.shineW, this.shineH, "Shine", state.shine, alpha);
        this.drawToggle(this.glowX, this.glowY, this.glowW, this.glowH, "Glow", state.glow, alpha);
        ey += this.shineH + this.u(10.0f);
        if (state.shine) {
            ey = this.drawSlider(4, "Shine %", state.shineIntensity * 100.0f, 0.0f, 100.0f, true, innerX, ey, innerW, alpha);
        }
        if (state.glow) {
            ey = this.drawSlider(5, "Glow size", state.glowSize, 0.0f, 20.0f, false, innerX, ey, innerW, alpha);
            ey = this.drawSlider(6, "Glow %", state.glowIntensity * 100.0f, 0.0f, 100.0f, true, innerX, ey, innerW, alpha);
        }
        this.contentH = ey + this.u(8.0f) - (y - this.scroll) + this.u(12.0f);
        Render2D.popScissor(g);
        CsStyle.scrollbar(x, y, w, h, this.contentH, this.scroll, CsThemeSettings.accent(), alpha);
    }

    private float estimateEditorHeight(boolean glass) {
        float h = 207.0f;
        h += glass ? 44.0f : 22.0f;
        h += 44.0f;
        h += 30.0f;
        return this.u((h += 50.0f) + 16.0f);
    }

    private void drawPresetRow(float x, float y, float w, ThemePreset p, String activeId, float alpha) {
        boolean active = p.id().equals(activeId);
        if (active) {
            CsStyle.glow(x, y, w, this.presetH(), 6.0f, CsThemeSettings.accent(), 0.8f, alpha);
            Render2D.rect(x, y, w, this.presetH(), 6.0f, CsStyle.accentAlpha(CsThemeSettings.accent(), 58, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 30, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 16, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 34, alpha));
            Render2D.outline(x, y, w, this.presetH(), 6.0f, 0.8f, CsStyle.accentAlpha(CsThemeSettings.accent(), 170, alpha));
            Render2D.rect(x + this.u(1.5f), y + this.u(6.0f), this.u(2.0f), this.presetH() - this.u(12.0f), this.u(1.0f), CsStyle.accentAlpha(CsThemeSettings.accent(), 255, alpha));
        } else {
            int top = ColorUtil.rgba(255, 255, 255, Math.round(11.0f * alpha));
            int bottom = ColorUtil.rgba(255, 255, 255, Math.round(4.0f * alpha));
            Render2D.rect(x, y, w, this.presetH(), 6.0f, top, top, bottom, bottom);
        }
        Color ac = p.state().accent;
        int swatchColor = CsThemeSettings.withAlpha(ac.getRGB() | 0xFF000000, alpha);
        CsStyle.glow(x + this.u(9.0f), y + this.u(8.0f), this.u(18.0f), this.u(18.0f), this.u(5.0f), ac.getRGB(), 0.7f, alpha);
        Render2D.rect(x + this.u(9.0f), y + this.u(8.0f), this.u(18.0f), this.u(18.0f), this.u(5.0f), swatchColor);
        Render2D.rect(x + this.u(9.0f), y + this.u(8.0f), this.u(18.0f), this.u(9.0f), this.u(5.0f), this.u(5.0f), 0.0f, 0.0f, ColorUtil.rgba(255, 255, 255, Math.round(46.0f * alpha)), ColorUtil.rgba(255, 255, 255, Math.round(46.0f * alpha)), ColorUtil.rgba(255, 255, 255, 0), ColorUtil.rgba(255, 255, 255, 0));
        Render2D.outline(x + this.u(9.0f), y + this.u(8.0f), this.u(18.0f), this.u(18.0f), this.u(5.0f), 0.7f, CsStyle.hairline(alpha));
        Render2D.text(FONT_BOLD, p.name(), x + this.u(35.0f), y + this.u(8.0f), this.u(9.5f), CsThemeSettings.text(alpha));
        String sub = p.state().style == ThemeStyle.GLASS ? "\u0421\u0442\u0435\u043a\u043b\u043e" : "\u0411\u043b\u044e\u0440";
        Render2D.text(FONT, sub, x + this.u(35.0f), y + this.u(19.0f), this.u(8.0f), CsThemeSettings.muted(alpha));
        if (active) {
            CsMenuAssets.icon("cataclysm:icons/menu/new/checkmark.png", x + w - this.u(20.0f), y + (this.presetH() - this.u(10.0f)) * 0.5f, this.u(10.0f), CsStyle.accentAlpha(CsThemeSettings.accent(), 255, alpha));
        }
        HitPreset hit = new HitPreset();
        hit.x = x;
        hit.y = y;
        hit.w = w;
        hit.h = this.presetH();
        hit.id = p.id();
        hit.custom = !p.builtIn();
        this.presetHits.add(hit);
    }

    private void drawAction(float x, float y, float w, float h, String label, boolean primary, float alpha) {
        if (primary) {
            CsStyle.glow(x, y, w, h, 5.0f, CsThemeSettings.accent(), 0.85f, alpha);
            Render2D.rect(x, y, w, h, 5.0f, CsStyle.accentAlpha(CsThemeSettings.accent(), 135, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 135, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 70, alpha), CsStyle.accentAlpha(CsThemeSettings.accent(), 70, alpha));
            Render2D.outline(x, y, w, h, 5.0f, 0.8f, CsStyle.accentAlpha(CsThemeSettings.accent(), 195, alpha));
        } else {
            int top = ColorUtil.rgba(255, 255, 255, Math.round(16.0f * alpha));
            int bottom = ColorUtil.rgba(255, 255, 255, Math.round(7.0f * alpha));
            Render2D.rect(x, y, w, h, 5.0f, top, top, bottom, bottom);
            Render2D.outline(x, y, w, h, 5.0f, 0.7f, CsThemeSettings.outline(alpha));
        }
        CsStyle.topHighlight(x, y, w, 5.0f, Math.round((float)(primary ? 44 : 26) * alpha));
        String icon = primary ? "cataclysm:icons/menu/new/save.png" : "cataclysm:icons/menu/new/arrow.png";
        float tw = Render2D.textWidth(FONT_BOLD, label, this.u(8.5f));
        float total = tw + this.u(13.0f);
        float ix = x + (w - total) * 0.5f;
        CsMenuAssets.icon(icon, ix, y + (h - this.u(9.0f)) * 0.5f, this.u(9.0f), primary ? CsThemeSettings.text(alpha) : CsThemeSettings.muted(alpha));
        Render2D.text(FONT_BOLD, label, ix + this.u(13.0f), y + this.u(5.5f), this.u(8.5f), CsThemeSettings.text(alpha));
    }

    private void drawCard(float x, float y, float w, float h, float alpha, boolean emphasis) {
        CsStyle.card(x, y, w, h, this.cardR(), alpha, emphasis);
    }

    private void label(float x, float y, String s, float alpha) {
        Render2D.text(FONT_BOLD, s, x, y, this.u(9.5f), CsThemeSettings.text(alpha));
    }

    private void hint(float x, float y, String s, float alpha) {
        Render2D.text(FONT, s, x, y, this.u(8.0f), CsThemeSettings.muted(alpha));
    }

    private void drawSeg(float x, float y, float w, float h, String label, boolean on, float alpha) {
        CsStyle.pill(x, y, w, h, on, false, CsThemeSettings.accent(), alpha);
        float tw = Render2D.textWidth(FONT_BOLD, label, this.u(8.0f));
        Render2D.text(FONT_BOLD, label, x + (w - tw) * 0.5f, y + (h - this.u(8.0f)) * 0.5f, this.u(8.0f), on ? CsThemeSettings.text(alpha) : CsThemeSettings.muted(alpha));
    }

    private void drawToggle(float x, float y, float w, float h, String label, boolean on, float alpha) {
        int top = ColorUtil.rgba(255, 255, 255, Math.round((float)(on ? 15 : 9) * alpha));
        int bottom = ColorUtil.rgba(255, 255, 255, Math.round((float)(on ? 7 : 4) * alpha));
        Render2D.rect(x, y, w, h, 5.0f, top, top, bottom, bottom);
        Render2D.outline(x, y, w, h, 5.0f, 0.7f, on ? CsStyle.accentAlpha(CsThemeSettings.accent(), 110, alpha) : CsThemeSettings.outline(alpha));
        Render2D.text(FONT_BOLD, label, x + this.u(8.0f), y + (h - this.u(8.0f)) * 0.5f, this.u(8.0f), on ? CsThemeSettings.text(alpha) : CsThemeSettings.muted(alpha));
        float sw = this.u(20.0f);
        float sh = this.u(11.0f);
        CsStyle.switchTrack(x + w - sw - this.u(7.0f), y + (h - sh) * 0.5f, sw, sh, on, false, CsThemeSettings.accent(), alpha);
    }

    private void drawPalette(Color accent, float alpha) {
        float[] hsb = Color.RGBtoHSB(accent.getRed(), accent.getGreen(), accent.getBlue(), null);
        int a255 = Math.round(255.0f * alpha);
        int hueCol = CsThemeSettings.withAlpha(Color.getHSBColor(hsb[0], 1.0f, 1.0f).getRGB() | 0xFF000000, alpha);
        int white = ColorUtil.rgba(255, 255, 255, a255);
        Render2D.rect(this.palX, this.palY, this.palW, this.palH, 4.0f, white, hueCol, hueCol, white);
        int clear = ColorUtil.rgba(0, 0, 0, 0);
        int black = ColorUtil.rgba(0, 0, 0, a255);
        Render2D.rect(this.palX, this.palY, this.palW, this.palH, 4.0f, clear, clear, black, black);
        Render2D.outline(this.palX, this.palY, this.palW, this.palH, 4.0f, 0.8f, CsStyle.hairline(alpha));
        float cx = this.palX + hsb[1] * this.palW;
        float cy = this.palY + (1.0f - hsb[2]) * this.palH;
        Render2D.outline(cx - 4.5f, cy - 4.5f, 9.0f, 9.0f, 4.5f, 1.6f, ColorUtil.rgba(255, 255, 255, Math.round(245.0f * alpha)));
        Render2D.outline(cx - 5.6f, cy - 5.6f, 11.2f, 11.2f, 5.6f, 1.0f, ColorUtil.rgba(0, 0, 0, Math.round(90.0f * alpha)));
        int segments = 6;
        float segH = this.palH / (float)segments;
        for (int i = 0; i < segments; ++i) {
            int from = CsThemeSettings.withAlpha(Color.getHSBColor((float)i / (float)segments, 1.0f, 1.0f).getRGB() | 0xFF000000, alpha);
            int to = CsThemeSettings.withAlpha(Color.getHSBColor((float)(i + 1) / (float)segments, 1.0f, 1.0f).getRGB() | 0xFF000000, alpha);
            float rTop = i == 0 ? 3.0f : 0.0f;
            float rBottom = i == segments - 1 ? 3.0f : 0.0f;
            Render2D.rect(this.hueX, this.palY + (float)i * segH, this.hueW, segH + 0.5f, rTop, rTop, rBottom, rBottom, from, from, to, to);
        }
        Render2D.outline(this.hueX, this.palY, this.hueW, this.palH, 3.0f, 0.8f, CsStyle.hairline(alpha));
        float hy = this.palY + hsb[0] * this.palH;
        Render2D.rect(this.hueX - 1.5f, hy - 1.8f, this.hueW + 3.0f, 3.6f, 1.8f, ColorUtil.rgba(255, 255, 255, Math.round(245.0f * alpha)));
        Render2D.outline(this.hueX - 1.5f, hy - 1.8f, this.hueW + 3.0f, 3.6f, 1.8f, 0.7f, ColorUtil.rgba(0, 0, 0, Math.round(80.0f * alpha)));
    }

    private float drawSlider(int index, String name, float value, float min, float max, boolean percent, float x, float y, float w, float alpha) {
        float frac = max <= min ? 0.0f : (value - min) / (max - min);
        frac = Math.max(0.0f, Math.min(1.0f, frac));
        Render2D.text(FONT, name, x, y, this.u(8.0f), CsThemeSettings.muted(alpha));
        String val = percent ? Math.round(value) + "%" : (Math.abs(max - min) <= 1.0f ? String.format("%.2f", Float.valueOf(value)) : ((double)value == Math.rint(value) ? Integer.toString(Math.round(value)) : String.format("%.1f", Float.valueOf(value))));
        float vw = Render2D.textWidth(FONT_BOLD, val, this.u(8.0f));
        float chipW = vw + this.u(10.0f);
        float chipX = x + w - chipW;
        Render2D.rect(chipX, y - this.u(1.5f), chipW, this.u(12.0f), this.u(6.0f), CsStyle.accentAlpha(CsThemeSettings.accent(), 32, alpha));
        Render2D.text(FONT_BOLD, val, chipX + this.u(5.0f), y, this.u(8.0f), CsStyle.accentAlpha(CsThemeSettings.accent(), 245, alpha));
        float trackY = y + this.u(13.0f);
        float trackH = this.u(4.0f);
        this.sliderX[index] = x;
        this.sliderY[index] = trackY;
        this.sliderW[index] = w;
        Render2D.rect(x, trackY, w, trackH, trackH * 0.5f, ColorUtil.rgba(0, 0, 0, Math.round(110.0f * alpha)));
        Render2D.rect(x, trackY, w, trackH, trackH * 0.5f, ColorUtil.rgba(255, 255, 255, Math.round(10.0f * alpha)));
        float fill = Math.max(trackH, w * frac);
        if (frac > 0.001f) {
            int left = ColorUtil.withAlpha(CsThemeSettings.accent(), Math.round(240.0f * alpha));
            int right = ColorUtil.withAlpha(CsThemeSettings.accent(), Math.round(165.0f * alpha));
            Render2D.rect(x, trackY, fill, trackH, trackH * 0.5f, left, right, right, left);
        }
        float hx = x + w * frac;
        float kr = this.u(4.2f);
        CsStyle.glow(hx - kr, trackY + trackH * 0.5f - kr, kr * 2.0f, kr * 2.0f, kr, CsThemeSettings.accent(), 1.0f, alpha);
        Render2D.rect(hx - kr, trackY + trackH * 0.5f - kr, kr * 2.0f, kr * 2.0f, kr, ColorUtil.rgba(248, 249, 252, Math.round(255.0f * alpha)));
        return trackY + trackH + this.u(9.0f);
    }

    public boolean mouseClicked(double mx, double my, int button) {
        if (!CsThemeSettings.hit(mx, my, this.viewX, this.viewY, this.viewW, this.viewH)) {
            return false;
        }
        ThemeManager tm = ThemeManager.get();
        for (HitPreset p : this.presetHits) {
            if (!this.inView(p.y, p.h) || !CsThemeSettings.hit(mx, my, p.x, p.y, p.w, p.h)) continue;
            if (button == 1 && p.custom) {
                tm.deleteCustom(p.id);
                return true;
            }
            if (button != 0) continue;
            tm.applyPreset(p.id);
            return true;
        }
        if (button == 0) {
            for (HitRect a : this.actionHits) {
                if (!this.inView(a.y, a.h) || !CsThemeSettings.hit(mx, my, a.x, a.y, a.w, a.h)) continue;
                if (a.action == 0) {
                    tm.saveCustom(null);
                } else {
                    String id = tm.activePresetId();
                    if (id != null && !id.isEmpty()) {
                        tm.applyPreset(id);
                    } else if (!tm.builtins().isEmpty()) {
                        tm.applyPreset(tm.builtins().get(0).id());
                    }
                }
                return true;
            }
            if (this.inView(this.modeY, this.modeH)) {
                if (CsThemeSettings.hit(mx, my, this.modeBlurX, this.modeY, this.modeW, this.modeH)) {
                    tm.setActive(tm.active().withStyle(ThemeStyle.BLUR));
                    return true;
                }
                if (CsThemeSettings.hit(mx, my, this.modeGlassX, this.modeY, this.modeW, this.modeH)) {
                    tm.setActive(tm.active().withStyle(ThemeStyle.GLASS));
                    return true;
                }
            }
            if (this.inView(this.palY, this.palH) && CsThemeSettings.hit(mx, my, this.palX, this.palY, this.palW, this.palH)) {
                this.draggingPalette = true;
                this.applyPalette(mx, my);
                return true;
            }
            if (this.inView(this.palY, this.palH) && CsThemeSettings.hit(mx, my, this.hueX, this.palY, this.hueW, this.palH)) {
                this.draggingHue = true;
                this.applyHue(my);
                return true;
            }
            for (HitBg bg : this.bgHits) {
                if (!this.inView(bg.y, this.swatch()) || !CsThemeSettings.hit(mx, my, bg.x, bg.y, this.swatch(), this.swatch())) continue;
                tm.setActive(tm.active().withBackground(bg.color));
                return true;
            }
            for (int i = 0; i < this.sliderX.length; ++i) {
                if (this.sliderW[i] <= 0.0f || !this.inView(this.sliderY[i] - 4.0f, 14.0f) || !CsThemeSettings.hit(mx, my, this.sliderX[i] - 2.0f, this.sliderY[i] - 4.0f, this.sliderW[i] + 4.0f, 14.0f)) continue;
                this.draggingSlider = i;
                this.applySlider(i, mx);
                return true;
            }
            if (this.inView(this.shineY, this.shineH) && CsThemeSettings.hit(mx, my, this.shineX, this.shineY, this.shineW, this.shineH)) {
                tm.setActive(tm.active().withShine(!tm.active().shine));
                return true;
            }
            if (this.inView(this.glowY, this.glowH) && CsThemeSettings.hit(mx, my, this.glowX, this.glowY, this.glowW, this.glowH)) {
                tm.setActive(tm.active().withGlow(!tm.active().glow));
                return true;
            }
        }
        return true;
    }

    private void applySlider(int index, double mx) {
        ThemeManager tm = ThemeManager.get();
        ThemeState s = tm.active();
        boolean glass = s.style == ThemeStyle.GLASS;
        float frac = Math.max(0.0f, Math.min(1.0f, (float)((mx - (double)this.sliderX[index]) / (double)Math.max(1.0f, this.sliderW[index]))));
        ThemeState next = switch (index) {
            case 0 -> {
                if (glass) {
                    yield s.withGlassStrength(1.0f + frac * 99.0f);
                }
                yield s.withBlurRadius(frac * 60.0f);
            }
            case 1 -> {
                if (glass) {
                    yield s.withGlassDistortion(-0.2f + frac * 0.4f);
                }
                yield s;
            }
            case 2 -> s.withOpacity((20.0f + frac * 80.0f) / 100.0f);
            case 3 -> s.withRounding(frac * 16.0f);
            case 4 -> s.withShineIntensity(frac);
            case 5 -> s.withGlowSize(frac * 20.0f);
            case 6 -> s.withGlowIntensity(frac);
            default -> s;
        };
        tm.setActive(next);
    }

    private void applyPalette(double mx, double my) {
        ThemeManager tm = ThemeManager.get();
        ThemeState s = tm.active();
        float sat = Math.max(0.0f, Math.min(1.0f, (float)((mx - (double)this.palX) / (double)Math.max(1.0f, this.palW))));
        float bri = 1.0f - Math.max(0.0f, Math.min(1.0f, (float)((my - (double)this.palY) / (double)Math.max(1.0f, this.palH))));
        float[] hsb = Color.RGBtoHSB(s.accent.getRed(), s.accent.getGreen(), s.accent.getBlue(), null);
        Color c = Color.getHSBColor(hsb[0], sat, bri);
        tm.setActive(s.withAccent(c));
    }

    private void applyHue(double my) {
        ThemeManager tm = ThemeManager.get();
        ThemeState s = tm.active();
        float hue = Math.max(0.0f, Math.min(1.0f, (float)((my - (double)this.palY) / (double)Math.max(1.0f, this.palH))));
        float[] hsb = Color.RGBtoHSB(s.accent.getRed(), s.accent.getGreen(), s.accent.getBlue(), null);
        Color c = Color.getHSBColor(hue, hsb[1], hsb[2]);
        tm.setActive(s.withAccent(c));
    }

    private static int accent() {
        return HudTheme.current().accentColor;
    }

    private static int text(float a) {
        return ColorUtil.rgba(214, 216, 222, Math.round(255.0f * a));
    }

    private static int muted(float a) {
        return ColorUtil.rgba(130, 134, 146, Math.round(255.0f * a));
    }

    private static int outline(float a) {
        return ColorUtil.rgba(255, 255, 255, Math.round(12.0f * a));
    }

    private static int withAlpha(int rgb, float a) {
        int base = rgb >>> 24 & 0xFF;
        if (base == 0) {
            base = 255;
        }
        return rgb & 0xFFFFFF | Math.round((float)base * Math.max(0.0f, Math.min(1.0f, a))) << 24;
    }

    private static boolean colorsClose(Color a, Color b) {
        int db;
        int dg;
        int dr = a.getRed() - b.getRed();
        return dr * dr + (dg = a.getGreen() - b.getGreen()) * dg + (db = a.getBlue() - b.getBlue()) * db < 180;
    }

    private static boolean hit(double mx, double my, float x, float y, float w, float h) {
        return mx >= (double)x && mx <= (double)(x + w) && my >= (double)y && my <= (double)(y + h);
    }

    private boolean inView(float y, float h) {
        return y + h > this.viewY && y < this.viewY + this.viewH;
    }

    private static final class HitRect {
        float x;
        float y;
        float w;
        float h;
        int action;

        private HitRect() {
        }
    }

    private static final class HitBg {
        float x;
        float y;
        Color color;

        private HitBg() {
        }
    }

    private static final class HitPreset {
        float x;
        float y;
        float w;
        float h;
        String id;
        boolean custom;

        private HitPreset() {
        }
    }
}

