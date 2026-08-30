package polaris.module.movement;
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
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@Ml5nP
@VaQXV
@nGBvL
public final class SpiderModule extends Module {
   public final HoHb6zipGTKw ftbutton;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Spider mode.",
         "Blocks",
         "Blocks",
         "FunTimeButtons"
      )
   );
   private final HoHb6zipGTKw placeTimer = new HoHb6zipGTKw();

   public SpiderModule() {
      super("Spider", "Climbs walls.", Category.MOVEMENT);
      this.ftbutton = new HoHb6zipGTKw();
   }

   public BlockHitResult uXFBElsi5Dan(float var1, float var2, double var3) {
      Vec3d var5 = mc.player.getEyePos();
      Vec3d var6 = Vec3d.fromPolar(var2, var1).normalize();
      Vec3d var7 = var5.add(var6.multiply(var3));
      RaycastContext var8 = new RaycastContext(var5, var7, ShapeType.OUTLINE, FluidHandling.NONE, mc.player);
      return mc.world.raycast(var8);
   }

   public Direction MMtudSYFY() {
      Direction var1 = mc.player.getHorizontalFacing();
      BlockPos var2 = mc.player.getBlockPos();
      if (!mc.world.getBlockState(var2.offset(var1)).isAir()) {
         return var1;
      }

      for (Direction var4 : Type.HORIZONTAL) {
         if (!mc.world.getBlockState(var2.offset(var4)).isAir()) {
            return var4;
         }
      }

      return var1;
   }

   public float G7PyZM2Q(Direction var1) {
      return switch (var1) {
         case NORTH -> 180.0F;
         case SOUTH -> 0.0F;
         case WEST -> 90.0F;
         case EAST -> -90.0F;
         default -> mc.player.getYaw();
      };
   }

   public BlockPos cTTZhLSYmC(MinecraftClient var1) {
      BlockPos var2 = this.vIRteM(var1);
      if (var1.world.getBlockState(var2).isFullCube(var1.world, var2)) {
         return BlockPos.ORIGIN;
      }

      for (BlockPos var6 : new BlockPos[]{var2.west(), var2.east(), var2.south(), var2.north()}) {
         if (var1.world.getBlockState(var6).isFullCube(var1.world, var6)) {
            return var6;
         }
      }

      return BlockPos.ORIGIN;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         if (this.mode.is("FunTimeButtons")) {
            this.RQm8PAhDWS();
         } else if (this.mode.is("Blocks")) {
            boolean var2 = var1.player.getOffHandStack().getItem() instanceof BlockItem;
            int var3 = this.b8rpMrBmU(var1);
            BlockPos var4 = this.cTTZhLSYmC(var1);
            if ((var2 || var3 != -1) && !var4.equals(BlockPos.ORIGIN)) {
               ItemStack var5 = var2 ? var1.player.getOffHandStack() : var1.player.getInventory().getStack(var3);
               if (var5.getItem() instanceof BlockItem) {
                  Vec3d var6 = var4.toCenterPos();
                  Direction var7 = L5mPhGKNRM(
                     var6.x - var1.player.getX(),
                     var6.y - var1.player.getY(),
                     var6.z - var1.player.getZ()
                  );
                  AoE3L6jZfsNi4Co var8 = OFww0FhIhm17IKBU.calculateAngle(var6.subtract(Vec3d.of(var7.getVector()).multiply(0.1F)));
                  RotationManager.INSTANCE
                     .rotateTo(
                        new lLHR8UMw5r(var8, var8.toVector()),
                        var1.player,
                        1,
                        new muAcguSsgkLoLygyj(new LLcfYrT5qNbCAfe(), true, true),
                        DC4uNG7wp8kfVyE3.HIGH_IMPORTANCE_1,
                        this
                     );
                  if (this.placeTimer.finished(75.0) && this.BHwz3aKoqI(var1, (BlockItem)var5.getItem())) {
                     Hand var9 = var2 ? Hand.OFF_HAND : Hand.MAIN_HAND;
                     int var10 = var1.player.getInventory().getSelectedSlot();
                     if (!var2) {
                        var1.player.getInventory().setSelectedSlot(var3);
                        var1.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(var3));
                     }

                     var1.interactionManager.interactBlock(var1.player, var9, new BlockHitResult(var6, var7.getOpposite(), var4, false));
                     var1.player.networkHandler.sendPacket(new HandSwingC2SPacket(var9));
                     if (!var2) {
                        KZapcWnjSNNlJ.selectSlot(var10);
                        var1.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(var10));
                     }

                     this.placeTimer.reset();
                  }
               }
            }
         }
      }
   }

   public static Direction L5mPhGKNRM(double var0, double var2, double var4) {
      double var6 = Math.abs(var0);
      double var8 = Math.abs(var2);
      double var10 = Math.abs(var4);
      if (var6 >= var8 && var6 >= var10) {
         return var0 >= 0.0 ? Direction.EAST : Direction.WEST;
      } else if (var8 >= var6 && var8 >= var10) {
         return var2 >= 0.0 ? Direction.UP : Direction.DOWN;
      } else {
         return var4 >= 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   @Override
   public void onDisable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.options != null) {
         var1.options.jumpKey.setPressed(false);
      }
   }

   public boolean BHwz3aKoqI(MinecraftClient var1, BlockItem var2) {
      BlockPos var3 = this.vIRteM(var1);
      if (var3.getY()
         >= BlockPos.ofFloored(var1.player.getX(), var1.player.getY(), var1.player.getZ()).getY()) {
         return false;
      }

      VoxelShape var4 = var2.getBlock().getDefaultState().getCollisionShape(var1.world, var3);
      if (var4.isEmpty()) {
         return false;
      }

      Box var5 = var4.getBoundingBox().offset(var3);
      return !var5.intersects(var1.player.getBoundingBox());
   }

   public void RQm8PAhDWS() {
      if (mc.player.horizontalCollision) {
         int var1 = KZapcWnjSNNlJ.findItemInInventory(Items.ACACIA_BUTTON);
         if (var1 == -1) {
            this.setEnabled(false);
         } else if (this.ftbutton.every(110.0)) {
            mc.player.setJumping(true);
            mc.player.setOnGround(true);
            this.MfIM7s(var1);
            mc.player.fallDistance = 0.0;
         }
      }
   }

   public void MfIM7s(int var1) {
      int var2 = mc.player.getInventory().getSelectedSlot();
      float var3 = mc.player.getYaw();
      float var4 = mc.player.getPitch();
      mc.player.getInventory().setSelectedSlot(var1);

      try {
         float var5 = this.G7PyZM2Q(this.MMtudSYFY());
         float var6 = 90.0F;
         mc.player.setYaw(var5);
         mc.player.setPitch(var6);
         BlockHitResult var7 = this.uXFBElsi5Dan(var5, var6, 4.0);
         if (var7.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
            mc.player.swingHand(Hand.MAIN_HAND);
            mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, var7);
         }
      } finally {
         mc.player.setYaw(var3);
         mc.player.setPitch(var4);
         mc.player.getInventory().setSelectedSlot(var2);
         mc.player.fallDistance = 0.0;
      }
   }

   public BlockPos vIRteM(MinecraftClient var1) {
      Vec3d var2 = var1.player.getEntityPos().add(var1.player.getVelocity()).add(0.0, -0.001, 0.0);
      return BlockPos.ofFloored(var2);
   }

   public int b8rpMrBmU(MinecraftClient var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.player.getInventory().getStack(var2);
         if (var3.getItem() instanceof BlockItem) {
            return var2;
         }
      }

      return -1;
   }
}
