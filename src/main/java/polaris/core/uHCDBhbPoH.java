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


import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.block.LadderBlock;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.MathHelper;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluid;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos.Mutable;
import polaris.mixin.accessor.EntityAccessor;
import polaris.mixin.accessor.LivingEntityAccessor;

@esYAbDw
@dtp3NYrM8Z
public class uHCDBhbPoH implements e5WhkvM3jYLA, MinecraftInstance {
   public boolean isFallFlying;
   public boolean onGround;
   public boolean submergedInWater;
   public boolean horizontalCollision;
   public int simulatedTicks = 0;
   public Vec3d pos;
   public static final double STEP_HEIGHT = 0.5;
   public boolean clipLedged = false;
   public float pitch;
   public final Object2DoubleMap<TagKey<Fluid>> fluidHeight;
   public final c3dfV5AmE0KHwTinf input;
   public boolean sprinting;
   public boolean isJumping;
   public boolean verticalCollision;
   public Vec3d velocity;
   public Box boundingBox;
   public int jumpingCooldown;
   public boolean touchingWater;
   public float yaw;
   public boolean isSwimming;
   public final PlayerEntity player;
   public final HashSet<TagKey<Fluid>> submergedFluidTag;
   public float fallDistance;

   public uHCDBhbPoH(
      PlayerEntity var1,
      c3dfV5AmE0KHwTinf var2,
      Vec3d var3,
      Vec3d var4,
      Box var5,
      float var6,
      float var7,
      boolean var8,
      float var9,
      int var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      Object2DoubleMap<TagKey<Fluid>> var19,
      HashSet<TagKey<Fluid>> var20
   ) {
      this.player = var1;
      this.input = var2;
      this.pos = var3;
      this.velocity = var4;
      this.boundingBox = var5;
      this.yaw = var6;
      this.pitch = var7;
      this.sprinting = var8;
      this.fallDistance = var9;
      this.jumpingCooldown = var10;
      this.isJumping = var11;
      this.isFallFlying = var12;
      this.onGround = var13;
      this.horizontalCollision = var14;
      this.verticalCollision = var15;
      this.touchingWater = var16;
      this.isSwimming = var17;
      this.submergedInWater = var18;
      this.fluidHeight = var19;
      this.submergedFluidTag = var20;
   }

   public Vec3d r8bKsJcGCr(Vec3d var1) {
      if (var1.y <= 0.0 && this.OUHmLa()) {
         double var2 = var1.x;
         double var4 = var1.z;

         double var6;
         for (var6 = 0.05;
            var2 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(var2, -0.5, 0.0));
            var2 += var2 > 0.0 ? -var6 : var6
         ) {
            if (var2 < var6 && var2 >= -var6) {
               var2 = 0.0;
               break;
            }
         }

         while (var4 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(0.0, -0.5, var4))) {
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         while (var2 != 0.0 && var4 != 0.0 && this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(var2, -0.5, var4))) {
            var2 = var2 < var6 && var2 >= -var6 ? 0.0 : (var2 > 0.0 ? var2 - var6 : var2 + var6);
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         if (var1.x != var2 || var1.z != var4) {
            this.clipLedged = true;
         }

         if (this.shouldClipAtLedge()) {
            var1 = new Vec3d(var2, var1.y, var4);
         }
      }

      return var1;
   }

   public double mnkmBi(TagKey<Fluid> var1) {
      return this.fluidHeight.getDouble(var1);
   }

   public float NMkQP0nNf() {
      float var1 = 0.02F;
      return this.input.keyPresses.sprint() ? var1 + 0.006F : var1;
   }

   public float qVKzv7GAz(float var1) {
      return this.onGround ? this.VF4axhA() * (0.21600002F / (var1 * var1 * var1)) : this.NMkQP0nNf();
   }

   public float MkB0Mp3() {
      if (this.hasStatusEffect(StatusEffects.JUMP_BOOST)) {
         StatusEffectInstance var1 = this.qezJoMi(StatusEffects.JUMP_BOOST);
         return 0.1F * (var1.getAmplifier() + 1);
      } else {
         return 0.0F;
      }
   }

   public boolean OUHmLa() {
      return this.onGround
         || this.fallDistance < 0.5 && !this.player.getEntityWorld().isSpaceEmpty(this.player, this.boundingBox.offset(0.0, this.fallDistance - 0.5, 0.0));
   }

   public void Li9EGfPf() {
      this.fallDistance = 0.0F;
   }

   public StatusEffectInstance qezJoMi(RegistryEntry<StatusEffect> var1) {
      StatusEffectInstance var2 = this.player.getStatusEffect(var1);
      return var2 != null && var2.getDuration() >= this.simulatedTicks ? var2 : null;
   }

   public boolean KVg0QTXxo(Box var1) {
      return this.player.getEntityWorld().isSpaceEmpty(this.player, var1) && !this.player.getEntityWorld().containsFluid(var1);
   }

   public Vec3d NGZMmfG(float var1, float var2) {
      float var3 = (float)(var1 * Math.PI / 180.0);
      float var4 = (float)(-var2 * Math.PI / 180.0);
      float var5 = MathHelper.cos(var4);
      float var6 = MathHelper.sin(var4);
      float var7 = MathHelper.cos(var3);
      float var8 = MathHelper.sin(var3);
      return new Vec3d(var6 * var7, -var8, var5 * var7);
   }

   public boolean NPCOfIz() {
      Box var1 = this.boundingBox.expand(1.0);
      int var2 = MathHelper.floor(var1.minX);
      int var3 = MathHelper.ceil(var1.maxX);
      int var4 = MathHelper.floor(var1.minZ);
      int var5 = MathHelper.ceil(var1.maxZ);
      return !this.player.getEntityWorld().isRegionLoaded(var2, var4, var3, var5);
   }

   @Override
   public Vec3d pos() {
      return this.player.getEntityPos();
   }

   public uHCDBhbPoH clone() {
      return new uHCDBhbPoH(
         this.player,
         this.input,
         this.pos,
         this.velocity,
         this.boundingBox,
         this.yaw,
         this.pitch,
         this.sprinting,
         this.fallDistance,
         this.jumpingCooldown,
         this.isJumping,
         this.isFallFlying,
         this.onGround,
         this.horizontalCollision,
         this.verticalCollision,
         this.touchingWater,
         this.isSwimming,
         this.submergedInWater,
         new Object2DoubleArrayMap(this.fluidHeight),
         new HashSet<>(this.submergedFluidTag)
      );
   }

   public boolean shouldClipAtLedge() {
      return this.input.keyPresses.sneak() || this.input.forceSafeWalk;
   }

   public BlockPos posToBlockPos(Vec3d var1) {
      return new BlockPos(MathHelper.floor(var1.x), MathHelper.floor(var1.y), MathHelper.floor(var1.z));
   }

   public boolean isSubmergedInWater() {
      return this.submergedInWater && this.IWpaQcgn();
   }

   public void jump() {
      this.velocity = this.velocity.add(0.0, this.NqyORb2xur() - this.velocity.y, 0.0);
      if (this.YXopjdFaDqob()) {
         float var1 = (float)Math.toRadians(this.yaw);
         this.velocity = this.velocity.add(-MathHelper.sin(var1) * 0.2, 0.0, MathHelper.cos(var1) * 0.2);
      }
   }

   public static uHCDBhbPoH fromOtherPlayer(PlayerEntity var0, c3dfV5AmE0KHwTinf var1) {
      LivingEntityAccessor var2 = (LivingEntityAccessor)var0;
      EntityAccessor var3 = (EntityAccessor)var0;
      return new uHCDBhbPoH(
         var0,
         var1,
         var0.getEntityPos(),
         var0.getEntityPos().subtract(new Vec3d(var0.lastX, var0.lastY, var0.lastZ)),
         var0.getBoundingBox(),
         var0.getYaw(),
         var0.getPitch(),
         var0.isSprinting(),
         (float)var0.fallDistance,
         var2.cataclysm$getJumpingCooldown(),
         var2.cataclysm$isJumping(),
         var0.isGliding(),
         var0.isOnGround(),
         var3.cataclysm$isHorizontalCollision(),
         var3.cataclysm$isVerticalCollision(),
         var0.isTouchingWater(),
         var0.isSwimming(),
         var0.isSubmergedInWater(),
         new Object2DoubleArrayMap(var3.cataclysm$getFluidHeight()),
         new HashSet<>(var3.cataclysm$getSubmergedFluidTag())
      );
   }

   public void TgP5aLG() {
      if (this.isSwimming) {
         this.isSwimming = this.YXopjdFaDqob() && this.IWpaQcgn() && !this.player.hasVehicle();
      } else {
         this.isSwimming = this.YXopjdFaDqob()
            && this.isSubmergedInWater()
            && !this.player.hasVehicle()
            && this.player.getEntityWorld().getFluidState(this.posToBlockPos(this.pos)).isIn(FluidTags.WATER);
      }
   }

   public float NqyORb2xur() {
      return 0.42F * this.z5XZLleryD() + this.MkB0Mp3();
   }

   public boolean YXopjdFaDqob() {
      return this.sprinting;
   }

   public boolean hasStatusEffect(RegistryEntry<StatusEffect> var1) {
      StatusEffectInstance var2 = this.player.getStatusEffect(var1);
      return var2 != null && var2.getDuration() >= this.simulatedTicks;
   }

   public void JriGaQkxmAP(Vec3d var1) {
      Vec3d var2 = var1;
      var2 = this.r8bKsJcGCr(var2);
      Vec3d var3 = this.oxeVcGBEU1(var2);
      if (var3.lengthSquared() > 1.0E-7) {
         this.pos = this.pos.add(var3);
         this.boundingBox = this.player.getDimensions(this.player.getPose()).getBoxAt(this.pos);
      }

      boolean var4 = !MathHelper.approximatelyEquals(var1.x, var3.x);
      boolean var5 = !MathHelper.approximatelyEquals(var1.z, var3.z);
      this.horizontalCollision = var4 || var5;
      this.verticalCollision = var1.y != var3.y;
      this.onGround = this.verticalCollision && var1.y < 0.0;
      if (!this.IWpaQcgn()) {
         this.ytYUUWXY2boO();
      }

      if (this.onGround) {
         this.Li9EGfPf();
      } else if (var1.y < 0.0) {
         this.fallDistance = this.fallDistance - (float)var1.y;
      }

      Vec3d var6 = this.velocity;
      if (this.horizontalCollision || this.verticalCollision) {
         this.velocity = new Vec3d(var4 ? 0.0 : var6.x, this.onGround ? 0.0 : var6.y, var5 ? 0.0 : var6.z);
      }
   }

   public boolean isClimbing() {
      BlockPos var1 = this.posToBlockPos(this.pos);
      BlockState var2 = this.getState(var1);
      return var2.isIn(BlockTags.CLIMBABLE) ? true : var2.getBlock() instanceof TrapdoorBlock && this.wsRIEOV3mrO(var1, var2);
   }

   public float z5XZLleryD() {
      float var1 = 0.0F;
      Block var2 = this.getState(this.posToBlockPos(this.pos)).getBlock();
      if (var2 != null) {
         var1 = var2.getJumpVelocityMultiplier();
      }

      float var3 = 0.0F;
      Block var4 = this.getState(this.NLMbxYzko()).getBlock();
      if (var4 != null) {
         var3 = var4.getJumpVelocityMultiplier();
      }

      return var1 == 1.0F ? var3 : var1;
   }

   public static uHCDBhbPoH fromClientPlayer(c3dfV5AmE0KHwTinf var0) {
      ClientPlayerEntity var1 = mc.player;
      LivingEntityAccessor var2 = (LivingEntityAccessor)var1;
      EntityAccessor var3 = (EntityAccessor)var1;
      return new uHCDBhbPoH(
         var1,
         var0,
         var1.getEntityPos(),
         var1.getVelocity(),
         var1.getBoundingBox(),
         var1.getYaw(),
         var1.getPitch(),
         var1.isSprinting(),
         (float)var1.fallDistance,
         var2.cataclysm$getJumpingCooldown(),
         var2.cataclysm$isJumping(),
         var1.isGliding(),
         var1.isOnGround(),
         var3.cataclysm$isHorizontalCollision(),
         var3.cataclysm$isVerticalCollision(),
         var1.isTouchingWater(),
         var1.isSwimming(),
         var1.isSubmergedInWater(),
         new Object2DoubleArrayMap(var3.cataclysm$getFluidHeight()),
         new HashSet<>(var3.cataclysm$getSubmergedFluidTag())
      );
   }

   public double mU0oMySt() {
      return this.player.getStandingEyeHeight() < 0.4 ? 0.0 : 0.4;
   }

   public boolean wsRIEOV3mrO(BlockPos var1, BlockState var2) {
      if (!(Boolean)var2.get(TrapdoorBlock.OPEN)) {
         return false;
      }

      BlockState var3 = this.player.getEntityWorld().getBlockState(var1.down());
      return var3.isOf(Blocks.LADDER)
         && ((Direction)var3.get(LadderBlock.FACING)).equals(var2.get(TrapdoorBlock.FACING));
   }

   public void IdUM1Qcspg(Vec3d var1) {
      if (this.isSwimming && !this.player.hasVehicle()) {
         double var2 = this.kbuZyPQe().y;
         double var4 = var2 < -0.2 ? 0.085 : 0.06;
         BlockPos var6 = new BlockPos(
            MathHelper.floor(this.pos.x),
            MathHelper.floor(this.pos.y + 1.0 - 0.1),
            MathHelper.floor(this.pos.z)
         );
         if (var2 <= 0.0 || this.input.keyPresses.jump() || !this.player.getEntityWorld().getBlockState(var6).getFluidState().isEmpty()) {
            this.velocity = this.velocity.add(0.0, (var2 - this.velocity.y) * var4, 0.0);
         }
      }

      double var19 = this.velocity.y;
      double var20 = 0.08;
      boolean var21 = this.velocity.y <= 0.0;
      if (this.velocity.y <= 0.0 && this.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
         var20 = 0.01;
         this.Li9EGfPf();
      }

      if (this.IWpaQcgn() && this.player.shouldSwimInFluids()) {
         double var25 = this.pos.y;
         float var28 = this.YXopjdFaDqob() ? 0.9F : 0.8F;
         float var30 = 0.02F;
         float var32 = (float)this.getAttributeValue(EntityAttributes.WATER_MOVEMENT_EFFICIENCY);
         if (!this.onGround) {
            var32 *= 0.5F;
         }

         if (var32 > 0.0F) {
            var28 += (0.54600006F - var28) * var32 / 3.0F;
            var30 += (this.VF4axhA() - var30) * var32 / 3.0F;
         }

         if (this.hasStatusEffect(StatusEffects.DOLPHINS_GRACE)) {
            var28 = 0.96F;
         }

         this.Lx59AKYqFiqC(var30, var1);
         this.JriGaQkxmAP(this.velocity);
         Vec3d var33 = this.velocity;
         if (this.horizontalCollision && this.isClimbing()) {
            var33 = new Vec3d(var33.x, 0.2, var33.z);
         }

         this.velocity = var33.multiply(var28, 0.8, var28);
         Vec3d var34 = this.player.applyFluidMovingSpeed(var20, var21, this.velocity);
         this.velocity = var34;
         if (this.horizontalCollision && this.wNZHvHfzAeR(var34.x, var34.y + 0.6 - this.pos.y + var25, var34.z)) {
            this.velocity = new Vec3d(var34.x, 0.3, var34.z);
         }
      } else if (this.isInLava() && this.player.shouldSwimInFluids()) {
         double var24 = this.pos.y;
         this.Lx59AKYqFiqC(0.02F, var1);
         this.JriGaQkxmAP(this.velocity);
         if (this.mnkmBi(FluidTags.LAVA) <= this.mU0oMySt()) {
            this.velocity = this.velocity.multiply(0.5, 0.8, 0.5);
            this.velocity = this.player.applyFluidMovingSpeed(var20, var21, this.velocity);
         } else {
            this.velocity = this.velocity.multiply(0.5);
         }

         if (!this.player.hasNoGravity()) {
            this.velocity = this.velocity.add(0.0, -var20 / 4.0, 0.0);
         }

         if (this.horizontalCollision
            && this.wNZHvHfzAeR(this.velocity.x, this.velocity.y + 0.6 - this.pos.y + var24, this.velocity.z)) {
            this.velocity = new Vec3d(this.velocity.x, 0.3, this.velocity.z);
         }
      } else if (this.isFallFlying) {
         Vec3d var9 = this.velocity;
         if (var9.y > -0.5) {
            this.fallDistance = 1.0F;
         }

         Vec3d var10 = this.kbuZyPQe();
         float var11 = this.pitch * (float) (Math.PI / 180.0);
         double var12 = Math.sqrt(var10.x * var10.x + var10.z * var10.z);
         double var14 = this.velocity.horizontalLength();
         double var16 = var10.length();
         float var18 = MathHelper.cos(var11);
         var18 = (float)(var18 * (var18 * Math.min(1.0, var16 / 0.4)));
         var9 = this.velocity.add(0.0, var20 * (-1.0 + var18 * 0.75), 0.0);
         if (var9.y < 0.0 && var12 > 0.0) {
            double var7 = var9.y * -0.1 * var18;
            var9 = var9.add(var10.x * var7 / var12, var7, var10.z * var7 / var12);
         }

         if (var11 < 0.0F && var12 > 0.0) {
            double var22 = var14 * -MathHelper.sin(var11) * 0.04;
            var9 = var9.add(-var10.x * var22 / var12, var22 * 3.2, -var10.z * var22 / var12);
         }

         if (var12 > 0.0) {
            var9 = var9.add((var10.x / var12 * var14 - var9.x) * 0.1, 0.0, (var10.z / var12 * var14 - var9.z) * 0.1);
         }

         this.velocity = var9.multiply(0.99, 0.98, 0.99);
         this.JriGaQkxmAP(this.velocity);
      } else {
         BlockPos var23 = this.NLMbxYzko();
         float var8 = this.player.getEntityWorld().getBlockState(var23).getBlock().getSlipperiness();
         float var27 = this.onGround ? var8 * 0.91F : 0.91F;
         Vec3d var29 = this.AoaFEz(var1, var8);
         double var31 = var29.y;
         if (this.hasStatusEffect(StatusEffects.LEVITATION)) {
            StatusEffectInstance var13 = this.qezJoMi(StatusEffects.LEVITATION);
            if (var13 != null) {
               var31 += (0.05 * (var13.getAmplifier() + 1) - var29.y) * 0.2;
            }
         } else if (this.player.getEntityWorld().isClient() && !this.player.getEntityWorld().isChunkLoaded(var23)) {
            var31 = this.pos.y > this.player.getEntityWorld().getBottomY() ? -0.1 : 0.0;
         } else if (!this.player.hasNoGravity()) {
            var31 -= var20;
         }

         if (this.player.hasNoDrag()) {
            this.velocity = new Vec3d(var29.x, var31, var29.z);
         } else {
            this.velocity = new Vec3d(var29.x * var27, var31 * 0.98F, var29.z * var27);
         }
      }

      if (this.player.getAbilities().flying && !this.player.hasVehicle()) {
         this.velocity = new Vec3d(this.velocity.x, var19 * 0.6, this.velocity.z);
         this.Li9EGfPf();
      }
   }

   public static uHCDBhbPoH simulateOtherPlayer(PlayerEntity var0, int var1) {
      uHCDBhbPoH var2 = fromOtherPlayer(var0, c3dfV5AmE0KHwTinf.guessInput(var0));

      for (int var3 = 0; var3 < var1; var3++) {
         var2.tick();
      }

      return var2;
   }

   public BlockPos NLMbxYzko() {
      return BlockPos.ofFloored(this.pos.x, this.boundingBox.minY - 0.5000001, this.pos.z);
   }

   public Vec3d AoaFEz(Vec3d var1, float var2) {
      this.Lx59AKYqFiqC(this.qVKzv7GAz(var2), var1);
      this.velocity = this.x5SGXnhC1li(this.velocity);
      this.JriGaQkxmAP(this.velocity);
      Vec3d var3 = this.velocity;
      BlockPos var4 = this.posToBlockPos(this.pos);
      BlockState var5 = this.getState(var4);
      if ((this.horizontalCollision || this.isJumping)
         && (this.isClimbing() || var5 != null && var5.isOf(Blocks.POWDER_SNOW) && PowderSnowBlock.canWalkOnPowderSnow(this.player))) {
         var3 = new Vec3d(var3.x, 0.2, var3.z);
      }

      return var3;
   }

   public boolean wNZHvHfzAeR(double var1, double var3, double var5) {
      return this.KVg0QTXxo(this.boundingBox.offset(var1, var3, var5));
   }

   public static Vec3d RxVbKxxd(Vec3d var0, float var1, float var2) {
      double var3 = var0.lengthSquared();
      if (var3 < 1.0E-7) {
         return Vec3d.ZERO;
      }

      Vec3d var5 = var3 > 1.0 ? var0.normalize() : var0;
      Vec3d var6 = var5.multiply(var1);
      float var7 = var2 * (float) (Math.PI / 180.0);
      float var8 = MathHelper.sin(var7);
      float var9 = MathHelper.cos(var7);
      return new Vec3d(var6.x * var9 - var6.z * var8, var6.y, var6.z * var9 + var6.x * var8);
   }

   public Vec3d oxeVcGBEU1(Vec3d var1) {
      Box var2 = new Box(-0.3, 0.0, -0.3, 0.3, 1.8, 0.3).offset(this.pos);
      List var3 = Collections.emptyList();
      Vec3d var4;
      if (var1.lengthSquared() == 0.0) {
         var4 = var1;
      } else {
         var4 = Entity.adjustMovementForCollisions(this.player, var1, var2, this.player.getEntityWorld(), var3);
      }

      boolean var5 = var1.x != var4.x;
      boolean var6 = var1.y != var4.y;
      boolean var7 = var1.z != var4.z;
      boolean var8 = this.onGround || var6 && var1.y < 0.0;
      if (this.player.getStepHeight() > 0.0F && var8 && (var5 || var7)) {
         Vec3d var9 = Entity.adjustMovementForCollisions(
            this.player, new Vec3d(var1.x, this.player.getStepHeight(), var1.z), var2, this.player.getEntityWorld(), var3
         );
         Vec3d var10 = Entity.adjustMovementForCollisions(
            this.player,
            new Vec3d(0.0, this.player.getStepHeight(), 0.0),
            var2.stretch(var1.x, 0.0, var1.z),
            this.player.getEntityWorld(),
            var3
         );
         Vec3d var11 = Entity.adjustMovementForCollisions(
               this.player, new Vec3d(var1.x, 0.0, var1.z), var2.offset(var10), this.player.getEntityWorld(), var3
            )
            .add(var10);
         if (var10.y < this.player.getStepHeight() && var11.horizontalLengthSquared() > var9.horizontalLengthSquared()) {
            var9 = var11;
         }

         if (var9.horizontalLengthSquared() > var4.horizontalLengthSquared()) {
            return var9.add(
               Entity.adjustMovementForCollisions(
                  this.player, new Vec3d(0.0, -var9.y + var1.y, 0.0), var2.offset(var9), this.player.getEntityWorld(), var3
               )
            );
         }
      }

      return var4;
   }

   public void ytYUUWXY2boO() {
      if (this.player.getVehicle() instanceof AbstractBoatEntity var2 && !var2.isSubmergedInWater()) {
         this.touchingWater = false;
      } else {
         if (this.TITssaGtbsU(FluidTags.WATER, 0.014)) {
            this.Li9EGfPf();
            this.touchingWater = true;
         } else {
            this.touchingWater = false;
         }
      }
   }

   public double t9jxaNEhksxD() {
      return this.pos.y + this.player.getStandingEyeHeight();
   }

   @Override
   public void tick() {
      this.simulatedTicks++;
      this.clipLedged = false;
      if (!(this.pos.y <= -70.0)) {
         this.input.update();
         this.ytYUUWXY2boO();
         this.NowJFF5a9l();
         this.TgP5aLG();
         if (this.jumpingCooldown > 0) {
            this.jumpingCooldown--;
         }

         this.isJumping = this.input.keyPresses.jump();
         double var1 = this.velocity.x;
         double var3 = this.velocity.y;
         double var5 = this.velocity.z;
         if (Math.abs(this.velocity.x) < 0.003) {
            var1 = 0.0;
         }

         if (Math.abs(this.velocity.y) < 0.003) {
            var3 = 0.0;
         }

         if (Math.abs(this.velocity.z) < 0.003) {
            var5 = 0.0;
         }

         if (this.onGround) {
            this.isFallFlying = false;
         }

         this.velocity = new Vec3d(var1, var3, var5);
         if (this.isJumping) {
            double var7 = this.isInLava() ? this.mnkmBi(FluidTags.LAVA) : this.mnkmBi(FluidTags.WATER);
            boolean var9 = this.IWpaQcgn() && var7 > 0.0;
            double var10 = this.mU0oMySt();
            if (!var9 || this.onGround && !(var7 > var10)) {
               if (!this.isInLava() || this.onGround && !(var7 > var10)) {
                  if ((this.onGround || var9 && var7 <= var10) && this.jumpingCooldown == 0) {
                     this.jump();
                     if (this.player.equals(mc.player)) {
                        this.jumpingCooldown = 10;
                     }
                  }
               } else {
                  this.BavUuisoiaEa(FluidTags.LAVA);
               }
            } else {
               this.BavUuisoiaEa(FluidTags.WATER);
            }
         }

         float var12 = this.input.movementSideways * 0.98F;
         float var8 = this.input.movementForward * 0.98F;
         float var13 = 0.0F;
         if (this.hasStatusEffect(StatusEffects.SLOW_FALLING) || this.hasStatusEffect(StatusEffects.LEVITATION)) {
            this.Li9EGfPf();
         }

         this.IdUM1Qcspg(new Vec3d(var12, var13, var8));
      }
   }

   public void BavUuisoiaEa(TagKey<Fluid> var1) {
      this.velocity = this.velocity.add(0.0, 0.04F, 0.0);
   }

   public boolean TITssaGtbsU(TagKey<Fluid> var1, double var2) {
      if (this.NPCOfIz()) {
         return false;
      }

      Box var4 = this.boundingBox.contract(0.001);
      int var5 = MathHelper.floor(var4.minX);
      int var6 = MathHelper.ceil(var4.maxX);
      int var7 = MathHelper.floor(var4.minY);
      int var8 = MathHelper.ceil(var4.maxY);
      int var9 = MathHelper.floor(var4.minZ);
      int var10 = MathHelper.ceil(var4.maxZ);
      double var11 = 0.0;
      boolean var13 = true;
      boolean var14 = false;
      Vec3d var15 = Vec3d.ZERO;
      int var16 = 0;
      Mutable var17 = new Mutable();

      for (int var18 = var5; var18 < var6; var18++) {
         for (int var19 = var7; var19 < var8; var19++) {
            for (int var20 = var9; var20 < var10; var20++) {
               var17.set(var18, var19, var20);
               FluidState var21 = this.player.getEntityWorld().getFluidState(var17);
               if (var21.isIn(var1)) {
                  double var22 = var19 + var21.getHeight(this.player.getEntityWorld(), var17);
                  if (var22 >= var4.minY) {
                     var14 = true;
                     var11 = Math.max(var22 - var4.minY, var11);
                     if (var13) {
                        Vec3d var24 = var21.getVelocity(this.player.getEntityWorld(), var17);
                        if (var11 < 0.4) {
                           var24 = var24.multiply(var11);
                        }

                        var15 = var15.add(var24);
                        var16++;
                     }
                  }
               }
            }
         }
      }

      if (var15.length() > 0.0) {
         if (var16 > 0) {
            var15 = var15.multiply(1.0 / var16);
         }

         var15 = var15.multiply(var2);
         if (Math.abs(this.velocity.x) < 0.003 && Math.abs(this.velocity.z) < 0.003 && var15.length() < 0.0045) {
            var15 = var15.normalize().multiply(0.0045);
         }

         this.velocity = this.velocity.add(var15);
      }

      this.fluidHeight.put(var1, var11);
      return var14;
   }

   public void NowJFF5a9l() {
      this.submergedInWater = this.submergedFluidTag.contains(FluidTags.WATER);
      this.submergedFluidTag.clear();
      double var1 = this.t9jxaNEhksxD() - 0.11111111F;
      if (!(
         this.player.getVehicle() instanceof AbstractBoatEntity var4
            && !var4.isSubmergedInWater()
            && var4.getBoundingBox().maxY >= var1
            && var4.getBoundingBox().minY <= var1
      )) {
         BlockPos var8 = BlockPos.ofFloored(this.pos.x, var1, this.pos.z);
         FluidState var5 = this.player.getEntityWorld().getFluidState(var8);
         double var6 = var8.getY() + var5.getHeight(this.player.getEntityWorld(), var8);
         if (var6 > var1) {
            this.submergedFluidTag.addAll(var5.streamTags().toList());
         }
      }
   }

   public boolean IWpaQcgn() {
      return this.touchingWater;
   }

   public BlockState getState(BlockPos var1) {
      return this.player.getEntityWorld().getBlockState(var1);
   }

   public boolean isInLava() {
      return this.fluidHeight.getDouble(FluidTags.LAVA) > 0.0;
   }

   public Vec3d x5SGXnhC1li(Vec3d var1) {
      if (!this.isClimbing()) {
         return var1;
      }

      this.Li9EGfPf();
      double var2 = MathHelper.clamp(var1.x, -0.15F, 0.15F);
      double var4 = MathHelper.clamp(var1.z, -0.15F, 0.15F);
      double var6 = Math.max(var1.y, -0.15F);
      if (var6 < 0.0 && !this.getState(this.posToBlockPos(this.pos)).isOf(Blocks.SCAFFOLDING) && this.player.isHoldingOntoLadder()) {
         var6 = 0.0;
      }

      return new Vec3d(var2, var6, var4);
   }

   public static uHCDBhbPoH simulateLocalPlayer(int var0) {
      uHCDBhbPoH var1 = fromClientPlayer(c3dfV5AmE0KHwTinf.fromClientPlayer(mc.player.input.playerInput));

      for (int var2 = 0; var2 < var0; var2++) {
         var1.tick();
      }

      return var1;
   }

   public Vec3d kbuZyPQe() {
      return this.NGZMmfG(this.pitch, this.yaw);
   }

   public void Lx59AKYqFiqC(float var1, Vec3d var2) {
      Vec3d var3 = RxVbKxxd(var2, var1, this.yaw);
      this.velocity = this.velocity.add(var3);
   }

   public float VF4axhA() {
      return 0.1F;
   }

   public double getAttributeValue(RegistryEntry<EntityAttribute> var1) {
      return this.player.getAttributes().getValue(var1);
   }
}
