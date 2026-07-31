package polaris.api.module.impl.combat.aura.custom;

import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public final class RotationPresetEditorState {
    private RotationPresetEditorState() {
    }

    public static void drawModel(float originX, float originY, float bodyW, float bodyH, float alpha) {
        if (bodyW <= 1.0f || bodyH <= 1.0f || alpha <= 0.001f) {
            return;
        }
        RotationPresetEditorState.drawGround(originX, originY, bodyW, bodyH, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, -0.25f, 0.0f, 0.0f, 0.375f, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, 0.0f, 0.25f, 0.0f, 0.375f, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, -0.25f, 0.25f, 0.375f, 0.75f, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, -0.5f, -0.25f, 0.375f, 0.75f, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, 0.25f, 0.5f, 0.375f, 0.75f, alpha);
        RotationPresetEditorState.drawLimb(originX, originY, bodyW, bodyH, -0.25f, 0.25f, 0.75f, 1.0f, alpha);
    }

    public static float[] toScreen(float originX, float originY, float bodyW, float bodyH, float nx, float ny) {
        return new float[]{originX + nx * bodyW, originY - ny * bodyH};
    }

    public static boolean hitModel(float nx, float ny) {
        if (ny < 0.0f || ny > 1.0f) {
            return false;
        }
        if (RotationPresetEditorState.inBox(nx, ny, -0.25f, 0.25f, 0.75f, 1.0f)) {
            return true;
        }
        if (RotationPresetEditorState.inBox(nx, ny, -0.25f, 0.25f, 0.375f, 0.75f)) {
            return true;
        }
        if (RotationPresetEditorState.inBox(nx, ny, -0.5f, -0.25f, 0.375f, 0.75f)) {
            return true;
        }
        if (RotationPresetEditorState.inBox(nx, ny, 0.25f, 0.5f, 0.375f, 0.75f)) {
            return true;
        }
        if (ny <= 0.375f) {
            if (nx >= -0.25f && nx < 0.0f) {
                return true;
            }
            if (nx >= 0.0f && nx <= 0.25f) {
                return true;
            }
        }
        return false;
    }

    private static boolean inBox(float x, float y, float x0, float x1, float y0, float y1) {
        return x >= x0 && x <= x1 && y >= y0 && y <= y1;
    }

    private static void drawLimb(float ox, float oy, float bw, float bh, float x0, float x1, float y0, float y1, float a) {
        float px = ox + x0 * bw;
        float py = oy - y1 * bh;
        float pw = (x1 - x0) * bw;
        float ph = (y1 - y0) * bh;
        int fill = ColorUtil.rgba(86, 112, 162, Math.round(82.0f * a));
        int edge = ColorUtil.rgba(155, 188, 238, Math.round(65.0f * a));
        Render2D.outline(px, py, pw, ph, 1.5f, 1.0f, edge);
        Render2D.rect(px, py, pw, ph, 1.5f, fill);
    }

    private static void drawGround(float ox, float oy, float bw, float bh, float a) {
        float top = oy - bh;
        Render2D.rect(ox - bw * 0.52f, top - 4.0f, bw * 1.04f, bh + 10.0f, 1.5f, ColorUtil.rgba(70, 95, 140, Math.round(10.0f * a)));
        Render2D.rect(ox - bw * 0.25f, oy - 1.0f, bw * 0.5f, 6.0f, 1.5f, ColorUtil.rgba(95, 160, 255, Math.round(20.0f * a)));
    }
}

