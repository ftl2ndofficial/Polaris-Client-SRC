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
@Ml5nP
public final class HoHb6zipGTKw {
   public long last = System.currentTimeMillis();

   public boolean every(double var1) {
      if (!this.finished(var1)) {
         return false;
      }

      this.reset();
      return true;
   }

   public long elapsedTime() {
      return System.currentTimeMillis() - this.last;
   }

   public boolean finished(double var1) {
      return this.elapsedTime() >= var1;
   }

   public void reset() {
      this.last = System.currentTimeMillis();
   }
}
