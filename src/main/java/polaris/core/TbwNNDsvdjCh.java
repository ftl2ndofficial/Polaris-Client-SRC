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
import java.awt.Color;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

@VaQXV
@SRt3sbY
@esYAbDw
public final class TbwNNDsvdjCh {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

   public TbwNNDsvdjCh() {
   }

   public static void saveCustoms(List<Y94RGUqEsnEYi22n> var0) {
      Path var1 = customsPath();

      try {
         Files.createDirectories(var1.getParent());
         JsonObject var2 = new JsonObject();
         JsonArray var3 = new JsonArray();

         for (Y94RGUqEsnEYi22n var5 : var0) {
            if (var5 != null && !var5.builtIn()) {
               var3.add(HGEbaItJlbjD(var5));
            }
         }

         var2.add("presets", var3);

         try (BufferedWriter var10 = Files.newBufferedWriter(var1)) {
            GSON.toJson(var2, var10);
         }
      } catch (Exception var9) {
      }
   }

   public static List<Y94RGUqEsnEYi22n> loadCustoms() {
      Path var0 = customsPath();
      if (!Files.isRegularFile(var0)) {
         return List.of();
      }

      try (BufferedReader var1 = Files.newBufferedReader(var0)) {
         JsonObject var2 = (JsonObject)GSON.fromJson(var1, JsonObject.class);
         if (var2 != null && var2.has("presets")) {
            JsonArray var11 = var2.getAsJsonArray("presets");
            ArrayList var4 = new ArrayList();

            for (JsonElement var6 : var11) {
               if (var6.isJsonObject()) {
                  Y94RGUqEsnEYi22n var7 = BKCuom4Net(var6.getAsJsonObject());
                  if (var7 != null) {
                     var4.add(var7);
                  }
               }
            }

            return var4;
         } else {
            return List.of();
         }
      } catch (Exception var10) {
         return List.of();
      }
   }

   public static JsonObject HGEbaItJlbjD(Y94RGUqEsnEYi22n var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", var0.id());
      var1.addProperty("name", var0.name());
      B1FkJBSGtXLmHCn6nG var2 = var0.state();
      var1.addProperty("accent", var2.accent.getRGB() & 16777215);
      var1.addProperty("background", var2.background.getRGB() & 16777215);
      var1.addProperty("style", var2.style.name());
      var1.addProperty("blurRadius", var2.blurRadius);
      var1.addProperty("opacity", var2.opacity);
      var1.addProperty("rounding", var2.rounding);
      var1.addProperty("glassStrength", var2.glassStrength);
      var1.addProperty("glassDistortion", var2.glassDistortion);
      var1.addProperty("shine", var2.shine);
      var1.addProperty("shineIntensity", var2.shineIntensity);
      return var1;
   }

   public static Y94RGUqEsnEYi22n BKCuom4Net(JsonObject var0) {
      try {
         String var1 = var0.has("id") ? var0.get("id").getAsString() : null;
         String var2 = var0.has("name") ? var0.get("name").getAsString() : "Custom";
         Color var3 = new Color(var0.get("accent").getAsInt() & 16777215);
         Color var4 = new Color(var0.get("background").getAsInt() & 16777215);
         OtwE5WEsMJpsgf var5 = OtwE5WEsMJpsgf.valueOf(var0.get("style").getAsString());
         B1FkJBSGtXLmHCn6nG var6 = new B1FkJBSGtXLmHCn6nG(
            var3,
            var4,
            Color.WHITE,
            B1FkJBSGtXLmHCn6nG.deriveOutline(var3),
            var5,
            var0.get("blurRadius").getAsFloat(),
            var0.get("opacity").getAsFloat(),
            var0.get("rounding").getAsFloat(),
            var0.get("glassStrength").getAsFloat(),
            var0.get("glassDistortion").getAsFloat(),
            var0.get("shine").getAsBoolean(),
            var0.get("shineIntensity").getAsFloat()
         );
         return new Y94RGUqEsnEYi22n(var1, var2, false, var6);
      } catch (Exception var7) {
         return null;
      }
   }

   public static Path customsPath() {
      return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve("themes").resolve("customs.json");
   }
}
