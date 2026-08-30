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

@esYAbDw
@SRt3sbY
@Ml5nP
@VaQXV
public class yGYph7xcAVxJhv implements WcQj96fP47MaAI {
   public int ms;
   public double value;
   public lRPvEPWyeCfKmH direction;
   public final hc6KBzkReyufHMJV counter = new hc6KBzkReyufHMJV();

   public yGYph7xcAVxJhv() {
      this.direction = lRPvEPWyeCfKmH.FORWARDS;
   }

   @Generated
   public yGYph7xcAVxJhv setValue(double var1) {
      this.value = var1;
      return this;
   }

   public boolean isFinished(lRPvEPWyeCfKmH var1) {
      return this.direction == var1 && this.isDone();
   }

   @Generated
   public yGYph7xcAVxJhv setMs(int var1) {
      this.ms = var1;
      return this;
   }

   public double endValue() {
      return this.isDone() ? this.value : this.calculation(this.counter.getTime()) * this.value;
   }

   public lRPvEPWyeCfKmH getDirection() {
      return this.direction;
   }

   public void tSWPXLTSTnQ() {
      this.counter.setTime(System.currentTimeMillis() - (this.ms - Math.min(this.ms, this.counter.getTime())));
   }

   public void update() {
   }

   public Double getOutput() {
      double var1 = (1.0 - this.calculation(this.counter.getTime())) * this.value;
      return this.direction == lRPvEPWyeCfKmH.FORWARDS ? this.endValue() : (this.isDone() ? 0.0 : var1);
   }

   public boolean isDone() {
      return this.counter.isReached(this.ms);
   }

   public void setDirection(lRPvEPWyeCfKmH var1) {
      if (this.direction != var1) {
         this.direction = var1;
         this.tSWPXLTSTnQ();
      }
   }

   public boolean isDirection(lRPvEPWyeCfKmH var1) {
      return this.direction == var1;
   }

   public void reset() {
      this.counter.resetCounter();
   }
}
