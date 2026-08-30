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


@esYAbDw
@SRt3sbY
@VaQXV
public final class dISktrB0tX3pazQse {
   public dISktrB0tX3pazQse() {
   }

   public static void drawModel(float var0, float var1, float var2, float var3, float var4) {
      if (!(var2 <= 1.0F) && !(var3 <= 1.0F) && !(var4 <= 0.001F)) {
         wktOcMD0o(var0, var1, var2, var3, var4);
         fTsSGWkjg(var0, var1, var2, var3, -0.25F, 0.0F, 0.0F, 0.375F, var4);
         fTsSGWkjg(var0, var1, var2, var3, 0.0F, 0.25F, 0.0F, 0.375F, var4);
         fTsSGWkjg(var0, var1, var2, var3, -0.25F, 0.25F, 0.375F, 0.75F, var4);
         fTsSGWkjg(var0, var1, var2, var3, -0.5F, -0.25F, 0.375F, 0.75F, var4);
         fTsSGWkjg(var0, var1, var2, var3, 0.25F, 0.5F, 0.375F, 0.75F, var4);
         fTsSGWkjg(var0, var1, var2, var3, -0.25F, 0.25F, 0.75F, 1.0F, var4);
      }
   }

   public static void fTsSGWkjg(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = var0 + var4 * var2;
      float var10 = var1 - var7 * var3;
      float var11 = (var5 - var4) * var2;
      float var12 = (var7 - var6) * var3;
      int var13 = ColorUtil.rgba(86, 112, 162, Math.round(82.0F * var8));
      int var14 = ColorUtil.rgba(155, 188, 238, Math.round(65.0F * var8));
      GuiRenderUtil.outline(var9, var10, var11, var12, 1.5F, 1.0F, var14);
      GuiRenderUtil.rect(var9, var10, var11, var12, 1.5F, var13);
   }

   public static boolean hitModel(float var0, float var1) {
      if (var1 < 0.0F || var1 > 1.0F) {
         return false;
      }

      if (fMvZMlxRbojx(var0, var1, -0.25F, 0.25F, 0.75F, 1.0F)) {
         return true;
      }

      if (fMvZMlxRbojx(var0, var1, -0.25F, 0.25F, 0.375F, 0.75F)) {
         return true;
      }

      if (fMvZMlxRbojx(var0, var1, -0.5F, -0.25F, 0.375F, 0.75F)) {
         return true;
      }

      if (fMvZMlxRbojx(var0, var1, 0.25F, 0.5F, 0.375F, 0.75F)) {
         return true;
      }

      if (var1 <= 0.375F) {
         if (var0 >= -0.25F && var0 < 0.0F) {
            return true;
         }

         if (var0 >= 0.0F && var0 <= 0.25F) {
            return true;
         }
      }

      return false;
   }

   public static float[] toScreen(float var0, float var1, float var2, float var3, float var4, float var5) {
      return new float[]{var0 + var4 * var2, var1 - var5 * var3};
   }

   public static boolean fMvZMlxRbojx(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var0 >= var2 && var0 <= var3 && var1 >= var4 && var1 <= var5;
   }

   public static void wktOcMD0o(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var1 - var3;
      GuiRenderUtil.rect(var0 - var2 * 0.52F, var5 - 4.0F, var2 * 1.04F, var3 + 10.0F, 1.5F, ColorUtil.rgba(70, 95, 140, Math.round(10.0F * var4)));
      GuiRenderUtil.rect(var0 - var2 * 0.25F, var1 - 1.0F, var2 * 0.5F, 6.0F, 1.5F, ColorUtil.rgba(95, 160, 255, Math.round(20.0F * var4)));
   }
}
