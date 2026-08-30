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


import net.minecraft.util.Hand;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
public final class mJBrQ2OXWWz extends gFrlt9SkbfghUUHL {
   public final ItemStack stack;
   public final MatrixStack matrices;
   public final Hand hand;
   public float scale = 1.0F;

   public mJBrQ2OXWWz(MatrixStack var1, ItemStack var2, Hand var3) {
      this.matrices = var1;
      this.stack = var2;
      this.hand = var3;
   }

   public Hand getHand() {
      return this.hand;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public MatrixStack getMatrices() {
      return this.matrices;
   }

   public ItemStack getStack() {
      return this.stack;
   }

   public float getScale() {
      return this.scale;
   }
}
