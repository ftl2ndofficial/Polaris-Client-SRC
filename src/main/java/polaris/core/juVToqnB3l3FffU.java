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


import net.minecraft.item.ItemStack;

@esYAbDw
@dtp3NYrM8Z
@nGBvL
public class juVToqnB3l3FffU {
   public ItemStack stack;
   public float x;
   public float y;
   public float size;
   public cpvUlEyKyAsTTX options;
   public int seed;

   public juVToqnB3l3FffU(ItemStack stack, float x, float y, float size, cpvUlEyKyAsTTX options, int seed) {
      this.stack = stack;
      this.x = x;
      this.y = y;
      this.size = size;
      this.options = options;
      this.seed = seed;
   }
   public juVToqnB3l3FffU() {}

   public ItemStack stack() { return this.stack; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public cpvUlEyKyAsTTX options() { return this.options; }
   public int seed() { return this.seed; }

   

   public juVToqnB3l3FffU(ItemStack var1, float var2, float var3, float var4) {
      this(var1, var2, var3, var4, cpvUlEyKyAsTTX.defaults(), 0);
   }

   public boolean visible() {
      return !this.stack.isEmpty() && this.size > 0.0F && this.options.alpha() > 0.0F && this.options.color() >>> 24 != 0;
   }
}
