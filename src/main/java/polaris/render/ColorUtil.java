package polaris.render;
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


@esYAbDw
@VaQXV
@dtp3NYrM8Z
@SRt3sbY
@nGBvL
public final class ColorUtil {
   public static final int WHITE = rgba(255, 255, 255, 255);
   public static final int TRANSPARENT = rgba(0, 0, 0, 0);

   public ColorUtil() {
   }

   public static int fromHsv(float var0, float var1, float var2, int var3) {
      float var4 = Math.floorMod(Math.round(var0), 360) / 360.0F;
      float var5 = PqzXAySLX(var1);
      float var6 = PqzXAySLX(var2);
      int var7 = (int)Math.floor(var4 * 6.0F);
      float var8 = var4 * 6.0F - var7;
      float var9 = var6 * (1.0F - var5);
      float var10 = var6 * (1.0F - var8 * var5);
      float var11 = var6 * (1.0F - (1.0F - var8) * var5);
      float var12;
      float var13;
      float var14;
      switch (var7 % 6) {
         case 0:
            var12 = var6;
            var13 = var11;
            var14 = var9;
            break;
         case 1:
            var12 = var10;
            var13 = var6;
            var14 = var9;
            break;
         case 2:
            var12 = var9;
            var13 = var6;
            var14 = var11;
            break;
         case 3:
            var12 = var9;
            var13 = var10;
            var14 = var6;
            break;
         case 4:
            var12 = var11;
            var13 = var9;
            var14 = var6;
            break;
         default:
            var12 = var6;
            var13 = var9;
            var14 = var10;
      }

      return rgba(Math.round(var12 * 255.0F), Math.round(var13 * 255.0F), Math.round(var14 * 255.0F), var3);
   }

   public static int multRed(int var0, float var1) {
      float var2 = Math.max(1.0E-4F, var1);
      return rgba(getRed(var0), Math.round(Math.min(255.0F, getGreen(var0) / var2)), Math.round(Math.min(255.0F, getBlue(var0) / var2)), getAlpha(var0));
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int getRed(int var0) {
      return var0 >>> 16 & 0xFF;
   }

   public static int withAlpha(int var0, int var1) {
      return rgba(getRed(var0), getGreen(var0), getBlue(var0), var1);
   }

   public static int getGreen(int var0) {
      return var0 >>> 8 & 0xFF;
   }

   public static int getAlpha(int var0) {
      return var0 >>> 24 & 0xFF;
   }

   public static int rgba(int var0, int var1, int var2, int var3, float var4) {
      return rgba(var0, var1, var2, Math.round(var3 * var4));
   }

   public static int cZKtmHCdBx(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public static int tintForDamage(int var0, float var1) {
      return lerpColor(var0, rgba(255, 60, 60, getAlpha(var0)), PqzXAySLX(var1) * 0.45F);
   }

   public static int multAlpha(int var0, float var1) {
      return withAlpha(var0, Math.round(getAlpha(var0) * PqzXAySLX(var1)));
   }

   public static float PqzXAySLX(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static int rgba(int var0, int var1, int var2, int var3) {
      return cZKtmHCdBx(var3) << 24 | cZKtmHCdBx(var0) << 16 | cZKtmHCdBx(var1) << 8 | cZKtmHCdBx(var2);
   }

   public static int lerpColor(int var0, int var1, float var2) {
      float var3 = PqzXAySLX(var2);
      return rgba(
         Math.round(getRed(var0) + (getRed(var1) - getRed(var0)) * var3),
         Math.round(getGreen(var0) + (getGreen(var1) - getGreen(var0)) * var3),
         Math.round(getBlue(var0) + (getBlue(var1) - getBlue(var0)) * var3),
         Math.round(getAlpha(var0) + (getAlpha(var1) - getAlpha(var0)) * var3)
      );
   }

   public static float[] hsv(int var0) {
      float var1 = getRed(var0) / 255.0F;
      float var2 = getGreen(var0) / 255.0F;
      float var3 = getBlue(var0) / 255.0F;
      float var4 = Math.max(var1, Math.max(var2, var3));
      float var5 = Math.min(var1, Math.min(var2, var3));
      float var6 = var4 - var5;
      float var7 = 0.0F;
      if (var6 > 1.0E-4F) {
         if (var4 == var1) {
            var7 = (var2 - var3) / var6 % 6.0F;
         } else if (var4 == var2) {
            var7 = (var3 - var1) / var6 + 2.0F;
         } else {
            var7 = (var1 - var2) / var6 + 4.0F;
         }

         var7 *= 60.0F;
         if (var7 < 0.0F) {
            var7 += 360.0F;
         }
      }

      float var8 = var4 <= 1.0E-4F ? 0.0F : var6 / var4;
      return new float[]{var7, var8, var4};
   }

   public static int interpolateColor(int var0, int var1, float var2) {
      return lerpColor(var0, var1, var2);
   }

   public static int scaleAlpha(int var0, float var1) {
      return multAlpha(var0, var1);
   }
}
