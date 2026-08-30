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


import java.util.function.BooleanSupplier;

@Ml5nP
@SRt3sbY
@VaQXV
public final class dIG1YuuDeak1jT extends r7DHQIEpDxNakpKZ {
   public final Runnable toggleAction;
   public float alpha;
   public final BooleanSupplier enabledSupplier;
   public static final float BOX_RADIUS = 3.5F;
   public SZfjzdrDeTfpfA style;
   public int offColor;
   public static final float KEYBOARD_ICON_SIZE = 14.5F;
   public final rHQhuV2fKy animation = new rHQhuV2fKy(0.0F).durationMillis(220L).easing(L5kqOPwP6h.EASE_OUT_QUAD);
   public int onColor;
   public static final float BOX = 14.5F;
   public final rHQhuV2fKy hoverAnimation = new rHQhuV2fKy(0.0F).durationMillis(180L).easing(L5kqOPwP6h.EASE_OUT_QUAD);
   public static final long ANIMATION_MS = 220L;
   public static final String KEYBOARD_ICON = "m";
   public static final float KEYBOARD_ICON_GAP = 6.0F;

   public dIG1YuuDeak1jT(BooleanSupplier var1, Runnable var2, SZfjzdrDeTfpfA var3, int var4, int var5) {
      this.style = SZfjzdrDeTfpfA.SWITCH;
      this.alpha = 1.0F;
      this.enabledSupplier = var1;
      this.toggleAction = var2;
      this.style = var3;
      this.offColor = var4;
      this.onColor = var5;
   }

   public void KKoi7EBc(float var1, float var2, int var3) {
      float var4 = this.width();
      float var5 = this.height();
      float var6 = this.px(var5 * 0.5F);
      int var7 = ColorUtil.rgba(255, 255, 255, Math.round(var3 * (0.1F + 0.05F * var2)));
      int var8 = ColorUtil.withAlpha(this.onColor, Math.round(var3 * 0.9F));
      GuiRenderUtil.rect(this.sx(this.x), this.sy(this.y), this.px(var4), this.px(var5), var6, ColorUtil.lerpColor(var7, var8, var1));
      if (var1 < 0.95F) {
         int var9 = ColorUtil.rgba(255, 255, 255, Math.round(var3 * (0.13F + 0.05F * var2)));
         int var10 = ColorUtil.withAlpha(this.onColor, Math.round(var3 * 0.7F));
         GuiRenderUtil.outline(
            this.sx(this.x), this.sy(this.y), this.px(var4), this.px(var5), var6, Math.max(0.5F, this.px(0.8F)), ColorUtil.lerpColor(var9, var10, var1)
         );
      }

      float var16 = 2.5F;
      float var17 = var5 - var16 * 2.0F;
      float var11 = Math.max(0.0F, var4 - var16 * 2.0F - var17);
      float var12 = this.x + var16 + var11 * var1;
      float var13 = this.y + var16;
      GuiRenderUtil.rect(
         this.sx(var12 + 0.5F),
         this.sy(var13 + 0.8F),
         this.px(var17),
         this.px(var17),
         this.px(var17 * 0.5F),
         ColorUtil.rgba(0, 0, 0, Math.round(var3 * 0.18F))
      );
      int var14 = ColorUtil.rgba(175, 178, 188, var3);
      int var15 = ColorUtil.rgba(255, 255, 255, var3);
      GuiRenderUtil.rect(this.sx(var12), this.sy(var13), this.px(var17), this.px(var17), this.px(var17 * 0.5F), ColorUtil.lerpColor(var14, var15, var1));
   }

   public void render(float var1, float var2) {
      this.animation.toward(this.enabledSupplier.getAsBoolean() ? 1.0F : 0.0F);
      float var3 = this.animation.getValue();
      boolean var4 = this.contains(var1, var2);
      this.hoverAnimation.toward(var4 ? 1.0F : 0.0F);
      float var5 = this.hoverAnimation.getValue();
      int var6 = Math.round(255.0F * this.alpha);
      if (var6 > 0) {
         if (this.style == SZfjzdrDeTfpfA.SWITCH) {
            this.KKoi7EBc(var3, var5, var6);
         } else {
            float var7 = 14.5F;
            float var8 = var7 * (1.0F + 0.03F * var5);
            float var9 = this.x + this.width() - var7;
            float var10 = this.y + (this.height() - var8) / 2.0F;
            float var11 = 14.5F;
            float var12 = 6.0F;
            if (this.width() >= var7 + var12 + var11) {
               float var13 = var9 - var12 - var11;
               float var14 = this.centeredTextY(this.y + this.height() / 2.0F, var11);
               int var15 = ColorUtil.withAlpha(-7696744, var6);
               if (var4) {
                  var15 = ColorUtil.lerpColor(var15, ColorUtil.withAlpha(this.onColor, 255), var5 * 0.55F);
               }

               GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "m", this.sx(var13), this.sy(var14), this.px(var11), var15);
            }

            int var17 = ColorUtil.rgba(255, 255, 255, Math.round(var6 * (0.1F + 0.05F * var5)));
            int var18 = ColorUtil.withAlpha(this.onColor, Math.round(var6 * 0.95F));
            float var19 = this.px(3.5F);
            GuiRenderUtil.rect(this.sx(var9), this.sy(var10), this.px(var8), this.px(var8), var19, ColorUtil.lerpColor(var17, var18, var3));
            if (var3 < 0.95F) {
               GuiRenderUtil.outline(
                  this.sx(var9),
                  this.sy(var10),
                  this.px(var8),
                  this.px(var8),
                  var19,
                  Math.max(0.5F, this.px(0.7F)),
                  ColorUtil.rgba(255, 255, 255, Math.round(var6 * (0.16F + 0.08F * var5) * (1.0F - var3)))
               );
            }

            if (var3 > 0.05F) {
               float var16 = var8 * 0.12F;
               this.ZSNJrOmhHKKO(
                  var9 + var16, var10 + var16, var8 - var16 * 2.0F, var8 - var16 * 2.0F, ColorUtil.rgba(255, 255, 255, Math.round(var6 * var3))
               );
            }
         }
      }
   }

   public void ZSNJrOmhHKKO(float var1, float var2, float var3, float var4, int var5) {
      float var6 = Math.min(var3, var4);
      if (!(var6 < 4.0F)) {
         float var7 = var1 + var3 * 0.22F;
         float var8 = var2 + var4 * 0.52F;
         float var9 = var1 + var3 * 0.42F;
         float var10 = var2 + var4 * 0.7F;
         float var11 = var1 + var3 * 0.78F;
         float var12 = var2 + var4 * 0.3F;
         float var13 = Math.max(this.px(1.35F), this.px(var6 * 0.16F));
         this.OlSaBS3qPtH(var7, var8, var9, var10, var13, var5);
         this.OlSaBS3qPtH(var9, var10, var11, var12, var13, var5);
      }
   }

   public void OlSaBS3qPtH(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 - var1;
      float var8 = var4 - var2;
      float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
      if (!(var9 < 0.01F)) {
         int var10 = Math.max(4, Math.min(6, Math.round(var9 * 1.2F)));
         float var11 = var5 * 0.5F;

         for (int var12 = 0; var12 <= var10; var12++) {
            float var13 = (float)var12 / var10;
            float var14 = this.sx(var1 + var7 * var13);
            float var15 = this.sy(var2 + var8 * var13);
            GuiRenderUtil.rect(var14 - var11, var15 - var11, var5, var5, var11, var6);
         }
      }
   }

   public boolean handleClick(float var1, float var2) {
      if (!this.contains(var1, var2)) {
         return false;
      }

      this.toggleAction.run();
      if (odZeQeeuYS5s.sound()) {
         vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.BUTTON_CLICK, 0.6F, 1.0F);
      }

      return true;
   }

   public dIG1YuuDeak1jT style(SZfjzdrDeTfpfA var1, int var2, int var3) {
      this.style = var1;
      this.offColor = var2;
      this.onColor = var3;
      return this;
   }

   public dIG1YuuDeak1jT alpha(float var1) {
      this.alpha = var1;
      return this;
   }

   public dIG1YuuDeak1jT circle() {
      this.style = SZfjzdrDeTfpfA.CIRCLE;
      return this;
   }

   public dIG1YuuDeak1jT place(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5) {
      this.attach(var1, var2, var3, var4, var5);
      return this;
   }
}
