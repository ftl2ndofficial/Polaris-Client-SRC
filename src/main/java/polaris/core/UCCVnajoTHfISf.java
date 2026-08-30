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
@VaQXV
public final class UCCVnajoTHfISf {
   public final String[] options;
   public final LFHfC39YBcRzKtFNJB get;
   public final AukJVzmHeQugc0We8 bounds;
   public final S7jgiwBY2dSbYDCKq set;

   public UCCVnajoTHfISf(AukJVzmHeQugc0We8 var1, String[] var2, LFHfC39YBcRzKtFNJB var3, S7jgiwBY2dSbYDCKq var4) {
      this.bounds = var1;
      this.options = var2;
      this.get = var3;
      this.set = var4;
   }

   public void next() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.options.length; var2++) {
         if (this.options[var2].equals(this.get.get())) {
            var1 = var2;
            break;
         }
      }

      this.set.set(this.options[(var1 + 1) % this.options.length]);
   }
}
