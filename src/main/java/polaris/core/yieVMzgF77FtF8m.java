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


@VaQXV
public final class yieVMzgF77FtF8m {
   public long lastUpdateNanos;
   public double current;
   public double target;

   public double getCurrent() {
      return this.current;
   }

   public void setTarget(double var1) {
      this.target = Math.max(0.0, var1);
      this.current = this.target;
   }

   public void scroll(double var1, int var3) {
      this.target -= var1 * 54.0;
      this.target = Math.max(0.0, Math.min(var3, this.target));
      this.lastUpdateNanos = System.nanoTime();
   }

   public float update(int var1) {
      if (this.lastUpdateNanos == 0L) {
         this.lastUpdateNanos = System.nanoTime();
         return (float)this.current;
      }

      long var2 = System.nanoTime() - this.lastUpdateNanos;
      this.lastUpdateNanos = System.nanoTime();
      double var4 = var2 / 1.0E9;
      double var6 = 1.0 - Math.exp(-var4 * 15.0);
      this.current = this.current + (this.target - this.current) * var6;
      if (Math.abs(this.target - this.current) < 0.05) {
         this.current = this.target;
      }

      return (float)this.current;
   }

   public void setMax(int var1) {
      this.target = Math.max(0.0, Math.min(var1, this.target));
   }

   public double getTarget() {
      return this.target;
   }

   public void reset() {
      this.target = 0.0;
      this.current = 0.0;
   }
}
