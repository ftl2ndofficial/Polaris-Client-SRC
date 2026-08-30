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
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

@nGBvL
@VaQXV
@dtp3NYrM8Z
@esYAbDw
public final class NoSlowModule extends Module {
   public boolean forcedSprintDuringEat;
   public final eiWpOwQC0R5ish4 script;
   private final KeybindSetting itemMode = this.register(
      new KeybindSetting(
         "Item Mode",
         "Item slowdown bypass mode.",
         "ReallyWorld",
         "Old Grim",
         "ReallyWorld",
         "FunTime",
         "SpookyTime",
         "FunTimeCrossBow"
      )
   );
   public int cycleCounter;
   public int ticks;
   public boolean sprintWasPressedBeforeEat;

   public NoSlowModule() {
      super(
         "No Slow",
         "Prevents item-use movement slowdown.",
         Category.MOVEMENT
      );
      this.script = new eiWpOwQC0R5ish4();
   }

   public void kIQKLw4BLSpB(MinecraftClient var1) {
      if (var1.player != null && var1.options != null) {
         boolean var2 = var1.player.isUsingItem() && var1.player.getActiveItem().getUseAction() == UseAction.EAT;
         if (var2) {
            if (!this.forcedSprintDuringEat) {
               this.sprintWasPressedBeforeEat = var1.options.sprintKey.isPressed();
               this.forcedSprintDuringEat = true;
            }

            var1.options.sprintKey.setPressed(true);
            var1.player.setSprinting(true);
         } else {
            this.RRherNzuSJdB();
         }
      }
   }

   @Override
   public void onDisable() {
      this.RRherNzuSJdB();
      this.ticks = 0;
      this.cycleCounter = 0;
      this.script.cleanup();
   }

   @F2Bz9ynN4nZas
   public void ScNo6Im(pubVYsknFXwG8qcRLk var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         if (var1.getType() != 1) {
            Hand var3 = var2.player.getActiveHand();
            Hand var4 = var3 == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
            this.wtJPAG(var2, var1, var3, var4);
         } else {
            while (!this.script.isFinished()) {
               this.script.update();
            }
         }
      }
   }

   public boolean kmav3gBZ(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         BlockPos var2 = var1.player.getBlockPos();
         Block var3 = var1.world.getBlockState(var2).getBlock();
         return var3 == Blocks.SNOW
            || var3 == Blocks.WHITE_CARPET
            || var3 == Blocks.ORANGE_CARPET
            || var3 == Blocks.MAGENTA_CARPET
            || var3 == Blocks.LIGHT_BLUE_CARPET
            || var3 == Blocks.YELLOW_CARPET
            || var3 == Blocks.LIME_CARPET
            || var3 == Blocks.PINK_CARPET
            || var3 == Blocks.GRAY_CARPET
            || var3 == Blocks.LIGHT_GRAY_CARPET
            || var3 == Blocks.CYAN_CARPET
            || var3 == Blocks.PURPLE_CARPET
            || var3 == Blocks.BLUE_CARPET
            || var3 == Blocks.BROWN_CARPET
            || var3 == Blocks.GREEN_CARPET
            || var3 == Blocks.RED_CARPET
            || var3 == Blocks.BLACK_CARPET;
      } else {
         return false;
      }
   }

   @F2Bz9ynN4nZas
   public void TcjnqUDTWR(TickEvent var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null) {
         if (!this.itemMode.is("ReallyWorld")
            && !this.itemMode.is("SpookyTime")) {
            if (var2.player.getActiveHand() != Hand.MAIN_HAND && var2.player.getActiveHand() != Hand.OFF_HAND) {
               this.ticks = 0;
            } else {
               this.ticks++;
            }

            this.RRherNzuSJdB();
         } else {
            if (!var2.player.isUsingRiptide()) {
               if (var2.player.isUsingItem()) {
                  this.ticks++;
               } else {
                  this.ticks = 0;
                  this.cycleCounter = 0;
               }
            }

            this.kIQKLw4BLSpB(var2);
         }
      }
   }

   public void wtJPAG(MinecraftClient var1, pubVYsknFXwG8qcRLk var2, Hand var3, Hand var4) {
      if (this.itemMode.is("Old Grim")) {
         if (var1.player.getOffHandStack().getUseAction() == UseAction.NONE || var1.player.getMainHandStack().getUseAction() == UseAction.NONE) {
            sMogy9Rf9lD8m.interactItem(var3);
            sMogy9Rf9lD8m.interactItem(var4);
            var2.setCancelled(true);
         }
      } else if (this.itemMode.is("ReallyWorld")) {
         int[] var11 = var1.player.isJumping() ? new int[]{5, 5, 4} : new int[]{5, 5, 4};
         int var14 = var11[this.cycleCounter % var11.length];
         if (this.ticks >= var14) {
            var2.setCancelled(true);
            this.ticks = 0;
            this.cycleCounter++;
         }
      } else if (this.itemMode.is("SpookyTime")) {
         int[] var10 = new int[]{2, 2, 3};
         int var13 = var10[this.cycleCounter % 2];
         if (this.ticks >= var13) {
            var2.setCancelled(true);
            this.ticks = 0;
            this.cycleCounter++;
         }
      } else {
         if (this.itemMode.is("FunTimeCrossBow")) {
            boolean var5 = var1.player.getMainHandStack().getItem() instanceof CrossbowItem;
            boolean var6 = var1.player.getOffHandStack().getItem() instanceof CrossbowItem;
            if (var5 || var6) {
               int[] var7 = new int[]{1, 1, 1};
               int var8 = var7[this.cycleCounter % 1];
               if (this.ticks >= var8) {
                  var2.setCancelled(true);
                  this.ticks = 0;
                  this.cycleCounter++;
               }

               return;
            }
         }

         if (this.itemMode.is("FunTime") && this.ticks > 0 && var1.player.getItemUseTime() > 1) {
            boolean var9 = var1.player.getMainHandStack().getItem() instanceof CrossbowItem;
            boolean var12 = var1.player.getOffHandStack().getItem() instanceof CrossbowItem;
            if (var9 || var12) {
               var2.setCancelled(true);
               this.ticks = 0;
            } else if (var1.player.isOnGround() && this.kmav3gBZ(var1)) {
               var1.player
                  .networkHandler
                  .sendPacket(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, var1.player.getBlockPos().up(), Direction.DOWN));
               var2.setCancelled(true);
               this.ticks = 0;
            }
         }
      }
   }

   public void RRherNzuSJdB() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.forcedSprintDuringEat && var1.options != null) {
         if (!this.sprintWasPressedBeforeEat) {
            var1.options.sprintKey.setPressed(false);
         }

         this.forcedSprintDuringEat = false;
         this.sprintWasPressedBeforeEat = false;
      }
   }
}
