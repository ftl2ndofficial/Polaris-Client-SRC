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
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@esYAbDw
public class a6PEQWgORg {
   public final Map<Integer, Identifier> textureMap = new ConcurrentHashMap<>();
   public volatile boolean loaded;
   public final Map<Integer, L0LOmgqwTuQcHmgTwk> cosmeticInfoMap = new ConcurrentHashMap<>();

   public a6PEQWgORg() {
      this.loaded = false;
   }

   public Identifier getTexture(int var1) {
      return this.textureMap.get(var1);
   }

   public Map<Integer, L0LOmgqwTuQcHmgTwk> getAllCosmeticInfos() {
      return this.cosmeticInfoMap;
   }

   public void mffnMmYC53lw() {
      for (java.util.Map.Entry var2 : ((java.util.Map<?,?>)CVSl0VQSHZVk.load()).entrySet()) {
         Sw4DPrJGq22pEVn4y var3 = vvriqliQmVYCivLw.getInstance().getCosmetic((Integer)var2.getKey());
         if (var3 != null) {
            float[] var4 = (float[])var2.getValue();
            var3.setAdjustX(var4[0]);
            var3.setAdjustY(var4[1]);
         }
      }
   }

   public L0LOmgqwTuQcHmgTwk getCosmeticInfo(int var1) {
      return this.cosmeticInfoMap.get(var1);
   }

   public void loadAll() {
      if (!this.loaded) {
         this.loaded = true;
         this.nqsHdeB();
         this.QROvg5U59U();
         this.mffnMmYC53lw();
      }
   }

   public boolean isLoaded() {
      return this.loaded;
   }

   public static a6PEQWgORg getInstance() {
      return DEnkwSihOgiZ.INSTANCE;
   }

   public int LUBx8PCkt5L(JsonObject var1, int var2) {
      if (var1.has("id")) {
         return var1.get("id").getAsInt();
      } else if (var1.has("cosmeticId")) {
         return var1.get("cosmeticId").getAsInt();
      } else {
         return var1.has("uid") ? var1.get("uid").getAsInt() : Math.abs(var2);
      }
   }

   public String LIQEOrC(JsonObject var1) {
      if (var1.has("type")) {
         return var1.get("type").getAsString();
      } else {
         return var1.has("category") ? var1.get("category").getAsString() : "";
      }
   }

   public Map<Integer, Identifier> getTexturesByType(String var1) {
      ConcurrentHashMap var2 = new ConcurrentHashMap();

      for (java.util.Map.Entry var4 : ((java.util.Map<?,?>)this.cosmeticInfoMap).entrySet()) {
         L0LOmgqwTuQcHmgTwk var5 = (L0LOmgqwTuQcHmgTwk)var4.getValue();
         if (var5 != null && var1.equalsIgnoreCase(var5.getType())) {
            Identifier var6 = this.textureMap.get(var4.getKey());
            if (var6 != null) {
               var2.put((Integer)var4.getKey(), var6);
            }
         }
      }

      return var2;
   }

   public void QROvg5U59U() {
      for (int var2 : Wvhxn6ldSRHps.loadEquippedIds()) {
         Sw4DPrJGq22pEVn4y var3 = vvriqliQmVYCivLw.getInstance().getCosmetic(var2);
         if (var3 != null) {
            var3.setEquipped(true);
         }
      }
   }

   public void nqsHdeB() {
      try {
         Optional var1 = FabricLoader.getInstance().getModContainer("cataclysm");
         if (!var1.isPresent()) {
            return;
         }

         Optional var2 = ((ModContainer)var1.get()).findPath("assets/cataclysm/cosmetics");
         if (!var2.isPresent() || !Files.exists((Path)var2.get())) {
            return;
         }

         try (Stream var3 = Files.walk((Path)var2.get())) {
            ((java.util.stream.Stream<java.nio.file.Path>)(Object)var3).filter(var0 -> var0.getFileName() != null && var0.getFileName().toString().equals("metadata.json"))
               .forEach(
                  var1x -> {
                     try {
                        Path var2x = var1x.getParent();
                        if (var2x == null) {
                           return;
                        }

                        Path var3x = var2x.resolve("model.json");
                        Path var4 = var2x.resolve("image.png");
                        String var5 = Files.readString(var1x, StandardCharsets.UTF_8);
                        JsonObject var6 = JsonParser.parseString(var5).getAsJsonObject();
                        int var7x = this.LUBx8PCkt5L(var6, var1x.hashCode());
                        String var8x = this.LIQEOrC(var6);
                        String var9 = this.PwizIxuvNhm(var6, var7x);
                        L0LOmgqwTuQcHmgTwk var10 = new L0LOmgqwTuQcHmgTwk(var7x, var8x, var9, "", "");
                        this.cosmeticInfoMap.put(var7x, var10);
                        String var11 = Files.exists(var3x) ? Files.readString(var3x, StandardCharsets.UTF_8) : null;
                        byte[] var12 = Files.exists(var4) ? Files.readAllBytes(var4) : null;
                        if ((var12 == null || var12.length == 0) && var11 != null) {
                           var12 = x2tQlRrxIJZS(var11);
                        }

                        Identifier var13 = null;
                        int[] var14 = new int[2];
                        if (var12 != null && var12.length > 0) {
                           var13 = this.VdxpRRq8(var9, var7x, var12, var14);
                           if (var13 != null) {
                              this.textureMap.put(var7x, var13);
                           }
                        }

                        if ("emote".equalsIgnoreCase(var8x)) {
                           return;
                        }

                        if (var13 != null && "graffiti".equalsIgnoreCase(var8x)) {
                           Sw4DPrJGq22pEVn4y var17 = vvriqliQmVYCivLw.getInstance().registerSimple(var9, var7x, var8x, var13);
                           if (var17 != null && var14[0] > 0 && var14[1] > 0) {
                              var17.setTextureSize(var14[0], var14[1]);
                           }

                           return;
                        }

                        if (var11 != null && !var11.isEmpty() && var13 != null) {
                           Sw4DPrJGq22pEVn4y var15 = vvriqliQmVYCivLw.getInstance().loadFromJson(var11, var13, var7x);
                           if (var15 != null) {
                              if (var15.getType() == null || var15.getType().isEmpty()) {
                                 var15.setType(var8x);
                              }

                              if (var14[0] > 0 && var14[1] > 0) {
                                 var15.setTextureSize(var14[0], var14[1]);
                              }

                              if (!var11.contains("\"pos\"")
                                 && (
                                    "wings".equalsIgnoreCase(var8x)
                                       || "cape".equalsIgnoreCase(var8x)
                                       || "pet".equalsIgnoreCase(var8x)
                                       || "bodywear".equalsIgnoreCase(var8x)
                                 )) {
                                 var15.setPosition(JxCyruNnVHR.BODY);
                              }
                           }
                        }
                     } catch (Exception var16) {
                        System.err.println("[Polaris] Error loading cosmetic item: " + var16.getMessage());
                     }
                  }
               );
         }
      } catch (Exception var8) {
         System.err.println("[Polaris] Error scanning local cosmetics assets: " + var8.getMessage());
      }
   }

   public Identifier VdxpRRq8(String var1, int var2, byte[] var3, int[] var4) {
      try {
         String var5 = var1.replaceAll("[^a-zA-Z0-9_.-]", "_").toLowerCase() + "_" + var2;
         Identifier var6 = Identifier.of("cataclysm", "cosmetics/" + var5);
         ByteArrayInputStream var7 = new ByteArrayInputStream(var3);
         NativeImage var8 = NativeImage.read(var7);
         if (var4 != null && var4.length >= 2) {
            var4[0] = var8.getWidth();
            var4[1] = var8.getHeight();
         }

         Runnable var9 = () -> {
            try {
               MinecraftClient.getInstance().getTextureManager().registerTexture(var6, new NativeImageBackedTexture(() -> var5, var8));
            } catch (Exception var4x) {
            }
         };
         if (MinecraftClient.getInstance().isOnThread()) {
            var9.run();
         } else {
            MinecraftClient.getInstance().execute(var9);
         }

         return var6;
      } catch (Exception var10) {
         System.err.println("[Polaris] Failed to register cosmetic texture id=" + var2 + " name=" + var1 + ": " + var10.getMessage());
         return null;
      }
   }

   public String PwizIxuvNhm(JsonObject var1, int var2) {
      return var1.has("name") ? var1.get("name").getAsString() : "cosmetic_" + var2;
   }

   private static byte[] x2tQlRrxIJZS(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         if (!var1.has("texture")) {
            return null;
         }

         String var2 = var1.get("texture").getAsString();
         if (var2 != null && !var2.isEmpty()) {
            int var3 = var2.indexOf("base64,");
            if (var3 >= 0) {
               var2 = var2.substring(var3 + 7);
            }

            var2 = var2.replaceAll("\\s+", "");
            return var2.length() < 32 ? null : Base64.getDecoder().decode(var2);
         } else {
            return null;
         }
      } catch (Exception var4) {
         return null;
      }
   }
}
