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


import java.util.function.Supplier;

@nGBvL
@SRt3sbY
public final class UVidinZSMAYE7hXK extends r7DHQIEpDxNakpKZ {
   public final rHQhuV2fKy dragAnimation;
   public int trackColor;
   public Runnable releaseAction;
   public final rHQhuV2fKy hoverAnimation;
   public final ojQLFKk8huUh valueConsumer;
   public static final float TRACK_HEIGHT = 3.0F;
   public static final float KNOB_RADIUS = 5.5F;
   public final Supplier<Float> valueSupplier;
   public double anchorValue;
   public static final float KNOB_HOVER_BOOST = 1.5F;
   public static final long ANIMATION_MS = 140L;
   public final rHQhuV2fKy animation = new rHQhuV2fKy(0.0F).durationMillis(140L).easing(L5kqOPwP6h.EASE_OUT_QUAD);
   public static final float KNOB_DRAG_BOOST = 2.0F;
   public float step;
   public int knobColor;
   public boolean dragging;
   public boolean enabled;
   public float alpha;
   public int fillColor;
   public double anchorMouseX;

   public UVidinZSMAYE7hXK(Supplier<Float> var1, ojQLFKk8huUh var2, int var3, int var4, int var5) {
      this.hoverAnimation = new rHQhuV2fKy(0.0F).durationMillis(140L).easing(L5kqOPwP6h.EASE_OUT_QUAD);
      this.dragAnimation = new rHQhuV2fKy(0.0F).durationMillis(160L).easing(L5kqOPwP6h.EASE_OUT_QUAD);
      this.alpha = 1.0F;
      this.enabled = true;
      this.releaseAction = () -> {};
      this.valueSupplier = var1;
      this.valueConsumer = var2;
      this.trackColor = var3;
      this.fillColor = var4;
      this.knobColor = var5;
   }

   public UVidinZSMAYE7hXK onRelease(Runnable var1) {
      this.releaseAction = var1 == null ? () -> {} : var1;
      return this;
   }

   public boolean releasePointer() {
      if (!this.dragging) {
         return false;
      }

      this.dragging = false;
      this.releaseAction.run();
      return true;
   }

   public boolean handleScroll(float var1, float var2, double var3) {
      if (!(this.step <= 0.0F) && this.contains(var1, var2)) {
         float var5 = Math.round(tR3zAhBe(this.valueSupplier.get()) / this.step) * this.step;
         float var6 = tR3zAhBe(var5 + (var3 > 0.0 ? this.step : -this.step));
         this.valueConsumer.accept(Math.round(var6 / this.step) * this.step);
         return true;
      } else {
         return false;
      }
   }

   public UVidinZSMAYE7hXK alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public boolean isDragging() {
      return this.dragging;
   }

   public double kfCkdyv9Z(double var1) {
      return this.step <= 0.0F ? var1 : tR3zAhBe((float)((double)Math.round(var1 / this.step) * this.step));
   }

   public static float tR3zAhBe(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public void render(float var1, float var2) {
      float var3 = tR3zAhBe(this.valueSupplier.get());
      this.animation.toward(var3);
      float var4 = this.animation.getValue();
      float var5 = this.alpha * (this.enabled ? 1.0F : 0.32F);
      int var6 = Math.round(255.0F * var5);
      if (var6 > 0) {
         int var7 = this.enabled ? this.fillColor : ThemeColors.ICON_GHOST;
         int var8 = this.enabled ? this.knobColor : ThemeColors.ICON_GHOST;
         boolean var9 = this.contains(var1, var2);
         this.hoverAnimation.toward(var9 ? 1.0F : 0.0F);
         float var10 = this.hoverAnimation.getValue();
         this.dragAnimation.toward(this.dragging ? 1.0F : 0.0F);
         float var11 = this.dragAnimation.getValue();
         float var12 = 3.0F;
         float var13 = this.y + (this.height() - var12) / 2.0F;
         float var14 = this.x + 2.0F;
         float var15 = Math.max(0.0F, this.width() - 4.0F);
         float var16 = var12 * 0.5F;
         GuiRenderUtil.rect(
            this.sx(var14), this.sy(var13), this.px(var15), this.px(var12), this.px(var16), ColorUtil.rgba(255, 255, 255, Math.round(var6 * 0.12F))
         );
         double var17 = this.step > 0.0F ? Math.round(1.0F / this.step) : 0.0;
         if (var17 > 1.0 && var17 <= 6.0) {
            int var19 = ColorUtil.rgba(255, 255, 255, Math.round(var6 * 0.14F));

            for (long var20 = 1L; var20 < var17; var20++) {
               float var22 = (float)(var20 / var17);
               GuiRenderUtil.rect(this.sx(var14 + var15 * var22 - 0.5F), this.sy(var13 + 0.6F), this.px(1.0F), this.px(var12 - 1.2F), this.px(0.5F), var19);
            }
         }

         float var23 = var15 * var4;
         if (var23 > 0.5F) {
            GuiRenderUtil.rect(this.sx(var14), this.sy(var13), this.px(var23), this.px(var12), this.px(var16), ColorUtil.multAlpha(var7, var5));
         }

         float var24 = 5.5F + 1.5F * var10 + 2.0F * var11;
         float var21 = var14 + var23;
         float var25 = var13 + var12 * 0.5F;
         GuiRenderUtil.rect(
            this.sx(var21 - var24), this.sy(var25 - var24), this.px(var24 * 2.0F), this.px(var24 * 2.0F), this.px(var24), ColorUtil.multAlpha(var8, var5)
         );
      }
   }

   public double qhkGTTLAeMx() {
      return Math.max(1.0F, this.width() - 4.0F);
   }

   public UVidinZSMAYE7hXK enabled(boolean var1) {
      if (!var1 && this.dragging) {
         this.dragging = false;
         this.releaseAction.run();
      }

      this.enabled = var1;
      return this;
   }

   public UVidinZSMAYE7hXK step(float var1) {
      this.step = Math.max(0.0F, var1);
      return this;
   }

   public boolean handleClick(float var1, float var2) {
      if (this.enabled && this.contains(var1, var2)) {
         this.dragging = true;
         double var3 = this.designX(var1);
         double var5 = tR3zAhBe(this.valueSupplier.get());
         double var7 = this.WrwyBDkC() + var5 * this.qhkGTTLAeMx();
         double var9 = 8.5;
         if (Math.abs(var3 - var7) > var9) {
            this.Y1Ra6kY1(var1);
            var5 = tR3zAhBe(this.valueSupplier.get());
         }

         this.anchorValue = this.kfCkdyv9Z(var5);
         this.anchorMouseX = var3;
         return true;
      } else {
         return false;
      }
   }

   public UVidinZSMAYE7hXK place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5) {
      this.attach(var1, var2, var3, var4, var5);
      return this;
   }

   public UVidinZSMAYE7hXK style(int var1, int var2, int var3) {
      this.trackColor = var1;
      this.fillColor = var2;
      this.knobColor = var3;
      return this;
   }

   public boolean drag(float var1) {
      if (this.enabled && this.dragging) {
         double var2 = this.designX(var1);
         double var4 = tR3zAhBe((float)(this.anchorValue + (var2 - this.anchorMouseX) / this.qhkGTTLAeMx()));
         this.valueConsumer.accept((float)this.kfCkdyv9Z(var4));
         return true;
      } else {
         return false;
      }
   }

   public double WrwyBDkC() {
      return this.x + 2.0F;
   }

   public void Y1Ra6kY1(float var1) {
      double var2 = tR3zAhBe((float)((this.designX(var1) - this.WrwyBDkC()) / this.qhkGTTLAeMx()));
      this.valueConsumer.accept((float)this.kfCkdyv9Z(var2));
   }
}
