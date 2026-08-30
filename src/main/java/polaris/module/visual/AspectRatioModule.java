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
@esYAbDw
@VaQXV
public class AspectRatioModule extends Module {
   public static AspectRatioModule instance;
   private final StringSetting ratio = this.register(
      new StringSetting("Ratio", "Screen aspect ratio.", 1.5, 1.0, 2.0, 0.01)
   );

   public AspectRatioModule() {
      super(
         "Aspect Ratio",
         "Changes the world projection aspect ratio.",
         Category.VISUAL
      );
      instance = this;
   }

   public static float resolveRatio(float var0, float var1) {
      AspectRatioModule var2 = instance;
      return var2 != null && var2.isEnabled() && !(var1 <= 0.0F) ? var1 * var2.ratio.getFloat() : var0;
   }
}
