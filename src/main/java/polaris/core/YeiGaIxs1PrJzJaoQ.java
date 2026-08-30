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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

@VaQXV
@nGBvL
@SRt3sbY
public final class YeiGaIxs1PrJzJaoQ {
   public static final Pattern PRICE_DOLLAR = Pattern.compile("\\$\\s*([\\d][\\d\\s,.]*)");
   public static final Pattern DIGITS = Pattern.compile("([\\d][\\d\\s,.]{1,})");
   public static final Pattern PRICE_CURRENCY = Pattern.compile("([\\d][\\d\\s,.]*)\\s*[¤$]");
   public static final Pattern PRICE_LABELED = Pattern.compile(
      Ft3UY90Zn.eVPuvuk5pfa(
         "/sL4jvAqSurrEjzjw3cNwgBbN4zIob5suzZS2JHV0WVIGdB6qqQDeblpEwwxs/ylr8hGqbc3Ir7BLWckPh73EpELfofToQNQ3Qi3dyayd6CrAf6+mYudLayvQMnWWf8CqwVs4MSnJA=="
      )
   );

   public YeiGaIxs1PrJzJaoQ() {
   }

   public static String cleanName(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = stripColors(var0)
         .replace(' ', ' ')
         .replaceAll("\\$[\\d\\s,.]+", "")
         .replaceAll("[★⚒❄🍹\\[\\]]", "")
         .trim()
         .toLowerCase(Locale.ROOT)
         .replaceAll("\\s+", " ");
      if (var1.startsWith("+")) {
         var1 = var1.substring(1).trim();
      }

      return var1;
   }

   public static int unitPrice(int var0, int var1) {
      if (var0 <= 0) {
         return -1;
      }

      int var2 = Math.max(1, var1);
      return var0 / var2;
   }

   public static String stripColors(String var0) {
      return var0 == null ? "" : var0.replaceAll("§.", "").replaceAll("\\u00a7.", "");
   }

   public static boolean isArmorItem(ItemStack var0) {
      if (var0 == null || var0.isEmpty()) {
         return false;
      } else if (var0.isOf(Items.ELYTRA)) {
         return false;
      } else if (!var0.isIn(ItemTags.HEAD_ARMOR)
         && !var0.isIn(ItemTags.CHEST_ARMOR)
         && !var0.isIn(ItemTags.LEG_ARMOR)
         && !var0.isIn(ItemTags.FOOT_ARMOR)) {
         EquippableComponent var1 = (EquippableComponent)var0.get(DataComponentTypes.EQUIPPABLE);
         return var1 != null
            && var0.getItem() != Items.ELYTRA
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

   public static String x6CkTN(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Matcher var1 = PRICE_DOLLAR.matcher(var0);
         if (var1.find()) {
            return var1.group(1);
         }

         var1 = PRICE_LABELED.matcher(var0);
         if (var1.find()) {
            return var1.group(1);
         }

         var1 = PRICE_CURRENCY.matcher(var0);
         if (var1.find()) {
            return var1.group(1);
         }

         if (var0.contains("$") || var0.contains("¤") || var0.toLowerCase(Locale.ROOT).contains("цена")) {
            var1 = DIGITS.matcher(var0);
            if (var1.find()) {
               String var2 = var1.group(1).replaceAll("[\\s,.]", "");
               if (var2.length() >= 2) {
                  return var1.group(1);
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static int WQaQPwzk(String var0) {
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

   public static int getPrice(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
         if (var1 != null) {
            for (Text var3 : var1.lines()) {
               String var4 = var3.getString();
               if (var4 != null && !var4.isEmpty() && (var4.contains("$") || var4.contains("¤") || var4.indexOf(164) >= 0)) {
                  int var5 = WQaQPwzk(var4);
                  if (var5 > 0) {
                     return var5;
                  }

                  String var6 = x6CkTN(var4);
                  int var7 = parsePrice(var6);
                  if (var7 > 0) {
                     return var7;
                  }
               }
            }

            for (Text var11 : var1.lines()) {
               String var13 = var11.getString();
               if (var13 != null && !var13.isEmpty()) {
                  String var14 = var13.toLowerCase(Locale.ROOT);
                  if (var14.contains("цена")
                     || var14.contains("price")
                     || var14.contains("стоимость")
                     || var14.contains("купить")) {
                     String var15 = x6CkTN(var13);
                     int var16 = parsePrice(var15);
                     if (var16 > 0) {
                        return var16;
                     }

                     int var8 = WQaQPwzk(var13);
                     if (var8 > 0) {
                        return var8;
                     }
                  }
               }
            }
         }

         String var10 = var0.getName().getString();
         if (var10 != null && (var10.contains("$") || var10.contains("¤"))) {
            int var12 = WQaQPwzk(var10);
            return var12 > 0 ? var12 : parsePrice(x6CkTN(var10));
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean isConfirmTitle(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = stripColors(var0).toLowerCase(Locale.ROOT);
         return var1.contains("подозрительн")
            || var1.contains("подтвер")
            || var1.contains("suspicious")
            || var1.contains("confirm")
            || var1.contains("покупк");
      } else {
         return false;
      }
   }

   public static int parsePrice(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         try {
            String var1 = var0.replaceAll("[\\s,.$¤]", "").trim();
            if (var1.isEmpty()) {
               return -1;
            } else {
               long var2 = Long.parseLong(var1);
               if (var2 > 2147483647L) {
                  return Integer.MAX_VALUE;
               } else {
                  return var2 <= 0L ? -1 : (int)var2;
               }
            }
         } catch (NumberFormatException var4) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static boolean isSearchTitle(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = stripColors(var0).toLowerCase(Locale.ROOT);
         return var1.contains("поиск")
            || var1.contains("search")
            || var1.contains("результат")
            || var1.contains("result")
            || var1.contains("найти")
            || var1.contains("filter");
      } else {
         return false;
      }
   }

   public static boolean isAuctionTitle(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = stripColors(var0).toLowerCase(Locale.ROOT);
         return var1.contains("аукцион")
            || var1.contains("auction")
            || var1.contains("поиск")
            || var1.contains("search")
            || var1.contains("ah ")
            || var1.startsWith("ah")
            || var1.contains("ah-")
            || var1.contains("ah:")
            || var1.contains("market")
            || var1.contains("рынок")
            || var1.contains("лот")
            || var1.contains("listings");
      } else {
         return false;
      }
   }
}
