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


import java.util.function.Function;

@Ml5nP
@SRt3sbY
@VaQXV
@dtp3NYrM8Z
@nGBvL
public final class jodMFxaV2CR {
   public long startTime;
   public boolean immediate;
   public long duration;
   public boolean forward = true;
   public Function<Float, Float> easing;
   public static final long DEFAULT_DURATION_MS = 300L;
   public boolean started;

   public jodMFxaV2CR() {
      this(300L);
   }

   public jodMFxaV2CR(long var1) {
      this.immediate = false;
      this.started = false;
      this.duration = var1;
      this.easing = var0 -> var0;
      this.forward = false;
   }

   public boolean isFinished() {
      return this.immediate ? true : !this.started || System.currentTimeMillis() - this.startTime >= this.duration;
   }

   public float JUR5SuV2l(float var1) {
      return this.easing.apply(var1);
   }

   public float getProgress() {
      if (this.immediate) {
         return this.forward ? 1.0F : 0.0F;
      } else if (!this.started) {
         return this.forward ? 1.0F : 0.0F;
      } else {
         long var1 = System.currentTimeMillis() - this.startTime;
         if (var1 >= this.duration) {
            return this.forward ? 1.0F : 0.0F;
         } else {
            float var3 = Math.max(0.0F, Math.min(1.0F, (float)var1 / (float)this.duration));
            if (var3 >= 1.0F) {
               return this.forward ? 1.0F : 0.0F;
            } else {
               return this.forward ? this.easing.apply(var3) : 1.0F - this.easing.apply(var3);
            }
         }
      }
   }

   public void show() {
      if (!this.forward) {
         float var1 = this.getProgress();
         this.forward = true;
         this.immediate = false;
         this.startTime = System.currentTimeMillis() - (long)(var1 * (float)this.duration);
         this.started = true;
      }
   }

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setEasing(Object var1) {
   }

   public void hide() {
      if (this.forward) {
         float var1 = this.getProgress();
         this.forward = false;
         this.immediate = false;
         this.startTime = System.currentTimeMillis() - (long)((1.0F - var1) * (float)this.duration);
         this.started = true;
      }
   }

   public void setImmediate(boolean var1) {
      this.immediate = true;
      this.forward = var1;
      this.started = true;
      this.startTime = System.currentTimeMillis() - this.duration;
   }
}
