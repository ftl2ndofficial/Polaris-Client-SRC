package polaris.api.module.impl.player;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.CameraEvent;
import polaris.api.events.impl.MouseRotationEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;

public final class FreeLook
extends Module {
    public static final BindSetting FREE_LOOK_BIND = new BindSetting("Free Look", "Free look key.", KeyBind.keyboard(342));
    private static FreeLook instance;
    private Angle angle;

    public FreeLook() {
        super("Free Look", "Free camera look while holding bind.", ModuleCategory.PLAYER);
        instance = this;
        this.register(FREE_LOOK_BIND);
    }

    public static Angle getActiveAngle() {
        FreeLook freeLook = instance;
        MinecraftClient client = MinecraftClient.getInstance();
        if (freeLook == null || !freeLook.isEnabled() || !freeLook.isBindDown(client)) {
            return null;
        }
        freeLook.handleFreeLookActivation(client);
        return freeLook.angle;
    }

    @Override
    protected void onDisable() {
        this.handleFreeLookDeactivation();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (this.isBindDown(client)) {
            this.handleFreeLookActivation(client);
        } else if (this.angle != null) {
            this.handleFreeLookDeactivation();
        }
    }

    @SubscribeEvent
    private void onMouseRotation(MouseRotationEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isBindDown(client)) {
            this.angle = null;
            return;
        }
        if (this.angle == null) {
            this.angle = MathAngle.cameraAngle();
        }
        this.angle.setYaw(this.angle.getYaw() + event.getCursorDeltaX() * 0.15f);
        this.angle.setPitch(MathHelper.clamp((float)(this.angle.getPitch() + event.getCursorDeltaY() * 0.15f), (float)-90.0f, (float)90.0f));
        event.setCancelled(true);
    }

    @SubscribeEvent
    private void onCamera(CameraEvent event) {
        if (this.isBindDown(MinecraftClient.getInstance()) && this.angle != null) {
            event.setAngle(this.angle);
            event.setCancelled(true);
        }
    }

    private void handleFreeLookActivation(MinecraftClient client) {
        if (this.angle == null) {
            this.angle = MathAngle.cameraAngle();
        }
    }

    private void handleFreeLookDeactivation() {
        this.angle = null;
    }

    private boolean isBindDown(MinecraftClient client) {
        return client != null && client.currentScreen == null && client.getWindow() != null && ((KeyBind)FREE_LOOK_BIND.getValue()).isDown(client.getWindow().getHandle());
    }
}

