package polaris.module.player;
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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.block.enums.ChestType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@nGBvL
@Ml5nP
@SRt3sbY
public final class AutoWardenModule extends Module {
   public final HoHb6zipGTKw chestLock;
   public Box cityBox;
   private final ModeSetting useSpeed = this.register(
      new ModeSetting("Use Speed", "Use splash speed potions.", false)
   );
   public final List<Integer> anarchies;
   public tSicRfGlLgUtuIAWGg state;
   public String reportNick;
   public BlockPos walkGoal;
   public boolean died;
   public int roarUntil;
   public BlockPos lockedChest;
   private final Map<BlockPos, Integer> wardenMemory;
   private final ModeSetting reportKillers = this.register(
      new ModeSetting("Report Killers", "Report players who kill you.", false)
   );
   private final Map<BlockPos, Integer> openAttempts;
   private final KeybindSetting lootPriority = this.register(
      new KeybindSetting(
         "Loot Priority",
         "What loot to skip.",
         "Средний",
         "Низкий",
         "Средний",
         "Высокий"
      )
   );
   public int farmIndex;

   public AutoWardenModule() {
      super(
         "Auto Warden",
         "Farms FunTime warden-city chests.",
         Category.PLAYER
      );
      this.anarchies = new ArrayList<>();
      this.openAttempts = new HashMap<>();
      this.wardenMemory = new HashMap<>();
      this.chestLock = new HoHb6zipGTKw();
      this.state = tSicRfGlLgUtuIAWGg.COLLECTING;
      this.farmIndex = 1;
   }

   public boolean HTleJq(ItemStack var1) {
      return memoKSvDKwdpJY.isSword(var1)
         || memoKSvDKwdpJY.isPickaxe(var1)
         || memoKSvDKwdpJY.isAxe(var1)
         || var1.isOf(Items.CHORUS_FRUIT)
         || var1.isOf(Items.GLOW_BERRIES)
         || var1.isOf(Items.BONE)
         || var1.isOf(Items.STRING)
         || var1.isOf(Items.GUNPOWDER)
         || var1.isOf(Items.REDSTONE)
         || var1.isOf(Items.GLOWSTONE_DUST)
         || var1.isOf(Items.SPIDER_EYE)
         || var1.isOf(Items.BREAD)
         || var1.isOf(Items.COOKED_BEEF)
         || var1.isOf(Items.COOKED_PORKCHOP)
         || var1.contains(DataComponentTypes.FOOD)
         || this.Z7nFAAV(var1, "potion-popper");
   }

   public int DPRCEP12() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (this.lkbXx5A(mc.player.getInventory().getStack(var1))) {
            return var1;
         }
      }

      return -1;
   }

   public void Zkl81T4M(BlockPos var1) {
      if (var1 != null) {
         if (oTX9NpwmAZkAUVWVZ.pathTo(var1)) {
            this.walkGoal = null;
         } else {
            this.walkGoal = var1;
         }
      }
   }

   @Override
   public void onEnable() {
      int var1 = buxJI5KPIcLGo.getAnarchyMode();
      if (var1 >= 0) {
         this.anarchies.remove(Integer.valueOf(var1));
         this.anarchies.add(0, var1);
      }

      this.farmIndex = 1;
      this.state = tSicRfGlLgUtuIAWGg.COLLECTING;
      this.openAttempts.clear();
      this.died = false;
      this.walkGoal = null;
      SEM94wVxyfftRmvERT.getModules().getByType(WardenEspModule.class).ifPresent(var0 -> {
         if (!var0.isEnabled()) {
            var0.setEnabled(true);
         }
      });
      Bh6VZ2uTGrXY.brandmessage("Shift + Пробел — быстрое выключение");
   }

   public int THzhmBgSD(int var1) {
      return this.cityBox == null ? var1 : (int)Math.max(this.cityBox.minX + 10.0, Math.min(this.cityBox.maxX - 10.0, var1));
   }

   public void UcVB3bzVtj(GenericContainerScreen var1) {
      if (mc.player.age % 2 == 0) {
         boolean var2 = false;
         boolean var3 = false;
         int var4 = 0;

         for (Slot var6 : ((GenericContainerScreenHandler)var1.getScreenHandler()).slots) {
            if (var4 < 4 && var6.inventory == mc.player.getInventory()) {
               ItemStack var7 = var6.getStack();
               if (!var7.isEmpty() && (!this.useSpeed.getValue() || !this.lkbXx5A(var7))) {
                  if (!var2 && this.FeGkmK3Jzqj(var7)) {
                     var2 = true;
                  } else if (!var3 && var7.isOf(Items.GOLDEN_CARROT)) {
                     var3 = true;
                  } else {
                     xAMMaal5bV.clickSlot(var6.id, 0, SlotActionType.QUICK_MOVE, false);
                     var4++;
                  }
               }
            }
         }
      }
   }

   public boolean uuuIJ0() {
      boolean var1 = this.MlzOJe();
      if ((var1 || this.yy5UDwjeu() > this.pvSQHNloL(20) || this.sAgNzWgN() < 8 || this.openAttempts.values().stream().filter(var0 -> var0 >= 2).count() >= 3L)
         && mc.player.age > 100) {
         if (var1) {
            this.died = true;
         }

         this.state = tSicRfGlLgUtuIAWGg.ESCAPE;
         return true;
      } else if (!buxJI5KPIcLGo.isPvp() && this.yy5UDwjeu() > this.pvSQHNloL(8)) {
         this.state = tSicRfGlLgUtuIAWGg.ESCAPE;
         return true;
      } else {
         return false;
      }
   }

   public int BmQuvdqz(GenericContainerScreen var1, boolean var2, Predicate<ItemStack> var3) {
      for (Slot var5 : ((GenericContainerScreenHandler)var1.getScreenHandler()).slots) {
         if (var5.inventory == mc.player.getInventory() == var2 && var3.test(var5.getStack())) {
            return var5.id;
         }
      }

      return 0;
   }

   public void gpRV4cXiCrR() {
      if (this.W5eWRVhmNdlR()) {
         this.state = tSicRfGlLgUtuIAWGg.SAVE;
      } else if (this.MlzOJe() && buxJI5KPIcLGo.isPvp()) {
         this.wTwlBPE(true);
      } else {
         BlockPos var1 = this.LMqqePOGeHd();
         WardenEspModule var2 = this.WE5f4uRqWbZo();
         if (!(mc.currentScreen instanceof GenericContainerScreen)
            && (var1 == null || var2 == null || var2.remaining(var1) >= 0L || !(mc.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var1)) <= 16.0))
            )
          {
            if (!buxJI5KPIcLGo.isPvp()) {
               this.state = tSicRfGlLgUtuIAWGg.SAVE;
            } else {
               if (this.yy5UDwjeu() < 23 && !this.YFQKCKgzV7(2.0) && var1 != null) {
                  this.oQbecdkl();
               } else {
                  this.wTwlBPE(true);
               }
            }
         } else {
            this.oQbecdkl();
         }
      }
   }

   public boolean gwK5B4pZjrCg(BlockPos var1, double var2) {
      for (Entity var5 : mc.world.getEntities()) {
         if (var5 instanceof PlayerEntity var6 && var6 != mc.player && var6.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(var1)) < var2 * var2) {
            return true;
         }
      }

      return false;
   }

   public List<Integer> anarchies() {
      return this.anarchies;
   }

   public void wTwlBPE(boolean var1) {
      this.XR9p7BVEk0();
      this.zCU3EQc();
      BlockPos var2 = null;
      double var3 = -1.0;
      int var5 = mc.player.getBlockPos().getY();

      for (byte var6 = 0; var6 < 360; var6 += 30) {
         int var7 = this.THzhmBgSD((int)(mc.player.getX() + Math.cos(Math.toRadians(var6)) * 25.0));
         int var8 = this.xWrbQx3((int)(mc.player.getZ() + Math.sin(Math.toRadians(var6)) * 25.0));
         double var9 = this.GtQXqi(var7, var8, var1);
         if (var9 > var3) {
            var3 = var9;
            var2 = new BlockPos(var7, var5, var8);
         }
      }

      this.Zkl81T4M(var2);
   }

   public void kOEn6ICw(GenericContainerScreen var1) {
      if (mc.player.age % 2 == 0) {
         ItemStack var2 = ((GenericContainerScreenHandler)var1.getScreenHandler()).getCursorStack();
         if (!var2.isEmpty()) {
            xAMMaal5bV.clickSlot(this.BmQuvdqz(var1, true, ItemStack::isEmpty), 0, SlotActionType.PICKUP, false);
         } else {
            for (Slot var4 : ((GenericContainerScreenHandler)var1.getScreenHandler()).slots) {
               if (var4.inventory != mc.player.getInventory() && this.Ja1kep(var4.getStack())) {
                  xAMMaal5bV.clickSlot(var4.id, 0, SlotActionType.QUICK_MOVE, false);
                  return;
               }
            }

            this.GM9FcYBQZnJO();
         }
      }
   }

   public void nrnclIOmt() {
      int var1 = this.VtYerIFPg();
      if (var1 >= 0 && mc.player.age > 20) {
         this.OanxY5bkh(var1);
      }
   }

   public boolean HTRgFU4() {
      boolean var1 = false;
      boolean var2 = false;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = mc.player.getInventory().getStack(var3);
         if (!var4.isEmpty() && (!this.useSpeed.getValue() || !this.lkbXx5A(var4))) {
            if (!var1 && this.FeGkmK3Jzqj(var4)) {
               var1 = true;
            } else {
               if (var2 || !var4.isOf(Items.GOLDEN_CARROT)) {
                  return true;
               }

               var2 = true;
            }
         }
      }

      return false;
   }

   public int xWrbQx3(int var1) {
      return this.cityBox == null ? var1 : (int)Math.max(this.cityBox.minZ + 10.0, Math.min(this.cityBox.maxZ - 10.0, var1));
   }

   public boolean UGX9Ra() {
      return this.zkWlVUzAH2() < 1 || this.D7vU61XA47I() < 3 || this.useSpeed.getValue() && this.DPRCEP12() < 0;
   }

   public int pvSQHNloL(int var1) {
      double var2 = this.lootPriority.is("Низкий")
         ? 1.5
         : (this.lootPriority.is("Высокий") ? 0.8 : 1.0);
      return (int)(var1 * var2);
   }

   public void rehjCkrluJ() {
      if (this.rGZpqGdUkU() >= 0
         && buxJI5KPIcLGo.getAnarchyMode() != this.rGZpqGdUkU()
         && !buxJI5KPIcLGo.isPvp()
         && mc.player.age % 5 == 0
         && mc.player.age > 5) {
         mc.player.networkHandler.sendChatMessage("an" + this.rGZpqGdUkU());
      }

      if (this.W5eWRVhmNdlR()) {
         this.zCU3EQc();
         this.FjTWSL(this.HTRgFU4(), true, tSicRfGlLgUtuIAWGg.TAKE);
      }
   }

   public int sAgNzWgN() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (mc.player.getInventory().getStack(var2).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   public BlockPos LMqqePOGeHd() {
      WardenEspModule var1 = this.WE5f4uRqWbZo();
      if (var1 == null) {
         return null;
      }

      BlockPos var2 = null;
      byte var3 = 99;
      double var4 = Double.MAX_VALUE;

      for (BlockPos var7 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)var1.chests()) {
         if (this.jOGpR2uBkSe(var7) != null && !this.NuI0jY(var7)) {
            double var8 = mc.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var7));
            long var10 = var1.remaining(var7);
            if ((!this.ROzRnZc1(var7) || var10 < 0L && var8 <= 16.0) && (var10 >= 0L || this.openAttempts.getOrDefault(var7, 0) < 3)) {
               byte var12;
               if (var10 < 0L && var8 <= 25.0) {
                  var12 = 0;
               } else if (var10 >= 0L && var10 <= 5000L && var8 <= 144.0) {
                  var12 = 1;
               } else if (var10 < 0L && var8 <= 144.0) {
                  var12 = 2;
               } else if (var10 >= 0L && var10 <= 15000L && var8 <= 625.0) {
                  var12 = 3;
               } else {
                  if (var10 >= 0L) {
                     continue;
                  }

                  var12 = 4;
               }

               double var13 = var7.getX() + 0.5 - mc.player.getX();
               double var15 = var7.getZ() + 0.5 - mc.player.getZ();
               double var17 = var7.getY() + 0.5 - mc.player.getY();
               double var19 = var13 * var13 + var15 * var15 + (var17 > 0.0 ? 2 : 1) * var17 * var17;
               if (var12 < var3 || var12 == var3 && var19 < var4) {
                  var3 = var12;
                  var4 = var19;
                  var2 = var7;
               }
            }
         }
      }

      return var2;
   }

   public boolean Z7nFAAV(ItemStack var1, String var2) {
      NbtComponent var3 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      if (var3 == null) {
         return false;
      }

      try {
         return var3.copyNbt()
            .getCompound("PublicBukkitValues")
            .flatMap(var0 -> var0.getString("minecraft:ftid"))
            .map(var2::equals)
            .orElse(false);
      } catch (Throwable var5) {
         return false;
      }
   }

   public double GtQXqi(int var1, int var2, boolean var3) {
      double var4 = Double.MAX_VALUE;

      for (Entity var7 : mc.world.getEntities()) {
         if (var7 != mc.player && (var7 instanceof PlayerEntity || var3 && var7 instanceof WardenEntity)) {
            var4 = Math.min(var4, Math.hypot(var7.getX() - var1, var7.getZ() - var2));
         }
      }

      return var4;
   }

   @Override
   public void onDisable() {
      oTX9NpwmAZkAUVWVZ.cancel();
      this.walkGoal = null;
   }

   public void FjTWSL(boolean var1, boolean var2, tSicRfGlLgUtuIAWGg var3) {
      if (!var1) {
         if (this.GM9FcYBQZnJO()) {
            this.state = var3;
         }
      } else if (mc.currentScreen instanceof GenericContainerScreen var6) {
         if (var2) {
            this.UcVB3bzVtj(var6);
         } else {
            this.kOEn6ICw(var6);
         }
      } else {
         BlockPos var4 = this.SGnANZ1dZaK(var2);
         if (var4 != null) {
            this.BTrRN7ag1U(var4, 2);
         }
      }
   }

   public int zkWlVUzAH2() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (this.FeGkmK3Jzqj(mc.player.getInventory().getStack(var2))) {
            var1++;
         }
      }

      return var1;
   }

   @F2Bz9ynN4nZas
   public void ELoJhh(YTg1JxEMt7 var1) {
      if (var1.isReceive() && var1.getPacket() instanceof GameMessageS2CPacket var2) {
         String var4 = var2.content().getString();
         if (var4 != null && var4.contains("Помянем. Вы погибли")) {
            this.died = true;
            if (this.reportKillers.getValue()
               && mc.player != null
               && var4.contains("Вас убил")
               && !mc.player.hasStatusEffect(StatusEffects.DARKNESS)
               && !this.UUuAngu(2.0)) {
               this.reportNick = var4.split("Вас убил ")[1].split(",")[0].trim();
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void ls3osxoFa(DgEtuYpTZlq var1) {
      if (mc.player != null) {
         if (!mc.player.isOnGround() && !mc.player.isTouchingWater()) {
            var1.setJumping(false);
         }

         if (this.walkGoal != null && !oTX9NpwmAZkAUVWVZ.isPathing()) {
            this.z2ZFSYze(Vec3d.ofCenter(this.walkGoal));
            var1.setDirectional(true, false, false, false, false, true, false);
            if (mc.player.squaredDistanceTo(Vec3d.ofCenter(this.walkGoal)) < 2.25) {
               this.walkGoal = null;
            }
         }
      }
   }

   public boolean FeGkmK3Jzqj(ItemStack var1) {
      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      if (var2 == null) {
         return false;
      }

      for (StatusEffectInstance var4 : var2.getEffects()) {
         if (var4.getEffectType().equals(StatusEffects.INVISIBILITY)) {
            return true;
         }
      }

      return false;
   }

   public boolean ROzRnZc1(BlockPos var1) {
      for (BlockPos var3 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)this.wardenMemory.keySet()) {
         if (var3.getSquaredDistance(var1) < 25.0) {
            return true;
         }
      }

      return false;
   }

   public void eDpYoendLqWt() {
      if (!this.uuuIJ0()) {
         if (this.anarchies.size() <= 1) {
            if (mc.player.age % 20 == 0) {
               Bh6VZ2uTGrXY.brandmessage("ОШИБКА -> .warden list пустой");
            }
         } else {
            if (this.farmIndex >= this.anarchies.size()) {
               this.farmIndex = 1;
            }

            int var1 = this.anarchies.get(this.farmIndex);
            if (buxJI5KPIcLGo.getAnarchyMode() != var1) {
               if (mc.player.age % 10 == 0 && mc.player.age > 10) {
                  mc.player.networkHandler.sendChatMessage("an" + var1);
               }
            } else {
               if (mc.player.age > 5) {
                  this.oQbecdkl();
               }
            }
         }
      }
   }

   public Vec3d lNRgRNNfw(Vec3d var1, BlockPos var2) {
      Vec3d var3 = Vec3d.ofCenter(var2);
      Vec3d var4 = null;
      double var5 = Double.MAX_VALUE;

      for (double var7 = -0.4; var7 <= 0.41; var7 += 0.4) {
         for (double var9 = -0.4; var9 <= 0.41; var9 += 0.4) {
            for (double var11 = -0.4; var11 <= 0.41; var11 += 0.4) {
               Vec3d var13 = var3.add(var7, var9, var11);
               double var14 = var13.squaredDistanceTo(var3);
               BlockHitResult var16 = mc.world.raycast(new RaycastContext(var1, var13, ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
               if (var14 < var5 && var16.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && var16.getBlockPos().equals(var2)) {
                  var5 = var14;
                  var4 = var13;
               }
            }
         }
      }

      return var4;
   }

   public boolean kvELbBPXf() {
      return this.cityBox != null
         && mc.player.getX() >= this.cityBox.minX
         && mc.player.getX() <= this.cityBox.maxX
         && mc.player.getZ() >= this.cityBox.minZ
         && mc.player.getZ() <= this.cityBox.maxZ;
   }

   public void BgF4HjwjhZ() {
      if (this.died && this.anarchies.size() > 1) {
         this.farmIndex++;
         if (this.farmIndex >= this.anarchies.size()) {
            this.farmIndex = 1;
         }

         this.died = false;
      }

      this.roarUntil = 0;
      this.openAttempts.clear();
      if (this.W5eWRVhmNdlR()) {
         this.FjTWSL(this.UGX9Ra() || this.w4hCFIbYsQ1V(), false, tSicRfGlLgUtuIAWGg.COLLECTING);
      }
   }

   public boolean YFQKCKgzV7(double var1) {
      for (Entity var4 : mc.world.getEntities()) {
         if (var4 instanceof PlayerEntity var5 && var5 != mc.player && mc.player.squaredDistanceTo(var5) < var1 * var1) {
            return true;
         }
      }

      return false;
   }

   public boolean BTrRN7ag1U(BlockPos var1, int var2) {
      if (var1 != null && !(mc.currentScreen instanceof GenericContainerScreen)) {
         Vec3d var3 = mc.player.getEyePos();
         Vec3d var4 = this.lNRgRNNfw(var3, var1);
         if (var4 == null) {
            return false;
         } else {
            this.z2ZFSYze(var4);
            if (mc.player.age % var2 != 0) {
               return false;
            } else {
               BlockHitResult var5 = mc.world.raycast(new RaycastContext(var3, var4, ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
               if (var5.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && var5.getBlockPos().equals(var1)) {
                  mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var5);
                  mc.player.swingHand(Hand.MAIN_HAND);
                  return true;
               } else {
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   public void oQbecdkl() {
      StatusEffectInstance var1 = mc.player.getStatusEffect(StatusEffects.INVISIBILITY);
      boolean var2 = mc.player.hasStatusEffect(StatusEffects.DARKNESS) || var1 != null && var1.getDuration() >= 400;
      if (!var2 && var1 == null && this.zkWlVUzAH2() < 1 && mc.player.age % 5 == 0 && !buxJI5KPIcLGo.isPvp()) {
         this.state = tSicRfGlLgUtuIAWGg.ESCAPE;
      } else {
         if (!var2) {
            this.nrnclIOmt();
         }

         if (!this.wOh5CMk()) {
            if (mc.player.age % 50 == 0) {
               mc.player.networkHandler.sendChatMessage("home");
            }
         } else if (var2) {
            int var3 = this.useSpeed.getValue() && mc.player.getStatusEffect(StatusEffects.SPEED) == null ? this.DPRCEP12() : -1;
            if (var3 >= 0) {
               this.OanxY5bkh(var3);
            } else if (mc.currentScreen instanceof GenericContainerScreen var12) {
               this.Ppz7DrBDSJA(var12);
            } else {
               BlockPos var4 = this.LMqqePOGeHd();
               if (var4 == null) {
                  var4 = this.adIPfJH();
               }

               boolean var13 = var4 != null
                  && this.lockedChest != null
                  && !var4.equals(this.lockedChest)
                  && this.WE5f4uRqWbZo() != null
                  && this.WE5f4uRqWbZo().remaining(this.lockedChest) > 25000L;
               if (!var13) {
                  this.chestLock.reset();
               }

               if (!var13 || this.chestLock.finished(1000.0)) {
                  this.lockedChest = var4;
               }

               BlockPos var6 = this.lockedChest;
               if (var6 == null && mc.player.age % 40 == 0) {
                  this.state = tSicRfGlLgUtuIAWGg.ESCAPE;
                  this.died = true;
               } else {
                  long var7 = this.WE5f4uRqWbZo() == null ? -1L : this.WE5f4uRqWbZo().remaining(var6);
                  if (var6 != null && var7 > 1000L && this.gwK5B4pZjrCg(var6, 7.0)) {
                     BlockPos var14 = this.jOGpR2uBkSe(var6);
                     if (var14 != null && mc.player.squaredDistanceTo(Vec3d.ofCenter(var14)) > 2.0) {
                        this.Zkl81T4M(var14);
                     } else {
                        this.XR9p7BVEk0();
                     }
                  } else if (var7 > 6000L) {
                     this.Zkl81T4M(this.MjJqLijak(var6));
                  } else {
                     double var9 = mc.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var6));
                     if (var9 <= 20.0) {
                        int var11 = var7 >= 0L ? 1 : 3;
                        if (this.openAttempts.getOrDefault(var6, 0) < var11 && this.BTrRN7ag1U(var6, var7 >= 0L ? 6 : 1)) {
                           this.openAttempts.merge(var6, 1, Integer::sum);
                        }
                     } else {
                        if (var9 > 10.0) {
                           this.zCU3EQc();
                        }

                        this.Zkl81T4M(this.jOGpR2uBkSe(var6));
                     }
                  }
               }
            }
         }
      }
   }

   public BlockPos SGnANZ1dZaK(boolean var1) {
      BlockPos var2 = mc.player.getBlockPos();

      for (int var3 = -4; var3 <= 4; var3++) {
         for (int var4 = -4; var4 <= 4; var4++) {
            for (int var5 = -4; var5 <= 4; var5++) {
               BlockPos var6 = var2.add(var3, var4, var5);
               if (mc.world.getBlockState(var6).isOf(Blocks.CHEST)
                  && this.qrgNiY(var6) == var1
                  && mc.world.getBlockState(var6.up()).isAir()) {
                  BlockHitResult var7 = mc.world
                     .raycast(
                        new RaycastContext(mc.player.getEyePos(), Vec3d.ofCenter(var6), ShapeType.OUTLINE, FluidHandling.NONE, mc.player)
                     );
                  if (var7.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && var7.getBlockPos().equals(var6)) {
                     return var6;
                  }
               }
            }
         }
      }

      return null;
   }

   public int VtYerIFPg() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (this.FeGkmK3Jzqj(mc.player.getInventory().getStack(var1))) {
            return var1;
         }
      }

      return -1;
   }

   public boolean oohZzSAEKKb(ItemStack var1) {
      return memoKSvDKwdpJY.isShovel(var1)
         || memoKSvDKwdpJY.isHoe(var1)
         || memoKSvDKwdpJY.isArmor(var1)
         || var1.isOf(Items.BOW)
         || var1.isOf(Items.FISHING_ROD)
         || var1.isOf(Items.SHIELD)
         || var1.isOf(Items.SPYGLASS)
         || var1.isOf(Items.FLINT_AND_STEEL)
         || var1.isOf(Items.SHEARS)
         || var1.isOf(Items.LEAD)
         || var1.isOf(Items.NAME_TAG)
         || var1.isOf(Items.SADDLE)
         || var1.isOf(Items.CLOCK)
         || var1.isOf(Items.COMPASS)
         || var1.isOf(Items.RECOVERY_COMPASS)
         || !var1.isOf(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE) && var1.getItem().toString().contains("smithing_template");
   }

   @F2Bz9ynN4nZas
   public void tXDRQeeevk(x5k0diISQJim5igAr var1) {
      if (mc.player != null && mc.world != null) {
         if (mc.options.sneakKey.isPressed() && mc.options.jumpKey.isPressed()) {
            this.setEnabled(false);
         } else {
            for (Entity var3 : mc.world.getEntities()) {
               if (var3 instanceof WardenEntity var4) {
                  this.wardenMemory.put(var4.getBlockPos(), mc.player.age + 100);
               }
            }

            this.wardenMemory.values().removeIf(var0 -> mc.player.age > var0);
            if (this.reportNick != null) {
               if (mc.player.age >= 20 && mc.player.age < 30) {
                  mc.getNetworkHandler().sendChatCommand("report " + this.reportNick + " чит");
                  this.reportNick = null;
               }
            } else if (mc.player.age < 5) {
               this.roarUntil = 0;
               this.openAttempts.clear();
            } else if (buxJI5KPIcLGo.getAnarchyMode() < 0) {
               if (mc.player.age % 100 == 0 && this.rGZpqGdUkU() >= 0 && mc.player.age > 300) {
                  mc.player.networkHandler.sendChatMessage("an" + this.rGZpqGdUkU());
               }

               this.state = tSicRfGlLgUtuIAWGg.SAVE;
            } else {
               if (mc.player.age % 100 == 0 && this.wOh5CMk() && (this.cityBox == null || !this.kvELbBPXf())) {
                  this.cityBox = new Box(
                     -2070.0, mc.player.getBlockPos().getY(), -2076.0, -1921.0, mc.player.getBlockPos().getY(), -1929.0
                  );
               }

               switch (this.state) {
                  case TAKE:
                     this.rehjCkrluJ();
                     break;
                  case ESCAPE:
                     this.BgF4HjwjhZ();
                     break;
                  case COLLECTING:
                     this.eDpYoendLqWt();
                     break;
                  case SAVE:
                     this.gpRV4cXiCrR();
               }
            }
         }
      }
   }

   public void XR9p7BVEk0() {
      oTX9NpwmAZkAUVWVZ.cancel();
      this.walkGoal = null;
   }

   public boolean wOh5CMk() {
      return mc.world != null
         && "minecraft:overworld".equals(mc.world.getRegistryKey().getValue().toString())
         && WardenEspModule.inCity(mc.player.getX(), mc.player.getZ());
   }

   public boolean Ja1kep(ItemStack var1) {
      return this.FeGkmK3Jzqj(var1) && this.zkWlVUzAH2() < 1
         || var1.isOf(Items.GOLDEN_CARROT) && this.D7vU61XA47I() < 3
         || this.useSpeed.getValue() && this.lkbXx5A(var1) && this.DPRCEP12() < 0;
   }

   public WardenEspModule WE5f4uRqWbZo() {
      return SEM94wVxyfftRmvERT.getModules() == null ? null : SEM94wVxyfftRmvERT.getModules().getByType(WardenEspModule.class).orElse(null);
   }

   public boolean UUuAngu(double var1) {
      WardenEspModule var3 = this.WE5f4uRqWbZo();
      if (var3 == null) {
         return false;
      }

      for (BlockPos var5 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)var3.chests()) {
         if (mc.player.squaredDistanceTo(Vec3d.ofCenter(var5)) <= var1 * var1) {
            return true;
         }
      }

      return false;
   }

   public int yy5UDwjeu() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         if (!mc.player.getInventory().getStack(var2).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   public boolean lkbXx5A(ItemStack var1) {
      if (!var1.isOf(Items.SPLASH_POTION)) {
         return false;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      if (var2 == null) {
         return false;
      }

      for (StatusEffectInstance var4 : var2.getEffects()) {
         if (var4.getEffectType().equals(StatusEffects.SPEED)) {
            return true;
         }
      }

      return false;
   }

   public int D7vU61XA47I() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = mc.player.getInventory().getStack(var2);
         if (var3.isOf(Items.GOLDEN_CARROT)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   public boolean dtJJhPEf(WardenEntity var1) {
      return (mc.player.getX() - var1.getX()) * (var1.getX() - var1.lastX)
            + (mc.player.getZ() - var1.getZ()) * (var1.getZ() - var1.lastZ)
         > 0.01;
   }

   public boolean qrgNiY(BlockPos var1) {
      if (mc.world.getBlockState(var1.down()).isOf(Blocks.HOPPER)) {
         return true;
      }

      BlockState var2 = mc.world.getBlockState(var1);
      if (var2.getBlock() instanceof ChestBlock && var2.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         for (Direction var4 : Type.HORIZONTAL) {
            BlockPos var5 = var1.offset(var4);
            BlockState var6 = mc.world.getBlockState(var5);
            if (var6.isOf(Blocks.CHEST)
               && var6.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE
               && mc.world.getBlockState(var5.down()).isOf(Blocks.HOPPER)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @F2Bz9ynN4nZas
   public void kHVarUb(UKpOXVXiVj1dIsO var1) {
      if (mc.player != null && mc.player.deathTime >= 5) {
         mc.player.requestRespawn();
         mc.setScreen(null);
      }
   }

   public BlockPos jOGpR2uBkSe(BlockPos var1) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            if (var2 != 0 || var3 != 0) {
               BlockPos var4 = var1.add(var2, 0, var3);
               if (mc.world.getBlockState(var4).isAir()
                  && mc.world.getBlockState(var4.up()).isAir()
                  && !mc.world.getBlockState(var4.down()).isAir()
                  && this.lNRgRNNfw(Vec3d.ofCenter(var4).add(0.0, mc.player.getStandingEyeHeight(), 0.0), var1) != null) {
                  return var4;
               }
            }
         }
      }

      return null;
   }

   public boolean GM9FcYBQZnJO() {
      if (mc.currentScreen instanceof GenericContainerScreen && mc.player.age % 2 == 0) {
         mc.player.closeHandledScreen();
      }

      return !(mc.currentScreen instanceof GenericContainerScreen);
   }

   public BlockPos adIPfJH() {
      WardenEspModule var1 = this.WE5f4uRqWbZo();
      if (var1 == null) {
         return null;
      }

      BlockPos var2 = null;
      long var3 = 45000L;

      for (BlockPos var6 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)var1.chests()) {
         long var7 = var1.remaining(var6);
         if (var7 >= 0L && var7 < var3 && this.jOGpR2uBkSe(var6) != null && !this.ROzRnZc1(var6) && !this.NuI0jY(var6)) {
            var3 = var7;
            var2 = var6;
         }
      }

      return var2;
   }

   public boolean OdZH8xRG(ItemStack var1) {
      if (this.lootPriority.is("Низкий")) {
         return false;
      } else {
         return this.oohZzSAEKKb(var1) ? true : this.lootPriority.is("Высокий") && this.HTleJq(var1);
      }
   }

   public boolean w4hCFIbYsQ1V() {
      return mc.currentScreen instanceof GenericContainerScreen var1 && !((GenericContainerScreenHandler)var1.getScreenHandler()).getCursorStack().isEmpty();
   }

   public boolean kTaMunS6ZRzl(WardenEntity var1) {
      double var2 = Math.toDegrees(Math.atan2(-(mc.player.getX() - var1.getX()), mc.player.getZ() - var1.getZ()));
      return Math.abs(((var1.getYaw() - var2) % 360.0 + 540.0) % 360.0 - 180.0) < 10.0;
   }

   public boolean MlzOJe() {
      if (mc.player.age >= this.roarUntil) {
         return false;
      }

      for (Entity var2 : mc.world.getEntities()) {
         if (var2 instanceof WardenEntity var3) {
            double var4 = mc.player.squaredDistanceTo(var3);
            if (var4 < 900.0 && this.kTaMunS6ZRzl(var3) && (var4 < 16.0 || this.dtJJhPEf(var3))) {
               return true;
            }
         }
      }

      return false;
   }

   public int rGZpqGdUkU() {
      return this.anarchies.isEmpty() ? -1 : this.anarchies.getFirst();
   }

   public void Ppz7DrBDSJA(GenericContainerScreen var1) {
      if (mc.player.age % 2 == 0) {
         for (Slot var3 : ((GenericContainerScreenHandler)var1.getScreenHandler()).slots) {
            if (var3.inventory != mc.player.getInventory()) {
               ItemStack var4 = var3.getStack();
               if (!var4.isEmpty() && !this.OdZH8xRG(var4)) {
                  xAMMaal5bV.clickSlot(var3.id, 0, SlotActionType.QUICK_MOVE, false);
                  return;
               }
            }
         }

         this.GM9FcYBQZnJO();
      }
   }

   public void OanxY5bkh(int var1) {
      if (var1 < 9) {
         mc.player.getInventory().setSelectedSlot(var1);
         mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
      } else {
         xAMMaal5bV.clickSlot(var1 < 9 ? var1 + 36 : var1, mc.player.getInventory().getSelectedSlot(), SlotActionType.SWAP, false);
      }
   }

   public boolean NuI0jY(BlockPos var1) {
      for (Entity var3 : mc.world.getEntities()) {
         if (var3 instanceof PlayerEntity var4
            && var4 != mc.player
            && var4.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(var1)) < 20.0
            && memoKSvDKwdpJY.isArmor(var4.getEquippedStack(EquipmentSlot.CHEST))) {
            return true;
         }
      }

      return false;
   }

   public void zCU3EQc() {
      if (!mc.player.getMainHandStack().isEmpty()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (mc.player.getInventory().getStack(var1).isEmpty()) {
               mc.player.getInventory().setSelectedSlot(var1);
               return;
            }
         }
      }
   }

   public boolean W5eWRVhmNdlR() {
      return this.rGZpqGdUkU() >= 0 && this.rGZpqGdUkU() == buxJI5KPIcLGo.getAnarchyMode();
   }

   public void z2ZFSYze(Vec3d var1) {
      Vec3d var2 = mc.player.getEyePos();
      double var3 = var1.x - var2.x;
      double var5 = var1.y - var2.y;
      double var7 = var1.z - var2.z;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      mc.player.setYaw((float)(Math.toDegrees(Math.atan2(var7, var3)) - 90.0));
      mc.player.setPitch(MathHelper.clamp((float)(-Math.toDegrees(Math.atan2(var5, var9))), -90.0F, 90.0F));
   }

   public BlockPos MjJqLijak(BlockPos var1) {
      double var2 = mc.player.age / 40.0 * 2.4;
      return new BlockPos(
         this.THzhmBgSD(var1.getX() + (int)(Math.cos(var2) * 10.0)),
         var1.getY(),
         this.xWrbQx3(var1.getZ() + (int)(Math.sin(var2) * 10.0))
      );
   }
}
