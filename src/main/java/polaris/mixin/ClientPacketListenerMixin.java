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


import polaris.core.ADXxWUHVlA5n;
import polaris.core.IJRgWprUjuLb4;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.YTg1JxEMt7;
import polaris.core.buxJI5KPIcLGo;
import polaris.core.vqvJiHgFexTE4hcl;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPacketListenerMixin {
   @Inject(method = "sendChatMessage(Ljava/lang/String;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onSendChat(String message, CallbackInfo ci) {
      ADXxWUHVlA5n event = SEM94wVxyfftRmvERT.postEvent(new ADXxWUHVlA5n(message));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onPlayerPositionLook(Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onMovePlayer(PlayerPositionLookS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onWorldTimeUpdate(Lnet/minecraft/network/packet/s2c/play/WorldTimeUpdateS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onSetTime(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
      if (MinecraftClient.getInstance().isOnThread()) {
         buxJI5KPIcLGo.handleTimePacket();
         YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
         if (event.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "onEntityVelocityUpdate(Lnet/minecraft/network/packet/s2c/play/EntityVelocityUpdateS2CPacket;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$onSetEntityMotion(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onGameMessage(Lnet/minecraft/network/packet/s2c/play/GameMessageS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onSystemChat(GameMessageS2CPacket packet, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.isOnThread()) {
         YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
         if (event.isCancelled()) {
            ci.cancel();
         } else if (mc.player != null) {
            String msg = packet.content().getString();
            String name = mc.player.getName().getString();
            if (!name.isEmpty()) {
               int idx = msg.toLowerCase().indexOf(name.toLowerCase());
               if (idx >= 0) {
                  vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.ACCOUNTSWITCH, 1.0F, 1.0F);
                  String before = msg.substring(0, idx);
                  String namePart = msg.substring(idx, idx + name.length());
                  String after = msg.substring(idx + name.length());
                  MutableText colored = Text.empty();
                  if (!before.isEmpty()) {
                     colored.append(Text.literal(before));
                  }

                  colored.append(Text.literal(namePart).formatted(Formatting.GOLD));
                  if (!after.isEmpty()) {
                     colored.append(Text.literal(after));
                  }

                  ci.cancel();
                  if (mc.inGameHud != null && mc.inGameHud.getChatHud() != null) {
                     mc.inGameHud.getChatHud().addMessage(colored);
                  }
               }
            }
         }
      }
   }

   @Inject(method = "onDeathMessage(Lnet/minecraft/network/packet/s2c/play/DeathMessageS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onPlayerCombatKill(DeathMessageS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onItemPickupAnimation(Lnet/minecraft/network/packet/s2c/play/ItemPickupAnimationS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onTakeItemEntity(ItemPickupAnimationS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onScreenHandlerSlotUpdate(Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onContainerSetSlot(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onInventory(Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onContainerContent(InventoryS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onPlaySound(Lnet/minecraft/network/packet/s2c/play/PlaySoundS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onSoundEvent(PlaySoundS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onChunkDeltaUpdate(Lnet/minecraft/network/packet/s2c/play/ChunkDeltaUpdateS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onChunkBlocksUpdate(ChunkDeltaUpdateS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onOpenScreen(Lnet/minecraft/network/packet/s2c/play/OpenScreenS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onOpenScreen(OpenScreenS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onGameStateChange(Lnet/minecraft/network/packet/s2c/play/GameStateChangeS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onGameEvent(GameStateChangeS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$onEntityEvent(EntityStatusS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }
}
