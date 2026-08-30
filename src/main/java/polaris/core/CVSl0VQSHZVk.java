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
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

@dtp3NYrM8Z
@Ml5nP
public final class CVSl0VQSHZVk {
   public static final Path FILE = lOCoq7SFAn.rootDirectory().resolve("cosmetics").resolve("adjustments.json");
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

   public CVSl0VQSHZVk() {
   }

   public static boolean save(Map<Integer, float[]> var0) {
      Path var1 = FILE.resolveSibling(FILE.getFileName() + ".tmp");

      try {
         Files.createDirectories(FILE.getParent());
         JsonObject var2 = new JsonObject();

         for (Map.Entry var4 : ((Map<?,?>)var0).entrySet()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("x", ((float[])var4.getValue())[0]);
            var5.addProperty("y", ((float[])var4.getValue())[1]);
            var2.add(String.valueOf(var4.getKey()), var5);
         }

         try (BufferedWriter var11 = Files.newBufferedWriter(var1, StandardCharsets.UTF_8)) {
            GSON.toJson(var2, var11);
         }

         try {
            Files.move(var1, FILE, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(var1, FILE, StandardCopyOption.REPLACE_EXISTING);
         }

         return true;
      } catch (Exception var10) {
         try {
            Files.deleteIfExists(var1);
         } catch (Exception var6) {
         }

         System.err.println("[Polaris] Failed to save cosmetic adjustments: " + var10.getMessage());
         return false;
      }
   }

   public static Map<Integer, float[]> load() {
      HashMap var0 = new HashMap();
      if (!Files.isRegularFile(FILE)) {
         return var0;
      }

      try (BufferedReader var1 = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
         JsonElement var2 = JsonParser.parseReader(var1);
         if (var2 != null && var2.isJsonObject()) {
            for (java.util.Map.Entry var4 : var2.getAsJsonObject().entrySet()) {
               try {
                  int var5 = Integer.parseInt((String)var4.getKey());
                  if (((JsonElement)var4.getValue()).isJsonObject()) {
                     JsonObject var6 = ((JsonElement)var4.getValue()).getAsJsonObject();
                     float var7 = var6.has("x") ? var6.get("x").getAsFloat() : 0.0F;
                     float var8 = var6.has("y") ? var6.get("y").getAsFloat() : 0.0F;
                     var0.put(var5, new float[]{var7, var8});
                  }
               } catch (Exception var10) {
               }
            }

            return var0;
         } else {
            return var0;
         }
      } catch (Exception var12) {
         System.err.println("[Polaris] Failed to load cosmetic adjustments: " + var12.getMessage());
         return var0;
      }
   }
}
