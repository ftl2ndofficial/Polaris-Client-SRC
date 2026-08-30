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
import polaris.core.OzTRfuWPk2kmX70B;
import polaris.core.Rpm0VAQxLVn7;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.imCFoeC8igm;
import polaris.module.movement.SpeedModule;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @Shadow
   protected abstract double getEffectiveGravity();

   @ModifyExpressionValue(method = "jump()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F"), require = 0)
   private float cataclysm$jumpYaw(float original) {
      if ((Object)this == MinecraftClient.getInstance().player && RotationManager.INSTANCE.isMoveCorrectionActive()) {
         AoE3L6jZfsNi4Co angle = RotationManager.INSTANCE.getMoveRotation();
         if (angle != null) {
            return angle.getYaw();
         }
      }

      return original;
   }

   @Inject(method = "jump()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$jumpEvent(CallbackInfo ci) {
      if (((Object)this) instanceof ClientPlayerEntity player) {
         OzTRfuWPk2kmX70B event = SEM94wVxyfftRmvERT.postEvent(new OzTRfuWPk2kmX70B(player));
         if (event.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "getHandSwingDuration()I", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$swingDuration(CallbackInfoReturnable<Integer> cir) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null && (Object)this == player) {
         imCFoeC8igm event = SEM94wVxyfftRmvERT.postEvent(new imCFoeC8igm());
         if (event.isCancelled()) {
            float animation = event.getAnimation();
            if (StatusEffectUtil.hasHaste(player)) {
               animation *= 6 - (1 + StatusEffectUtil.getHasteAmplifier(player));
            } else {
               animation *= player.hasStatusEffect(StatusEffects.MINING_FATIGUE) ? 6 + (1 + player.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2 : 6.0F;
            }

            cir.setReturnValue(Math.max(1, (int)animation));
         }
      }
   }

   @Redirect(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isGliding()Z"), require = 0)
   private boolean cataclysm$isFallFlying(LivingEntity self) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null && client.player == self) {
         SpeedModule speed = SEM94wVxyfftRmvERT.getModules() == null ? null : SEM94wVxyfftRmvERT.getModules().getByType(SpeedModule.class).orElse(null);
         return speed != null && speed.isEnabled() && speed.isFunTimeElytraMode() ? true : self.isGliding();
      } else {
         return self.isGliding();
      }
   }

   @Inject(method = "calcGlidingVelocity(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$fallFlyingMovement(Vec3d oldVelocity, CallbackInfoReturnable<Vec3d> cir) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         RotationManager rotationManager = RotationManager.INSTANCE;
         AoE3L6jZfsNi4Co rotation = rotationManager.getRotation();
         Rpm0VAQxLVn7 plan = rotationManager.getCurrentRotationPlan();
         if (rotation != null && plan != null && plan.isMoveCorrection() && !plan.isChangeLook()) {
            Vec3d look = rotation.toVector();
            float pitchRadians = rotation.getPitch() * (float) (Math.PI / 180.0);
            double lookHorizontal = Math.sqrt(look.x * look.x + look.z * look.z);
            double velocityHorizontal = oldVelocity.horizontalLength();
            double gravity = this.getEffectiveGravity();
            double pitchCosSq = MathHelper.square(Math.cos(pitchRadians));
            oldVelocity = oldVelocity.add(0.0, gravity * (-1.0 + pitchCosSq * 0.75), 0.0);
            if (oldVelocity.y < 0.0 && lookHorizontal > 0.0) {
               double fallPull = oldVelocity.y * -0.1 * pitchCosSq;
               oldVelocity = oldVelocity.add(look.x * fallPull / lookHorizontal, fallPull, look.z * fallPull / lookHorizontal);
            }

            if (pitchRadians < 0.0F && lookHorizontal > 0.0) {
               double lift = velocityHorizontal * -MathHelper.sin(pitchRadians) * 0.04;
               oldVelocity = oldVelocity.add(-look.x * lift / lookHorizontal, lift * 3.2, -look.z * lift / lookHorizontal);
            }

            if (lookHorizontal > 0.0) {
               oldVelocity = oldVelocity.add(
                  (look.x / lookHorizontal * velocityHorizontal - oldVelocity.x) * 0.1,
                  0.0,
                  (look.z / lookHorizontal * velocityHorizontal - oldVelocity.z) * 0.1
               );
            }

            cir.setReturnValue(oldVelocity.multiply(0.99F, 0.98F, 0.99F));
            cir.cancel();
         }
      }
   }
}
