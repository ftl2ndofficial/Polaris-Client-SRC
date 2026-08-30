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
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

@esYAbDw
@Ml5nP
@nGBvL
public class sfL6xibv4UQYGUbm {
   public final Gson gson;
   public final List<uCWmlWc42A3G9H> targets = new ArrayList<>();
   public static final sfL6xibv4UQYGUbm INSTANCE = new sfL6xibv4UQYGUbm();
   public boolean loaded;

   public sfL6xibv4UQYGUbm() {
      this.gson = new GsonBuilder().setPrettyPrinting().create();
      this.loaded = false;
   }

   public static boolean PlPgkvdMZev(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      return var3 != null && !var3.isJsonNull() ? var3.getAsBoolean() : var2;
   }

   public static int i02lzb(JsonObject var0, String var1, int var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      return var3 != null && !var3.isJsonNull() ? var3.getAsInt() : var2;
   }

   public synchronized void save() {
      Path var1 = this.tnqeYRWYcJY();

      try {
         if (var1.getParent() != null) {
            Files.createDirectories(var1.getParent());
         }

         JsonArray var2 = new JsonArray();

         for (uCWmlWc42A3G9H var4 : this.targets) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("item", Registries.ITEM.getId(var4.getStack().getItem()).toString());
            var5.addProperty("name", var4.getName());
            var5.addProperty("enabled", var4.isEnabled());
            var5.addProperty("price", var4.getPriceText());
            var5.addProperty("minCount", var4.getMinCount());
            var5.addProperty("minDurability", var4.getMinDurability());
            var5.addProperty("sellPrice", var4.getSellPriceText());
            var5.addProperty("sellLotSize", var4.getSellLotSize());
            var5.addProperty("buyThorns", var4.isBuyThorns());
            var5.addProperty("onlyOriginal", var4.isOnlyOriginal());
            var2.add(var5);
         }

         Files.writeString(var1, this.gson.toJson(var2), StandardCharsets.UTF_8);
      } catch (IOException var6) {
      }
   }

   public uCWmlWc42A3G9H ensureTarget(AuctionItem var1) {
      if (var1 == null) {
         return null;
      }

      uCWmlWc42A3G9H var2 = this.findByName(var1.getName());
      if (var2 != null) {
         return var2;
      }

      uCWmlWc42A3G9H var3 = new uCWmlWc42A3G9H(
         var1.createIcon(), var1.getName(), false, uCWmlWc42A3G9H.money(var1.getBuyPrice()), Math.max(1, var1.getMinQty()), 0
      );
      this.addTarget(var3);
      return var3;
   }

   public void removeTarget(uCWmlWc42A3G9H var1) {
      if (!this.loaded) {
         this.load();
      }

      this.targets.remove(var1);
      this.save();
   }

   public static String uIlWAaOEAKhO(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && !var2.isJsonNull() ? var2.getAsString() : "";
   }

   public Path tnqeYRWYcJY() {
      return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve("system").resolve("autobuy.json");
   }

   public synchronized void load() {
      if (!this.loaded) {
         Path var1 = this.tnqeYRWYcJY();

         try {
            if (!Files.isRegularFile(var1)) {
               this.loaded = true;
               return;
            }

            String var2 = Files.readString(var1, StandardCharsets.UTF_8);
            if (var2 == null || var2.isBlank()) {
               this.loaded = true;
               return;
            }

            JsonElement var3 = (JsonElement)this.gson.fromJson(var2, JsonElement.class);
            if (var3 == null || !var3.isJsonArray()) {
               this.loaded = true;
               return;
            }

            this.targets.clear();

            for (JsonElement var5 : var3.getAsJsonArray()) {
               if (var5.isJsonObject()) {
                  JsonObject var6 = var5.getAsJsonObject();
                  String var7 = uIlWAaOEAKhO(var6, "item");
                  String var8 = uIlWAaOEAKhO(var6, "name");
                  if (!var7.isBlank() || !var8.isBlank()) {
                     AuctionItem var9 = OpCLrtBvybkRQGtv.all()
                        .stream()
                        .filter(var2x -> var2x.getName().equalsIgnoreCase(var8) || var2x.getId().equalsIgnoreCase(var7))
                        .findFirst()
                        .orElse(null);
                     ItemStack var10 = var9 != null ? var9.createIcon() : ItemStack.EMPTY;
                     if (var10.isEmpty() && !var7.isBlank()) {
                        Identifier var11 = Identifier.tryParse(var7);
                        if (var11 != null) {
                           Item var12 = (Item)Registries.ITEM.get(var11);
                           if (var12 != null && var12 != Items.AIR) {
                              var10 = var12.getDefaultStack();
                           }
                        }
                     }

                     if (!var10.isEmpty()) {
                        uCWmlWc42A3G9H var14 = new uCWmlWc42A3G9H(
                           var10,
                           uIlWAaOEAKhO(var6, "name"),
                           PlPgkvdMZev(var6, "enabled", true),
                           uIlWAaOEAKhO(var6, "price"),
                           i02lzb(var6, "minCount", 1),
                           i02lzb(var6, "minDurability", 0)
                        );
                        var14.setSellPriceText(uIlWAaOEAKhO(var6, "sellPrice"));
                        var14.setSellLotSize(i02lzb(var6, "sellLotSize", var10.getMaxCount()));
                        var14.setBuyThorns(PlPgkvdMZev(var6, "buyThorns", false));
                        var14.setOnlyOriginal(PlPgkvdMZev(var6, "onlyOriginal", false));
                        if (this.targets.stream().noneMatch(var1x -> var1x.equalParameters(var14))) {
                           this.targets.add(var14);
                        }
                     }
                  }
               }
            }

            this.loaded = true;
         } catch (Exception var13) {
            this.loaded = true;
         }
      }
   }

   public void addTarget(uCWmlWc42A3G9H var1) {
      if (!this.loaded) {
         this.load();
      }

      this.targets.add(var1);
      this.save();
   }

   public uCWmlWc42A3G9H findByName(String var1) {
      if (!this.loaded) {
         this.load();
      }

      if (var1 != null && !var1.isBlank()) {
         for (uCWmlWc42A3G9H var3 : this.targets) {
            if (var3.getName().equalsIgnoreCase(var1)) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public List<uCWmlWc42A3G9H> getTargets() {
      if (!this.loaded) {
         this.load();
      }

      return this.targets;
   }
}
