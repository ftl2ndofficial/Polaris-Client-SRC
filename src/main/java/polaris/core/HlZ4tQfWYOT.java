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

@Ml5nP
public final class HlZ4tQfWYOT extends r7DHQIEpDxNakpKZ {
   public static final long HOVER_DELAY_NANOS = 350000000L;
   public float alpha;
   public static final float LOOP_GAP_DESIGN_PX = 28.0F;
   public static final float SPEED_DESIGN_PX = 28.0F;
   public final Supplier<String> textSupplier;
   public long hoverStartNanos;
   public boolean hoveredLastFrame;
   public FontFamily font;
   public static final int FADE_STEPS = 6;
   public float mouseX;
   public static final float SCROLL_FADE_DESIGN_PX = 12.0F;
   public float textSize = 12.0F;
   public float mouseY;
   public static final float STATIC_FADE_DESIGN_PX = 24.0F;
   public int color;
   public CZRuTBcxjY0Dfg align;

   public HlZ4tQfWYOT(Supplier<String> var1) {
      this.font = FontFamily.SF_PRO_MEDIUM;
      this.align = CZRuTBcxjY0Dfg.LEFT;
      this.color = ColorUtil.WHITE;
      this.alpha = 1.0F;
      this.textSupplier = var1;
   }

   public void hw9imjd5Pzd() {
      this.hoveredLastFrame = false;
      this.hoverStartNanos = 0L;
   }

   public void xxfIKF(String var1, float var2, float var3, float var4, boolean var5) {
      float var6 = Math.min(var5 ? 12.0F : 24.0F, this.width() / 3.0F);
      float var7 = var5 ? var6 : 0.0F;
      float var8 = var6;
      this.lzjOYEmZDU2x(var1, var2, var3, this.x + var7, this.x + this.width() - var8, this.alpha, var4, var5);
      if (var5) {
         for (int var9 = 0; var9 < 6; var9++) {
            float var10 = this.x + var7 * var9 / 6.0F;
            float var11 = this.x + var7 * (var9 + 1) / 6.0F;
            this.lzjOYEmZDU2x(var1, var2, var3, var10, var11, this.alpha * (var9 + 0.5F) / 6.0F, var4, true);
         }
      }

      for (int var12 = 0; var12 < 6; var12++) {
         float var13 = this.x + this.width() - var8 + var8 * var12 / 6.0F;
         float var14 = this.x + this.width() - var8 + var8 * (var12 + 1) / 6.0F;
         this.lzjOYEmZDU2x(var1, var2, var3, var13, var14, this.alpha * (1.0F - (var12 + 0.5F) / 6.0F), var4, var5);
      }
   }

   public HlZ4tQfWYOT style(float var1, FontFamily var2, int var3, float var4) {
      this.textSize = var1;
      this.font = var2;
      this.color = var3;
      this.alpha = var4;
      return this;
   }

   public void render(float var1, float var2) {
      this.mouseX = var1;
      this.mouseY = var2;
      String var3 = this.textSupplier.get();
      if (var3 != null && !var3.isEmpty() && !(this.width() <= 0.5F)) {
         float var4 = GuiRenderUtil.textWidth(this.font, var3, this.px(this.textSize)) / Math.max(0.001F, this.px(1.0F));
         float var5 = this.centeredTextY(this.y + this.height() / 2.0F, this.textSize);
         if (var4 <= this.width()) {
            this.hw9imjd5Pzd();

            float var14 = switch (this.align) {
               case CENTER -> this.x + (this.width() - var4) / 2.0F;
               case LEFT -> this.x + this.width() - var4;
               default -> this.x;
            };
            this.AX0DPYxSR(var3, var14, var5, this.alpha);
         } else {
            boolean var6 = this.contains(var1, var2);
            long var7 = System.nanoTime();
            if (var6 && !this.hoveredLastFrame) {
               this.hoverStartNanos = var7;
            } else if (!var6) {
               this.hoverStartNanos = 0L;
            }

            this.hoveredLastFrame = var6;
            long var9 = var6 ? var7 - this.hoverStartNanos - 350000000L : -1L;
            if (var9 <= 0L) {
               this.xxfIKF(var3, this.x, var5, var4, false);
            } else {
               float var11 = 28.0F;
               float var12 = var4 + var11;
               float var13 = (float)(var9 / 1.0E9 * 28.0 % var12);
               this.xxfIKF(var3, this.x - var13, var5, var4, true);
            }
         }
      } else {
         this.hw9imjd5Pzd();
      }
   }

   public HlZ4tQfWYOT align(CZRuTBcxjY0Dfg var1) {
      this.align = var1 == null ? CZRuTBcxjY0Dfg.LEFT : var1;
      return this;
   }

   public void lzjOYEmZDU2x(String var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      float var9 = var5 - var4;
      if (!(var9 <= 0.0F) && !(var6 <= 0.001F)) {
         GuiRenderUtil.pushScissor(null, this.sx(var4), this.sy(this.y), this.px(var9), this.px(this.height()));
         this.AX0DPYxSR(var1, var2, var3, var6);
         if (var8) {
            this.AX0DPYxSR(var1, var2 + var7 + 28.0F, var3, var6);
         }

         GuiRenderUtil.popScissor(null);
      }
   }

   public void AX0DPYxSR(String var1, float var2, float var3, float var4) {
      GuiRenderUtil.text(this.font, var1, this.sx(var2), this.sy(var3), this.px(this.textSize), ColorUtil.multAlpha(this.color, var4));
   }

   public HlZ4tQfWYOT place(r7DHQIEpDxNakpKZ var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.attach(var1, var2, var3, var4, var5);
      this.mouseX = var6;
      this.mouseY = var7;
      return this;
   }
}
