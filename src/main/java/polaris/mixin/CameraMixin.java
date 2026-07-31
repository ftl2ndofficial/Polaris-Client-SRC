package polaris.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.CameraEvent;
import polaris.api.events.impl.CameraPositionEvent;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.player.FreeLook;
import polaris.api.module.impl.visual.AfkCamera;
import polaris.api.module.impl.visual.CameraSettings;
import polaris.manager.Manager;
import polaris.utils.modules.warden.rotation.FreeLookController;

@Mixin(value={Camera.class})
public abstract class CameraMixin {
    @Shadow
    private float pitch;
    @Shadow
    private float yaw;

    @Shadow
    protected abstract void setPos(double var1, double var3, double var5);

    @Shadow
    protected abstract void setRotation(float var1, float var2);

    @Shadow
    protected abstract void moveBy(float var1, float var2, float var3);

    @Shadow
    private float clipToSpace(float distance) {
        throw new AssertionError();
    }

    @ModifyExpressionValue(method={"update(Lnet/minecraft/World;Lnet/minecraft/Entity;ZZF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/Entity;getYaw(F)F")})
    private float cataclysm$freeLookYaw(float original) {
        Angle afk = AfkCamera.getActiveAngle();
        if (afk != null) {
            return afk.getYaw();
        }
        if (!FreeLookController.active && !FreeLookController.captureMouse) {
            FreeLookController.floatValue = original;
        }
        if (FreeLookController.active) {
            return FreeLookController.floatValue;
        }
        Angle angle = FreeLook.getActiveAngle();
        if (angle != null) {
            return angle.getYaw();
        }
        Angle legitAngle = this.cataclysm$getLegitAuraCameraAngle();
        return legitAngle != null ? legitAngle.getYaw() : original;
    }

    @ModifyExpressionValue(method={"update(Lnet/minecraft/World;Lnet/minecraft/Entity;ZZF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/Entity;getPitch(F)F")})
    private float cataclysm$freeLookPitch(float original) {
        Angle afk = AfkCamera.getActiveAngle();
        if (afk != null) {
            return afk.getPitch();
        }
        if (!FreeLookController.active && !FreeLookController.captureMouse) {
            FreeLookController.floatValue2 = original;
        }
        float pitch = original;
        if (FreeLookController.active) {
            pitch = FreeLookController.floatValue2;
        } else {
            Angle angle = FreeLook.getActiveAngle();
            if (angle != null) {
                pitch = angle.getPitch();
            } else {
                Angle legitAngle = this.cataclysm$getLegitAuraCameraAngle();
                if (legitAngle != null) {
                    pitch = legitAngle.getPitch();
                }
            }
        }
        return CameraSettings.applyTransitionPitch(pitch);
    }

    @Inject(method={"update(Lnet/minecraft/World;Lnet/minecraft/Entity;ZZF)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/Camera;setPos(DDD)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void polaris$cameraSettingsHook(World level, Entity focusedEntity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci) {
        boolean animating;
        ClientPlayerEntity player;
        CameraEvent event = new CameraEvent(false, 4.0f, new Angle(this.yaw, this.pitch));
        Manager.postEvent(event);
        if (!(focusedEntity instanceof ClientPlayerEntity) || (player = (ClientPlayerEntity)focusedEntity).isSleeping()) {
            return;
        }
        if (AfkCamera.isCinematicActive()) {
            Angle angle = AfkCamera.getActiveAngle();
            if (angle != null) {
                this.setRotation(angle.getYaw(), angle.getPitch());
            }
            ci.cancel();
            return;
        }
        boolean bl = animating = CameraSettings.isAnimatingDetached() || event.getDistance() > 0.04f;
        if (!event.isCancelled() || !detached && !animating) {
            return;
        }
        Angle angle = event.getAngle() != null ? event.getAngle() : new Angle(this.yaw, this.pitch);
        float reverse = MathHelper.clamp((float)event.getReverseAmount(), (float)0.0f, (float)1.0f);
        float pitch = MathHelper.lerp((float)reverse, (float)angle.getPitch(), (float)(-angle.getPitch()));
        float yaw = angle.getYaw() - 180.0f * reverse;
        float distance = Math.max(0.05f, event.getDistance());
        this.setRotation(yaw, pitch);
        this.moveBy(event.isCameraClip() ? -distance : -this.clipToSpace(distance), 0.0f, 0.0f);
        ci.cancel();
    }

    @Inject(method={"setPos(Lnet/minecraft/Vec3d;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$cameraPositionHook(Vec3d pos, CallbackInfo ci) {
        CameraPositionEvent event = Manager.postEvent(new CameraPositionEvent(pos));
        Vec3d nextPos = event.getPos();
        if (!(nextPos != null && Double.isFinite(nextPos.x) && Double.isFinite(nextPos.y) && Double.isFinite(nextPos.z))) {
            return;
        }
        if (nextPos.squaredDistanceTo(pos) <= 1.0E-8) {
            return;
        }
        this.setPos(nextPos.x, nextPos.y, nextPos.z);
        ci.cancel();
    }

    @Unique
    private Angle cataclysm$getLegitAuraCameraAngle() {
        AuraModule aura = AuraModule.getInstance();
        if (aura == null || !aura.isEnabled() || !aura.isLegitMode()) {
            return null;
        }
        return AngleConnection.INSTANCE.getCurrentAngle();
    }
}

