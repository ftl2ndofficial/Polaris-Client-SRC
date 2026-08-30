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
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;

@VaQXV
@SRt3sbY
@esYAbDw
public final class fxR1msAm9BAe7 {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public static final Path FILE = FabricLoader.getInstance()
      .getGameDir()
      .resolve("Polaris")
      .resolve("clickguinew")
      .resolve("menu.json");

   public fxR1msAm9BAe7() {
   }

   public static JsonArray getArray(String var0) {
      JsonObject var1 = load();
      return var1.has(var0) && var1.get(var0).isJsonArray() ? var1.get(var0).getAsJsonArray() : null;
   }

   public static String getString(String var0, String var1) {
      JsonObject var2 = load();
      return var2.has(var0) ? var2.get(var0).getAsString() : var1;
   }

   public static JsonObject load() {
      try {
         if (Files.exists(FILE)) {
            JsonObject var0 = (JsonObject)GSON.fromJson(Files.readString(FILE, StandardCharsets.UTF_8), JsonObject.class);
            return var0 == null ? new JsonObject() : var0;
         }
      } catch (IOException | JsonParseException var1) {
      }

      return new JsonObject();
   }

   public static float getFloat(String var0, float var1) {
      JsonObject var2 = load();
      return var2.has(var0) ? var2.get(var0).getAsFloat() : var1;
   }

   public static boolean getBoolean(String var0, boolean var1) {
      JsonObject var2 = load();
      return var2.has(var0) ? var2.get(var0).getAsBoolean() : var1;
   }

   public static int getInt(String var0, int var1) {
      JsonObject var2 = load();
      return var2.has(var0) ? var2.get(var0).getAsInt() : var1;
   }

   public static void save(Consumer<JsonObject> var0) {
      JsonObject var1 = load();
      var0.accept(var1);

      try {
         Files.createDirectories(FILE.getParent());
         Files.writeString(FILE, GSON.toJson(var1), StandardCharsets.UTF_8);
      } catch (IOException var3) {
      }
   }
}
