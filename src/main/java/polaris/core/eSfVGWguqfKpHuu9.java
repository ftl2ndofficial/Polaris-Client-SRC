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
@SRt3sbY
public final class eSfVGWguqfKpHuu9 {
   public static final float TAU = (float) (Math.PI * 2);
   public static final float PI = (float) Math.PI;

   public eSfVGWguqfKpHuu9() {
   }

   public static float backInOut(float var0) {
      var0 = saturate(var0);
      float var1 = 1.70158F;
      float var2 = var1 * 1.525F;
      return var0 < 0.5F
         ? (float)(Math.pow(2.0F * var0, 2.0) * ((var2 + 1.0F) * 2.0F * var0 - var2) / 2.0)
         : (float)((Math.pow(2.0F * var0 - 2.0F, 2.0) * ((var2 + 1.0F) * (var0 * 2.0F - 2.0F) + var2) + 2.0) / 2.0);
   }

   public static float saturate(float var0) {
      return clamp(var0, 0.0F, 1.0F);
   }

   public static float backOut(float var0) {
      var0 = saturate(var0);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      return 1.0F + var2 * (float)Math.pow(var0 - 1.0F, 3.0) + var1 * (float)Math.pow(var0 - 1.0F, 2.0);
   }

   public static float sin01(float var0) {
      return (float)(0.5 + 0.5 * Math.sin(var0));
   }

   public static float cycle(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   public static float cos01(float var0) {
      return (float)(0.5 + 0.5 * Math.cos(var0));
   }

   public static float smooth(float var0) {
      var0 = saturate(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static float triangle(float var0) {
      var0 -= (float)Math.floor(var0);
      return 1.0F - Math.abs(var0 * 2.0F - 1.0F);
   }

   public static float dampedSpring(float var0, float var1, float var2) {
      var0 = saturate(var0);
      return (float)(1.0 - Math.exp(-var2 * var0) * Math.cos(var1 * (float) (Math.PI * 2) * var0));
   }

   public static float elastic(float var0) {
      var0 = saturate(var0);
      return var0 != 0.0F && var0 != 1.0F ? (float)(Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * (float) (Math.PI * 2.0 / 3.0)) + 1.0) : var0;
   }

   public static float smoother(float var0) {
      var0 = saturate(var0);
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   public static float softStep(float var0, float var1, float var2) {
      if (var0 == var1) {
         return var2 >= var1 ? 1.0F : 0.0F;
      } else {
         return smooth((var2 - var0) / (var1 - var0));
      }
   }

   public static float expoInOut(float var0) {
      var0 = saturate(var0);
      if (var0 != 0.0F && var0 != 1.0F) {
         return var0 < 0.5F ? (float)Math.pow(2.0, 20.0 * var0 - 10.0) * 0.5F : (2.0F - (float)Math.pow(2.0, -20.0 * var0 + 10.0)) * 0.5F;
      } else {
         return var0;
      }
   }

   public static float impulse(float var0, float var1) {
      var0 = saturate(var0);
      return (float)(Math.pow(var0, Math.max(0.01F, var1)) * Math.exp(1.0F - var0));
   }

   public static float bounceInOut(float var0) {
      var0 = saturate(var0);
      return var0 < 0.5F ? (1.0F - bounceOut(1.0F - 2.0F * var0)) * 0.5F : (1.0F + bounceOut(2.0F * var0 - 1.0F)) * 0.5F;
   }

   public static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static float bounceOut(float var0) {
      var0 = saturate(var0);
      float var1 = 7.5625F;
      float var2 = 2.75F;
      if (var0 < 1.0F / var2) {
         return var1 * var0 * var0;
      } else if (var0 < 2.0F / var2) {
         var0 -= 1.5F / var2;
         return var1 * var0 * var0 + 0.75F;
      } else if (var0 < 2.5F / var2) {
         var0 -= 2.25F / var2;
         return var1 * var0 * var0 + 0.9375F;
      } else {
         var0 -= 2.625F / var2;
         return var1 * var0 * var0 + 0.984375F;
      }
   }

   public static float elasticInOut(float var0) {
      var0 = saturate(var0);
      if (var0 != 0.0F && var0 != 1.0F) {
         return var0 < 0.5F
            ? (float)(-(Math.pow(2.0, 20.0 * var0 - 10.0) * Math.sin((20.0 * var0 - 11.125) * 1.3962634404500325)) / 2.0)
            : (float)(Math.pow(2.0, -20.0 * var0 + 10.0) * Math.sin((20.0 * var0 - 11.125) * 1.3962634404500325) / 2.0 + 1.0);
      } else {
         return var0;
      }
   }

   public static float circOut(float var0) {
      var0 = saturate(var0);
      return (float)Math.sqrt(1.0 - Math.pow(var0 - 1.0F, 2.0));
   }
}
