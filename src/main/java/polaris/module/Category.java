package polaris.module;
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


@dtp3NYrM8Z
@Ml5nP
@nGBvL
@VaQXV
public enum Category {
   VISUAL("Visual", "a"),
   COMBAT("Combat", "r"),
   PLAYER("Player", "t"),
   MOVEMENT("Movement", "j"),
   MISC("Misc", "d"),
   COSMETIC("Cosmetics", "c");

   public final String icon;
   public final String displayName;

   Category(String var3, String var4) {
      this.displayName = var3;
      this.icon = var4;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String icon() {
      return this.icon;
   }
}
