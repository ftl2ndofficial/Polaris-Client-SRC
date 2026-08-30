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


import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
@VaQXV
public class jkX7GcnSnljdkmH4 extends wTtMjzFDowzSrcf {
   public float controlX;
   public float controlY;
   public final String[] values;
   public boolean open;
   public float controlHeight;
   public final zxqxHGXdTV openAnimation = new zxqxHGXdTV();
   public float controlWidth;
   public final BooleanSetting setting;

   public jkX7GcnSnljdkmH4(BooleanSetting var1) {
      super(var1.getName());
      this.setting = var1;
      this.values = var1.getModes().toArray(String[]::new);
      this.openAnimation.set(0.0);
   }

   public void bTEANLIc(boolean var1) {
      if (this.open != var1) {
         this.open = var1;
         this.openAnimation.run(var1 ? 1.0 : 0.0, 0.16, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
      }
   }

   public String oEzvOPTbcMUx() {
      int var1 = this.setting.selectedCount();
      return var1 == 1 ? "1 selected" : var1 + " selected";
   }

   @Override
   public void closePopup() {
      if (this.open) {
         this.bTEANLIc(false);
      }
   }

   public boolean LoEYBON() {
      return this.open || this.openAnimation.get() > 0.01F || this.openAnimation.isAlive();
   }

   @Override
   public boolean hasOpenPopup() {
      return this.LoEYBON();
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.controlWidth = 58.0F * var6;
      this.controlHeight = 13.0F * var6;
      this.controlX = var2 + var4 - this.controlWidth - 5.0F * var6;
      this.controlY = var3 + 5.5F * var6;
      this.renderGlassControl(this.controlX, this.controlY, this.controlWidth, this.controlHeight, 3.5F * var6, var7);
      this.renderScrollingText(
         var1,
         "multi:value",
         this.oEzvOPTbcMUx(),
         this.controlX + 4.0F * var6,
         this.controlY + 2.5F * var6,
         6.5F,
         this.color(255, 255, 255, 245, var7),
         this.controlX + 4.0F * var6,
         this.controlY,
         this.controlWidth - 8.0F * var6,
         this.controlHeight,
         this.controlX,
         this.controlY,
         this.controlWidth,
         this.controlHeight
      );
      float var8 = 9.0F;
      this.renderGuiIcon("I", var2 + 3.0F * var6, this.controlY + 2.5F * var6, var8, var6);
      this.renderOptionLabel(var1, "multi", var2 + 15.5F * var6, this.controlY + 2.0F * var6, 7.2F, this.controlX - 4.0F * var6, var3, var5);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      }

      double var3 = var1.x();
      double var5 = var1.y();
      if (this.LoEYBON()) {
         float var7 = 15.0F * this.scale;
         float var8 = this.controlY + this.controlHeight + 2.0F * this.scale;
         if (this.hovered(var3, var5, this.controlX, var8, this.controlWidth, this.values.length * var7)) {
            int var9 = Math.max(0, Math.min(this.values.length - 1, (int)((var5 - var8) / var7)));
            this.setting.setSelected(this.values[var9], !this.setting.isSelected(this.values[var9]));
            return true;
         }
      }

      if (this.hovered(var3, var5, this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
         this.bTEANLIc(!this.open);
         return true;
      }

      if (this.open) {
         this.bTEANLIc(false);
      }

      return false;
   }

   @Override
   public boolean wantsMousePriority(Click var1) {
      if (!this.LoEYBON()) {
         return false;
      }

      float var2 = 15.0F * this.scale;
      float var3 = this.controlY + this.controlHeight + 2.0F * this.scale;
      return this.hovered(var1.x(), var1.y(), this.controlX, var3, this.controlWidth, this.values.length * var2);
   }

   @Override
   public void renderOverlay(DrawContext var1) {
      this.openAnimation.update();
      float var2 = this.openAnimation.get();
      if (!(var2 <= 0.01F)) {
         float var3 = 15.0F * this.scale;
         float var4 = this.controlY + this.controlHeight + 2.0F * this.scale;
         float var5 = this.values.length * var3;
         float var6 = this.alpha * var2;
         float var7 = 5.0F * this.scale;
         GuiRenderUtil.blur(this.controlX, var4, this.controlWidth, var5, var7, 1.0F, 1.0F, this.color(255, 255, 255, 255, var6));
         GuiRenderUtil.glass(
            this.controlX,
            var4,
            this.controlWidth,
            var5,
            var7,
            this.color(255, 255, 255, 68, var6),
            0.58F * var6,
            42.0F,
            this.color(255, 255, 255, 142, var6),
            0.12F * var6,
            true,
            0.22F,
            0.003F,
            1.0F,
            0.0F
         );
         GuiRenderUtil.rect(
            this.controlX,
            var4,
            this.controlWidth,
            var5,
            var7,
            this.color(45, 45, 45, 72, var6),
            this.color(18, 18, 18, 28, var6),
            this.color(45, 45, 45, 72, var6),
            this.color(18, 18, 18, 28, var6)
         );
         GuiRenderUtil.glassOutline(
            this.controlX,
            var4,
            this.controlWidth,
            var5,
            var7,
            0.9F * this.scale,
            this.color(255, 255, 255, 160, var6),
            1.0F,
            35.0F,
            this.color(168, 168, 174, 118, var6),
            0.42F * var6,
            false,
            0.45F,
            0.0015F,
            1.0F,
            0.0F
         );
         GuiRenderUtil.pushScissor(var1, this.controlX, var4, this.controlWidth, var5);

         for (int var8 = 0; var8 < this.values.length; var8++) {
            float var9 = var4 + var8 * var3;
            boolean var10 = this.setting.isSelected(this.values[var8]);
            this.renderScrollingText(
               var1,
               "multi:popup:" + var8,
               this.values[var8],
               this.controlX + 5.0F * this.scale,
               var9 + 4.0F * this.scale,
               6.4F,
               var10 ? this.color(255, 255, 255, 255, var6) : this.color(205, 205, 210, 205, var6),
               this.controlX + 5.0F * this.scale,
               var9,
               this.controlWidth - 10.0F * this.scale,
               var3,
               this.controlX,
               var9,
               this.controlWidth,
               var3
            );
         }

         GuiRenderUtil.popScissor(var1);
      }
   }
}
