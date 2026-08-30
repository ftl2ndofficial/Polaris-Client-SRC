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


@Ml5nP
@esYAbDw
public enum efjk7hFQtRN {
   HEARTBEAT(0.92F, 0.72F, 1.32F, 5.0F) {
      @Override
      public float compute(float var1) {
         float var2 = eSfVGWguqfKpHuu9.impulse(eSfVGWguqfKpHuu9.triangle(var1 * 1.0F), 0.34F) * 0.62F;
         float var3 = eSfVGWguqfKpHuu9.impulse(eSfVGWguqfKpHuu9.triangle(var1 * 1.0F + 0.22F), 0.52F) * 0.38F;
         return eSfVGWguqfKpHuu9.saturate(var2 + var3);
      }
   },
   ELASTIC_POP(0.72F, 0.58F, 1.38F, 9.0F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.elastic(var1);
      }
   },
   SPRING(0.7F, 0.58F, 1.36F, 11.0F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.dampedSpring(var1, 2.45F, 5.4F);
      }
   },
   JELLY(0.62F, 0.72F, 1.34F, 6.0F) {
      @Override
      public float compute(float var1) {
         float var2 = eSfVGWguqfKpHuu9.elasticInOut(var1);
         float var3 = (float)Math.sin(var1 * (float) (Math.PI * 2) * 3.0F) * (1.0F - var1) * 0.18F;
         return var2 + var3;
      }
   },
   BACK_PUNCH(0.76F, 0.62F, 1.3F, 7.0F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.backOut(var1);
      }
   },
   BOUNCE_DROP(0.82F, 0.66F, 1.24F, 8.0F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.bounceOut(var1);
      }
   },
   POP_CORNER(0.88F, 0.56F, 1.4F, 8.5F) {
      @Override
      public float compute(float var1) {
         float var2 = eSfVGWguqfKpHuu9.circOut(eSfVGWguqfKpHuu9.triangle(var1));
         float var3 = eSfVGWguqfKpHuu9.bounceInOut(var1) * 0.28F;
         return var2 + var3;
      }
   },
   SNAP(1.05F, 0.5F, 1.28F, 7.5F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.expoInOut(eSfVGWguqfKpHuu9.triangle(var1));
      }
   },
   FLOAT_BOUNCE(0.55F, 0.78F, 1.18F, 12.0F) {
      @Override
      public float compute(float var1) {
         return eSfVGWguqfKpHuu9.smoother(eSfVGWguqfKpHuu9.sin01(var1 * (float) (Math.PI * 2)));
      }
   },
   RUBBER(0.68F, 0.64F, 1.42F, 10.0F) {
      @Override
      public float compute(float var1) {
         float var2 = eSfVGWguqfKpHuu9.triangle(var1);
         return eSfVGWguqfKpHuu9.backInOut(var2);
      }
   };

   public final float speed;
   public final float minScale;
   public final float offset;
   public final float maxScale;

   efjk7hFQtRN(float var3, float var4, float var5, float var6) {
      this.speed = var3;
      this.minScale = var4;
      this.maxScale = var5;
      this.offset = var6;
   }

   public abstract float compute(float var1);

   public float offset(long var1, int var3, int var4) {
      return this.wave(var1, var3, var4) * this.offset;
   }

   public float GpmZtqQ(long var1, int var3, int var4) {
      int var5 = Math.max(1, var4);
      float var6 = (float)var1 / 1000.0F * this.speed;
      float var7 = (float)var3 / var5;
      return this.compute(eSfVGWguqfKpHuu9.cycle(var6 + var7));
   }

   public float wave(long var1, int var3, int var4) {
      int var5 = Math.max(1, var4);
      float var6 = (float)var1 / 1000.0F * this.speed;
      float var7 = (float)var3 / var5;
      return eSfVGWguqfKpHuu9.triangle(var6 + var7) * 2.0F - 1.0F;
   }

   public float value(long var1, int var3, int var4) {
      return eSfVGWguqfKpHuu9.saturate(this.GpmZtqQ(var1, var3, var4));
   }

   public float scale(long var1, int var3, int var4) {
      float var5 = this.GpmZtqQ(var1, var3, var4);
      return this.minScale + (this.maxScale - this.minScale) * var5;
   }
}
