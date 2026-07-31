package polaris.utils.modules.warden.rotation;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import polaris.utils.modules.warden.rotation.FreeLookController;
import polaris.utils.modules.warden.rotation.Rotation;

public final class RotationController {
    public static RotationControllerState2 rotationControllerState2 = RotationControllerState2.IDLE;
    public static float floatValue;
    public static float floatValue2;
    public static float floatValue3;
    public static float floatValue4;
    public static int intValue;
    public static int intValue2;
    public static int intValue3;
    public static Rotation rotation;
    public static boolean flag;

    private RotationController() {
    }

    public static boolean check() {
        return !rotationControllerState2.equals((Object)RotationControllerState2.IDLE);
    }

    public static void invoke3(Rotation rotation2, float f, float g, float h, float i, int j, int k, boolean bl) {
        rotation = rotation2;
        floatValue = Math.max(0.05f, f);
        floatValue2 = Math.max(0.05f, g);
        floatValue3 = h;
        floatValue4 = i;
        intValue = j;
        intValue2 = k;
        flag = bl;
        if (rotation2 != null) {
            FreeLookController.active = false;
            if (rotationControllerState2 == RotationControllerState2.IDLE) {
                FreeLookController.beginMouseCapture();
            }
            rotationControllerState2 = RotationControllerState2.AIM;
            RotationController.applyToPlayer(rotation2, false);
        } else {
            RotationController.clear();
        }
    }

    public static void applyToPlayer(Rotation target, boolean snapIfClose) {
        float maxPitch;
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || target == null) {
            return;
        }
        float curYaw = player.getYaw();
        float curPitch = player.getPitch();
        float dy = MathHelper.wrapDegrees((float)(target.floatValue - curYaw));
        float dp = target.floatValue2 - curPitch;
        float maxYaw = floatValue > 0.0f ? floatValue : 45.0f;
        float f = maxPitch = floatValue2 > 0.0f ? floatValue2 : 45.0f;
        if (snapIfClose && Math.hypot(dy, dp) < 3.0) {
            maxYaw = 180.0f;
            maxPitch = 180.0f;
        }
        float stepYaw = MathHelper.clamp((float)dy, (float)(-maxYaw), (float)maxYaw);
        float stepPitch = MathHelper.clamp((float)dp, (float)(-maxPitch), (float)maxPitch);
        float newYaw = curYaw + stepYaw;
        float newPitch = MathHelper.clamp((float)(curPitch + stepPitch), (float)-90.0f, (float)90.0f);
        player.setYaw(newYaw);
        player.setPitch(newPitch);
        player.lastYaw = newYaw;
        player.lastPitch = newPitch;
        player.headYaw = newYaw;
        player.lastHeadYaw = newYaw;
        player.bodyYaw = newYaw;
        player.lastBodyYaw = newYaw;
    }

    public static void tickApply() {
        if (rotationControllerState2 == RotationControllerState2.AIM && rotation != null) {
            RotationController.applyToPlayer(rotation, true);
        } else if (rotationControllerState2 == RotationControllerState2.RESET) {
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if (player == null) {
                RotationController.clear();
                return;
            }
            Rotation back = new Rotation(FreeLookController.floatValue, FreeLookController.floatValue2);
            RotationController.applyToPlayer(back, true);
            float dy = Math.abs(MathHelper.wrapDegrees((float)(player.getYaw() - FreeLookController.floatValue)));
            float dp = Math.abs(player.getPitch() - FreeLookController.floatValue2);
            if (Math.hypot(dy, dp) < 1.0) {
                RotationController.clear();
            }
        }
    }

    public static void clear() {
        if (rotationControllerState2 != RotationControllerState2.IDLE && FreeLookController.active) {
            FreeLookController.restorePlayerLook();
            FreeLookController.active = FreeLookController.flag;
        }
        rotationControllerState2 = RotationControllerState2.IDLE;
        rotation = null;
        intValue = 0;
        flag = false;
    }

    public static void hardReset() {
        if (FreeLookController.active || FreeLookController.captureMouse) {
            FreeLookController.release();
        } else if (rotationControllerState2 != RotationControllerState2.IDLE) {
            FreeLookController.active = FreeLookController.flag;
        }
        rotationControllerState2 = RotationControllerState2.IDLE;
        rotation = null;
        intValue = 0;
        intValue2 = 0;
        intValue3 = 0;
        flag = false;
    }

    public static enum RotationControllerState2 {
        IDLE,
        AIM,
        RESET;

    }
}

