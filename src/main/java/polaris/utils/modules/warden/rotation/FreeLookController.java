package polaris.utils.modules.warden.rotation;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

public final class FreeLookController {
    public static boolean active;
    public static boolean flag;
    public static boolean captureMouse;
    public static float floatValue;
    public static float floatValue2;

    private FreeLookController() {
    }

    public static boolean redirectsMouse() {
        return active;
    }

    public static boolean tracksMouse() {
        return active || captureMouse;
    }

    public static void syncFromPlayer() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        floatValue = player.getYaw();
        floatValue2 = player.getPitch();
    }

    public static void enableCameraDetach() {
        if (!active) {
            FreeLookController.syncFromPlayer();
            active = true;
        }
        captureMouse = false;
    }

    public static void beginMouseCapture() {
        if (!captureMouse && !active) {
            FreeLookController.syncFromPlayer();
            captureMouse = true;
        }
    }

    public static void applyMouseDelta(double cursorDeltaX, double cursorDeltaY) {
        floatValue += (float)cursorDeltaX * 0.15f;
        floatValue2 = MathHelper.clamp((float)(floatValue2 + (float)cursorDeltaY * 0.15f), (float)-90.0f, (float)90.0f);
    }

    public static void restorePlayerLook() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return;
        }
        player.setYaw(floatValue);
        player.setPitch(floatValue2);
        player.lastYaw = floatValue;
        player.lastPitch = floatValue2;
        player.headYaw = floatValue;
        player.lastHeadYaw = floatValue;
        player.bodyYaw = floatValue;
        player.lastBodyYaw = floatValue;
    }

    public static void release() {
        if (active || captureMouse) {
            FreeLookController.restorePlayerLook();
        }
        active = flag;
        captureMouse = false;
    }
}

