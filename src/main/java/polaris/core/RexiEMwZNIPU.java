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


@esYAbDw
@nGBvL
public final class RexiEMwZNIPU {
   public static final int MAX_LAYOUT_CACHE = 2048;
   public static final int ATLAS_SIZE = 2048;
   public static final int ATLAS_GAP = 2;

   public RexiEMwZNIPU() {
   }

   public static int glyphPadding(int var0) {
      return Math.max(4, var0 + 2);
   }

   public static int oversampleFor(float var0) {
      if (var0 <= 10.0F) {
         return 6;
      } else if (var0 <= 14.0F) {
         return 5;
      } else if (var0 <= 28.0F) {
         return 4;
      } else {
         return var0 <= 64.0F ? 3 : 2;
      }
   }

   public static float coverageWeight(float var0) {
      if (var0 <= 8.0F) {
         return 0.32F;
      } else if (var0 <= 10.0F) {
         return 0.22F;
      } else if (var0 <= 12.0F) {
         return 0.14F;
      } else {
         return var0 <= 14.0F ? 0.08F : 0.0F;
      }
   }

   public static float snapOrigin(float var0) {
      float var1 = kGFfU7tSDUVk.designGuiScale();
      return Math.round(var0 * var1) / var1;
   }
}
