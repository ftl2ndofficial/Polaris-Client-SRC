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
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@dtp3NYrM8Z
public class X8tFYZQ3nZV extends wTtMjzFDowzSrcf {
   public final ListSetting setting;
   public float hueWidth;
   public float hueHeight;
   public float hueY;
   public float swatchY;
   public float alphaValue;
   public float brightness;
   public float paletteSize;
   public float hueX;
   public float popupWidth;
   public float popupY;
   public float saturation;
   public float paletteY;
   public float paletteX;
   public float swatchX;
   public final zxqxHGXdTV openAnimation = new zxqxHGXdTV();
   public boolean open;
   public float popupHeight;
   public int dragMode;
   public float popupX;
   public float swatchSize;
   private static final int[] HUE_COLORS = new int[]{
      Color.HSBtoRGB(0.0F, 1.0F, 1.0F),
      Color.HSBtoRGB(0.16666667F, 1.0F, 1.0F),
      Color.HSBtoRGB(0.33333334F, 1.0F, 1.0F),
      Color.HSBtoRGB(0.5F, 1.0F, 1.0F),
      Color.HSBtoRGB(0.6666667F, 1.0F, 1.0F),
      Color.HSBtoRGB(0.8333333F, 1.0F, 1.0F),
      Color.HSBtoRGB(1.0F, 1.0F, 1.0F)
   };
   public float hue;

   public X8tFYZQ3nZV(ListSetting var1) {
      super(var1.getName());
      this.setting = var1;
      this.ryv3F1Wysf(var1.getValue());
      this.openAnimation.set(0.0);
   }

   public boolean lHzNbU() {
      return this.open || this.openAnimation.get() > 0.01F || this.openAnimation.isAlive();
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (this.dragMode == 0) {
         this.ryv3F1Wysf(this.setting.getValue());
      }

      this.swatchSize = 10.0F * var6;
      this.swatchX = var2 + var4 - this.swatchSize - 8.0F * var6;
      this.swatchY = var3 + 9.0F * var6;
      int var8 = this.WUwDIBME();
      GuiRenderUtil.glassOutline(
         this.swatchX - 3.0F * var6,
         this.swatchY - 3.0F * var6,
         this.swatchSize + 5.5F * var6,
         this.swatchSize + 5.0F * var6,
         6.5F * var6,
         0.9F * var6,
         this.color(232, 232, 235, 170, var7),
         1.0F,
         35.0F,
         this.color(162, 162, 168, 122, var7),
         0.42F * var7,
         false,
         0.45F,
         0.0015F,
         1.0F,
         0.0F
      );
      GuiRenderUtil.rect(
         this.swatchX + 0.25F,
         this.swatchY,
         this.swatchSize - 1.0F,
         this.swatchSize - 1.0F,
         3.5F * var6,
         this.color(VfmdYEsGKe(var8), z1GbTC7(var8), eUOmkYUVt(var8), Math.round(this.alphaValue * 255.0F), var7)
      );
      float var9 = 15.0F;
      this.renderGuiIcon("R", var2 + 3.5F * var6, this.swatchY - 6.0F * var6, var9, var6);
      this.renderOptionLabel(var1, "color", var2 + 15.5F * var6, this.swatchY - 1.0F * var6, 7.2F, this.swatchX - 5.0F * var6, var3, var5);
   }

   @Override
   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (this.dragMode == 0) {
         return false;
      }

      if (this.dragMode == 1) {
         this.w14XoG0iBMkd(var1.x(), var1.y());
      } else if (this.dragMode == 2) {
         this.nPoKTy(var1.y());
      }

      return true;
   }

   public void nPoKTy(double var1) {
      this.hue = this.clamp((float)((var1 - this.hueY) / this.hueHeight), 0.0F, 1.0F);
      this.ruUiEe();
   }

   public int WUwDIBME() {
      return Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      }

      double var3 = var1.x();
      double var5 = var1.y();
      if (this.lHzNbU()) {
         if (this.hovered(var3, var5, this.paletteX, this.paletteY, this.paletteSize, this.paletteSize)) {
            this.dragMode = 1;
            this.w14XoG0iBMkd(var3, var5);
            return true;
         }

         if (this.hovered(var3, var5, this.hueX, this.hueY, this.hueWidth, this.hueHeight)) {
            this.dragMode = 2;
            this.nPoKTy(var5);
            return true;
         }
      }

      if (this.hovered(
         var3,
         var5,
         this.swatchX - 3.0F * this.scale,
         this.swatchY - 3.0F * this.scale,
         this.swatchSize + 6.0F * this.scale,
         this.swatchSize + 6.0F * this.scale
      )) {
         this.EQN0idvyj(!this.open);
         return true;
      }

      if (this.open) {
         this.EQN0idvyj(false);
      }

      return false;
   }

   public static int eUOmkYUVt(int var0) {
      return var0 & 0xFF;
   }

   @Override
   public void closePopup() {
      if (this.open) {
         this.EQN0idvyj(false);
      }
   }

   public void Y0PXsI0R2NW4(float var1) {
      float var2 = this.hueHeight / (HUE_COLORS.length - 1);

      for (int var3 = 0; var3 < HUE_COLORS.length - 1; var3++) {
         int var4 = HUE_COLORS[var3];
         int var5 = HUE_COLORS[var3 + 1];
         float var6 = 0.8F * this.scale;
         float var7 = this.hueY + var3 * var2 - (var3 == 0 ? 0.0F : var6);
         float var8 = this.hueY + (var3 + 1) * var2 + (var3 == HUE_COLORS.length - 2 ? 0.0F : var6);
         float var9 = 1.5F * this.scale;
         GuiRenderUtil.rect(
            this.hueX,
            var7,
            this.hueWidth,
            var8 - var7,
            var3 == 0 ? var9 : 0.0F,
            var3 == 0 ? var9 : 0.0F,
            var3 == HUE_COLORS.length - 2 ? var9 : 0.0F,
            var3 == HUE_COLORS.length - 2 ? var9 : 0.0F,
            this.color(VfmdYEsGKe(var4), z1GbTC7(var4), eUOmkYUVt(var4), 255, var1),
            this.color(VfmdYEsGKe(var4), z1GbTC7(var4), eUOmkYUVt(var4), 255, var1),
            this.color(VfmdYEsGKe(var5), z1GbTC7(var5), eUOmkYUVt(var5), 255, var1),
            this.color(VfmdYEsGKe(var5), z1GbTC7(var5), eUOmkYUVt(var5), 255, var1)
         );
      }

      float var10 = this.hueY + this.hue * this.hueHeight;
      GuiRenderUtil.rect(
         this.hueX - 1.0F * this.scale,
         var10 - 1.0F * this.scale,
         this.hueWidth + 2.0F * this.scale,
         2.0F * this.scale,
         0.0F * this.scale,
         this.color(255, 255, 255, 255, var1)
      );
   }

   @Override
   public void renderOverlay(DrawContext var1) {
      this.openAnimation.update();
      float var2 = this.openAnimation.get();
      if (!(var2 <= 0.01F)) {
         float var3 = this.alpha * var2;
         this.popupWidth = 87.0F * this.scale;
         this.popupHeight = 76.0F * this.scale;
         this.popupX = this.x + this.width + 7.0F * this.scale;
         this.popupY = this.y - 5.0F * this.scale;
         this.paletteX = this.popupX + 7.0F * this.scale;
         this.paletteY = this.popupY + 7.0F * this.scale;
         this.paletteSize = 62.0F * this.scale;
         this.hueX = this.paletteX + this.paletteSize + 5.0F * this.scale;
         this.hueY = this.paletteY;
         this.hueWidth = 7.0F * this.scale;
         this.hueHeight = this.paletteSize;
         float var4 = 9.0F * this.scale;
         GuiRenderUtil.blur(this.popupX, this.popupY, this.popupWidth, this.popupHeight, var4, 1.0F, 1.0F, this.color(255, 255, 255, 255, var3));
         GuiRenderUtil.glass(
            this.popupX,
            this.popupY,
            this.popupWidth,
            this.popupHeight,
            var4,
            this.color(255, 255, 255, 82, var3),
            0.64F * var3,
            42.0F,
            this.color(255, 255, 255, 154, var3),
            0.16F * var3,
            true,
            0.22F,
            0.003F,
            1.0F,
            0.0F
         );
         GuiRenderUtil.glassOutline(
            this.popupX,
            this.popupY,
            this.popupWidth,
            this.popupHeight,
            var4,
            0.9F * this.scale,
            this.color(255, 255, 255, 170, var3),
            1.0F,
            35.0F,
            this.color(162, 162, 168, 122, var3),
            0.42F * var3,
            false,
            0.45F,
            0.0015F,
            1.0F,
            0.0F
         );
         this.lieFxlu(var3);
         this.Y0PXsI0R2NW4(var3);
      }
   }

   public void EQN0idvyj(boolean var1) {
      if (this.open != var1) {
         this.open = var1;
         this.openAnimation.run(var1 ? 1.0 : 0.0, 0.16, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
      }
   }

   public static int z1GbTC7(int var0) {
      return var0 >>> 8 & 0xFF;
   }

   @Override
   public boolean hasOpenPopup() {
      return this.lHzNbU();
   }

   public void ruUiEe() {
      int var1 = this.WUwDIBME();
      this.setting.setValue(new Color(VfmdYEsGKe(var1), z1GbTC7(var1), eUOmkYUVt(var1), Math.round(this.alphaValue * 255.0F)));
   }

   public void w14XoG0iBMkd(double var1, double var3) {
      this.saturation = this.clamp((float)((var1 - this.paletteX) / this.paletteSize), 0.0F, 1.0F);
      this.brightness = 1.0F - this.clamp((float)((var3 - this.paletteY) / this.paletteSize), 0.0F, 1.0F);
      float var5 = this.paletteY + this.paletteSize - 12.0F * this.scale;
      this.alphaValue = var3 >= var5 ? this.clamp((float)((var1 - this.paletteX) / this.paletteSize), 0.0F, 1.0F) : 1.0F;
      this.ruUiEe();
   }

   @Override
   public int color(int var1, int var2, int var3, int var4, float var5) {
      return ColorUtil.rgba(var1, var2, var3, (int)(var4 * var5));
   }

   public static int VfmdYEsGKe(int var0) {
      return var0 >>> 16 & 0xFF;
   }

   public void lieFxlu(float var1) {
      int var2 = Color.HSBtoRGB(this.hue, 1.0F, 1.0F);
      int var3 = this.color(255, 255, 255, 255, var1);
      int var4 = this.color(VfmdYEsGKe(var2), z1GbTC7(var2), eUOmkYUVt(var2), 255, var1);
      int var5 = this.color(0, 0, 0, 255, var1);
      GuiRenderUtil.rect(this.paletteX, this.paletteY, this.paletteSize, this.paletteSize, 4.0F * this.scale, var3, var4, var5, var5);
      float var6 = this.paletteX + this.saturation * this.paletteSize;
      float var7 = this.paletteY + (1.0F - this.brightness) * this.paletteSize;
      GuiRenderUtil.outline(
         var6 - 2.5F * this.scale,
         var7 - 2.5F * this.scale,
         5.0F * this.scale,
         5.0F * this.scale,
         1.5F * this.scale,
         1.0F * this.scale,
         this.color(255, 255, 255, 245, var1)
      );
      GuiRenderUtil.rect(
         var6 - 1.0F * this.scale, var7 - 1.0F * this.scale, 2.0F * this.scale, 2.0F * this.scale, 0.5F * this.scale, this.color(20, 24, 32, 180, var1)
      );
   }

   public void ryv3F1Wysf(Color var1) {
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.hue = var2[0];
      this.saturation = var2[1];
      this.brightness = var2[2];
      this.alphaValue = var1.getAlpha() / 255.0F;
   }

   @Override
   public boolean mouseReleased(Click var1) {
      if (this.dragMode == 0) {
         return false;
      }

      this.dragMode = 0;
      return true;
   }

   @Override
   public boolean wantsMousePriority(Click var1) {
      return this.lHzNbU() && this.hovered(var1.x(), var1.y(), this.popupX, this.popupY, this.popupWidth, this.popupHeight);
   }
}
