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


import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@VaQXV
@dtp3NYrM8Z
public final class psINzlTMyj4mh {
   public final String name;
   public boolean enabled;
   public int count;
   public final Predicate<ItemStack> matcher;
   public boolean scanPages;
   public final boolean stackableScan;
   public final Item icon;

   public psINzlTMyj4mh(String var1, Item var2, int var3, boolean var4, boolean var5, Predicate<ItemStack> var6) {
      this.name = var1;
      this.icon = var2;
      this.count = Math.max(1, var3);
      this.enabled = var4;
      this.scanPages = var5;
      this.matcher = var6;
      this.stackableScan = new ItemStack(var2).getMaxCount() > 1;
   }

   public boolean matches(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && this.matcher.test(var1);
   }

   public int getCount() {
      return this.count;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setScanPages(boolean var1) {
      this.scanPages = var1;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public String getName() {
      return this.name;
   }

   public boolean isScanPages() {
      return this.scanPages;
   }

   public boolean isStackableScan() {
      return this.stackableScan;
   }

   public ItemStack iconStack() {
      return new ItemStack(this.icon, Math.min(this.count, 64));
   }

   public void setCount(int var1) {
      this.count = Math.max(1, Math.min(64, var1));
   }

   public Item getIcon() {
      return this.icon;
   }
}
