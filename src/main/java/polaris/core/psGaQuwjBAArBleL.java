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
import net.minecraft.util.ActionResult;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.hit.BlockHitResult;

@VaQXV
@nGBvL
public final class psGaQuwjBAArBleL extends Module {
   public int placeCooldownTicks;
   public final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Placement mode.",
         "Safe",
         "Safe",
         "Risk"
      )
   );
   public final StringSetting delayMs = this.register(
      new StringSetting(
         "Delay", "Minimum delay between places (ms).", 100.0, 0.0, 500.0, 10.0
      )
   );
   public long lastPlaceMs;
   public int riskFloorY = Integer.MIN_VALUE;

   public psGaQuwjBAArBleL() {
      super("CastleFly", "Places blocks under/around you for tower fly (Zenith-style).", Category.MOVEMENT);
   }

   @Override
   public void onDisable() {
      this.placeCooldownTicks = 0;
      this.riskFloorY = Integer.MIN_VALUE;
   }

   public static void APgP3yXJxmO(MinecraftClient var0, Vec3d var1) {
      Vec3d var2 = var0.player.getEyePos();
      double var3 = var1.x - var2.x;
      double var5 = var1.y - var2.y;
      double var7 = var1.z - var2.z;
      double var9 = Math.sqrt(var3 * var3 + var7 * var7);
      float var11 = (float)(Math.toDegrees(Math.atan2(var7, var3)) - 90.0);
      float var12 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
      var0.player.setYaw(var11);
      var0.player.setPitch(MathHelper.clamp(var12, -90.0F, 90.0F));
   }

   public void y6rZ74l7hhhk(MinecraftClient var1) {
      if (var1.crosshairTarget instanceof BlockHitResult var3 && var3.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
         if (this.Mc2vtXVsq9D5(var1, var3)) {
            this.lastPlaceMs = System.currentTimeMillis();
            this.placeCooldownTicks = 2;
         }
      }
   }

   public bMc3VATUCYwicEUL4 JObHSYCW(MinecraftClient var1, BlockPos var2) {
      BlockPos[] var3 = new BlockPos[]{
         var2.down(),
         var2.north(),
         var2.south(),
         var2.east(),
         var2.west(),
         var2.north().east(),
         var2.north().west(),
         var2.south().east(),
         var2.south().west(),
         var2.down().north(),
         var2.down().south(),
         var2.down().east(),
         var2.down().west(),
         var2.up()
      };

      for (BlockPos var7 : var3) {
         BlockState var8 = var1.world.getBlockState(var7);
         if (!var8.isAir() && var8.isOpaqueFullCube()) {
            Direction var9 = sQ6bSSY(var7, var2);
            BlockPos var10 = var7.offset(var9);
            if (var1.world.getBlockState(var10).isReplaceable() && !(var1.player.squaredDistanceTo(Vec3d.ofCenter(var10)) > 36.0)) {
               return new bMc3VATUCYwicEUL4(var7, var9);
            }
         }
      }

      return null;
   }

   @Override
   public void onEnable() {
      vgyNmWZgGeCBq.brandmessage("Держи ЛЮБОЙ блок в руке");
      this.lastPlaceMs = 0L;
      this.placeCooldownTicks = 0;
      this.riskFloorY = Integer.MIN_VALUE;
   }

   public static Direction sQ6bSSY(BlockPos var0, BlockPos var1) {
      int var2 = Integer.signum(var1.getX() - var0.getX());
      int var3 = Integer.signum(var1.getY() - var0.getY());
      int var4 = Integer.signum(var1.getZ() - var0.getZ());
      if (Math.abs(var1.getY() - var0.getY()) >= Math.abs(var1.getX() - var0.getX())
         && Math.abs(var1.getY() - var0.getY()) >= Math.abs(var1.getZ() - var0.getZ())) {
         return var3 >= 0 ? Direction.UP : Direction.DOWN;
      } else if (Math.abs(var1.getX() - var0.getX()) >= Math.abs(var1.getZ() - var0.getZ())) {
         return var2 >= 0 ? Direction.EAST : Direction.WEST;
      } else {
         return var4 >= 0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null && var1.interactionManager != null) {
         if (var1.currentScreen == null) {
            if (this.placeCooldownTicks > 0) {
               this.placeCooldownTicks--;
            } else if (SWHIKiaN(var1)) {
               long var2 = System.currentTimeMillis();
               if (var2 - this.lastPlaceMs >= this.delayMs.getValue().longValue()) {
                  if (this.mode.is("Safe")) {
                     this.y6rZ74l7hhhk(var1);
                  } else {
                     this.pnGLOufVENZp(var1);
                  }
               }
            }
         }
      }
   }

   public void pnGLOufVENZp(MinecraftClient var1) {
      if (var1.options.jumpKey.isPressed() && var1.player.isOnGround()) {
         this.riskFloorY = (int)Math.floor(var1.player.getY() - 1.0);
      }

      if (!var1.player.isOnGround() || var1.options.jumpKey.isPressed()) {
         BlockPos var2 = BlockPos.ofFloored(var1.player.getX(), var1.player.getY() - 1.0, var1.player.getZ());
         bMc3VATUCYwicEUL4 var3 = this.JObHSYCW(var1, var2);
         if (var3 == null) {
            Vec3d var4 = var1.player.getVelocity();
            BlockPos var5 = BlockPos.ofFloored(
               var1.player.getX() + var4.x * 2.0,
               var1.player.getY() - 1.0,
               var1.player.getZ() + var4.z * 2.0
            );
            var3 = this.JObHSYCW(var1, var5);
         }

         if (var3 != null) {
            Vec3d var6 = Vec3d.ofCenter(var3.support)
               .add(var3.face.getOffsetX() * 0.5, var3.face.getOffsetY() * 0.5, var3.face.getOffsetZ() * 0.5);
            APgP3yXJxmO(var1, var6);
            BlockHitResult var7 = new BlockHitResult(var6, var3.face, var3.support, false);
            if (this.Mc2vtXVsq9D5(var1, var7)) {
               this.lastPlaceMs = System.currentTimeMillis();
               this.placeCooldownTicks = 1;
            }
         }
      }
   }

   public static boolean SWHIKiaN(MinecraftClient var0) {
      return var0.player.getMainHandStack().getItem() instanceof BlockItem || var0.player.getOffHandStack().getItem() instanceof BlockItem;
   }

   public boolean Mc2vtXVsq9D5(MinecraftClient var1, BlockHitResult var2) {
      ActionResult var3 = var1.interactionManager.interactBlock(var1.player, Hand.MAIN_HAND, var2);
      if (var3.isAccepted()) {
         var1.player.swingHand(Hand.MAIN_HAND);
         return true;
      }

      ItemStack var4 = var1.player.getOffHandStack();
      if (var4.getItem() instanceof BlockItem) {
         var3 = var1.interactionManager.interactBlock(var1.player, Hand.OFF_HAND, var2);
         if (var3.isAccepted()) {
            var1.player.swingHand(Hand.OFF_HAND);
            return true;
         }
      }

      return false;
   }
}
