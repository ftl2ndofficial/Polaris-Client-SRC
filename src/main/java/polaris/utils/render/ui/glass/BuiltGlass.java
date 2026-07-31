package polaris.utils.render.ui.glass;

import net.minecraft.client.gui.DrawContext;
import polaris.utils.render.ui.glass.GlassRenderer;

public record BuiltGlass(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
    public BuiltGlass(float x, float y, float width, float height, float[] radius, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        this(x, y, width, height, BuiltGlass.radiusValue(radius, 0), BuiltGlass.radiusValue(radius, 1), BuiltGlass.radiusValue(radius, 2), BuiltGlass.radiusValue(radius, 3), color, globalAlpha, fresnelPower, fresnelColor, baseAlpha, fresnelInvert, fresnelMix, distortStrength, squirt, z);
    }

    public void render(DrawContext graphics) {
        GlassRenderer.getInstance().draw(graphics, this);
    }

    public boolean visible() {
        return this.width > 0.0f && this.height > 0.0f && this.globalAlpha > 0.0f && (this.baseAlpha > 0.0f || this.fresnelColor >>> 24 != 0);
    }

    private static float radiusValue(float[] radius, int index) {
        if (radius == null || index < 0 || index >= radius.length) {
            return 0.0f;
        }
        return radius[index];
    }
}

