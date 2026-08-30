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
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.loader.api.FabricLoader;

@Ml5nP
@nGBvL
public final class zQsh1fBS3nSRl {
   public static final zQsh1fBS3nSRl INSTANCE = new zQsh1fBS3nSRl();
   public final AtomicBoolean savePending = new AtomicBoolean();
   public static final long SAVE_DEBOUNCE_MS = 120L;
   public volatile boolean loaded;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public volatile JsonObject pendingSnapshot;
   public static final ScheduledExecutorService SAVE_EXEC = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "AutoBuy-Save");
      var1.setDaemon(true);
      return var1;
   });

   public zQsh1fBS3nSRl() {
   }

   public void setBuyPrice(AuctionItem var1, int var2) {
      if (var1 != null) {
         var1.setBuyPrice(var2);
         this.scheduleSave();
      }
   }

   public static zQsh1fBS3nSRl get() {
      return INSTANCE;
   }

   public List<AuctionItem> enabledItems(String var1) {
      this.ensureLoaded();
      List var2 = var1 != null && !var1.isBlank() ? OpCLrtBvybkRQGtv.forServer(var1) : OpCLrtBvybkRQGtv.all();
      ArrayList var3 = new ArrayList();

      for (AuctionItem var5 : (java.util.List<AuctionItem>)(java.util.List<?>)var2) {
         if (var5.isEnabled()) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public void setEnabled(AuctionItem var1, boolean var2) {
      if (var1 != null) {
         var1.setEnabled(var2);
         this.scheduleSave();
      }
   }

   public void scheduleSave() {
      this.pendingSnapshot = this.OmQ2H5byipGL();
      if (this.savePending.compareAndSet(false, true)) {
         SAVE_EXEC.schedule(() -> {
            this.savePending.set(false);
            JsonObject var1 = this.pendingSnapshot;
            if (var1 != null) {
               this.v4XJmsaho(var1);
            }
         }, 120L, TimeUnit.MILLISECONDS);
      }
   }

   public void setParseResult(AuctionItem var1, int var2, int var3) {
      if (var1 != null) {
         var1.setParsedPrice(var2);
         var1.setBuyPrice(var3);
         this.scheduleSave();
      }
   }

   public void enableAll() {
      this.enableAll(null);
   }

   public List<AuctionItem> itemsForServer(String var1) {
      this.ensureLoaded();
      return OpCLrtBvybkRQGtv.forServer(var1);
   }

   public void v4XJmsaho(JsonObject var1) {
      try {
         Path var2 = SiqwuVWXevkk();
         Files.createDirectories(var2.getParent());

         try (BufferedWriter var3 = Files.newBufferedWriter(var2, StandardCharsets.UTF_8)) {
            GSON.toJson(var1, var3);
         }
      } catch (Exception var8) {
         System.err.println("[Polaris] AutoBuy save failed: " + var8);
      }
   }

   public AuctionItem findByName(String var1) {
      return this.findByName(var1, null);
   }

   public void disableAll() {
      this.disableAll(null);
   }

   public void toggle(AuctionItem var1) {
      if (var1 != null) {
         var1.setEnabled(!var1.isEnabled());
         this.scheduleSave();
      }
   }

   public JsonObject OmQ2H5byipGL() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();

      for (AuctionItem var4 : OpCLrtBvybkRQGtv.all()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("enabled", var4.isEnabled());
         var5.addProperty("buyPrice", var4.getBuyPrice());
         var5.addProperty("parsedPrice", var4.getParsedPrice());
         var5.addProperty("minQty", var4.getMinQty());
         var2.add(var4.getId(), var5);
      }

      var1.add("items", var2);
      return var1;
   }

   public void setParsedPrice(AuctionItem var1, int var2) {
      if (var1 != null) {
         var1.setParsedPrice(var2);
         this.scheduleSave();
      }
   }

   public void enableAll(String var1) {
      for (AuctionItem var3 : this.ezmcUMf(var1)) {
         var3.setEnabled(true);
      }

      this.scheduleSave();
   }

   public int enabledCount(String var1) {
      int var2 = 0;

      for (AuctionItem var4 : this.ezmcUMf(var1)) {
         if (var4.isEnabled()) {
            var2++;
         }
      }

      return var2;
   }

   public AuctionItem findByName(String var1, String var2) {
      this.ensureLoaded();
      if (var1 == null) {
         return null;
      }

      String var3 = AuctionItem.normalizeKey(var1);
      List var4 = var2 != null && !var2.isBlank() ? OpCLrtBvybkRQGtv.forServer(var2) : OpCLrtBvybkRQGtv.all();
      AuctionItem var5 = null;
      AuctionItem var6 = null;
      int var7 = 0;

      for (AuctionItem var9 : (java.util.List<AuctionItem>)(java.util.List<?>)var4) {
         if (var9.getId().equals(var3)) {
            var5 = var9;
            break;
         }

         int var10 = var9.matchScore(var1);
         if (var10 > var7) {
            var7 = var10;
            var6 = var9;
         }
      }

      return var5 != null ? var5 : var6;
   }

   public List<AuctionItem> allItems() {
      this.ensureLoaded();
      return OpCLrtBvybkRQGtv.all();
   }

   public List<AuctionItem> ezmcUMf(String var1) {
      this.ensureLoaded();
      return var1 != null && !var1.isBlank() ? OpCLrtBvybkRQGtv.forServer(var1) : OpCLrtBvybkRQGtv.all();
   }

   public static Path SiqwuVWXevkk() {
      return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve("system").resolve("autobuy-catalog.json");
   }

   public List<AuctionItem> enabledItems() {
      return this.enabledItems(null);
   }

   public List<AuctionItem> byCategory(AuctionCategory var1) {
      this.ensureLoaded();
      return OpCLrtBvybkRQGtv.byCategory(var1);
   }

   public void setMinQty(AuctionItem var1, int var2) {
      if (var1 != null) {
         var1.setMinQty(var2);
         this.scheduleSave();
      }
   }

   public synchronized void ensureLoaded() {
      if (!this.loaded) {
         this.loaded = true;
         OpCLrtBvybkRQGtv.all();
         this.load();
      }
   }

   public int enabledCount() {
      return this.enabledCount(null);
   }

   public synchronized void load() {
      Path var1 = SiqwuVWXevkk();
      if (Files.isRegularFile(var1)) {
         try (BufferedReader var2 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
            JsonElement var3 = JsonParser.parseReader(var2);
            if (var3 != null && var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               if (var4.has("items") && var4.get("items").isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject("items");

                  for (AuctionItem var7 : OpCLrtBvybkRQGtv.all()) {
                     JsonElement var8 = var5.get(var7.getId());
                     if (var8 == null || !var8.isJsonObject()) {
                        var8 = var5.get(var7.getName());
                     }

                     if (var8 != null && var8.isJsonObject()) {
                        JsonObject var9 = var8.getAsJsonObject();
                        if (var9.has("enabled")) {
                           var7.setEnabled(var9.get("enabled").getAsBoolean());
                        }

                        if (var9.has("buyPrice")) {
                           var7.setBuyPrice(var9.get("buyPrice").getAsInt());
                        }

                        if (var9.has("parsedPrice")) {
                           var7.setParsedPrice(var9.get("parsedPrice").getAsInt());
                        }

                        if (var9.has("minQty")) {
                           var7.setMinQty(var9.get("minQty").getAsInt());
                        }
                     }
                  }
               }
            }
         } catch (Exception var12) {
         }
      }
   }

   public void disableAll(String var1) {
      for (AuctionItem var3 : this.ezmcUMf(var1)) {
         var3.setEnabled(false);
      }

      this.scheduleSave();
   }

   public synchronized void save() {
      this.v4XJmsaho(this.OmQ2H5byipGL());
   }

   public List<AuctionItem> byCategoryForServer(AuctionCategory var1, String var2) {
      this.ensureLoaded();
      return OpCLrtBvybkRQGtv.byCategoryForServer(var1, var2);
   }
}
