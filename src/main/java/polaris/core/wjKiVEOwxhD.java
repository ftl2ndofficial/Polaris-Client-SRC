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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;

@Ml5nP
@nGBvL
@dtp3NYrM8Z
public class wjKiVEOwxhD {
   public static zorle4kmxtuYkO parse(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         return IjhKmIFs2i(var1);
      } catch (Exception var2) {
         System.err.println("[Polaris] Failed to parse Bedrock model: " + var2.getMessage());
         return null;
      }
   }

   public static BFolA9hx4m8Je SAqyG52nE(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      String var16
   ) {
      float var17;
      float var18;
      float var19;
      float var20;
      switch (var16) {
         case "north":
            var17 = (var9 + var11 + var13) / var14;
            var18 = (var10 + var11) / var15;
            var19 = var13 / var14;
            var20 = var12 / var15;
            break;
         case "south":
            var17 = (var9 + var11 + var13 + var11) / var14;
            var18 = (var10 + var11) / var15;
            var19 = var13 / var14;
            var20 = var12 / var15;
            break;
         case "east":
            var17 = var9 / var14;
            var18 = (var10 + var11) / var15;
            var19 = var11 / var14;
            var20 = var12 / var15;
            break;
         case "west":
            var17 = (var9 + var11 + var13) / var14;
            var18 = (var10 + var11) / var15;
            var19 = var11 / var14;
            var20 = var12 / var15;
            break;
         case "up":
            var17 = (var9 + var11) / var14;
            var18 = var10 / var15;
            var19 = var13 / var14;
            var20 = var11 / var15;
            break;
         case "down":
            var17 = (var9 + var11 + var13) / var14;
            var18 = var10 / var15;
            var19 = var13 / var14;
            var20 = var11 / var15;
            break;
         default:
            var20 = 0.0F;
            var19 = 0.0F;
            var18 = 0.0F;
            var17 = 0.0F;
      }

      dgPqUU9xmoDtF8aK[] var23 = qwq0Qgao25rr(var16, var0, var1, var2, var3, var4, var5, var17, var18, var19, var20);
      return new BFolA9hx4m8Je(var23, new hql3IRvlpe9(var6, var7, var8));
   }

   public static uZIUVyHzmA JzBgNf(JsonObject var0, int var1, int var2) {
      String var3 = var0.get("name").getAsString();
      uZIUVyHzmA var4 = new uZIUVyHzmA(var3);
      if (var0.has("pivot")) {
         JsonArray var5 = var0.getAsJsonArray("pivot");
         var4.setPivotX(-var5.get(0).getAsFloat());
         var4.setPivotY(var5.get(1).getAsFloat());
         var4.setPivotZ(var5.get(2).getAsFloat());
      }

      if (var0.has("rotation")) {
         JsonArray var9 = var0.getAsJsonArray("rotation");
         var4.setRotationX((float)Math.toRadians(-var9.get(0).getAsFloat()));
         var4.setRotationY((float)Math.toRadians(-var9.get(1).getAsFloat()));
         var4.setRotationZ((float)Math.toRadians(var9.get(2).getAsFloat()));
      }

      if (var0.has("cubes")) {
         for (JsonElement var6 : var0.getAsJsonArray("cubes")) {
            JsonObject var7 = var6.getAsJsonObject();
            yeEMwKTIEPkuLJG var8 = nJrDwwajC4(var7, var1, var2);
            var4.childCubes.add(var8);
         }
      }

      return var4;
   }

   public static void dUXIxU3QH6n(yeEMwKTIEPkuLJG var0, float[] var1, float[] var2, float var3, JsonObject var4, int var5, int var6) {
      float var7 = var1[0] - var3;
      float var8 = var1[1] - var3;
      float var9 = var1[2] - var3;
      float var10 = var2[0] + var3 * 2.0F;
      float var11 = var2[1] + var3 * 2.0F;
      float var12 = var2[2] + var3 * 2.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      boolean var15 = false;
      JsonObject var16 = null;
      if (var4.has("uv")) {
         JsonElement var17 = var4.get("uv");
         if (var17.isJsonArray()) {
            JsonArray var18 = var17.getAsJsonArray();
            var13 = var18.get(0).getAsFloat();
            var14 = var18.get(1).getAsFloat();
         } else if (var17.isJsonObject()) {
            var15 = true;
            var16 = var17.getAsJsonObject();
         }
      }

      float var25 = -(var7 + var10) / 16.0F;
      float var26 = var8 / 16.0F;
      float var19 = var9 / 16.0F;
      float var20 = -var7 / 16.0F;
      float var21 = (var8 + var11) / 16.0F;
      float var22 = (var9 + var12) / 16.0F;
      if (var15 && var16 != null) {
         var0.quads[0] = yilWiP(var16, "west", var25, var26, var19, var25, var21, var22, -1.0F, 0.0F, 0.0F, var5, var6);
         var0.quads[1] = yilWiP(var16, "east", var20, var26, var19, var20, var21, var22, 1.0F, 0.0F, 0.0F, var5, var6);
         var0.quads[2] = yilWiP(var16, "down", var25, var26, var19, var20, var26, var22, 0.0F, -1.0F, 0.0F, var5, var6);
         var0.quads[3] = yilWiP(var16, "up", var25, var21, var19, var20, var21, var22, 0.0F, 1.0F, 0.0F, var5, var6);
         var0.quads[4] = yilWiP(var16, "north", var25, var26, var19, var20, var21, var19, 0.0F, 0.0F, -1.0F, var5, var6);
         var0.quads[5] = yilWiP(var16, "south", var25, var26, var22, var20, var21, var22, 0.0F, 0.0F, 1.0F, var5, var6);
      } else {
         float var23 = var5;
         float var24 = var6;
         var0.quads[0] = SAqyG52nE(var25, var26, var19, var25, var21, var22, -1.0F, 0.0F, 0.0F, var13, var14, var12, var11, var10, var23, var24, "west");
         var0.quads[1] = SAqyG52nE(var20, var26, var19, var20, var21, var22, 1.0F, 0.0F, 0.0F, var13, var14, var12, var11, var10, var23, var24, "east");
         var0.quads[2] = SAqyG52nE(var25, var26, var19, var20, var26, var22, 0.0F, -1.0F, 0.0F, var13, var14, var12, var11, var10, var23, var24, "down");
         var0.quads[3] = SAqyG52nE(var25, var21, var19, var20, var21, var22, 0.0F, 1.0F, 0.0F, var13, var14, var12, var11, var10, var23, var24, "up");
         var0.quads[4] = SAqyG52nE(var25, var26, var19, var20, var21, var19, 0.0F, 0.0F, -1.0F, var13, var14, var12, var11, var10, var23, var24, "north");
         var0.quads[5] = SAqyG52nE(var25, var26, var22, var20, var21, var22, 0.0F, 0.0F, 1.0F, var13, var14, var12, var11, var10, var23, var24, "south");
      }
   }

   private static float[] nSjGph(JsonObject var0, String var1, float[] var2) {
      if (!var0.has(var1)) {
         return var2;
      }

      JsonArray var3 = var0.getAsJsonArray(var1);
      float[] var4 = new float[var3.size()];

      for (int var5 = 0; var5 < var3.size(); var5++) {
         var4[var5] = var3.get(var5).getAsFloat();
      }

      return var4;
   }

   public static BFolA9hx4m8Je yilWiP(
      JsonObject var0,
      String var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12
   ) {
      if (!var0.has(var1)) {
         return null;
      }

      JsonObject var13 = var0.getAsJsonObject(var1);
      JsonArray var14 = var13.getAsJsonArray("uv");
      JsonArray var15 = var13.getAsJsonArray("uv_size");
      float var16 = var14.get(0).getAsFloat() / var11;
      float var17 = var14.get(1).getAsFloat() / var12;
      float var18 = var15.get(0).getAsFloat() / var11;
      float var19 = var15.get(1).getAsFloat() / var12;
      dgPqUU9xmoDtF8aK[] var20 = qwq0Qgao25rr(var1, var2, var3, var4, var5, var6, var7, var16, var17, var18, var19);
      return new BFolA9hx4m8Je(var20, new hql3IRvlpe9(var8, var9, var10));
   }

   public static void gylxkWSui(uZIUVyHzmA var0, zorle4kmxtuYkO var1) {
      for (yeEMwKTIEPkuLJG var3 : var0.childCubes) {
         if (var3 != null && var3.origin != null) {
            float var4 = var3.origin.getX();
            float var5 = var3.origin.getY();
            float var6 = var3.origin.getZ();
            float var7 = var3.size != null ? var3.size.getX() : 0.0F;
            float var8 = var3.size != null ? var3.size.getY() : 0.0F;
            float var9 = var3.size != null ? var3.size.getZ() : 0.0F;
            if (var4 < var1.minBoundX) {
               var1.minBoundX = var4;
            }

            if (var4 + var7 > var1.maxBoundX) {
               var1.maxBoundX = var4 + var7;
            }

            if (var5 < var1.minBoundY) {
               var1.minBoundY = var5;
            }

            if (var5 + var8 > var1.maxBoundY) {
               var1.maxBoundY = var5 + var8;
            }

            if (var6 < var1.minBoundZ) {
               var1.minBoundZ = var6;
            }

            if (var6 + var9 > var1.maxBoundZ) {
               var1.maxBoundZ = var6 + var9;
            }

            if (var3.pivot != null) {
               if (var3.pivot.getX() < var1.minBoundX) {
                  var1.minBoundX = var3.pivot.getX();
               }

               if (var3.pivot.getX() > var1.maxBoundX) {
                  var1.maxBoundX = var3.pivot.getX();
               }

               if (var3.pivot.getY() < var1.minBoundY) {
                  var1.minBoundY = var3.pivot.getY();
               }

               if (var3.pivot.getY() > var1.maxBoundY) {
                  var1.maxBoundY = var3.pivot.getY();
               }

               if (var3.pivot.getZ() < var1.minBoundZ) {
                  var1.minBoundZ = var3.pivot.getZ();
               }

               if (var3.pivot.getZ() > var1.maxBoundZ) {
                  var1.maxBoundZ = var3.pivot.getZ();
               }
            }
         }
      }

      float var10 = var0.getPivotX();
      float var11 = var0.getPivotY();
      float var12 = var0.getPivotZ();
      if (var10 < var1.minBoundX) {
         var1.minBoundX = var10;
      }

      if (var10 > var1.maxBoundX) {
         var1.maxBoundX = var10;
      }

      if (var11 < var1.minBoundY) {
         var1.minBoundY = var11;
      }

      if (var11 > var1.maxBoundY) {
         var1.maxBoundY = var11;
      }

      if (var12 < var1.minBoundZ) {
         var1.minBoundZ = var12;
      }

      if (var12 > var1.maxBoundZ) {
         var1.maxBoundZ = var12;
      }

      for (uZIUVyHzmA var14 : var0.childBones) {
         gylxkWSui(var14, var1);
      }
   }

   public static zorle4kmxtuYkO IjhKmIFs2i(JsonObject var0) {
      JsonArray var1 = var0.getAsJsonArray("minecraft:geometry");
      if (var1 != null && !var1.isEmpty()) {
         JsonObject var2 = var1.get(0).getAsJsonObject();
         JsonObject var3 = var2.getAsJsonObject("description");
         int var4 = var3 != null && var3.has("texture_width") ? var3.get("texture_width").getAsInt() : 64;
         int var5 = var3 != null && var3.has("texture_height") ? var3.get("texture_height").getAsInt() : 64;
         zorle4kmxtuYkO var6 = new zorle4kmxtuYkO();
         var6.textureWidth = var4;
         var6.textureHeight = var5;
         JsonArray var7 = var2.getAsJsonArray("bones");
         if (var7 != null) {
            HashMap var8 = new HashMap();

            for (JsonElement var10 : var7) {
               JsonObject var11 = var10.getAsJsonObject();
               uZIUVyHzmA var12 = JzBgNf(var11, var4, var5);
               var8.put(var12.name, var12);
            }

            for (JsonElement var18 : var7) {
               JsonObject var20 = var18.getAsJsonObject();
               String var21 = var20.get("name").getAsString();
               uZIUVyHzmA var13 = (uZIUVyHzmA)var8.get(var21);
               if (var20.has("parent")) {
                  String var14 = var20.get("parent").getAsString();
                  uZIUVyHzmA var15 = (uZIUVyHzmA)var8.get(var14);
                  if (var15 != null) {
                     var15.childBones.add(var13);
                     var13.parent = var15;
                  }
               } else {
                  var6.topLevelBones.add(var13);
               }
            }

            var6.minBoundX = Float.MAX_VALUE;
            var6.maxBoundX = -Float.MAX_VALUE;
            var6.minBoundY = Float.MAX_VALUE;
            var6.maxBoundY = -Float.MAX_VALUE;
            var6.minBoundZ = Float.MAX_VALUE;
            var6.maxBoundZ = -Float.MAX_VALUE;

            for (uZIUVyHzmA var19 : var6.topLevelBones) {
               gylxkWSui(var19, var6);
            }

            if (var6.minBoundX > var6.maxBoundX) {
               var6.minBoundX = -4.0F;
               var6.maxBoundX = 4.0F;
            }

            if (var6.minBoundY > var6.maxBoundY) {
               var6.minBoundY = 0.0F;
               var6.maxBoundY = 8.0F;
            }

            if (var6.minBoundZ > var6.maxBoundZ) {
               var6.minBoundZ = -4.0F;
               var6.maxBoundZ = 4.0F;
            }
         }

         return var6;
      } else {
         System.err.println("[Polaris] No minecraft:geometry found in model JSON");
         return null;
      }
   }

   private static dgPqUU9xmoDtF8aK[] qwq0Qgao25rr(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      dgPqUU9xmoDtF8aK[] var11 = new dgPqUU9xmoDtF8aK[4];
      float var12 = var7 + var9;
      float var13 = var8 + var10;
      switch (var0) {
         case "north":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var3), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var3), var12, var8);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var3), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var3), var7, var13);
            break;
         case "south":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var6), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var6), var12, var8);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var6), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var6), var7, var13);
            break;
         case "east":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var6), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var3), var12, var8);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var3), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var6), var7, var13);
            break;
         case "west":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var3), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var6), var12, var8);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var6), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var3), var7, var13);
            break;
         case "up":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var3), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var5, var6), var7, var13);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var6), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var5, var3), var12, var8);
            break;
         case "down":
            var11[0] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var3), var7, var8);
            var11[1] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var4, var2, var6), var7, var13);
            var11[2] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var6), var12, var13);
            var11[3] = new dgPqUU9xmoDtF8aK(new hql3IRvlpe9(var1, var2, var3), var12, var8);
      }

      return var11;
   }

   public static yeEMwKTIEPkuLJG nJrDwwajC4(JsonObject var0, int var1, int var2) {
      float[] var3 = nSjGph(var0, "origin", new float[]{0.0F, 0.0F, 0.0F});
      float[] var4 = nSjGph(var0, "size", new float[]{1.0F, 1.0F, 1.0F});
      float[] var5 = nSjGph(var0, "pivot", (float[])var3.clone());
      float[] var6 = nSjGph(var0, "rotation", new float[]{0.0F, 0.0F, 0.0F});
      float var7 = var0.has("inflate") ? var0.get("inflate").getAsFloat() : 0.0F;
      yeEMwKTIEPkuLJG var8 = new yeEMwKTIEPkuLJG();
      var8.pivot = new hql3IRvlpe9(-var5[0], var5[1], var5[2]);
      var8.rotation = new hql3IRvlpe9((float)Math.toRadians(-var6[0]), (float)Math.toRadians(-var6[1]), (float)Math.toRadians(var6[2]));
      var8.inflate = var7;
      var8.size = new hql3IRvlpe9(var4[0], var4[1], var4[2]);
      var8.origin = new hql3IRvlpe9(var3[0], var3[1], var3[2]);
      dUXIxU3QH6n(var8, var3, var4, var7, var0, var1, var2);
      return var8;
   }
}
