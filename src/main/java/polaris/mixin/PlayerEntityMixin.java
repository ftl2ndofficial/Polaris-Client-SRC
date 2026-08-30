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
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.jT0LFfLajVSCd;
import polaris.core.mbHkMnozfmBYu5vv;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
   @Unique
   private boolean cataclysm$restoreAttackYaw;
   @Unique
   private float cataclysm$attackYawBefore;

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), require = 0)
   private void cataclysm$attackYawHead(Entity target, CallbackInfo ci) {
      this.cataclysm$restoreAttackYaw = false;
      if ((Object)this == MinecraftClient.getInstance().player) {
         AoE3L6jZfsNi4Co angle = RotationManager.INSTANCE.getMoveRotation();
         if (angle != null) {
            PlayerEntity player = (PlayerEntity)(Object)this;
            this.cataclysm$attackYawBefore = player.getYaw();
            this.cataclysm$restoreAttackYaw = true;
            player.setYaw(angle.getYaw());
         }
      }
   }

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("RETURN"), require = 0)
   private void cataclysm$attackYawReturn(Entity target, CallbackInfo ci) {
      if (this.cataclysm$restoreAttackYaw) {
         ((PlayerEntity)(Object)this).setYaw(this.cataclysm$attackYawBefore);
         this.cataclysm$restoreAttackYaw = false;
      }
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$onTravelPre(Vec3d movementInput, CallbackInfo ci) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         jT0LFfLajVSCd event = SEM94wVxyfftRmvERT.postEvent(new jT0LFfLajVSCd(movementInput, true));
         if (event.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;"),
      require = 0
   )
   private Vec3d cataclysm$travelLookAngle(Vec3d original) {
      if ((Object)this != MinecraftClient.getInstance().player) {
         return original;
      }

      mbHkMnozfmBYu5vv event = SEM94wVxyfftRmvERT.postEvent(new mbHkMnozfmBYu5vv(original));
      return event.getVector();
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("RETURN"), require = 0)
   private void cataclysm$onTravelPost(Vec3d movementInput, CallbackInfo ci) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         SEM94wVxyfftRmvERT.postEvent(new jT0LFfLajVSCd(movementInput, false));
      }
   }
}
