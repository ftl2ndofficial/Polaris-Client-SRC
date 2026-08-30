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


import net.minecraft.client.MinecraftClient;

@nGBvL
@Ml5nP
@VaQXV
@esYAbDw
public class jrEZgjgBLG9tSo {
   public int currentDelay;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public long phaseStartTime;
   public final DZmOIJjsvs2SMrEfX settingsProvider;
   public dVCf3jASoZ phase;
   public final Aw5r9MIfAN movement = new Aw5r9MIfAN();
   public int slot;

   public jrEZgjgBLG9tSo(DZmOIJjsvs2SMrEfX var1) {
      this.phase = dVCf3jASoZ.IDLE;
      this.slot = -1;
      this.settingsProvider = var1;
   }

   public void reset() {
      this.movement.reset();
      this.phase = dVCf3jASoZ.IDLE;
      this.slot = -1;
      this.phaseStartTime = 0L;
      this.currentDelay = 0;
   }

   public void forceRestore() {
      if (this.movement.isBlocked()) {
         this.movement.restoreFromCurrent();
      }
   }

   public boolean h9En9uq() {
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

               this.XEFUKeKEsfRJ(dVCf3jASoZ.STOPPING, 0);
               return true;
            }
            break;
         case STOPPING:
            this.movement.block();
            if (var3.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            this.XEFUKeKEsfRJ(dVCf3jASoZ.WAIT_STOP, var3.randomWaitStopDelay());
            return this.currentDelay == 0;
         case WAIT_STOP:
            this.movement.block();
            if (!this.movement.isPlayerStopped(var3.getVelocityThreshold()) && var1 < this.currentDelay) {
               break;
            }

            this.XEFUKeKEsfRJ(dVCf3jASoZ.PRE_SWAP, var3.randomPreSwapDelay());
            return this.currentDelay == 0;
         case PRE_SWAP:
            this.movement.block();
            if (var1 >= this.currentDelay) {
               this.XEFUKeKEsfRJ(dVCf3jASoZ.DO_SWAP, 0);
               return true;
            }
            break;
         case DO_SWAP:
            KZapcWnjSNNlJ.swap(KZapcWnjSNNlJ.wrapSlot(this.slot), 6);
            this.XEFUKeKEsfRJ(dVCf3jASoZ.POST_SWAP, var3.randomPostSwapDelay());
            return this.currentDelay == 0;
         case POST_SWAP:
            if (var1 >= this.currentDelay) {
               if (var3.shouldCloseInventory()) {
                  KZapcWnjSNNlJ.closeScreen();
               }

               this.XEFUKeKEsfRJ(dVCf3jASoZ.RESUMING, var3.randomResumeDelay());
               return this.currentDelay == 0;
            }
            break;
         case RESUMING:
            if (var1 >= this.currentDelay) {
               this.movement.restoreFromCurrent();
               this.reset();
            }
      }

      return false;
   }

   public Aw5r9MIfAN getMovement() {
      return this.movement;
   }

   public void startSwap(int var1, boolean var2) {
      if (var2) {
         int var4 = KZapcWnjSNNlJ.wrapSlot(var1);
         KZapcWnjSNNlJ.swap(var4, 6);
         KZapcWnjSNNlJ.closeScreen();
      } else {
         this.slot = var1;
         DYYMacSudriHuEw var3 = this.settingsProvider.get();
         this.XEFUKeKEsfRJ(var3.shouldStopMovement() ? dVCf3jASoZ.PRE_STOP : dVCf3jASoZ.DO_SWAP, var3.shouldStopMovement() ? var3.randomPreStopDelay() : 0);
      }
   }

   public void XEFUKeKEsfRJ(dVCf3jASoZ var1, int var2) {
      this.phase = var1;
      this.phaseStartTime = System.currentTimeMillis();
      this.currentDelay = var2;
   }

   public boolean isActive() {
      return this.phase != dVCf3jASoZ.IDLE;
   }

   public void processLoop() {
      int var1 = 0;

      while (this.phase != dVCf3jASoZ.IDLE && var1++ < 10 && this.h9En9uq()) {
      }
   }
}
