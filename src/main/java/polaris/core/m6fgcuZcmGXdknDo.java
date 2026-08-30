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
import net.minecraft.client.util.math.MatrixStack;

@nGBvL
@dtp3NYrM8Z
@SRt3sbY
@VaQXV
@esYAbDw
public final class m6fgcuZcmGXdknDo extends gFrlt9SkbfghUUHL {
   public final MatrixStack matrices;
   public final float swingProgress;
   public final Hand hand;

   public m6fgcuZcmGXdknDo(MatrixStack var1, Hand var2, float var3) {
      this.matrices = var1;
      this.hand = var2;
      this.swingProgress = var3;
   }

   public float getSwingProgress() {
      return this.swingProgress;
   }

   public Hand getHand() {
      return this.hand;
   }

   public MatrixStack getMatrices() {
      return this.matrices;
   }
}
