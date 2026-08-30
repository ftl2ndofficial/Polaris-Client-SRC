package polaris.module.visual;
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


@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
@nGBvL
public class ItemPhysicsModule extends Module {
   public static ItemPhysicsModule instance;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Physics",
         "Dropped item physics mode.",
         "Normal",
         "Normal"
      )
   );

   public ItemPhysicsModule() {
      super(
         "Item Physics",
         "Adds ground physics to dropped items.",
         Category.VISUAL
      );
      instance = this;
   }

   public static ItemPhysicsModule getInstance() {
      return instance;
   }
}
