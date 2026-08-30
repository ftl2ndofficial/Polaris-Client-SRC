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


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@SRt3sbY
@nGBvL
public final class DuAx9JfEtTy {
   public static final DuAx9JfEtTy INSTANCE = new DuAx9JfEtTy();
   public boolean loaded;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

   public DuAx9JfEtTy() {
   }

   public synchronized void save() {
      try {
         Path var1 = this.path();
         Files.createDirectories(var1.getParent());
         JsonArray var2 = new JsonArray();

         for (psINzlTMyj4mh var4 : cnJNclGgcxmgtD.all()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("name", var4.getName());
            var5.addProperty("active", var4.isEnabled());
            var5.addProperty("count", var4.getCount());
            var5.addProperty("scan", var4.isScanPages());
            var2.add(var5);
         }

         Files.writeString(var1, GSON.toJson(var2), StandardCharsets.UTF_8);
      } catch (Exception var6) {
      }
   }

   public Path path() {
      return Path.of("Polaris", "system", "collect.json");
   }

   public synchronized void load() {
      this.loaded = true;

      try {
         Path var1 = this.path();
         if (!Files.exists(var1)) {
            return;
         }

         JsonArray var2 = (JsonArray)GSON.fromJson(Files.readString(var1, StandardCharsets.UTF_8), JsonArray.class);
         if (var2 == null) {
            return;
         }

         for (int var3 = 0; var3 < var2.size(); var3++) {
            JsonObject var4 = var2.get(var3).getAsJsonObject();
            String var5 = var4.has("name") ? var4.get("name").getAsString() : "";

            for (psINzlTMyj4mh var7 : cnJNclGgcxmgtD.all()) {
               if (var7.getName().equals(var5)) {
                  if (var4.has("active")) {
                     var7.setEnabled(var4.get("active").getAsBoolean());
                  }

                  if (var4.has("count")) {
                     var7.setCount(var4.get("count").getAsInt());
                  }

                  if (var4.has("scan")) {
                     var7.setScanPages(var4.get("scan").getAsBoolean());
                  }
               }
            }
         }
      } catch (Exception var8) {
      }
   }

   public synchronized void ensureLoaded() {
      if (!this.loaded) {
         this.load();
      }
   }
}
