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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

@VaQXV
@esYAbDw
public class RHIT19a1xBYS {
   public LivingEntity target;
   public Vec3d origin;
   public float alpha;
   public float partialTicks;
   public long frameTimeMs;
   public int primaryColor;
   public int secondaryColor;
   public float hurtProgress;
   public float chainImpactProgress;

   public RHIT19a1xBYS(LivingEntity target, Vec3d origin, float alpha, float partialTicks, long frameTimeMs, int primaryColor, int secondaryColor, float hurtProgress, float chainImpactProgress) {
      this.target = target;
      this.origin = origin;
      this.alpha = alpha;
      this.partialTicks = partialTicks;
      this.frameTimeMs = frameTimeMs;
      this.primaryColor = primaryColor;
      this.secondaryColor = secondaryColor;
      this.hurtProgress = hurtProgress;
      this.chainImpactProgress = chainImpactProgress;
   }
   public RHIT19a1xBYS() {}

   public LivingEntity target() { return this.target; }
   public Vec3d origin() { return this.origin; }
   public float alpha() { return this.alpha; }
   public float partialTicks() { return this.partialTicks; }
   public long frameTimeMs() { return this.frameTimeMs; }
   public int primaryColor() { return this.primaryColor; }
   public int secondaryColor() { return this.secondaryColor; }
   public float hurtProgress() { return this.hurtProgress; }
   public float chainImpactProgress() { return this.chainImpactProgress; }

}
