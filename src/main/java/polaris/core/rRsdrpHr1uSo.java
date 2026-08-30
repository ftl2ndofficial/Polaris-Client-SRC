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
@Ml5nP
@nGBvL
@dtp3NYrM8Z
public class rRsdrpHr1uSo extends NumberSetting<ColorSetting> {
   public static final float BTN_H = 16.0F;
   public final jodMFxaV2CR pressAnim = new jodMFxaV2CR(200L);
   public static final float TEXT_SIZE = 8.5F;

   public rRsdrpHr1uSo(ColorSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(16.0F);
   }

   @Override
   public float getHeight() {
      return sc(16.0F);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      float var8 = sc(2.0F);
      float var9 = var6 + var8;
      float var10 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
      if (var5 == 0 && var1 >= var9 && var1 <= var9 + var10 && var3 >= var7 && var3 <= var7 + this.height) {
         this.setting.press();
         this.pressAnim.show();
      }
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = sc(2.0F);
      float var7 = var1 + var6;
      float var8 = Math.max(sc(8.0F), this.width - var6 * 2.0F);
      boolean var9 = var3 >= var7 && var3 <= var7 + var8 && var4 >= var2 && var4 <= var2 + this.height;
      this.updateHoverState(var9);
      float var10 = this.hoverAnimation.getProgress();
      float var11 = this.pressAnim.getProgress();
      if (var11 >= 1.0F) {
         this.pressAnim.hide();
      }

      float var12 = sc(8.5F);
      float var13 = 1.0F + 0.012F * var10 - 0.025F * var11;
      float var14 = var8 * var13;
      float var15 = this.height * var13;
      float var16 = var7 + (var8 - var14) * 0.5F;
      float var17 = var2 + (this.height - var15) * 0.5F;
      float var18 = sc(5.0F);
      int var19 = blend(rgba(255, 255, 255, Math.round(var5 * 0.07F)), themeAccent(Math.round(var5 * 0.78F)), var10);
      GuiRenderUtil.rect(var16, var17, var14, var15, var18, var19);
      GuiRenderUtil.outline(
         var16, var17, var14, var15, var18, 0.9F, blend(rgba(255, 255, 255, Math.round(var5 * 0.14F)), themeAccent(Math.round(var5 * 0.6F)), var10)
      );
      String var20 = this.setting.getName();
      int var21 = blend(withAlpha(-3223339, var5), rgba(255, 255, 255, var5), var10);
      float var22 = Math.max(sc(8.0F), var14 - sc(8.0F));
      float var23 = textWidth(FontFamily.INTER_SEMI, var20, var12);
      if (var23 <= var22) {
         GuiRenderUtil.text(FontFamily.INTER_SEMI, var20, var16 + (var14 - var23) / 2.0F, var17 + (var15 - var12) / 2.0F, var12, var21);
      } else {
         drawClippedText(FontFamily.INTER_SEMI, var20, var16 + sc(4.0F), var17 + (var15 - var12) / 2.0F, var22, var12, var21);
      }
   }
}
