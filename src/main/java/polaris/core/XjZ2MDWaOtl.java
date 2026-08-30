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

@Ml5nP
public class XjZ2MDWaOtl {
   public long startTime;

   public XjZ2MDWaOtl() {
      this.reset();
   }

   public boolean every(double var1) {
      boolean var3 = this.finished(var1);
      if (var3) {
         this.reset();
      }

      return var3;
   }

   public XjZ2MDWaOtl setMs(long var1) {
      this.startTime = System.currentTimeMillis() - var1;
      return this;
   }

   public void reset() {
      this.startTime = System.currentTimeMillis();
   }

   public boolean finished(double var1) {
      return System.currentTimeMillis() - var1 >= this.startTime;
   }

   public long elapsedTime() {
      return System.currentTimeMillis() - this.startTime;
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }
}
