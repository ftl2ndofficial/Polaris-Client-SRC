package polaris.screens.csgui;

import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public final class CsIcons {
    private CsIcons() {
    }

    public static void drawRefreshIcon(Render2D r, float cx, float cy, float size, float rotationDeg, int col) {
        float bodyW = size * 0.85f;
        float bodyH = size * 0.85f;
        float bx = cx - bodyW / 2.0f;
        float by = cy - bodyH / 2.0f;
        Render2D.rect(bx, by, bodyW, bodyH, 1.5f, col);
        float innerPad = 1.4f;
        Render2D.rect(bx + innerPad, by + innerPad, bodyW - innerPad * 2.0f, bodyH * 0.32f, 1.0f, ColorUtil.rgba(0, 0, 0, col >>> 24 & 0xFF));
        float slotW = bodyW * 0.18f;
        float slotH = bodyH * 0.18f;
        Render2D.rect(cx + bodyW * 0.16f, by + innerPad + 0.6f, slotW * 0.55f, slotH, 0.6f, ColorUtil.rgba(0, 0, 0, col >>> 24 & 0xFF));
        float lbW = bodyW * 0.55f;
        float lbH = bodyH * 0.38f;
        Render2D.rect(cx - lbW / 2.0f, by + bodyH - lbH - innerPad, lbW, lbH, 1.0f, ColorUtil.rgba(0, 0, 0, (col >>> 24 & 0xFF) / 2));
    }

    public static void drawCrossIcon(Render2D r, float cx, float cy, float size, float thickness, int col) {
        int steps = Math.max(6, (int)(size * 1.4f));
        float half = size / 2.0f;
        for (int i = 0; i <= steps; ++i) {
            float t = (float)i / (float)steps;
            float dx = -half + size * t;
            Render2D.rect(cx + dx - thickness / 2.0f, cy + dx - thickness / 2.0f, thickness, thickness, thickness / 2.0f, col);
            Render2D.rect(cx + dx - thickness / 2.0f, cy - dx - thickness / 2.0f, thickness, thickness, thickness / 2.0f, col);
        }
    }

    public static void drawHamburgerOrClose(Render2D r, float x, float y, float size, boolean isClose, int col) {
        float cx = x + size / 2.0f;
        float cy = y + size / 2.0f;
        if (isClose) {
            float l = 11.0f;
            float t = 1.8f;
            Render2D.rect(cx - l / 2.0f, cy - t / 2.0f, l, t, 1.0f, col);
            Render2D.rect(cx - t / 2.0f, cy - l / 2.0f, t, l, 1.0f, col);
        } else {
            float barW = 13.0f;
            float barH = 1.8f;
            float gap = 3.5f;
            float startY = cy - (barH * 3.0f + gap * 2.0f) / 2.0f;
            float startX = cx - barW / 2.0f;
            Render2D.rect(startX, startY, barW, barH, 1.0f, col);
            Render2D.rect(startX, startY + barH + gap, barW, barH, 1.0f, col);
            Render2D.rect(startX, startY + (barH + gap) * 2.0f, barW, barH, 1.0f, col);
        }
    }

    public static void drawPlusIcon(Render2D r, float x, float y, float size, int col) {
        float cx = x + size / 2.0f;
        float cy = y + size / 2.0f;
        float l = 11.0f;
        float t = 1.8f;
        Render2D.rect(cx - l / 2.0f, cy - t / 2.0f, l, t, 1.0f, col);
        Render2D.rect(cx - t / 2.0f, cy - l / 2.0f, t, l, 1.0f, col);
    }
}

