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

@VaQXV
public final class kOpsaK6ewVhCEG {
   public final uwxDcxudgh moduleManager;

   public kOpsaK6ewVhCEG(uwxDcxudgh var1) {
      this.moduleManager = var1;
   }

   public JsonObject gANhZdukxA8M(Module var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("enabled", var1.isEnabled());
      var2.addProperty("hidden", var1.isHidden());
      var2.addProperty("starred", var1.isStarred());
      var2.add("bind", var1.getBind().toJson());
      JsonObject var3 = new JsonObject();

      for (Setting var5 : var1.getSettings()) {
         if (var5.isPersistent()) {
            var3.add(var5.getName(), var5.toJson());
         }
      }

      var2.add("settings", var3);
      return var2;
   }

   public void load(JsonObject var1) {
      if (var1 != null && var1.has("modules") && var1.get("modules").isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject("modules");

         for (String var4 : var2.keySet()) {
            try {
               JsonElement var5 = var2.get(var4);
               if (var5 != null && var5.isJsonObject()) {
                  this.moduleManager.getByName(var4).ifPresent(var2x -> this.gxkOB5NY7P(var2x, var5.getAsJsonObject()));
               }
            } catch (Exception var6) {
               System.err.println("[Polaris] Skipped corrupt config entry for module '" + var4 + "': " + var6.getMessage());
            }
         }
      }
   }

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("version", 1);
      JsonObject var2 = new JsonObject();

      for (Module var4 : this.moduleManager.getModules()) {
         var2.add(var4.getName(), this.gANhZdukxA8M(var4));
      }

      var1.add("modules", var2);
      return var1;
   }

   public void gxkOB5NY7P(Module var1, JsonObject var2) {
      if (var2 != null) {
         if (var2.has("bind")) {
            try {
               var1.setBind(BGQxgKlDWAZ9mTia.fromJson(var2.get("bind")));
            } catch (Exception var12) {
            }
         }

         if (var2.has("hidden")) {
            try {
               var1.setHidden(var2.get("hidden").getAsBoolean());
            } catch (Exception var11) {
            }
         }

         if (var2.has("starred")) {
            try {
               var1.setStarred(var2.get("starred").getAsBoolean());
            } catch (Exception var10) {
            }
         }

         if (var2.has("settings") && var2.get("settings").isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject("settings");

            for (Setting var5 : var1.getSettings()) {
               JsonElement var6 = var3.get(var5.getName());
               if (var6 != null) {
                  try {
                     var5.fromJson(var6);
                  } catch (Exception var9) {
                  }
               }
            }
         }

         if (var2.has("enabled")) {
            try {
               var1.setEnabled(var2.get("enabled").getAsBoolean());
            } catch (Exception var8) {
            }
         }
      }
   }
}
