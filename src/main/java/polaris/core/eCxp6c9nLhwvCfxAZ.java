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


import net.minecraft.client.util.math.MatrixStack;

@SRt3sbY
public class eCxp6c9nLhwvCfxAZ implements Event {
   public MatrixStack poseStack;
   public float tickDelta;

   public eCxp6c9nLhwvCfxAZ(MatrixStack poseStack, float tickDelta) {
      this.poseStack = poseStack;
      this.tickDelta = tickDelta;
   }
   public eCxp6c9nLhwvCfxAZ() {}

   public MatrixStack poseStack() { return this.poseStack; }
   public float tickDelta() { return this.tickDelta; }

   public float getPartialTicks() {
      return this.tickDelta;
   }

   public float getTickDelta() {
      return this.tickDelta;
   }

   public MatrixStack getStack() {
      return this.poseStack;
   }
}
