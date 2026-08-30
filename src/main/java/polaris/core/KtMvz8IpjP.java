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


@SRt3sbY
@VaQXV
public final class KtMvz8IpjP {
   public float origin;
   public float target;
   public int durationMs;
   public float current = 0.0F;
   public long startMs;

   public KtMvz8IpjP() {
      this.target = 0.0F;
      this.origin = 0.0F;
      this.startMs = 0L;
      this.durationMs = 1;
   }

   public float get() {
      long var1 = System.currentTimeMillis() - this.startMs;
      if (var1 >= this.durationMs) {
         this.current = this.target;
         return this.current;
      } else {
         float var3 = (float)var1 / this.durationMs;
         var3 = var3 * var3 * (3.0F - 2.0F * var3);
         this.current = this.origin + (this.target - this.origin) * var3;
         return this.current;
      }
   }

   public float animate(float var1, int var2) {
      if (var1 == this.target) {
         return this.get();
      }

      this.origin = this.get();
      this.target = var1;
      this.durationMs = Math.max(1, var2);
      this.startMs = System.currentTimeMillis();
      return this.get();
   }

   public boolean finished() {
      return System.currentTimeMillis() - this.startMs >= this.durationMs;
   }
}
