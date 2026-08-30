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


import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@VaQXV
@nGBvL
@dtp3NYrM8Z
public final class zIcZpjXROZ9mYd5nY extends RangeSetting<StringSetting> {
   public zIcZpjXROZ9mYd5nY(StringSetting var1) {
      super(var1);
   }

   @Override
   public boolean mouseDragged(Click var1, double var2, double var4, XUkVOzMB6JtuxT7pO5 var6) {
      if (var6.draggingSlider != this.setting) {
         return false;
      }

      this.XxDduI5Ur(var6, var1.x());
      return true;
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      float var7 = this.descriptionOffset(var2, 122.0F);
      float var8 = var3 + 8.0F;
      float var9 = var4 + 10.0F + var7;
      float var10 = 162.0F;
      float var11 = this.BtAqmhLx77YE(var2);
      this.state.sliderProgress = var2.lerp(this.state.sliderProgress, var11, var2.draggingSlider == this.setting ? 0.42F : 0.18F);
      this.state.slider(var8, var9 - 6.0F, var10, 15.0F);
      this.renderNameAndDescription(var1, var2, var3 + 10.0F, var4, 122.0F, 122.0F);
      String var12 = this.jkikPs(this.setting.getValue(), this.setting.getStep());
      float var13 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var12, 6.0F);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var12, var3 + 160.0F - var13, var4 + 4.5F, 6.0F, var2.color(225, 225, 225, 255));
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "H", var3 + 162.0F, var4 + 4.0F, 9.0F, var2.color(128, 128, 128, 255));
      GuiRenderUtil.rect(
         var8,
         var9,
         var10,
         3.0F,
         0.5F,
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50)
      );
      GuiRenderUtil.rect(
         var8,
         var9,
         var10 * this.state.sliderProgress,
         3.0F,
         0.5F,
         var2.color(145, 115, 185, 250),
         var2.color(195, 135, 195, 250),
         var2.color(145, 115, 185, 250),
         var2.color(125, 105, 145, 250)
      );
      GuiRenderUtil.rect(var8 + var10 * this.state.sliderProgress - 2.0F, var9 - 1.5F, 6.0F, 6.0F, 2.0F, var2.color(255, 255, 255, 255));
   }

   @Override
   public int order() {
      return 2;
   }

   @Override
   public boolean mouseReleased(Click var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var2.draggingSlider != this.setting) {
         return false;
      }

      var2.draggingSlider = null;
      return true;
   }

   public void XxDduI5Ur(XUkVOzMB6JtuxT7pO5 var1, double var2) {
      if (!(this.state.sliderWidth <= 0.0F)) {
         double var4 = this.setting.getMin();
         double var6 = this.setting.getMax();
         double var8 = var1.clamp((float)((var2 - this.state.sliderX) / this.state.sliderWidth), 0.0F, 1.0F);
         this.setting.setValue(var4 + (var6 - var4) * var8);
      }
   }

   public float BtAqmhLx77YE(XUkVOzMB6JtuxT7pO5 var1) {
      double var2 = this.setting.getMin();
      double var4 = this.setting.getMax();
      return var4 == var2 ? 0.0F : var1.clamp((float)((this.setting.getValue() - var2) / (var4 - var2)), 0.0F, 1.0F);
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return 21.0F + this.descriptionOffset(var1, 122.0F);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var1.button() == 0
         && var3.inside(var1.x(), var1.y(), this.state.sliderX, this.state.sliderY, this.state.sliderWidth, this.state.sliderHeight)) {
         var3.draggingSlider = this.setting;
         this.XxDduI5Ur(var3, var1.x());
         var3.activeColor = null;
         return true;
      } else {
         return false;
      }
   }

   public String jkikPs(double var1, double var3) {
      if (var3 >= 1.0) {
         return String.valueOf(Math.round(var1));
      }

      String var5 = String.format(Locale.ROOT, "%.2f", var1);

      while (var5.contains(".") && var5.endsWith("0")) {
         var5 = var5.substring(0, var5.length() - 1);
      }

      return var5.endsWith(".") ? var5.substring(0, var5.length() - 1) : var5;
   }
}
