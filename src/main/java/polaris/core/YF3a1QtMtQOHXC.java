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
import net.minecraft.item.ItemStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@SRt3sbY
@dtp3NYrM8Z
@VaQXV
@esYAbDw
public final class YF3a1QtMtQOHXC implements Event {
   public Hand hand;
   public AbstractClientPlayerEntity player;
   public ItemStack stack;

   public YF3a1QtMtQOHXC(AbstractClientPlayerEntity var1, ItemStack var2, Hand var3) {
      this.player = var1;
      this.stack = var2;
      this.hand = var3;
   }

   public Hand getHand() {
      return this.hand;
   }

   public void setPlayer(AbstractClientPlayerEntity var1) {
      this.player = var1;
   }

   public void setStack(ItemStack var1) {
      this.stack = var1;
   }

   public ItemStack getStack() {
      return this.stack;
   }

   public AbstractClientPlayerEntity getPlayer() {
      return this.player;
   }

   public void setHand(Hand var1) {
      this.hand = var1;
   }
}
