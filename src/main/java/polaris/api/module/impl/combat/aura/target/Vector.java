package polaris.api.module.impl.combat.aura.target;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public final class Vector {
    private Vector() {
    }

    public static Vec3d hitbox(Entity entity, float x, float y, float z, float width) {
        MinecraftClient client = MinecraftClient.getInstance();
        double wHalf = entity.getWidth() / width;
        double yExpand = MathHelper.clamp((double)(entity.getEyeY() - entity.getY()), (double)0.0, (double)entity.getHeight());
        double xExpand = MathHelper.clamp((double)(client.player.getX() - entity.getX()), (double)(-wHalf), (double)wHalf);
        double zExpand = MathHelper.clamp((double)(client.player.getZ() - entity.getZ()), (double)(-wHalf), (double)wHalf);
        return new Vec3d(entity.getX() + xExpand / (double)x, entity.getY() + yExpand / (double)y, entity.getZ() + zExpand / (double)z);
    }
}

