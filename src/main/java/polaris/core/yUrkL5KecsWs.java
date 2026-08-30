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


import net.minecraft.text.Text;
import net.minecraft.text.MutableText;

@VaQXV
public class yUrkL5KecsWs {
   public static Text WbiA4tU8xWd(String var0, int var1, int var2, boolean var3) {
      MutableText var4 = Text.empty();
      int var5 = Math.max(1, var0.length() - 1);

      for (int var6 = 0; var6 < var0.length(); var6++) {
         float var7 = (float)var6 / var5;
         int var8 = D6j7CXApuSfTU.interpolateColor(var1, var2, var7);
         var4.append(Text.literal(String.valueOf(var0.charAt(var6))).styled(var2x -> var2x.withColor(var8).withBold(var3)));
      }

      return var4;
   }

   public static Text applyPredefinedGradient(String var0, String var1, boolean var2) {
      String var3 = var1 == null ? "" : var1.toLowerCase();

      return (Text)(switch (var3) {
         case "red_blue" -> applyGradient(
            var0, BUUL8uKXlvjO.HALF_SPLIT, D6j7CXApuSfTU.red, D6j7CXApuSfTU.toColor("#0000FF"), var2
         );
         case "green_purple" -> applyGradient(
            var0, BUUL8uKXlvjO.HALF_SPLIT, D6j7CXApuSfTU.green, D6j7CXApuSfTU.toColor("#800080"), var2
         );
         case "yellow_cyan" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.yellow, D6j7CXApuSfTU.toColor("#00FFFF"), var2
         );
         case "orange_magenta" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.orange, D6j7CXApuSfTU.toColor("#FF00FF"), var2
         );
         case "astolfo" -> applyGradient(var0, BUUL8uKXlvjO.ASTOLFO, 0, 0, var2);
         case "blue_green_fade" -> applyGradient(
            var0, BUUL8uKXlvjO.TWO_COLOR_FADE, D6j7CXApuSfTU.toColor("#0000FF"), D6j7CXApuSfTU.green, var2
         );
         case "purple_red_fade" -> applyGradient(
            var0, BUUL8uKXlvjO.TWO_COLOR_FADE, D6j7CXApuSfTU.toColor("#800080"), D6j7CXApuSfTU.red, var2
         );
         case "cyan_orange_fade" -> applyGradient(
            var0, BUUL8uKXlvjO.TWO_COLOR_FADE, D6j7CXApuSfTU.toColor("#00FFFF"), D6j7CXApuSfTU.orange, var2
         );
         case "white_black" -> applyGradient(var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.colorForTextWhite$(), D6j7CXApuSfTU.colorForRectsBlack$(), var2);
         case "custom_purple" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.colorForTextCustom$(), D6j7CXApuSfTU.colorForRectsCustom$(), var2
         );
         case "black_light_purple" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.colorForRectsBlack$(), D6j7CXApuSfTU.toColor("#DA70D6"), var2
         );
         case "dark_red_bright_red" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.toColor("#8B0000"), D6j7CXApuSfTU.red, var2
         );
         case "dark_red" -> applyGradient(
            var0,
            BUUL8uKXlvjO.HALF_SPLIT,
            D6j7CXApuSfTU.toColor("#8B0000"),
            D6j7CXApuSfTU.toColor("#8B0000"),
            var2
         );
         case "red_white" -> applyGradient(var0, BUUL8uKXlvjO.HALF_SPLIT, D6j7CXApuSfTU.red, D6j7CXApuSfTU.colorForTextWhite$(), var2);
         case "purple_bright_pink" -> applyGradient(
            var0,
            BUUL8uKXlvjO.FULL_GRADIENT,
            D6j7CXApuSfTU.toColor("#800080"),
            D6j7CXApuSfTU.toColor("#FF69B4"),
            var2
         );
         case "pink_dark_pink" -> applyGradient(
            var0,
            BUUL8uKXlvjO.FULL_GRADIENT,
            D6j7CXApuSfTU.toColor("#FFC1CC"),
            D6j7CXApuSfTU.toColor("#C71585"),
            var2
         );
         case "bright_red" -> applyGradient(var0, BUUL8uKXlvjO.HALF_SPLIT, D6j7CXApuSfTU.red, D6j7CXApuSfTU.red, var2);
         case "dark_green_bright_green" -> applyGradient(
            var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.toColor("#006400"), D6j7CXApuSfTU.green, var2
         );
         case "red_orange" -> applyGradient(var0, BUUL8uKXlvjO.FULL_GRADIENT, D6j7CXApuSfTU.red, D6j7CXApuSfTU.orange, var2);
         case "turquoise_blue" -> applyGradient(
            var0,
            BUUL8uKXlvjO.FULL_GRADIENT,
            D6j7CXApuSfTU.toColor("#40E0D0"),
            D6j7CXApuSfTU.toColor("#0000FF"),
            var2
         );
         default -> Text.literal(var0 == null ? "" : var0)
            .styled(var1x -> var1x.withColor(D6j7CXApuSfTU.colorForTextWhite$()).withBold(var2));
      });
   }

   public static Text applyGradient(String var0, BUUL8uKXlvjO var1, int var2, int var3, boolean var4) {
      String var5 = var0 == null ? "" : var0;

      return switch (var1) {
         case HALF_SPLIT -> slHBsgxg4k(var5, var2, var3, var4);
         case TWO_COLOR_FADE -> lJOfZN(var5, var2, var3, var4);
         case ASTOLFO -> FltTfV(var5, var4);
         case FULL_GRADIENT -> WbiA4tU8xWd(var5, var2, var3, var4);
      };
   }

   public static Text FltTfV(String var0, boolean var1) {
      MutableText var2 = Text.empty();

      for (int var3 = 0; var3 < var0.length(); var3++) {
         int var4 = D6j7CXApuSfTU.astolfo(10, var3, 0.7F, 0.7F, 1.0F);
         var2.append(Text.literal(String.valueOf(var0.charAt(var3))).styled(var2x -> var2x.withColor(var4).withBold(var1)));
      }

      return var2;
   }

   public static Text slHBsgxg4k(String var0, int var1, int var2, boolean var3) {
      MutableText var4 = Text.empty();
      int var5 = var0.length() / 2;

      for (int var6 = 0; var6 < var0.length(); var6++) {
         int var7 = var6 < var5 ? var1 : var2;
         var4.append(Text.literal(String.valueOf(var0.charAt(var6))).styled(var2x -> var2x.withColor(var7).withBold(var3)));
      }

      return var4;
   }

   public static Text lJOfZN(String var0, int var1, int var2, boolean var3) {
      MutableText var4 = Text.empty();
      int var5 = Math.max(1, var0.length() - 1);

      for (int var6 = 0; var6 < var0.length(); var6++) {
         float var7 = (float)var6 / var5;
         int var8 = D6j7CXApuSfTU.interpolate(var1, var2, var7);
         var4.append(Text.literal(String.valueOf(var0.charAt(var6))).styled(var2x -> var2x.withColor(var8).withBold(var3)));
      }

      return var4;
   }
}
