package polaris.api.drag.core;

import net.minecraft.client.MinecraftClient;
import polaris.utils.render.ui.Render2DCoordinateSpace;

public record ElementScreen(float width, float height, float coordinateScale) {
    public static ElementScreen current() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) {
            return new ElementScreen(1.0f, 1.0f, 1.0f);
        }
        float scale = Render2DCoordinateSpace.guiIndependentScale();
        float safeScale = Math.max(1.0E-4f, scale);
        return new ElementScreen(Math.max(1.0f, (float)client.getWindow().getScaledWidth() / safeScale), Math.max(1.0f, (float)client.getWindow().getScaledHeight() / safeScale), scale);
    }

    public float clampX(float x, float width, float margin) {
        float max = Math.max(margin, this.width - width - margin);
        return ElementScreen.clamp(x, margin, max);
    }

    public float clampY(float y, float height, float margin) {
        float max = Math.max(margin, this.height - height - margin);
        return ElementScreen.clamp(y, margin, max);
    }

    public boolean valid() {
        return this.width > 0.0f && this.height > 0.0f && Float.isFinite(this.width) && Float.isFinite(this.height);
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}

