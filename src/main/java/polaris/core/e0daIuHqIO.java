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
@esYAbDw
@nGBvL
public final class e0daIuHqIO {
   public boolean running;
   public float to;
   public float settled;
   public long durationMs;
   public long startedAt;
   public nKFzfjpGNsi5PFMm easing = nKFzfjpGNsi5PFMm.EASE_OUT;
   public float from;

   public e0daIuHqIO(float var1) {
      this.from = var1;
      this.to = var1;
      this.settled = var1;
   }

   public boolean isFinished() {
      this.value();
      return !this.running;
   }

   public void animateTo(float var1, long var2, nKFzfjpGNsi5PFMm var4) {
      float var5 = this.value();
      this.from = var5;
      this.to = var1;
      this.settled = var5;
      this.durationMs = Math.max(0L, var2);
      this.easing = var4;
      this.startedAt = System.nanoTime();
      this.running = this.durationMs > 0L && Math.abs(var1 - var5) > 1.0E-4F;
      if (!this.running) {
         this.settled = var1;
      }
   }

   public float value() {
      if (!this.running) {
         return this.settled;
      }

      float var1 = (float)(System.nanoTime() - this.startedAt) / 1000000.0F;
      float var2 = Math.max(0.0F, Math.min(1.0F, var1 / (float)this.durationMs));
      float var3 = this.easing == nKFzfjpGNsi5PFMm.EASE_IN ? var2 * var2 : 1.0F - (1.0F - var2) * (1.0F - var2);
      this.settled = this.from + (this.to - this.from) * var3;
      if (var2 >= 1.0F) {
         this.running = false;
         this.settled = this.to;
      }

      return this.settled;
   }
}
