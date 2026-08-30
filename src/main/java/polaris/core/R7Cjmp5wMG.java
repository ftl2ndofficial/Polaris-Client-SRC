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


import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

@SRt3sbY
public final class R7Cjmp5wMG extends r7DHQIEpDxNakpKZ {
   private static final int[] PALETTE = new int[]{
      -1,
      -1250068,
      -2763307,
      -4079167,
      -5395027,
      -6710887,
      -8026747,
      -9342607,
      -10658467,
      -12105913,
      -13421773,
      -16777216,
      -16762804,
      -16769446,
      -15465156,
      -13892294,
      -12777446,
      -10680317,
      -10937344,
      -10996992,
      -10994175,
      -10067456,
      -11513086,
      -14271475,
      -16626074,
      -16699013,
      -15005103,
      -12186789,
      -11268570,
      -8318976,
      -8640256,
      -8697087,
      -8890112,
      -7437054,
      -9538293,
      -13019365,
      -16683377,
      -16629334,
      -13694598,
      -10413699,
      -8840646,
      -4974336,
      -5489152,
      -5674493,
      -5931772,
      -3884544,
      -6445555,
      -11699932,
      -16610377,
      -16558374,
      -12904556,
      -8773730,
      -6740911,
      -2022656,
      -2469376,
      -2915323,
      -2843390,
      -463872,
      -4009960,
      -10183370,
      -16736041,
      -16621314,
      -11722318,
      -6739010,
      -4706467,
      -49133,
      -104190,
      -21247,
      -145661,
      -1217,
      -2495175,
      -8996032,
      -16529668,
      -12810497,
      -10604310,
      -4179726,
      -1688453,
      -40367,
      -96694,
      -19904,
      -13507,
      -67987,
      -1773466,
      -6696094,
      -11479303,
      -9000705,
      -7974658,
      -2992129,
      -1019492,
      -95103,
      -22914,
      -14217,
      -9863,
      -198254,
      -1314415,
      -5120632,
      -7085313,
      -5716225,
      -5141508,
      -1993474,
      -744257,
      -19024,
      -146004,
      -9814,
      -138330,
      -840,
      -854343,
      -3348297,
      -3411713,
      -2825217,
      -2307585,
      -1062659,
      -470305,
      -140584,
      -73001,
      -201517,
      -3371,
      -1315,
      -590885,
      -2036011
   };
   public boolean open;
   public final IntConsumer colorConsumer;
   public int colorTo;
   public float mouseX;
   public float mouseY;
   private static final int[] QUICK_SWATCHES = new int[]{-7361828, -1193380, -7965702, -3815736, -40616, -10898596};
   public final IntSupplier colorSupplier;
   public static final long ANIMATION_MS = 150L;
   public final HPkqEGBOZT colorAnimation;
   public int displayedColor;
   public final HPkqEGBOZT openAnimation = new HPkqEGBOZT(0.0F, 0.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
   public static final long COLOR_ANIMATION_MS = 180L;
   public float alpha;
   public int colorFrom;

   public R7Cjmp5wMG(IntSupplier var1, IntConsumer var2) {
      this.colorAnimation = new HPkqEGBOZT(1.0F, 1.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.alpha = 1.0F;
      this.colorSupplier = var1;
      this.colorConsumer = var2;
      int var3 = var1.getAsInt();
      this.displayedColor = var3;
      this.colorFrom = var3;
      this.colorTo = var3;
      this.openAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
      this.colorAnimation.animate(1.0F, 1.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public void cvNoKNu(int var1) {
      this.colorConsumer.accept(var1);
      this.colorFrom = this.displayedColor;
      this.colorTo = var1;
      this.colorAnimation.animate(0.0F, 1.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public float j7ja1LWlPX() {
      return this.kIyXfWlgb() + 12.0F;
   }

   public void renderOverlay() {
      float var1 = this.openAnimation.getValue();
      if (!(var1 <= 0.001F)) {
         float var2 = this.alpha * var1;
         float var3 = -6.0F * (1.0F - var1);
         float var4 = this.iLVGoahNES6();
         float var5 = this.SVBAGzCmb() + var3;
         float var6 = this.uG0n7JyJ();
         float var7 = this.j7ja1LWlPX();
         GuiRenderUtil.rect(this.sx(var4), this.sy(var5), this.px(var6), this.px(var7), this.px(6.0F), ColorUtil.multAlpha(ThemeColors.CARD, var2));
         GuiRenderUtil.outline(
            this.sx(var4),
            this.sy(var5),
            this.px(var6),
            this.px(var7),
            this.px(6.0F),
            Math.max(0.5F, this.px(0.5F)),
            ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, var2)
         );
         float var8 = this.YnOoDj3tU();
         float var9 = this.fxNFZg() + var3;
         float var10 = this.YXYpzh();
         if (!(this.LTWg8NqBO4p() <= 0.0F) && !(this.kIyXfWlgb() <= 0.0F)) {
            int var11 = this.OC81kcbXg();
            int var12 = this.open ? this.xgENHUWv9y(this.mouseX, this.mouseY) : -1;
            if (var12 == var11) {
               var12 = -1;
            }

            float var13 = Math.min(var10, 4.0F);

            for (int var14 = 0; var14 < PALETTE.length; var14++) {
               int var15 = var14 % 12;
               int var16 = var14 / 12;
               GuiRenderUtil.rect(
                  this.sx(var8 + var15 * var10),
                  this.sy(var9 + var16 * var10),
                  this.px(var10),
                  this.px(var10),
                  this.px(var13),
                  ColorUtil.multAlpha(PALETTE[var14], var2)
               );
            }

            if (var12 >= 0) {
               this.YVkHNxi7ptyC(var12, this.px(1.0F), var2, var3);
            }

            if (var11 >= 0) {
               this.YVkHNxi7ptyC(var11, this.px(2.0F), var2, var3);
            }
         }
      }
   }

   public R7Cjmp5wMG alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public boolean isOpen() {
      return this.open;
   }

   public int xgENHUWv9y(float var1, float var2) {
      float var3 = this.designX(var1);
      float var4 = this.designY(var2);
      float var5 = this.YnOoDj3tU();
      float var6 = this.fxNFZg();
      if (!(var3 < var5) && !(var3 >= var5 + this.LTWg8NqBO4p()) && !(var4 < var6) && !(var4 >= var6 + this.kIyXfWlgb())) {
         float var7 = this.YXYpzh();
         int var8 = (int)((var3 - var5) / var7);
         int var9 = (int)((var4 - var6) / var7);
         int var10 = var9 * 12 + var8;
         return var10 >= 0 && var10 < PALETTE.length ? var10 : -1;
      } else {
         return -1;
      }
   }

   public R7Cjmp5wMG place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5) {
      this.attach(var1, var2, var3, var4, var5);
      return this;
   }

   public float SVBAGzCmb() {
      return this.y + this.height() + 4.0F;
   }

   public void closeImmediately() {
      this.open = false;
      this.openAnimation.animate(0.0F, 0.0F, 0L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public boolean handleClick(float var1, float var2) {
      if (!this.contains(var1, var2)) {
         return false;
      }

      float var3 = this.y + this.height / 2.0F;
      float var4 = this.x + 28.0F;

      for (int var5 = 0; var5 < QUICK_SWATCHES.length; var5++) {
         float var6 = var4 + var5 * 13;
         if (this.hit(var1, var2, var6 - 2.0F, var3 - 6.0F, 14.0F, 14.0F)) {
            this.cvNoKNu(QUICK_SWATCHES[var5]);
            return true;
         }
      }

      if (this.open) {
         this.close();
      } else {
         this.open = true;
         this.openAnimation.animate(0.0F, 1.0F, 150L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      return true;
   }

   public float LTWg8NqBO4p() {
      return this.YXYpzh() * 12.0F;
   }

   public float iLVGoahNES6() {
      return this.x + this.width() - this.uG0n7JyJ();
   }

   public float YXYpzh() {
      return 11.0F;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      this.gbMu2LgmG();
      boolean var3 = this.contains(var1, var2);
      int var4 = var3 ? ThemeColors.SURFACE_HOVER : ThemeColors.BACKGROUND_SURFACE_S;
      int var5 = !var3 && !this.open
         ? ColorUtil.multAlpha(ThemeColors.OUTLINES_SMALL, this.alpha)
         : ColorUtil.multAlpha(AccentManager.getAccent(), this.alpha * 0.6F);
      GuiRenderUtil.rect(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(5.0F), ColorUtil.multAlpha(var4, this.alpha));
      GuiRenderUtil.outline(this.sx(this.x), this.sy(this.y), this.px(this.width), this.px(this.height), this.px(5.0F), Math.max(0.5F, this.px(0.5F)), var5);
      float var6 = 14.0F;
      float var7 = this.x + 4.0F;
      float var8 = this.y + (this.height - var6) / 2.0F;
      GuiRenderUtil.rect(
         this.sx(var7), this.sy(var8), this.px(var6), this.px(var6), this.px(var6 / 2.0F), ColorUtil.multAlpha(this.displayedColor, this.alpha)
      );
      GuiRenderUtil.outline(
         this.sx(var7),
         this.sy(var8),
         this.px(var6),
         this.px(var6),
         this.px(var6 / 2.0F),
         Math.max(0.5F, this.px(0.5F)),
         ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, this.alpha)
      );
      GuiRenderUtil.rect(
         this.sx(this.x + 22.0F),
         this.sy(this.y + 3.0F),
         this.px(1.0F),
         this.px(this.height - 6.0F),
         this.px(0.0F),
         ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, this.alpha)
      );
      float var9 = this.y + this.height / 2.0F;
      float var10 = this.x + 28.0F;

      for (int var11 = 0; var11 < QUICK_SWATCHES.length; var11++) {
         float var12 = var10 + var11 * 13;
         int var13 = QUICK_SWATCHES[var11];
         boolean var14 = this.hit(var1, var2, var12 - 2.0F, var9 - 6.0F, 14.0F, 14.0F);
         boolean var15 = ColorUtil.withAlpha(var13, 255) == ColorUtil.withAlpha(this.displayedColor, 255);
         float var16 = var14 ? 12.0F : 10.5F;
         float var17 = var12 - var16 / 2.0F;
         float var18 = var9 - var16 / 2.0F;
         GuiRenderUtil.rect(this.sx(var17), this.sy(var18), this.px(var16), this.px(var16), this.px(var16 / 2.0F), ColorUtil.multAlpha(var13, this.alpha));
         if (var15) {
            GuiRenderUtil.outline(
               this.sx(var17 - 1.0F),
               this.sy(var18 - 1.0F),
               this.px(var16 + 2.0F),
               this.px(var16 + 2.0F),
               this.px((var16 + 2.0F) / 2.0F),
               Math.max(0.5F, this.px(0.5F)),
               ColorUtil.multAlpha(ColorUtil.WHITE, this.alpha)
            );
         }
      }

      GuiRenderUtil.rect(
         this.sx(this.x + 96.0F),
         this.sy(this.y + 3.0F),
         this.px(1.0F),
         this.px(this.height - 6.0F),
         this.px(0.0F),
         ColorUtil.multAlpha(ThemeColors.OUTLINES_MEDIUM, this.alpha)
      );
      String var19 = String.format("#%06X", this.displayedColor & 16777215);
      float var20 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var19, this.px(8.5F));
      float var21 = this.width - 97.0F;
      float var22 = this.x + 97.0F + (var21 - var20) / 2.0F;
      float var23 = this.centeredTextY(this.y + this.height / 2.0F, 8.5F);
      GuiRenderUtil.text(
         FontFamily.SF_PRO_MEDIUM, var19, this.sx(var22), this.sy(var23), this.px(8.5F), ColorUtil.multAlpha(ThemeColors.SECONDARY, this.alpha)
      );
   }

   public int OC81kcbXg() {
      int var1 = ColorUtil.withAlpha(this.colorSupplier.getAsInt(), 255);

      for (int var2 = 0; var2 < PALETTE.length; var2++) {
         if (ColorUtil.withAlpha(PALETTE[var2], 255) == var1) {
            return var2;
         }
      }

      return -1;
   }

   public void gbMu2LgmG() {
      int var1 = this.colorSupplier.getAsInt();
      if (ColorUtil.withAlpha(var1, 255) != ColorUtil.withAlpha(this.colorTo, 255)) {
         this.colorFrom = this.displayedColor;
         this.colorTo = var1;
         this.colorAnimation.animate(0.0F, 1.0F, 180L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.displayedColor = ColorUtil.lerpColor(this.colorFrom, this.colorTo, this.colorAnimation.getValue());
   }

   public boolean MLY1eKvItGU(float var1, float var2) {
      return this.hit(var1, var2, this.iLVGoahNES6(), this.SVBAGzCmb(), this.uG0n7JyJ(), this.j7ja1LWlPX());
   }

   public float YnOoDj3tU() {
      return this.iLVGoahNES6() + 6.0F;
   }

   public boolean handlePopupClick(float var1, float var2) {
      if (!this.open) {
         return false;
      }

      int var3 = this.xgENHUWv9y(var1, var2);
      if (var3 >= 0) {
         this.cvNoKNu(PALETTE[var3]);
         this.close();
         return true;
      }

      if (this.contains(var1, var2)) {
         return false;
      }

      if (this.MLY1eKvItGU(var1, var2)) {
         return true;
      }

      this.close();
      return false;
   }

   public float kIyXfWlgb() {
      return this.YXYpzh() * (PALETTE.length / 12);
   }

   public float uG0n7JyJ() {
      return this.LTWg8NqBO4p() + 12.0F;
   }

   public void close() {
      if (this.open) {
         this.openAnimation.animate(this.openAnimation.getValue(), 0.0F, 120L, L5kqOPwP6h.EASE_OUT_QUAD);
      }

      this.open = false;
   }

   public void YVkHNxi7ptyC(int var1, float var2, float var3, float var4) {
      int var5 = var1 % 12;
      int var6 = var1 / 12;
      float var7 = this.YXYpzh();
      float var8 = this.YnOoDj3tU();
      float var9 = this.fxNFZg() + var4;
      float var10 = var8 + var5 * var7;
      float var11 = var9 + var6 * var7;
      float var12 = Math.min(var7, 4.0F);
      GuiRenderUtil.outline(this.sx(var10), this.sy(var11), this.px(var7), this.px(var7), this.px(var12), var2, ColorUtil.multAlpha(ColorUtil.WHITE, var3));
   }

   public float fxNFZg() {
      return this.SVBAGzCmb() + 6.0F;
   }
}
