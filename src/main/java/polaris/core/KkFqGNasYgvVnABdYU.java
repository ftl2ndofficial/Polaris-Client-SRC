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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;

@nGBvL
@SRt3sbY
@Ml5nP
public final class KkFqGNasYgvVnABdYU {
   public float prevLimbSwingAmount;
   public final MinecraftClient mc = MinecraftClient.getInstance();
   public float direction;
   public final KtMvz8IpjP y;
   public boolean lay;
   public final KtMvz8IpjP bodyAnim;
   public float body;
   public final KtMvz8IpjP x;
   public final KtMvz8IpjP z;
   public Vec3d pos;
   public float limbSwing;
   public Vec3d motion = Vec3d.ZERO;
   public PlayerEntity entity;
   public float limbSwingAmount;
   public float yaw;
   public final KtMvz8IpjP yawAnim;
   public final KtMvz8IpjP pitchAnim;
   public final hc6KBzkReyufHMJV staying;

   public KkFqGNasYgvVnABdYU() {
      this.direction = EejBhvwkrc();
      this.x = new KtMvz8IpjP();
      this.y = new KtMvz8IpjP();
      this.z = new KtMvz8IpjP();
      this.bodyAnim = new KtMvz8IpjP();
      this.yawAnim = new KtMvz8IpjP();
      this.pitchAnim = new KtMvz8IpjP();
      this.staying = new hc6KBzkReyufHMJV();
   }

   public LivingEntity C3nFuhvwmP() {
      AuraModule var1 = AuraModule.getInstance();
      return var1 != null && var1.isEnabled() ? AuraModule.target : null;
   }

   public float getYaw() {
      return this.yawAnim.get();
   }

   public void jWrxEVHhTYBn() {
      this.prevLimbSwingAmount = this.limbSwingAmount;
      double var1 = this.x.get() - this.pos.x;
      double var3 = this.z.get() - this.pos.z;
      float var5 = MathHelper.sqrt((float)(var1 * var1 + var3 * var3)) * 4.0F;
      if (var5 > 1.0F) {
         var5 = 1.0F;
      }

      this.limbSwingAmount = this.limbSwingAmount + (var5 - this.limbSwingAmount) * 0.4F;
      this.limbSwing = this.limbSwing + this.limbSwingAmount;
   }

   public void setEntity(PlayerEntity var1) {
      this.entity = var1;
   }

   public void UE4UTuT() {
      if (this.motion.x != 0.0 || this.motion.z != 0.0) {
         double var1 = Math.atan2(this.motion.z, this.motion.x);
         this.yaw = (float)Math.toDegrees(var1) - 90.0F;
         this.yaw %= 360.0F;
         if (this.yaw < 0.0F) {
            this.yaw += 360.0F;
         }
      }

      float[] var6 = FBPgTR4jfJ(this.pos, this.entity.getCameraPosVec(1.0F));
      LivingEntity var2 = this.C3nFuhvwmP();
      if (var2 != null && this.entity instanceof ClientPlayerEntity) {
         var6 = FBPgTR4jfJ(this.pos, var2.getEntityPos());
      }

      float var3 = this.lay ? 200.0F : 150.0F;
      float var4 = this.lay ? 100.0F : 50.0F;
      if (var6[0] - this.yaw < -var3 || var6[0] - this.yaw > var3) {
         this.yaw = var6[0];
      }

      float var5 = ((this.yaw - this.body) % 360.0F + 540.0F) % 360.0F - 180.0F;
      if (!this.lay) {
         this.bodyAnim.animate(this.body + var5, 150);
      }

      this.yawAnim.animate(MathHelper.clamp(var6[0] - this.yaw, -var4, var4), 150);
      this.pitchAnim.animate(var6[1], 150);
      this.body += var5;
   }

   public Vec3d getPos() {
      return new Vec3d(this.x.get(), this.y.get(), this.z.get());
   }

   public boolean isLay() {
      return this.lay;
   }

   private static float[] FBPgTR4jfJ(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)Math.toDegrees(-Math.atan2(var4, var8));
      return new float[]{var10, var11};
   }

   public boolean GBOayj(Vec3d var1) {
      double var2 = 0.35;
      double var4 = this.JbtAKq(var1);
      double[] var6 = new double[]{0.0, 0.45};

      for (double var10 : var6) {
         double var12 = var4 + var10;
         if (this.CanGQpxp(var1.x + var2, var12, var1.z + var2)
            || this.CanGQpxp(var1.x + var2, var12, var1.z - var2)
            || this.CanGQpxp(var1.x - var2, var12, var1.z + var2)
            || this.CanGQpxp(var1.x - var2, var12, var1.z - var2)) {
            return true;
         }
      }

      return false;
   }

   public boolean CanGQpxp(double var1, double var3, double var5) {
      if (this.mc.world == null) {
         return false;
      }

      BlockPos var7 = BlockPos.ofFloored(var1, var3, var5);
      return !this.mc.world.getBlockState(var7).getCollisionShape(this.mc.world, var7).isEmpty();
   }

   public float getBody() {
      return this.bodyAnim.get();
   }

   public void onUpdate() {
      if (this.entity != null && this.mc.world != null) {
         Vec3d var1 = this.entity.getEntityPos();
         if (this.pos == null || this.pos.distanceTo(var1) > 10.0) {
            this.pos = var1;
            this.x.animate((float)this.pos.x, 1);
            this.y.animate((float)this.pos.y, 1);
            this.z.animate((float)this.pos.z, 1);
         }

         this.motion = this.motion.add(0.0, -0.2, 0.0);
         Vec3d var2 = this.pos.add(this.motion);
         if (this.CanGQpxp(var2.x, var2.y, var2.z)) {
            int var3 = (int)var2.y;
            double var4 = var3 + 1 + 0.1;
            var2 = new Vec3d(var2.x, var4, var2.z);
            this.motion = new Vec3d(this.motion.x, 0.0, this.motion.z);
         }

         if (this.GBOayj(var2)) {
            var2 = new Vec3d(this.pos.x, var2.y, this.pos.z);
            this.motion = new Vec3d(-this.motion.x * 0.35, this.motion.y, -this.motion.z * 0.35);
            this.direction = EejBhvwkrc();
         }

         this.motion = new Vec3d(this.motion.x, 0.0, this.motion.z);
         LivingEntity var8 = this.C3nFuhvwmP();
         if (var8 != null && this.entity instanceof ClientPlayerEntity) {
            if (this.CanGQpxp(var2.x, var2.y - 0.1, var2.z)) {
               this.motion = new Vec3d(this.motion.x, 0.62, this.motion.z);
            }

            Box var9 = new Box(this.getPos().subtract(new Vec3d(0.4, 0.0, 0.4)), this.getPos().add(0.4, 0.4, 0.4));
            Box var5 = var8.getBoundingBox().expand(-0.1, 0.0, -0.1);
            this.motion = this.motion.add(var8.getEntityPos().subtract(var2).normalize());
            if (var9.maxX > var5.minX
               && var9.maxY > var5.minY
               && var9.maxZ > var5.minZ
               && var9.minX < var5.maxX
               && var9.minY < var5.maxY
               && var9.minZ < var5.maxZ) {
               this.motion = this.motion.multiply(-1.0, 1.0, -1.0);
            }
         } else if (var2.distanceTo(var1) > 2.0) {
            this.motion = this.motion.add(var1.subtract(var2).normalize());
         }

         this.UE4UTuT();
         this.pos = var2;
         if (this.pos.distanceTo(var1) < 0.1) {
            this.direction = EejBhvwkrc();
            double var10 = -Math.sin(Math.toRadians(this.direction)) * 0.1;
            double var6 = Math.cos(Math.toRadians(this.direction)) * 0.1;
            this.motion = this.motion.add(var10, 0.0, var6);
         }

         this.motion = this.motion.multiply(0.5);
         short var11 = 150;
         this.x.animate((float)this.pos.x, var11);
         this.y.animate((float)this.pos.y, var11);
         this.z.animate((float)this.pos.z, var11);
         this.jWrxEVHhTYBn();
         if (Math.abs(this.pos.x - this.x.get()) > 0.1F || Math.abs(this.pos.z - this.z.get()) > 0.1F) {
            this.staying.reset();
         }

         this.lay = this.staying.isReached(1000L);
      }
   }

   public static float EejBhvwkrc() {
      return ThreadLocalRandom.current().nextFloat() * 360.0F;
   }

   public float getPitch() {
      return this.pitchAnim.get();
   }

   public double JbtAKq(Vec3d var1) {
      double var2 = 0.32;
      double var4 = var1.y - 0.2;
      double var6 = Double.NEGATIVE_INFINITY;
      double[][] var8 = new double[][]{{0.0, 0.0}, {var2, var2}, {var2, -var2}, {-var2, var2}, {-var2, -var2}};

      for (double[] var12 : var8) {
         if (this.CanGQpxp(var1.x + var12[0], var4, var1.z + var12[1])) {
            var6 = Math.max(var6, Math.floor(var4) + 1.0);
         }
      }

      return var6 == Double.NEGATIVE_INFINITY ? var1.y + 0.05 : Math.max(var1.y + 0.05, var6 + 0.05);
   }
}
