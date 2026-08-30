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


@Ml5nP
@VaQXV
@dtp3NYrM8Z
public class zxqxHGXdTV {
   public double value;
   public GAzBBUJNUBSqjv0jJ easing = iWqUxwe7xRJ2JQOd.EXPO_OUT;
   public long start;
   public double fromValue;
   public double toValue;
   public double duration;
   public double prevValue;
   public boolean finished = false;

   public float get() {
      return (float)this.value;
   }

   public boolean isFinished() {
      return this.calculatePart() >= 1.0;
   }

   public boolean isAlive() {
      return !this.isFinished();
   }

   public long getStart() {
      return this.start;
   }

   public zxqxHGXdTV run(double var1, double var3, GAzBBUJNUBSqjv0jJ var5) {
      return this.run(var1, var3, var5, false);
   }

   public double getToValue() {
      return this.toValue;
   }

   public double getValue() {
      return this.value;
   }

   public double getFromValue() {
      return this.fromValue;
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

   public double interpolate(double var1, double var3, double var5) {
      return var1 + (var3 - var1) * var5;
   }

   public double getPrevValue() {
      return this.prevValue;
   }

   public boolean check(boolean var1, double var2) {
      return var1 && this.isAlive() && (var2 == this.fromValue || var2 == this.toValue || var2 == this.value);
   }

   public zxqxHGXdTV run(double var1, double var3, GAzBBUJNUBSqjv0jJ var5, boolean var6) {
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

   public zxqxHGXdTV run(double var1, double var3) {
      return this.run(var1, var3, iWqUxwe7xRJ2JQOd.EXPO_OUT, false);
   }

   public zxqxHGXdTV run(double var1, double var3, boolean var5) {
      return this.run(var1, var3, iWqUxwe7xRJ2JQOd.EXPO_OUT, var5);
   }

   public double calculatePart() {
      return this.duration <= 0.0 ? 1.0 : (System.currentTimeMillis() - this.start) / this.duration;
   }

   public GAzBBUJNUBSqjv0jJ getEasing() {
      return this.easing;
   }

   public float getPrev() {
      return (float)this.prevValue;
   }

   public void set(double var1) {
      this.run(var1, 1.0E-4);
      this.update();
      this.value = var1;
   }

   public double getDuration() {
      return this.duration;
   }

   public boolean isFinishedFlag() {
      return this.finished;
   }
}
