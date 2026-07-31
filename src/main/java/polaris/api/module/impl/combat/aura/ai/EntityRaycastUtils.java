package polaris.api.module.impl.combat.aura.ai;

import java.util.Optional;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;

public final class EntityRaycastUtils {
    private EntityRaycastUtils() {
    }

    private static MinecraftClient mc() {
        return MinecraftClient.getInstance();
    }

    public static boolean check4(float pitch, float yaw, double reach, Entity entity, boolean ignoreBlocks) {
        if (EntityRaycastUtils.mc().player != null && EntityRaycastUtils.mc().world != null && entity != null) {
            Vec3d start = EntityRaycastUtils.mc().player.getEyePos();
            Vec3d dir = EntityRaycastUtils.resolve4(pitch, yaw);
            Vec3d end = start.add(dir.multiply(reach));
            Box box = entity.getBoundingBox().expand((double)entity.getTargetingMargin());
            Optional hit = box.raycast(start, end);
            if (box.contains(start)) {
                return true;
            }
            if (hit.isEmpty()) {
                return false;
            }
            if (ignoreBlocks) {
                return true;
            }
            HitResult blockHit = EntityRaycastUtils.resolve5(start, end, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE);
            return blockHit.getType() == HitResult.Type.MISS || ((Vec3d)hit.get()).squaredDistanceTo(start) < blockHit.getPos().squaredDistanceTo(start);
        }
        return false;
    }

    public static Vec3d resolve4(float pitch, float yaw) {
        float f = -yaw * ((float)Math.PI / 180) - (float)Math.PI;
        float g = -pitch * ((float)Math.PI / 180);
        float h = MathHelper.cos((double)f);
        float i = MathHelper.sin((double)f);
        float j = -MathHelper.cos((double)g);
        float k = MathHelper.sin((double)g);
        return new Vec3d((double)(i * j), (double)k, (double)(h * j));
    }

    public static HitResult resolve5(Vec3d start, Vec3d end, RaycastContext.ShapeType block, RaycastContext.FluidHandling fluid) {
        return EntityRaycastUtils.mc().world.raycast(new RaycastContext(start, end, block, fluid, (Entity)EntityRaycastUtils.mc().player));
    }
}

