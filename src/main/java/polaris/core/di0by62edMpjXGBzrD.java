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

@dtp3NYrM8Z
@esYAbDw
@SRt3sbY
public class di0by62edMpjXGBzrD {
   public double prevValue;
   public double toValue;
   public kqZz9e3RuIeU easing = cQDjeuhcFUqS.EXPO_OUT;
   public double value;
   public boolean finished = false;
   public double duration;
   public double fromValue;
   public long start;

   public double calculatePart() {
      return this.duration <= 0.0 ? 1.0 : (System.currentTimeMillis() - this.start) / this.duration;
   }

   @Generated
   public double getValue() {
      return this.value;
   }

   public boolean check(boolean var1, double var2) {
      return var1 && this.isAlive() && (var2 == this.fromValue || var2 == this.toValue || var2 == this.value);
   }

   public void set(double var1) {
      this.run(var1, 1.0E-4);
      this.update();
      this.value = var1;
   }

   @Generated
   public double getFromValue() {
      return this.fromValue;
   }

   public double interpolate(double var1, double var3, double var5) {
      return var1 + (var3 - var1) * var5;
   }

   public di0by62edMpjXGBzrD run(double var1, double var3) {
      return this.run(var1, var3, cQDjeuhcFUqS.EXPO_OUT, false);
   }

   @Generated
   public double getToValue() {
      return this.toValue;
   }

   public float get() {
      return (float)this.value;
   }

   public boolean update() {
      this.prevValue = this.value;
      boolean var1 = this.isAlive();
      if (System.currentTimeMillis() - this.start > this.duration / 1.5) {
         this.finished = this.fromValue == this.toValue;
      }

      if (var1) {
         double var2 = Math.min(1.0, Math.max(0.0, this.calculatePart()));
         this.value = this.interpolate(this.fromValue, this.toValue, this.easing.ease(var2));
      } else {
         this.start = 0L;
         this.value = this.toValue;
      }

      return var1;
   }

   @Generated
   public double getDuration() {
      return this.duration;
   }

   public float getPrev() {
      return (float)this.prevValue;
   }

   public boolean isFinished() {
      return this.calculatePart() >= 1.0;
   }

   public boolean isAlive() {
      return !this.isFinished();
   }

   @Generated
   public void setValue(double var1) {
      this.value = var1;
   }

   @Generated
   public long getStart() {
      return this.start;
   }

   public di0by62edMpjXGBzrD run(double var1, double var3, kqZz9e3RuIeU var5, boolean var6) {
      if (this.check(var6, var1)) {
         return this;
      }

      this.easing = var5;
      this.start = System.currentTimeMillis();
      this.duration = var3 * 1000.0;
      this.fromValue = this.value;
      this.toValue = var1;
      this.finished = this.fromValue == this.toValue;
      return this;
   }

   @Generated
   public kqZz9e3RuIeU getEasing() {
      return this.easing;
   }

   @Generated
   public double getPrevValue() {
      return this.prevValue;
   }

   public di0by62edMpjXGBzrD run(double var1, double var3, kqZz9e3RuIeU var5) {
      return this.run(var1, var3, var5, false);
   }

   public di0by62edMpjXGBzrD run(double var1, double var3, boolean var5) {
      return this.run(var1, var3, cQDjeuhcFUqS.EXPO_OUT, var5);
   }
}
