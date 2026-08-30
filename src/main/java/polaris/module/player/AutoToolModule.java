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


import java.util.Comparator;
import net.minecraft.util.Hand;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
public final class AutoToolModule extends Module {
   public final HoHb6zipGTKw breaking;
   public BlockPos lastBreakPos;
   public int previousSelectedSlot;
   private final HoHb6zipGTKw swap = new HoHb6zipGTKw();
   public final eiWpOwQC0R5ish4 swapBackScript;

   public AutoToolModule() {
      super(
         "Auto Tool",
         "Automatically selects the best tool for blocks.",
         Category.PLAYER
      );
      this.breaking = new HoHb6zipGTKw();
      this.swapBackScript = new eiWpOwQC0R5ish4();
      this.previousSelectedSlot = -1;
   }

   public int JolloEddV(Slot var1) {
      if (var1 == null) {
         return -1;
      }

      int var2 = xAMMaal5bV.getMenuSlotId(var1);
      return var2 >= 36 && var2 <= 44 ? var2 - 36 : -1;
   }

   @F2Bz9ynN4nZas
   public void ghyWKBGGY(x5k0diISQJim5igAr var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null) {
         if (!this.swapBackScript.isFinished() && this.swap.finished(350.0)) {
            Slot var3 = this.GvvFDyncRO(this.lastBreakPos);
            Slot var4 = xAMMaal5bV.mainHandSlot();
            if (!this.UizkVD6TI2ue(var3, var4) || this.breaking.finished(100.0)) {
               if (this.previousSelectedSlot != -1) {
                  xAMMaal5bV.switchTo(this.previousSelectedSlot);
                  this.previousSelectedSlot = -1;
               }

               this.swapBackScript.update();
               this.swap.reset();
            }
         }
      }
   }

   public boolean UizkVD6TI2ue(Slot var1, Slot var2) {
      return var1 != null && var2 != null ? xAMMaal5bV.getMenuSlotId(var1) == xAMMaal5bV.getMenuSlotId(var2) : var1 == var2;
   }

   public Slot GvvFDyncRO(BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Slot var3 = xAMMaal5bV.mainHandSlot();
      if (var2.player != null && var2.world != null && var1 != null) {
         BlockState var4 = var2.world.getBlockState(var1);
         if (var4.isAir()) {
            return var3;
         }

         Slot var5 = null;
         double var6 = 0.0;

         for (int var8 = 0; var8 < 9; var8++) {
            Slot var9 = var2.player.playerScreenHandler.getSlot(36 + var8);
            if (var9 != null && !var9.getStack().isEmpty()) {
               double var10 = var9.getStack().getMiningSpeedMultiplier(var4);
               if (var10 != 1.0 && var10 > var6) {
                  var6 = var10;
                  var5 = var9;
               }
            }
         }

         return var5 != null && var6 > 1.0
            ? var5
            : var2.player
               .playerScreenHandler
               .slots
               .stream()
               .filter(var0 -> !var0.getStack().isEmpty())
               .filter(var1x -> var1x.getStack().getMiningSpeedMultiplier(var4) != 1.0F)
               .max(Comparator.comparingDouble(var1x -> var1x.getStack().getMiningSpeedMultiplier(var4)))
               .orElse(var3);
      } else {
         return var3;
      }
   }

   public void vKBZWM5SYA() {
      this.lastBreakPos = null;
      this.previousSelectedSlot = -1;
      this.swap.reset();
      this.breaking.reset();
      this.swapBackScript.cleanup();
   }

   @Override
   public void onDisable() {
      this.vKBZWM5SYA();
   }

   @Override
   public void onEnable() {
      this.vKBZWM5SYA();
   }

   @F2Bz9ynN4nZas
   public void JARrKto(IEeCQHFZBBqEwyC var1) {
      final MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world != null) {
         this.breaking.reset();
         this.lastBreakPos = var1.blockPos();
         if (!var2.player.isCreative() && this.swapBackScript.isFinished() && this.swap.finished(350.0)) {
            final Slot var3 = this.GvvFDyncRO(this.lastBreakPos);
            Slot var4 = xAMMaal5bV.mainHandSlot();
            if (var3 != null && !this.UizkVD6TI2ue(var3, var4)) {
               int var5 = this.JolloEddV(var3);
               if (var5 != -1) {
                  if (this.previousSelectedSlot == -1) {
                     this.previousSelectedSlot = var2.player.getInventory().getSelectedSlot();
                  }

                  xAMMaal5bV.switchTo(var5);
                  this.swapBackScript.cleanup().addTickStep(0, new C9sQfmFlBrDD() {
                     @Override
                     public void perform() {
                        if (AutoToolModule.this.previousSelectedSlot != -1 && var2.player != null) {
                           xAMMaal5bV.switchTo(AutoToolModule.this.previousSelectedSlot);
                           AutoToolModule.this.previousSelectedSlot = -1;
                        }
                     }
                  });
               } else {
                  xAMMaal5bV.swapHand(var3, Hand.MAIN_HAND, true, true);
                  this.swapBackScript.cleanup().addTickStep(0, new C9sQfmFlBrDD() {
                     @Override
                     public void perform() {
                        xAMMaal5bV.swapHand(var3, Hand.MAIN_HAND, true, true);
                     }
                  });
               }

               this.swap.reset();
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void pHlCAf(UrHI40hxoTZhRF7K var1) {
      if (!this.swapBackScript.isFinished()) {
         var1.setCancelled(true);
      }
   }
}
