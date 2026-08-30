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
import java.util.List;
import java.util.StringJoiner;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@Ml5nP
@nGBvL
public final class TdzWPLlZrv4T extends RangeSetting<BooleanSetting> {
   public TdzWPLlZrv4T(BooleanSetting var1) {
      super(var1);
   }

   @Override
   public boolean hasDescription() {
      return this.setting.shouldRenderDescription() && super.hasDescription();
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      this.state.expandAnimation.setDirection(this.state.expanded ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      List var7 = this.descriptionLines(var2, 140.0F);
      float var8 = this.descriptionOffset(var7.size());
      float var9 = var3 + 8.0F;
      float var10 = var4 + 10.0F + var8;
      float var11 = 162.0F;
      float var12 = 17.0F;
      this.state.box(var9, var10, var11, var12);
      var2.renderClippedText(var1, FontFamily.SEMIBOLD, this.setting.getName(), var3 + 10.0F, var4, 140.0F, 6.0F, new Color(225, 225, 225, 255).getRGB());
      String var13 = this.setting.selectedCount() + "/" + this.setting.getModes().size();
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var13, var3 + 157.0F, var4 + 1.5F, 6.0F, var2.color(225, 225, 225, 255));
      if (!var7.isEmpty()) {
         var2.renderWrappedText(var1, FontFamily.SEMIBOLD, var7, var3 + 10.0F, var4 + 8.5F, 140.0F, 5.0F, 5.5F, new Color(145, 145, 145, 190).getRGB());
      }

      GuiRenderUtil.rect(
         var9,
         var10,
         var11,
         var12,
         4.0F,
         var2.color(125, 126, 123, 50),
         var2.color(115, 116, 113, 50),
         var2.color(115, 116, 113, 50),
         var2.color(125, 126, 123, 50)
      );
      GuiRenderUtil.outline(
         var9,
         var10,
         var11,
         var12,
         4.0F,
         0.15F,
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50),
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50)
      );
      GuiRenderUtil.pushScissor(var1, var9, var10, var11 - 15.0F, var12);
      var2.renderClippedText(
         var1, FontFamily.SEMIBOLD, this.wzWrpTlOgf(), var9 + 14.0F, var10 + 5.5F, var11 - 31.0F, 5.5F, new Color(255, 255, 255, 255).getRGB()
      );
      GuiRenderUtil.popScissor(var1);
      float var14 = var2.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      float var15 = var9 + var11 - 12.0F;
      float var16 = var10 + 6.0F;
      float var17 = 6.0F;
      float var18 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, "0", var17);
      GuiRenderUtil.text(
         FontFamily.MAINMENUSCREEN, "0", var15, var16, var17, var2.color(161, 162, 167, 255), 180.0F * var14, var15 + var18 * 0.5F, var16 + var17 * 0.5F
      );
      GuiRenderUtil.text(FontFamily.CATEGORY_ICONS, "l", var9 + 4.0F, var10 + 4.5F, 8.0F, var2.color(161, 162, 167, 255));
   }

   @Override
   public void renderOverlay(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2) {
      float var3 = var2.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      if (this.state.visible && !(var3 <= 0.01F)) {
         float var4 = 15.0F;
         float var5 = this.setting.getModes().size() * var4 * var3;
         float var6 = this.state.boxY + this.state.boxHeight + 1.0F;
         this.state.options(this.state.boxX, var6, this.state.boxWidth, var4, this.setting.getModes().size());
         GuiRenderUtil.rect(
            this.state.boxX,
            var6,
            this.state.boxWidth,
            var5,
            5.0F,
            var2.color(125, 126, 123, 50),
            var2.color(115, 116, 113, 50),
            var2.color(115, 116, 113, 50),
            var2.color(125, 126, 123, 50)
         );
         GuiRenderUtil.outline(
            this.state.boxX,
            var6,
            this.state.boxWidth,
            var5,
            5.0F,
            0.15F,
            var2.color(255, 255, 255, 255),
            var2.color(255, 255, 255, 50),
            var2.color(255, 255, 255, 255),
            var2.color(255, 255, 255, 50)
         );
         GuiRenderUtil.pushScissor(var1, this.state.boxX, var6, this.state.boxWidth, var5);
         float var7 = var6;

         for (String var9 : this.setting.getModes()) {
            boolean var10 = this.setting.isSelected(var9);
            int var11 = Math.round((var10 ? 255.0F : 155.0F) * var3);
            var2.renderClippedText(
               var1,
               FontFamily.SEMIBOLD,
               var9,
               this.state.boxX + 14.0F,
               var7 + 5.5F,
               this.state.boxWidth - 23.0F,
               5.5F,
               new Color(245, 245, 245, var11).getRGB()
            );
            GuiRenderUtil.text(FontFamily.CATEGORY_ICONS, "l", this.state.boxX + 4.0F, var7 + 4.5F, 8.0F, var2.color(245, 245, 245, var11));
            if (this.setting.isSelected(var9)) {
               GuiRenderUtil.text(
                  FontFamily.MAINMENUSCREEN, "F", this.state.boxX + this.state.boxWidth - 12.0F, var7 + 4.5F, 6.0F, var2.color(245, 245, 245, var11)
               );
            }

            var7 += var4;
         }

         GuiRenderUtil.popScissor(var1);
      }
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      this.state.expandAnimation.setDirection(this.state.expanded ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      return 34.0F
         + this.descriptionOffset(var1, 140.0F)
         + this.setting.getModes().size() * 15.0F * var1.clamp(this.state.expandAnimation.getOutput().floatValue(), 0.0F, 1.0F);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var3.inside(var1.x(), var1.y(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
         this.state.expanded = !this.state.expanded;
         var3.activeColor = null;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public float layoutHeight(XUkVOzMB6JtuxT7pO5 var1) {
      return 34.0F + this.descriptionOffset(var1, 140.0F);
   }

   @Override
   public int order() {
      return 1;
   }

   public String wzWrpTlOgf() {
      if (this.setting.selectedCount() <= 0) {
         return "None";
      }

      StringJoiner var1 = new StringJoiner(", ");

      for (String var3 : this.setting.getModes()) {
         if (this.setting.isSelected(var3)) {
            var1.add(var3);
         }
      }

      return var1.toString();
   }

   @Override
   public boolean mouseClickedOverlay(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var1.button() == 0 && this.state.visible && this.state.expanded) {
         if (!var2.inside(
            var1.x(),
            var1.y(),
            this.state.optionX,
            this.state.optionY,
            this.state.optionWidth,
            this.state.optionHeight * this.state.optionCount
         )) {
            return false;
         } else {
            int var3 = (int)((var1.y() - this.state.optionY) / this.state.optionHeight);
            if (var3 >= 0 && var3 < this.setting.getModes().size()) {
               String var4 = this.setting.getModes().get(var3);
               this.setting.setSelected(var4, !this.setting.isSelected(var4));
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }
}
