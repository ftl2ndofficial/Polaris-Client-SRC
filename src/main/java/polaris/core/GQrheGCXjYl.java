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


import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.entity.EntityPose;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import polaris.mixin.accessor.LivingEntityAccessor;

@VaQXV
@dtp3NYrM8Z
@esYAbDw
public class GQrheGCXjYl implements MinecraftInstance {
   public final HoHb6zipGTKw attackTimer;
   public int lastShieldReleaseTick;
   public int count;
   public int tickCounter;
   public final aUTu7tpddBsgFE clickScheduler;
   public long nextAttackDelayMs = 550L;
   public int shieldSuppressedUntilTick;
   public final AdfLVWlvx7r0EOZ shieldSwapExecutor;
   public boolean waitingForPostReleaseTick;
   public static final long CRIT_STARTUP_HOLD_MS = 450L;

   public GQrheGCXjYl() {
      this.attackTimer = new HoHb6zipGTKw();
      this.clickScheduler = new aUTu7tpddBsgFE();
      this.shieldSwapExecutor = new AdfLVWlvx7r0EOZ();
      this.count = 0;
      this.tickCounter = 0;
      this.shieldSuppressedUntilTick = -1;
      this.lastShieldReleaseTick = -1;
      this.waitingForPostReleaseTick = false;
   }

   public boolean unpressShield() {
      return false;
   }

   public boolean NShrmo(uHCDBhbPoH var1) {
      boolean var2 = sMogy9Rf9lD8m.isBoxInBlock(var1.boundingBox.expand(-0.001), Blocks.COBWEB);
      CriticalsModule var3 = CriticalsModule.getInstance();
      if (var3 != null && var3.isEnabled() && var2) {
         return !var1.onGround || var2 || var1.fallDistance > 0.001F;
      }

      if (var1.onGround || this.Absabzm(var1)) {
         return false;
      }

      if (this.EGqaSpckY9(var1)) {
         return true;
      }

      boolean var4 = var1.fallDistance > this.WaeeGie(var1, false);
      boolean var5 = var1.velocity.y < this.byMLiVb64yNb(var1, false);
      return !var1.onGround && var4 && var5;
   }

   public int XZarSVoVoR(uHCDBhbPoH var1) {
      int var2 = 0;
      if (this.PMXbwK6RhL(var1, 0.72, 0.0)) {
         var2++;
      }

      if (this.PMXbwK6RhL(var1, -0.72, 0.0)) {
         var2++;
      }

      if (this.PMXbwK6RhL(var1, 0.0, 0.72)) {
         var2++;
      }

      if (this.PMXbwK6RhL(var1, 0.0, -0.72)) {
         var2++;
      }

      return var2;
   }

   public boolean preAttackEntity(dfXqvxoeXrTPX var1) {
      return true;
   }

   public boolean DMwpMMFHybD(float var1) {
      return mc.player != null && mc.player.getAttackCooldownProgress(var1) > 0.88F;
   }

   public boolean xw2iMFhN(uHCDBhbPoH var1) {
      return !var1.onGround && var1.velocity.y <= -0.01 && !this.Absabzm(var1);
   }

   public float WaeeGie(uHCDBhbPoH var1, boolean var2) {
      float var3 = var2 ? 0.01F : 0.03F;
      if (this.zvp4JW0(var1)) {
         var3 = Math.min(var3, var2 ? 0.008F : 0.012F);
      }

      if (var1.horizontalCollision) {
         var3 = Math.min(var3, 0.012F);
      }

      return var3;
   }

   public void attackEntity(dfXqvxoeXrTPX var1) {
      mc.interactionManager.attackEntity(mc.player, var1.getTarget());
      mc.player.swingHand(Hand.MAIN_HAND);
      this.attackTimer.reset();
      this.count++;
      if (this.kQfR70IeMoLC(var1)) {
         this.nextAttackDelayMs = (long)iskoiM4Y9z.getRandom(500.0F, 600.0F);
      }

      if (var1 != null && var1.getAimMode() != null && "FunTime".equals(var1.getAimMode().getValue())) {
         pC1LttxlWygQ05e9jv var2 = pC1LttxlWygQ05e9jv.getInstance();
         var2.updateLastAttackTime();
         var2.hitContentQueue();
      }
   }

   public boolean tHsVSLDpU(dfXqvxoeXrTPX var1) {
      return this.kQfR70IeMoLC(var1) && this.count > 0 && !this.attackTimer.finished(this.nextAttackDelayMs);
   }

   public void resetPendingState() {
      if (this.shieldSwapExecutor.isRunning()) {
         this.shieldSwapExecutor.cancel();
      }

      this.shieldSuppressedUntilTick = -1;
      this.lastShieldReleaseTick = -1;
      this.waitingForPostReleaseTick = false;
   }

   public void onUsingItem(pubVYsknFXwG8qcRLk var1) {
   }

   public boolean pIWqDj() {
      if (mc.player == null) {
         return false;
      } else if (mc.options.jumpKey.isPressed()) {
         return true;
      } else {
         LivingEntityAccessor var1 = (LivingEntityAccessor)mc.player;
         if (var1.cataclysm$isJumping()) {
            return true;
         } else {
            return var1.cataclysm$getJumpingCooldown() > 0 && !mc.player.isOnGround()
               ? true
               : !mc.player.isOnGround() && mc.player.getVelocity().y > 0.08;
         }
      }
   }

   public boolean opmxMo0iJ(dfXqvxoeXrTPX var1, uHCDBhbPoH var2) {
      if (mc.player == null || var1 == null || var2 == null || var1.getTarget() == null) {
         return false;
      }

      if (!this.HfCYAD4S(var2)) {
         return false;
      }

      boolean var3 = var2.horizontalCollision || this.MByRBII(var2) || this.XZarSVoVoR(var2) >= 1;
      if (!var3) {
         return false;
      }

      double var4 = mc.player.distanceTo(var1.getTarget());
      return var4 <= Math.min(var1.getMaximumRange() + 0.35F, 2.35F);
   }

   public boolean lp9rMgcz(dfXqvxoeXrTPX var1) {
      if (var1 == null || !var1.isShouldUnPressShield()) {
         return false;
      } else if (this.waitingForPostReleaseTick) {
         return true;
      } else {
         return this.lastShieldReleaseTick == this.tickCounter ? true : this.HxsuoJY3i8bP();
      }
   }

   public boolean canCrit(dfXqvxoeXrTPX var1, int var2) {
      if (mc.player != null && mc.options != null && var1 != null) {
         if (mc.player.isUsingItem() && mc.player.getActiveItem().getItem() != Items.SHIELD && var1.isEatAndAttack()) {
            return false;
         } else if (!this.clickScheduler.isCooldownComplete(var1.isTpsSync(), var2)) {
            return false;
         } else if (var1.isOnlyCritical() && !this.DMwpMMFHybD(var2)) {
            return false;
         } else {
            uHCDBhbPoH var3 = uHCDBhbPoH.simulateLocalPlayer(var2);
            if (!var1.isOnlyCritical()) {
               return true;
            } else if (this.sIgjMZYewxK(var3)) {
               return true;
            } else if (this.aAcTTMf(var3)) {
               return true;
            } else {
               boolean var4 = this.HfCYAD4S(var3);
               boolean var5 = this.pgzt9yhNOi();
               boolean var6 = var5 && this.pIWqDj();
               boolean var7 = this.JRLHaNGQ(var3);
               if (this.YaZfWTvWypB(var3, var5, var6)) {
                  return false;
               } else if (var5 && !var6 && !var7) {
                  return !var4;
               } else if (var7) {
                  return true;
               } else {
                  return var4 ? this.aFIRjCBtzxR(var3) : this.Jif0rcWogAe(var3, var2);
               }
            }
         }
      } else {
         return false;
      }
   }

   public boolean GtUseMOJnY6s(dfXqvxoeXrTPX var1) {
      return AuraModule.target != null
         && AuraModule.target.isGliding()
         && mc.player.isGliding()
         && ElytratargetModule.getInstance() != null
         && ElytratargetModule.getInstance().isEnabled();
   }

   public boolean HxsuoJY3i8bP() {
      if (mc.player != null && mc.interactionManager != null) {
         if (mc.player.isUsingItem() && !mc.player.getActiveItem().isEmpty() && mc.player.getActiveItem().getItem() == Items.SHIELD) {
            mc.interactionManager.stopUsingItem(mc.player);
            mc.player.clearActiveItem();
            this.lastShieldReleaseTick = this.tickCounter;
            this.shieldSuppressedUntilTick = this.tickCounter;
            this.waitingForPostReleaseTick = true;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean sIgjMZYewxK(uHCDBhbPoH var1) {
      return var1.isFallFlying || var1.player.getAbilities().flying || mc.player.isGliding();
   }

   public boolean MByRBII(uHCDBhbPoH var1) {
      if (mc.world != null && var1 != null) {
         Box var2 = var1.boundingBox.expand(0.22, 0.0, 0.22).contract(1.0E-7);
         return !mc.world.isSpaceEmpty(var1.player, var2);
      } else {
         return false;
      }
   }

   public boolean PMXbwK6RhL(uHCDBhbPoH var1, double var2, double var4) {
      if (mc.world != null && var1 != null) {
         double var6 = var1.boundingBox.minY + 0.1;
         double var8 = Math.min(var1.boundingBox.maxY - 0.1, var1.boundingBox.minY + 0.95);
         return this.jKNTIFDVfkHI(BlockPos.ofFloored(var1.pos.x + var2, var6, var1.pos.z + var4))
            || this.jKNTIFDVfkHI(BlockPos.ofFloored(var1.pos.x + var2, var8, var1.pos.z + var4));
      } else {
         return false;
      }
   }

   public boolean shouldCancelUseItemOn() {
      return this.waitingForPostReleaseTick;
   }

   public Slot NIju3vxrsB() {
      for (int var1 = 9; var1 <= 35; var1++) {
         Slot var2 = mc.player.playerScreenHandler.getSlot(var1);
         if (var2 != null && !var2.getStack().isEmpty() && var2.getStack().getItem() instanceof AxeItem) {
            return var2;
         }
      }

      return null;
   }

   public boolean Jif0rcWogAe(uHCDBhbPoH var1, int var2) {
      if (var1.onGround || this.Absabzm(var1)) {
         return false;
      }

      if (this.EGqaSpckY9(var1)) {
         return true;
      }

      boolean var3 = var1.fallDistance > this.WaeeGie(var1, false);
      boolean var4 = var1.velocity.y < this.byMLiVb64yNb(var1, false);
      boolean var5 = var2 > 0 ? !uHCDBhbPoH.simulateLocalPlayer(var2).onGround : !var1.onGround;
      return var3 && var4 && var5;
   }

   public boolean I0GfhDYMDJ(dfXqvxoeXrTPX var1) {
      Vec3d var2 = var1.getTarget().getVelocity();
      float var3 = 0.0F;
      ElytratargetModule var4 = ElytratargetModule.getInstance();
      if (ElytratargetModule.shouldElytraTarget && var4 != null) {
         var3 = var4.getForward();
      }

      Vec3d var5 = var1.getTarget().getEntityPos().add(var2.multiply(var3));
      Box var6 = new Box(
         var5.x - var1.getTarget().getWidth() / 2.0F,
         var5.y,
         var5.z - var1.getTarget().getWidth() / 2.0F,
         var5.x + var1.getTarget().getWidth() / 2.0F,
         var5.y + var1.getTarget().getHeight(),
         var5.z + var1.getTarget().getWidth() / 2.0F
      );
      Vec3d var7 = mc.player.getEyePos();
      Vec3d var8 = RotationManager.INSTANCE.getRotation().toVector();
      return var6.raycast(var7, var7.add(var8.multiply(var1.getMaximumRange()))).isPresent();
   }

   public void handleTriggerAttack(dfXqvxoeXrTPX var1, Fb82VLQO034WeatV var2) {
      if (var2 != null && var1 != null && var1.getTarget() != null && var1.getTarget().isAlive()) {
         if (this.attackTimer.finished(var2.getAttackDelayMs())) {
            if (!this.k2zAqfftH(var1, var2, 1) || this.preAttackEntity(var1)) {
               boolean var3 = HntqhStC9KtpO.rayTrace(var1);
               if (var3 && this.k2zAqfftH(var1, var2, 0)) {
                  if (this.lp9rMgcz(var1)) {
                     return;
                  }

                  if (!var2.shouldPassHitChance()) {
                     return;
                  }

                  if (var2.isResetSprintLegit()) {
                     this.Wc1oUBNGQI();
                  }

                  this.attackEntity(var1);
               }
            }
         }
      }
   }

   public boolean oBxYgJ9gx(dfXqvxoeXrTPX var1) {
      return var1 != null && var1.isOnlyCritical() && mc.currentScreen != null && mc.player != null && !mc.player.isSwimming();
   }

   public double byMLiVb64yNb(uHCDBhbPoH var1, boolean var2) {
      double var3 = var2 ? -0.02 : -0.03;
      if (this.zvp4JW0(var1)) {
         var3 = Math.max(var3, var2 ? -0.012 : -0.018);
      }

      if (var1.horizontalCollision) {
         var3 = Math.max(var3, -0.015);
      }

      return var3;
   }

   public boolean zvp4JW0(uHCDBhbPoH var1) {
      return mc.player != null && mc.player.hurtTime > 0 || var1.hasStatusEffect(StatusEffects.SLOWNESS);
   }

   public void onPacket(YTg1JxEMt7 var1) {
      if (var1.isSend()) {
         Packet var2 = var1.getPacket();
         if (var2 instanceof HandSwingC2SPacket || var2 instanceof UpdateSelectedSlotC2SPacket) {
            this.clickScheduler.recalculate();
         } else if (!(var2 instanceof PlayerMoveC2SPacket) && !(var2 instanceof ClientTickEndC2SPacket)) {
            if (var2 instanceof PlayerInteractEntityC2SPacket var3 && this.waitingForPostReleaseTick && this.EE96eFgX(var3)) {
               var1.cancel();
            }
         } else {
            this.waitingForPostReleaseTick = false;
         }
      }
   }

   public boolean aFIRjCBtzxR(uHCDBhbPoH var1) {
      if (this.EGqaSpckY9(var1)) {
         return true;
      }

      float var2 = this.WaeeGie(var1, true);
      double var3 = this.byMLiVb64yNb(var1, true);
      if (var1.horizontalCollision || this.MByRBII(var1)) {
         var2 = Math.min(var2, 0.004F);
         var3 = Math.max(var3, -0.01);
      }

      return !var1.onGround && var1.fallDistance > var2 && var1.velocity.y < var3;
   }

   public boolean HfCYAD4S(uHCDBhbPoH var1) {
      return !sMogy9Rf9lD8m.canChangeIntoPose(EntityPose.STANDING, var1.pos) || var1.horizontalCollision || this.MByRBII(var1) || this.XZarSVoVoR(var1) >= 2;
   }

   public HoHb6zipGTKw getAttackTimer() {
      return this.attackTimer;
   }

   public boolean EE96eFgX(PlayerInteractEntityC2SPacket var1) {
      final boolean[] var2 = new boolean[]{false};
      var1.handle(new Handler() {
         public void interact(Hand var1) {
            var2[0] = true;
         }

         public void attack() {
            var2[0] = false;
         }

         public void interactAt(Hand var1, Vec3d var2x) {
            var2[0] = true;
         }
      });
      return var2[0];
   }

   public boolean k2zAqfftH(dfXqvxoeXrTPX var1, Fb82VLQO034WeatV var2, int var3) {
      for (int var4 = 0; var4 <= var3; var4++) {
         if (this.aoqEq9mG(var1, var2, var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean SspOaie(uHCDBhbPoH var1, Fb82VLQO034WeatV var2, boolean var3, boolean var4) {
      if (var2 == null || !var2.isEnabled() || !var2.isOnlyCrits()) {
         return false;
      } else if (var3 && !var4) {
         return false;
      } else {
         long var5 = var2.getActivationTimeMs();
         if (var5 <= 0L || System.currentTimeMillis() - var5 > 450L) {
            return false;
         } else if (var1.onGround) {
            return false;
         } else {
            return var1.fallDistance > 0.0F ? false : var1.velocity.y > -0.03;
         }
      }
   }

   public void Wc1oUBNGQI() {
      if (mc.options != null) {
         mc.options.sprintKey.setPressed(false);
      }

      if (mc.player != null) {
         mc.player.setSprinting(false);
      }
   }

   public boolean shouldCancelEntityInteraction() {
      return this.waitingForPostReleaseTick;
   }

   public boolean pgzt9yhNOi() {
      AuraModule var1 = AuraModule.getInstance();
      return var1 != null && var1.isEnabled() && var1.getOnlyCriticals().getValue() && var1.getSmartCriticals().getValue();
   }

   public boolean aAcTTMf(uHCDBhbPoH var1) {
      return var1.hasStatusEffect(StatusEffects.BLINDNESS)
         || var1.hasStatusEffect(StatusEffects.LEVITATION)
         || sMogy9Rf9lD8m.isBoxInBlock(var1.boundingBox.expand(-0.001), Blocks.COBWEB)
         || var1.isSubmergedInWater()
         || var1.isInLava()
         || var1.isClimbing()
         || var1.player.getAbilities().flying;
   }

   public boolean shouldCancelShieldUse(Hand var1) {
      if (mc.player != null && var1 != null) {
         this.syncShieldState();
         return this.waitingForPostReleaseTick
            ? true
            : this.tickCounter <= this.shieldSuppressedUntilTick && mc.player.getStackInHand(var1).getItem() == Items.SHIELD;
      } else {
         return false;
      }
   }

   public boolean n115X7() {
      FreeCamModule var1 = FreeCamModule.getInstance();
      return var1 != null && var1.isEnabled();
   }

   public void syncShieldState() {
      if (mc.options == null || !mc.options.useKey.isPressed()) {
         this.shieldSuppressedUntilTick = -1;
      }
   }

   public void tick() {
      if (this.shieldSwapExecutor.isRunning()) {
         this.shieldSwapExecutor.tick();
      }

      this.tickCounter++;
      this.syncShieldState();
   }

   public boolean jKNTIFDVfkHI(BlockPos var1) {
      if (mc.world == null) {
         return false;
      }

      BlockState var2 = mc.world.getBlockState(var1);
      return !var2.isAir() && !var2.getCollisionShape(mc.world, var1).isEmpty();
   }

   public int REpGpUxF() {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = mc.player.getInventory().getStack(var1);
         if (!var2.isEmpty() && var2.getItem() instanceof AxeItem) {
            return var1;
         }
      }

      return -1;
   }

   public boolean kQfR70IeMoLC(dfXqvxoeXrTPX var1) {
      if (var1 != null && var1.getAimMode() != null) {
         String var2 = var1.getAimMode().getValue();
         return "SpookyTime".equals(var2) || "FunTime".equals(var2);
      } else {
         return false;
      }
   }

   public boolean YaZfWTvWypB(uHCDBhbPoH var1, boolean var2, boolean var3) {
      AuraModule var4 = AuraModule.getInstance();
      if (var4 == null || !var4.isEnabled() || !var4.getOnlyCriticals().getValue()) {
         return false;
      } else if (var2 && !var3) {
         return false;
      } else {
         long var5 = var4.getActivationTimeMs();
         if (var5 <= 0L || System.currentTimeMillis() - var5 > 450L) {
            return false;
         } else if (var1.onGround) {
            return false;
         } else {
            return var1.fallDistance > 0.0F ? false : var1.velocity.y > -0.03;
         }
      }
   }

   public void handleAttack(dfXqvxoeXrTPX var1) {
      if (this.canAttack(var1, 1)) {
         this.preAttackEntity(var1);
      }

      if (!this.GtUseMOJnY6s(var1) || this.I0GfhDYMDJ(var1)) {
         if (!this.tHsVSLDpU(var1)) {
            boolean var2 = HntqhStC9KtpO.rayTrace(var1);
            boolean var3 = mc.player.isSprinting();
            if (mc.player.isSwimming()) {
               var3 = false;
            }

            uHCDBhbPoH var4 = uHCDBhbPoH.simulateLocalPlayer(0);
            boolean var5 = var3 && this.opmxMo0iJ(var1, var4);
            boolean var6 = var3 && !var5;
            boolean var7 = this.canAttack(var1, 0);
            if (var2 && var7 && var6 && this.oBxYgJ9gx(var1)) {
               this.Wc1oUBNGQI();
               var6 = false;
            }

            if (var2 && var7 && !var6) {
               if (var1.isShouldUnPressShield() && this.waitingForPostReleaseTick) {
                  return;
               }

               if (var1.isShouldUnPressShield() && this.lastShieldReleaseTick == this.tickCounter) {
                  return;
               }

               if (var1.isShouldUnPressShield() && this.HxsuoJY3i8bP()) {
                  return;
               }

               this.attackEntity(var1);
            }
         }
      }
   }

   public boolean aoqEq9mG(dfXqvxoeXrTPX var1, Fb82VLQO034WeatV var2, int var3) {
      if (mc.player.isUsingItem() && !mc.player.getActiveItem().getItem().equals(Items.SHIELD) && var1.isEatAndAttack()) {
         return false;
      }

      if (!this.clickScheduler.isCooldownComplete(false, var3)) {
         return false;
      }

      if (var2.isOnlyCrits() && !this.DMwpMMFHybD(var3)) {
         return false;
      }

      uHCDBhbPoH var4 = uHCDBhbPoH.simulateLocalPlayer(var3);
      if (this.n115X7()) {
         return var2.isOnlyCrits() ? this.xw2iMFhN(var4) : true;
      }

      if (this.sIgjMZYewxK(var4)) {
         return true;
      }

      if (var2.isOnlyCrits()) {
         if (this.aAcTTMf(var4)) {
            return true;
         } else {
            boolean var5 = this.HfCYAD4S(var4);
            boolean var6 = this.JRLHaNGQ(var4);
            boolean var7 = var2.isSmartCritsEnabled();
            boolean var8 = var7 && this.pIWqDj();
            if (this.SspOaie(var4, var2, var7, var8)) {
               return false;
            } else if (var7 && !var8 && !var6) {
               return !var5;
            } else if (var6) {
               return true;
            } else {
               return var5 ? this.aFIRjCBtzxR(var4) : this.NShrmo(var4);
            }
         }
      } else {
         return true;
      }
   }

   public boolean EGqaSpckY9(uHCDBhbPoH var1) {
      return this.zvp4JW0(var1) && !var1.onGround && var1.fallDistance > 0.0F && var1.velocity.y < -0.01;
   }

   public boolean canAttack(dfXqvxoeXrTPX var1, int var2) {
      for (int var3 = 0; var3 <= var2; var3++) {
         if (this.canCrit(var1, var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean Absabzm(uHCDBhbPoH var1) {
      return var1.hasStatusEffect(StatusEffects.BLINDNESS)
         || var1.hasStatusEffect(StatusEffects.LEVITATION)
         || var1.isSubmergedInWater()
         || var1.isInLava()
         || var1.isClimbing()
         || var1.isSwimming
         || var1.isFallFlying
         || var1.player.getAbilities().flying;
   }

   public int getCount() {
      return this.count;
   }

   public boolean JRLHaNGQ(uHCDBhbPoH var1) {
      return var1.hasStatusEffect(StatusEffects.BLINDNESS) || var1.hasStatusEffect(StatusEffects.LEVITATION);
   }
}
