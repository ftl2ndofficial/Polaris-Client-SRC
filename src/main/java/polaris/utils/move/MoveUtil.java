package polaris.utils.move;

import java.util.Objects;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.input.Input;
import polaris.api.module.impl.combat.aura.AngleConnection;

public final class MoveUtil {
    private static final MinecraftClient MC = MinecraftClient.getInstance();

    private MoveUtil() {
    }

    public static boolean hasPlayerMovement() {
        if (MoveUtil.MC.player == null || MoveUtil.MC.player.input == null) {
            return false;
        }
        Input input = MoveUtil.MC.player.input;
        if (input.hasForwardMovement()) {
            return true;
        }
        Vec2f movement = input.getMovementInput();
        return movement.x != 0.0f || movement.y != 0.0f;
    }

    public static double getDistanceToGround() {
        if (MoveUtil.MC.player == null || MoveUtil.MC.world == null) {
            return 256.0;
        }
        for (double y = MoveUtil.MC.player.getY(); y > (double)MoveUtil.MC.world.getBottomY(); y -= 0.1) {
            if (MoveUtil.MC.world.getBlockState(MoveUtil.MC.player.getBlockPos().down((int)(MoveUtil.MC.player.getY() - y + 1.0))).isAir()) continue;
            return MoveUtil.MC.player.getY() - y;
        }
        return 256.0;
    }

    public static double getDegreesRelativeToView(Vec3d positionRelativeToPlayer, float yaw) {
        float optimalYaw = (float)Math.atan2(-positionRelativeToPlayer.x, positionRelativeToPlayer.z);
        double currentYaw = Math.toRadians(MathHelper.wrapDegrees((float)yaw));
        return Math.toDegrees(MathHelper.wrapDegrees((float)((float)((double)optimalYaw - currentYaw))));
    }

    public static void setVelocity(double velocity) {
        if (MoveUtil.MC.player == null) {
            return;
        }
        double[] direction = MoveUtil.calculateDirection(velocity);
        MoveUtil.MC.player.setVelocity(direction[0], MoveUtil.MC.player.getVelocity().getY(), direction[1]);
    }

    public static double[] forward(double distance) {
        if (MoveUtil.MC.player == null || MoveUtil.MC.player.input == null) {
            return new double[]{0.0, 0.0};
        }
        Vec2f movement = MoveUtil.MC.player.input.getMovementInput();
        float forward = movement.y;
        float sideways = movement.x;
        float yaw = AngleConnection.INSTANCE.getRotation().getYaw();
        if (forward != 0.0f) {
            if (sideways > 0.0f) {
                yaw += forward > 0.0f ? -45.0f : 45.0f;
            } else if (sideways < 0.0f) {
                yaw += forward > 0.0f ? 45.0f : -45.0f;
            }
            sideways = 0.0f;
            forward = forward > 0.0f ? 1.0f : -1.0f;
        }
        double sin = Math.sin(Math.toRadians(yaw + 90.0f));
        double cos = Math.cos(Math.toRadians(yaw + 90.0f));
        return new double[]{(double)forward * distance * cos + (double)sideways * distance * sin, (double)forward * distance * sin - (double)sideways * distance * cos};
    }

    public static double[] calculateDirection(double distance) {
        if (MoveUtil.MC.player == null || MoveUtil.MC.player.input == null) {
            return new double[]{0.0, 0.0};
        }
        Vec2f movement = MoveUtil.MC.player.input.getMovementInput();
        return MoveUtil.calculateDirection(movement.y, movement.x, distance);
    }

    public static double[] calculateDirection(float forward, float sideways, double distance) {
        float yaw = AngleConnection.INSTANCE.getRotation().getYaw();
        if (forward != 0.0f) {
            if (sideways > 0.0f) {
                yaw += forward > 0.0f ? -45.0f : 45.0f;
            } else if (sideways < 0.0f) {
                yaw += forward > 0.0f ? 45.0f : -45.0f;
            }
            sideways = 0.0f;
            forward = forward > 0.0f ? 1.0f : -1.0f;
        }
        double sin = Math.sin(Math.toRadians(yaw + 90.0f));
        double cos = Math.cos(Math.toRadians(yaw + 90.0f));
        double x = (double)forward * distance * cos + (double)sideways * distance * sin;
        double z = (double)forward * distance * sin - (double)sideways * distance * cos;
        return new double[]{x, z};
    }

    public static boolean moveKeyPressed(int keyNumber) {
        if (MoveUtil.MC.options == null) {
            return false;
        }
        boolean w = MoveUtil.MC.options.forwardKey.isPressed();
        boolean a = MoveUtil.MC.options.leftKey.isPressed();
        boolean s = MoveUtil.MC.options.backKey.isPressed();
        boolean d = MoveUtil.MC.options.rightKey.isPressed();
        return keyNumber == 0 ? w : (keyNumber == 1 ? a : (keyNumber == 2 ? s : keyNumber == 3 && d));
    }

    public static boolean w() {
        return MoveUtil.moveKeyPressed(0);
    }

    public static boolean a() {
        return MoveUtil.moveKeyPressed(1);
    }

    public static boolean s() {
        return MoveUtil.moveKeyPressed(2);
    }

    public static boolean d() {
        return MoveUtil.moveKeyPressed(3);
    }

    public static float moveYaw(float entityYaw) {
        return entityYaw + (float)(!MoveUtil.a() || !MoveUtil.d() || MoveUtil.w() && MoveUtil.s() || !MoveUtil.w() && !MoveUtil.s() ? (MoveUtil.w() && MoveUtil.s() && (!MoveUtil.a() || !MoveUtil.d()) && (MoveUtil.a() || MoveUtil.d()) ? (MoveUtil.a() ? -90 : (MoveUtil.d() ? 90 : 0)) : (MoveUtil.a() && MoveUtil.d() && (!MoveUtil.w() || !MoveUtil.s()) || MoveUtil.w() && MoveUtil.s() && (!MoveUtil.a() || !MoveUtil.d()) ? 0 : (!(MoveUtil.a() || MoveUtil.d() || MoveUtil.s()) ? 0 : (MoveUtil.w() && !MoveUtil.s() ? 45 : (MoveUtil.s() && !MoveUtil.w() ? (!MoveUtil.a() && !MoveUtil.d() ? 180 : 135) : (!(!MoveUtil.w() && !MoveUtil.s() || MoveUtil.w() && MoveUtil.s()) ? 0 : 90))) * (MoveUtil.a() ? -1 : 1)))) : (MoveUtil.w() ? 0 : (MoveUtil.s() ? 180 : 0)));
    }

    public static float calculateBodyYaw(float yaw, float prevBodyYaw, double prevX, double prevZ, double currentX, double currentZ, float handSwingProgress) {
        double motionX = currentX - prevX;
        double motionZ = currentZ - prevZ;
        float motionSquared = (float)(motionX * motionX + motionZ * motionZ);
        float bodyYaw = prevBodyYaw;
        if (motionSquared > 0.0025000002f) {
            float movementYaw = (float)MathHelper.atan2((double)motionZ, (double)motionX) * 57.295776f - 90.0f;
            float yawDiff = MathHelper.abs((float)(MathHelper.wrapDegrees((float)yaw) - movementYaw));
            bodyYaw = 95.0f < yawDiff && yawDiff < 265.0f ? movementYaw - 180.0f : movementYaw;
        }
        if (MoveUtil.MC.player != null && MoveUtil.MC.player.handSwingProgress - 0.2f > 0.0f) {
            bodyYaw = yaw;
        }
        float deltaYaw = MathHelper.wrapDegrees((float)(bodyYaw - prevBodyYaw));
        bodyYaw = prevBodyYaw + deltaYaw * 0.3f;
        float yawOffsetDiff = MathHelper.wrapDegrees((float)(yaw - bodyYaw));
        float maxHeadRotation = 52.0f;
        if (Math.abs(yawOffsetDiff) > maxHeadRotation) {
            bodyYaw += yawOffsetDiff - (float)MathHelper.sign((double)yawOffsetDiff) * maxHeadRotation;
        }
        return bodyYaw;
    }

    public static PlayerInput getDirectionalInputForDegrees(PlayerInput input, double degrees, float deadAngle) {
        Objects.requireNonNull(input, "input");
        boolean forward = input.comp_3159();
        boolean backward = input.comp_3160();
        boolean left = input.comp_3161();
        boolean right = input.comp_3162();
        if (degrees >= (double)(-90.0f + deadAngle) && degrees <= (double)(90.0f - deadAngle)) {
            forward = true;
        } else if (degrees < (double)(-90.0f - deadAngle) || degrees > (double)(90.0f + deadAngle)) {
            backward = true;
        }
        if (degrees >= (double)(0.0f + deadAngle) && degrees <= (double)(180.0f - deadAngle)) {
            right = true;
        } else if (degrees >= (double)(-180.0f + deadAngle) && degrees <= (double)(0.0f - deadAngle)) {
            left = true;
        }
        return new PlayerInput(forward, backward, left, right, input.comp_3163(), input.comp_3164(), input.comp_3165());
    }

    public static PlayerInput getDirectionalInputForDegrees(PlayerInput input, double degrees) {
        return MoveUtil.getDirectionalInputForDegrees(input, degrees, 20.0f);
    }
}

