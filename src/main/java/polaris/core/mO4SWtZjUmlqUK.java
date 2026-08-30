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


import java.util.List;

@dtp3NYrM8Z
public final class mO4SWtZjUmlqUK extends NumberSetting<BooleanSetting> {
   public static final float CHECK_BOX = 10.0F;
   public static final float CHIP_TEXT = 8.0F;
   public static final float BOTTOM = 2.0F;
   public static final float CHECK_GAP = 4.0F;
   public final float[] chipX;
   public static final float CHIPS_Y = 14.0F;
   public final jodMFxaV2CR[] selAnims;
   public final String[] modes;
   public final jodMFxaV2CR[] hovAnims;
   public static final float CHIP_LINE_GAP = 3.0F;
   public float layoutW = -1.0F;
   public static final float CHIP_H = 16.0F;
   public final float[] chipW;
   public int chipCount;
   public static final float CHIP_PAD_X = 8.0F;
   public float layoutScaleSnap = -1.0F;
   public final float[] chipY;
   public static final float NAME_SIZE = 9.5F;
   public static final float CHIP_GAP = 3.0F;

   public mO4SWtZjUmlqUK(BooleanSetting var1, float var2) {
      super(var1, var2);
      List var3 = var1.getModes();
      this.modes = (String[])((List<?>)var3).toArray(new String[0]);
      int var4 = this.modes.length;
      this.selAnims = new jodMFxaV2CR[var4];
      this.hovAnims = new jodMFxaV2CR[var4];

      for (int var5 = 0; var5 < var4; var5++) {
         this.selAnims[var5] = new jodMFxaV2CR(180L);
         this.hovAnims[var5] = new jodMFxaV2CR(140L);
         if (var1.isSelected(this.modes[var5])) {
            this.selAnims[var5].setImmediate(true);
         }
      }

      this.chipX = new float[var4];
      this.chipY = new float[var4];
      this.chipW = new float[var4];
      this.nsUbRq(0.0F);
   }

   @Override
   public float getHeight() {
      if (Math.abs(this.layoutW - this.width) > 0.5F || Math.abs(this.layoutScaleSnap - layoutScale) > 0.001F) {
         this.nsUbRq(0.0F);
      }

      return this.height;
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      if (var5 == 0 || var5 == 2) {
         this.nsUbRq(var6);
         float var8 = sc(16.0F);
         if (var5 == 2) {
            if (this.hovered(var6, var7, (int)var1, (int)var3)) {
               this.setting.reset();
            }
         } else {
            for (int var9 = 0; var9 < this.chipCount; var9++) {
               float var10 = this.chipX[var9];
               float var11 = var7 + this.chipY[var9];
               if (var1 >= var10 && var1 <= var10 + this.chipW[var9] && var3 >= var11 && var3 <= var11 + var8) {
                  boolean var12 = !this.setting.isSelected(this.modes[var9]);
                  this.setting.setSelected(this.modes[var9], var12);
                  if (var12) {
                     this.selAnims[var9].show();
                  } else {
                     this.selAnims[var9].hide();
                  }

                  return;
               }
            }
         }
      }
   }

   @Override
   public void setWidth(float var1) {
      super.setWidth(var1);
      if (Math.abs(this.layoutW - var1) > 0.5F || Math.abs(this.layoutScaleSnap - layoutScale) > 0.001F) {
         this.nsUbRq(0.0F);
      }
   }

   public void nsUbRq(float var1) {
      this.layoutW = this.width;
      this.layoutScaleSnap = layoutScale;
      this.chipCount = this.modes.length;
      float var2 = sc(8.0F);
      float var3 = sc(16.0F);
      float var4 = sc(3.0F);
      float var5 = sc(3.0F);
      float var6 = sc(14.0F);
      float var7 = sc(2.0F);
      float var8 = sc(8.0F);
      float var9 = sc(10.0F);
      float var10 = sc(4.0F);
      float var11 = sc(2.5F);
      float var12 = var1 + var11;
      float var13 = Math.max(sc(8.0F), this.width - var11 * 2.0F);
      float var14 = var12;
      float var15 = var6;
      float var16 = var12 + var13;

      for (int var17 = 0; var17 < this.chipCount; var17++) {
         float var18 = textWidth(FontFamily.INTER_SEMI, this.modes[var17], var2);
         float var19 = Math.min(var13, Math.max(sc(28.0F), var8 + var9 + var10 + var18 + var8 * 0.55F));
         if (var14 > var12 && var14 + var19 > var16 + 0.5F) {
            var14 = var12;
            var15 += var3 + var5;
         }

         this.chipX[var17] = var14;
         this.chipY[var17] = var15;
         this.chipW[var17] = var19;
         var14 += var19 + var4;
      }

      float var20 = this.chipCount == 0 ? var6 : var15 + var3;
      this.height = var20 + var7;
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.nsUbRq(var1);
      float var6 = sc(9.5F);
      float var7 = sc(8.0F);
      float var8 = sc(16.0F);
      float var9 = sc(10.0F);
      float var10 = sc(4.0F);
      float var11 = sc(8.0F);
      float var12 = sc(2.5F);
      float var13 = var1 + var12;
      float var14 = Math.max(sc(8.0F), this.width - var12 * 2.0F);
      int var15 = this.CamZKOp();
      String var16 = var15 + "/" + this.chipCount;
      float var17 = sc(7.5F);
      float var18 = textWidth(FontFamily.INTER_SEMI, var16, var17) + sc(8.0F);
      float var19 = sc(12.0F);
      float var20 = var13 + var14 - var18;
      float var21 = var2 + (var6 - var19) * 0.5F + sc(0.5F);
      float var22 = Math.max(sc(8.0F), var20 - var13 - sc(6.0F));
      drawClippedText(FontFamily.INTER_SEMI, this.setting.getName(), var13, var2, var22, var6, withAlpha(-3223339, var5));
      int var23 = var15 > 0 ? themeAccent(Math.round(var5 * 0.45F)) : rgba(255, 255, 255, Math.round(var5 * 0.08F));
      GuiRenderUtil.rect(var20, var21, var18, var19, sc(4.0F), var23);
      GuiRenderUtil.outline(var20, var21, var18, var19, sc(4.0F), 0.8F, rgba(255, 255, 255, Math.round(var5 * 0.14F)));
      float var24 = textWidth(FontFamily.INTER_SEMI, var16, var17);
      GuiRenderUtil.text(
         FontFamily.INTER_SEMI,
         var16,
         var20 + (var18 - var24) * 0.5F,
         var21 + (var19 - var17) * 0.5F,
         var17,
         var15 > 0 ? rgba(255, 255, 255, var5) : withAlpha(-6907226, var5)
      );

      for (int var25 = 0; var25 < this.chipCount; var25++) {
         float var26 = this.chipX[var25];
         float var27 = var2 + this.chipY[var25];
         float var28 = this.chipW[var25];
         float var29 = var8;
         boolean var30 = this.setting.isSelected(this.modes[var25]);
         boolean var31 = var3 >= var26 && var3 <= var26 + var28 && var4 >= var27 && var4 <= var27 + var29;
         if (var30) {
            this.selAnims[var25].show();
         } else {
            this.selAnims[var25].hide();
         }

         if (var31) {
            this.hovAnims[var25].show();
         } else {
            this.hovAnims[var25].hide();
         }

         float var32 = this.selAnims[var25].getProgress();
         float var33 = this.hovAnims[var25].getProgress();
         int var34 = rgba(255, 255, 255, Math.round(var5 * (0.06F + 0.04F * var33)));
         int var35 = themeAccent(Math.round(var5 * (0.55F + 0.15F * var33)));
         GuiRenderUtil.rect(var26, var27, var28, var29, sc(5.0F), blend(var34, var35, var32));
         GuiRenderUtil.outline(
            var26,
            var27,
            var28,
            var29,
            sc(5.0F),
            1.0F,
            blend(rgba(255, 255, 255, Math.round(var5 * (0.14F + 0.06F * var33))), themeAccent(Math.round(var5 * 0.7F)), var32)
         );
         float var36 = var9;
         float var37 = var26 + var11 * 0.5F;
         float var38 = var27 + (var29 - var36) * 0.5F;
         int var39 = rgba(255, 255, 255, Math.round(var5 * 0.1F));
         int var40 = themeAccent(Math.round(var5 * 0.95F));
         GuiRenderUtil.rect(var37, var38, var36, var36, sc(3.0F), blend(var39, var40, var32));
         GuiRenderUtil.outline(var37, var38, var36, var36, sc(3.0F), 1.0F, rgba(255, 255, 255, Math.round(var5 * (0.2F + 0.15F * (1.0F - var32)))));
         if (var32 > 0.08F) {
            JGflFl5xwcndng.iconCentered(
               "cataclysm:icons/menu/new/checkmark.png",
               var37 + var36 * 0.5F,
               var38 + var36 * 0.5F,
               var36 * 0.7F,
               rgba(255, 255, 255, Math.round(var5 * var32))
            );
         }

         float var41 = var37 + var36 + var10;
         float var42 = Math.max(sc(4.0F), var26 + var28 - var41 - sc(4.0F));
         int var43 = blend(withAlpha(-4143924, var5), rgba(255, 255, 255, var5), var32);
         drawClippedText(FontFamily.INTER_SEMI, this.modes[var25], var41, var27 + (var29 - var7) * 0.5F, var42, var7, var43);
      }
   }

   public int CamZKOp() {
      int var1 = 0;

      for (String var5 : this.modes) {
         if (this.setting.isSelected(var5)) {
            var1++;
         }
      }

      return var1;
   }
}
