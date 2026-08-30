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


import polaris.manager.RotationManager;
import polaris.core.ENoyfDmdeD1b;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.module.combat.HitBoxModule;
import polaris.core.ZOX2RenmmALXKWoHR;
import polaris.module.visual.NoRenderModule;
import polaris.core.sM8XnPGtsEZy;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "getBoundingBox()Lnet/minecraft/util/math/Box;", at = @At("RETURN"), cancellable = true)
   private void cataclysm$expandCombatHitBox(CallbackInfoReturnable<Box> cir) {
      if (((Object)this) instanceof LivingEntity living) {
         cir.setReturnValue(HitBoxModule.apply(living, (Box)cir.getReturnValue()));
      }
   }

   @Inject(method = "isGlowing()Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$disableGlow(CallbackInfoReturnable<Boolean> cir) {
      if (NoRenderModule.shouldHideGlow() && ((Object)this) instanceof PlayerEntity) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "pushAwayFrom(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$handleEntityPush(Entity entity, CallbackInfo ci) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      Entity self = (Entity)(Object)this;
      if (player != null && (self == player || entity == player)) {
         sM8XnPGtsEZy event = SEM94wVxyfftRmvERT.postEvent(new sM8XnPGtsEZy(ENoyfDmdeD1b.COLLISION));
         if (event.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "isPushedByFluids()Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$handleFluidPush(CallbackInfoReturnable<Boolean> cir) {
      if (this.cataclysm$isLocalPlayer()) {
         sM8XnPGtsEZy event = SEM94wVxyfftRmvERT.postEvent(new sM8XnPGtsEZy(ENoyfDmdeD1b.WATER));
         if (event.isCancelled()) {
            cir.setReturnValue(false);
         }
      }
   }

   @Redirect(
      method = "updateVelocity(FLnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;movementInputToVelocity(Lnet/minecraft/util/math/Vec3d;FF)Lnet/minecraft/util/math/Vec3d;"),
      require = 0
   )
   private Vec3d cataclysm$fixMoveRelative(Vec3d movementInput, float speed, float yaw) {
      if (this.cataclysm$isLocalPlayer()) {
         ZOX2RenmmALXKWoHR event = SEM94wVxyfftRmvERT.postEvent(
            new ZOX2RenmmALXKWoHR(movementInput, speed, yaw, cataclysm$getInputVector(movementInput, speed, yaw))
         );
         return event.getVelocity();
      } else {
         return cataclysm$getInputVector(movementInput, speed, yaw);
      }
   }

   @ModifyVariable(method = "getRotationVector(FF)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private float cataclysm$packetPitch(float pitch) {
      return this.cataclysm$isLocalPlayer() && RotationManager.INSTANCE.shouldApplyPacketRotation() ? RotationManager.INSTANCE.getPacketPitch() : pitch;
   }

   @ModifyVariable(method = "getRotationVector(FF)Lnet/minecraft/util/math/Vec3d;", at = @At("HEAD"), ordinal = 1, argsOnly = true)
   private float cataclysm$packetYaw(float yaw) {
      return this.cataclysm$isLocalPlayer() && RotationManager.INSTANCE.shouldApplyPacketRotation() ? RotationManager.INSTANCE.getPacketYaw() : yaw;
   }

   @Unique
   private boolean cataclysm$isLocalPlayer() {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      return player != null && (Object)this == player;
   }

   @Unique
   private static Vec3d cataclysm$getInputVector(Vec3d movementInput, float speed, float yaw) {
      double length = movementInput.lengthSquared();
      if (length < 1.0E-7) {
         return Vec3d.ZERO;
      }

      Vec3d scaled = (length > 1.0 ? movementInput.normalize() : movementInput).multiply(speed);
      float sin = MathHelper.sin(yaw * (float) (Math.PI / 180.0));
      float cos = MathHelper.cos(yaw * (float) (Math.PI / 180.0));
      return new Vec3d(scaled.x * cos - scaled.z * sin, scaled.y, scaled.z * cos + scaled.x * sin);
   }
}
