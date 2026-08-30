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


@VaQXV
@esYAbDw
public final class l9hoeiUq6hy {
   public l9hoeiUq6hy() {
   }

   public static void drawRefreshIcon(GuiRenderUtil var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var3 * 0.85F;
      float var7 = var3 * 0.85F;
      float var8 = var1 - var6 / 2.0F;
      float var9 = var2 - var7 / 2.0F;
      GuiRenderUtil.rect(var8, var9, var6, var7, 1.5F, var5);
      float var10 = 1.4F;
      GuiRenderUtil.rect(var8 + var10, var9 + var10, var6 - var10 * 2.0F, var7 * 0.32F, 1.0F, ColorUtil.rgba(0, 0, 0, var5 >>> 24 & 0xFF));
      float var11 = var6 * 0.18F;
      float var12 = var7 * 0.18F;
      GuiRenderUtil.rect(var1 + var6 * 0.16F, var9 + var10 + 0.6F, var11 * 0.55F, var12, 0.6F, ColorUtil.rgba(0, 0, 0, var5 >>> 24 & 0xFF));
      float var13 = var6 * 0.55F;
      float var14 = var7 * 0.38F;
      GuiRenderUtil.rect(var1 - var13 / 2.0F, var9 + var7 - var14 - var10, var13, var14, 1.0F, ColorUtil.rgba(0, 0, 0, (var5 >>> 24 & 0xFF) / 2));
   }

   public static void drawCrossIcon(GuiRenderUtil var0, float var1, float var2, float var3, float var4, int var5) {
      int var6 = Math.max(6, (int)(var3 * 1.4F));
      float var7 = var3 / 2.0F;

      for (int var8 = 0; var8 <= var6; var8++) {
         float var9 = (float)var8 / var6;
         float var10 = -var7 + var3 * var9;
         GuiRenderUtil.rect(var1 + var10 - var4 / 2.0F, var2 + var10 - var4 / 2.0F, var4, var4, var4 / 2.0F, var5);
         GuiRenderUtil.rect(var1 + var10 - var4 / 2.0F, var2 - var10 - var4 / 2.0F, var4, var4, var4 / 2.0F, var5);
      }
   }

   public static void drawHamburgerOrClose(GuiRenderUtil var0, float var1, float var2, float var3, boolean var4, int var5) {
      float var6 = var1 + var3 / 2.0F;
      float var7 = var2 + var3 / 2.0F;
      if (var4) {
         float var8 = 11.0F;
         float var9 = 1.8F;
         GuiRenderUtil.rect(var6 - var8 / 2.0F, var7 - var9 / 2.0F, var8, var9, 1.0F, var5);
         GuiRenderUtil.rect(var6 - var9 / 2.0F, var7 - var8 / 2.0F, var9, var8, 1.0F, var5);
      } else {
         float var13 = 13.0F;
         float var14 = 1.8F;
         float var10 = 3.5F;
         float var11 = var7 - (var14 * 3.0F + var10 * 2.0F) / 2.0F;
         float var12 = var6 - var13 / 2.0F;
         GuiRenderUtil.rect(var12, var11, var13, var14, 1.0F, var5);
         GuiRenderUtil.rect(var12, var11 + var14 + var10, var13, var14, 1.0F, var5);
         GuiRenderUtil.rect(var12, var11 + (var14 + var10) * 2.0F, var13, var14, 1.0F, var5);
      }
   }

   public static void drawPlusIcon(GuiRenderUtil var0, float var1, float var2, float var3, int var4) {
      float var5 = var1 + var3 / 2.0F;
      float var6 = var2 + var3 / 2.0F;
      float var7 = 11.0F;
      float var8 = 1.8F;
      GuiRenderUtil.rect(var5 - var7 / 2.0F, var6 - var8 / 2.0F, var7, var8, 1.0F, var4);
      GuiRenderUtil.rect(var5 - var8 / 2.0F, var6 - var7 / 2.0F, var8, var7, 1.0F, var4);
   }
}
