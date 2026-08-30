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


@Ml5nP
@esYAbDw
@SRt3sbY
@VaQXV
public final class NelpIEkX7ylsIamqB6 {
   public static final float SCROLLBAR_W = 4.0F;
   public static final FontFamily FONT_BOLD = FontFamily.INTER_BOLD;
   public static final FontFamily FONT = FontFamily.INTER_SEMI;
   public static final float SCROLLBAR_GAP = 5.0F;

   public NelpIEkX7ylsIamqB6() {
   }

   public static void switchTrack(float var0, float var1, float var2, float var3, boolean var4, boolean var5, int var6, float var7) {
      float var8 = var3 * 0.5F;
      if (var4) {
         glow(var0, var1, var2, var3, var8, var6, 0.7F, var7);
         GuiRenderUtil.rect(
            var0,
            var1,
            var2,
            var3,
            var8,
            accentAlpha(var6, 210, var7),
            accentAlpha(var6, 210, var7),
            accentAlpha(var6, 140, var7),
            accentAlpha(var6, 140, var7)
         );
      } else {
         int var9 = ColorUtil.rgba(255, 255, 255, RkzwPy(var5 ? 22 : 14, var7));
         int var10 = ColorUtil.rgba(255, 255, 255, RkzwPy(var5 ? 12 : 7, var7));
         GuiRenderUtil.rect(var0, var1, var2, var3, var8, var9, var9, var10, var10);
         GuiRenderUtil.outline(var0, var1, var2, var3, var8, 0.7F, ColorUtil.rgba(255, 255, 255, RkzwPy(24, var7)));
      }

      float var11 = var3 * 0.5F - 2.0F;
      float var12 = var4 ? var0 + var2 - var11 - 2.0F : var0 + var11 + 2.0F;
      GuiRenderUtil.rect(var12 - var11, var1 + 2.0F, var11 * 2.0F, var11 * 2.0F, var11, ColorUtil.rgba(248, 249, 252, RkzwPy(255, var7)));
   }

   public static int hairline(float var0) {
      return ColorUtil.rgba(255, 255, 255, RkzwPy(16, var0));
   }

   public static void pill(float var0, float var1, float var2, float var3, boolean var4, boolean var5, int var6, float var7) {
      float var8 = var3 * 0.32F;
      if (var4) {
         glow(var0, var1, var2, var3, var8, var6, 0.9F, var7);
         GuiRenderUtil.rect(
            var0, var1, var2, var3, var8, accentAlpha(var6, 120, var7), accentAlpha(var6, 120, var7), accentAlpha(var6, 62, var7), accentAlpha(var6, 62, var7)
         );
         GuiRenderUtil.outline(var0, var1, var2, var3, var8, 0.9F, accentAlpha(var6, 190, var7));
         GuiRenderUtil.rect(var0 + var2 * 0.24F, var1 + var3 - 1.6F, var2 * 0.52F, 1.6F, 0.8F, accentAlpha(var6, 255, var7));
      } else {
         int var9 = ColorUtil.rgba(255, 255, 255, RkzwPy(var5 ? 20 : 9, var7));
         int var10 = ColorUtil.rgba(255, 255, 255, RkzwPy(var5 ? 10 : 4, var7));
         GuiRenderUtil.rect(var0, var1, var2, var3, var8, var9, var9, var10, var10);
         if (var5) {
            GuiRenderUtil.outline(var0, var1, var2, var3, var8, 0.7F, ColorUtil.rgba(255, 255, 255, RkzwPy(34, var7)));
         }
      }
   }

   public static void topHighlight(float var0, float var1, float var2, float var3, int var4) {
      float var5 = Math.max(1.0F, var3 * 0.7F);
      if (!(var2 - var5 * 2.0F <= 0.0F)) {
         int var6 = ColorUtil.rgba(255, 255, 255, var4);
         int var7 = ColorUtil.rgba(255, 255, 255, 0);
         float var8 = (var2 - var5 * 2.0F) * 0.5F;
         GuiRenderUtil.rect(var0 + var5, var1 + 0.4F, var8, 1.0F, 0.0F, var7, var6, var6, var7);
         GuiRenderUtil.rect(var0 + var5 + var8, var1 + 0.4F, var8, 1.0F, 0.0F, var6, var7, var7, var6);
      }
   }

   public static void emptyState(float var0, float var1, float var2, float var3, String var4, String var5, float var6) {
      float var7 = GuiRenderUtil.textWidth(FONT_BOLD, var4, 10.0F);
      float var8 = var1 + var3 * 0.42F;
      GuiRenderUtil.text(FONT_BOLD, var4, var0 + (var2 - var7) * 0.5F, var8, 10.0F, muted(var6));
      if (var5 != null && !var5.isEmpty()) {
         float var9 = GuiRenderUtil.textWidth(FONT, var5, 8.5F);
         GuiRenderUtil.text(FONT, var5, var0 + (var2 - var9) * 0.5F, var8 + 14.0F, 8.5F, faint(var6));
      }
   }

   public static float[] scrollbar(float var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      if (!(var4 <= var3 + 1.0F) && !(var3 <= 8.0F)) {
         float var8 = 4.0F;
         float var9 = var0 + var2 - var8 - 2.0F;
         float var10 = Math.max(18.0F, var3 * (var3 / var4));
         float var11 = var3 - var10;
         float var12 = Math.max(0.0F, Math.min(1.0F, var5 / Math.max(1.0F, var4 - var3)));
         float var13 = var1 + var11 * var12;
         GuiRenderUtil.rect(var9, var1, var8, var3, var8 * 0.5F, ColorUtil.rgba(255, 255, 255, RkzwPy(8, var7)));
         GuiRenderUtil.rect(
            var9,
            var13,
            var8,
            var10,
            var8 * 0.5F,
            accentAlpha(var6, 190, var7),
            accentAlpha(var6, 190, var7),
            accentAlpha(var6, 110, var7),
            accentAlpha(var6, 110, var7)
         );
         return new float[]{var9, var1, var8, var3, var13, var10};
      } else {
         return null;
      }
   }

   public static void statusDot(float var0, float var1, float var2, int var3, float var4) {
      GuiRenderUtil.rect(var0 - var2 * 2.2F, var1 - var2 * 2.2F, var2 * 4.4F, var2 * 4.4F, var2 * 2.2F, ColorUtil.withAlpha(var3, RkzwPy(45, var4)));
      GuiRenderUtil.rect(var0 - var2, var1 - var2, var2 * 2.0F, var2 * 2.0F, var2, ColorUtil.withAlpha(var3, RkzwPy(255, var4)));
   }

   public static void card(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6) {
      int var7 = var6 ? ColorUtil.rgba(30, 31, 40, RkzwPy(226, var5)) : ColorUtil.rgba(23, 24, 31, RkzwPy(214, var5));
      int var8 = var6 ? ColorUtil.rgba(17, 17, 23, RkzwPy(230, var5)) : ColorUtil.rgba(13, 13, 18, RkzwPy(220, var5));
      GuiRenderUtil.rect(var0, var1, var2, var3, var4, var7, var7, var8, var8);
      GuiRenderUtil.outline(var0, var1, var2, var3, var4, 0.8F, ColorUtil.rgba(255, 255, 255, RkzwPy(var6 ? 20 : 14, var5)));
      topHighlight(var0, var1, var2, var4, RkzwPy(var6 ? 34 : 24, var5));
   }

   public static void inset(float var0, float var1, float var2, float var3, float var4, float var5) {
      int var6 = ColorUtil.rgba(6, 6, 9, RkzwPy(180, var5));
      int var7 = ColorUtil.rgba(10, 10, 14, RkzwPy(150, var5));
      GuiRenderUtil.rect(var0, var1, var2, var3, var4, var6, var6, var7, var7);
      GuiRenderUtil.outline(var0, var1, var2, var3, var4, 0.8F, ColorUtil.rgba(0, 0, 0, RkzwPy(90, var5)));
      GuiRenderUtil.rect(var0 + var4 * 0.6F, var1 + 0.8F, var2 - var4 * 1.2F, 1.0F, 0.0F, ColorUtil.rgba(0, 0, 0, RkzwPy(70, var5)));
   }

   public static void valueBar(float var0, float var1, float var2, float var3, float var4, int var5, float var6) {
      var4 = Math.max(0.0F, Math.min(1.0F, var4));
      GuiRenderUtil.rect(var0, var1, var2, var3, var3 * 0.5F, ColorUtil.rgba(255, 255, 255, RkzwPy(11, var6)));
      float var7 = Math.max(var3, var2 * var4);
      if (var4 > 0.001F) {
         GuiRenderUtil.rect(
            var0,
            var1,
            var7,
            var3,
            var3 * 0.5F,
            accentAlpha(var5, 230, var6),
            accentAlpha(var5, 160, var6),
            accentAlpha(var5, 160, var6),
            accentAlpha(var5, 230, var6)
         );
      }
   }

   public static void glow(float var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      if (!(var6 <= 0.01F)) {
         for (int var8 = 3; var8 >= 1; var8--) {
            float var9 = var8 * 2.2F;
            int var10 = ColorUtil.withAlpha(var5, RkzwPy(Math.round(18.0F * var6 / var8), var7));
            GuiRenderUtil.rect(var0 - var9, var1 - var9, var2 + var9 * 2.0F, var3 + var9 * 2.0F, var4 + var9, var10);
         }
      }
   }

   public static void card(float var0, float var1, float var2, float var3, float var4, float var5) {
      card(var0, var1, var2, var3, var4, var5, false);
   }

   public static int text(float var0) {
      return ColorUtil.rgba(232, 234, 241, RkzwPy(255, var0));
   }

   public static int muted(float var0) {
      return ColorUtil.rgba(146, 150, 162, RkzwPy(255, var0));
   }

   public static int accentAlpha(int var0, int var1, float var2) {
      return ColorUtil.withAlpha(var0, RkzwPy(var1, var2));
   }

   public static void divider(float var0, float var1, float var2, float var3) {
      if (!(var2 <= 2.0F)) {
         int var4 = ColorUtil.rgba(255, 255, 255, RkzwPy(26, var3));
         int var5 = ColorUtil.rgba(255, 255, 255, 0);
         float var6 = var2 * 0.5F;
         GuiRenderUtil.rect(var0, var1, var6, 1.0F, 0.0F, var5, var4, var4, var5);
         GuiRenderUtil.rect(var0 + var6, var1, var6, 1.0F, 0.0F, var4, var5, var5, var4);
      }
   }

   public static float sectionHeader(float var0, float var1, float var2, String var3, String var4, int var5, float var6) {
      float var7 = 9.0F;
      float var8 = var1 + 5.0F;
      GuiRenderUtil.rect(
         var0, var8, 2.0F, var7, 1.0F, accentAlpha(var5, 235, var6), accentAlpha(var5, 235, var6), accentAlpha(var5, 90, var6), accentAlpha(var5, 90, var6)
      );
      GuiRenderUtil.text(FONT_BOLD, var3, var0 + 8.0F, var8 - 0.5F, 9.5F, text(var6));
      if (var4 != null && !var4.isEmpty()) {
         float var9 = GuiRenderUtil.textWidth(FONT_BOLD, var4, 8.0F) + 10.0F;
         float var10 = var0 + var2 - var9;
         GuiRenderUtil.rect(var10, var8 - 1.5F, var9, 13.0F, 6.5F, accentAlpha(var5, 34, var6));
         GuiRenderUtil.outline(var10, var8 - 1.5F, var9, 13.0F, 6.5F, 0.7F, accentAlpha(var5, 90, var6));
         float var11 = GuiRenderUtil.textWidth(FONT_BOLD, var4, 8.0F);
         GuiRenderUtil.text(FONT_BOLD, var4, var10 + (var9 - var11) * 0.5F, var8 + 1.5F, 8.0F, accentAlpha(var5, 255, var6));
      }

      divider(var0, var1 + 19.0F, var2, var6);
      return var1 + 24.0F;
   }

   public static void chip(float var0, float var1, float var2, String var3, boolean var4, int var5, float var6) {
      int var7 = var4 ? accentAlpha(var5, 120, var6) : ColorUtil.rgba(255, 255, 255, RkzwPy(12, var6));
      int var8 = var4 ? accentAlpha(var5, 70, var6) : ColorUtil.rgba(255, 255, 255, RkzwPy(6, var6));
      GuiRenderUtil.rect(var0, var1, var2, var2, var2 * 0.3F, var7, var7, var8, var8);
      if (var4) {
         GuiRenderUtil.outline(var0, var1, var2, var2, var2 * 0.3F, 0.7F, accentAlpha(var5, 175, var6));
      }

      float var9 = GuiRenderUtil.textWidth(FONT_BOLD, var3, 8.0F);
      GuiRenderUtil.text(FONT_BOLD, var3, var0 + (var2 - var9) * 0.5F, var1 + var2 * 0.5F - 4.0F, 8.0F, var4 ? text(var6) : muted(var6));
   }

   public static int faint(float var0) {
      return ColorUtil.rgba(104, 108, 120, RkzwPy(255, var0));
   }

   public static int RkzwPy(int var0, float var1) {
      return Math.max(0, Math.min(255, Math.round(var0 * var1)));
   }
}
