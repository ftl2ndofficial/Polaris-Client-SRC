package polaris.utils.render.item;

import polaris.utils.render.item.RenderItemGlintMode;

public record RenderItemOptions(float alpha, int color, RenderItemGlintMode glintMode, boolean showCount, boolean showDurability, float glintStrength) {
    private static final RenderItemOptions DEFAULTS = new RenderItemOptions(1.0f, -1, RenderItemGlintMode.AUTO, true, true, 0.62f);
    private static final RenderItemOptions COUNT_NO_DURABILITY = new RenderItemOptions(1.0f, -1, RenderItemGlintMode.AUTO, true, false, 0.62f);
    private static final RenderItemOptions NO_DECORATIONS = new RenderItemOptions(1.0f, -1, RenderItemGlintMode.AUTO, false, false, 0.62f);

    public RenderItemOptions {
        alpha = RenderItemOptions.clamp(alpha, 0.0f, 1.0f);
        color = RenderItemOptions.normalizeColor(color);
        glintMode = glintMode == null ? RenderItemGlintMode.AUTO : glintMode;
        glintStrength = RenderItemOptions.clamp(glintStrength, 0.0f, 1.0f);
    }

    public static RenderItemOptions defaults() {
        return DEFAULTS;
    }

    public static RenderItemOptions decorated(float alpha) {
        return alpha >= 0.999f ? DEFAULTS : new RenderItemOptions(alpha, -1, RenderItemGlintMode.AUTO, true, true, 0.62f);
    }

    public static RenderItemOptions countNoDurability(float alpha) {
        return alpha >= 0.999f ? COUNT_NO_DURABILITY : new RenderItemOptions(alpha, -1, RenderItemGlintMode.AUTO, true, false, 0.62f);
    }

    public static RenderItemOptions noDecorations(float alpha) {
        return alpha >= 0.999f ? NO_DECORATIONS : new RenderItemOptions(alpha, -1, RenderItemGlintMode.AUTO, false, false, 0.62f);
    }

    public RenderItemOptions alpha(float alpha) {
        return new RenderItemOptions(alpha, this.color, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
    }

    public RenderItemOptions color(int color) {
        return new RenderItemOptions(this.alpha, color, this.glintMode, this.showCount, this.showDurability, this.glintStrength);
    }

    public RenderItemOptions glint(RenderItemGlintMode mode) {
        return new RenderItemOptions(this.alpha, this.color, mode, this.showCount, this.showDurability, this.glintStrength);
    }

    public RenderItemOptions count(boolean showCount) {
        return new RenderItemOptions(this.alpha, this.color, this.glintMode, showCount, this.showDurability, this.glintStrength);
    }

    public RenderItemOptions durability(boolean showDurability) {
        return new RenderItemOptions(this.alpha, this.color, this.glintMode, this.showCount, showDurability, this.glintStrength);
    }

    public RenderItemOptions glintStrength(float glintStrength) {
        return new RenderItemOptions(this.alpha, this.color, this.glintMode, this.showCount, this.showDurability, glintStrength);
    }

    private static int normalizeColor(int color) {
        if ((color & 0xFF000000) == 0 && (color & 0xFFFFFF) != 0) {
            return color | 0xFF000000;
        }
        return color;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}

