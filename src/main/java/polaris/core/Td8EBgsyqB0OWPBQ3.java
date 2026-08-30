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
@SRt3sbY
public class Td8EBgsyqB0OWPBQ3 implements yXGatbZlnyRdHrGNn {
   public int currentLoop;
   public final int loopCount;

   public Td8EBgsyqB0OWPBQ3(int var1) {
      this.loopCount = var1 - 1;
   }

   @Override
   public void onLoop() {
      this.currentLoop++;
   }

   @Override
   public boolean isFinished() {
      return this.currentLoop >= this.loopCount;
   }

   @Override
   public boolean shouldLoop(int var1, int var2) {
      return var1 >= var2 && this.currentLoop < this.loopCount;
   }
}
