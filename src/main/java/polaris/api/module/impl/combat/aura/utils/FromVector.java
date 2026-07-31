package polaris.api.module.impl.combat.aura.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.aura.util.StopWatch;

public final class FromVector {
    private static final Random RANDOM = new Random();
    private static final StopWatch POINT_TIMER = new StopWatch();
    private static final StopWatch UPDATE_TIMER = new StopWatch();
    private static final List<Vec3d> CACHED_OFFSETS = new ArrayList<Vec3d>();
    private static int currentPointIndex;

    private FromVector() {
    }

    public static Vec3d hitbox(Entity entity, float x, float y, float z, float width) {
        MinecraftClient client = MinecraftClient.getInstance();
        double wHalf = entity.getWidth() / width;
        double yExpand = MathHelper.clamp((double)(entity.getEyeY() - entity.getY()), (double)0.0, (double)entity.getHeight());
        double xExpand = MathHelper.clamp((double)(client.player.getX() - entity.getX()), (double)(-wHalf), (double)wHalf);
        double zExpand = MathHelper.clamp((double)(client.player.getZ() - entity.getZ()), (double)(-wHalf), (double)wHalf);
        return new Vec3d(entity.getX() + xExpand / (double)x, entity.getY() + yExpand / (double)y, entity.getZ() + zExpand / (double)z);
    }

    public static Vec3d closest(Entity entity) {
        if (entity == null) {
            return Vec3d.ZERO;
        }
        Vec3d playerEyes = MinecraftClient.getInstance().player.getEyePos();
        double closestX = MathHelper.clamp((double)playerEyes.x, (double)entity.getBoundingBox().minX, (double)entity.getBoundingBox().maxX);
        double closestY = MathHelper.clamp((double)playerEyes.y, (double)entity.getBoundingBox().minY, (double)entity.getBoundingBox().maxY);
        double closestZ = MathHelper.clamp((double)playerEyes.z, (double)entity.getBoundingBox().minZ, (double)entity.getBoundingBox().maxZ);
        return new Vec3d(closestX, closestY, closestZ);
    }

    public static Vec3d getBestPoint(Vec3d pos, Entity entity) {
        if (entity == null) {
            return Vec3d.ZERO;
        }
        return new Vec3d(MathHelper.clamp((double)pos.x, (double)entity.getBoundingBox().minX, (double)entity.getBoundingBox().maxX), MathHelper.clamp((double)pos.y, (double)entity.getBoundingBox().minY, (double)entity.getBoundingBox().maxY), MathHelper.clamp((double)pos.z, (double)entity.getBoundingBox().minZ, (double)entity.getBoundingBox().maxZ));
    }

    public static Vec3d brain(Entity entity, float min, float max) {
        double distance = MinecraftClient.getInstance().player.getEntityPos().distanceTo(entity.getEntityPos());
        double normalizedDistance = MathHelper.clamp((double)((distance - (double)min) / (double)(max - min)), (double)0.0, (double)1.0);
        double targetHeight = 0.2 + 0.6000000000000001 * normalizedDistance;
        return new Vec3d(entity.getX(), entity.getY() + (double)entity.getHeight() * targetHeight, entity.getZ());
    }

    public static Vec3d custom(Entity entity, int pointCount, float switchDelay) {
        if (entity == null) {
            return Vec3d.ZERO;
        }
        if (UPDATE_TIMER.every(1000.0) || CACHED_OFFSETS.isEmpty()) {
            FromVector.generateRandomPoints(entity, pointCount);
            currentPointIndex = 0;
            POINT_TIMER.reset();
        }
        if (POINT_TIMER.finished(switchDelay)) {
            currentPointIndex = (currentPointIndex + 1) % CACHED_OFFSETS.size();
            POINT_TIMER.reset();
        }
        return CACHED_OFFSETS.isEmpty() ? entity.getEntityPos() : entity.getEntityPos().add(CACHED_OFFSETS.get(currentPointIndex));
    }

    private static void generateRandomPoints(Entity entity, int pointCount) {
        CACHED_OFFSETS.clear();
        double width = entity.getWidth();
        double height = entity.getHeight();
        for (int i = 0; i < pointCount; ++i) {
            CACHED_OFFSETS.add(new Vec3d((RANDOM.nextDouble() - 0.5) * width, RANDOM.nextDouble() * height, (RANDOM.nextDouble() - 0.5) * width));
        }
    }
}

