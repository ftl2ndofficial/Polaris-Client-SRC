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


import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

@nGBvL
@Ml5nP
public final class FdD9LFDooEohwcifNl {
   private static final String[] BIND_NAMES = new String[]{
      "NONE",
      "L MOUSE",
      "R MOUSE",
      "M MOUSE"
   };

   public FdD9LFDooEohwcifNl() {
   }

   public static String keyName(int var0) {
      return switch (var0) {
         case 32 -> "SPACE";
         case 257, 335 -> "ENTER";
         case 258 -> "TAB";
         case 260 -> "INSERT";
         case 261 -> "DELETE";
         case 262 -> "RIGHT";
         case 263 -> "LEFT";
         case 264 -> "DOWN";
         case 265 -> "UP";
         case 266 -> "PAGE UP";
         case 267 -> "PAGE DOWN";
         case 268 -> "HOME";
         case 269 -> "END";
         case 280 -> "CAPS";
         case 340 -> "L SHIFT";
         case 341 -> "L CTRL";
         case 342 -> "L ALT";
         case 344 -> "R SHIFT";
         case 345 -> "R CTRL";
         case 346 -> "R ALT";
         default -> {
            String var1 = GLFW.glfwGetKeyName(var0, -1);
            yield var1 != null && !var1.isBlank() ? var1.toUpperCase() : "KEY " + var0;
         }
      };
   }

   public static String mouseName(int var0) {
      return var0 >= 0 && var0 < BIND_NAMES.length ? BIND_NAMES[var0] : "MOUSE " + (var0 + 1);
   }

   public static boolean shortcutDown() {
      long var0 = MinecraftClient.getInstance().getWindow().getHandle();
      return GLFW.glfwGetKey(var0, 341) == 1 || GLFW.glfwGetKey(var0, 345) == 1 || GLFW.glfwGetKey(var0, 343) == 1 || GLFW.glfwGetKey(var0, 347) == 1;
   }

   public static String get() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.keyboard != null ? var0.keyboard.getClipboard() : "";
   }

   public static void set(String var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.keyboard != null) {
         var1.keyboard.setClipboard(var0 == null ? "" : var0);
      }
   }
}
