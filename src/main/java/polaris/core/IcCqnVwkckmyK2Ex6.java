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

@SRt3sbY
@dtp3NYrM8Z
public class IcCqnVwkckmyK2Ex6 {
   public final hc6KBzkReyufHMJV counter = new hc6KBzkReyufHMJV();
   public double value;
   public int ms = 250;
   public lRPvEPWyeCfKmH direction;

   public IcCqnVwkckmyK2Ex6() {
      this.value = 1.0;
      this.direction = lRPvEPWyeCfKmH.FORWARDS;
   }

   public boolean isFinished(lRPvEPWyeCfKmH var1) {
      return this.direction == var1 && this.isDone();
   }

   @Generated
   public IcCqnVwkckmyK2Ex6 setValue(double var1) {
      this.value = var1;
      return this;
   }

   public double uRJYQwg(double var1) {
      return 1.0 - Math.pow(1.0 - var1, 4.0);
   }

   @Generated
   public IcCqnVwkckmyK2Ex6 setMs(int var1) {
      this.ms = var1;
      return this;
   }

   public IcCqnVwkckmyK2Ex6 reset() {
      this.counter.resetCounter();
      return this;
   }

   public Double getOutput() {
      double var1 = Math.min(1.0, (double)this.counter.getTime() / this.ms);
      double var3 = this.uRJYQwg(var1);
      return this.direction == lRPvEPWyeCfKmH.FORWARDS ? var3 * this.value : (1.0 - var3) * this.value;
   }

   public lRPvEPWyeCfKmH getDirection() {
      return this.direction;
   }

   public IcCqnVwkckmyK2Ex6 setDirection(lRPvEPWyeCfKmH var1) {
      if (this.direction != var1) {
         this.direction = var1;
      }

      return this;
   }

   public boolean isDone() {
      return this.counter.isReached(this.ms);
   }
}
