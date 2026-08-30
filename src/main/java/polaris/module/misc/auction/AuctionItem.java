package polaris.module.misc.auction;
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
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@nGBvL
@dtp3NYrM8Z
@VaQXV
public final class AuctionItem {
   public int minQty;
   public final String name;
   public final AuctionCategory category;
   public boolean enabled;
   public final String[] matchAliases;
   public final Item itemType;
   public int buyPrice;
   public final Supplier<ItemStack> iconFactory;
   public final String id;
   public Predicate<ItemStack> authenticity;
   public int parsedPrice;

   public AuctionItem(String var1, AuctionCategory var2, int var3, Supplier<ItemStack> var4) {
      this(var1, var2, var3, var4, new String[0]);
   }

   public AuctionItem(String var1, AuctionCategory var2, int var3, Supplier<ItemStack> var4, String... var5) {
      this.name = var1 == null ? "" : var1;
      this.id = normalizeKey(this.name);
      this.category = var2 == null ? AuctionCategory.FUNTIME : var2;
      this.iconFactory = var4 != null ? var4 : () -> new ItemStack(Items.BARRIER);
      this.matchAliases = var5 == null ? new String[0] : var5;
      this.itemType = CONNEYn(var4);
      this.enabled = false;
      this.buyPrice = Math.max(1, var3);
      this.parsedPrice = 0;
      this.minQty = 1;
   }

   public AuctionItem(String var1, AuctionCategory var2, int var3, Item var4) {
      this(var1, var2, var3, () -> new ItemStack(var4 != null ? var4 : Items.BARRIER));
   }

   public AuctionItem(String var1, AuctionCategory var2, int var3, Item var4, String... var5) {
      this(var1, var2, var3, () -> new ItemStack(var4 != null ? var4 : Items.BARRIER), var5);
   }

   public AuctionCategory getCategory() {
      return this.category;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public Item getItemType() {
      return this.itemType;
   }

   public String getId() {
      return this.id;
   }

   public AuctionItem withMatch(Predicate<ItemStack> var1) {
      this.authenticity = var1;
      return this;
   }

   public int matchScore(String var1) {
      if (!this.matchesName(var1)) {
         return 0;
      }

      String var2 = YeiGaIxs1PrJzJaoQ.cleanName(var1);
      String var3 = YeiGaIxs1PrJzJaoQ.cleanName(this.name);
      if (var2.equals(var3)) {
         return 2000 + var3.length();
      }

      int var4 = 0;
      if (!var3.isEmpty() && var2.contains(var3)) {
         var4 = 1000 + var3.length();
      }

      for (String var8 : this.matchAliases) {
         String var9 = YeiGaIxs1PrJzJaoQ.cleanName(var8);
         if (!var9.isEmpty()) {
            if (var2.equals(var9)) {
               var4 = Math.max(var4, 2000 + var9.length());
            } else if (var2.contains(var9)) {
               var4 = Math.max(var4, 1000 + var9.length());
            }
         }
      }

      return var4;
   }

   public int getParsedPrice() {
      return this.parsedPrice;
   }

   public void setMinQty(int var1) {
      this.minQty = Math.max(1, var1);
   }

   public void setBuyPrice(int var1) {
      this.buyPrice = Math.max(1, var1);
   }

   public String[] getMatchAliases() {
      return this.matchAliases;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean matchesName(String var1) {
      String var2 = YeiGaIxs1PrJzJaoQ.cleanName(var1);
      if (var2.isEmpty()) {
         return false;
      }

      String var3 = YeiGaIxs1PrJzJaoQ.cleanName(this.name);
      if (!var3.isEmpty() && TPljlVZF5(var2, var3)) {
         return true;
      }

      for (String var7 : this.matchAliases) {
         String var8 = YeiGaIxs1PrJzJaoQ.cleanName(var7);
         if (!var8.isEmpty() && TPljlVZF5(var2, var8)) {
            return true;
         }
      }

      return false;
   }

   public boolean matchesStack(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && this.authenticity != null ? this.authenticity.test(var1) : false;
   }

   public void setParsedPrice(int var1) {
      this.parsedPrice = Math.max(0, var1);
   }

   public ItemStack createIcon() {
      try {
         ItemStack var1 = this.iconFactory.get();
         return var1 != null && !var1.isEmpty() ? var1.copy() : new ItemStack(Items.BARRIER);
      } catch (Throwable var2) {
         return new ItemStack(Items.BARRIER);
      }
   }

   public static boolean TPljlVZF5(String var0, String var1) {
      if (var0.isEmpty() || var1.isEmpty()) {
         return false;
      } else if (var0.equals(var1)) {
         return true;
      } else if (var1.length() < 8) {
         return false;
      } else {
         return var0.contains(var1) ? true : var1.contains(var0) && var0.length() >= 10;
      }
   }

   public int getBuyPrice() {
      return this.buyPrice;
   }

   public static Item CONNEYn(Supplier<ItemStack> var0) {
      if (var0 == null) {
         return null;
      }

      try {
         ItemStack var1 = (ItemStack)var0.get();
         return var1 != null && !var1.isEmpty() ? var1.getItem() : null;
      } catch (Throwable var2) {
         return null;
      }
   }

   public int getMinQty() {
      return this.minQty;
   }

   public static String normalizeKey(String var0) {
      return var0 == null
         ? ""
         : var0.replaceAll("§.", "").replaceAll("[★\\[\\]⚒❄🍹]", "").trim().toLowerCase(Locale.ROOT);
   }

   public String getName() {
      return this.name;
   }
}
