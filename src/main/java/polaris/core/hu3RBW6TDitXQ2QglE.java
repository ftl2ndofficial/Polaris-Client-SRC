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
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@esYAbDw
@nGBvL
@Ml5nP
@dtp3NYrM8Z
public final class hu3RBW6TDitXQ2QglE extends RangeSetting<ListSetting> {
   public hu3RBW6TDitXQ2QglE(ListSetting var1) {
      super(var1);
   }

   public float P4BaEj2UPbS(int var1) {
      return var1 <= 0 ? 18.0F : 17.0F + (var1 - 1) * 5.5F;
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return this.P4BaEj2UPbS(this.descriptionLines(var1, 131.0F).size());
   }

   @Override
   public boolean mouseReleased(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var2.draggingColor != this.setting) {
         return false;
      }

      var2.draggingColor = null;
      var2.draggingColorPart = 0;
      return true;
   }

   public int Ekhj7mmGV(int var1, int var2, int var3, float var4) {
      return new Color(var1, var2, var3, Math.max(0, Math.min(255, Math.round(255.0F * var4)))).getRGB();
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var1.button() == 0
         && var3.inside(var1.x(), var1.y(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
         var3.activeColor = var3.activeColor == this.setting ? null : this.setting;
         return true;
      } else {
         return false;
      }
   }

   public void BKu4zdENJua(XUkVOzMB6JtuxT7pO5 var1, double var2, double var4, int var6) {
      if (var6 == 1) {
         this.state.saturation = var1.clamp((float)((var2 - this.state.paletteX) / this.state.paletteSize), 0.0F, 1.0F);
         this.state.brightness = 1.0F - var1.clamp((float)((var4 - this.state.paletteY) / this.state.paletteSize), 0.0F, 1.0F);
      } else if (var6 == 2) {
         this.state.hue = var1.clamp((float)((var4 - this.state.hueY) / this.state.hueHeight), 0.0F, 1.0F);
      }

      int var7 = Color.HSBtoRGB(this.state.hue, this.state.saturation, this.state.brightness);
      this.setting
         .setValue(new Color(XUkVOzMB6JtuxT7pO5.red(var7), XUkVOzMB6JtuxT7pO5.green(var7), XUkVOzMB6JtuxT7pO5.blue(var7), this.setting.getValue().getAlpha()));
      this.state.colorSynced = true;
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      List var7 = this.descriptionLines(var2, 131.0F);
      float var8 = this.P4BaEj2UPbS(var7.size());
      this.markRow(var3, var4, var8);
      float var9 = var3 + 8.0F;
      float var10 = var4 - 3.0F;
      this.state.box(var9, var10, 162.0F, var8);
      this.state.colorX = var3 + 158.5F;
      this.state.colorY = var10 + 5.0F;
      this.state.colorWidth = 9.0F;
      this.state.colorHeight = 9.0F;
      this.kcD7uD6PE0(var2);
      GuiRenderUtil.outline(
         this.state.colorX,
         this.state.colorY,
         9.0F,
         9.0F,
         3.5F,
         0.5F,
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50),
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50)
      );
      GuiRenderUtil.rect(
         this.state.colorX,
         this.state.colorY,
         9.0F,
         9.0F,
         3.5F,
         var2.multiplyAlpha(this.setting.getValue().getRGB(), 1.0F),
         var2.multiplyAlpha(this.setting.getValue().getRGB(), 1.0F),
         var2.multiplyAlpha(this.setting.getValue().getRGB(), 1.0F),
         var2.multiplyAlpha(this.setting.getValue().getRGB(), 1.0F)
      );
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "J", this.state.colorX - 11.0F, this.state.colorY + 0.5F, 8.0F, var2.color(128, 128, 128, 255));
      var2.renderClippedText(
         var1, FontFamily.SEMIBOLD, this.setting.getName(), var3 + 10.0F, var10 + 3.0F, 131.0F, 6.0F, new Color(225, 225, 225, 255).getRGB()
      );
      if (!var7.isEmpty()) {
         var2.renderWrappedText(var1, FontFamily.SEMIBOLD, var7, var3 + 10.0F, var10 + 10.5F, 131.0F, 5.0F, 5.5F, new Color(145, 145, 145, 190).getRGB());
      }
   }

   @Override
   public void renderFloatingOverlay(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2) {
      boolean var3 = var2.activeColor == this.setting && this.state.visible;
      this.state.colorPickerAnimation.setDirection(var3 ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      float var4 = var2.clamp(this.state.colorPickerAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      if (!(var4 <= 0.01F)) {
         if (var3) {
            this.state.popupWidth = 87.0F;
            this.state.popupHeight = 76.0F;
            this.state.popupX = this.state.colorX - this.state.popupWidth - 6.0F;
            this.state.popupY = this.state.colorY - 4.0F;
            this.state.paletteX = this.state.popupX + 7.0F;
            this.state.paletteY = this.state.popupY + 7.0F;
            this.state.paletteSize = 62.0F;
            this.state.hueX = this.state.paletteX + this.state.paletteSize + 5.0F;
            this.state.hueY = this.state.paletteY;
            this.state.hueWidth = 7.0F;
            this.state.hueHeight = this.state.paletteSize;
         } else if (this.state.popupWidth <= 0.0F || this.state.popupHeight <= 0.0F) {
            return;
         }

         GuiRenderUtil.rect(
            this.state.popupX,
            this.state.popupY,
            this.state.popupWidth,
            this.state.popupHeight,
            5.0F,
            var2.withAlpha(new Color(125, 125, 125, 220), var4),
            var2.withAlpha(new Color(125, 125, 125, 220), var4),
            var2.withAlpha(new Color(115, 115, 115, 220), var4),
            var2.withAlpha(new Color(115, 115, 115, 220), var4)
         );
         GuiRenderUtil.outline(
            this.state.popupX,
            this.state.popupY,
            this.state.popupWidth,
            this.state.popupHeight,
            5.0F,
            0.35F,
            var2.withAlpha(new Color(255, 255, 255, 90), var4),
            var2.withAlpha(new Color(255, 255, 255, 45), var4),
            var2.withAlpha(new Color(255, 255, 255, 90), var4),
            var2.withAlpha(new Color(255, 255, 255, 45), var4)
         );
         int var5 = Color.HSBtoRGB(this.state.hue, 1.0F, 1.0F);
         GuiRenderUtil.rect(
            this.state.paletteX,
            this.state.paletteY,
            this.state.paletteSize,
            this.state.paletteSize,
            4.0F,
            this.Ekhj7mmGV(255, 255, 255, var4),
            this.Ekhj7mmGV(XUkVOzMB6JtuxT7pO5.red(var5), XUkVOzMB6JtuxT7pO5.green(var5), XUkVOzMB6JtuxT7pO5.blue(var5), var4),
            this.Ekhj7mmGV(0, 0, 0, var4),
            this.Ekhj7mmGV(0, 0, 0, var4)
         );
         float var6 = this.state.paletteX + this.state.saturation * this.state.paletteSize;
         float var7 = this.state.paletteY + (1.0F - this.state.brightness) * this.state.paletteSize;
         GuiRenderUtil.outline(var6 - 2.5F, var7 - 2.5F, 5.0F, 5.0F, 1.5F, 1.0F, var2.withAlpha(new Color(255, 255, 255, 245), var4));
         int[] var8 = new int[]{
            Color.HSBtoRGB(0.0F, 1.0F, 1.0F),
            Color.HSBtoRGB(0.16666667F, 1.0F, 1.0F),
            Color.HSBtoRGB(0.33333334F, 1.0F, 1.0F),
            Color.HSBtoRGB(0.5F, 1.0F, 1.0F),
            Color.HSBtoRGB(0.6666667F, 1.0F, 1.0F),
            Color.HSBtoRGB(0.8333333F, 1.0F, 1.0F),
            Color.HSBtoRGB(1.0F, 1.0F, 1.0F)
         };
         float var9 = this.state.hueHeight / (var8.length - 1);

         for (int var10 = 0; var10 < var8.length - 1; var10++) {
            int var11 = var8[var10];
            int var12 = var8[var10 + 1];
            float var13 = this.state.hueY + var10 * var9;
            GuiRenderUtil.rect(
               this.state.hueX,
               var13,
               this.state.hueWidth,
               var9 + 0.8F,
               var10 == 0 ? 1.5F : 0.0F,
               var10 == 0 ? 1.5F : 0.0F,
               var10 == var8.length - 2 ? 1.5F : 0.0F,
               var10 == var8.length - 2 ? 1.5F : 0.0F,
               this.Ekhj7mmGV(XUkVOzMB6JtuxT7pO5.red(var11), XUkVOzMB6JtuxT7pO5.green(var11), XUkVOzMB6JtuxT7pO5.blue(var11), var4),
               this.Ekhj7mmGV(XUkVOzMB6JtuxT7pO5.red(var11), XUkVOzMB6JtuxT7pO5.green(var11), XUkVOzMB6JtuxT7pO5.blue(var11), var4),
               this.Ekhj7mmGV(XUkVOzMB6JtuxT7pO5.red(var12), XUkVOzMB6JtuxT7pO5.green(var12), XUkVOzMB6JtuxT7pO5.blue(var12), var4),
               this.Ekhj7mmGV(XUkVOzMB6JtuxT7pO5.red(var12), XUkVOzMB6JtuxT7pO5.green(var12), XUkVOzMB6JtuxT7pO5.blue(var12), var4)
            );
         }

         GuiRenderUtil.rect(
            this.state.hueX - 1.0F,
            this.state.hueY + this.state.hue * this.state.hueHeight - 1.0F,
            this.state.hueWidth + 2.0F,
            2.0F,
            0.0F,
            this.Ekhj7mmGV(255, 255, 255, var4)
         );
      }
   }

   public void kcD7uD6PE0(XUkVOzMB6JtuxT7pO5 var1) {
      if (var1.draggingColor != this.setting) {
         Color var2 = this.setting.getValue();
         float[] var3 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
         this.state.hue = var3[0];
         this.state.saturation = var3[1];
         this.state.brightness = var3[2];
         this.state.colorSynced = true;
      }
   }

   @Override
   public boolean mouseClickedOverlay(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var2.activeColor != this.setting || var1.button() != 0) {
         return false;
      }

      if (!this.state.visible) {
         var2.activeColor = null;
         return false;
      }

      if (var2.inside(var1.x(), var1.y(), this.state.paletteX, this.state.paletteY, this.state.paletteSize, this.state.paletteSize)) {
         var2.draggingColor = this.setting;
         var2.draggingColorPart = 1;
         this.BKu4zdENJua(var2, var1.x(), var1.y(), 1);
         return true;
      }

      if (var2.inside(var1.x(), var1.y(), this.state.hueX, this.state.hueY, this.state.hueWidth, this.state.hueHeight)) {
         var2.draggingColor = this.setting;
         var2.draggingColorPart = 2;
         this.BKu4zdENJua(var2, var1.x(), var1.y(), 2);
         return true;
      }

      if (!var2.inside(var1.x(), var1.y(), this.state.colorX, this.state.colorY, this.state.colorWidth, this.state.colorHeight)) {
         var2.activeColor = null;
      }

      return false;
   }

   @Override
   public boolean mouseDragged(Click var1, double var2, double var4, XUkVOzMB6JtuxT7pO5 var6) {
      if (var6.draggingColor != this.setting) {
         return false;
      }

      this.BKu4zdENJua(var6, var1.x(), var1.y(), var6.draggingColorPart);
      return true;
   }

   @Override
   public int order() {
      return 4;
   }
}
