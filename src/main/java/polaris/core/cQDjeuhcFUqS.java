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


import lombok.Generated;

@esYAbDw
@SRt3sbY
@nGBvL
public final class cQDjeuhcFUqS {
   public static final kqZz9e3RuIeU SINE_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return Math.sin(var1 * Math.PI / 2.0);
      }
   };
   public static final kqZz9e3RuIeU BACK_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         double var3 = 1.70158;
         double var5 = var3 + 1.0;
         return 1.0 + var5 * Math.pow(var1 - 1.0, 3.0) + var3 * Math.pow(var1 - 1.0, 2.0);
      }
   };
   public static final kqZz9e3RuIeU EXPO_IN_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         if (var1 != 0.0 && var1 != 1.0) {
            return var1 < 0.5 ? Math.pow(2.0, 20.0 * var1 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var1 + 10.0)) / 2.0;
         } else {
            return var1;
         }
      }
   };
   public static final kqZz9e3RuIeU QUAD_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 2.0);
      }
   };
   public static final kqZz9e3RuIeU CUBIC_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 3.0);
      }
   };
   public static final kqZz9e3RuIeU LINEAR = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return var1;
      }
   };
   public static final kqZz9e3RuIeU EXPO_OUT = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return var1 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var1);
      }
   };
   public static final kqZz9e3RuIeU EXPO_IN = new kqZz9e3RuIeU() {
      @Override
      public double ease(double var1) {
         return var1 == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * var1 - 10.0);
      }
   };

   @Generated
   public cQDjeuhcFUqS() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
