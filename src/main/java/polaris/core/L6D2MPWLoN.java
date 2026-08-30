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


@nGBvL
@Ml5nP
@VaQXV
@SRt3sbY
public class L6D2MPWLoN {
   public float progress = 0.0F;
   public boolean active;
   public boolean completed;
   public final float duration;
   public long startTime;

   public L6D2MPWLoN(float var1) {
      this.duration = var1 * 1000.0F;
      this.completed = false;
      this.active = false;
      this.startTime = 0L;
   }

   public void update() {
      if (this.active) {
         long var1 = System.currentTimeMillis() - this.startTime;
         this.progress = Math.min((float)var1 / this.duration, 1.0F);
         if (this.progress >= 1.0F) {
            this.progress = 1.0F;
            this.completed = true;
            this.active = false;
         }
      }
   }

   public float getProgress() {
      return this.progress;
   }

   public boolean isCompleted() {
      return this.completed;
   }

   public void start() {
      if (!this.active && !this.completed) {
         this.progress = 0.0F;
         this.completed = false;
         this.active = true;
         this.startTime = System.currentTimeMillis();
      }
   }

   public boolean isActive() {
      return this.active;
   }

   public void reset() {
      this.progress = 0.0F;
      this.completed = false;
      this.active = false;
      this.startTime = 0L;
   }

   public boolean isFinished() {
      return this.completed && !this.active;
   }
}
