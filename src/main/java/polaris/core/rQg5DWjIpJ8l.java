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


import java.util.Objects;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;

@VaQXV
@esYAbDw
public final class rQg5DWjIpJ8l {
   public final ItemStack itemStack;
   public final Slot slot;
   public final int price;

   public rQg5DWjIpJ8l(int var1, Slot var2, ItemStack var3) {
      this.price = var1;
      this.slot = var2;
      this.itemStack = var3;
   }

   public ItemStack itemStack() {
      return this.itemStack;
   }

   public int price() {
      return this.price;
   }

   public Slot slot() {
      return this.slot;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.price, this.slot, this.itemStack);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof rQg5DWjIpJ8l var2)
            ? false
            : this.price == var2.price && Objects.equals(this.slot, var2.slot) && Objects.equals(this.itemStack, var2.itemStack);
      }
   }
}
