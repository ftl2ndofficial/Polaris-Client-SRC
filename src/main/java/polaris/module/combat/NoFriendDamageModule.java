package polaris.module.combat;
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
@esYAbDw
@dtp3NYrM8Z
@nGBvL
public class NoFriendDamageModule extends Module {
   public NoFriendDamageModule() {
      super(
         "No Friend Damage",
         "Blocks attacks on friends.",
         Category.COMBAT
      );
   }

   @F2Bz9ynN4nZas
   public void ZV2rNhXoHI(SJDHb5de9hLKM var1) {
      if (XLOymh3OITXWHWZBBe.isFriend(var1.getEntity())) {
         var1.cancel();
      }
   }
}
