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


import polaris.core.BZvyHmnkfgye;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.YF3a1QtMtQOHXC;
import polaris.core.m6fgcuZcmGXdknDo;
import polaris.core.mJBrQ2OXWWz;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
   @Shadow
   private ItemStack mainHand;
   @Shadow
   private ItemStack offHand;
   @Unique
   private MatrixStack cataclysm$customSwingMatrices;
   @Unique
   private Hand cataclysm$customSwingHand;
   @Unique
   private float cataclysm$customSwingProgress;

   @Inject(method = "updateHeldItems()V", at = @At("TAIL"))
   private void cataclysm$updateHeldItems(CallbackInfo ci) {
      BZvyHmnkfgye event = SEM94wVxyfftRmvERT.postEvent(new BZvyHmnkfgye(this.mainHand, this.offHand));
      if (event.getMainHand() != this.mainHand) {
         this.mainHand = event.getMainHand();
      }

      if (event.getOffHand() != this.offHand) {
         this.offHand = event.getOffHand();
      }
   }

   @WrapOperation(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V"
      ),
      require = 0
   )
   private void cataclysm$itemRenderHook(
      HeldItemRenderer instance,
      AbstractClientPlayerEntity player,
      float tickDelta,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack item,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue nodeCollector,
      int light,
      Operation<Void> original
   ) {
      YF3a1QtMtQOHXC event = SEM94wVxyfftRmvERT.postEvent(new YF3a1QtMtQOHXC(player, item, hand));
      original.call(
         new Object[]{
            instance, event.getPlayer(), tickDelta, pitch, event.getHand(), swingProgress, event.getStack(), equipProgress, matrices, nodeCollector, light
         }
      );
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;push()V", shift = Shift.AFTER),
      require = 0
   )
   private void cataclysm$handOffset(
      AbstractClientPlayerEntity player,
      float tickDelta,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack stack,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue nodeCollector,
      int light,
      CallbackInfo ci
   ) {
      mJBrQ2OXWWz event = SEM94wVxyfftRmvERT.postEvent(new mJBrQ2OXWWz(matrices, stack, hand));
      float scale = event.getScale();
      if (scale != 1.0F) {
         matrices.scale(scale, scale, scale);
      }
   }

   @WrapOperation(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEquipOffset(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V"),
      require = 0
   )
   private void cataclysm$baseSwingAnimation(
      HeldItemRenderer instance,
      MatrixStack matrices,
      Arm arm,
      float equipProgress,
      Operation<Void> original,
      @Local(argsOnly = true) AbstractClientPlayerEntity player,
      @Local(argsOnly = true) Hand hand,
      @Local(argsOnly = true, ordinal = 2) float swingProgress
   ) {
      if (player.isUsingItem() && player.getActiveHand() == hand) {
         original.call(new Object[]{instance, matrices, arm, equipProgress});
      } else {
         m6fgcuZcmGXdknDo event = SEM94wVxyfftRmvERT.postEvent(new m6fgcuZcmGXdknDo(matrices, hand, swingProgress));
         if (event.isCancelled()) {
            this.cataclysm$markCustomSwing(matrices, hand, swingProgress);
         } else {
            original.call(new Object[]{instance, matrices, arm, equipProgress});
         }
      }
   }

   @WrapOperation(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;swingArm(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)V"),
      require = 0
   )
   private void cataclysm$swingAnimation(
      HeldItemRenderer instance,
      float swingProgress,
      MatrixStack matrices,
      int armX,
      Arm arm,
      Operation<Void> original,
      @Local(argsOnly = true) AbstractClientPlayerEntity player,
      @Local(argsOnly = true) Hand hand
   ) {
      if (player.isUsingItem() && player.getActiveHand() == hand) {
         original.call(new Object[]{instance, swingProgress, matrices, armX, arm});
      } else if (!this.cataclysm$consumeCustomSwing(matrices, hand, swingProgress)) {
         m6fgcuZcmGXdknDo event = SEM94wVxyfftRmvERT.postEvent(new m6fgcuZcmGXdknDo(matrices, hand, swingProgress));
         if (!event.isCancelled()) {
            original.call(new Object[]{instance, swingProgress, matrices, armX, arm});
         }
      }
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("TAIL"),
      require = 0
   )
   private void cataclysm$clearSwingAnimation(
      AbstractClientPlayerEntity player,
      float tickDelta,
      float pitch,
      Hand hand,
      float swingProgress,
      ItemStack stack,
      float equipProgress,
      MatrixStack matrices,
      OrderedRenderCommandQueue nodeCollector,
      int light,
      CallbackInfo ci
   ) {
      this.cataclysm$clearCustomSwing();
   }

   @Unique
   private void cataclysm$markCustomSwing(MatrixStack matrices, Hand hand, float swingProgress) {
      this.cataclysm$customSwingMatrices = matrices;
      this.cataclysm$customSwingHand = hand;
      this.cataclysm$customSwingProgress = swingProgress;
   }

   @Unique
   private boolean cataclysm$consumeCustomSwing(MatrixStack matrices, Hand hand, float swingProgress) {
      boolean matches = this.cataclysm$customSwingMatrices == matrices
         && this.cataclysm$customSwingHand == hand
         && Float.compare(this.cataclysm$customSwingProgress, swingProgress) == 0;
      if (matches) {
         this.cataclysm$clearCustomSwing();
      }

      return matches;
   }

   @Unique
   private void cataclysm$clearCustomSwing() {
      this.cataclysm$customSwingMatrices = null;
      this.cataclysm$customSwingHand = null;
      this.cataclysm$customSwingProgress = 0.0F;
   }
}
