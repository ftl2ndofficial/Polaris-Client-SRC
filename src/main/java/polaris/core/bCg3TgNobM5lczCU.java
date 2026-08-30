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
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@nGBvL
@Ml5nP
public final class bCg3TgNobM5lczCU {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

   public bCg3TgNobM5lczCU() {
   }

   public static Path root() {
      return lOCoq7SFAn.systemDirectory();
   }

   public static void saveStringList(String var0, String var1, List<String> var2) {
      JsonObject var3 = new JsonObject();
      JsonArray var4 = new JsonArray();
      if (var2 != null) {
         for (String var6 : var2) {
            var4.add(var6);
         }
      }

      var3.add(var1, var4);
      write(var0, var3);
   }

   public static String lqBxwJmPlZJ(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.endsWith(".cataclysm")) {
         return var1;
      }

      int var2 = var1.lastIndexOf(46);
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      return var1 + ".cataclysm";
   }

   public static List<String> loadStringList(String var0, String var1) {
      ArrayList var2 = new ArrayList();
      Path var3 = TojewAqa2YTB(var0);
      if (!Files.exists(var3)) {
         return var2;
      }

      try (BufferedReader var4 = Files.newBufferedReader(var3, StandardCharsets.UTF_8)) {
         JsonObject var5 = JsonParser.parseReader(var4).getAsJsonObject();

         for (JsonElement var8 : var5.has(var1) && var5.get(var1).isJsonArray() ? var5.getAsJsonArray(var1) : new JsonArray()) {
            if (var8.isJsonPrimitive()) {
               var2.add(var8.getAsString());
            }
         }
      } catch (Exception var11) {
      }

      return var2;
   }

   public static void write(String var0, JsonObject var1) {
      try {
         Files.createDirectories(root());

         try (BufferedWriter var2 = Files.newBufferedWriter(DxsnBGYN(var0), StandardCharsets.UTF_8)) {
            GSON.toJson(var1, var2);
         }
      } catch (Exception var7) {
      }
   }

   public static Path TojewAqa2YTB(String var0) {
      Path var1 = DxsnBGYN(var0);
      if (Files.exists(var1)) {
         return var1;
      }

      Path var2 = root().resolve(var0);
      if (Files.exists(var2)) {
         return var2;
      }

      Path var3 = lOCoq7SFAn.legacyDirectory().resolve(var0);
      if (Files.exists(var3)) {
         return var3;
      }

      Path var4 = lOCoq7SFAn.legacyDirectory().resolve(cataclysmFile(var0));
      if (Files.exists(var4)) {
         return var4;
      }

      Path var5 = c2qT2BPNZ(var0);
      if (Files.exists(var5)) {
         return var5;
      }

      Path var6 = lOCoq7SFAn.legacyDirectory().resolve(lqBxwJmPlZJ(var0));
      return Files.exists(var6) ? var6 : var1;
   }

   public static JsonObject readObject(String var0) {
      Path var1 = TojewAqa2YTB(var0);
      if (!Files.exists(var1)) {
         return new JsonObject();
      }

      try (BufferedReader var2 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
         JsonElement var3 = JsonParser.parseReader(var2);
         return var3 != null && var3.isJsonObject() ? var3.getAsJsonObject() : new JsonObject();
      } catch (Exception var7) {
         return new JsonObject();
      }
   }

   public static Path c2qT2BPNZ(String var0) {
      return root().resolve(lqBxwJmPlZJ(var0));
   }

   public static Path DxsnBGYN(String var0) {
      return root().resolve(cataclysmFile(var0));
   }

   public static String cataclysmFile(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.endsWith(".polaris")) {
         return var1;
      }

      int var2 = var1.lastIndexOf(46);
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      return var1 + ".polaris";
   }
}
