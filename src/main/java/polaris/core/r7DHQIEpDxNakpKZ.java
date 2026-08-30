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


import net.minecraft.util.Identifier;

@VaQXV
@esYAbDw
public abstract class r7DHQIEpDxNakpKZ {
   public float x;
   public float y;
   public float scale = 1.0F;
   public float offsetY;
   public float width;
   public static final int DESIGN_WIDTH = 1024;
   public float height;
   public float offsetX;

   public float width() {
      return this.width;
   }

   public void attach(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5) {
      this.offsetX = var1.offsetX;
      this.offsetY = var1.offsetY;
      this.scale = var1.scale;
      this.x = var2;
      this.y = var3;
      this.width = Math.max(0.0F, var4);
      this.height = Math.max(0.0F, var5);
   }

   public float sy(float var1) {
      return this.offsetY + var1 * this.scale;
   }

   public final void outline(float var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      GuiRenderUtil.outline(this.sx(var1), this.sy(var2), this.px(var3), this.px(var4), this.px(var6), Math.max(0.5F, this.px(var7)), var5);
   }

   public final void textCentered(float var1, float var2, float var3, String var4, int var5, FontFamily var6) {
      float var7 = GuiRenderUtil.textWidth(var6, var4, this.px(var3));
      GuiRenderUtil.text(var6, var4, this.sx(var1) - var7 / 2.0F, this.sy(var2), this.px(var3), var5);
   }

   public final void rect(float var1, float var2, float var3, float var4, int var5, float var6) {
      GuiRenderUtil.rect(this.sx(var1), this.sy(var2), this.px(var3), this.px(var4), this.px(var6), var5);
   }

   public final void texture(float var1, float var2, float var3, String var4, int var5) {
      this.texture(var1, var2, var3, var4, var5, 1.0F);
   }

   public float height() {
      return this.height;
   }

   public boolean hit(float var1, float var2, float var3, float var4, float var5, float var6) {
      return var1 >= this.sx(var3) && var1 <= this.sx(var3 + var5) && var2 >= this.sy(var4) && var2 <= this.sy(var4 + var6);
   }

   public final void textRight(float var1, float var2, float var3, String var4, int var5, float var6, FontFamily var7) {
      float var8 = GuiRenderUtil.textWidth(var7, var4, this.px(var3));
      GuiRenderUtil.text(var7, var4, this.sx(var1) - var8, this.sy(var2), this.px(var3), this.alpha(var5, var6));
   }

   public final int alpha(int var1, float var2) {
      return var2 >= 0.999F ? var1 : ColorUtil.multAlpha(var1, var2);
   }

   public float y() {
      return this.y;
   }

   public void configureFrame(float var1, float var2, float var3) {
      this.offsetX = var1;
      this.offsetY = var2;
      this.scale = var3;
   }

   public final float centeredTextY(float var1, float var2) {
      return var1 - var2 * 0.55F;
   }

   public final void outline(float var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      this.outline(var1, var2, var3, var4, this.alpha(var5, var8), var6, var7);
   }

   public final void textCentered(float var1, float var2, float var3, String var4, int var5, float var6, FontFamily var7) {
      this.textCentered(var1, var2, var3, var4, this.alpha(var5, var6), var7);
   }

   public final void text(float var1, float var2, float var3, String var4, int var5, float var6, FontFamily var7) {
      GuiRenderUtil.text(var7, var4, this.sx(var1), this.sy(var2), this.px(var3), this.alpha(var5, var6));
   }

   public float designX(float var1) {
      return (var1 - this.offsetX) / this.scale;
   }

   public final void texture(float var1, float var2, float var3, String var4, int var5, float var6) {
      float var7 = this.px(var3);
      Identifier var8 = QJfrKsqUBj.get(var4, var7, var7);
      if (var8 != null) {
         GuiRenderUtil.image(var8.toString(), this.sx(var1), this.sy(var2), var7, var7, 0.0F, this.alpha(var5, var6));
      }
   }

   public final void glassPanel(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      int var8 = odZeQeeuYS5s.blurMode();
      float var9 = var6 * 0.5F * (var8 == 2 ? 1.6F : 1.0F);
      if (var8 > 0 && !odZeQeeuYS5s.lowPerformance()) {
         GuiRenderUtil.blur(var1, var2, var3, var4, var5, var9);
      }

      GuiRenderUtil.rect(var1, var2, var3, var4, var5, ColorUtil.multAlpha(ThemeColors.CARD, var7));
      GuiRenderUtil.outline(var1, var2, var3, var4, var5, Math.max(0.5F, this.px(0.5F)), ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, var7));
   }

   public float x() {
      return this.x;
   }

   public final void rect(float var1, float var2, float var3, float var4, int var5, float var6, float var7) {
      this.rect(var1, var2, var3, var4, this.alpha(var5, var7), var6);
   }

   public float sx(float var1) {
      return this.offsetX + var1 * this.scale;
   }

   public float designY(float var1) {
      return (var1 - this.offsetY) / this.scale;
   }

   public static String ellipsize(FontFamily var0, String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         int var4 = Math.min(var1.length(), 16);
         if (GuiRenderUtil.textWidth(var0, var1, var3) <= var2) {
            return var1;
         }

         while (var4 > 1 && GuiRenderUtil.textWidth(var0, var1.substring(0, var4) + "…", var3) > var2) {
            var4--;
         }

         return var1.substring(0, var4) + "…";
      } else {
         return "";
      }
   }

   public float px(float var1) {
      return var1 * this.scale;
   }

   public boolean contains(float var1, float var2) {
      return this.hit(var1, var2, this.x, this.y, this.width, this.height);
   }
}
