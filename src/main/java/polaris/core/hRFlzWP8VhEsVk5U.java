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
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@Ml5nP
public class hRFlzWP8VhEsVk5U {
   public int slot;
   public ko8eaOOSJPAoAU phase;
   public final Aw5r9MIfAN movement = new Aw5r9MIfAN();
   public final q54LIDq7mya8buI settingsProvider;
   public long phaseStartTime;
   public int currentDelay;
   public int savedSlot;
   public boolean fromInventory;
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public hRFlzWP8VhEsVk5U(q54LIDq7mya8buI var1) {
      this.phase = ko8eaOOSJPAoAU.IDLE;
      this.slot = -1;
      this.savedSlot = -1;
      this.settingsProvider = var1;
   }

   public void forceRestore() {
      if (this.movement.isBlocked()) {
         this.movement.restoreFromCurrent();
      }
   }

   public void KhMLZd(ko8eaOOSJPAoAU var1, int var2) {
      this.phase = var1;
      this.phaseStartTime = System.currentTimeMillis();
      this.currentDelay = var2;
   }

   public void awsySoLOt() {
      AoE3L6jZfsNi4Co var1 = RotationManager.INSTANCE.getRotation();
      if (var1 == null) {
         var1 = OFww0FhIhm17IKBU.cameraAngle();
      }

      KZapcWnjSNNlJ.sendUsePacket(Hand.MAIN_HAND, var1.getYaw(), var1.getPitch());
   }

   public void processLoop() {
      int var1 = 0;

      while (this.phase != ko8eaOOSJPAoAU.IDLE && var1++ < 10 && this.lP1dnnctZP()) {
      }
   }

   public Aw5r9MIfAN getMovement() {
      return this.movement;
   }

   public void xIPcFqyxImW() {
      if (MC.player != null && MC.getNetworkHandler() != null) {
         int var1 = KZapcWnjSNNlJ.findHotbarItem(Items.FIREWORK_ROCKET);
         if (var1 != -1) {
            int var5 = MC.player.getInventory().getSelectedSlot();
            if (var1 != var5) {
               MC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var1));
            }

            this.awsySoLOt();
            if (var1 != var5) {
               MC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var5));
            }
         } else {
            int var2 = KZapcWnjSNNlJ.findItemInInventory(Items.FIREWORK_ROCKET);
            if (var2 != -1) {
               int var3 = MC.player.getInventory().getSelectedSlot();
               int var4 = KZapcWnjSNNlJ.wrapSlot(var2);
               KZapcWnjSNNlJ.click(var4, var3, SlotActionType.SWAP);
               this.awsySoLOt();
               KZapcWnjSNNlJ.click(var4, var3, SlotActionType.SWAP);
               KZapcWnjSNNlJ.closeScreen();
            }
         }
      }
   }

   public void reset() {
      this.movement.reset();
      this.phase = ko8eaOOSJPAoAU.IDLE;
      this.slot = -1;
      this.savedSlot = -1;
      this.fromInventory = false;
      this.phaseStartTime = 0L;
      this.currentDelay = 0;
   }

   public void useFirework(boolean var1) {
      if (var1) {
         this.xIPcFqyxImW();
      } else {
         this.gaPxIkPHRx();
      }
   }

   public boolean lP1dnnctZP() {
      if (MC.player == null) {
         this.reset();
         return false;
      }

      long var1 = System.currentTimeMillis() - this.phaseStartTime;
      DYYMacSudriHuEw var3 = this.settingsProvider.get();
      switch (this.phase) {
         case PRE_STOP:
            if (var1 >= this.currentDelay) {
               this.movement.saveState();
               this.movement.block();
               if (var3.shouldStopSprint()) {
                  this.movement.stopSprint();
               }

               this.KhMLZd(ko8eaOOSJPAoAU.STOPPING, 0);
               return true;
            }
            break;
         case STOPPING:
            this.movement.block();
            if (var3.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            this.KhMLZd(ko8eaOOSJPAoAU.WAIT_STOP, var3.randomWaitStopDelay());
            return this.currentDelay == 0;
         case WAIT_STOP:
            this.movement.block();
            if (!this.movement.isPlayerStopped(var3.getVelocityThreshold()) && var1 < this.currentDelay) {
               break;
            }

            this.KhMLZd(ko8eaOOSJPAoAU.PRE_SWAP, var3.randomPreSwapDelay());
            return this.currentDelay == 0;
         case PRE_SWAP:
            this.movement.block();
            if (var1 >= this.currentDelay) {
               this.KhMLZd(ko8eaOOSJPAoAU.SWAP_TO_HAND, 0);
               return true;
            }
            break;
         case SWAP_TO_HAND:
            KZapcWnjSNNlJ.click(KZapcWnjSNNlJ.wrapSlot(this.slot), MC.player.getInventory().getSelectedSlot(), SlotActionType.SWAP);
            this.KhMLZd(ko8eaOOSJPAoAU.AWAIT_ITEM, 0);
            return true;
         case AWAIT_ITEM:
            if (MC.player.getMainHandStack().getItem() == Items.FIREWORK_ROCKET) {
               this.KhMLZd(ko8eaOOSJPAoAU.USE, 0);
               return true;
            }
            break;
         case USE:
            this.awsySoLOt();
            MC.player.swingHand(Hand.MAIN_HAND);
            this.KhMLZd(ko8eaOOSJPAoAU.POST_USE, var3.randomPostSwapDelay());
            return this.currentDelay == 0;
         case POST_USE:
            if (var1 >= this.currentDelay) {
               if (this.fromInventory) {
                  this.KhMLZd(ko8eaOOSJPAoAU.SWAP_BACK, 0);
               } else {
                  KZapcWnjSNNlJ.selectSlot(this.savedSlot);
                  this.KhMLZd(ko8eaOOSJPAoAU.RESUMING, var3.randomResumeDelay());
               }

               return true;
            }
            break;
         case SWAP_BACK:
            KZapcWnjSNNlJ.click(KZapcWnjSNNlJ.wrapSlot(this.slot), MC.player.getInventory().getSelectedSlot(), SlotActionType.SWAP);
            KZapcWnjSNNlJ.selectSlot(this.savedSlot);
            if (var3.shouldCloseInventory()) {
               KZapcWnjSNNlJ.closeScreen();
            }

            this.KhMLZd(ko8eaOOSJPAoAU.RESUMING, var3.randomResumeDelay());
            return this.currentDelay == 0;
         case RESUMING:
            if (var1 >= this.currentDelay) {
               this.movement.restoreFromCurrent();
               this.reset();
            }
      }

      return false;
   }

   public void gaPxIkPHRx() {
      if (MC.player != null) {
         this.savedSlot = MC.player.getInventory().getSelectedSlot();
         int var1 = KZapcWnjSNNlJ.findHotbarItem(Items.FIREWORK_ROCKET);
         if (var1 != -1) {
            this.slot = var1;
            this.fromInventory = false;
            KZapcWnjSNNlJ.selectSlot(this.slot);
            this.KhMLZd(ko8eaOOSJPAoAU.AWAIT_ITEM, 0);
         } else {
            int var2 = KZapcWnjSNNlJ.findItemInInventory(Items.FIREWORK_ROCKET);
            if (var2 != -1) {
               this.slot = var2;
               this.fromInventory = true;
               DYYMacSudriHuEw var3 = this.settingsProvider.get();
               this.KhMLZd(
                  var3.shouldStopMovement() ? ko8eaOOSJPAoAU.PRE_STOP : ko8eaOOSJPAoAU.SWAP_TO_HAND, var3.shouldStopMovement() ? var3.randomPreStopDelay() : 0
               );
            }
         }
      }
   }

   public boolean isActive() {
      return this.phase != ko8eaOOSJPAoAU.IDLE;
   }
}
