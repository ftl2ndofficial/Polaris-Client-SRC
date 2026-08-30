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


import java.util.function.BooleanSupplier;

@Ml5nP
public final class GAGCaXH4b2X implements Comparable<GAGCaXH4b2X> {
   public int delay;
   public ilADLTSleq action;
   public int priority;
   public BooleanSupplier condition;

   public GAGCaXH4b2X(int var1, ilADLTSleq var2, BooleanSupplier var3, int var4) {
      this.delay = var1;
      this.action = var2;
      this.condition = var3;
      this.priority = var4;
   }

   public BooleanSupplier condition() {
      return this.condition;
   }

   public int delay() {
      return this.delay;
   }

   public ilADLTSleq action() {
      return this.action;
   }

   public int compareTo(GAGCaXH4b2X var1) {
      return Integer.compare(var1.priority(), this.priority());
   }

   public int priority() {
      return this.priority;
   }
}
