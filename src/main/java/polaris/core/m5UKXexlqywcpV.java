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


import java.util.List;

@nGBvL
@SRt3sbY
@dtp3NYrM8Z
@esYAbDw
public final class m5UKXexlqywcpV {
   public boolean add(String var1) {
      String var2 = XLOymh3OITXWHWZBBe.normalizeName(var1);
      if (!var2.isEmpty() && !XLOymh3OITXWHWZBBe.isFriend(var2)) {
         XLOymh3OITXWHWZBBe.addFriendAndSave(var2);
         return true;
      } else {
         return false;
      }
   }

   public List<String> list() {
      return List.copyOf(XLOymh3OITXWHWZBBe.getFriendNames());
   }

   public boolean delete(String var1) {
      if (!XLOymh3OITXWHWZBBe.isFriend(var1)) {
         return false;
      }

      XLOymh3OITXWHWZBBe.removeFriendAndSave(var1);
      return true;
   }
}
