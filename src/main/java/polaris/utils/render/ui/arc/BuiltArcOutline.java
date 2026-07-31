package polaris.utils.render.ui.arc;

import net.minecraft.client.gui.DrawContext;
import polaris.utils.render.ui.arc.ArcOutlineRenderer;

public record BuiltArcOutline(float x, float y, float size, float arcThickness, float degree, float rotation, float outlineThickness, int fillColor, int outlineColor) {
    public void render(DrawContext graphics) {
        ArcOutlineRenderer.getInstance().draw(graphics, this);
    }

    public boolean visible() {
        return this.size > 0.0f && this.arcThickness > 0.0f && this.degree > 0.0f && this.outlineThickness > 0.0f && (this.fillColor >>> 24 != 0 || this.outlineColor >>> 24 != 0);
    }
}

