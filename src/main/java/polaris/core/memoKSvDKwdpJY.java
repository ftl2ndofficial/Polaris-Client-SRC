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
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.Registries;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.DataComponentTypes;

@nGBvL
@VaQXV
@SRt3sbY
@dtp3NYrM8Z
@esYAbDw
public final class memoKSvDKwdpJY {
   public memoKSvDKwdpJY() {
   }

   public static int SFAZT8Pp(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.replaceAll("[^0-9]", "");
         if (!var1.isEmpty() && var1.length() <= 12) {
            try {
               long var2 = Long.parseLong(var1);
               if (var2 > 0L && var2 <= 2147483647L) {
                  return (int)var2;
               } else {
                  return var2 > 2147483647L ? Integer.MAX_VALUE : -1;
               }
            } catch (NumberFormatException var4) {
               return -1;
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean isChestArmor(ItemStack var0) {
      EquippableComponent var1 = (EquippableComponent)var0.get(DataComponentTypes.EQUIPPABLE);
      return var1 != null && !var0.isOf(Items.ELYTRA);
   }

   public static boolean isElytra(ItemStack var0) {
      return var0.isOf(Items.ELYTRA);
   }

   public static boolean isShovel(ItemStack var0) {
      return var0.isIn(ItemTags.SHOVELS);
   }

   public static boolean isTrident(ItemStack var0) {
      return var0.isOf(Items.TRIDENT);
   }

   public static int getEnchantmentLevel(ItemStack var0, String var1) {
      ItemEnchantmentsComponent var2 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
      if (var2 != null && !var2.isEmpty()) {
         String var3 = var1.toLowerCase(Locale.ROOT);
         if (var3.contains(":")) {
            var3 = var3.substring(var3.indexOf(58) + 1);
         }

         for (RegistryEntry var5 : var2.getEnchantments()) {
            String var6 = ((String)var5.getKey().map(Object::toString).orElse("")).toLowerCase(Locale.ROOT);
            if (var6.contains(var3)) {
               int var7 = var2.getLevel(var5);
               return var7 > 0 ? var7 : -1;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean isArmor(ItemStack var0) {
      if (var0 == null || var0.isEmpty() || var0.isOf(Items.ELYTRA)) {
         return false;
      } else if (!var0.isIn(ItemTags.HEAD_ARMOR)
         && !var0.isIn(ItemTags.CHEST_ARMOR)
         && !var0.isIn(ItemTags.LEG_ARMOR)
         && !var0.isIn(ItemTags.FOOT_ARMOR)) {
         EquippableComponent var1 = (EquippableComponent)var0.get(DataComponentTypes.EQUIPPABLE);
         return var1 != null
            && (
               var0.isOf(Items.NETHERITE_HELMET)
                  || var0.isOf(Items.NETHERITE_CHESTPLATE)
                  || var0.isOf(Items.NETHERITE_LEGGINGS)
                  || var0.isOf(Items.NETHERITE_BOOTS)
                  || var0.isOf(Items.DIAMOND_HELMET)
                  || var0.isOf(Items.DIAMOND_CHESTPLATE)
                  || var0.isOf(Items.DIAMOND_LEGGINGS)
                  || var0.isOf(Items.DIAMOND_BOOTS)
                  || var0.isOf(Items.IRON_HELMET)
                  || var0.isOf(Items.IRON_CHESTPLATE)
                  || var0.isOf(Items.IRON_LEGGINGS)
                  || var0.isOf(Items.IRON_BOOTS)
                  || var0.isOf(Items.GOLDEN_HELMET)
                  || var0.isOf(Items.GOLDEN_CHESTPLATE)
                  || var0.isOf(Items.GOLDEN_LEGGINGS)
                  || var0.isOf(Items.GOLDEN_BOOTS)
                  || var0.isOf(Items.CHAINMAIL_HELMET)
                  || var0.isOf(Items.CHAINMAIL_CHESTPLATE)
                  || var0.isOf(Items.CHAINMAIL_LEGGINGS)
                  || var0.isOf(Items.CHAINMAIL_BOOTS)
                  || var0.isOf(Items.LEATHER_HELMET)
                  || var0.isOf(Items.LEATHER_CHESTPLATE)
                  || var0.isOf(Items.LEATHER_LEGGINGS)
                  || var0.isOf(Items.LEATHER_BOOTS)
                  || var0.isOf(Items.TURTLE_HELMET)
            );
      } else {
         return true;
      }
   }

   public static boolean isAxe(ItemStack var0) {
      return var0.isIn(ItemTags.AXES);
   }

   public static NbtCompound getCustomData(ItemStack var0) {
      NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      return var1 != null ? var1.copyNbt() : new NbtCompound();
   }

   public static int getCustomEnchantmentLevel(ItemStack var0, String var1) {
      NbtList var2 = getCustomData(var0).getListOrEmpty("custom-enchantments");

      for (int var3 = 0; var3 < var2.size(); var3++) {
         NbtCompound var4 = var2.getCompoundOrEmpty(var3);
         String var5 = var4.getString("type", "");
         if (var5.equals(var1)) {
            return var4.getInt("level", 0);
         }
      }

      return -1;
   }

   public static boolean isHorseArmor(ItemStack var0) {
      Item var1 = var0.getItem();
      Identifier var2 = Registries.ITEM.getId(var1);
      return var2 != null && "minecraft".equals(var2.getNamespace()) && var2.getPath().endsWith("_horse_armor");
   }

   public static boolean isHoe(ItemStack var0) {
      return var0.isIn(ItemTags.HOES);
   }

   public static boolean isBow(ItemStack var0) {
      return var0.isOf(Items.BOW);
   }

   public static boolean isPickaxe(ItemStack var0) {
      return var0.isIn(ItemTags.PICKAXES);
   }

   public static boolean isSword(ItemStack var0) {
      return var0.isIn(ItemTags.SWORDS);
   }

   public static int oXsUXwznP(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 != null && !var1.lines().isEmpty()) {
         for (Text var3 : var1.lines()) {
            String var4 = var3.getString();
            String var5 = var4.toLowerCase(Locale.ROOT).replace('e', 'е').replace('a', 'а');
            if (var5.contains("цена") || var5.contains("price") || var4.contains("$")) {
               StringBuilder var6 = new StringBuilder();

               for (char var10 : var4.toCharArray()) {
                  if (var10 >= '0' && var10 <= '9') {
                     var6.append(var10);
                  }
               }

               if (!var6.isEmpty()) {
                  try {
                     long var12 = Long.parseLong(var6.toString());
                     if (var12 > 2147483647L) {
                        return Integer.MAX_VALUE;
                     }

                     return (int)var12;
                  } catch (NumberFormatException var11) {
                  }
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static int getPrice(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
         if (var1 != null) {
            for (Text var3 : var1.lines()) {
               String var4 = var3.getString();
               if (var4 != null && !var4.isEmpty() && (var4.contains("$") || var4.contains("¤") || var4.indexOf(164) >= 0)) {
                  int var5 = SFAZT8Pp(var4);
                  if (var5 > 0) {
                     return var5;
                  }
               }
            }

            for (Text var9 : var1.lines()) {
               String var11 = var9.getString();
               if (var11 != null && !var11.isEmpty()) {
                  String var12 = var11.toLowerCase(Locale.ROOT);
                  if (var12.contains("цена")
                     || var12.contains("price")
                     || var12.contains("стоимость")
                     || var12.contains("купить")) {
                     int var6 = SFAZT8Pp(var11);
                     if (var6 > 0) {
                        return var6;
                     }
                  }
               }
            }
         }

         String var8 = var0.getName().getString();
         if (var8 != null && (var8.contains("$") || var8.contains("¤"))) {
            int var10 = SFAZT8Pp(var8);
            if (var10 > 0) {
               return var10;
            }
         }

         return oXsUXwznP(var0);
      } else {
         return -1;
      }
   }

   public static boolean hasEnchantments(ItemStack var0) {
      ItemEnchantmentsComponent var1 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
      return var1 != null && !var1.isEmpty();
   }

   public static boolean isCrossbow(ItemStack var0) {
      return var0.isOf(Items.CROSSBOW);
   }

   public static boolean isArrow(ItemStack var0) {
      return var0.isIn(ItemTags.ARROWS);
   }
}
