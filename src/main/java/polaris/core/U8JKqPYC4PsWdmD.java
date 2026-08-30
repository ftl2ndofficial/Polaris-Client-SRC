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


import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType.Default;

@VaQXV
public final class U8JKqPYC4PsWdmD {
   public U8JKqPYC4PsWdmD() {
   }

   public static Predicate<ItemStack> krushFishingRod() {
      return var0 -> krushWeapon(var0, Items.FISHING_ROD);
   }

   public static boolean minEnchant(ItemStack var0, String var1, int var2) {
      return memoKSvDKwdpJY.getEnchantmentLevel(var0, var1) >= var2;
   }

   public static boolean noEnchant(ItemStack var0, String var1) {
      return memoKSvDKwdpJY.getEnchantmentLevel(var0, var1) < 1;
   }

   public static String tooltip(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         StringBuilder var2 = new StringBuilder();
         if (var1.player != null && var1.world != null) {
            try {
               List var3 = var0.getTooltip(TooltipContext.create(var1.world), var1.player, Default.BASIC);

               for (int var4 = 1; var4 < var3.size(); var4++) {
                  var2.append(' ').append(zzL0iv(((Text)var3.get(var4)).getString()));
               }
            } catch (Exception var5) {
            }
         }

         if (var2.isEmpty()) {
            var2.append(C4YkizSOVcNaxbKCDC.blob(var0));
         }

         return YNFAhTJBbm(var2.toString());
      } else {
         return "";
      }
   }

   public static String zzL0iv(String var0) {
      return var0 == null ? "" : var0.replaceAll("§.", "").replaceAll("\\u00a7.", "");
   }

   public static Predicate<ItemStack> vanillaEnderEye() {
      return var0 -> isItem(var0, Items.ENDER_EYE) && !nj1mEGVkshQmM3pQ.check33(var0);
   }

   public static String YNFAhTJBbm(String var0) {
      return zzL0iv(var0).toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
   }

   public static Predicate<ItemStack> vanillaTnt() {
      return var0 -> isItem(var0, Items.TNT) && !nj1mEGVkshQmM3pQ.check41(var0) && !nj1mEGVkshQmM3pQ.check42(var0);
   }

   public static Predicate<ItemStack> anyShulker() {
      return U8JKqPYC4PsWdmD::isShulker;
   }

   public static Predicate<ItemStack> krushChestplate() {
      return var0 -> krushArmor(var0, Items.NETHERITE_CHESTPLATE, false, false);
   }

   public static boolean containsAll(ItemStack var0, String... var1) {
      String var2 = tooltip(var0);

      for (String var6 : var1) {
         if (var6 != null && !var6.isBlank() && !var2.contains(YNFAhTJBbm(var6))) {
            return false;
         }
      }

      return true;
   }

   public static Predicate<ItemStack> krushCrossbow() {
      return var0 -> krushWeapon(var0, Items.CROSSBOW);
   }

   public static Predicate<ItemStack> itemAndLore(Item var0, String... var1) {
      return var2 -> isItem(var2, var0) && containsAll(var2, var1);
   }

   public static boolean original(ItemStack var0) {
      return contains(var0, "[★] оригинальный предмет")
         || contains(var0, "оригинальный предмет");
   }

   public static Predicate<ItemStack> item(Item var0) {
      return var1 -> isItem(var1, var0);
   }

   public static Predicate<ItemStack> krushLeggings() {
      return var0 -> krushArmor(var0, Items.NETHERITE_LEGGINGS, false, false);
   }

   public static boolean contains(ItemStack var0, String var1) {
      return var0 != null && var1 != null && !var1.isBlank() ? tooltip(var0).contains(YNFAhTJBbm(var1)) : false;
   }

   public static boolean krushArmor(ItemStack var0, Item var1, boolean var2, boolean var3) {
      if (isItem(var0, var1) && original(var0) && noEnchant(var0, "thorns")) {
         ItemEnchantmentsComponent var4 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
         if (var4 != null && !var4.isEmpty()) {
            boolean var5 = minEnchant(var0, "protection", 5)
               && minEnchant(var0, "fire_protection", 5)
               && minEnchant(var0, "blast_protection", 5)
               && minEnchant(var0, "projectile_protection", 5)
               && minEnchant(var0, "unbreaking", 5)
               && minEnchant(var0, "mending", 1);
            if (!var5) {
               return false;
            } else if (var2) {
               return minEnchant(var0, "aqua_affinity", 1) && minEnchant(var0, "respiration", 3);
            } else {
               return !var3 ? true : minEnchant(var0, "depth_strider", 4) && minEnchant(var0, "soul_speed", 3) && minEnchant(var0, "feather_falling", 3);
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static Predicate<ItemStack> vanillaBeacon() {
      return var0 -> isItem(var0, Items.BEACON) && !nj1mEGVkshQmM3pQ.check49(var0);
   }

   public static int vOlRUorPPC(String var0) {
      short var1 = 0;
      short var2 = 0;

      for (int var3 = var0.length() - 1; var3 >= 0; var3--) {
         short var4 = switch (var0.charAt(var3)) {
            case 'C' -> 100;
            case 'D' -> 500;
            default -> 0;
            case 'I' -> 1;
            case 'L' -> 50;
            case 'M' -> 1000;
            case 'V' -> 5;
            case 'X' -> 10;
         };
         if (var4 < var2) {
            var1 -= var4;
         } else {
            var1 += var4;
            var2 = var4;
         }
      }

      return var1;
   }

   public static Predicate<ItemStack> krushMace() {
      return var0 -> krushWeapon(var0, Items.MACE)
         && loreLevel(var0, "опытный", 3)
         && loreLevel(var0, "вампиризм", 2)
         && loreLevel(var0, "окисление", 2)
         && loreLevel(var0, "яд", 3)
         && loreLevel(var0, "детекция", 3);
   }

   public static Predicate<ItemStack> vanillaTotem() {
      return var0 -> isItem(var0, Items.TOTEM_OF_UNDYING)
         && !nj1mEGVkshQmM3pQ.check17(var0)
         && !nj1mEGVkshQmM3pQ.check18(var0)
         && !nj1mEGVkshQmM3pQ.check19(var0)
         && !nj1mEGVkshQmM3pQ.check20(var0)
         && !nj1mEGVkshQmM3pQ.check21(var0)
         && !nj1mEGVkshQmM3pQ.check22(var0)
         && !nj1mEGVkshQmM3pQ.check23(var0)
         && !nj1mEGVkshQmM3pQ.checkWhirlwind(var0);
   }

   public static int SleUT5LXFy(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.replaceAll("[^0-9ivxlcdmIVXLCDM]", "");
         if (var1.isEmpty()) {
            return 0;
         }

         if (var1.chars().allMatch(Character::isDigit)) {
            try {
               return Integer.parseInt(var1);
            } catch (NumberFormatException var3) {
               return 0;
            }
         } else {
            return vOlRUorPPC(var1.toUpperCase(Locale.ROOT));
         }
      } else {
         return 0;
      }
   }

   public static Predicate<ItemStack> krushBoots() {
      return var0 -> krushArmor(var0, Items.NETHERITE_BOOTS, false, true);
   }

   public static Predicate<ItemStack> krushSword() {
      return var0 -> krushWeapon(var0, Items.NETHERITE_SWORD)
         && loreLevel(var0, "опытный", 3)
         && loreLevel(var0, "вампиризм", 2)
         && loreLevel(var0, "окисление", 2)
         && loreLevel(var0, "яд", 3)
         && loreLevel(var0, "детекция", 3)
         && noEnchant(var0, "sharpness");
   }

   public static Predicate<ItemStack> krushBow() {
      return var0 -> krushWeapon(var0, Items.BOW);
   }

   public static Predicate<ItemStack> krushHelmet() {
      return var0 -> krushArmor(var0, Items.NETHERITE_HELMET, true, false);
   }

   public static boolean loreLevel(ItemStack var0, String var1, int var2) {
      if (!contains(var0, var1)) {
         return false;
      }

      if (var2 <= 0) {
         return true;
      }

      String var3 = tooltip(var0);
      String var4 = YNFAhTJBbm(var1);
      int var5 = var3.indexOf(var4);
      if (var5 < 0) {
         return false;
      }

      String var6 = var3.substring(var5 + var4.length()).trim();
      int var7 = var6.indexOf(32);
      String var8 = var7 > 0 ? var6.substring(0, var7) : var6;
      return Math.max(1, SleUT5LXFy(var8)) >= var2;
   }

   public static Predicate<ItemStack> krushTrident() {
      return var0 -> krushWeapon(var0, Items.TRIDENT)
         && containsAll(
            var0,
            "скаут",
            "ступор",
            "притяжение",
            "возвращение",
            "подрывник"
         );
   }

   public static boolean isItem(ItemStack var0, Item var1) {
      return var0 != null && !var0.isEmpty() && var1 != null && var0.isOf(var1);
   }

   public static boolean isShulker(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock;
   }

   public static Predicate<ItemStack> krushPickaxe() {
      return var0 -> krushWeapon(var0, Items.NETHERITE_PICKAXE)
         && containsAll(
            var0,
            "бульдозер",
            "опытный",
            "магнит",
            "авто-плавка",
            "паутина",
            "пингер"
         );
   }

   public static Predicate<ItemStack> itemAndLoreDeny(Item var0, String var1, String var2) {
      return var3 -> isItem(var3, var0) && contains(var3, var1) && !contains(var3, var2);
   }

   public static Predicate<ItemStack> krushElytra() {
      return var0 -> krushWeapon(var0, Items.ELYTRA);
   }

   public static boolean krushWeapon(ItemStack var0, Item var1) {
      return isItem(var0, var1) && original(var0);
   }

   public static Predicate<ItemStack> vanillaElytra() {
      return var0 -> isItem(var0, Items.ELYTRA) && !original(var0) && !nj1mEGVkshQmM3pQ.check59(var0);
   }
}
