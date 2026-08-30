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
@esYAbDw
@VaQXV
public final class yGJewkCbXdyiO extends LjcgbSdTEnGHbJ8oG {
   public float[] chipY;
   public float[] chipX;
   public float computedTotalHeight = 36.0F;
   public static final float CHIPS_TOP_OFFSET = 22.0F;
   public static final float CHIP_LINE_GAP = 4.0F;
   public final BooleanSetting multiSetting;
   public static final float CHIP_PADDING_X = 8.0F;
   public static final float CHECKBOX_GAP = 4.0F;
   public static final float CHECKBOX_SIZE = 12.0F;
   public static final float CHIP_GAP = 4.0F;
   public static final float CHIP_HEIGHT = 20.0F;
   public float[] chipW;

   public yGJewkCbXdyiO(BooleanSetting var1) {
      super(var1);
      this.multiSetting = var1;
   }

   @Override
   public int labelColor() {
      return ThemeColors.TEXT_TEXT;
   }

   @Override
   public int controlWidth() {
      return 0;
   }

   @Override
   public float extraHeight() {
      return Math.max(0.0F, this.computedTotalHeight - 36.0F);
   }

   @Override
   public void renderControl() {
      this.W1SxiBl4e3yd();
      List var1 = this.multiSetting.getModes();
      int var2 = var1.size();
      int var3 = 0;

      for (String var5 : (java.util.List<String>)(java.util.List<?>)var1) {
         if (this.multiSetting.isSelected(var5)) {
            var3++;
         }
      }

      String var26 = var3 + "/" + var2;
      float var27 = 10.0F;
      float var6 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var26, this.px(var27)) / Math.max(0.001F, this.px(1.0F));
      float var7 = var6 + 12.0F;
      float var8 = 16.0F;
      float var9 = this.rowX + this.rowWidth - 16 - var7;
      float var10 = this.rowY + 3.0F;
      int var11 = var3 > 0 ? AccentManager.getAccent() : ThemeColors.BACKGROUND_SURFACE_S;
      this.rect(var9, var10, var7, var8, var11, 4.0F, this.rowAlpha * (var3 > 0 ? 0.85F : 0.6F));
      this.outline(var9, var10, var7, var8, var3 > 0 ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, 4.0F, 0.5F, this.rowAlpha);
      this.textCentered(
         var9 + var7 / 2.0F,
         this.centeredTextY(var10 + var8 / 2.0F, var27),
         var27,
         var26,
         var3 > 0 ? ColorUtil.WHITE : ThemeColors.TEXT_GHOST,
         this.rowAlpha,
         FontFamily.SF_PRO_MEDIUM
      );

      for (int var12 = 0; var12 < var2; var12++) {
         float var13 = this.chipX[var12];
         float var14 = this.chipY[var12];
         float var15 = this.chipW[var12];
         float var16 = 20.0F;
         String var17 = (String)var1.get(var12);
         boolean var18 = this.multiSetting.isSelected(var17);
         boolean var19 = this.hit(this.mouseX, this.mouseY, var13, var14, var15, var16);
         int var20 = var18
            ? (var19 ? ThemeColors.SURFACE_ACTIVE : ThemeColors.SURFACE_ACTIVE)
            : (var19 ? ThemeColors.SURFACE_HOVER : ThemeColors.BACKGROUND_SURFACE_S);
         this.rect(var13, var14, var15, var16, var20, 5.0F, this.rowAlpha);
         this.outline(var13, var14, var15, var16, var18 ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, 5.0F, 0.5F, this.rowAlpha);
         float var21 = var13 + 8.0F;
         float var22 = var14 + (var16 - 12.0F) / 2.0F;
         this.rect(var21, var22, 12.0F, 12.0F, var18 ? AccentManager.getAccent() : ThemeColors.CONTROL, 3.0F, this.rowAlpha);
         this.outline(var21, var22, 12.0F, 12.0F, var18 ? AccentManager.getAccent() : ThemeColors.OUTLINES_SMALL, 3.0F, 0.5F, this.rowAlpha);
         if (var18) {
            this.texture(var21 + 1.0F, var22 + 1.0F, 10.0F, "icons/menu/new/checkmark.png", ColorUtil.WHITE, this.rowAlpha);
         }

         float var23 = var21 + 12.0F + 4.0F;
         String var24 = RYKMgff4LlJgokK.option(var17);
         int var25 = var18 ? ThemeColors.TEXT_TITLE : ThemeColors.TEXT_TEXT;
         this.text(var23, this.centeredTextY(var14 + var16 / 2.0F, 10.0F), 10.0F, var24, var25, this.rowAlpha, FontFamily.SF_PRO_MEDIUM);
      }
   }

   @Override
   public int controlHeight() {
      return 0;
   }

   @Override
   public void placeControl(r7DHQIEpDxNakpKZ var1) {
      this.W1SxiBl4e3yd();
   }

   public void W1SxiBl4e3yd() {
      List var1 = this.multiSetting.getModes();
      int var2 = var1.size();
      if (this.chipX == null || this.chipX.length != var2) {
         this.chipX = new float[var2];
         this.chipY = new float[var2];
         this.chipW = new float[var2];
      }

      float var3 = this.rowX + 16;
      float var4 = this.rowY + 22.0F;
      float var5 = this.rowX + this.rowWidth - 16;
      float var6 = var5 - var3;
      float var7 = var3;
      float var8 = var4;

      for (int var9 = 0; var9 < var2; var9++) {
         String var10 = (String)var1.get(var9);
         String var11 = RYKMgff4LlJgokK.option(var10);
         float var12 = GuiRenderUtil.textWidth(FontFamily.SF_PRO_MEDIUM, var11, this.px(10.0F)) / Math.max(0.001F, this.px(1.0F));
         float var13 = Math.min(var6, Math.max(36.0F, 24.0F + var12 + 8.0F));
         if (var7 > var3 && var7 + var13 > var5 + 0.5F) {
            var7 = var3;
            var8 += 24.0F;
         }

         this.chipX[var9] = var7;
         this.chipY[var9] = var8;
         this.chipW[var9] = var13;
         var7 += var13 + 4.0F;
      }

      float var14 = var2 == 0 ? var4 : var8 + 20.0F;
      this.computedTotalHeight = Math.max(36.0F, var14 + 4.0F - this.rowY);
   }

   @Override
   public boolean click(int var1, int var2) {
      this.host.closeOtherRows(this);
      List var3 = this.multiSetting.getModes();
      int var4 = var3.size();

      for (int var5 = 0; var5 < var4; var5++) {
         float var6 = this.chipX[var5];
         float var7 = this.chipY[var5];
         float var8 = this.chipW[var5];
         if (this.hit(var1, var2, var6, var7, var8, 20.0F)) {
            String var9 = (String)var3.get(var5);
            this.multiSetting.setSelected(var9, !this.multiSetting.isSelected(var9));
            this.W1SxiBl4e3yd();
            return true;
         }
      }

      return false;
   }
}
