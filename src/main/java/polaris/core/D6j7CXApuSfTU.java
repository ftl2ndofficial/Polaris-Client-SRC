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


import java.awt.Color;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.ColorHelper;

@nGBvL
@Ml5nP
@dtp3NYrM8Z
@VaQXV
public final class D6j7CXApuSfTU {
   public static final int red = new Color(255, 64, 64).getRGB();
   public static final int yellow = new Color(255, 255, 64).getRGB();
   public static final int green = new Color(64, 255, 64).getRGB();
   public static final int orange = new Color(255, 128, 32).getRGB();

   public D6j7CXApuSfTU() {
   }

   public static int getBlue(int var0) {
      return var0 & 0xFF;
   }

   public static int red(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int colorForRectsBlack$() {
      return new Color(26, 26, 26, 255).getRGB();
   }

   public static int colorForRectsCustom$() {
      return new Color(91, 63, 212, 255).getRGB();
   }

   public static int getRed(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int interpolate(int var0, int var1, float var2) {
      return interpolateColor(var0, var1, var2);
   }

   public static int applyOpacity(int var0, float var1) {
      return ColorHelper.getArgb(
         (int)(ColorHelper.getAlpha(var0) * (var1 / 255.0F)), ColorHelper.getRed(var0), ColorHelper.getGreen(var0), ColorHelper.getBlue(var0)
      );
   }

   public static int getAlpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static int interpolateInt(int var0, int var1, double var2) {
      return interpolateD(var0, var1, var2).intValue();
   }

   public static float bluef(int var0) {
      return blue(var0) / 255.0F;
   }

   public static int getColor(int var0) {
      return getColor(var0, var0, var0);
   }

   public static int alpha(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static int[] genGradientForText(int var0, int var1, int var2) {
      int var3 = Math.max(0, var2);
      int[] var4 = new int[var3];
      if (var3 == 0) {
         return var4;
      }

      if (var3 == 1) {
         var4[0] = var0;
         return var4;
      }

      for (int var5 = 0; var5 < var3; var5++) {
         var4[var5] = overCol(var0, var1, (float)var5 / (var3 - 1));
      }

      return var4;
   }

   public static float greenf(int var0) {
      return green(var0) / 255.0F;
   }

   public static int interpolateColor(int var0, int var1, float var2) {
      float var3 = MathHelper.clamp(var2, 0.0F, 1.0F);
      int var4 = interpolateInt(getRed(var0), getRed(var1), var3);
      int var5 = interpolateInt(getGreen(var0), getGreen(var1), var3);
      int var6 = interpolateInt(getBlue(var0), getBlue(var1), var3);
      int var7 = interpolateInt(getAlpha(var0), getAlpha(var1), var3);
      return getColor(var4, var5, var6, var7);
   }

   public static int calculateHuyDegrees(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      long var4 = (var2 / Math.max(1, var0) + var1) % 360L;
      return (int)var4;
   }

   public static int blue(int var0) {
      return var0 & 0xFF;
   }

   public static int reAlphaInt(int var0, int var1) {
      return MathHelper.clamp(var1, 0, 255) << 24 | var0 & 16777215;
   }

   public static float alphaf(int var0) {
      return alpha(var0) / 255.0F;
   }

   public static int overCol(int var0, int var1, float var2) {
      float var3 = MathHelper.clamp(var2, 0.0F, 1.0F);
      return getColor(
         MathHelper.lerp(var3, red(var0), red(var1)),
         MathHelper.lerp(var3, green(var0), green(var1)),
         MathHelper.lerp(var3, blue(var0), blue(var1)),
         MathHelper.lerp(var3, alpha(var0), alpha(var1))
      );
   }

   public static int getColor(int var0, int var1, int var2) {
      return getColor(var0, var1, var2, 255);
   }

   public static int getColor(int var0, float var1) {
      return getColor(var0, Math.round(var1 * 255.0F));
   }

   public static float[] rgba(int var0) {
      return new float[]{(var0 >> 16 & 0xFF) / 255.0F, (var0 >> 8 & 0xFF) / 255.0F, (var0 & 0xFF) / 255.0F, (var0 >> 24 & 0xFF) / 255.0F};
   }

   public static Double interpolateD(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static int getColor(int var0, int var1) {
      return getColor(var0, var0, var0, var1);
   }

   public static int green(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static float redf(int var0) {
      return red(var0) / 255.0F;
   }

   public static int multRedAndAlpha(int var0, float var1, float var2) {
      return var1 != 0.0F && !Float.isNaN(var1)
         ? getColor(red(var0), Math.round(green(var0) / var1), Math.round(blue(var0) / var1), Math.round(alpha(var0) * var2))
         : getColor(red(var0), green(var0), blue(var0), Math.round(alpha(var0) * var2));
   }

   public static int astolfo(int var0, int var1, float var2, float var3, float var4) {
      float var5 = 90.0F;
      float var6 = calculateHuyDegrees(var0, var1);
      float var7 = (var6 + var1 * var5) % 360.0F;
      int var8 = Color.HSBtoRGB(var7 / 360.0F, MathHelper.clamp(var2, 0.0F, 1.0F), MathHelper.clamp(var3, 0.0F, 1.0F));
      return reAlphaInt(var8, MathHelper.clamp((int)(var4 * 255.0F), 0, 255));
   }

   public static int getGreen(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int[] getRGB(int var0) {
      return new int[]{red(var0), green(var0), blue(var0)};
   }

   public static int setAlpha(int var0, int var1) {
      return var0 & 16777215 | MathHelper.clamp(var1, 0, 255) << 24;
   }

   public static int colorForTextCustom$() {
      return new Color(130, 100, 210, 255).getRGB();
   }

   public static int rgba(int var0, int var1, int var2, int var3) {
      return getColor(var0, var1, var2, var3);
   }

   public static int colorForTextWhite$() {
      return new Color(255, 255, 255, 255).getRGB();
   }

   public static int getColor(int var0, int var1, int var2, int var3) {
      return ColorHelper.getArgb(
         MathHelper.clamp(var3, 0, 255),
         MathHelper.clamp(var0, 0, 255),
         MathHelper.clamp(var1, 0, 255),
         MathHelper.clamp(var2, 0, 255)
      );
   }

   public static int toColor(String var0) {
      if (var0 != null && var0.startsWith("#")) {
         int var1 = Integer.parseInt(var0.substring(1), 16);
         return setAlpha(var1, 255);
      } else {
         return colorForTextWhite$();
      }
   }
}
