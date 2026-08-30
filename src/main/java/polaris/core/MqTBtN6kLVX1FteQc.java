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
@Ml5nP
@dtp3NYrM8Z
public class MqTBtN6kLVX1FteQc extends NumberSetting<ModeSetting> {
   public static final float BOX = 12.5F;
   public static final float KEY_ICON_SIZE = 9.0F;
   public final jodMFxaV2CR toggleAnim = new jodMFxaV2CR(220L);
   public static final float NAME_SIZE = 8.5F;
   public static final String KEYBOARD_ICON = "m";
   public static final float KEY_ICON_GAP = 4.5F;
   public final jodMFxaV2CR textColorAnim = new jodMFxaV2CR(260L);

   public MqTBtN6kLVX1FteQc(ModeSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(16.0F);
      this.toggleAnim.setImmediate(var1.getValue());
      this.textColorAnim.setImmediate(var1.getValue());
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = this.getVisibilityAlpha();
      if (!(var6 <= 0.005F)) {
         int var7 = Math.round(var5 * var6);
         boolean var8 = this.setting.getValue();
         if (var8) {
            this.toggleAnim.show();
            this.textColorAnim.show();
         } else {
            this.toggleAnim.hide();
            this.textColorAnim.hide();
         }

         boolean var9 = this.hovered(var1, var2, var3, var4);
         this.updateHoverState(var9);
         float var10 = this.hoverAnimation.getProgress();
         float var11 = this.toggleAnim.getProgress();
         float var12 = this.textColorAnim.getProgress();
         float var13 = sc(8.5F);
         float var14 = sc(12.5F);
         float var15 = sc(9.0F);
         float var16 = sc(4.5F);
         this.drawSettingIcon("Z", var1, var2, this.height, var7);
         float var17 = this.contentX(var1);
         float var18 = var1 + this.width - this.rowPad();
         float var19 = var14 * (1.0F + 0.03F * var10);
         float var20 = var18 - var14 + (var14 - var19) * 0.5F;
         float var21 = var2 + (this.height - var19) * 0.5F;
         float var22 = var20 - var16 - var15;
         float var23 = var2 + (this.height - var15) * 0.5F + sc(1.0F);
         int var24 = withAlpha(-7696744, var7);
         if (var9) {
            var24 = blend(var24, themeAccent(var7), var10 * 0.55F);
         }

         GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "m", var22, var23, var15, var24);
         float var25 = Math.max(0.0F, var22 - var17 - sc(6.0F));
         int var26 = blend(withAlpha(-3223339, var7), themeAccent(var7), var12);
         if (var25 > 0.0F) {
            drawClippedText(FontFamily.INTER_MEDIUM, this.setting.getName(), var17, var2 + (this.height - var13) * 0.5F, var25, var13, var26);
         }

         int var27 = rgba(255, 255, 255, Math.round(var7 * (0.1F + 0.05F * var10)));
         int var28 = themeAccent(Math.round(var7 * 0.95F));
         float var29 = sc(3.5F);
         GuiRenderUtil.rect(var20, var21, var19, var19, var29, blend(var27, var28, var11));
         if (var11 < 0.95F) {
            GuiRenderUtil.outline(var20, var21, var19, var19, var29, 0.7F, rgba(255, 255, 255, Math.round(var7 * (0.16F + 0.08F * var10) * (1.0F - var11))));
         }

         if (var11 > 0.05F) {
            float var30 = var19 * 0.12F;
            drawCheckMark(var20 + var30, var21 + var30, var19 - var30 * 2.0F, var19 - var30 * 2.0F, rgba(255, 255, 255, Math.round(var7 * var11)));
         }
      }
   }

   @Override
   public float getHeight() {
      return sc(16.0F);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      if (this.hovered(var6, var7, (int)var1, (int)var3)) {
         if (var5 == 0) {
            boolean var8 = !this.setting.getValue();
            this.setting.setValue(var8);
            if (var8) {
               this.toggleAnim.show();
               this.textColorAnim.show();
            } else {
               this.toggleAnim.hide();
               this.textColorAnim.hide();
            }
         } else if (var5 == 2) {
            this.setting.reset();
            boolean var9 = this.setting.getValue();
            this.toggleAnim.setImmediate(var9);
            this.textColorAnim.setImmediate(var9);
         }
      }
   }
}
