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
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.Set;

@esYAbDw
@nGBvL
public final class Wvhxn6ldSRHps {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public static final Path FILE = lOCoq7SFAn.rootDirectory().resolve("cosmetics").resolve("equipped.json");

   public Wvhxn6ldSRHps() {
   }

   public static Set<Integer> loadEquippedIds() {
      if (!Files.isRegularFile(FILE)) {
         return new HashSet<>();
      }

      try (BufferedReader var0 = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
         JsonElement var1 = JsonParser.parseReader(var0);
         if (var1 != null && var1.isJsonArray()) {
            HashSet var8 = new HashSet();

            for (JsonElement var4 : var1.getAsJsonArray()) {
               if (var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isNumber()) {
                  var8.add(var4.getAsInt());
               }
            }

            return var8;
         } else {
            return new HashSet<>();
         }
      } catch (Exception var7) {
         System.err.println("[Polaris] Failed to load equipped cosmetics: " + var7.getMessage());
         return new HashSet<>();
      }
   }

   public static boolean saveEquippedIds(Set<Integer> var0) {
      Path var1 = FILE.resolveSibling(FILE.getFileName() + ".tmp");

      try {
         Files.createDirectories(FILE.getParent());
         JsonArray var2 = new JsonArray();

         for (int var4 : var0) {
            var2.add(var4);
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

         System.err.println("[Polaris] Failed to save equipped cosmetics: " + var10.getMessage());
         return false;
      }
   }
}
