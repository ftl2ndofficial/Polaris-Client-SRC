package polaris.screens.lab;

import polaris.api.drag.impl.HudTheme;
import polaris.api.module.impl.visual.Hud;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public final class ScaledLabPanel {
    public static final float REF_W = 960.0f;
    public static final float REF_H = 540.0f;
    public float s;
    public float x;
    public float y;
    public float w;
    public float h;
    public float mouseX;
    public float mouseY;

    public void begin(float designW, float designH, float mx, float my) {
        float dw = Render2D.getFixedScaledWidth();
        float dh = Render2D.getFixedScaledHeight();
        float fit = Math.min(dw / 960.0f, dh / 540.0f);
        this.s = ScaledLabPanel.clamp(fit, 0.7f, 1.35f);
        this.w = Math.min(designW * this.s, dw - 28.0f * this.s);
        this.h = Math.min(designH * this.s, dh - 28.0f * this.s);
        float aspect = designW / designH;
        if (this.w / this.h > aspect) {
            this.w = this.h * aspect;
        } else {
            this.h = this.w / aspect;
        }
        this.x = (dw - this.w) * 0.5f;
        this.y = (dh - this.h) * 0.5f;
        this.mouseX = mx;
        this.mouseY = my;
    }

    public float u(float design) {
        return design * this.s;
    }

    public float px(float designX) {
        return this.x + designX * this.s;
    }

    public float py(float designY) {
        return this.y + designY * this.s;
    }

    public void drawShell(float anim) {
        float a = ScaledLabPanel.clamp(anim, 0.0f, 1.0f);
        Render2D.rect(0.0f, 0.0f, Render2D.getFixedScaledWidth(), Render2D.getFixedScaledHeight(), 0.0f, ColorUtil.rgba(0, 0, 0, Math.round(150.0f * a)));
        float r = this.u(12.0f);
        float blurR = Math.max(22.0f, HudTheme.BLUR_RADIUS);
        int bg = ColorUtil.rgba(3, 3, 5, Math.round(248.0f * a));
        if (Hud.isGlassMode()) {
            Hud.renderHudBackground(this.x, this.y, this.w, this.h, r, blurR, 1.2f, bg);
        } else {
            Render2D.blur(this.x, this.y, this.w, this.h, r, blurR, 1.25f, bg);
        }
        Render2D.rect(this.x, this.y, this.w, this.h, r, ColorUtil.rgba(4, 4, 7, Math.round(200.0f * a)));
        Render2D.outline(this.x, this.y, this.w, this.h, r, Math.max(1.0f, this.s), ColorUtil.rgba(255, 255, 255, Math.round(24.0f * a)));
        int accent = HudTheme.current().accentWithAlpha(Math.round(90.0f * a));
        Render2D.rect(this.x + this.u(12.0f), this.y + this.u(42.0f), this.w - this.u(24.0f), Math.max(1.0f, this.s), 0.0f, accent);
    }

    public int accent(int alpha) {
        return HudTheme.current().accentWithAlpha(alpha);
    }

    public int text(int alpha) {
        return HudTheme.current().textWithAlpha(alpha);
    }

    public static float clamp(float v, float a, float b) {
        return !Float.isFinite(v) ? a : Math.max(a, Math.min(b, v));
    }
}

