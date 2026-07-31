package polaris.utils.render.ui.image;

import polaris.utils.render.color.ColorUtil;

public record BuiltImage(String texture, float x, float y, float size, float explicitWidth, float explicitHeight, float radius, float smoothness, boolean nearestFilter, float rotationDegrees, float rotationOriginX, float rotationOriginY, float u0, float v0, float u1, float v1, int colorTopLeft, int colorTopRight, int colorBottomRight, int colorBottomLeft) {
    public static final int DEFAULT_COLOR = ColorUtil.WHITE;
    public static final float DEFAULT_SMOOTHNESS = 1.0f;

    public BuiltImage(String texture, float x, float y, float size, float radius) {
        this(texture, x, y, size, 0.0f, 0.0f, radius, 1.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, DEFAULT_COLOR, DEFAULT_COLOR, DEFAULT_COLOR, DEFAULT_COLOR);
    }

    public BuiltImage(String texture, float x, float y, float size, float radius, int color) {
        this(texture, x, y, size, 0.0f, 0.0f, radius, 1.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, color, color, color, color);
    }

    public BuiltImage(String texture, float x, float y, float width, float height, float radius) {
        this(texture, x, y, 0.0f, width, height, radius, 1.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, DEFAULT_COLOR, DEFAULT_COLOR, DEFAULT_COLOR, DEFAULT_COLOR);
    }

    public BuiltImage(String texture, float x, float y, float width, float height, float radius, int color) {
        this(texture, x, y, 0.0f, width, height, radius, 1.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, color, color, color, color);
    }

    public boolean visible() {
        return this.texture != null && !this.texture.isBlank() && (this.size > 0.0f || this.explicitWidth > 0.0f && this.explicitHeight > 0.0f) && (BuiltImage.effectiveAlpha(this.colorTopLeft) > 0 || BuiltImage.effectiveAlpha(this.colorTopRight) > 0 || BuiltImage.effectiveAlpha(this.colorBottomRight) > 0 || BuiltImage.effectiveAlpha(this.colorBottomLeft) > 0);
    }

    public boolean hasExplicitDimensions() {
        return this.explicitWidth > 0.0f && this.explicitHeight > 0.0f;
    }

    public BuiltImage withColors(int ... colors) {
        if (colors == null || colors.length == 0) {
            return this;
        }
        if (colors.length == 1) {
            return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, colors[0], colors[0], colors[0], colors[0]);
        }
        if (colors.length == 2) {
            return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, colors[0], colors[1], colors[1], colors[0]);
        }
        if (colors.length == 3) {
            return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, colors[0], colors[1], colors[2], colors[0]);
        }
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, colors[0], colors[1], colors[2], colors[3]);
    }

    public BuiltImage withColor(int color) {
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, color, color, color, color);
    }

    public BuiltImage withRotation(float rotationDegrees, float originX, float originY) {
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, rotationDegrees, originX, originY, this.u0, this.v0, this.u1, this.v1, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft);
    }

    public BuiltImage withUv(float u0, float v0, float u1, float v1) {
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, u0, v0, u1, v1, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft);
    }

    public BuiltImage withSmoothness(float smoothness) {
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, smoothness, this.nearestFilter, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft);
    }

    public BuiltImage withNearestFilter() {
        return new BuiltImage(this.texture, this.x, this.y, this.size, this.explicitWidth, this.explicitHeight, this.radius, this.smoothness, true, this.rotationDegrees, this.rotationOriginX, this.rotationOriginY, this.u0, this.v0, this.u1, this.v1, this.colorTopLeft, this.colorTopRight, this.colorBottomRight, this.colorBottomLeft);
    }

    private static int alpha(int color) {
        return color >>> 24 & 0xFF;
    }

    private static int effectiveAlpha(int color) {
        int alpha = BuiltImage.alpha(color);
        return alpha == 0 && (color & 0xFFFFFF) != 0 ? 255 : alpha;
    }
}

