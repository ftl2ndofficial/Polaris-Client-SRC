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


import polaris.core.IJRgWprUjuLb4;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.YTg1JxEMt7;
import polaris.core.uwxDcxudgh;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonNetworkHandler.class)
public abstract class ClientCommonPacketListenerImplMixin {
   @Inject(method = "onResourcePackSend(Lnet/minecraft/network/packet/s2c/common/ResourcePackSendS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onResourcePackPush(ResourcePackSendS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      uwxDcxudgh modules = SEM94wVxyfftRmvERT.getModules();
      boolean spoofed = modules != null && modules.getServerRPSpoofer().map(spoofer -> spoofer.handleResourcePackPush((ClientCommonNetworkHandler)(Object)this, packet)).orElse(false);
      if (event.isCancelled() || spoofed) {
         ci.cancel();
      }
   }

   @Inject(method = "onDisconnect(Lnet/minecraft/network/packet/s2c/common/DisconnectS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onDisconnect(DisconnectS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onKeepAlive(Lnet/minecraft/network/packet/s2c/common/KeepAliveS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onKeepAlive(KeepAliveS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }

   @Inject(method = "onPing(Lnet/minecraft/network/packet/s2c/common/CommonPingS2CPacket;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onPing(CommonPingS2CPacket packet, CallbackInfo ci) {
      YTg1JxEMt7 event = SEM94wVxyfftRmvERT.postEvent(new YTg1JxEMt7(IJRgWprUjuLb4.RECEIVE, packet));
      if (event.isCancelled()) {
         ci.cancel();
      }
   }
}
