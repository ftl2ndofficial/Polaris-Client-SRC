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


import polaris.core.CV11LCO2PtUEtCO;
import polaris.core.IEeCQHFZBBqEwyC;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.SJDHb5de9hLKM;
import polaris.core.soinFbHLQvKvW;
import polaris.module.combat.AuraModule;
import polaris.core.uwxDcxudgh;
import polaris.core.yWEoGzoRQFHKL5;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class MultiPlayerGameModeMixin {
   @Inject(method = "clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$clickSlotHook(int syncId, int slotId, int button, SlotActionType actionType, PlayerEntity player, CallbackInfo info) {
      CV11LCO2PtUEtCO event = SEM94wVxyfftRmvERT.postEvent(new CV11LCO2PtUEtCO(syncId, slotId, button, actionType));
      if (event.isCancelled()) {
         info.cancel();
      }
   }

   @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
   private void cataclysm$startDestroyBlock(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
      SEM94wVxyfftRmvERT.postEvent(new IEeCQHFZBBqEwyC(pos, direction));
   }

   @Inject(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
   private void cataclysm$continueDestroyBlock(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
      SEM94wVxyfftRmvERT.postEvent(new IEeCQHFZBBqEwyC(pos, direction));
   }

   @Inject(method = "attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
      yWEoGzoRQFHKL5 attackEvent = SEM94wVxyfftRmvERT.postEvent(new yWEoGzoRQFHKL5(target));
      SJDHb5de9hLKM interactEvent = SEM94wVxyfftRmvERT.postEvent(new SJDHb5de9hLKM(target));
      if (attackEvent.isCancelled() || interactEvent.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"), cancellable = true)
   private void cataclysm$cancelShieldUse(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      AuraModule aura = AuraModule.getInstance();
      if (aura != null && aura.shouldCancelInteractItem(hand)) {
         cir.setReturnValue(ActionResult.PASS);
      }
   }

   @Inject(
      method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void cataclysm$cancelUseItemOn(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
      if (soinFbHLQvKvW.removeFromHit(hitResult)) {
         if (player != null) {
            player.swingHand(hand);
         }

         cir.setReturnValue(ActionResult.SUCCESS);
      } else {
         AuraModule aura = AuraModule.getInstance();
         uwxDcxudgh modules = SEM94wVxyfftRmvERT.getModules();
         boolean noInteract = modules != null && modules.isNoInteractEnabled();
         if (noInteract || aura != null && aura.shouldCancelInteractBlock()) {
            cir.setReturnValue(ActionResult.PASS);
         }
      }
   }

   @Inject(
      method = "interactEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void cataclysm$cancelInteract(PlayerEntity player, Entity target, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      AuraModule aura = AuraModule.getInstance();
      SJDHb5de9hLKM event = SEM94wVxyfftRmvERT.postEvent(new SJDHb5de9hLKM(target));
      uwxDcxudgh modules = SEM94wVxyfftRmvERT.getModules();
      boolean noInteract = modules != null && modules.isNoInteractEnabled();
      if (event.isCancelled() || noInteract || aura != null && aura.shouldCancelEntityInteraction()) {
         cir.setReturnValue(ActionResult.PASS);
      }
   }
}
