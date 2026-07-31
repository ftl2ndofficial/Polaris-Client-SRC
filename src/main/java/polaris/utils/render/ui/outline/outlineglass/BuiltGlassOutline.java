package polaris.utils.render.ui.outline.outlineglass;

import net.minecraft.client.gui.DrawContext;
import polaris.utils.render.ui.outline.outlineglass.GlassOutlineRenderer;

public record BuiltGlassOutline(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float smoothness, float z) {
    public static final float DEFAULT_SMOOTHNESS = 1.0f;

    public BuiltGlassOutline(float x, float y, float width, float height, float[] radius, float thickness, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        this(x, y, width, height, BuiltGlassOutline.radiusValue(radius, 0), BuiltGlassOutline.radiusValue(radius, 1), BuiltGlassOutline.radiusValue(radius, 2), BuiltGlassOutline.radiusValue(radius, 3), thickness, color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, 1.0f, z);
    }

    public void render(DrawContext graphics) {
        GlassOutlineRenderer.getInstance().draw(graphics, this);
    }

    public boolean visible() {
        return this.width > 0.0f && this.height > 0.0f && this.thickness > 0.0f && this.globalAlpha > 0.0f && (this.color >>> 24 != 0 || this.baseAlpha > 0.0f || this.fresnelColor >>> 24 != 0);
    }

    private static float radiusValue(float[] radius, int index) {
        if (radius == null || index < 0 || index >= radius.length) {
            return 0.0f;
        }
        return radius[index];
    }
}

