package polaris.utils.render.ui.shine;

public record BuiltShine(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float smoothness, float progress, float dirX, float dirY, float bandWidth, float intensity, int color) {
    public BuiltShine(float x, float y, float width, float height, float radius, float smoothness, float progress, float dirX, float dirY, float bandWidth, float intensity, int color) {
        this(x, y, width, height, radius, radius, radius, radius, smoothness, progress, dirX, dirY, bandWidth, intensity, color);
    }

    public boolean visible() {
        return this.width > 0.0f && this.height > 0.0f && this.intensity > 0.001f;
    }
}

