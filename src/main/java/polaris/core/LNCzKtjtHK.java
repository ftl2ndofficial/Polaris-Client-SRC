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
@Ml5nP
@SRt3sbY
@esYAbDw
public final class LNCzKtjtHK {
   public static final float SINE_HALF_AMPLITUDE = 0.5F;
   public static final double SMOOTH_RANDOM_TIME_SCALE_MS = 1000.0;
   public static final float SINE_OFFSET = 0.5F;

   public LNCzKtjtHK() {
   }

   public static float JuWMff30qW(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static float smoothRandom(float var0, float var1, float var2) {
      double var3 = (double)System.currentTimeMillis() * var2 / 1000.0;
      float var5 = (float)(Math.sin(var3) * 0.5 + 0.5);
      return JuWMff30qW(var0, var1, var5);
   }
}
