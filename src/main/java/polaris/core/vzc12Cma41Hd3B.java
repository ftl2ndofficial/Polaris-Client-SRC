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
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Vector3f;

@esYAbDw
@Ml5nP
@nGBvL
public final class vzc12Cma41Hd3B {
   public final float[] edges;

   public vzc12Cma41Hd3B(float[] var1) {
      this.edges = var1 == null ? new float[0] : var1;
   }

   public static vzc12Cma41Hd3B loadClasspath(String var0, boolean var1, float var2) {
      InputStream var3 = vzc12Cma41Hd3B.class.getResourceAsStream(var0);
      if (var3 == null) {
         return new vzc12Cma41Hd3B(null);
      }

      String var4 = var0.toLowerCase();

      try {
         if (var4.endsWith(".obj")) {
            return dzq3KJ4(var3, var1, var2);
         }

         if (var4.endsWith(".gltf")) {
            return UXvDkJGoQ(var3);
         }
      } catch (Exception var6) {
         return new vzc12Cma41Hd3B(null);
      }

      return new vzc12Cma41Hd3B(null);
   }

   public static void KkXNx3GLRUb(Map<Long, FBEVoRostAA> var0, float[] var1, int var2, int var3) {
      if (var2 != var3) {
         long var4 = (long)Math.min(var2, var3) << 32 | Math.max(var2, var3) & 4294967295L;
         FBEVoRostAA var6 = (FBEVoRostAA)var0.get(var4);
         if (var6 == null) {
            var0.put(var4, new FBEVoRostAA(var1[var2 * 3], var1[var2 * 3 + 1], var1[var2 * 3 + 2], var1[var3 * 3], var1[var3 * 3 + 1], var1[var3 * 3 + 2], -1));
         } else {
            var6.count++;
         }
      }
   }

   public static vzc12Cma41Hd3B proceduralTetrahedron() {
      ArrayList var0 = new ArrayList(36);
      float var1 = 0.5F;
      float[][] var2 = new float[][]{{var1, var1, var1}, {var1, -var1, -var1}, {-var1, var1, -var1}, {-var1, -var1, var1}};

      for (int var3 = 0; var3 < 4; var3++) {
         for (int var4 = var3 + 1; var4 < 4; var4++) {
            r0sjTv3R(var0, var2[var3][0], var2[var3][1], var2[var3][2], var2[var4][0], var2[var4][1], var2[var4][2]);
         }
      }

      return fromList(var0);
   }

   public static vzc12Cma41Hd3B proceduralCrescent() {
      float var0 = 0.5F;
      float var1 = 0.42F;
      float var2 = 0.3F;
      float var3 = 0.13F;
      float var4 = 0.022F;
      float var5 = (var0 * var0 - var1 * var1 + var2 * var2) / (2.0F * var2);
      float var6 = (float)Math.sqrt(Math.max(0.0F, var0 * var0 - var5 * var5));
      float var7 = (float)Math.atan2(var6, var5);
      float var8 = (float)Math.atan2(var6, var5 - var2);
      byte var9 = 18;
      byte var10 = 3;
      float var11 = (var0 - var5) * 0.5F;
      float var12 = var7;
      float var13 = (float) (Math.PI * 2) - 2.0F * var7;
      float var14 = var13 / var9;
      float var15 = var8;
      float var16 = (float) (Math.PI * 2) - 2.0F * var8;
      float var17 = var16 / var9;
      float[] var18 = new float[var9 + 1];
      float[] var19 = new float[var9 + 1];
      float[] var20 = new float[var9 + 1];

      for (int var21 = 0; var21 <= var9; var21++) {
         float var22 = var12 + var14 * var21;
         var18[var21] = (float)Math.cos(var22) * var0 + var11;
         var19[var21] = (float)Math.sin(var22) * var0;
         float var23 = (var22 - var12) / var13;
         var20[var21] = var4 + (var3 - var4) * (float)Math.sin(var23 * Math.PI);
      }

      float[] var27 = new float[var9 + 1];
      float[] var28 = new float[var9 + 1];
      float[] var29 = new float[var9 + 1];

      for (int var24 = 0; var24 <= var9; var24++) {
         float var25 = var15 + var17 * var24;
         var27[var24] = (float)Math.cos(var25) * var1 + var2 + var11;
         var28[var24] = (float)Math.sin(var25) * var1;
         float var26 = (var25 - var15) / var16;
         var29[var24] = var4 + (var3 - var4) * (float)Math.sin(var26 * Math.PI);
      }

      ArrayList var30 = new ArrayList(var9 * 28 + 64);

      for (int var31 = 0; var31 < var9; var31++) {
         r0sjTv3R(var30, var18[var31], var19[var31], var20[var31], var18[var31 + 1], var19[var31 + 1], var20[var31 + 1]);
         r0sjTv3R(var30, var18[var31], var19[var31], -var20[var31], var18[var31 + 1], var19[var31 + 1], -var20[var31 + 1]);
      }

      for (int var32 = 0; var32 < var9; var32++) {
         r0sjTv3R(var30, var27[var32], var28[var32], var29[var32], var27[var32 + 1], var28[var32 + 1], var29[var32 + 1]);
         r0sjTv3R(var30, var27[var32], var28[var32], -var29[var32], var27[var32 + 1], var28[var32 + 1], -var29[var32 + 1]);
      }

      for (byte var33 = 0; var33 <= var9; var33 += var10) {
         r0sjTv3R(var30, var18[var33], var19[var33], var20[var33], var18[var33], var19[var33], -var20[var33]);
      }

      for (byte var34 = var10; var34 < var9; var34 += var10) {
         r0sjTv3R(var30, var27[var34], var28[var34], var29[var34], var27[var34], var28[var34], -var29[var34]);
      }

      return fromList(var30);
   }

   public static vzc12Cma41Hd3B loadClasspath(String var0) {
      return loadClasspath(var0, true, 0.0F);
   }

   public float[] edges() {
      return this.edges;
   }

   public static vzc12Cma41Hd3B dzq3KJ4(InputStream var0, boolean var1, float var2) throws Exception {
      ArrayList var3 = new ArrayList();
      HashMap var4 = new HashMap();
      float var5 = Float.POSITIVE_INFINITY;
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.POSITIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      float var9 = Float.NEGATIVE_INFINITY;
      float var10 = Float.NEGATIVE_INFINITY;

      String var12;
      try (BufferedReader var11 = new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8))) {
         while ((var12 = var11.readLine()) != null) {
            var12 = var12.trim();
            if (var12.startsWith("v ")) {
               String[] var30 = var12.split("\\s+");
               float var32 = Float.parseFloat(var30[1]);
               float var34 = Float.parseFloat(var30[2]) + var2;
               float var36 = Float.parseFloat(var30[3]);
               var3.add(new Vector3f(var32, var34, var36));
               var5 = Math.min(var5, var32);
               var6 = Math.min(var6, var34);
               var7 = Math.min(var7, var36);
               var8 = Math.max(var8, var32);
               var9 = Math.max(var9, var34);
               var10 = Math.max(var10, var36);
            } else if (var12.startsWith("f ")) {
               String[] var13 = var12.split("\\s+");

               for (int var14 = 1; var14 < var13.length; var14++) {
                  int var15 = var14 == var13.length - 1 ? 1 : var14 + 1;
                  int var16 = Integer.parseInt(var13[var14].split("/")[0]) - 1;
                  int var17 = Integer.parseInt(var13[var15].split("/")[0]) - 1;
                  if (var16 != var17) {
                     int var18 = -1;
                     String[] var19 = var13[var14].split("/");
                     if (var19.length > 2 && !var19[2].isEmpty()) {
                        var18 = Integer.parseInt(var19[2]) - 1;
                     }

                     long var20 = (long)Math.min(var16, var17) << 32 | Math.max(var16, var17) & 4294967295L;
                     FBEVoRostAA var22 = (FBEVoRostAA)var4.get(var20);
                     if (var22 == null) {
                        Vector3f var23 = (Vector3f)var3.get(var16);
                        Vector3f var24 = (Vector3f)var3.get(var17);
                        var4.put(var20, new FBEVoRostAA(var23.x, var23.y, var23.z, var24.x, var24.y, var24.z, var18));
                     } else {
                        var22.count++;
                        if (var22.normal != var18) {
                           var22.boundary = false;
                        }
                     }
                  }
               }
            }
         }
      }

      float var27 = var1 ? (var5 + var8) * 0.5F : 0.0F;
      float var29 = var1 ? (var6 + var9) * 0.5F : 0.0F;
      float var31 = var1 ? (var7 + var10) * 0.5F : 0.0F;
      float var33 = Math.max(var8 - var5, Math.max(var9 - var6, var10 - var7));
      float var35 = var1 && var33 > 1.0E-5F ? 1.0F / var33 : 1.0F;
      ArrayList var37 = new ArrayList();

      for (FBEVoRostAA var39 : (java.util.Collection<FBEVoRostAA>)(java.util.Collection<?>)var4.values()) {
         if (var39.count == 1 || !var39.boundary) {
            var37.add((var39.x0 - var27) * var35);
            var37.add((var39.y0 - var29) * var35);
            var37.add((var39.z0 - var31) * var35);
            var37.add((var39.x1 - var27) * var35);
            var37.add((var39.y1 - var29) * var35);
            var37.add((var39.z1 - var31) * var35);
         }
      }

      return fromList(var37);
   }

   public static vzc12Cma41Hd3B fromEdges(float[] var0) {
      return new vzc12Cma41Hd3B(var0);
   }

   public static void smdsLJCzCU7(Map<Long, FBEVoRostAA> var0, float[] var1, int var2, int var3) {
      if (var2 != var3 && var2 >= 0 && var3 >= 0) {
         float var4 = var1[var2 * 3];
         float var5 = var1[var2 * 3 + 1];
         float var6 = var1[var2 * 3 + 2];
         float var7 = var1[var3 * 3];
         float var8 = var1[var3 * 3 + 1];
         float var9 = var1[var3 * 3 + 2];
         long var10 = DYI0MLg3XmA3(var4, var5, var6);
         long var12 = DYI0MLg3XmA3(var7, var8, var9);
         if (var10 != var12) {
            long var14 = Math.min(var10, var12);
            long var16 = Math.max(var10, var12);
            long var18 = var14 * -7046029254386353131L + var16;
            FBEVoRostAA var20 = (FBEVoRostAA)var0.get(var18);
            if (var20 == null) {
               var0.put(var18, new FBEVoRostAA(var4, var5, var6, var7, var8, var9, -1));
            } else {
               var20.count++;
            }
         }
      }
   }

   public static void vgnRBTk(JsonArray var0, int var1, float var2, float var3, float var4, float[][] var5, boolean[] var6) {
      if (var1 >= 0 && var1 < var0.size() && !var6[var1]) {
         var6[var1] = true;
         JsonObject var7 = var0.get(var1).getAsJsonObject();
         float var8 = var2;
         float var9 = var3;
         float var10 = var4;
         if (var7.has("translation")) {
            JsonArray var11 = var7.getAsJsonArray("translation");
            var8 += var11.get(0).getAsFloat();
            var9 += var11.get(1).getAsFloat();
            var10 += var11.get(2).getAsFloat();
         }

         var5[var1][0] = var8;
         var5[var1][1] = var9;
         var5[var1][2] = var10;
         if (var7.has("children")) {
            JsonArray var13 = var7.getAsJsonArray("children");

            for (int var12 = 0; var12 < var13.size(); var12++) {
               vgnRBTk(var0, var13.get(var12).getAsInt(), var8, var9, var10, var5, var6);
            }
         }
      }
   }

   public static long DYI0MLg3XmA3(float var0, float var1, float var2) {
      int var3 = Math.round(var0 * 64.0F);
      int var4 = Math.round(var1 * 64.0F);
      int var5 = Math.round(var2 * 64.0F);
      return (var3 & 2097151L) << 42 | (var4 & 2097151L) << 21 | var5 & 2097151L;
   }

   public static vzc12Cma41Hd3B fromList(List<Float> var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = (Float)var0.get(var2);
      }

      return new vzc12Cma41Hd3B(var1);
   }

   public static vzc12Cma41Hd3B proceduralGem() {
      byte var0 = 8;
      float var1 = 0.44F;
      float var2 = 0.22F;
      float var3 = 0.1F;
      float var4 = 0.34F;
      float var5 = -0.52F;
      ArrayList var6 = new ArrayList(var0 * 36);
      float[] var7 = new float[var0];
      float[] var8 = new float[var0];
      float[] var9 = new float[var0];
      float[] var10 = new float[var0];

      for (int var11 = 0; var11 < var0; var11++) {
         double var12 = var11 * Math.PI * 2.0 / var0;
         var7[var11] = (float)Math.cos(var12) * var1;
         var8[var11] = (float)Math.sin(var12) * var1;
         var9[var11] = (float)Math.cos(var12) * var2;
         var10[var11] = (float)Math.sin(var12) * var2;
      }

      for (int var14 = 0; var14 < var0; var14++) {
         int var15 = (var14 + 1) % var0;
         r0sjTv3R(var6, var7[var14], var3, var8[var14], var7[var15], var3, var8[var15]);
         r0sjTv3R(var6, var9[var14], var4, var10[var14], var9[var15], var4, var10[var15]);
         r0sjTv3R(var6, var7[var14], var3, var8[var14], var9[var14], var4, var10[var14]);
         r0sjTv3R(var6, var7[var14], var3, var8[var14], 0.0F, var5, 0.0F);
      }

      return fromList(var6);
   }

   public static vzc12Cma41Hd3B UXvDkJGoQ(InputStream var0) throws Exception {
      byte[] var1 = var0.readAllBytes();
      JsonObject var2 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8)).getAsJsonObject();
      String var3 = var2.getAsJsonArray("buffers").get(0).getAsJsonObject().get("uri").getAsString();
      int var4 = var3.indexOf(44);
      byte[] var5 = Base64.getDecoder().decode(var3.substring(var4 + 1));
      ByteBuffer var6 = ByteBuffer.wrap(var5).order(ByteOrder.LITTLE_ENDIAN);
      JsonArray var7 = var2.getAsJsonArray("bufferViews");
      int[] var8 = new int[var7.size()];

      for (int var9 = 0; var9 < var7.size(); var9++) {
         JsonObject var10 = var7.get(var9).getAsJsonObject();
         var8[var9] = var10.has("byteOffset") ? var10.get("byteOffset").getAsInt() : 0;
      }

      JsonArray var43 = var2.getAsJsonArray("accessors");
      int[] var44 = new int[var43.size()];
      int[] var11 = new int[var43.size()];
      int[] var12 = new int[var43.size()];
      int[] var13 = new int[var43.size()];

      for (int var14 = 0; var14 < var43.size(); var14++) {
         JsonObject var15 = var43.get(var14).getAsJsonObject();
         var44[var14] = var15.get("bufferView").getAsInt();
         var11[var14] = var15.get("count").getAsInt();
         var12[var14] = var15.has("byteOffset") ? var15.get("byteOffset").getAsInt() : 0;
         var13[var14] = var15.get("componentType").getAsInt();
      }

      JsonArray var45 = var2.getAsJsonArray("nodes");
      float[][] var46 = new float[var45.size()][3];
      boolean[] var16 = new boolean[var45.size()];
      int var17 = var2.has("scene") ? var2.get("scene").getAsInt() : 0;
      JsonArray var18 = var2.getAsJsonArray("scenes").get(var17).getAsJsonObject().getAsJsonArray("nodes");

      for (int var19 = 0; var19 < var18.size(); var19++) {
         vgnRBTk(var45, var18.get(var19).getAsInt(), 0.0F, 0.0F, 0.0F, var46, var16);
      }

      for (int var47 = 0; var47 < var45.size(); var47++) {
         if (!var16[var47]) {
            vgnRBTk(var45, var47, 0.0F, 0.0F, 0.0F, var46, var16);
         }
      }

      JsonArray var48 = var2.getAsJsonArray("meshes");
      HashMap var20 = new HashMap();
      float var21 = Float.POSITIVE_INFINITY;
      float var22 = Float.POSITIVE_INFINITY;
      float var23 = Float.POSITIVE_INFINITY;
      float var24 = Float.NEGATIVE_INFINITY;
      float var25 = Float.NEGATIVE_INFINITY;
      float var26 = Float.NEGATIVE_INFINITY;

      for (int var27 = 0; var27 < var45.size(); var27++) {
         JsonObject var28 = var45.get(var27).getAsJsonObject();
         if (var28.has("mesh")) {
            int var29 = var28.get("mesh").getAsInt();
            JsonObject var30 = var48.get(var29).getAsJsonObject().getAsJsonArray("primitives").get(0).getAsJsonObject();
            int var31 = var30.getAsJsonObject("attributes").get("POSITION").getAsInt();
            int var32 = var30.get("indices").getAsInt();
            int var33 = var11[var31];
            int var34 = var8[var44[var31]] + var12[var31];
            float[] var35 = new float[var33 * 3];

            for (int var36 = 0; var36 < var33; var36++) {
               float var37 = var6.getFloat(var34 + var36 * 12) + var46[var27][0];
               float var38 = var6.getFloat(var34 + var36 * 12 + 4) + var46[var27][1];
               float var39 = var6.getFloat(var34 + var36 * 12 + 8) + var46[var27][2];
               var35[var36 * 3] = var37;
               var35[var36 * 3 + 1] = var38;
               var35[var36 * 3 + 2] = var39;
               var21 = Math.min(var21, var37);
               var22 = Math.min(var22, var38);
               var23 = Math.min(var23, var39);
               var24 = Math.max(var24, var37);
               var25 = Math.max(var25, var38);
               var26 = Math.max(var26, var39);
            }

            int var57 = var11[var32];
            int var58 = var8[var44[var32]] + var12[var32];
            int var59 = var13[var32];

            for (byte var60 = 0; var60 + 2 < var57; var60 += 3) {
               int var40;
               int var41;
               int var42;
               if (var59 == 5125) {
                  var40 = var6.getInt(var58 + var60 * 4);
                  var41 = var6.getInt(var58 + (var60 + 1) * 4);
                  var42 = var6.getInt(var58 + (var60 + 2) * 4);
               } else {
                  var40 = var6.getShort(var58 + var60 * 2) & '\uffff';
                  var41 = var6.getShort(var58 + (var60 + 1) * 2) & '\uffff';
                  var42 = var6.getShort(var58 + (var60 + 2) * 2) & '\uffff';
               }

               smdsLJCzCU7(var20, var35, var40, var41);
               smdsLJCzCU7(var20, var35, var41, var42);
               smdsLJCzCU7(var20, var35, var42, var40);
            }
         }
      }

      if (!var20.isEmpty() && Float.isFinite(var21)) {
         float var49 = (var21 + var24) * 0.5F;
         float var50 = (var22 + var25) * 0.5F;
         float var51 = (var23 + var26) * 0.5F;
         float var52 = Math.max(var24 - var21, Math.max(var25 - var22, var26 - var23));
         float var53 = var52 > 1.0E-5F ? 1.0F / var52 : 1.0F;
         ArrayList var54 = new ArrayList(var20.size() * 6);

         for (FBEVoRostAA var56 : (java.util.Collection<FBEVoRostAA>)(java.util.Collection<?>)var20.values()) {
            var54.add((var56.x0 - var49) * var53);
            var54.add((var56.y0 - var50) * var53);
            var54.add((var56.z0 - var51) * var53);
            var54.add((var56.x1 - var49) * var53);
            var54.add((var56.y1 - var50) * var53);
            var54.add((var56.z1 - var51) * var53);
         }

         return var54.isEmpty() ? proceduralHeart() : fromList(var54);
      } else {
         return proceduralHeart();
      }
   }

   public static vzc12Cma41Hd3B proceduralIcosahedron() {
      float var0 = (1.0F + (float)Math.sqrt(5.0)) / 2.0F;
      float var1 = 0.5F / (float)Math.sqrt(1.0F + var0 * var0);
      float var2 = var1;
      float var3 = var0 * var1;
      float[][] var4 = new float[][]{
         {0.0F, var2, var3},
         {0.0F, var2, -var3},
         {0.0F, -var2, var3},
         {0.0F, -var2, -var3},
         {var2, var3, 0.0F},
         {var2, -var3, 0.0F},
         {-var2, var3, 0.0F},
         {-var2, -var3, 0.0F},
         {var3, 0.0F, var2},
         {-var3, 0.0F, var2},
         {var3, 0.0F, -var2},
         {-var3, 0.0F, -var2}
      };
      float var5 = 2.0F * var2;
      float var6 = var5 * 0.05F;
      ArrayList var7 = new ArrayList(180);

      for (int var8 = 0; var8 < var4.length; var8++) {
         for (int var9 = var8 + 1; var9 < var4.length; var9++) {
            float var10 = var4[var8][0] - var4[var9][0];
            float var11 = var4[var8][1] - var4[var9][1];
            float var12 = var4[var8][2] - var4[var9][2];
            float var13 = (float)Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
            if (Math.abs(var13 - var5) <= var6) {
               r0sjTv3R(var7, var4[var8][0], var4[var8][1], var4[var8][2], var4[var9][0], var4[var9][1], var4[var9][2]);
            }
         }
      }

      return fromList(var7);
   }

   public static vzc12Cma41Hd3B unitCube() {
      ArrayList var0 = new ArrayList(72);
      float var1 = 0.5F;

      for (int var2 = 0; var2 < 3; var2++) {
         for (int var3 = 0; var3 < 4; var3++) {
            float var4 = (var3 & 1) == 0 ? -var1 : var1;
            float var5 = (var3 & 2) == 0 ? -var1 : var1;
            switch (var2) {
               case 0:
                  r0sjTv3R(var0, -var1, var4, var5, var1, var4, var5);
                  break;
               case 1:
                  r0sjTv3R(var0, var4, -var1, var5, var4, var1, var5);
                  break;
               default:
                  r0sjTv3R(var0, var4, var5, -var1, var4, var5, var1);
            }
         }
      }

      return fromList(var0);
   }

   public static vzc12Cma41Hd3B proceduralOctahedron() {
      ArrayList var0 = new ArrayList(72);
      float var1 = 0.42F;
      float var2 = 0.56F;
      float[][] var3 = new float[][]{{var1, 0.0F}, {0.0F, var1}, {-var1, 0.0F}, {0.0F, -var1}};

      for (int var4 = 0; var4 < 4; var4++) {
         float[] var5 = var3[var4];
         float[] var6 = var3[(var4 + 1) % 4];
         r0sjTv3R(var0, var5[0], 0.0F, var5[1], var6[0], 0.0F, var6[1]);
         r0sjTv3R(var0, var5[0], 0.0F, var5[1], 0.0F, var2, 0.0F);
         r0sjTv3R(var0, var5[0], 0.0F, var5[1], 0.0F, -var2, 0.0F);
      }

      return fromList(var0);
   }

   public static vzc12Cma41Hd3B proceduralGyro() {
      byte var0 = 24;
      float var1 = 0.45F;
      ArrayList var2 = new ArrayList(var0 * 18);

      for (int var3 = 0; var3 < var0; var3++) {
         double var4 = var3 * Math.PI * 2.0 / var0;
         double var6 = (var3 + 1) * Math.PI * 2.0 / var0;
         float var8 = (float)Math.cos(var4) * var1;
         float var9 = (float)Math.sin(var4) * var1;
         float var10 = (float)Math.cos(var6) * var1;
         float var11 = (float)Math.sin(var6) * var1;
         r0sjTv3R(var2, var8, var9, 0.0F, var10, var11, 0.0F);
         r0sjTv3R(var2, var8, 0.0F, var9, var10, 0.0F, var11);
         r0sjTv3R(var2, 0.0F, var8, var9, 0.0F, var10, var11);
      }

      return fromList(var2);
   }

   public static void r0sjTv3R(List<Float> var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0.add(var1);
      var0.add(var2);
      var0.add(var3);
      var0.add(var4);
      var0.add(var5);
      var0.add(var6);
   }

   public static vzc12Cma41Hd3B unitPyramid() {
      ArrayList var0 = new ArrayList(48);
      float var1 = 0.5F;
      float[][] var2 = new float[][]{{-var1, -var1}, {var1, -var1}, {var1, var1}, {-var1, var1}};

      for (int var3 = 0; var3 < 4; var3++) {
         float[] var4 = var2[var3];
         float[] var5 = var2[(var3 + 1) % 4];
         r0sjTv3R(var0, var4[0], -var1, var4[1], var5[0], -var1, var5[1]);
         r0sjTv3R(var0, var4[0], -var1, var4[1], 0.0F, var1, 0.0F);
      }

      return fromList(var0);
   }

   public boolean isEmpty() {
      return this.edges.length < 6;
   }

   public static vzc12Cma41Hd3B proceduralHeart() {
      byte var0 = 48;
      ArrayList var1 = new ArrayList(var0 * 12);
      float[] var2 = new float[var0];
      float[] var3 = new float[var0];

      for (int var4 = 0; var4 < var0; var4++) {
         double var5 = var4 * (Math.PI * 2) / var0;
         double var7 = 16.0 * Math.pow(Math.sin(var5), 3.0);
         double var9 = 13.0 * Math.cos(var5) - 5.0 * Math.cos(2.0 * var5) - 2.0 * Math.cos(3.0 * var5) - Math.cos(4.0 * var5);
         var2[var4] = (float)(var7 / 34.0);
         var3[var4] = (float)(var9 / 34.0);
      }

      float var11 = 0.12F;

      for (int var12 = 0; var12 < var0; var12++) {
         int var6 = (var12 + 1) % var0;
         r0sjTv3R(var1, var2[var12], var3[var12], var11, var2[var6], var3[var6], var11);
         r0sjTv3R(var1, var2[var12], var3[var12], -var11, var2[var6], var3[var6], -var11);
         if (var12 % 3 == 0) {
            r0sjTv3R(var1, var2[var12], var3[var12], var11, var2[var12], var3[var12], -var11);
         }
      }

      return fromList(var1);
   }

   public static vzc12Cma41Hd3B proceduralTorus(int var0, int var1) {
      int var2 = Math.max(6, var0);
      int var3 = Math.max(4, var1);
      float var4 = 0.38F;
      float var5 = 0.13F;
      float[][][] var6 = new float[var2][var3][3];

      for (int var7 = 0; var7 < var2; var7++) {
         double var8 = var7 * Math.PI * 2.0 / var2;
         double var10 = Math.cos(var8);
         double var12 = Math.sin(var8);

         for (int var14 = 0; var14 < var3; var14++) {
            double var15 = var14 * Math.PI * 2.0 / var3;
            double var17 = var4 + var5 * Math.cos(var15);
            var6[var7][var14][0] = (float)(var10 * var17);
            var6[var7][var14][1] = (float)(var5 * Math.sin(var15));
            var6[var7][var14][2] = (float)(var12 * var17);
         }
      }

      ArrayList var19 = new ArrayList(var2 * var3 * 12);

      for (int var20 = 0; var20 < var2; var20++) {
         int var9 = (var20 + 1) % var2;

         for (int var21 = 0; var21 < var3; var21++) {
            int var11 = (var21 + 1) % var3;
            r0sjTv3R(
               var19, var6[var20][var21][0], var6[var20][var21][1], var6[var20][var21][2], var6[var9][var21][0], var6[var9][var21][1], var6[var9][var21][2]
            );
            r0sjTv3R(
               var19, var6[var20][var21][0], var6[var20][var21][1], var6[var20][var21][2], var6[var20][var11][0], var6[var20][var11][1], var6[var20][var11][2]
            );
         }
      }

      return fromList(var19);
   }

   public static vzc12Cma41Hd3B proceduralHelix() {
      byte var0 = 36;
      float var1 = 0.26F;
      float var2 = 1.0F;
      float var3 = 2.0F;
      ArrayList var4 = new ArrayList(var0 * 24);
      float[] var5 = new float[var0 + 1];
      float[] var6 = new float[var0 + 1];
      float[] var7 = new float[var0 + 1];
      float[] var8 = new float[var0 + 1];
      float[] var9 = new float[var0 + 1];
      float[] var10 = new float[var0 + 1];

      for (int var11 = 0; var11 <= var0; var11++) {
         float var12 = (float)var11 / var0;
         double var13 = var12 * var3 * Math.PI * 2.0;
         float var15 = (var12 - 0.5F) * var2;
         var5[var11] = (float)Math.cos(var13) * var1;
         var6[var11] = var15;
         var7[var11] = (float)Math.sin(var13) * var1;
         var8[var11] = -var5[var11];
         var9[var11] = var15;
         var10[var11] = -var7[var11];
      }

      for (int var16 = 0; var16 < var0; var16++) {
         r0sjTv3R(var4, var5[var16], var6[var16], var7[var16], var5[var16 + 1], var6[var16 + 1], var7[var16 + 1]);
         r0sjTv3R(var4, var8[var16], var9[var16], var10[var16], var8[var16 + 1], var9[var16 + 1], var10[var16 + 1]);
      }

      for (byte var17 = 0; var17 <= var0; var17 += 4) {
         r0sjTv3R(var4, var5[var17], var6[var17], var7[var17], var8[var17], var9[var17], var10[var17]);
      }

      return fromList(var4);
   }
}
