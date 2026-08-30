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

@dtp3NYrM8Z
@SRt3sbY
@VaQXV
@nGBvL
public final class GWWLsyCNek7tiGibm {
   public final Vec3d vel;
   public final long born;
   public final int color;
   public final long life;
   public int histCount;
   public static final int MAX = 48;
   public final Vec3d start;
   public final double[] histX = new double[48];
   public final double[] histY = new double[48];
   public final long[] histTime;
   public final double[] histZ = new double[48];

   public GWWLsyCNek7tiGibm(Vec3d var1, Vec3d var2, long var3, long var5, int var7) {
      this.histTime = new long[48];
      this.start = var1;
      this.vel = var2;
      this.born = var3;
      this.life = var5;
      this.color = var7;
   }

   public void pushHistory(Vec3d var1, long var2) {
      for (int var4 = Math.min(this.histCount, 47); var4 > 0; var4--) {
         this.histX[var4] = this.histX[var4 - 1];
         this.histY[var4] = this.histY[var4 - 1];
         this.histZ[var4] = this.histZ[var4 - 1];
         this.histTime[var4] = this.histTime[var4 - 1];
      }

      this.histX[0] = var1.x;
      this.histY[0] = var1.y;
      this.histZ[0] = var1.z;
      this.histTime[0] = var2;
      if (this.histCount < 48) {
         this.histCount++;
      }
   }
}
