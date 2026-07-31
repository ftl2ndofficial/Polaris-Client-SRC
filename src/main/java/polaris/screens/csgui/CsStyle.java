package polaris.screens.csgui;

import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class CsStyle {
    public static final FontType FONT = FontType.INTER_SEMI;
    public static final FontType FONT_BOLD = FontType.INTER_BOLD;
    public static final float SCROLLBAR_W = 4.0f;
    public static final float SCROLLBAR_GAP = 5.0f;

    private CsStyle() {
    }

    public static int text(float alpha) {
        return ColorUtil.rgba(232, 234, 241, CsStyle.a(255, alpha));
    }

    public static int muted(float alpha) {
        return ColorUtil.rgba(146, 150, 162, CsStyle.a(255, alpha));
    }

    public static int faint(float alpha) {
        return ColorUtil.rgba(104, 108, 120, CsStyle.a(255, alpha));
    }

    public static int hairline(float alpha) {
        return ColorUtil.rgba(255, 255, 255, CsStyle.a(16, alpha));
    }

    public static int accentAlpha(int accent, int alpha255, float alpha) {
        return ColorUtil.withAlpha(accent, CsStyle.a(alpha255, alpha));
    }

    private static int a(int value, float alpha) {
        return Math.max(0, Math.min(255, Math.round((float)value * alpha)));
    }

    public static void card(float x, float y, float w, float h, float radius, float alpha) {
        CsStyle.card(x, y, w, h, radius, alpha, false);
    }

    public static void card(float x, float y, float w, float h, float radius, float alpha, boolean emphasis) {
        int top = emphasis ? ColorUtil.rgba(30, 31, 40, CsStyle.a(226, alpha)) : ColorUtil.rgba(23, 24, 31, CsStyle.a(214, alpha));
        int bottom = emphasis ? ColorUtil.rgba(17, 17, 23, CsStyle.a(230, alpha)) : ColorUtil.rgba(13, 13, 18, CsStyle.a(220, alpha));
        Render2D.rect(x, y, w, h, radius, top, top, bottom, bottom);
        Render2D.outline(x, y, w, h, radius, 0.8f, ColorUtil.rgba(255, 255, 255, CsStyle.a(emphasis ? 20 : 14, alpha)));
        CsStyle.topHighlight(x, y, w, radius, CsStyle.a(emphasis ? 34 : 24, alpha));
    }

    public static void inset(float x, float y, float w, float h, float radius, float alpha) {
        int top = ColorUtil.rgba(6, 6, 9, CsStyle.a(180, alpha));
        int bottom = ColorUtil.rgba(10, 10, 14, CsStyle.a(150, alpha));
        Render2D.rect(x, y, w, h, radius, top, top, bottom, bottom);
        Render2D.outline(x, y, w, h, radius, 0.8f, ColorUtil.rgba(0, 0, 0, CsStyle.a(90, alpha)));
        Render2D.rect(x + radius * 0.6f, y + 0.8f, w - radius * 1.2f, 1.0f, 0.0f, ColorUtil.rgba(0, 0, 0, CsStyle.a(70, alpha)));
    }

    public static void topHighlight(float x, float y, float w, float radius, int alpha255) {
        float inset = Math.max(1.0f, radius * 0.7f);
        if (w - inset * 2.0f <= 0.0f) {
            return;
        }
        int mid = ColorUtil.rgba(255, 255, 255, alpha255);
        int edge = ColorUtil.rgba(255, 255, 255, 0);
        float half = (w - inset * 2.0f) * 0.5f;
        Render2D.rect(x + inset, y + 0.4f, half, 1.0f, 0.0f, edge, mid, mid, edge);
        Render2D.rect(x + inset + half, y + 0.4f, half, 1.0f, 0.0f, mid, edge, edge, mid);
    }

    public static void divider(float x, float y, float w, float alpha) {
        if (w <= 2.0f) {
            return;
        }
        int mid = ColorUtil.rgba(255, 255, 255, CsStyle.a(26, alpha));
        int edge = ColorUtil.rgba(255, 255, 255, 0);
        float half = w * 0.5f;
        Render2D.rect(x, y, half, 1.0f, 0.0f, edge, mid, mid, edge);
        Render2D.rect(x + half, y, half, 1.0f, 0.0f, mid, edge, edge, mid);
    }

    public static void glow(float x, float y, float w, float h, float radius, int accent, float strength, float alpha) {
        if (strength <= 0.01f) {
            return;
        }
        for (int i = 3; i >= 1; --i) {
            float spread = (float)i * 2.2f;
            int col = ColorUtil.withAlpha(accent, CsStyle.a(Math.round(18.0f * strength / (float)i), alpha));
            Render2D.rect(x - spread, y - spread, w + spread * 2.0f, h + spread * 2.0f, radius + spread, col);
        }
    }

    public static float sectionHeader(float x, float y, float w, String title, String badge, int accent, float alpha) {
        float tickH = 9.0f;
        float ty = y + 5.0f;
        Render2D.rect(x, ty, 2.0f, tickH, 1.0f, CsStyle.accentAlpha(accent, 235, alpha), CsStyle.accentAlpha(accent, 235, alpha), CsStyle.accentAlpha(accent, 90, alpha), CsStyle.accentAlpha(accent, 90, alpha));
        Render2D.text(FONT_BOLD, title, x + 8.0f, ty - 0.5f, 9.5f, CsStyle.text(alpha));
        if (badge != null && !badge.isEmpty()) {
            float bw = Render2D.textWidth(FONT_BOLD, badge, 8.0f) + 10.0f;
            float bx = x + w - bw;
            Render2D.rect(bx, ty - 1.5f, bw, 13.0f, 6.5f, CsStyle.accentAlpha(accent, 34, alpha));
            Render2D.outline(bx, ty - 1.5f, bw, 13.0f, 6.5f, 0.7f, CsStyle.accentAlpha(accent, 90, alpha));
            float bt = Render2D.textWidth(FONT_BOLD, badge, 8.0f);
            Render2D.text(FONT_BOLD, badge, bx + (bw - bt) * 0.5f, ty + 1.5f, 8.0f, CsStyle.accentAlpha(accent, 255, alpha));
        }
        CsStyle.divider(x, y + 19.0f, w, alpha);
        return y + 24.0f;
    }

    public static void pill(float x, float y, float w, float h, boolean selected, boolean hovered, int accent, float alpha) {
        float r = h * 0.32f;
        if (selected) {
            CsStyle.glow(x, y, w, h, r, accent, 0.9f, alpha);
            Render2D.rect(x, y, w, h, r, CsStyle.accentAlpha(accent, 120, alpha), CsStyle.accentAlpha(accent, 120, alpha), CsStyle.accentAlpha(accent, 62, alpha), CsStyle.accentAlpha(accent, 62, alpha));
            Render2D.outline(x, y, w, h, r, 0.9f, CsStyle.accentAlpha(accent, 190, alpha));
            Render2D.rect(x + w * 0.24f, y + h - 1.6f, w * 0.52f, 1.6f, 0.8f, CsStyle.accentAlpha(accent, 255, alpha));
        } else {
            int top = ColorUtil.rgba(255, 255, 255, CsStyle.a(hovered ? 20 : 9, alpha));
            int bottom = ColorUtil.rgba(255, 255, 255, CsStyle.a(hovered ? 10 : 4, alpha));
            Render2D.rect(x, y, w, h, r, top, top, bottom, bottom);
            if (hovered) {
                Render2D.outline(x, y, w, h, r, 0.7f, ColorUtil.rgba(255, 255, 255, CsStyle.a(34, alpha)));
            }
        }
    }

    public static void statusDot(float cx, float cy, float radius, int color, float alpha) {
        Render2D.rect(cx - radius * 2.2f, cy - radius * 2.2f, radius * 4.4f, radius * 4.4f, radius * 2.2f, ColorUtil.withAlpha(color, CsStyle.a(45, alpha)));
        Render2D.rect(cx - radius, cy - radius, radius * 2.0f, radius * 2.0f, radius, ColorUtil.withAlpha(color, CsStyle.a(255, alpha)));
    }

    public static void switchTrack(float x, float y, float w, float h, boolean on, boolean hovered, int accent, float alpha) {
        float r = h * 0.5f;
        if (on) {
            CsStyle.glow(x, y, w, h, r, accent, 0.7f, alpha);
            Render2D.rect(x, y, w, h, r, CsStyle.accentAlpha(accent, 210, alpha), CsStyle.accentAlpha(accent, 210, alpha), CsStyle.accentAlpha(accent, 140, alpha), CsStyle.accentAlpha(accent, 140, alpha));
        } else {
            int top = ColorUtil.rgba(255, 255, 255, CsStyle.a(hovered ? 22 : 14, alpha));
            int bottom = ColorUtil.rgba(255, 255, 255, CsStyle.a(hovered ? 12 : 7, alpha));
            Render2D.rect(x, y, w, h, r, top, top, bottom, bottom);
            Render2D.outline(x, y, w, h, r, 0.7f, ColorUtil.rgba(255, 255, 255, CsStyle.a(24, alpha)));
        }
        float knobR = h * 0.5f - 2.0f;
        float knobCx = on ? x + w - knobR - 2.0f : x + knobR + 2.0f;
        Render2D.rect(knobCx - knobR, y + 2.0f, knobR * 2.0f, knobR * 2.0f, knobR, ColorUtil.rgba(248, 249, 252, CsStyle.a(255, alpha)));
    }

    public static float[] scrollbar(float viewX, float viewY, float viewW, float viewH, float contentH, float scroll, int accent, float alpha) {
        if (contentH <= viewH + 1.0f || viewH <= 8.0f) {
            return null;
        }
        float trackW = 4.0f;
        float trackX = viewX + viewW - trackW - 2.0f;
        float thumbH = Math.max(18.0f, viewH * (viewH / contentH));
        float travel = viewH - thumbH;
        float progress = Math.max(0.0f, Math.min(1.0f, scroll / Math.max(1.0f, contentH - viewH)));
        float thumbY = viewY + travel * progress;
        Render2D.rect(trackX, viewY, trackW, viewH, trackW * 0.5f, ColorUtil.rgba(255, 255, 255, CsStyle.a(8, alpha)));
        Render2D.rect(trackX, thumbY, trackW, thumbH, trackW * 0.5f, CsStyle.accentAlpha(accent, 190, alpha), CsStyle.accentAlpha(accent, 190, alpha), CsStyle.accentAlpha(accent, 110, alpha), CsStyle.accentAlpha(accent, 110, alpha));
        return new float[]{trackX, viewY, trackW, viewH, thumbY, thumbH};
    }

    public static void emptyState(float x, float y, float w, float h, String title, String hint, float alpha) {
        float tw = Render2D.textWidth(FONT_BOLD, title, 10.0f);
        float cy = y + h * 0.42f;
        Render2D.text(FONT_BOLD, title, x + (w - tw) * 0.5f, cy, 10.0f, CsStyle.muted(alpha));
        if (hint != null && !hint.isEmpty()) {
            float hw = Render2D.textWidth(FONT, hint, 8.5f);
            Render2D.text(FONT, hint, x + (w - hw) * 0.5f, cy + 14.0f, 8.5f, CsStyle.faint(alpha));
        }
    }

    public static void valueBar(float x, float y, float w, float h, float fraction, int accent, float alpha) {
        fraction = Math.max(0.0f, Math.min(1.0f, fraction));
        Render2D.rect(x, y, w, h, h * 0.5f, ColorUtil.rgba(255, 255, 255, CsStyle.a(11, alpha)));
        float fill = Math.max(h, w * fraction);
        if (fraction > 0.001f) {
            Render2D.rect(x, y, fill, h, h * 0.5f, CsStyle.accentAlpha(accent, 230, alpha), CsStyle.accentAlpha(accent, 160, alpha), CsStyle.accentAlpha(accent, 160, alpha), CsStyle.accentAlpha(accent, 230, alpha));
        }
    }

    public static void chip(float x, float y, float size, String glyph, boolean hot, int accent, float alpha) {
        int top = hot ? CsStyle.accentAlpha(accent, 120, alpha) : ColorUtil.rgba(255, 255, 255, CsStyle.a(12, alpha));
        int bottom = hot ? CsStyle.accentAlpha(accent, 70, alpha) : ColorUtil.rgba(255, 255, 255, CsStyle.a(6, alpha));
        Render2D.rect(x, y, size, size, size * 0.3f, top, top, bottom, bottom);
        if (hot) {
            Render2D.outline(x, y, size, size, size * 0.3f, 0.7f, CsStyle.accentAlpha(accent, 175, alpha));
        }
        float gw = Render2D.textWidth(FONT_BOLD, glyph, 8.0f);
        Render2D.text(FONT_BOLD, glyph, x + (size - gw) * 0.5f, y + size * 0.5f - 4.0f, 8.0f, hot ? CsStyle.text(alpha) : CsStyle.muted(alpha));
    }
}

