package polaris.utils.math;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.settings.bind.KeyBind;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;

public final class MathUtils {
    public static final double PI2 = Math.PI * 2;

    private MathUtils() {
    }

    public static int getRandom(int min, int max) {
        if (min == max) {
            return min;
        }
        if (min > max) {
            int tmp = min;
            min = max;
            max = tmp;
        }
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public static float getRandom(float min, float max) {
        return (float)MathUtils.getRandom((double)min, (double)max);
    }

    public static double getRandom(double min, double max) {
        if (min == max) {
            return min;
        }
        if (min > max) {
            double tmp = min;
            min = max;
            max = tmp;
        }
        return ThreadLocalRandom.current().nextDouble(min, max);
    }

    public static double computeGcd() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.options == null) {
            return 0.0;
        }
        double factor = (Double)client.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
        return factor * factor * factor * 1.2;
    }

    public static float clamp(float value, float min, float max) {
        return value < min ? min : Math.min(value, max);
    }

    public static boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= (double)x && mouseX <= (double)(x + width) && mouseY >= (double)y && mouseY <= (double)(y + height);
    }

    public static Decelerate createAnimation(int ms, Direction direction) {
        Decelerate animation = new Decelerate();
        animation.setMs(ms);
        animation.setValue(1.0);
        animation.setDirection(direction);
        animation.counter.setTime(System.currentTimeMillis() - (long)ms - 1L);
        return animation;
    }

    public static String shortBind(KeyBind bind) {
        if (bind == null || !bind.isBound()) {
            return "...";
        }
        return bind.getDisplayName().replace("MOUSE ", "M").replace("L SHIFT", "LSH").replace("R SHIFT", "RSH").replace("L CTRL", "LCT").replace("R CTRL", "RCT").replace("SPACE", "SPC");
    }

    public static float interpolate(float prev, float to, float value) {
        return prev + (to - prev) * value;
    }

    public static double interpolate(double prev, double to, double value) {
        return prev + (to - prev) * value;
    }

    public static float interpolate(float prev, float to) {
        return MathHelper.lerp((float)MathUtils.tickDelta(), (float)prev, (float)to);
    }

    public static double interpolate(double prev, double to) {
        return MathHelper.lerp((double)MathUtils.tickDelta(), (double)prev, (double)to);
    }

    public static Vec3d interpolate(Vec3d previous, Vec3d current) {
        if (previous == null || current == null) {
            return Vec3d.ZERO;
        }
        return new Vec3d(MathUtils.interpolate(previous.x, current.x), MathUtils.interpolate(previous.y, current.y), MathUtils.interpolate(previous.z, current.z));
    }

    public static Vec3d interpolate(Entity entity) {
        if (entity == null) {
            return Vec3d.ZERO;
        }
        return new Vec3d(MathUtils.interpolate(entity.lastX, entity.getX()), MathUtils.interpolate(entity.lastY, entity.getY()), MathUtils.interpolate(entity.lastZ, entity.getZ()));
    }

    private static float tickDelta() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getRenderTickCounter() == null) {
            return 1.0f;
        }
        return client.getRenderTickCounter().getTickProgress(false);
    }
}

