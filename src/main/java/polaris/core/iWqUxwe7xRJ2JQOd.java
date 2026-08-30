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


@SRt3sbY
@Ml5nP
public final class iWqUxwe7xRJ2JQOd {
   public static final GAzBBUJNUBSqjv0jJ CUBIC_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 3.0);
      }
   };
   public static final GAzBBUJNUBSqjv0jJ EXPO_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return var1 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var1);
      }
   };
   public static final GAzBBUJNUBSqjv0jJ QUAD_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 2.0);
      }
   };
   public static final GAzBBUJNUBSqjv0jJ EXPO_IN_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         if (var1 != 0.0 && var1 != 1.0) {
            return var1 < 0.5 ? Math.pow(2.0, 20.0 * var1 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var1 + 10.0)) / 2.0;
         } else {
            return var1;
         }
      }
   };
   public static final GAzBBUJNUBSqjv0jJ SINE_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return Math.sin(var1 * Math.PI / 2.0);
      }
   };
   public static final GAzBBUJNUBSqjv0jJ LINEAR = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return var1;
      }
   };
   public static final GAzBBUJNUBSqjv0jJ BACK_OUT = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         double var3 = 1.70158;
         double var5 = var3 + 1.0;
         return 1.0 + var5 * Math.pow(var1 - 1.0, 3.0) + var3 * Math.pow(var1 - 1.0, 2.0);
      }
   };
   public static final GAzBBUJNUBSqjv0jJ EXPO_IN = new GAzBBUJNUBSqjv0jJ() {
      @Override
      public double ease(double var1) {
         return var1 == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * var1 - 10.0);
      }
   };

   public iWqUxwe7xRJ2JQOd() {
   }
}
