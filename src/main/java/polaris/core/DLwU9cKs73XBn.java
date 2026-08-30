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

@dtp3NYrM8Z
public class DLwU9cKs73XBn extends wTtMjzFDowzSrcf {
   public final zxqxHGXdTV progressAnimation = new zxqxHGXdTV();
   public float min;
   public float sliderWidth;
   public float sliderX;
   public final String suffix;
   public float value;
   public float max;
   public boolean dragging;
   public final StringSetting setting;
   public float sliderHeight;
   public float sliderY;

   public DLwU9cKs73XBn(StringSetting var1, String var2) {
      super(var1.getName());
      this.setting = var1;
      this.value = var1.getFloat();
      this.min = (float)var1.getMin();
      this.max = (float)var1.getMax();
      this.suffix = var2 == null ? "" : var2;
      this.progressAnimation.set(this.TimYRn());
   }

   public void N3F0UfhVUfV(double var1) {
      float var3 = this.clamp((float)((var1 - this.sliderX) / this.sliderWidth), 0.0F, 1.0F);
      float var4 = this.min + (this.max - this.min) * var3;
      float var5 = (float)this.setting.getStep();
      if (var5 <= 0.0F) {
         var5 = 0.1F;
      }

      this.value = Math.round(var4 / var5) * var5;
      this.value = this.clamp(this.value, this.min, this.max);
      this.setting.setValue((double)this.value);
   }

   @Override
   public boolean mouseReleased(Click var1) {
      if (!this.dragging) {
         return false;
      }

      this.dragging = false;
      return true;
   }

   public String sO0qLBM(float var1) {
      float var2 = (float)this.setting.getStep();
      int var3 = 1;
      if (var2 > 0.0F && var2 < 1.0F) {
         var3 = Math.min(4, Math.max(0, (int)Math.ceil(-Math.log10(var2))));
      } else if (var2 >= 1.0F) {
         var3 = 0;
      }

      return String.format(Locale.US, "%." + var3 + "f", var1) + this.suffix;
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.value = this.setting.getFloat();
      this.min = (float)this.setting.getMin();
      this.max = (float)this.setting.getMax();
      this.sliderWidth = 40.0F * var6;
      this.sliderX = var2 + var4 - this.sliderWidth - 7.0F * var6;
      this.sliderY = var3 + 14.0F * var6;
      this.sliderHeight = 3.0F * var6;
      this.progressAnimation.run(this.TimYRn(), this.dragging ? 0.1 : 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.progressAnimation.update();
      float var8 = this.progressAnimation.get();
      float var9 = this.min + (this.max - this.min) * var8;
      float var10 = (float)this.setting.getStep();
      if (var10 > 0.0F) {
         var9 = Math.round(var9 / var10) * var10;
      }

      String var11 = this.sO0qLBM(var9);
      float var12 = 6.2F;
      float var13 = this.sliderX;
      float var14 = this.sliderWidth;
      float var15 = var13 + 2.0F * var6;
      float var16 = 7.0F * var6;
      float var17 = this.clamp(this.sliderX + this.sliderWidth * var8 - var16 / 2.0F, this.sliderX, this.sliderX + this.sliderWidth - var16);
      this.renderScrollingText(
         var1,
         "slider:value",
         var11,
         var15,
         var3 + 5.0F * var6,
         var12,
         this.color(255, 255, 255, 245, var7),
         var13,
         var3 + 3.0F * var6,
         var14,
         9.0F * var6,
         this.sliderX,
         var3,
         this.sliderWidth,
         var5
      );
      this.mmgrgpA(this.sliderX, this.sliderY - 0.5F * var6, this.sliderWidth, this.sliderHeight + 1.0F * var6, 0.5F * var6, var7);
      GuiRenderUtil.rect(this.sliderX, this.sliderY, this.sliderWidth * var8, this.sliderHeight, 0.5F * var6, this.color(255, 255, 255, 230, var7));
      GuiRenderUtil.rect(var17, this.sliderY - 2.0F * var6, var16, var16, 2.5F * var6, this.color(215, 215, 215, 245, var7));
      float var18 = 9.0F;
      this.renderGuiIcon("H", var2 + 3.5F * var6, var3 + 6.5F * var6, var18, var6);
      this.renderOptionLabel(var1, "slider", var2 + 15.5F * var6, var3 + 6.0F * var6, 7.2F, this.sliderX - 5.0F * var6, var3, var5);
   }

   public void mmgrgpA(float var1, float var2, float var3, float var4, float var5, float var6) {
      GuiRenderUtil.blur(var1, var2, var3, var4, var5, 1.0F, 1.0F, this.color(255, 255, 255, 255, var6));
      GuiRenderUtil.rect(
         var1,
         var2,
         var3,
         var4,
         var5,
         this.color(75, 75, 75, 140, var6),
         this.color(75, 75, 75, 136, var6),
         this.color(75, 75, 75, 132, var6),
         this.color(75, 75, 75, 140, var6)
      );
      GuiRenderUtil.glass(
         var1,
         var2,
         var3,
         var4,
         var5,
         this.color(255, 255, 255, 62, var6),
         0.64F * var6,
         42.0F,
         this.color(255, 255, 255, 126, var6),
         0.16F * var6,
         true,
         0.22F,
         0.003F,
         1.0F,
         0.0F
      );
   }

   public float TimYRn() {
      return this.max == this.min ? 0.0F : this.clamp((this.value - this.min) / (this.max - this.min), 0.0F, 1.0F);
   }

   @Override
   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (!this.dragging) {
         return false;
      }

      this.N3F0UfhVUfV(var1.x());
      return true;
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      } else if (this.hovered(
         var1.x(),
         var1.y(),
         this.sliderX - 3.0F * this.scale,
         this.sliderY - 6.0F * this.scale,
         this.sliderWidth + 6.0F * this.scale,
         15.0F * this.scale
      )) {
         this.dragging = true;
         this.N3F0UfhVUfV(var1.x());
         return true;
      } else {
         return false;
      }
   }
}
