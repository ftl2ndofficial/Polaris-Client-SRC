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
@Ml5nP
@nGBvL
public class mwgAAL7zQJEk extends yGYph7xcAVxJhv {
   @Override
   public double calculation(double var1) {
      double var3 = var1 / this.ms;
      double var5 = 1.70158;
      double var7 = var5 * 1.525;
      return var3 < 0.5
         ? Math.pow(2.0 * var3, 2.0) * ((var7 + 1.0) * 2.0 * var3 - var7) / 2.0
         : (Math.pow(2.0 * var3 - 2.0, 2.0) * ((var7 + 1.0) * (var3 * 2.0 - 2.0) + var7) + 2.0) / 2.0;
   }
}
