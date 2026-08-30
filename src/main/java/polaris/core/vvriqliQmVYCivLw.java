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


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.Identifier;

@esYAbDw
public class vvriqliQmVYCivLw {
   public final Map<Integer, Sw4DPrJGq22pEVn4y> loadedCosmetics = new ConcurrentHashMap<>();
   public static final vvriqliQmVYCivLw INSTANCE = new vvriqliQmVYCivLw();

   public vvriqliQmVYCivLw() {
   }

   public Sw4DPrJGq22pEVn4y loadFromJson(JsonObject var1) {
      return this.loadFromJson(var1, null, -1);
   }

   public static vvriqliQmVYCivLw getInstance() {
      return INSTANCE;
   }

   public Sw4DPrJGq22pEVn4y loadFromJson(JsonObject var1, Identifier var2, int var3) {
      try {
         if (var1.has("format") && var1.get("format").getAsString().startsWith("bobj")) {
            return null;
         }

         JsonObject var4 = var1.has("model") && var1.get("model").isJsonObject() ? var1.getAsJsonObject("model") : var1;
         String var5 = var1.has("name") ? var1.get("name").getAsString() : "cosmetic_" + var3;
         int var6 = var3 > 0 ? var3 : (var1.has("id") ? var1.get("id").getAsInt() : var5.hashCode());
         int var7 = var1.has("category") ? var1.get("category").getAsInt() : 1;
         Sw4DPrJGq22pEVn4y var8 = new Sw4DPrJGq22pEVn4y(var5, var6, var7);
         if (var1.has("type")) {
            var8.setType(var1.get("type").getAsString());
         } else if (var4.has("type")) {
            var8.setType(var4.get("type").getAsString());
         }

         if (var8.isCape() && var4.has("texture")) {
            var4.remove("texture");
         }

         var8.setRawModelJson(var4.toString());
         if (var1.has("pos")) {
            var8.setPosition(JxCyruNnVHR.getById(var1.get("pos").getAsInt()));
         } else if (var4.has("pos")) {
            var8.setPosition(JxCyruNnVHR.getById(var4.get("pos").getAsInt()));
         }

         if (var1.has("x")) {
            var8.setX(var1.get("x").getAsFloat());
         }

         if (var1.has("y")) {
            var8.setY(var1.get("y").getAsFloat());
         }

         if (var1.has("z")) {
            var8.setZ(var1.get("z").getAsFloat());
         }

         if (var1.has("yaw")) {
            var8.setYaw(var1.get("yaw").getAsFloat());
         }

         if (var1.has("pitch")) {
            var8.setPitch(var1.get("pitch").getAsFloat());
         }

         if (var1.has("roll")) {
            var8.setRoll(var1.get("roll").getAsFloat());
         }

         if (var1.has("scale")) {
            var8.setScale(var1.get("scale").getAsFloat());
         }

         if (var1.has("height")) {
            var8.setHeight(var1.get("height").getAsFloat());
         }

         if (var1.has("previewScale")) {
            var8.setPreviewScale(var1.get("previewScale").getAsFloat());
         }

         if (var1.has("previewY")) {
            var8.setPreviewY(var1.get("previewY").getAsFloat());
         }

         if (var1.has("animation") && var1.get("animation").isJsonObject()) {
            var8.setAnimationJson(var1.getAsJsonObject("animation"));
         } else if (var4.has("animation") && var4.get("animation").isJsonObject()) {
            var8.setAnimationJson(var4.getAsJsonObject("animation"));
         }

         if (var2 != null) {
            var8.setTextureId(var2);
         }

         this.loadedCosmetics.put(var6, var8);
         return var8;
      } catch (Exception var9) {
         System.err.println("[Polaris] Error parsing cosmetic JSON: " + var9.getMessage());
         return null;
      }
   }

   public Map<Integer, Sw4DPrJGq22pEVn4y> getAllCosmetics() {
      return this.loadedCosmetics;
   }

   public Sw4DPrJGq22pEVn4y registerSimple(String var1, int var2, String var3, Identifier var4) {
      Sw4DPrJGq22pEVn4y var5 = this.loadedCosmetics.get(var2);
      if (var5 != null) {
         if (var4 != null) {
            var5.setTextureId(var4);
         }

         if (var3 != null && !var3.isEmpty()) {
            var5.setType(var3);
         }

         return var5;
      } else {
         Sw4DPrJGq22pEVn4y var6 = new Sw4DPrJGq22pEVn4y(var1, var2, 0);
         var6.setType(var3 != null ? var3 : "");
         if (var4 != null) {
            var6.setTextureId(var4);
         }

         this.loadedCosmetics.put(var2, var6);
         return var6;
      }
   }

   public Sw4DPrJGq22pEVn4y loadFromJson(String var1, Identifier var2, int var3) {
      try {
         JsonObject var4 = JsonParser.parseString(var1).getAsJsonObject();
         return this.loadFromJson(var4, var2, var3);
      } catch (Exception var5) {
         System.err.println("[Polaris] Error loading cosmetic from JSON string: " + var5.getMessage());
         return null;
      }
   }

   public Sw4DPrJGq22pEVn4y getCosmetic(int var1) {
      return this.loadedCosmetics.get(var1);
   }

   public Sw4DPrJGq22pEVn4y loadFromResource(String var1) {
      try (InputStream var2 = this.getClass().getResourceAsStream(var1)) {
         if (var2 == null) {
            return null;
         }

         JsonObject var3 = JsonParser.parseReader(new InputStreamReader(var2, StandardCharsets.UTF_8)).getAsJsonObject();
         return this.loadFromJson(var3);
      } catch (Exception var7) {
         System.err.println("[Polaris] Error loading cosmetic model: " + var1 + " - " + var7.getMessage());
         return null;
      }
   }
}
