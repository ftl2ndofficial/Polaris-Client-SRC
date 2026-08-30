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


@dtp3NYrM8Z
public final class HPkqEGBOZT {
   public float from;
   public long startNanos;
   public long durationMillis;
   public boolean reversed;
   public L5kqOPwP6h easing;
   public float to;

   public HPkqEGBOZT(float var1, float var2, long var3, L5kqOPwP6h var5) {
      this.from = var1;
      this.to = var2;
      this.durationMillis = Math.max(1L, var3);
      this.easing = var5 == null ? L5kqOPwP6h.EASE_OUT_QUAD : var5;
      this.startNanos = System.nanoTime();
   }

   public HPkqEGBOZT() {
      this(0.0F, 0.0F, 1L, L5kqOPwP6h.EASE_OUT_QUAD);
   }

   public float getValue() {
      long var1 = (System.nanoTime() - this.startNanos) / 1000000L;
      float var3 = Math.min(1.0F, (float)var1 / (float)this.durationMillis);
      if (this.reversed) {
         var3 = 1.0F - var3;
      }

      return KLtLhMlF(this.easing.ease(var3), this.from, this.to);
   }

   public void animate(float var1, float var2, long var3, L5kqOPwP6h var5) {
      this.startNanos = System.nanoTime();
      this.from = var1;
      this.to = var2;
      this.durationMillis = Math.max(1L, var3);
      this.easing = var5 == null ? L5kqOPwP6h.EASE_OUT_QUAD : var5;
      this.reversed = false;
   }

   public static float KLtLhMlF(float var0, float var1, float var2) {
      return var1 + (var2 - var1) * var0;
   }

   public long getDurationMillis() {
      return this.durationMillis;
   }

   public float getProgress() {
      long var1 = (System.nanoTime() - this.startNanos) / 1000000L;
      float var3 = Math.min(1.0F, (float)var1 / (float)this.durationMillis);
      if (this.reversed) {
         var3 = 1.0F - var3;
      }

      return var3;
   }

   public float getFrom() {
      return this.from;
   }

   public boolean isReversed() {
      return this.reversed;
   }

   public void setReversed(boolean var1) {
      this.reversed = var1;
      this.startNanos = System.nanoTime();
   }

   public float getTo() {
      return this.to;
   }

   public boolean isFinished() {
      return this.getProgress() >= 1.0F;
   }
}
