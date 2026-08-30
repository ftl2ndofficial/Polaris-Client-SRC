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
@esYAbDw
@VaQXV
@dtp3NYrM8Z
public enum JxCyruNnVHR {
   ABOVE_HEAD(1),
   RIGHT_ARM(3),
   LEFT_ARM(4),
   LEFT_LEG(6),
   HEAD(0),
   RIGHT_LEG(5),
   FREE(7),
   BODY(2);

   public final int id;

   JxCyruNnVHR(int var3) {
      this.id = var3;
   }

   public static JxCyruNnVHR getById(int var0) {
      return switch (var0) {
         case 1 -> BODY;
         case 2 -> HEAD;
         case 3 -> ABOVE_HEAD;
         case 4 -> RIGHT_ARM;
         case 5 -> LEFT_ARM;
         case 6 -> RIGHT_LEG;
         case 7 -> LEFT_LEG;
         default -> HEAD;
      };
   }

   public int getId() {
      return this.id;
   }
}
