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
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.MinecraftClient;

@nGBvL
@dtp3NYrM8Z
@VaQXV
@SRt3sbY
public class AxIQkWDSwDUAsYX {
   public boolean pendingAttack;
   public boolean shouldDisableAfterAttack;
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public void setShouldDisableAfterAttack(boolean var1) {
      this.shouldDisableAfterAttack = var1;
   }

   public boolean isPendingAttack() {
      return this.pendingAttack;
   }

   public void performAttack(LivingEntity var1) {
      if (MC.player != null && MC.interactionManager != null && var1 != null) {
         int var2 = KZapcWnjSNNlJ.findHotbarItem(Items.MACE);
         int var3 = MC.player.getInventory().getSelectedSlot();
         if (var2 != -1 && var2 != var3 && MC.getNetworkHandler() != null) {
            MC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var2));
         }

         MC.interactionManager.attackEntity(MC.player, var1);
         MC.player.swingHand(Hand.MAIN_HAND);
         if (var2 != -1 && var2 != var3 && MC.getNetworkHandler() != null) {
            MC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var3));
         }
      }
   }

   public void reset() {
      this.pendingAttack = false;
      this.shouldDisableAfterAttack = false;
   }

   public boolean isShouldDisableAfterAttack() {
      return this.shouldDisableAfterAttack;
   }

   public void setPendingAttack(boolean var1) {
      this.pendingAttack = var1;
   }
}
