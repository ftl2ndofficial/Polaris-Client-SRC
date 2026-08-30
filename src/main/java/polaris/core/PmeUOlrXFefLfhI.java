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


@nGBvL
@SRt3sbY
@dtp3NYrM8Z
@Ml5nP
public final class PmeUOlrXFefLfhI extends NumberSetting<BindSetting> {
   public final jodMFxaV2CR listenAnim = new jodMFxaV2CR(180L);
   public final jodMFxaV2CR widthAnim = new jodMFxaV2CR(180L);
   public static final float OUTLINE = 0.85F;
   public float targetBoxW = 40.0F;
   public float visualBoxW = 40.0F;
   public static final float NAME_SIZE = 8.5F;
   public static final float BOX_H = 18.0F;
   public static final float PAD_X = 8.0F;

   public PmeUOlrXFefLfhI(BindSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(18.0F);
      this.widthAnim.setImmediate(true);
   }

   @Override
   public float getHeight() {
      return sc(18.0F);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      float var8 = sc(2.0F);
      float var9 = sc(18.0F);
      float var10 = var7 + this.height * 0.5F;
      float var11 = var6 + this.width - var8;
      float var12 = this.visualBoxW;
      float var13 = var11 - var12;
      float var14 = var10 - var9 * 0.5F;
      boolean var15 = var1 >= var13 && var1 <= var13 + var12 && var3 >= var14 && var3 <= var14 + var9;
      if (listeningBindComp == this) {
         if (var5 == 0) {
            listeningBindComp = null;
            this.listenAnim.hide();
         } else {
            this.applyBind(BGQxgKlDWAZ9mTia.mouse(var5));
         }
      } else if (var15 || this.hovered(var6, var7, (int)var1, (int)var3)) {
         if (var5 == 0) {
            listeningBindComp = this;
            this.listenAnim.show();
         } else if (var5 == 1) {
            this.applyBind(BGQxgKlDWAZ9mTia.NONE);
         } else if (var5 == 2) {
            this.setting.reset();
            listeningBindComp = null;
         }
      }
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = this.getVisibilityAlpha();
      int var7 = Math.round(var5 * var6);
      if (var7 > 0) {
         boolean var8 = listeningBindComp == this;
         if (var8) {
            this.listenAnim.show();
         } else {
            this.listenAnim.hide();
         }

         float var9 = this.listenAnim.getProgress();
         this.targetBoxW = this.VBIe8jrXh(var8);
         this.visualBoxW = this.visualBoxW + (this.targetBoxW - this.visualBoxW) * 0.28F;
         float var10 = sc(2.0F);
         float var11 = sc(8.5F);
         float var12 = sc(18.0F);
         float var13 = var2 + this.height * 0.5F;
         float var14 = var1 + this.width - var10;
         float var15 = this.visualBoxW;
         float var16 = var14 - var15;
         float var17 = var13 - var12 * 0.5F;
         boolean var18 = var3 >= var16 && var3 <= var16 + var15 && var4 >= var17 && var4 <= var17 + var12 || this.hovered(var1, var2, var3, var4);
         this.updateHoverState(var18);
         float var19 = this.hoverAnimation.getProgress();
         float var20 = Math.max(0.0F, var16 - (var1 + var10) - sc(6.0F));
         drawClippedText(FontFamily.INTER_MEDIUM, this.setting.getName(), var1 + var10, var13 - var11 * 0.5F, var20, var11, withAlpha(-3223339, var7));
         int var21 = blend(rgba(255, 255, 255, Math.round(var7 * (0.07F + 0.04F * var19))), themeAccent(Math.round(var7 * (0.55F + 0.2F * var9))), var9);
         int var22 = blend(rgba(255, 255, 255, Math.round(var7 * (0.16F + 0.08F * var19))), themeAccent(Math.round(var7 * 0.9F)), var9);
         float var23 = sc(5.0F);
         GuiRenderUtil.rect(var16, var17, var15, var12, var23, var21);
         GuiRenderUtil.outline(var16, var17, var15, var12, var23, sc(0.85F), var22);
         String var24;
         if (var8) {
            var24 = "...";
         } else if (this.gGHCtVM()) {
            var24 = this.setting.getValue().getDisplayName();
         } else {
            var24 = "None";
         }

         float var25 = sc(8.0F);
         float var26 = textWidth(FontFamily.INTER_SEMI, var24, var25);
         boolean var27 = !this.gGHCtVM() || var8;
         float var28 = sc(11.0F);
         float var29 = (var27 ? var28 + sc(5.0F) : 0.0F) + var26;
         float var30 = var16 + (var15 - var29) * 0.5F;
         int var31 = blend(withAlpha(-6643540, var7), rgba(255, 255, 255, var7), var9);
         int var32 = blend(withAlpha(-5196610, var7), rgba(255, 255, 255, var7), Math.max(var9, this.gGHCtVM() ? 0.85F : 0.0F));
         if (var27) {
            JGflFl5xwcndng.icon("cataclysm:icons/menu/new/keyboard.png", var30, var17 + (var12 - var28) * 0.5F, var28, var31);
            var30 += var28 + sc(5.0F);
         }

         GuiRenderUtil.text(FontFamily.INTER_SEMI, var24, var30, var17 + (var12 - var25) * 0.5F, var25, var32);
      }
   }

   public void applyBind(BGQxgKlDWAZ9mTia var1) {
      this.setting.setValue(var1 != null ? var1 : BGQxgKlDWAZ9mTia.NONE);
      listeningBindComp = null;
      this.listenAnim.hide();
   }

   public boolean gGHCtVM() {
      BGQxgKlDWAZ9mTia var1 = this.setting.getValue();
      return var1 != null && var1.isBound();
   }

   public float VBIe8jrXh(boolean var1) {
      String var2;
      if (var1) {
         var2 = "...";
      } else if (this.gGHCtVM()) {
         var2 = this.setting.getValue().getDisplayName();
      } else {
         var2 = "None";
      }

      float var3 = sc(8.0F);
      float var4 = textWidth(FontFamily.INTER_SEMI, var2, var3);
      float var5 = this.gGHCtVM() && !var1 ? 0.0F : sc(11.0F) + sc(5.0F);
      return Math.max(sc(36.0F), var5 + var4 + sc(8.0F) * 2.0F);
   }
}
