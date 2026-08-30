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


@esYAbDw
@nGBvL
@VaQXV
public final class aRqZuJ93KGMBi52KC {
   public final RtAiHrTVeVCqxOnv easing;
   public static final RtAiHrTVeVCqxOnv LINEAR = RtAiHrTVeVCqxOnv.of(0.0F, 0.0F, 1.0F, 1.0F);
   public float targetValue;
   public static final RtAiHrTVeVCqxOnv SIZE = RtAiHrTVeVCqxOnv.of(0.27F, 1.09F, 0.49F, 1.06F);
   public boolean done = true;
   public long startTime;
   public float startValue;
   public final long durationMs;
   public float value;
   public static final RtAiHrTVeVCqxOnv FIGMA = RtAiHrTVeVCqxOnv.of(0.42F, 0.0F, 0.58F, 1.0F);
   public static final RtAiHrTVeVCqxOnv BAKEK = RtAiHrTVeVCqxOnv.of(0.45F, 1.45F, 0.49F, 1.15F);

   public aRqZuJ93KGMBi52KC(long var1, RtAiHrTVeVCqxOnv var3) {
      this(var1, 0.0F, var3);
   }

   public aRqZuJ93KGMBi52KC(long var1, float var3, RtAiHrTVeVCqxOnv var4) {
      this.durationMs = Math.max(1L, var1);
      this.easing = var4 == null ? LINEAR : var4;
      this.value = var3;
      this.startValue = var3;
      this.targetValue = var3;
      this.startTime = System.currentTimeMillis();
   }

   public float get() {
      return this.value;
   }

   public float update(boolean var1) {
      return this.update(var1 ? 1.0F : 0.0F);
   }

   public boolean isDone() {
      return this.done;
   }

   public void set(float var1) {
      this.value = this.startValue = this.targetValue = var1;
      this.done = true;
   }

   public float update(float var1) {
      long var2 = System.currentTimeMillis();
      if (var1 != this.targetValue) {
         this.startValue = this.value;
         this.targetValue = var1;
         this.startTime = var2;
         this.done = false;
      }

      long var4 = var2 - this.startTime;
      if (var4 >= this.durationMs) {
         this.value = this.targetValue;
         this.done = true;
         return this.value;
      } else {
         float var6 = (float)var4 / (float)this.durationMs;
         float var7 = this.easing.ease(var6);
         this.value = this.startValue + (this.targetValue - this.startValue) * var7;
         return this.value;
      }
   }
}
