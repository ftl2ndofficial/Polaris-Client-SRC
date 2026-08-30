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


import java.util.Locale;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

@esYAbDw
@nGBvL
@Ml5nP
public final class AutoAcceptModule extends Module {
   private final ModeSetting friendsOnly = this.register(
      new ModeSetting(
         "Only Friends", "Accept teleport requests only from friends.", false
      )
   );
   private static final String[] TELEPORT_MESSAGES = new String[]{
      "has requested teleport",
      "просит телепортироваться",
      "хочет телепортироваться к вам",
      "просит к вам телепортироваться"
   };
   public boolean canAccept;

   public AutoAcceptModule() {
      super(
         "Auto Accept",
         "Automatically accepts teleport requests.",
         Category.MISC
      );
   }

   public boolean CTcFD9PYo(String var1) {
      for (String var3 : XLOymh3OITXWHWZBBe.friends()) {
         if (var3 != null && var1.contains(var3.toLowerCase(Locale.ROOT))) {
            return true;
         }
      }

      return false;
   }

   @F2Bz9ynN4nZas
   public void yEgQKwX8C(TickEvent var1) {
      if (mc.player != null && mc.player.networkHandler != null && this.canAccept) {
         mc.player.networkHandler.sendChatCommand("tpaccept");
         this.canAccept = false;
      }
   }

   @Override
   public void onDisable() {
      this.canAccept = false;
   }

   @F2Bz9ynN4nZas
   public void QHVGpGDtB(YTg1JxEMt7 var1) {
      if (var1.isReceive() && var1.getPacket() instanceof GameMessageS2CPacket var2) {
         if (!this.eyMDDfILRTSO(var2)) {
            String var5 = var2.content().getString();
            String var4 = var5 == null ? "" : var5.toLowerCase(Locale.ROOT);
            if (this.cwaLpTBsGzUO(var4)) {
               this.canAccept = !this.friendsOnly.getValue() || this.CTcFD9PYo(var4);
            }
         }
      }
   }

   public boolean eyMDDfILRTSO(GameMessageS2CPacket var1) {
      try {
         return var1.overlay();
      } catch (Throwable var3) {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.canAccept = false;
   }

   public boolean cwaLpTBsGzUO(String var1) {
      for (String var5 : TELEPORT_MESSAGES) {
         if (var1.contains(var5.toLowerCase(Locale.ROOT))) {
            return true;
         }
      }

      return false;
   }
}
