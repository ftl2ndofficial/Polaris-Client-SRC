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


@dtp3NYrM8Z
@VaQXV
@esYAbDw
@Ml5nP
public class RtAiHrTVeVCqxOnv {
   public float x1;
   public float y1;
   public float x2;
   public float y2;

   public RtAiHrTVeVCqxOnv(float x1, float y1, float x2, float y2) {
      this.x1 = x1;
      this.y1 = y1;
      this.x2 = x2;
      this.y2 = y2;
   }
   public RtAiHrTVeVCqxOnv() {}

   public float x1() { return this.x1; }
   public float y1() { return this.y1; }
   public float x2() { return this.x2; }
   public float y2() { return this.y2; }

   public static float lFgQPwHT(float var0, float var1, float var2) {
      return 3.0F * ((1.0F - var0) * (1.0F - 3.0F * var0) * var1 + (2.0F * var0 - 3.0F * var0 * var0) * var2) + 3.0F * var0 * var0;
   }

   public float ease(float var1) {
      if (var1 <= 0.0F) {
         return 0.0F;
      }

      if (var1 >= 1.0F) {
         return 1.0F;
      }

      float var2 = auOYQR(this.x1, this.x2, var1);
      return aOI7Kbobp(var2, this.y1, this.y2);
   }

   public static RtAiHrTVeVCqxOnv of(float var0, float var1, float var2, float var3) {
      return new RtAiHrTVeVCqxOnv(var0, var1, var2, var3);
   }

   public static float aOI7Kbobp(float var0, float var1, float var2) {
      float var3 = 1.0F - var0;
      return 3.0F * var3 * var3 * var0 * var1 + 3.0F * var3 * var0 * var0 * var2 + var0 * var0 * var0;
   }

   public static float aBsRso(float var0, float var1, float var2) {
      float var3 = 1.0F - var0;
      return 3.0F * var3 * var3 * var0 * var1 + 3.0F * var3 * var0 * var0 * var2 + var0 * var0 * var0;
   }

   public static float auOYQR(float var0, float var1, float var2) {
      float var3 = var2;

      for (int var4 = 0; var4 < 8; var4++) {
         float var5 = aBsRso(var3, var0, var1);
         float var6 = lFgQPwHT(var3, var0, var1);
         if (Math.abs(var5 - var2) < 1.0E-5F || Math.abs(var6) < 1.0E-6F) {
            break;
         }

         var3 -= (var5 - var2) / var6;
         if (var3 < 0.0F) {
            var3 = 0.0F;
         }

         if (var3 > 1.0F) {
            var3 = 1.0F;
         }
      }

      return var3;
   }
}
