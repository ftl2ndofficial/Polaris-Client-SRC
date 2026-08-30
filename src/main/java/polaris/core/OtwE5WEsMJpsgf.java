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
@esYAbDw
public enum OtwE5WEsMJpsgf {
   GLASS,
   BLUR;

   public String toHudMode() {
      return this == GLASS ? "Liquid Glass" : "Blur";
   }

   public static OtwE5WEsMJpsgf fromHud(String var0) {
      if (var0 == null) {
         return BLUR;
      }

      String var1 = var0.trim().toLowerCase();
      return !var1.contains("glass") && !var1.contains("стекл") ? BLUR : GLASS;
   }
}
