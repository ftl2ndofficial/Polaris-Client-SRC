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


import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;

@VaQXV
public final class xkoOlmsPYczqEvsuS9 {
   public float openAngle;
   public float pitch;
   public float bodyYaw;
   public long lastNs;
   public float anchorY;
   public float anchorZ;
   public float flapPhase;
   public float flapPitch;
   public boolean yawInit;
   public float sidePitch;
   public float sideOffset = 0.07F;
   public float scaleMul;
   public float roll;

   public xkoOlmsPYczqEvsuS9() {
      this.anchorY = 1.35F;
      this.anchorZ = 0.1F;
      this.scaleMul = 1.0F;
      this.lastNs = System.nanoTime();
   }

   public void tick(PlayerEntity var1, float var2, float var3, float var4) {
      long var5 = System.nanoTime();
      float var7 = Math.min(0.05F, (float)(var5 - this.lastNs) / 1.0E9F);
      this.lastNs = var5;
      float var8 = MathHelper.lerpAngleDegrees(var2, var1.lastBodyYaw, var1.bodyYaw);
      if (!this.yawInit) {
         this.bodyYaw = var8;
         this.yawInit = true;
      } else {
         float var9 = MathHelper.wrapDegrees(var8 - this.bodyYaw);
         this.bodyYaw = this.bodyYaw + MathHelper.clamp(var9, -18.0F, 18.0F) * Math.min(1.0F, var7 * 14.0F);
      }

      float var20 = MathHelper.clamp(var1.limbAnimator.getAmplitude(var2), 0.0F, 1.0F);
      boolean var10 = var1.isGliding();
      boolean var11 = var1.isInSneakingPose();
      boolean var12 = !var1.isOnGround() && !var10;
      float var13 = (0.9F + var20 * 2.4F + (var12 ? 1.6F : 0.0F) + (var10 ? 0.4F : 0.0F)) * var3;
      this.flapPhase += var7 * var13 * 6.5F;
      float var14 = MathHelper.sin(this.flapPhase);
      float var15 = MathHelper.sin(this.flapPhase * 0.5F + 0.4F);
      float var16 = 10.0F + var20 * 8.0F;
      if (var10) {
         float var17 = var1.getGlidingTicks() + var2;
         float var18 = MathHelper.clamp(var17 * var17 / 100.0F, 0.0F, 1.0F);
         float var19 = MathHelper.lerp(var2, var1.lastPitch, var1.getPitch());
         this.pitch = var18 * (-90.0F - var19);
         var16 = 28.0F + var14 * 4.0F * var4;
         this.flapPitch = var14 * 6.0F * var4;
         this.roll = -4.0F;
         this.sidePitch = -8.0F;
         this.anchorY = 0.95F;
         this.anchorZ = 0.08F;
         this.scaleMul = 0.95F;
      } else if (var11) {
         this.pitch = 16.0F;
         var16 = 6.0F + var14 * 2.0F;
         this.flapPitch = var14 * 3.0F;
         this.roll = -14.0F;
         this.sidePitch = -6.0F;
         this.anchorY = 1.05F;
         this.anchorZ = 0.12F;
         this.scaleMul = 0.96F;
      } else if (var12) {
         this.pitch = 0.0F;
         var16 = 18.0F + var14 * 12.0F * var4;
         this.flapPitch = var14 * 14.0F * var4 + var15 * 3.0F;
         this.roll = -9.0F + var14 * 2.0F;
         this.sidePitch = -5.0F + var14 * 4.0F;
         this.anchorY = 1.32F;
         this.anchorZ = 0.1F;
         this.scaleMul = 1.0F;
      } else {
         this.pitch = 0.0F;
         var16 = 9.0F + var20 * 10.0F + var14 * (5.0F + var20 * 6.0F) * var4;
         this.flapPitch = var14 * (5.0F + var20 * 8.0F) * var4;
         this.roll = -11.0F + var20 * 2.0F;
         this.sidePitch = -4.0F;
         this.anchorY = 1.36F;
         this.anchorZ = 0.1F;
         this.scaleMul = 1.0F;
      }

      this.openAngle = this.openAngle + (var16 - this.openAngle) * Math.min(1.0F, var7 * 10.0F);
      this.sideOffset = 0.065F + var20 * 0.01F;
   }
}
