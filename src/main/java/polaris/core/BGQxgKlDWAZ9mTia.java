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


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

@nGBvL
public final class BGQxgKlDWAZ9mTia {
   public final n8tdNl90Tm5sp type;
   public final int code;
   public static final BGQxgKlDWAZ9mTia NONE = new BGQxgKlDWAZ9mTia(n8tdNl90Tm5sp.NONE, -1);

   public BGQxgKlDWAZ9mTia(n8tdNl90Tm5sp var1, int var2) {
      this.type = var1 == null ? n8tdNl90Tm5sp.NONE : var1;
      this.code = var2;
   }

   public static BGQxgKlDWAZ9mTia keyboard(int var0) {
      return var0 < 0 ? NONE : new BGQxgKlDWAZ9mTia(n8tdNl90Tm5sp.KEYBOARD, var0);
   }

   public boolean isDown(long var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.currentScreen != null) {
         return false;
      }

      return switch (this.type) {
         case KEYBOARD -> GLFW.glfwGetKey(var1, this.code) == 1;
         case MOUSE -> GLFW.glfwGetMouseButton(var1, this.code) == 1;
         case NONE -> false;
      };
   }

   public static String RHlsoPdWzd(int var0) {
      String var1 = GLFW.glfwGetKeyName(var0, -1);
      if (var1 != null && !var1.isBlank()) {
         return var1.toUpperCase(Locale.ROOT);
      } else {
         return var0 >= 290 && var0 <= 314 ? "F" + (var0 - 290 + 1) : "KEY " + var0;
      }
   }

   public String getDisplayName() {
      if (!this.isBound()) {
         return "None";
      }

      if (this.type == n8tdNl90Tm5sp.MOUSE) {
         return switch (this.code) {
            case 0 -> "MOUSE 1";
            case 1 -> "MOUSE 2";
            case 2 -> "MOUSE 3";
            default -> "MOUSE " + (this.code + 1);
         };
      } else {
         return switch (this.code) {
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
            default -> RHlsoPdWzd(this.code);
         };
      }
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("type", this.type.name().toLowerCase(Locale.ROOT));
      var1.addProperty("code", this.code);
      var1.addProperty("name", this.getDisplayName());
      return var1;
   }

   public static BGQxgKlDWAZ9mTia fromJson(JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject();
         String var2 = var1.has("type") ? var1.get("type").getAsString() : "none";
         int var3 = var1.has("code") ? var1.get("code").getAsInt() : -1;

         n8tdNl90Tm5sp var4;
         try {
            var4 = n8tdNl90Tm5sp.valueOf(var2.toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var6) {
            var4 = n8tdNl90Tm5sp.NONE;
         }

         return of(var4, var3);
      } else {
         return NONE;
      }
   }

   public int getCode() {
      return this.code;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.type, this.code);
   }

   public boolean isBound() {
      return this.type != n8tdNl90Tm5sp.NONE && this.code >= 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof BGQxgKlDWAZ9mTia var2) ? false : this.code == var2.code && this.type == var2.type;
      }
   }

   public static BGQxgKlDWAZ9mTia of(n8tdNl90Tm5sp var0, int var1) {
      return switch (var0 == null ? n8tdNl90Tm5sp.NONE : var0) {
         case KEYBOARD -> keyboard(var1);
         case MOUSE -> mouse(var1);
         case NONE -> NONE;
      };
   }

   public static BGQxgKlDWAZ9mTia mouse(int var0) {
      return var0 < 0 ? NONE : new BGQxgKlDWAZ9mTia(n8tdNl90Tm5sp.MOUSE, var0);
   }

   public n8tdNl90Tm5sp getType() {
      return this.type;
   }
}
