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
@esYAbDw
@VaQXV
public final class pC1LttxlWygQ05e9jv {
   public int queuedHits;
   public final HoHb6zipGTKw attackWatch = new HoHb6zipGTKw();
   public static final pC1LttxlWygQ05e9jv INSTANCE = new pC1LttxlWygQ05e9jv();
   public long cdMinecraftMs = 83L;

   public pC1LttxlWygQ05e9jv() {
   }

   public synchronized void hitContentQueue() {
      if (this.queuedHits < 256) {
         this.queuedHits++;
      }
   }

   public synchronized void hitContentClear() {
      this.queuedHits = 0;
      this.attackWatch.reset();
   }

   public synchronized void updateLastAttackTime() {
      this.attackWatch.reset();
   }

   public synchronized int getQueuedHits() {
      return this.queuedHits;
   }

   public static pC1LttxlWygQ05e9jv getInstance() {
      return INSTANCE;
   }

   public synchronized void setCdMinecraft(long var1) {
      this.cdMinecraftMs = Math.max(1L, var1);
   }

   public synchronized boolean isMinecraftCooldownPassed() {
      return this.attackWatch.finished(this.cdMinecraftMs);
   }
}
