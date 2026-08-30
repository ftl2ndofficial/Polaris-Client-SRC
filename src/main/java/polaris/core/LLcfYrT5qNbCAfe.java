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
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@dtp3NYrM8Z
@esYAbDw
@VaQXV
@Ml5nP
@nGBvL
public final class LLcfYrT5qNbCAfe extends wFmxOAAtb8cJEPndeV {
   public int snapTicks;

   public LLcfYrT5qNbCAfe() {
      super("Snap");
   }

   public static float iTnQlemleTI(float var0, float var1) {
      return (float)ThreadLocalRandom.current().nextDouble(var0, var1);
   }

   @Override
   public AoE3L6jZfsNi4Co limitAngleChange(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2, Vec3d var3, Entity var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      AuraModule var6 = AuraModule.getInstance();
      if (var5.player != null && var6 != null && var4 instanceof LivingEntity var7) {
         float var8 = 0.25F * (float)Math.cos(System.currentTimeMillis() / 1500.0);
         float var9 = 0.2F * (float)Math.cos(System.currentTimeMillis() / 700.0);
         float var10 = 0.2F * (float)Math.cos(System.currentTimeMillis() / 900.0);
         Vec3d var11 = var5.player.getEyePos();
         Vec3d var12 = var7.getEntityPos()
            .add(var10, MathHelper.clamp(var11.y - var7.getY(), 0.0, 0.8) - var8, var9)
            .subtract(var11)
            .normalize();
         float var13 = (float)Math.toDegrees(Math.atan2(-var12.x, var12.z));
         float var14 = (float)MathHelper.clamp(
            -Math.toDegrees(Math.atan2(var12.y, Math.hypot(var12.x, var12.z))), -90.0, 90.0
         );
         GQrheGCXjYl var15 = var6.getAttackHandlerRaw();
         boolean var16 = var6.isTargetInsideAuraFov(var7);
         boolean var17 = var16 && var15 != null && var15.canAttack(var6.getConfig(), 0);
         String var18 = var6.snapMode != null ? var6.snapMode.getValue() : "Fast";
         float var19 = var1.getYaw();
         float var20 = var1.getPitch();
         float var21;
         if (var18.contains("Fast")) {
            var21 = iTnQlemleTI(190.0F, 245.0F);
            if (var17) {
               var19 = var13;
               var20 = var14;
            }
         } else if (var18.contains("Smooth")) {
            var21 = 24.0F;
            if (var17) {
               this.snapTicks = 3;
               var21 = 88.0F;
            }

            if (this.snapTicks > 0) {
               var19 = var13;
               var20 = var14;
               this.snapTicks--;
            }
         } else if (var18.contains("Random")) {
            var21 = iTnQlemleTI(30.0F, 35.0F);
            if (var17) {
               this.snapTicks = ThreadLocalRandom.current().nextInt(2, 5);
            }

            if (this.snapTicks > 0) {
               var21 = iTnQlemleTI(140.0F, 220.0F);
               var19 = var13;
               var20 = var14;
               this.snapTicks--;
            }

            float var22 = ThreadLocalRandom.current().nextFloat(-3.0F, 3.0F)
               + (float)(iTnQlemleTI(4.0F, 5.0F) * Math.cos(System.currentTimeMillis() / 150.0))
               + (float)(iTnQlemleTI(4.0F, 5.0F) * Math.sin(System.currentTimeMillis() / 50.0))
               + (float)(iTnQlemleTI(5.0F, 8.0F) * Math.sin(System.currentTimeMillis() / 130.0))
                  * (float)(iTnQlemleTI(4.0F, 7.0F) * Math.cos(System.currentTimeMillis() / 650.0))
               + (float)(iTnQlemleTI(12.0F, 18.0F) * Math.sin(System.currentTimeMillis() / 80.0))
                  * (float)(iTnQlemleTI(2.0F, 3.0F) * Math.cos(System.currentTimeMillis() / 2650.0));
            float var23 = ThreadLocalRandom.current().nextFloat(-1.0F, 1.0F)
               + (float)(iTnQlemleTI(2.0F, 3.0F) * Math.cos(System.currentTimeMillis() / 170.0))
               + (float)(iTnQlemleTI(3.0F, 4.0F) * Math.sin(System.currentTimeMillis() / 70.0))
               + (float)(iTnQlemleTI(1.0F, 2.0F) * Math.sin(System.currentTimeMillis() / 110.0))
                  * (float)(iTnQlemleTI(1.0F, 2.0F) * Math.cos(System.currentTimeMillis() / 350.0));
            var19 += var22 / 4.0F;
            var20 += var23;
         } else {
            var21 = iTnQlemleTI(190.0F, 245.0F);
            if (var17) {
               var19 = var13;
               var20 = var14;
            }
         }

         AoE3L6jZfsNi4Co var24 = new AoE3L6jZfsNi4Co(var19, var20);
         AoE3L6jZfsNi4Co var25 = OFww0FhIhm17IKBU.calculateDelta(var1, var24);
         return new AoE3L6jZfsNi4Co(
            var1.getYaw() + MathHelper.clamp(var25.getYaw(), -var21, var21),
            MathHelper.clamp(var1.getPitch() + MathHelper.clamp(var25.getPitch(), -var21, var21), -90.0F, 90.0F)
         );
      } else {
         return var1;
      }
   }

   @Override
   public Vec3d randomValue() {
      return Vec3d.ZERO;
   }

   public void reset() {
      this.snapTicks = 0;
   }
}
