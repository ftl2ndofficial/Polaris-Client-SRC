package polaris.utils.render.ui.arc;

import java.util.Arrays;
import net.minecraft.client.gui.DrawContext;
import polaris.utils.render.ui.arc.ArcRenderer;

public record BuiltArc(float x, float y, float size, float thickness, float degree, float rotation, int[] colors) {
    public BuiltArc {
        colors = BuiltArc.normalizeColors(colors);
    }

    public BuiltArc(float x, float y, float size, float thickness, float degree, float rotation, int color) {
        this(x, y, size, thickness, degree, rotation, new int[]{color});
    }

    public void render(DrawContext graphics) {
        ArcRenderer.getInstance().draw(graphics, this);
    }

    public boolean visible() {
        return this.size > 0.0f && this.thickness > 0.0f && this.degree > 0.0f && this.hasVisibleColor();
    }

    private boolean hasVisibleColor() {
        for (int color : this.colors) {
            if (color >>> 24 == 0) continue;
            return true;
        }
        return false;
    }

    private static int[] normalizeColors(int[] colors) {
        if (colors == null || colors.length == 0) {
            return new int[9];
        }
        if (colors.length == 1) {
            int color = colors[0];
            int[] result = new int[9];
            Arrays.fill(result, color);
            return result;
        }
        int[] result = new int[9];
        for (int i = 0; i < result.length; ++i) {
            result[i] = i < colors.length ? colors[i] : colors[colors.length - 1];
        }
        return result;
    }
}

