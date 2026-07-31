package polaris.api.module.impl.combat.aura;

import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.aura.Angle;

public final class MathAngle {
    private MathAngle() {
    }

    public static Angle fromVec2f(Vec2f vector) {
        return new Angle(vector.y, vector.x);
    }

    public static Angle fromVec3d(Vec3d vector) {
        return new Angle((float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(vector.z, vector.x)) - 90.0)), (float)MathHelper.wrapDegrees((double)Math.toDegrees(-Math.atan2(vector.y, Math.hypot(vector.x, vector.z)))));
    }

    public static Angle fromTo(Vec3d from, Vec3d to) {
        return MathAngle.fromVec3d(to.subtract(from));
    }

    public static Angle calculateDelta(Angle start, Angle end) {
        return new Angle(MathHelper.wrapDegrees((float)(end.getYaw() - start.getYaw())), MathHelper.wrapDegrees((float)(end.getPitch() - start.getPitch())));
    }

    public static Angle calculateAngle(Vec3d to) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return Angle.DEFAULT;
        }
        return MathAngle.fromVec3d(to.subtract(client.player.getEyePos()));
    }

    public static Angle cameraAngle() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return Angle.DEFAULT;
        }
        return new Angle(client.player.getYaw(), client.player.getPitch());
    }

    public static double difference(Angle first, Angle second) {
        if (first == null || second == null) {
            return 0.0;
        }
        Angle delta = MathAngle.calculateDelta(first, second);
        return Math.hypot(delta.getYaw(), delta.getPitch());
    }
}

