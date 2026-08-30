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


import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.DataComponentTypes;

@dtp3NYrM8Z
@esYAbDw
@VaQXV
public class uCWmlWc42A3G9H {
   public int minDurability;
   public String sellPriceText;
   public boolean enabled;
   public int minCount;
   public boolean buyThorns;
   public boolean onlyOriginal;
   public String name;
   public Map<String, Integer> requiredEnchantments = new HashMap<>();
   public String priceText;
   public int sellLotSize;
   public ItemStack stack;

   public uCWmlWc42A3G9H(ItemStack var1, String var2, boolean var3, String var4, int var5, int var6) {
      this.stack = var1 == null ? ItemStack.EMPTY : var1.copy();
      this.name = var2 != null && !var2.isBlank()
         ? var2
         : (this.stack.isEmpty() ? "Unknown" : this.stack.getName().getString());
      this.enabled = var3;
      this.priceText = var4 == null ? "" : var4.trim();
      this.sellPriceText = "";
      this.minCount = Math.max(1, var5);
      this.minDurability = Math.max(0, var6);
      this.sellLotSize = this.stack.isEmpty() ? 1 : Math.max(1, this.stack.getMaxCount());
      this.vf0GuEYX7();
   }

   public void setMinDurability(int var1) {
      this.minDurability = var1;
   }

   public void setMinCount(int var1) {
      this.minCount = var1;
   }

   public String getSellPriceText() {
      return this.sellPriceText;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public boolean matches(ItemStack var1, long var2) {
      if (!this.enabled || var1.isEmpty()) {
         return false;
      }

      if (!var1.isOf(this.stack.getItem())) {
         return false;
      }

      if (!this.ABTQHI(var1)) {
         return false;
      }

      if (var1.getCount() < this.minCount) {
         return false;
      }

      long var4 = parseMoney(this.priceText);
      if (var4 > 0L && var2 > var4) {
         return false;
      }

      if (this.minDurability > 0 && var1.isDamageable()) {
         int var6 = var1.getMaxDamage() - var1.getDamage();
         int var7 = (int)((double)var6 / var1.getMaxDamage() * 100.0);
         if (var7 < this.minDurability) {
            return false;
         }
      }

      if (!this.buyThorns) {
         ItemEnchantmentsComponent var13 = (ItemEnchantmentsComponent)var1.get(DataComponentTypes.ENCHANTMENTS);
         if (var13 != null) {
            for (Entry var8 : var13.getEnchantmentEntries()) {
               String var9 = ((RegistryEntry)var8.getKey()).getIdAsString();
               if (var9 != null && (var9.contains("thorns") || var9.contains("шипы"))) {
                  return false;
               }
            }
         }
      }

      if (!this.requiredEnchantments.isEmpty()) {
         ItemEnchantmentsComponent var14 = (ItemEnchantmentsComponent)var1.get(DataComponentTypes.ENCHANTMENTS);
         if (var14 == null) {
            return false;
         }

         for (java.util.Map.Entry var17 : this.requiredEnchantments.entrySet()) {
            boolean var18 = false;

            for (Entry var11 : var14.getEnchantmentEntries()) {
               String var12 = ((RegistryEntry)var11.getKey()).getIdAsString();
               if (var12 != null && var12.equals(var17.getKey()) && var11.getIntValue() >= (Integer)var17.getValue()) {
                  var18 = true;
                  break;
               }
            }

            if (!var18) {
               return false;
            }
         }
      }

      return true;
   }

   public ItemStack getStack() {
      return this.stack;
   }

   public int getSellLotSize() {
      return this.sellLotSize;
   }

   public int getMinCount() {
      return this.minCount;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setSellPriceText(String var1) {
      this.sellPriceText = var1;
   }

   public void setSellLotSize(int var1) {
      this.sellLotSize = var1;
   }

   public boolean isOnlyOriginal() {
      return this.onlyOriginal;
   }

   public static long parseMoney(String var0) {
      if (var0 == null) {
         return 0L;
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT).replace("₽", "").replace("$", "").replace(" ", "").replace("_", "").replace(",", ".");
      if (var1.isEmpty()) {
         return 0L;
      }

      double var2 = 1.0;
      char var4 = var1.charAt(var1.length() - 1);
      if (var4 == 'k' || var4 == 1082) {
         var2 = 1000.0;
         var1 = var1.substring(0, var1.length() - 1);
      } else if (var4 == 'm' || var4 == 1084) {
         var2 = 1000000.0;
         var1 = var1.substring(0, var1.length() - 1);
      } else if (var4 == 'b' || var4 == 1073) {
         var2 = 1.0E9;
         var1 = var1.substring(0, var1.length() - 1);
      }

      try {
         double var5 = Double.parseDouble(var1) * var2;
         return Double.isFinite(var5) && !(var5 <= 0.0) ? Math.min(Long.MAX_VALUE, Math.round(var5)) : 0L;
      } catch (NumberFormatException var7) {
         return 0L;
      }
   }

   public void setBuyThorns(boolean var1) {
      this.buyThorns = var1;
   }

   public void vf0GuEYX7() {
      if (!this.stack.isEmpty()) {
         ItemEnchantmentsComponent var1 = (ItemEnchantmentsComponent)this.stack.get(DataComponentTypes.ENCHANTMENTS);
         if (var1 != null) {
            for (Entry var3 : var1.getEnchantmentEntries()) {
               String var4 = ((RegistryEntry)var3.getKey()).getIdAsString();
               if (var4 != null && !var4.isEmpty()) {
                  this.requiredEnchantments.put(var4, var3.getIntValue());
               }
            }
         }
      }
   }

   public int getMinDurability() {
      return this.minDurability;
   }

   public Map<String, Integer> getRequiredEnchantments() {
      return this.requiredEnchantments;
   }

   public void setOnlyOriginal(boolean var1) {
      this.onlyOriginal = var1;
   }

   public boolean ABTQHI(ItemStack var1) {
      AuctionItem var2 = zQsh1fBS3nSRl.get().findByName(this.name);
      if (var2 != null && var2.matchesName(var1.getName().getString())) {
         return true;
      }

      String var3 = YeiGaIxs1PrJzJaoQ.cleanName(this.name);
      if (!var3.isEmpty() && var3.length() >= 4) {
         String var4 = YeiGaIxs1PrJzJaoQ.cleanName(var1.getName().getString());
         if (!var4.contains(var3) && (!var3.contains(var4) || var4.length() < 6)) {
            LoreComponent var5 = (LoreComponent)var1.get(DataComponentTypes.LORE);
            if (var5 != null) {
               for (Text var7 : var5.lines()) {
                  String var8 = YeiGaIxs1PrJzJaoQ.cleanName(var7.getString());
                  if (var8.contains(var3) || var2 != null && var2.matchesName(var7.getString())) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public String getName() {
      return this.name;
   }

   public static String money(long var0) {
      return var0 <= 0L
         ? "0$"
         : new DecimalFormat("#,##0", DecimalFormatSymbols.getInstance(Locale.US)).format(var0).replace(',', ' ') + "$";
   }

   public void setPriceText(String var1) {
      this.priceText = var1;
   }

   public boolean isBuyThorns() {
      return this.buyThorns;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean equalParameters(uCWmlWc42A3G9H var1) {
      return var1 == null ? false : this.stack.getItem().equals(var1.stack.getItem()) && this.name.equals(var1.name);
   }

   public String getPriceText() {
      return this.priceText;
   }
}
