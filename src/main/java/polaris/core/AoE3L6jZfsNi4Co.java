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

@nGBvL
@SRt3sbY
public class AoE3L6jZfsNi4Co {
   public float yaw;
   public float pitch;
   public static final AoE3L6jZfsNi4Co DEFAULT = new AoE3L6jZfsNi4Co(0.0F, 0.0F);

   public AoE3L6jZfsNi4Co(float var1, float var2) {
      this.yaw = var1;
      this.pitch = MathHelper.clamp(var2, -90.0F, 90.0F);
   }

   public AoE3L6jZfsNi4Co addPitch(float var1) {
      this.pitch = MathHelper.clamp(this.pitch + var1, -90.0F, 90.0F);
      return this;
   }

   public AoE3L6jZfsNi4Co random(float var1) {
      return new AoE3L6jZfsNi4Co(this.yaw + iskoiM4Y9z.getRandom(-var1, var1), this.pitch + iskoiM4Y9z.getRandom(-var1, var1));
   }

   public Vec3d toVector() {
      float var1 = this.pitch * (float) (Math.PI / 180.0);
      float var2 = -this.yaw * (float) (Math.PI / 180.0);
      float var3 = MathHelper.cos(var2);
      float var4 = MathHelper.sin(var2);
      float var5 = MathHelper.cos(var1);
      float var6 = MathHelper.sin(var1);
      return new Vec3d(var4 * var5, -var6, var3 * var5);
   }

   public void setYaw(float var1) {
      this.yaw = var1;
   }

   @Override
   public String toString() {
      return "Angle{yaw=" + this.yaw + ", pitch=" + this.pitch + "}";
   }

   public AoE3L6jZfsNi4Co addYaw(float var1) {
      return new AoE3L6jZfsNi4Co(this.yaw + var1, this.pitch);
   }

   public void setPitch(float var1) {
      this.pitch = MathHelper.clamp(var1, -90.0F, 90.0F);
   }

   public float Z8XFiQlDD(float var1, float var2, double var3, boolean var5) {
      if (var3 <= 0.0) {
         return var5 ? MathHelper.wrapDegrees(var1) : var1;
      }

      float var6 = var5 ? MathHelper.wrapDegrees(var1 - var2) : var1 - var2;
      return var2 + (float)Math.round(var6 / var3) * (float)var3;
   }

   public AoE3L6jZfsNi4Co of(AoE3L6jZfsNi4Co var1) {
      return new AoE3L6jZfsNi4Co(var1.getYaw(), var1.getPitch());
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getYaw() {
      return this.yaw;
   }

   public AoE3L6jZfsNi4Co adjustSensitivity() {
      double var1 = iskoiM4Y9z.computeGcd();
      AoE3L6jZfsNi4Co var3 = RotationManager.INSTANCE.getServerAngle();
      return new AoE3L6jZfsNi4Co(
         this.Z8XFiQlDD(this.yaw, var3.getYaw(), var1, true), MathHelper.clamp(this.Z8XFiQlDD(this.pitch, var3.getPitch(), var1, false), -90.0F, 90.0F)
      );
   }
}
