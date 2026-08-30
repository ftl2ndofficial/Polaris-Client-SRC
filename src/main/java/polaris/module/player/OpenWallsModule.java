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


import java.util.HashSet;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;

@SRt3sbY
@Ml5nP
@VaQXV
@esYAbDw
public final class OpenWallsModule extends Module {
   public boolean usePressedLastTick;
   private final StringSetting range = this.register(
      new StringSetting(
         "Range", "Open range through walls.", 6.0, 3.0, 8.0, 0.1
      )
   );

   public OpenWallsModule() {
      super(
         "Open Walls",
         "Opens containers through walls.",
         Category.PLAYER
      );
   }

   public Direction DtAJaFz14(MinecraftClient var1, BlockPos var2) {
      Vec3d var3 = Vec3d.ofCenter(var2).subtract(var1.player.getEyePos());
      return SvHGuRHHkE(var3.x, var3.y, var3.z).getOpposite();
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null && var1.interactionManager != null) {
         if (var1.currentScreen != null) {
            this.usePressedLastTick = false;
         } else {
            boolean var2 = var1.options.useKey.isPressed();
            if (!var2) {
               this.usePressedLastTick = false;
            } else if (!this.usePressedLastTick) {
               this.usePressedLastTick = true;
               BlockPos var3 = this.MmqG0KCaYfRD(var1, this.range.getFloat());
               if (var3 != null) {
                  Direction var4 = this.DtAJaFz14(var1, var3);
                  Vec3d var5 = Vec3d.ofCenter(var3).add(var4.getOffsetX() * 0.5, var4.getOffsetY() * 0.5, var4.getOffsetZ() * 0.5);
                  ActionResult var6 = var1.interactionManager.interactBlock(var1.player, Hand.MAIN_HAND, new BlockHitResult(var5, var4, var3, false));
                  if (var6.isAccepted()) {
                     var1.player.swingHand(Hand.MAIN_HAND);
                  }
               }
            }
         }
      }
   }

   public BlockPos MmqG0KCaYfRD(MinecraftClient var1, float var2) {
      Vec3d var3 = var1.player.getEyePos();
      Vec3d var4 = OFww0FhIhm17IKBU.cameraAngle().toVector();
      HashSet var5 = new HashSet();

      for (double var6 = 0.0; var6 <= var2; var6 += 0.2) {
         BlockPos var8 = BlockPos.ofFloored(var3.add(var4.multiply(var6)));
         if (var5.add(var8) && this.CVdGXt(var1.world.getBlockState(var8).getBlock())) {
            return var8;
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      this.usePressedLastTick = false;
   }

   public boolean CVdGXt(Block var1) {
      return var1 == Blocks.CHEST
         || var1 == Blocks.TRAPPED_CHEST
         || var1 == Blocks.ENDER_CHEST
         || var1 == Blocks.BARREL
         || var1 instanceof ShulkerBoxBlock
         || var1 == Blocks.HOPPER
         || var1 == Blocks.DISPENSER
         || var1 == Blocks.DROPPER
         || var1 == Blocks.FURNACE
         || var1 == Blocks.BLAST_FURNACE
         || var1 == Blocks.SMOKER
         || var1 == Blocks.BREWING_STAND
         || var1 == Blocks.CRAFTING_TABLE
         || var1 == Blocks.CARTOGRAPHY_TABLE
         || var1 == Blocks.SMITHING_TABLE
         || var1 == Blocks.STONECUTTER
         || var1 == Blocks.LOOM
         || var1 == Blocks.GRINDSTONE
         || var1 == Blocks.ENCHANTING_TABLE
         || var1 == Blocks.ANVIL
         || var1 == Blocks.CHIPPED_ANVIL
         || var1 == Blocks.DAMAGED_ANVIL;
   }

   public static Direction SvHGuRHHkE(double var0, double var2, double var4) {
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
}
