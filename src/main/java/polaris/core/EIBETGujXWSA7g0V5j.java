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
@VaQXV
public final class EIBETGujXWSA7g0V5j {
   public long timestamp2 = System.currentTimeMillis();
   public long timestamp;

   public void setTimestamp2(long var1) {
      this.timestamp2 = System.currentTimeMillis() + var1;
   }

   public void reset() {
      this.timestamp2 = System.currentTimeMillis();
   }

   public boolean check2(double var1) {
      return System.currentTimeMillis() - var1 >= this.timestamp;
   }

   public long elapsed() {
      return System.currentTimeMillis() - this.timestamp2;
   }

   public boolean check8(double var1) {
      return this.compute3() >= var1;
   }

   public boolean check3(double var1) {
      boolean var3 = this.check2(var1);
      if (var3) {
         this.invoke();
      }

      return var3;
   }

   public void invoke2() {
      this.timestamp2 = System.currentTimeMillis();
   }

   public long compute3() {
      return System.currentTimeMillis() - this.timestamp2;
   }

   public void setFuture(long var1) {
      this.timestamp2 = System.currentTimeMillis() + var1;
   }

   public boolean check6() {
      return this.timestamp2 < System.currentTimeMillis();
   }

   public boolean passedOrReset(long var1) {
      if (this.passed(var1)) {
         this.reset();
         return true;
      } else {
         return false;
      }
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public boolean check7(long var1, boolean var3) {
      if (System.currentTimeMillis() - this.timestamp2 > var1) {
         if (var3) {
            this.invoke();
         }

         return true;
      } else {
         return false;
      }
   }

   public long compute2() {
      return System.currentTimeMillis() - this.timestamp2;
   }

   public boolean check9(long var1) {
      return System.currentTimeMillis() - this.timestamp2 >= var1;
   }

   public long getTimestamp2() {
      return this.timestamp2;
   }

   public boolean check11(long var1) {
      return System.currentTimeMillis() - this.timestamp2 >= var1;
   }

   public boolean check(long var1) {
      return System.currentTimeMillis() - this.timestamp2 > var1;
   }

   public boolean check10(long var1) {
      if (System.currentTimeMillis() - this.timestamp2 >= var1) {
         this.invoke();
         return true;
      } else {
         return false;
      }
   }

   public void invoke() {
      this.timestamp2 = System.currentTimeMillis();
   }

   public void setTimestamp22(long var1) {
      this.timestamp2 = var1;
   }

   public void setLastMs(long var1) {
      this.timestamp2 = var1;
   }

   public long getLastMs() {
      return this.timestamp2;
   }

   public void setTimestamp(long var1) {
      this.timestamp = System.currentTimeMillis() - var1;
   }

   public boolean passed(long var1) {
      return System.currentTimeMillis() - this.timestamp2 > var1;
   }

   public boolean check5(long var1) {
      return System.currentTimeMillis() - this.timestamp2 > var1;
   }

   public boolean check4() {
      return System.currentTimeMillis() - this.timestamp2 <= 0L;
   }

   public long compute() {
      return System.currentTimeMillis() - this.timestamp;
   }

   public long compute4(int var1) {
      return System.currentTimeMillis() + var1;
   }
}
