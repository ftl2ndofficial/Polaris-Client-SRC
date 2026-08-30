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
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;

@nGBvL
@Ml5nP
@dtp3NYrM8Z
public final class xebPE1LVSYyweaucH {
   public static final float FLOAT_VALUE_2 = 0.999F;
   public transient float floatValue;
   public static final Gson GSON = new GsonBuilder().create();
   private transient float[][][] floats5;
   public static final float FLOAT_VALUE = 0.9F;
   private transient float[][] floats3;
   private transient float[][] floats7;
   public int[] ints;
   public static final float FLOAT_VALUE_3 = 1.0E-8F;
   private transient float[][][] floats6;
   public float[][][] floats;
   private transient float[][] floats8;
   public float[][] floats2;
   public transient int intValue;
   private transient float[][] floats4;
   public transient float floatValue2;

   public xebPE1LVSYyweaucH(int... var1) {
      this.ints = (int[])var1.clone();
      int var2 = var1.length - 1;
      this.floats = new float[var2][][];
      this.floats2 = new float[var2][];

      for (int var3 = 0; var3 < var2; var3++) {
         int var4 = var1[var3];
         int var5 = var1[var3 + 1];
         this.floats[var3] = new float[var5][var4];
         this.floats2[var3] = new float[var5];
         float var6 = (float)Math.sqrt(6.0 / (var4 + var5));

         for (int var7 = 0; var7 < var5; var7++) {
            for (int var8 = 0; var8 < var4; var8++) {
               this.floats[var3][var7][var8] = (ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * var6;
            }
         }
      }
   }

   public xebPE1LVSYyweaucH() {
   }

   public void invoke2(float[][] var1, float[][] var2, int var3, float var4) {
      this.ETGBpkZkUAW();
      this.l7ez6LfpsaHX();
      int var5 = var1.length;
      int[] var6 = new int[var5];
      int var7 = 0;

      while (var7 < var5) {
         var6[var7] = var7++;
      }

      var7 = this.floats.length;

      for (int var8 = 0; var8 < var3; var8++) {
         MJJCf08Y8(var6);

         for (int var9 = 0; var9 < var5; var9++) {
            int var10 = var6[var9];
            this.resolve(var1[var10]);
            this.intValue++;
            this.floatValue *= 0.9F;
            this.floatValue2 *= 0.999F;
            float[] var11 = this.floats3[var7];
            float[] var12 = this.floats4[var7];
            float[] var13 = var2[var10];

            for (int var14 = 0; var14 < var11.length; var14++) {
               var12[var14] = var11[var14] - var13[var14];
            }

            for (int var33 = var7 - 1; var33 >= 1; var33--) {
               float[] var15 = this.floats4[var33];
               float[] var16 = this.floats4[var33 + 1];
               float[][] var17 = this.floats[var33];
               float[] var18 = this.floats3[var33];

               for (int var19 = 0; var19 < var15.length; var19++) {
                  var15[var19] = 0.0F;
               }

               for (int var39 = 0; var39 < var16.length; var39++) {
                  float var20 = var16[var39];
                  float[] var21 = var17[var39];

                  for (int var22 = 0; var22 < var15.length; var22++) {
                     var15[var22] += var20 * var21[var22];
                  }
               }

               for (int var40 = 0; var40 < var15.length; var40++) {
                  float var42 = var18[var40];
                  var15[var40] *= 1.0F - var42 * var42;
               }
            }

            float var34 = 1.0F / (1.0F - this.floatValue);
            float var35 = 1.0F / (1.0F - this.floatValue2);

            for (int var36 = 0; var36 < var7; var36++) {
               float[] var37 = this.floats3[var36];
               float[] var38 = this.floats4[var36 + 1];
               float[][] var41 = this.floats[var36];
               float[] var43 = this.floats2[var36];
               float[][] var44 = this.floats5[var36];
               float[][] var45 = this.floats6[var36];
               float[] var23 = this.floats7[var36];
               float[] var24 = this.floats8[var36];

               for (int var25 = 0; var25 < var38.length; var25++) {
                  float var26 = var38[var25];
                  var23[var25] = 0.9F * var23[var25] + 0.100000024F * var26;
                  var24[var25] = 0.999F * var24[var25] + 9.999871E-4F * var26 * var26;
                  var43[var25] -= var4 * (var23[var25] * var34) / ((float)Math.sqrt(var24[var25] * var35) + 1.0E-8F);
                  float[] var27 = var41[var25];
                  float[] var28 = var44[var25];
                  float[] var29 = var45[var25];

                  for (int var30 = 0; var30 < var37.length; var30++) {
                     float var31 = var26 * var37[var30];
                     var28[var30] = 0.9F * var28[var30] + 0.100000024F * var31;
                     var29[var30] = 0.999F * var29[var30] + 9.999871E-4F * var31 * var31;
                     var27[var30] -= var4 * (var28[var30] * var34) / ((float)Math.sqrt(var29[var30] * var35) + 1.0E-8F);
                  }
               }
            }
         }
      }
   }

   public void ETGBpkZkUAW() {
      if (this.floats3 == null) {
         this.floats3 = new float[this.ints.length][];

         for (int var1 = 0; var1 < this.ints.length; var1++) {
            this.floats3[var1] = new float[this.ints[var1]];
         }
      }
   }

   public static xebPE1LVSYyweaucH resolve2(Path var0) {
      try {
         if (!Files.isRegularFile(var0)) {
            return null;
         }

         try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            xebPE1LVSYyweaucH var3 = (xebPE1LVSYyweaucH)GSON.fromJson(var2, xebPE1LVSYyweaucH.class);
            return var3 != null && var3.check() ? var3 : null;
         }
      } catch (Throwable var7) {
         return null;
      }
   }

   public float measure(float[][] var1, float[][] var2) {
      this.ETGBpkZkUAW();
      double var3 = 0.0;

      for (int var5 = 0; var5 < var1.length; var5++) {
         float[] var6 = this.resolve(var1[var5]);
         float[] var7 = var2[var5];

         for (int var8 = 0; var8 < var6.length; var8++) {
            float var9 = var6[var8] - var7[var8];
            var3 += var9 * var9;
         }
      }

      return (float)(var3 / Math.max(1, var1.length));
   }

   public boolean check2(int var1, int var2) {
      return this.check() && this.ints[0] == var1 && this.ints[this.ints.length - 1] == var2;
   }

   public boolean check() {
      return this.ints != null && this.ints.length >= 2 && this.floats != null && this.floats2 != null;
   }

   public void l7ez6LfpsaHX() {
      this.floats4 = new float[this.ints.length][];

      for (int var1 = 0; var1 < this.ints.length; var1++) {
         this.floats4[var1] = new float[this.ints[var1]];
      }

      int var5 = this.floats.length;
      this.floats5 = new float[var5][][];
      this.floats6 = new float[var5][][];
      this.floats7 = new float[var5][];
      this.floats8 = new float[var5][];

      for (int var2 = 0; var2 < var5; var2++) {
         int var3 = this.ints[var2 + 1];
         int var4 = this.ints[var2];
         this.floats5[var2] = new float[var3][var4];
         this.floats6[var2] = new float[var3][var4];
         this.floats7[var2] = new float[var3];
         this.floats8[var2] = new float[var3];
      }

      this.intValue = 0;
      this.floatValue = 1.0F;
      this.floatValue2 = 1.0F;
   }

   public float[] resolve(float[] var1) {
      this.ETGBpkZkUAW();
      System.arraycopy(var1, 0, this.floats3[0], 0, this.ints[0]);
      int var2 = this.floats.length;

      for (int var3 = 0; var3 < var2; var3++) {
         float[] var4 = this.floats3[var3];
         float[] var5 = this.floats3[var3 + 1];
         float[][] var6 = this.floats[var3];
         float[] var7 = this.floats2[var3];
         boolean var8 = var3 == var2 - 1;

         for (int var9 = 0; var9 < var5.length; var9++) {
            float var10 = var7[var9];
            float[] var11 = var6[var9];

            for (int var12 = 0; var12 < var4.length; var12++) {
               var10 += var11[var12] * var4[var12];
            }

            var5[var9] = var8 ? var10 : (float)Math.tanh(var10);
         }
      }

      return this.floats3[this.ints.length - 1];
   }

   public boolean check3(Path var1) {
      try {
         Files.createDirectories(var1.getParent());

         try (BufferedWriter var2 = Files.newBufferedWriter(var1, StandardCharsets.UTF_8)) {
            GSON.toJson(this, var2);
         }

         return true;
      } catch (Throwable var7) {
         return false;
      }
   }

   public static void MJJCf08Y8(int[] var0) {
      for (int var1 = var0.length - 1; var1 > 0; var1--) {
         int var2 = ThreadLocalRandom.current().nextInt(var1 + 1);
         int var3 = var0[var1];
         var0[var1] = var0[var2];
         var0[var2] = var3;
      }
   }
}
