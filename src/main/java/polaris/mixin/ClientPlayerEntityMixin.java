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
import polaris.core.jT0LFfLajVSCd;
import polaris.core.oCVjFdrMWuHqCUu9JJ;
import polaris.core.pubVYsknFXwG8qcRLk;
import polaris.core.qivZ0AmtpvWKgoI;
import polaris.core.sM8XnPGtsEZy;
import polaris.module.combat.AuraModule;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
   @Shadow
   private float lastYawClient;
   @Shadow
   private float lastPitchClient;
   @Shadow
   @Final
   public ClientPlayNetworkHandler networkHandler;
   @Shadow
   @Final
   protected MinecraftClient client;
   @Unique
   private double cataclysm$prevX;
   @Unique
   private double cataclysm$prevZ;
   @Unique
   private float cataclysm$prevBodyYaw;

   @Shadow
   public abstract boolean isUsingItem();

   @Inject(method = "pushOutOfBlocks(DD)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$pushOutOfBlocks(double x, double z, CallbackInfo ci) {
      sM8XnPGtsEZy event = SEM94wVxyfftRmvERT.postEvent(new sM8XnPGtsEZy(ENoyfDmdeD1b.BLOCK));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "tickMovement()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/input/Input;tick()V", shift = Shift.AFTER), require = 0)
   private void cataclysm$onInputTick(CallbackInfo ci) {
      if (this.client.player != null) {
         SEM94wVxyfftRmvERT.postEvent(new jT0LFfLajVSCd(Vec3d.ZERO, false));
      }
   }

   @Redirect(
      method = "applyMovementSpeedFactors(Lnet/minecraft/util/math/Vec2f;)Lnet/minecraft/util/math/Vec2f;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec2f;multiply(F)Lnet/minecraft/util/math/Vec2f;", ordinal = 1),
      require = 0
   )
   private Vec2f cataclysm$cancelItemSlowdown(Vec2f vec, float multiplier) {
      pubVYsknFXwG8qcRLk event = SEM94wVxyfftRmvERT.postEvent(new pubVYsknFXwG8qcRLk((byte)0));
      ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
      return event.isCancelled() && this.isUsingItem() && !player.hasVehicle() ? vec.multiply(1.0F) : vec.multiply(multiplier);
   }

   @Inject(method = "closeHandledScreen()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$closeHandledScreenHook(CallbackInfo ci) {
      Screen screen = this.client.currentScreen;
      oCVjFdrMWuHqCUu9JJ event = SEM94wVxyfftRmvERT.postEvent(new oCVjFdrMWuHqCUu9JJ(screen));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"sendMovementPackets()V", "tick()V"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F"),
      require = 0
   )
   private float cataclysm$packetYaw(float original) {
      ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
      RotationManager controller = RotationManager.INSTANCE;
      if (!controller.shouldApplyPacketRotation()) {
         this.cataclysm$syncBodyYawCache(player, original);
         return original;
      } else {
         float yaw = controller.getPacketYaw();
         float bodyYaw = qivZ0AmtpvWKgoI.calculateBodyYaw(
            yaw, this.cataclysm$prevBodyYaw, this.cataclysm$prevX, this.cataclysm$prevZ, player.getX(), player.getZ(), player.getHandSwingProgress(1.0F)
         );
         this.cataclysm$prevBodyYaw = bodyYaw;
         this.cataclysm$prevX = player.getX();
         this.cataclysm$prevZ = player.getZ();
         player.setBodyYaw(bodyYaw);
         return yaw;
      }
   }

   @Unique
   private void cataclysm$syncBodyYawCache(ClientPlayerEntity player, float yaw) {
      this.cataclysm$prevBodyYaw = yaw;
      this.cataclysm$prevX = player.getX();
      this.cataclysm$prevZ = player.getZ();
   }

   @ModifyExpressionValue(
      method = {"sendMovementPackets()V", "tick()V"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch()F"),
      require = 0
   )
   private float cataclysm$packetPitch(float original) {
      RotationManager controller = RotationManager.INSTANCE;
      return controller.shouldApplyPacketRotation() ? controller.getPacketPitch() : original;
   }

   @Inject(method = "sendMovementPackets()V", at = @At("TAIL"))
   private void cataclysm$ensureSilentRotationPacket(CallbackInfo ci) {
      RotationManager controller = RotationManager.INSTANCE;
      AuraModule aura = AuraModule.getInstance();
      boolean queuedAuraAttack = aura != null && aura.hasQueuedAttack();
      if (!controller.shouldApplyPacketRotation()) {
         if (queuedAuraAttack) {
            aura.flushQueuedAttack();
         }
      } else {
         ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
         float yaw = controller.getPacketYaw();
         float pitch = controller.getPacketPitch();
         boolean rotationChanged = Math.abs(yaw - this.lastYawClient) > 0.001F || Math.abs(pitch - this.lastPitchClient) > 0.001F;
         if (rotationChanged) {
            this.networkHandler.sendPacket(new LookAndOnGround(yaw, pitch, player.isOnGround(), player.horizontalCollision));
            this.lastYawClient = yaw;
            this.lastPitchClient = pitch;
         }

         if (queuedAuraAttack) {
            aura.flushQueuedAttack();
         }
      }
   }
}
