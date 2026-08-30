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
import net.minecraft.client.MinecraftClient;

@esYAbDw
public class DbRMRVmvr4azURqL {
   public static final double SMOOTHING = 0.6;
   public static final int MIN_SAMPLES = 2;
   public int sampleCount;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public long lastUpdateTime;
   public Vec3d smoothedVelocity = Vec3d.ZERO;
   public Vec3d lastPosition;

   public Vec3d getPredictedPosition(LivingEntity var1, XkKvmK6MRjHyQ4 var2) {
      if (var1 != null && MC.player != null) {
         Vec3d var3 = var1.getEntityPos();
         if (this.sampleCount >= 2 && !(this.smoothedVelocity.horizontalLengthSquared() < 1.0E-4)) {
            double var4 = MC.player.distanceTo(var1);
            double var6 = MC.player.getVelocity().length();
            double var8 = this.smoothedVelocity.horizontalLength();

            double var10 = switch (var2) {
               case FLYING_UP -> (Math.abs(MC.player.getY() - var1.getY()) + var4) / Math.max(var6 * 20.0, 1.0) * 1.2;
               case TARGETTING -> var4 / Math.max(var6 * 20.0, 0.8);
               case ATTACKING -> var4 / Math.max(var6 * 20.0, 1.5) * 0.8;
               default -> var4 / 2.0;
            };
            var10 = Math.min(var10, 40.0);
            double var12 = var8 > 0.4 ? 1.5 : (var8 > 0.2 ? 1.3 : 1.0);
            return var3.add(this.smoothedVelocity.multiply(var10 * var12));
         } else {
            return var3;
         }
      } else {
         return Vec3d.ZERO;
      }
   }

   public boolean isMoving() {
      return this.smoothedVelocity.horizontalLengthSquared() > 0.001;
   }

   public void reset() {
      this.lastPosition = null;
      this.smoothedVelocity = Vec3d.ZERO;
      this.lastUpdateTime = 0L;
      this.sampleCount = 0;
   }

   public void update(LivingEntity var1) {
      if (var1 == null) {
         this.reset();
      } else {
         Vec3d var2 = var1.getEntityPos();
         long var3 = System.currentTimeMillis();
         if (this.lastPosition != null && this.lastUpdateTime > 0L) {
            long var5 = var3 - this.lastUpdateTime;
            if (var5 > 0L && var5 < 500L) {
               Vec3d var7 = var2.subtract(this.lastPosition);
               this.smoothedVelocity = this.smoothedVelocity.multiply(0.6).add(var7.multiply(0.4));
               this.sampleCount++;
            }
         }

         this.lastPosition = var2;
         this.lastUpdateTime = var3;
      }
   }
}
