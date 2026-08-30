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
import net.minecraft.util.math.MathHelper;

@Ml5nP
public final class uNArqESPksBHp {
   public final int lifetime;
   public final int color;
   public Vec3d pos;
   public final long born = System.currentTimeMillis();
   public Vec3d motion;
   public Vec3d prev;
   public final float scale;

   public uNArqESPksBHp(Vec3d var1, Vec3d var2, int var3, int var4, float var5) {
      this.pos = var1;
      this.prev = var1;
      this.motion = var2;
      this.color = var3;
      this.lifetime = Math.max(50, var4);
      this.scale = var5;
   }

   public float T5lFVloi(long var1) {
      return MathHelper.clamp((float)(var1 - this.born) / this.lifetime, 0.0F, 1.0F);
   }

   public void ZqAgVf() {
      this.prev = this.pos;
      this.motion = this.motion.multiply(0.88);
      this.pos = this.pos.add(this.motion);
   }

   public Vec3d TXybdCyC(float var1) {
      return this.prev.lerp(this.pos, MathHelper.clamp(var1, 0.0F, 1.0F));
   }

   public boolean jMGFGc1gxgnr(long var1) {
      return this.T5lFVloi(var1) >= 1.0F;
   }
}
