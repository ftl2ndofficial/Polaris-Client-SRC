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


import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@dtp3NYrM8Z
public final class zjtyZGdePST8nUwV extends wFmxOAAtb8cJEPndeV {
   public AoE3L6jZfsNi4Co lastOut = new AoE3L6jZfsNi4Co(0.0F, 0.0F);
   public long lastFrameNs;

   public zjtyZGdePST8nUwV() {
      super("Legit");
   }

   public AoE3L6jZfsNi4Co stepFrame(Entity var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      AuraModule var3 = AuraModule.getInstance();
      if (var2 != null && var2.player != null && var3 != null && var1 instanceof LivingEntity var4) {
         Vec3d var13 = var4.getEntityPos()
            .add(0.0, MathHelper.clamp(var2.player.getEyeY() - var4.getY(), 0.0, 1.0), 0.0)
            .subtract(var2.player.getEyePos());
         if (var13.lengthSquared() < 1.0E-8) {
            this.lastOut = new AoE3L6jZfsNi4Co(var2.player.getYaw(), var2.player.getPitch());
            return this.lastOut;
         }

         var13 = var13.normalize();
         float var15 = (float)Math.toDegrees(Math.atan2(-var13.x, var13.z));
         float var7 = var2.player.getYaw();
         float var8 = MathHelper.wrapDegrees(var15 - var7);
         float var9 = 0.08F;
         if (var3.getLegitSpeed() != null) {
            var9 = MathHelper.clamp(var3.getLegitSpeed().getFloat(), 0.02F, 0.4F);
         }

         float var10 = MathHelper.clamp(this.VmWAhA7(), 0.25F, 4.0F);
         float var11 = 1.0F - (float)Math.pow(1.0F - var9, var10);
         float var12 = var7 + var8 * var11;
         this.lastOut = new AoE3L6jZfsNi4Co(var12, var2.player.getPitch());
         return this.lastOut;
      } else {
         float var5 = var2 != null && var2.player != null ? var2.player.getYaw() : 0.0F;
         float var6 = var2 != null && var2.player != null ? var2.player.getPitch() : 0.0F;
         this.lastOut = new AoE3L6jZfsNi4Co(var5, var6);
         return this.lastOut;
      }
   }

   public AoE3L6jZfsNi4Co getLast() {
      return this.lastOut;
   }

   public float VmWAhA7() {
      long var1 = System.nanoTime();
      if (this.lastFrameNs == 0L) {
         this.lastFrameNs = var1;
         return 1.0F;
      } else {
         float var3 = (float)(var1 - this.lastFrameNs) / 1.6666667E7F;
         this.lastFrameNs = var1;
         return var3;
      }
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }

   public void reset() {
      this.lastFrameNs = 0L;
      this.lastOut = new AoE3L6jZfsNi4Co(0.0F, 0.0F);
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5 != null && var5.player != null) {
         return new AoE3L6jZfsNi4Co(var5.player.getYaw(), var5.player.getPitch());
      } else {
         return var1 != null ? var1 : new AoE3L6jZfsNi4Co(0.0F, 0.0F);
      }
   }
}
