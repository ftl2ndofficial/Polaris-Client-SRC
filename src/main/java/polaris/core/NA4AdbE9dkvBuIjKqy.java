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

@VaQXV
@nGBvL
public final class NA4AdbE9dkvBuIjKqy {
   public final long born;
   public static final long LIFE = 1000L;
   public final float yaw;
   public final float pitch;
   public final Vec3d pos;

   public NA4AdbE9dkvBuIjKqy(dUaKMDTkmwPIK6ONB var1, Vec3d var2) {
      Vec3d var3 = MinecraftInstance.mc.player.getCameraPosVec(1.0F);
      Vec3d var4 = var3.subtract(var2).multiply(0.5);
      this.pos = var2.add(
         MathHelper.clamp(var4.x, -0.5, 0.5),
         MathHelper.clamp(var4.y, -1.0, 1.0),
         MathHelper.clamp(var4.z, -0.5, 0.5)
      );
      double var5 = this.pos.x - MinecraftInstance.mc.player.getX();
      double var7 = this.pos.y - (MinecraftInstance.mc.player.getY() + MinecraftInstance.mc.player.getStandingEyeHeight());
      double var9 = this.pos.z - MinecraftInstance.mc.player.getZ();
      double var11 = Math.sqrt(var5 * var5 + var9 * var9);
      this.yaw = (float)(Math.atan2(var9, var5) * (180.0 / Math.PI)) - 90.0F;
      this.pitch = (float)(-(Math.atan2(var7, var11) * (180.0 / Math.PI)));
      this.born = System.currentTimeMillis();
   }

   public boolean shouldRemove(long var1) {
      return var1 - this.born >= 1000L;
   }

   public float sizing(long var1) {
      float var3 = MathHelper.clamp((float)(var1 - this.born) / 1000.0F, 0.0F, 1.0F);
      float var4 = var3 - 1.0F;
      return (float)Math.sqrt(1.0 - (double)var4 * var4);
   }
}
