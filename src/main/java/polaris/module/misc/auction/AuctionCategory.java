package polaris.module.misc.auction;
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


@VaQXV
public enum AuctionCategory {
   FUNTIME("FunTime");

   public final String displayName;

   AuctionCategory(String var3) {
      this.displayName = var3;
   }

   public boolean isHolyWorld() {
      return false;
   }

   public boolean matchesServer(String var1) {
      return var1 == null || var1.isBlank() || !var1.equalsIgnoreCase("HolyWorld");
   }

   public String getDisplayName() {
      return this.displayName;
   }
}
