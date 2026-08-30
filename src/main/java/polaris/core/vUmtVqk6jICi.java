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
import net.minecraft.item.ItemStack;

@dtp3NYrM8Z
@SRt3sbY
@nGBvL
@Ml5nP
public final class vUmtVqk6jICi {
   public final ItemStack stack;
   public final int price;

   public vUmtVqk6jICi(int var1, ItemStack var2) {
      this.price = var1;
      this.stack = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof vUmtVqk6jICi var2) ? false : this.price == var2.price && Objects.equals(this.stack, var2.stack);
      }
   }

   public ItemStack stack() {
      return this.stack;
   }

   public int price() {
      return this.price;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.price, this.stack);
   }
}
