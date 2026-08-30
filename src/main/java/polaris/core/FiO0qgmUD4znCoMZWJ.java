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
import org.lwjgl.glfw.GLFW;

@esYAbDw
@Ml5nP
@SRt3sbY
@nGBvL
public final class FiO0qgmUD4znCoMZWJ {
   public FiO0qgmUD4znCoMZWJ() {
   }

   public static String getKeyName(int var0) {
      if (var0 == -1 || var0 < 0) {
         return "None";
      } else if (var0 >= 0 && var0 <= 7) {
         return "M" + (var0 - 0 + 1);
      } else {
         String var1 = GLFW.glfwGetKeyName(var0, -1);
         if (var1 != null && !var1.isBlank()) {
            return var1.toUpperCase(Locale.ROOT);
         } else {
            return var0 >= 290 && var0 <= 314 ? "F" + (var0 - 290 + 1) : String.valueOf(var0);
         }
      }
   }

   public static int getKeyCode(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim().toUpperCase(Locale.ROOT).replace(" ", "_");
         if (var1.startsWith("MOUSE") || var1.startsWith("M")) {
            String var2 = var1.replace("MOUSE", "").replace("M", "");

            try {
               int var6 = Integer.parseInt(var2);
               return 0 + Math.max(0, var6 - 1);
            } catch (NumberFormatException var4) {
            }
         }
         return switch (var1) {
            case "LMB" -> 0;
            case "RMB" -> 1;
            case "MMB" -> 2;
            case "SPACE" -> 32;
            case "TAB" -> 258;
            case "ENTER" -> 257;
            case "SHIFT", "L_SHIFT", "LEFT_SHIFT" -> 340;
            case "R_SHIFT", "RIGHT_SHIFT" -> 344;
            case "CTRL", "CONTROL", "L_CTRL", "LEFT_CONTROL" -> 341;
            case "R_CTRL", "RIGHT_CONTROL" -> 345;
            case "ALT", "L_ALT", "LEFT_ALT" -> 342;
            case "R_ALT", "RIGHT_ALT" -> 346;
            case "NONE" -> -1;
            default -> x7CNuggFgm(var1);
         };
      } else {
         return -1;
      }
   }

   public static int x7CNuggFgm(String var0) {
      if (var0.length() == 1) {
         char var1 = var0.charAt(0);
         if (var1 >= 'A' && var1 <= 'Z') {
            return 65 + (var1 - 65);
         }

         if (var1 >= '0' && var1 <= '9') {
            return 48 + (var1 - 48);
         }
      }

      if (var0.startsWith("F")) {
         try {
            int var3 = Integer.parseInt(var0.substring(1));
            if (var3 >= 1 && var3 <= 25) {
               return 290 + var3 - 1;
            }
         } catch (NumberFormatException var2) {
         }
      }

      return -1;
   }

   public static String[] getAllKeyNames() {
      String[] var0 = new String[69];
      int var1 = 0;

      for (char var2 = 'A'; var2 <= 'Z'; var2++) {
         var0[var1++] = String.valueOf(var2);
      }

      for (int var10 = 0; var10 <= 9; var10++) {
         var0[var1++] = String.valueOf(var10);
      }

      for (int var11 = 1; var11 <= 25; var11++) {
         var0[var1++] = "F" + var11;
      }

      var0[var1++] = "LMB";
      var0[var1++] = "RMB";
      var0[var1++] = "MMB";
      var0[var1++] = "M4";
      var0[var1++] = "M5";
      var0[var1++] = "SPACE";
      var0[var1++] = "SHIFT";
      var0[var1] = "CTRL";
      return var0;
   }
}
