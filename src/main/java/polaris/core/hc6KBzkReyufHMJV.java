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


import java.time.Instant;
import lombok.Generated;

@SRt3sbY
@VaQXV
public class hc6KBzkReyufHMJV {
   public long lastMS = System.currentTimeMillis();
   public long startTime;

   public hc6KBzkReyufHMJV() {
      this.resetCounter();
   }

   public boolean isRunning() {
      return System.currentTimeMillis() - this.lastMS <= 0L;
   }

   @Generated
   public long getLastMS() {
      return this.lastMS;
   }

   public void reset() {
      this.lastMS = Instant.now().toEpochMilli();
   }

   public boolean hasTimeElapsed(long var1) {
      return System.currentTimeMillis() - this.lastMS > var1;
   }

   public long getTime() {
      return System.currentTimeMillis() - this.lastMS;
   }

   public static hc6KBzkReyufHMJV create() {
      return new hc6KBzkReyufHMJV();
   }

   public boolean hasTimeElapsed() {
      return this.lastMS < System.currentTimeMillis();
   }

   public boolean isReached(long var1) {
      return System.currentTimeMillis() - this.lastMS > var1;
   }

   public void resetCounter() {
      this.lastMS = System.currentTimeMillis();
   }

   public boolean finished(double var1) {
      return System.currentTimeMillis() - var1 >= this.startTime;
   }

   public void setTime(long var1) {
      this.lastMS = var1;
   }

   public void setLastMS(long var1) {
      this.lastMS = System.currentTimeMillis() + var1;
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }
}
