package polaris.manager;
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
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public class RotationManager {
   public Rpm0VAQxLVn7 lastRotationPlan;
   public AoE3L6jZfsNi4Co serverAngle;
   public AoE3L6jZfsNi4Co previousAngle;
   public boolean rotationRequestedThisTick;
   public AoE3L6jZfsNi4Co previousFakeAngle;
   public boolean returning;
   public int forcePacketRotationTicks;
   public static final wFmxOAAtb8cJEPndeV USE_ITEM_RETURN_SMOOTH = new PyYeNPUXDVoXY(0.95F);
   public boolean queuedRotationTaskThisTick;
   public boolean useItemReturnPending;
   public int staleInactiveTicks;
   public AoE3L6jZfsNi4Co fakeAngle;
   public Float fakeBodyYaw;
   public Float previousFakeBodyYaw;
   public AoE3L6jZfsNi4Co currentAngle;
   private final rvU3D2erf4gv5JqV<Rpm0VAQxLVn7> rotationPlanTaskProcessor = new rvU3D2erf4gv5JqV<>();
   public static final RotationManager INSTANCE = new RotationManager();

   public RotationManager() {
      this.serverAngle = AoE3L6jZfsNi4Co.DEFAULT;
   }

   public boolean GSvabAZVpDt() {
      return this.rotationRequestedThisTick
         || this.queuedRotationTaskThisTick
         || this.returning
         || this.useItemReturnPending
         || this.forcePacketRotationTicks > 0;
   }

   public boolean requestUseRotationRestore() {
      if (!this.shouldDelayUseAction()) {
         this.useItemReturnPending = false;
         return false;
      }

      if (!this.useItemReturnPending) {
         this.startReturningForUse();
      }

      return true;
   }

   public float getPacketPitch() {
      return MathHelper.clamp(this.nLn9esgJn().getPitch(), -90.0F, 90.0F);
   }

   public void update(MinecraftClient var1) {
      this.tick(var1);
   }

   public AoE3L6jZfsNi4Co getMoveRotation() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Rpm0VAQxLVn7 var2 = this.getCurrentRotationPlan();
      return this.currentAngle != null && var2 != null && var2.isMoveCorrection() ? this.currentAngle : OFww0FhIhm17IKBU.cameraAngle();
   }

   public AoE3L6jZfsNi4Co getPreviousRotation() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player == null) {
         return this.currentAngle != null ? this.currentAngle : AoE3L6jZfsNi4Co.DEFAULT;
      } else {
         return this.currentAngle != null && this.previousAngle != null
            ? this.previousAngle
            : new AoE3L6jZfsNi4Co(var1.player.lastYaw, var1.player.lastPitch);
      }
   }

   public boolean isReturning() {
      return this.returning;
   }

   public void ZIlT1cglRW() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null) {
         float var2 = var1.player.getYaw();
         var1.player.setHeadYaw(var2);
         var1.player.setBodyYaw(var2);
      }
   }

   public void startReturning() {
      this.R9ADg1(null);
   }

   public Rpm0VAQxLVn7 WWUUIsAUIww(Rpm0VAQxLVn7 var1, wFmxOAAtb8cJEPndeV var2) {
      return new Rpm0VAQxLVn7(
         var1.getAngle(),
         var1.getVec3d(),
         var1.getEntity(),
         var2,
         var1.getTicksUntilReset(),
         var1.getResetThreshold(),
         var1.isMoveCorrection(),
         var1.isFreeCorrection()
      );
   }

   public void R9ADg1(wFmxOAAtb8cJEPndeV var1) {
      Rpm0VAQxLVn7 var2 = this.rotationPlanTaskProcessor.fetchActiveTaskValue();
      Rpm0VAQxLVn7 var3 = var2 != null ? var2 : this.lastRotationPlan;
      if (var3 != null && var1 != null) {
         var3 = this.WWUUIsAUIww(var3, var1);
      } else if (var3 == null && var1 != null && this.currentAngle != null) {
         var3 = new Rpm0VAQxLVn7(this.currentAngle, this.currentAngle.toVector(), null, var1, 1, 1.0F, false, false);
      }

      this.lastRotationPlan = var3;
      this.rotationPlanTaskProcessor.clear();
      this.returning = this.currentAngle != null && this.lastRotationPlan != null;
      if (!this.returning && this.currentAngle != null) {
         this.restoreVanillaLook();
      } else {
         if (!this.returning && !this.shouldDelayUseAction()) {
            this.useItemReturnPending = false;
         }
      }
   }

   public boolean isMoveCorrectionActive() {
      Rpm0VAQxLVn7 var1 = this.getCurrentRotationPlan();
      return this.currentAngle != null && var1 != null && var1.isMoveCorrection();
   }

   public boolean shouldDelayUseAction() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player == null) {
         return false;
      }

      AoE3L6jZfsNi4Co var2 = OFww0FhIhm17IKBU.cameraAngle();
      return this.returning
         || this.currentAngle != null && computeRotationDifference(this.currentAngle, var2) > 0.35
         || this.fakeAngle != null && computeRotationDifference(this.fakeAngle, var2) > 0.35
         || this.forcePacketRotationTicks > 0 && this.previousAngle != null && computeRotationDifference(this.previousAngle, var2) > 0.35;
   }

   public void forcePacketRotation(int var1) {
      if (var1 > 0) {
         this.forcePacketRotationTicks = Math.max(this.forcePacketRotationTicks, var1);
      }
   }

   public AoE3L6jZfsNi4Co OATHE92eQN(AoE3L6jZfsNi4Co var1, AoE3L6jZfsNi4Co var2) {
      if (var1 == null) {
         return null;
      }

      float var3 = var1.getYaw();
      if (var2 != null) {
         var3 = var2.getYaw() + MathHelper.wrapDegrees(var3 - var2.getYaw());
      } else {
         var3 = MathHelper.wrapDegrees(var3);
      }

      return new AoE3L6jZfsNi4Co(var3, MathHelper.clamp(var1.getPitch(), -90.0F, 90.0F));
   }

   public void KyoILLL() {
      this.restoreVanillaLook();
   }

   public void onPlayerPosition(PlayerPositionLookS2CPacket var1) {
      if (var1 != null) {
         this.serverAngle = new AoE3L6jZfsNi4Co(var1.change().yaw(), var1.change().pitch());
      }
   }

   public void clear() {
      this.rotationPlanTaskProcessor.clear();
      this.currentAngle = null;
      this.previousAngle = null;
      this.lastRotationPlan = null;
      this.useItemReturnPending = false;
   }

   public void reset() {
      this.clear();
      this.fakeAngle = null;
      this.previousFakeAngle = null;
      this.fakeBodyYaw = null;
      this.previousFakeBodyYaw = null;
      this.serverAngle = AoE3L6jZfsNi4Co.DEFAULT;
      this.returning = false;
      this.forcePacketRotationTicks = 0;
      this.staleInactiveTicks = 0;
      this.rotationRequestedThisTick = false;
      this.queuedRotationTaskThisTick = false;
   }

   public void setRotation(AoE3L6jZfsNi4Co var1) {
      if (var1 == null) {
         this.previousAngle = this.currentAngle != null ? this.currentAngle : OFww0FhIhm17IKBU.cameraAngle();
      } else {
         this.previousAngle = this.currentAngle;
      }

      this.currentAngle = var1;
   }

   public boolean isUseItemReturnPending() {
      return this.useItemReturnPending;
   }

   public AoE3L6jZfsNi4Co nLn9esgJn() {
      if (this.currentAngle != null) {
         return this.currentAngle;
      } else if (this.fakeAngle != null) {
         return this.fakeAngle;
      } else {
         return this.forcePacketRotationTicks > 0 && this.previousAngle != null ? this.previousAngle : OFww0FhIhm17IKBU.cameraAngle();
      }
   }

   public void setSilentRotation(AoE3L6jZfsNi4Co var1) {
      if (var1 != null) {
         AoE3L6jZfsNi4Co var2 = this.currentAngle != null ? this.currentAngle : OFww0FhIhm17IKBU.cameraAngle();
         this.currentAngle = this.OATHE92eQN(var1, var2);
         this.previousAngle = var2;
         this.rotationPlanTaskProcessor.clear();
         this.lastRotationPlan = null;
         this.rotationRequestedThisTick = true;
         this.staleInactiveTicks = 0;
         this.returning = false;
         this.useItemReturnPending = false;
      }
   }

   public void onMovePacket(PlayerMoveC2SPacket var1) {
      if (var1 != null && var1.changesLook()) {
         this.serverAngle = new AoE3L6jZfsNi4Co(var1.getYaw(1.0F), var1.getPitch(1.0F));
      }
   }

   public Rpm0VAQxLVn7 getCurrentRotationPlan() {
      Rpm0VAQxLVn7 var1 = this.rotationPlanTaskProcessor.fetchActiveTaskValue();
      return var1 != null ? var1 : this.lastRotationPlan;
   }

   public float getFakeBodyYaw() {
      return this.fakeBodyYaw != null ? this.fakeBodyYaw : this.getFakeRotation().getYaw();
   }

   public AoE3L6jZfsNi4Co getCurrentAngle() {
      return this.currentAngle;
   }

   public void syncAfterFirstPersonRestore() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player == null) {
         this.reset();
      } else {
         AoE3L6jZfsNi4Co var2 = OFww0FhIhm17IKBU.cameraAngle();
         AoE3L6jZfsNi4Co var3 = this.OATHE92eQN(var2, this.currentAngle != null ? this.currentAngle : var2);
         this.currentAngle = var3;
         this.previousAngle = var3;
         this.fakeAngle = null;
         this.previousFakeAngle = null;
         this.fakeBodyYaw = null;
         this.previousFakeBodyYaw = null;
         this.returning = false;
         this.forcePacketRotationTicks = 0;
         this.useItemReturnPending = false;
      }
   }

   public AoE3L6jZfsNi4Co getPreviousFakeRotation() {
      return this.previousFakeAngle != null ? this.previousFakeAngle : this.getFakeRotation();
   }

   public boolean isFreeCorrectionActive() {
      Rpm0VAQxLVn7 var1 = this.getCurrentRotationPlan();
      return this.isMoveCorrectionActive() && var1 != null && var1.isFreeCorrection();
   }

   public boolean gEsOAqP64pWr() {
      return this.currentAngle != null
         || this.fakeAngle != null
         || this.previousAngle != null
         || this.previousFakeAngle != null
         || this.lastRotationPlan != null
         || this.returning
         || this.useItemReturnPending;
   }

   public AoE3L6jZfsNi4Co getServerAngle() {
      return this.serverAngle;
   }

   public void rotateTo(AoE3L6jZfsNi4Co var1, muAcguSsgkLoLygyj var2, DC4uNG7wp8kfVyE3 var3, Module var4) {
      this.rotateTo(var2.createRotationPlan(var1, var1.toVector(), null, 1), var3, var4);
   }

   public float getPreviousFakeBodyYaw() {
      return this.previousFakeBodyYaw != null ? this.previousFakeBodyYaw : this.getFakeBodyYaw();
   }

   public void restoreVanillaLook() {
      this.reset();
      this.ZIlT1cglRW();
   }

   public void XsFAcN2e(MinecraftClient var1) {
      Rpm0VAQxLVn7 var2 = this.getCurrentRotationPlan();
      if (var2 != null) {
         AoE3L6jZfsNi4Co var3 = new AoE3L6jZfsNi4Co(var1.player.getYaw(), var1.player.getPitch());
         if (this.returning && this.currentAngle != null && computeRotationDifference(this.currentAngle, var3) < 1.0) {
            this.restoreVanillaLook();
         } else {
            if (this.lastRotationPlan != null) {
               double var4 = computeRotationDifference(this.serverAngle, var3);
               if (var2.getTicksUntilReset() <= this.rotationPlanTaskProcessor.tickCounter() && var4 < 1.0) {
                  var1.player.setYaw(this.getRotation().getYaw());
                  var1.player.setPitch(this.getRotation().getPitch());
                  this.setRotation(null);
                  this.setFakeRotation(null);
                  this.lastRotationPlan = null;
                  this.rotationPlanTaskProcessor.clear();
                  this.returning = false;
                  this.useItemReturnPending = false;
                  return;
               }
            }

            AoE3L6jZfsNi4Co var6 = this.currentAngle != null ? this.currentAngle : var3;
            AoE3L6jZfsNi4Co var5 = var2.nextRotation(var6, this.rotationPlanTaskProcessor.fetchActiveTaskValue() == null).adjustSensitivity();
            this.setRotation(var5);
            this.lastRotationPlan = var2;
            this.rotationPlanTaskProcessor.tick(1);
         }
      }
   }

   public void rotateTo(Rpm0VAQxLVn7 var1, DC4uNG7wp8kfVyE3 var2, Module var3) {
      this.returning = false;
      this.useItemReturnPending = false;
      this.rotationRequestedThisTick = true;
      this.rotationPlanTaskProcessor.addTask(new NLeYiepwfwkqZY<>(1, var2.getPriority(), var3, var1));
   }

   public AoE3L6jZfsNi4Co getFakeAngle() {
      return this.fakeAngle;
   }

   public AoE3L6jZfsNi4Co getFakeRotation() {
      if (this.fakeAngle != null) {
         return this.fakeAngle;
      } else {
         return this.currentAngle != null ? this.currentAngle : (this.previousAngle != null ? this.previousAngle : OFww0FhIhm17IKBU.cameraAngle());
      }
   }

   @F2Bz9ynN4nZas
   public void uVcSErUJhyTo(ZOX2RenmmALXKWoHR var1) {
      if (this.isMoveCorrectionActive()) {
         var1.setVelocity(this.najYPBbRz(var1.getVelocity(), var1.getMovementInput(), var1.getSpeed()));
      }
   }

   public boolean shouldApplyPacketRotation() {
      return this.currentAngle != null || this.fakeAngle != null || this.forcePacketRotationTicks > 0 && this.previousAngle != null;
   }

   public float getPacketYaw() {
      return this.nLn9esgJn().getYaw();
   }

   public void setFakeRotation(AoE3L6jZfsNi4Co var1) {
      var1 = this.OATHE92eQN(var1, this.fakeAngle);
      if (var1 == null) {
         this.previousFakeAngle = null;
         this.fakeAngle = null;
         this.previousFakeBodyYaw = null;
         this.fakeBodyYaw = null;
      } else {
         this.previousFakeAngle = this.fakeAngle != null ? this.fakeAngle : var1;
         this.fakeAngle = var1;
         float var2 = var1.getYaw();
         if (this.fakeBodyYaw == null) {
            this.fakeBodyYaw = var2;
            this.previousFakeBodyYaw = var2;
         } else {
            this.previousFakeBodyYaw = this.fakeBodyYaw;
            float var3 = MathHelper.wrapDegrees(var2 - this.fakeBodyYaw);
            this.fakeBodyYaw = this.fakeBodyYaw + MathHelper.clamp(var3, -8.0F, 8.0F);
         }
      }
   }

   public Vec3d najYPBbRz(Vec3d var1, Vec3d var2, float var3) {
      if (this.currentAngle == null) {
         return var1;
      }

      double var4 = var2.lengthSquared();
      if (var4 < 1.0E-7) {
         return Vec3d.ZERO;
      }

      Vec3d var6 = (var4 > 1.0 ? var2.normalize() : var2).multiply(var3);
      float var7 = MathHelper.sin(this.currentAngle.getYaw() * (float) (Math.PI / 180.0));
      float var8 = MathHelper.cos(this.currentAngle.getYaw() * (float) (Math.PI / 180.0));
      return new Vec3d(var6.x * var8 - var6.z * var7, var6.y, var6.z * var8 + var6.x * var7);
   }

   public void rotateTo(lLHR8UMw5r var1, LivingEntity var2, int var3, muAcguSsgkLoLygyj var4, DC4uNG7wp8kfVyE3 var5, Module var6) {
      this.rotateTo(var4.createRotationPlan(var1.getAngle(), var1.getVec(), var2, var3), var5, var6);
   }

   public void tick(MinecraftClient var1) {
      if (var1 != null && var1.player != null && var1.world != null) {
         if (this.forcePacketRotationTicks > 0) {
            this.forcePacketRotationTicks--;
         }

         this.rotationRequestedThisTick = false;
         this.queuedRotationTaskThisTick = false;
         SEM94wVxyfftRmvERT.postEvent(new Gx3VqTGaVlt(iSrxRwNm36.PRE));
         this.queuedRotationTaskThisTick = this.rotationPlanTaskProcessor.fetchActiveTaskValue() != null;
         this.XsFAcN2e(var1);
         SEM94wVxyfftRmvERT.postEvent(new Gx3VqTGaVlt(iSrxRwNm36.POST));
         if (this.useItemReturnPending && !this.shouldDelayUseAction()) {
            this.useItemReturnPending = false;
         }

         if (!this.GSvabAZVpDt() && this.gEsOAqP64pWr()) {
            this.staleInactiveTicks++;
            if (this.staleInactiveTicks >= 6) {
               this.KyoILLL();
               return;
            }
         } else {
            this.staleInactiveTicks = 0;
         }
      } else {
         this.reset();
      }
   }

   public static float computeAngleDifference(float var0, float var1) {
      return MathHelper.wrapDegrees(var0 - var1);
   }

   public AoE3L6jZfsNi4Co getRotation() {
      return this.currentAngle != null ? this.currentAngle : OFww0FhIhm17IKBU.cameraAngle();
   }

   public static double computeRotationDifference(AoE3L6jZfsNi4Co var0, AoE3L6jZfsNi4Co var1) {
      return Math.hypot(Math.abs(computeAngleDifference(var0.getYaw(), var1.getYaw())), Math.abs(var0.getPitch() - var1.getPitch()));
   }

   @F2Bz9ynN4nZas
   public void zxIJLU(YTg1JxEMt7 var1) {
      if (!var1.isCancelled()) {
         if (var1.isSend()) {
            if (var1.getPacket() instanceof PlayerMoveC2SPacket var4) {
               this.onMovePacket(var4);
            }
         } else {
            if (var1.getPacket() instanceof PlayerPositionLookS2CPacket var2) {
               this.onPlayerPosition(var2);
            }
         }
      }
   }

   public void startReturningForUse() {
      this.useItemReturnPending = true;
      this.R9ADg1(USE_ITEM_RETURN_SMOOTH);
   }

   public void rotateTo(AoE3L6jZfsNi4Co var1, int var2, muAcguSsgkLoLygyj var3, DC4uNG7wp8kfVyE3 var4, Module var5) {
      this.rotateTo(var3.createRotationPlan(var1, var1.toVector(), null, var2), var4, var5);
   }

   public void applyPlayerRotation(MinecraftClient var1) {
      if (var1 != null && var1.player != null && this.currentAngle != null) {
         var1.player.setYaw(this.currentAngle.getYaw());
         var1.player.setPitch(this.currentAngle.getPitch());
         var1.player.setHeadYaw(this.currentAngle.getYaw());
         var1.player.setBodyYaw(this.currentAngle.getYaw());
      }
   }

   @F2Bz9ynN4nZas
   public void UgjZN8ffIS(FKPigiXjLUwOf0 var1) {
      this.tick(var1.getClient());
   }
}
