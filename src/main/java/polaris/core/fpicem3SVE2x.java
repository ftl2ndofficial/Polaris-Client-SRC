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
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@Ml5nP
@dtp3NYrM8Z
@nGBvL
public final class fpicem3SVE2x extends wFmxOAAtb8cJEPndeV {
   public long smoothbackShakeStartMs;
   public final MinecraftClient mc = MinecraftClient.getInstance();

   public fpicem3SVE2x() {
      super("FunTime");
      this.smoothbackShakeStartMs = -1L;
   }

   public static float QyiQRczxSng(float var0, float var1) {
      float var2 = (float)Math.hypot(var0, var1);
      return var2 < 1.0E-4F ? 1.0E-4F : var2;
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      AuraModule var5 = AuraModule.getInstance();
      if (var5 != null && this.mc.player != null) {
         GQrheGCXjYl var6 = var5.getAttackHandlerRaw();
         boolean var7 = var6 != null && var5.getConfig() != null && var6.canAttack(var5.getConfig(), 4);
         if (var5.isEnabled() && AuraModule.target != null && var4 != null && var7) {
            this.smoothbackShakeStartMs = -1L;
            AoE3L6jZfsNi4Co var23 = OFww0FhIhm17IKBU.calculateDelta(var1, var2);
            float var24 = var23.getYaw();
            float var25 = var23.getPitch();
            float var26 = QyiQRczxSng(var24, var25);
            float var27 = Math.abs(var24 / var26) * 110.0F;
            float var28 = Math.abs(var25 / var26) * 110.0F;
            float var14 = var1.getYaw() + MathHelper.clamp(var24, -var27, var27);
            float var29 = var1.getPitch() + MathHelper.clamp(var25, -var28, var28);
            return this.DPKefcIBon(var1, var14, var29);
         }

         AoE3L6jZfsNi4Co var8 = new AoE3L6jZfsNi4Co(this.mc.player.getYaw(), this.mc.player.getPitch());
         AoE3L6jZfsNi4Co var9 = OFww0FhIhm17IKBU.calculateDelta(var1, var8);
         float var10 = var9.getYaw();
         float var11 = var9.getPitch();
         float var12 = QyiQRczxSng(var10, var11);
         long var13 = System.currentTimeMillis();
         float var15 = (float)(LNCzKtjtHK.smoothRandom(-12.0F, 12.0F, 14.0F) * Math.sin(var13 / 70.0));
         float var16 = (float)(LNCzKtjtHK.smoothRandom(-6.0F, 6.0F, 14.0F) * Math.cos(var13 / 60.0));
         if (var5.isEnabled() && AuraModule.target != null) {
            this.smoothbackShakeStartMs = -1L;
         } else {
            if (this.smoothbackShakeStartMs < 0L) {
               this.smoothbackShakeStartMs = var13;
            }

            float var17 = 1.0F - MathHelper.clamp((float)(var13 - this.smoothbackShakeStartMs) / 1000.0F, 0.0F, 1.0F);
            var15 *= var17;
            var16 *= var17;
         }

         boolean var30 = var6 == null || var6.getAttackTimer().finished(535.0);
         float var18 = var30 ? 45.0F : 0.0F;
         float var19 = Math.abs(var10 / var12) * var18;
         float var20 = Math.abs(var11 / var12) * var18;
         float var21 = var1.getYaw() + MathHelper.clamp(var10, -var19, var19) + var15;
         float var22 = var1.getPitch() + MathHelper.clamp(var11, -var20, var20) + var16;
         return this.DPKefcIBon(var1, var21, var22);
      } else {
         return var1;
      }
   }

   public void reset() {
      this.smoothbackShakeStartMs = -1L;
   }

   public AoE3L6jZfsNi4Co DPKefcIBon(AoE3L6jZfsNi4Co var1, float var2, float var3) {
      return vgBAIAkmzBJoW6l.back(iskoiM4Y9z.getRandom(6.0F, 7.0F), fpicem3SVE2x.class).apply(var1, var2, MathHelper.clamp(var3, -90.0F, 90.0F));
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }
}
