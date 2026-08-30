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


import java.util.function.UnaryOperator;

@dtp3NYrM8Z
public enum L5kqOPwP6h {
   EASE_OUT_BACK(var0 -> {
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      return 1.0F + var2 * (float)Math.pow(var0 - 1.0F, 3.0) + var1 * (float)Math.pow(var0 - 1.0F, 2.0);
   }),
   EASE_IN_OUT_CUBIC(var0 -> var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow(-2.0F * var0 + 2.0F, 3.0) / 2.0F),
   EASE_OUT_CUBIC(var0 -> 1.0F - (float)Math.pow(1.0F - var0, 3.0)),
   LINEAR(var0 -> var0),
   EASE_OUT_QUAD(var0 -> 1.0F - (1.0F - var0) * (1.0F - var0)),
   EASE_IN_QUAD(var0 -> var0 * var0);

   public final UnaryOperator<Float> function;

   L5kqOPwP6h(UnaryOperator<Float> var3) {
      this.function = var3;
   }

   public float ease(float var1) {
      return this.function.apply(Math.max(0.0F, Math.min(1.0F, var1)));
   }
}
