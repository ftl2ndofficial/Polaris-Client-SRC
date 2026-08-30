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
import net.minecraft.util.Identifier;

@VaQXV
public final class jFZ1G6f9hRGn {
   public Vec3d pos;
   public final float size;
   public final float spinSpeed;
   public float spin;
   public int life;
   public Vec3d vel;
   public Vec3d prev;
   public final Identifier tex;
   public final int color;
   public final int maxLife;

   public jFZ1G6f9hRGn(Vec3d var1, Vec3d var2, int var3, float var4, int var5, Identifier var6, float var7, float var8) {
      this.pos = var1;
      this.prev = var1;
      this.vel = var2;
      this.life = var3;
      this.maxLife = var3;
      this.size = var4;
      this.color = var5;
      this.tex = var6;
      this.spin = var7;
      this.spinSpeed = var8;
   }
}
