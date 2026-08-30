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
public final class yoWci4chSkrUFYggVQ {
   public yoWci4chSkrUFYggVQ() {
   }

   public static float sineInOut(float var0) {
      return -((float)(Math.cos(Math.PI * Math.clamp(var0, 0.0F, 1.0F)) - 1.0)) / 2.0F;
   }

   public static float quartInOut(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 < 0.5F ? 8.0F * var1 * var1 * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 4.0) / 2.0F;
   }

   public static float backInOut(float var0) {
      float var1 = 1.70158F;
      float var2 = var1 * 1.525F;
      float var3 = Math.clamp(var0, 0.0F, 1.0F);
      if (var3 < 0.5F) {
         float var5 = 2.0F * var3;
         return var5 * var5 * ((var2 + 1.0F) * var5 - var2) / 2.0F;
      } else {
         float var4 = 2.0F * var3 - 2.0F;
         return (var4 * var4 * ((var2 + 1.0F) * var4 + var2) + 2.0F) / 2.0F;
      }
   }

   public static float quintOut(float var0) {
      float var1 = 1.0F - Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1 * var1 * var1;
   }

   public static float expoInOut(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      if (var1 <= 0.0F) {
         return 0.0F;
      } else if (var1 >= 1.0F) {
         return 1.0F;
      } else {
         return var1 < 0.5F ? (float)Math.pow(2.0, 20.0F * var1 - 10.0F) / 2.0F : (2.0F - (float)Math.pow(2.0, -20.0F * var1 + 10.0F)) / 2.0F;
      }
   }

   public static float expoIn(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 <= 0.0F ? 0.0F : (float)Math.pow(2.0, 10.0F * var1 - 10.0F);
   }

   public static float sineOut(float var0) {
      return (float)Math.sin(Math.clamp(var0, 0.0F, 1.0F) * Math.PI / 2.0);
   }
}
