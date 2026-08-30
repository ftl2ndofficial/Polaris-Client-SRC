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
@Ml5nP
@VaQXV
@SRt3sbY
public class CIuNkE2UvyGuQpdqlQ {
   public float minX;
   public float maxY;
   public float scale;
   public float offsetX;
   public float offsetY;

   public CIuNkE2UvyGuQpdqlQ(float minX, float maxY, float scale, float offsetX, float offsetY) {
      this.minX = minX;
      this.maxY = maxY;
      this.scale = scale;
      this.offsetX = offsetX;
      this.offsetY = offsetY;
   }
   public CIuNkE2UvyGuQpdqlQ() {}

   public float minX() { return this.minX; }
   public float maxY() { return this.maxY; }
   public float scale() { return this.scale; }
   public float offsetX() { return this.offsetX; }
   public float offsetY() { return this.offsetY; }

   public static CIuNkE2UvyGuQpdqlQ tAbrMBm(RE9rcb2JsUBSM6k var0) {
      if (!var0.Rh2V1eO()) {
         return new CIuNkE2UvyGuQpdqlQ(0.0F, 1.0F, 1.0F, 0.0F, 0.0F);
      } else {
         float var1 = Math.max(1.0E-4F, var0.maxX - var0.minX);
         float var2 = Math.max(1.0E-4F, var0.maxY - var0.minY);
         float var3 = Math.max(var1, var2);
         if (var0.SDiEnDCE()) {
            float var5 = Math.min(1.0F / var3, 1.08F);
            return new CIuNkE2UvyGuQpdqlQ((var0.minX + var0.maxX) * 0.5F, (var0.minY + var0.maxY) * 0.5F, var5, 0.5F, 0.5F);
         } else {
            float var4 = 1.0F / var3;
            return new CIuNkE2UvyGuQpdqlQ(var0.minX, var0.maxY, var4, (1.0F - var1 * var4) * 0.5F, (1.0F - var2 * var4) * 0.5F);
         }
      }
   }

   public float bpNSo7AUakD(float var1) {
      return this.offsetX + (var1 - this.minX) * this.scale;
   }

   public float ZQcmFcXduMs(float var1) {
      return this.offsetY + (this.maxY - var1) * this.scale;
   }
}
