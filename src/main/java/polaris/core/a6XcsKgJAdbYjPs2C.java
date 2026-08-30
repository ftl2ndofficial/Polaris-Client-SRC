package polaris.core;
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


import net.minecraft.util.Hand;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
public class a6XcsKgJAdbYjPs2C implements MinecraftInstance {
   public boolean useItem;
   public boolean releaseItem = true;
   public static final a6XcsKgJAdbYjPs2C INSTANCE = new a6XcsKgJAdbYjPs2C();

   public a6XcsKgJAdbYjPs2C() {
   }

   public void setUseItem(boolean var1) {
      this.useItem = var1;
   }

   public boolean isReleaseItem() {
      return this.releaseItem;
   }

   @F2Bz9ynN4nZas
   public void onPacket(YTg1JxEMt7 var1) {
      Object var2 = var1.getPacket();
      switch (var2) {
         case PlayerActionC2SPacket var5 when var5.getAction() == Action.RELEASE_USE_ITEM:
            this.releaseItem = true;
            break;
         case ClientStatusC2SPacket var6 when var6.getMode() == Mode.PERFORM_RESPAWN:
            this.releaseItem = true;
            break;
         case PlayerRespawnS2CPacket var7:
            this.releaseItem = true;
            break;
         case GameJoinS2CPacket var8:
            this.releaseItem = true;
            break;
         default:
      }
   }

   public void setReleaseItem(boolean var1) {
      this.releaseItem = var1;
   }

   public boolean isUseItem() {
      return this.useItem;
   }

   public void useHand(Hand var1) {
      if (mc.player != null && mc.interactionManager != null && var1 != null) {
         if (this.releaseItem) {
            sMogy9Rf9lD8m.interactItem(var1);
            this.releaseItem = false;
         }

         this.useItem = true;
      }
   }
}
