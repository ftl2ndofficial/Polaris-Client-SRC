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


import net.minecraft.util.math.MathHelper;

@nGBvL
@VaQXV
public final class wyIFiDuO4oree {
   public wyIFiDuO4oree() {
   }

   public static float easeOutCubic(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   public static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var0 + var2, var1) : Math.max(var0 - var2, var1);
   }
}
