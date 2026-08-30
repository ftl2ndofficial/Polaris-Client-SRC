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
import java.util.List;

@VaQXV
@SRt3sbY
@esYAbDw
public final class xl5NvoWTDXoeaeC {
   public static boolean loaded = false;
   public static final String FILE_NAME = "emotes_wheel.polaris";
   public static final int SLOT_COUNT = 8;
   private static final int[] slots = new int[8];

   public xl5NvoWTDXoeaeC() {
   }

   public static synchronized void load() {
      if (!loaded) {
         loaded = true;
         Arrays.fill(slots, 0);

         try {
            JsonObject var0 = bCg3TgNobM5lczCU.readObject("emotes_wheel.polaris");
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

   public static void ensureDefaults() {
      load();
      List var0 = xj337zvDgI.getInstance().listSorted();
      if (!var0.isEmpty()) {
         boolean var1 = false;
         int var2 = 0;

         for (int var3 = 0; var3 < 8; var3++) {
            if (slots[var3] <= 0 || xj337zvDgI.getInstance().getEmote(slots[var3]) == null) {
               if (var2 >= var0.size()) {
                  break;
               }

               slots[var3] = ((uETVm9trR2qX1)var0.get(var2++)).id();
               var1 = true;
            }
         }

         if (var1) {
            save();
         }
      }
   }

   public static void setEmoteId(int var0, int var1) {
      load();
      if (var0 >= 0 && var0 < 8) {
         slots[var0] = var1;
         save();
      }
   }

   public static int[] getSlots() {
      load();
      return (int[])slots.clone();
   }

   public static synchronized void save() {
      try {
         JsonObject var0 = new JsonObject();
         JsonArray var1 = new JsonArray();

         for (int var2 = 0; var2 < 8; var2++) {
            var1.add(slots[var2]);
         }

         var0.add("slots", var1);
         bCg3TgNobM5lczCU.write("emotes_wheel.polaris", var0);
      } catch (Throwable var3) {
      }
   }

   public static int getEmoteId(int var0) {
      load();
      return var0 >= 0 && var0 < 8 ? slots[var0] : 0;
   }
}
