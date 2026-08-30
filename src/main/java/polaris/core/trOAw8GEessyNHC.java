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


import org.lwjgl.glfw.GLFW;

@VaQXV
@dtp3NYrM8Z
public final class trOAw8GEessyNHC {
   public trOAw8GEessyNHC() {
   }

   public static String rHTSEgmxIfk(int var0) {
      String var1 = GLFW.glfwGetKeyName(var0, -1);
      if (var1 != null && !var1.isBlank()) {
         return var1.toUpperCase();
      } else {
         return var0 >= 290 && var0 <= 314 ? "F" + (var0 - 290 + 1) : String.valueOf(var0);
      }
   }

   public static String getShortKeyName(BGQxgKlDWAZ9mTia var0) {
      return var0 != null && var0.isBound() ? getShortKeyName(var0.getType(), var0.getCode()) : "N";
   }

   public static String getShortKeyName(n8tdNl90Tm5sp var0, int var1) {
      if (var0 == n8tdNl90Tm5sp.NONE || var1 < 0) {
         return "N";
      }

      if (var0 == n8tdNl90Tm5sp.MOUSE) {
         return switch (var1) {
            case 0 -> "LMB";
            case 1 -> "RMB";
            case 2 -> "MMB";
            default -> "M" + (var1 + 1);
         };
      } else {
         return switch (var1) {
            case 32 -> "SPC";
            case 256 -> "ESC";
            case 257, 335 -> "ENT";
            case 258 -> "TAB";
            case 259 -> "BSPC";
            case 261 -> "DEL";
            case 262 -> "RIGHT";
            case 263 -> "LEFT";
            case 264 -> "DOWN";
            case 265 -> "UP";
            case 340, 344 -> "SHIFT";
            case 341, 345 -> "CTRL";
            case 342, 346 -> "ALT";
            default -> rHTSEgmxIfk(var1);
         };
      }
   }
}
