package polaris.module.misc;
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


import java.util.UUID;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;

@Ml5nP
@VaQXV
@nGBvL
@dtp3NYrM8Z
public final class ServerRpSpoofModule extends Module {
   public UUID resourcePackId;
   public ClientCommonNetworkHandler resourcePackListener;
   public Qkb9PpRKuOqmGNQ2V currentAction;
   private final HoHb6zipGTKw counter = new HoHb6zipGTKw();

   public ServerRpSpoofModule() {
      super(
         "Server RP Spoof",
         "Spoofs server resource pack acceptance.",
         Category.MISC
      );
      this.currentAction = Qkb9PpRKuOqmGNQ2V.WAIT;
   }

   public void OfeyXF() {
      Object var1 = this.resourcePackListener;
      if (var1 == null) {
         ClientPlayNetworkHandler var2 = mc.getNetworkHandler();
         if (var2 != null) {
            var1 = var2;
         }
      }

      if (var1 != null && this.resourcePackId != null) {
         if (this.currentAction == Qkb9PpRKuOqmGNQ2V.ACCEPT) {
            ((net.minecraft.client.network.ClientCommonNetworkHandler)var1).sendPacket(new net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket(this.resourcePackId, Status.ACCEPTED));
            this.currentAction = Qkb9PpRKuOqmGNQ2V.SEND;
            this.counter.reset();
         } else {
            if (this.currentAction == Qkb9PpRKuOqmGNQ2V.SEND && this.counter.finished(300.0)) {
               ((net.minecraft.client.network.ClientCommonNetworkHandler)var1).sendPacket(new net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket(this.resourcePackId, Status.SUCCESSFULLY_LOADED));
               this.xYj8rSGmAx();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.xYj8rSGmAx();
   }

   public void xYj8rSGmAx() {
      this.currentAction = Qkb9PpRKuOqmGNQ2V.WAIT;
      this.resourcePackId = null;
      this.resourcePackListener = null;
   }

   @F2Bz9ynN4nZas(receiveCancelled = true)
   public void FKmTNUzT(TickEvent var1) {
      this.OfeyXF();
   }

   public boolean handleResourcePackPush(ClientCommonNetworkHandler var1, ResourcePackSendS2CPacket var2) {
      if (this.isEnabled() && var1 != null && var2 != null) {
         this.resourcePackListener = var1;
         this.resourcePackId = var2.id();
         this.currentAction = Qkb9PpRKuOqmGNQ2V.ACCEPT;
         this.OfeyXF();
         return true;
      } else {
         return false;
      }
   }
}
