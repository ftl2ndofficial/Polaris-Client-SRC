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
public final class rHQhuV2fKy {
   public float target;
   public float value;
   public boolean initialized;
   public L5kqOPwP6h easing;
   public long startNanos;
   public long durationMillis = 180L;
   public float lastFrom;

   public rHQhuV2fKy(float var1) {
      this.easing = L5kqOPwP6h.EASE_OUT_QUAD;
      this.value = var1;
      this.target = var1;
      this.lastFrom = var1;
      this.initialized = false;
   }

   public rHQhuV2fKy easing(L5kqOPwP6h var1) {
      this.easing = var1 == null ? L5kqOPwP6h.EASE_OUT_QUAD : var1;
      return this;
   }

   public rHQhuV2fKy durationMillis(long var1) {
      this.durationMillis = Math.max(1L, var1);
      return this;
   }

   public void setValue(float var1) {
      this.value = var1;
      this.target = var1;
      this.lastFrom = var1;
      this.initialized = true;
   }

   public float getTarget() {
      return this.target;
   }

   public float getValue() {
      if (!this.initialized) {
         return this.value;
      }

      long var1 = (System.nanoTime() - this.startNanos) / 1000000L;
      float var3 = Math.min(1.0F, (float)var1 / (float)this.durationMillis);
      float var4 = this.easing.ease(var3);
      this.value = this.lastFrom + (this.target - this.lastFrom) * var4;
      if (var3 >= 1.0F) {
         this.value = this.target;
      }

      return this.value;
   }

   public boolean isFinished() {
      long var1 = (System.nanoTime() - this.startNanos) / 1000000L;
      return var1 >= this.durationMillis;
   }

   public void toward(float var1) {
      if (!this.initialized) {
         this.value = var1;
         this.target = var1;
         this.lastFrom = var1;
         this.initialized = true;
      } else if (var1 != this.target) {
         this.lastFrom = this.getValue();
         this.target = var1;
         this.startNanos = System.nanoTime();
      }
   }
}
