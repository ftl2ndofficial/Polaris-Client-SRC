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

@dtp3NYrM8Z
@Ml5nP
@VaQXV
public class HqaR4qpKNNz4nl extends yGYph7xcAVxJhv {
   public float easeAmount = 1.25F;

   public HqaR4qpKNNz4nl(int var1, double var2, float var4) {
      this.ms = var1;
      this.value = var2;
      this.easeAmount = var4;
   }

   public HqaR4qpKNNz4nl() {
   }

   @Override
   public double calculation(double var1) {
      double var3 = var1 / this.ms;
      float var5 = this.easeAmount + 1.0F;
      return Math.max(0.0, 1.0 + var5 * Math.pow(var3 - 1.0, 3.0) + this.easeAmount * Math.pow(var3 - 1.0, 2.0));
   }

   @Generated
   public HqaR4qpKNNz4nl setEaseAmount(float var1) {
      this.easeAmount = var1;
      return this;
   }

   @Generated
   public float getEaseAmount() {
      return this.easeAmount;
   }
}
