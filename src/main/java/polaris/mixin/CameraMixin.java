package polaris.mixin;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.core.AoE3L6jZfsNi4Co;
import polaris.manager.RotationManager;
import polaris.core.MYqfaYtrJkalNiNO;
import polaris.module.player.FreeLookModule;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.module.visual.CameraSettingsModule;
import polaris.core.bpfUFhlWM1Nd3lXDWl;
import polaris.core.fssYvRCOloU;
import polaris.module.visual.AfkCameraModule;
import polaris.module.combat.AuraModule;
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
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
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

   @ModifyExpressionValue(
      method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw(F)F")
   )
   private float cataclysm$freeLookYaw(float original) {
      AoE3L6jZfsNi4Co afk = AfkCameraModule.getActiveAngle();
      if (afk != null) {
         return afk.getYaw();
      }

      if (!fssYvRCOloU.active && !fssYvRCOloU.captureMouse) {
         fssYvRCOloU.floatValue = original;
      }

      if (fssYvRCOloU.active) {
         return fssYvRCOloU.floatValue;
      }

      AoE3L6jZfsNi4Co angle = FreeLookModule.getActiveAngle();
      if (angle != null) {
         return angle.getYaw();
      }

      AoE3L6jZfsNi4Co legitAngle = this.cataclysm$getLegitAuraCameraAngle();
      return legitAngle != null ? legitAngle.getYaw() : original;
   }

   @ModifyExpressionValue(
      method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getPitch(F)F")
   )
   private float cataclysm$freeLookPitch(float original) {
      AoE3L6jZfsNi4Co afk = AfkCameraModule.getActiveAngle();
      if (afk != null) {
         return afk.getPitch();
      }

      if (!fssYvRCOloU.active && !fssYvRCOloU.captureMouse) {
         fssYvRCOloU.floatValue2 = original;
      }

      float pitch = original;
      if (fssYvRCOloU.active) {
         pitch = fssYvRCOloU.floatValue2;
      } else {
         AoE3L6jZfsNi4Co angle = FreeLookModule.getActiveAngle();
         if (angle != null) {
            pitch = angle.getPitch();
         } else {
            AoE3L6jZfsNi4Co legitAngle = this.cataclysm$getLegitAuraCameraAngle();
            if (legitAngle != null) {
               pitch = legitAngle.getPitch();
            }
         }
      }

      return CameraSettingsModule.applyTransitionPitch(pitch);
   }

   @Inject(
      method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V", shift = Shift.AFTER),
      cancellable = true
   )
   private void polaris$cameraSettingsHook(
      World level, Entity focusedEntity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci
   ) {
      bpfUFhlWM1Nd3lXDWl event = new bpfUFhlWM1Nd3lXDWl(false, 4.0F, new AoE3L6jZfsNi4Co(this.yaw, this.pitch));
      SEM94wVxyfftRmvERT.postEvent(event);
      if (focusedEntity instanceof ClientPlayerEntity player && !player.isSleeping()) {
         if (AfkCameraModule.isCinematicActive()) {
            AoE3L6jZfsNi4Co angle = AfkCameraModule.getActiveAngle();
            if (angle != null) {
               this.setRotation(angle.getYaw(), angle.getPitch());
            }

            ci.cancel();
         } else {
            boolean animating = CameraSettingsModule.isAnimatingDetached() || event.getDistance() > 0.04F;
            if (event.isCancelled() && (detached || animating)) {
               AoE3L6jZfsNi4Co angle = event.getAngle() != null ? event.getAngle() : new AoE3L6jZfsNi4Co(this.yaw, this.pitch);
               float reverse = MathHelper.clamp(event.getReverseAmount(), 0.0F, 1.0F);
               float pitch = MathHelper.lerp(reverse, angle.getPitch(), -angle.getPitch());
               float yaw = angle.getYaw() - 180.0F * reverse;
               float distance = Math.max(0.05F, event.getDistance());
               this.setRotation(yaw, pitch);
               this.moveBy(event.isCameraClip() ? -distance : -this.clipToSpace(distance), 0.0F, 0.0F);
               ci.cancel();
            }
         }
      }
   }

   @Inject(method = "setPos(Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$cameraPositionHook(Vec3d pos, CallbackInfo ci) {
      MYqfaYtrJkalNiNO event = SEM94wVxyfftRmvERT.postEvent(new MYqfaYtrJkalNiNO(pos));
      Vec3d nextPos = event.getPos();
      if (nextPos != null && Double.isFinite(nextPos.x) && Double.isFinite(nextPos.y) && Double.isFinite(nextPos.z)) {
         if (!(nextPos.squaredDistanceTo(pos) <= 1.0E-8)) {
            this.setPos(nextPos.x, nextPos.y, nextPos.z);
            ci.cancel();
         }
      }
   }

   @Unique
   private AoE3L6jZfsNi4Co cataclysm$getLegitAuraCameraAngle() {
      AuraModule aura = AuraModule.getInstance();
      return aura != null && aura.isEnabled() && aura.isLegitMode() ? RotationManager.INSTANCE.getCurrentAngle() : null;
   }
}
