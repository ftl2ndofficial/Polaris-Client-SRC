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


@SRt3sbY
@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public class SeeInvisibleModule extends Module {
   private final StringSetting alpha = this.register(
      new StringSetting("Alpha", "Invisible entity alpha.", 0.5, 0.1, 1.0, 0.05)
   );
   public static SeeInvisibleModule instance;

   public SeeInvisibleModule() {
      super(
         "See Invisible",
         "Allows invisible entities to be rendered.",
         Category.VISUAL
      );
      instance = this;
   }

   public static float getAlpha() {
      return instance == null ? 0.5F : instance.alpha.getFloat();
   }

   public static boolean shouldRenderInvisible() {
      return instance != null && instance.isEnabled();
   }
}
