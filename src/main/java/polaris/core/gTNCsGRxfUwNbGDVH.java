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

@VaQXV
@nGBvL
@dtp3NYrM8Z
@Ml5nP
@SRt3sbY
public final class gTNCsGRxfUwNbGDVH implements Comparable<gTNCsGRxfUwNbGDVH> {
   public int priority;
   public ilADLTSleq action;
   public int ticks;
   public BooleanSupplier condition;

   public gTNCsGRxfUwNbGDVH(int var1, ilADLTSleq var2, BooleanSupplier var3, int var4) {
      this.ticks = var1;
      this.action = var2;
      this.condition = var3;
      this.priority = var4;
   }

   public int compareTo(gTNCsGRxfUwNbGDVH var1) {
      return Integer.compare(var1.priority(), this.priority());
   }

   public int ticks() {
      return this.ticks;
   }

   public int priority() {
      return this.priority;
   }

   public BooleanSupplier condition() {
      return this.condition;
   }

   public ilADLTSleq action() {
      return this.action;
   }

   public void decrementTicks() {
      this.ticks--;
   }
}
