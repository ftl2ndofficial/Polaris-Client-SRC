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
@nGBvL
@dtp3NYrM8Z
@SRt3sbY
public class OjIZgjhZCIC extends NumberSetting<GroupSetting> {
   public static OjIZgjhZCIC editing;
   public static final float NAME_SIZE = 9.5F;
   public final jodMFxaV2CR focusAnim = new jodMFxaV2CR(150L);
   public final TSsavaRlojz textField;
   public static final float INPUT_H = 18.0F;

   public OjIZgjhZCIC(GroupSetting var1, float var2) {
      super(var1, var2);
      this.height = sc(28.0F);
      this.textField = new TSsavaRlojz(0.0F, 0.0F, var2, sc(18.0F), sc(5.0F));
      this.textField.setBackgroundColor(rgba(255, 255, 255, 20));
      this.textField.setChangeCallback(var1x -> var1.setValue(var1x));
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5, float var6, float var7) {
      if (var5 == 0) {
         float var8 = sc(2.5F);
         float var9 = var6 + var8;
         float var10 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
         float var11 = sc(18.0F);
         float var12 = var7 + this.height - var11;
         if (editing != this) {
            if (var1 >= var9 && var1 <= var9 + var10 && var3 >= var12 && var3 <= var12 + var11) {
               if (editing != null) {
                  editing.textField.setFocused(false);
               }

               editing = this;
               this.textField.setText(this.setting.getValue() != null ? this.setting.getValue() : "");
               this.textField.setPosition(var9, var12);
               this.textField.setSize(var10, var11);
               this.textField.setFocused(true);
            }
         } else {
            if (!(var1 < var9) && !(var1 > var9 + var10) && !(var3 < var12) && !(var3 > var12 + var11)) {
               this.textField.mouseClicked(var1, var3, var5);
            } else {
               editing = null;
               this.textField.setFocused(false);
            }
         }
      }
   }

   @Override
   public float getHeight() {
      return sc(28.0F);
   }

   @Override
   public void draw(float var1, float var2, int var3, int var4, int var5) {
      this.height = this.getHeight();
      float var6 = sc(9.5F);
      float var7 = sc(18.0F);
      float var8 = sc(2.5F);
      float var9 = var1 + var8;
      float var10 = Math.max(sc(8.0F), this.width - var8 * 2.0F);
      drawClippedText(FontFamily.INTER_SEMI, this.setting.getName(), var9, var2 + sc(0.5F), var10, var6, withAlpha(-3223339, var5));
      float var11 = var2 + this.height - var7;
      boolean var12 = editing == this;
      if (var12) {
         this.focusAnim.show();
      } else {
         this.focusAnim.hide();
      }

      float var13 = this.focusAnim.getProgress();
      int var14 = blend(rgba(255, 255, 255, Math.round(var5 * 0.06F)), themeAccent(Math.round(var5 * 0.14F)), var13);
      GuiRenderUtil.rect(var9, var11, var10, var7, sc(6.0F), var14);
      GuiRenderUtil.outline(
         var9, var11, var10, var7, sc(6.0F), 1.1F, blend(rgba(255, 255, 255, Math.round(var5 * 0.14F)), themeAccent(Math.round(var5 * 0.55F)), var13)
      );
      if (var12) {
         this.textField.setPosition(var9, var11);
         this.textField.setSize(var10, var7);
         this.textField.setTextSize(sc(9.0F));
         this.textField.render(null);
      } else {
         String var15 = this.setting.getValue();
         if (var15 != null && !var15.isEmpty()) {
            float var17 = sc(9.0F);
            drawClippedText(FontFamily.INTER_SEMI, var15, var9 + sc(7.0F), var11 + (var7 - var17) * 0.5F, var10 - sc(14.0F), var17, withAlpha(-3618094, var5));
         } else {
            float var16 = sc(8.0F);
            drawClippedText(
               FontFamily.INTER_SEMI,
               "Click to edit…",
               var9 + sc(7.0F),
               var11 + (var7 - var16) * 0.5F,
               var10 - sc(14.0F),
               var16,
               withAlpha(-6907226, var5)
            );
         }
      }

      this.updateHoverState(this.hovered(var1, var2, var3, var4));
   }

   @Override
   public void setWidth(float var1) {
      super.setWidth(var1);
      float var2 = sc(2.5F);
      this.textField.setSize(Math.max(sc(20.0F), var1 - var2 * 2.0F), sc(18.0F));
   }

   public boolean charTyped(char var1, int var2) {
      return editing != this ? false : this.textField.charTyped(var1, var2);
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (editing != this) {
         return false;
      }

      if (var1 != 256 && var1 != 257 && var1 != 335) {
         return this.textField.keyPressed(var1, var2, var3);
      }

      editing = null;
      this.textField.setFocused(false);
      return true;
   }
}
