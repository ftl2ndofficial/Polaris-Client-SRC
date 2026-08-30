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
@nGBvL
@Ml5nP
@VaQXV
@dtp3NYrM8Z
public final class gvpVe0cXMtAd7 {
   public long last;
   public float value;

   public gvpVe0cXMtAd7() {
   }

   public float update(long var1, boolean var3) {
      long var4 = System.currentTimeMillis();
      if (this.last == 0L) {
         this.last = var4;
      }

      float var6 = (float)(var4 - this.last) / 1000.0F;
      this.last = var4;
      if (var6 > 0.1F) {
         var6 = 0.1F;
      }

      float var7 = var1 <= 0L ? 1000.0F : 1000.0F / (float)var1;
      this.value += (var3 ? -var6 : var6) * var7;
      if (this.value < 0.0F) {
         this.value = 0.0F;
      } else if (this.value > 1.0F) {
         this.value = 1.0F;
      }

      return this.value;
   }

   public float value() {
      return this.value;
   }

   public void reset(float var1) {
      this.value = var1;
      this.last = 0L;
   }
}
