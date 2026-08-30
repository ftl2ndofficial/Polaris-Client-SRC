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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;

@esYAbDw
@dtp3NYrM8Z
public final class luYp3zjDiXjrEVL {
   public static final String FILE_NAME = "graffiti_wheel.polaris";
   public static final int SLOT_COUNT = 8;
   private static final int[] slots = new int[8];
   public static boolean loaded;

   public luYp3zjDiXjrEVL() {
   }

   public static void setGraffitiId(int var0, int var1) {
      load();
      if (var0 >= 0 && var0 < 8) {
         slots[var0] = var1;
         save();
      }
   }

   public static int getGraffitiId(int var0) {
      load();
      return var0 >= 0 && var0 < 8 ? slots[var0] : 0;
   }

   public static void ensureDefaults() {
      load();
   }

   public static synchronized void save() {
      try {
         JsonObject var0 = new JsonObject();
         JsonArray var1 = new JsonArray();

         for (int var2 = 0; var2 < 8; var2++) {
            var1.add(slots[var2]);
         }

         var0.add("slots", var1);
         bCg3TgNobM5lczCU.write("graffiti_wheel.polaris", var0);
      } catch (Throwable var3) {
      }
   }

   public static synchronized void load() {
      if (!loaded) {
         loaded = true;
         Arrays.fill(slots, 0);

         try {
            JsonObject var0 = bCg3TgNobM5lczCU.readObject("graffiti_wheel.polaris");
            if (var0.has("slots") && var0.get("slots").isJsonArray()) {
               JsonArray var1 = var0.getAsJsonArray("slots");

               for (int var2 = 0; var2 < Math.min(8, var1.size()); var2++) {
                  JsonElement var3 = var1.get(var2);
                  if (var3 != null && var3.isJsonPrimitive()) {
                     slots[var2] = var3.getAsInt();
                  }
               }
            }
         } catch (Throwable var4) {
         }
      }
   }
}
