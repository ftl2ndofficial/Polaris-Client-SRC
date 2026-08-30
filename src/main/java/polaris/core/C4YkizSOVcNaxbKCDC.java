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


import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

@Ml5nP
public final class C4YkizSOVcNaxbKCDC {
   public C4YkizSOVcNaxbKCDC() {
   }

   public static Predicate<ItemStack> radiation() {
      return nj1mEGVkshQmM3pQ::check30;
   }

   public static Predicate<ItemStack> lore(Item var0, String... var1) {
      return var2 -> var2.isOf(var0) && containsAny(var2, var1);
   }

   public static Predicate<ItemStack> special(Predicate<ItemStack> var0) {
      return var0;
   }

   public static Predicate<ItemStack> paladin() {
      return nj1mEGVkshQmM3pQ::check29;
   }

   public static Predicate<ItemStack> of(Item var0) {
      return var1 -> var1.isOf(var0);
   }

   public static Predicate<ItemStack> holyWater() {
      return nj1mEGVkshQmM3pQ::check28;
   }

   public static String strip(String var0) {
      return var0 == null ? "" : var0.replaceAll("\\u00a7.", "").replaceAll("\\u00a7.", "");
   }

   public static Predicate<ItemStack> assassin() {
      return nj1mEGVkshQmM3pQ::check25;
   }

   public static Predicate<ItemStack> name(Item var0, String var1) {
      return var2 -> var2.isOf(var0) && hover(var2).contains(var1.toLowerCase(Locale.ROOT));
   }

   public static Predicate<ItemStack> popper() {
      return nj1mEGVkshQmM3pQ::check27;
   }

   public static boolean containsAny(ItemStack var0, String... var1) {
      String var2 = blob(var0);

      for (String var6 : var1) {
         if (var6 != null && !var6.isBlank() && var2.contains(var6.toLowerCase(Locale.ROOT))) {
            return true;
         }
      }

      return false;
   }

   public static Predicate<ItemStack> rage() {
      return nj1mEGVkshQmM3pQ::check26;
   }

   public static String blob(ItemStack var0) {
      StringBuilder var1 = new StringBuilder(hover(var0));
      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var2 != null) {
         for (Text var4 : var2.lines()) {
            var1.append(' ').append(strip(var4.getString()).toLowerCase(Locale.ROOT));
         }
      }

      return var1.toString().replaceAll("\\s+", " ");
   }

   public static Predicate<ItemStack> sleeping() {
      return nj1mEGVkshQmM3pQ::check31;
   }

   public static String hover(ItemStack var0) {
      return strip(var0.getName().getString()).toLowerCase(Locale.ROOT);
   }
}
