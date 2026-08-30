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


import net.minecraft.util.math.Vec3d;

@nGBvL
@dtp3NYrM8Z
@Ml5nP
public class MR6apJd6E99KEBt {
   public Vec3d center;
   public long startedAt;
   public float speedMultiplier;
   public float durationScale;
   public boolean menuOnly;

   public MR6apJd6E99KEBt(Vec3d center, long startedAt, float speedMultiplier, float durationScale, boolean menuOnly) {
      this.center = center;
      this.startedAt = startedAt;
      this.speedMultiplier = speedMultiplier;
      this.durationScale = durationScale;
      this.menuOnly = menuOnly;
   }
   public MR6apJd6E99KEBt() {}

   public Vec3d center() { return this.center; }
   public long startedAt() { return this.startedAt; }
   public float speedMultiplier() { return this.speedMultiplier; }
   public float durationScale() { return this.durationScale; }
   public boolean menuOnly() { return this.menuOnly; }

   public MR6apJd6E99KEBt(Vec3d var1, long var2, float var4) {
      this(var1, var2, var4, 1.0F, false);
   }
}
