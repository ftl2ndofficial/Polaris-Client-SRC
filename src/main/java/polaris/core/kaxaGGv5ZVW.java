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

@VaQXV
@dtp3NYrM8Z
public final class kaxaGGv5ZVW {
   public final Vec3d start;
   public final float rx;
   public final Vec3d vel;
   public final long born;
   public final long life;
   public final float ry;
   public final float rz;
   public final int color;

   public kaxaGGv5ZVW(Vec3d var1, Vec3d var2, long var3, long var5, int var7, float var8, float var9, float var10) {
      this.start = var1;
      this.vel = var2;
      this.born = var3;
      this.life = var5;
      this.color = var7;
      this.rx = var8;
      this.ry = var9;
      this.rz = var10;
   }

   public Vec3d posAt(float var1) {
      return this.start.add(this.vel.multiply(var1));
   }
}
