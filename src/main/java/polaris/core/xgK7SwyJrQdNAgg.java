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
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@esYAbDw
@SRt3sbY
@dtp3NYrM8Z
public final class xgK7SwyJrQdNAgg {
   public static boolean loaded = false;
   public static final Path FILE = lOCoq7SFAn.rootDirectory().resolve("cosmetics").resolve("sync.json");
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public static String url = "wss://cosmetic-9ase.onrender.com/ws";
   public static final String DEFAULT_URL = "wss://cosmetic-9ase.onrender.com/ws";
   public static String token = "";
   public static boolean enabled = true;

   public xgK7SwyJrQdNAgg() {
   }

   public static synchronized boolean enabled() {
      load();
      return enabled && !url().isEmpty();
   }

   public static boolean jGSyFOU(JsonObject var0) {
      if (!var0.has("url")) {
         return true;
      }

      String var1 = var0.get("url").getAsString();
      return var1 == null || var1.isBlank();
   }

   public static synchronized void setToken(String var0) {
      load();
      token = var0 == null ? "" : var0.trim();
      save();
   }

   public static synchronized String token() {
      load();
      return token == null ? "" : token.trim();
   }

   public static String x6LvzZ(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = token();
         if (!var1.isEmpty() && !var0.contains("token=")) {
            var0 = var0 + (var0.contains("?") ? "&" : "?") + "token=" + URLEncoder.encode(var1, StandardCharsets.UTF_8);
         }

         return var0;
      } else {
         return "";
      }
   }

   public static String cQKwWITra(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.trim();
         if (var1.startsWith("https://")) {
            var1 = "wss://" + var1.substring(8);
         } else if (var1.startsWith("http://")) {
            var1 = "ws://" + var1.substring(7);
         }

         if (!var1.contains("?")) {
            try {
               URI var2 = URI.create(var1);
               String var3 = var2.getPath();
               if (var3 == null || var3.isEmpty() || "/".equals(var3)) {
                  var1 = var1.replaceAll("/$", "") + "/ws";
               }
            } catch (Exception var4) {
            }
         }

         return var1;
      } else {
         return "";
      }
   }

   public static synchronized String url() {
      load();
      return url == null ? "" : url.trim();
   }

   public static synchronized void setUrl(String var0) {
      load();
      url = var0 == null ? "" : var0.trim();
      save();
   }

   public static String resolveHttpPresenceUrl() {
      String var0 = url();
      if (var0.isEmpty()) {
         return "";
      }

      String var1 = var0.trim();
      if (var1.startsWith("wss://")) {
         var1 = "https://" + var1.substring(6);
      } else if (var1.startsWith("ws://")) {
         var1 = "http://" + var1.substring(5);
      } else if (!var1.startsWith("http://") && !var1.startsWith("https://")) {
         var1 = "https://" + var1;
      }

      try {
         URI var2 = URI.create(var1);
         String var3 = var2.getPath() == null ? "" : var2.getPath();
         if (var3.endsWith("/ws")) {
            var3 = var3.substring(0, var3.length() - 3) + "/v1/presence";
         } else if (var3.isEmpty() || "/".equals(var3)) {
            var3 = "/v1/presence";
         } else if (!var3.contains("presence")) {
            var3 = var3.replaceAll("/$", "") + "/v1/presence";
         }

         String var4 = var2.getScheme() + "://" + var2.getHost() + (var2.getPort() > 0 ? ":" + var2.getPort() : "") + var3;
         return x6LvzZ(var4);
      } catch (Exception var5) {
         return x6LvzZ(var1.replaceAll("/ws/?$", "") + "/v1/presence");
      }
   }

   public static String resolveWsUrl() {
      return x6LvzZ(cQKwWITra(url()));
   }

   public static synchronized void setEnabled(boolean var0) {
      load();
      enabled = var0;
      save();
   }

   public static synchronized void save() {
      try {
         Files.createDirectories(FILE.getParent());
         JsonObject var0 = new JsonObject();
         var0.addProperty("url", url == null ? "" : url);
         var0.addProperty("token", token == null ? "" : token);
         var0.addProperty("enabled", enabled);

         try (BufferedWriter var1 = Files.newBufferedWriter(FILE, StandardCharsets.UTF_8)) {
            GSON.toJson(var0, var1);
         }
      } catch (Exception var6) {
         System.err.println("[PolarisSync] Failed to save sync.json: " + var6.getMessage());
      }
   }

   public static synchronized void load() {
      if (!loaded) {
         loaded = true;
         url = "wss://cosmetic-9ase.onrender.com/ws";
         token = "";
         enabled = true;
         if (!Files.isRegularFile(FILE)) {
            save();
         } else {
            try (BufferedReader var0 = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
               JsonObject var1 = JsonParser.parseReader(var0).getAsJsonObject();
               if (var1.has("url")) {
                  String var2 = var1.get("url").getAsString();
                  url = var2 != null && !var2.isBlank() ? var2.trim() : "wss://cosmetic-9ase.onrender.com/ws";
               }

               if (var1.has("token")) {
                  token = var1.get("token").getAsString();
               }

               if (var1.has("enabled")) {
                  enabled = var1.get("enabled").getAsBoolean();
               }

               if (jGSyFOU(var1) && !"wss://cosmetic-9ase.onrender.com/ws".isEmpty()) {
                  save();
               }
            } catch (Exception var5) {
               System.err.println("[PolarisSync] Failed to load sync.json: " + var5.getMessage());
            }
         }
      }
   }
}
