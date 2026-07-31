package polaris.utils.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.OverlayTexture;

public final class WorldVertex {
    private static final int FULL_BRIGHT = 0xF000F0;

    private WorldVertex() {
    }

    public static void textured(VertexConsumer consumer, MatrixStack.Entry pose, float x, float y, float z, float u, float v, int color) {
        consumer.vertex(pose, x, y, z).texture(u, v).color(color).overlay(OverlayTexture.DEFAULT_UV).light(0xF000F0).normal(pose, 0.0f, 0.0f, 1.0f);
    }
}

