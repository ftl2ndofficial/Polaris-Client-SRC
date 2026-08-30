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


import lombok.Generated;

@VaQXV
@Ml5nP
@dtp3NYrM8Z
public class UbDqncCL27f {
   public double value;
   public boolean forwards = true;
   public long startTime;
   public kqZz9e3RuIeU easing;
   public final long duration;

   public UbDqncCL27f(long var1, kqZz9e3RuIeU var3) {
      this.value = 0.0;
      this.easing = cQDjeuhcFUqS.EXPO_OUT;
      this.duration = var1;
      this.startTime = System.currentTimeMillis();
      this.easing = var3;
   }

   public UbDqncCL27f(long var1) {
      this.value = 0.0;
      this.easing = cQDjeuhcFUqS.EXPO_OUT;
      this.duration = var1;
      this.startTime = System.currentTimeMillis();
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }

   @Generated
   public kqZz9e3RuIeU getEasing() {
      return this.easing;
   }

   @Generated
   public double getValue() {
      return this.value;
   }

   public void switchDirection(boolean var1) {
      if (this.forwards != var1) {
         long var2 = System.currentTimeMillis() - this.startTime;
         long var4 = this.duration - Math.min(var2, this.duration);
         this.startTime = System.currentTimeMillis() - var4;
         this.forwards = var1;
      }
   }

   public void setDirection(boolean var1) {
      this.forwards = var1;
   }

   @Generated
   public long getDuration() {
      return this.duration;
   }

   public boolean isFullyHidden() {
      return this.isDone() && !this.forwards;
   }

   @Generated
   public boolean isForwards() {
      return this.forwards;
   }

   public boolean isFullyVisible() {
      return this.isDone() && this.forwards;
   }

   public boolean isDone() {
      return System.currentTimeMillis() - this.startTime >= this.duration;
   }

   public void reset() {
      this.startTime = System.currentTimeMillis();
      this.value = this.forwards ? 0.0 : 1.0;
   }

   public float get() {
      long var1 = System.currentTimeMillis() - this.startTime;
      double var3 = Math.min((double)var1 / this.duration, 1.0);
      double var5 = this.easing.ease(var3);
      if (this.forwards) {
         this.value = var5;
      } else {
         this.value = 1.0 - var5;
      }

      return (float)Math.max(0.0, Math.min(1.0, this.value));
   }
}
