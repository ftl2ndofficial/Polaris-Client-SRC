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
@SRt3sbY
public class AdfLVWlvx7r0EOZ {
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public DYYMacSudriHuEw settings;
   public long phaseStartTime;
   public int currentDelay;
   public aDXbPRtpCMHNtwFGCJ phase = aDXbPRtpCMHNtwFGCJ.IDLE;
   public Runnable swapAction;
   public final Aw5r9MIfAN movement = new Aw5r9MIfAN();
   public Runnable onComplete;

   public AdfLVWlvx7r0EOZ() {
      this.settings = DYYMacSudriHuEw.defaults();
   }

   public void tick() {
      if (this.phase != aDXbPRtpCMHNtwFGCJ.IDLE && this.phase != aDXbPRtpCMHNtwFGCJ.FINISHED) {
         if (mc.player == null) {
            this.reset();
         } else {
            if (this.settings.shouldStopMovement() && this.phase != aDXbPRtpCMHNtwFGCJ.RESUMING && this.phase != aDXbPRtpCMHNtwFGCJ.FINISHED) {
               this.movement.block();
               if (this.settings.shouldStopSprint()) {
                  this.movement.stopSprint();
               }
            }

            boolean var1 = true;
            byte var2 = 10;

            for (int var3 = 0; var1 && var3 < var2; var1 = this.XVhiKWhD2f()) {
               var3++;
            }
         }
      }
   }

   public boolean isBlocking() {
      return this.movement.isBlocked() || this.isRunning() && this.settings.shouldStopMovement();
   }

   public void KcQLZdGeY(aDXbPRtpCMHNtwFGCJ var1, int var2) {
      this.phase = var1;
      this.phaseStartTime = System.currentTimeMillis();
      this.currentDelay = var2;
   }

   public aDXbPRtpCMHNtwFGCJ getPhase() {
      return this.phase;
   }

   public boolean isRunning() {
      return this.phase != aDXbPRtpCMHNtwFGCJ.IDLE && this.phase != aDXbPRtpCMHNtwFGCJ.FINISHED;
   }

   public void execute(Runnable var1, DYYMacSudriHuEw var2, Runnable var3) {
      if (this.phase == aDXbPRtpCMHNtwFGCJ.IDLE) {
         this.swapAction = var1;
         this.settings = var2 != null ? var2 : DYYMacSudriHuEw.defaults();
         this.onComplete = var3;
         if (this.settings.shouldStopMovement()) {
            this.movement.saveState();
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.PRE_STOP, this.settings.randomPreStopDelay());
         } else {
            this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.SWAPPING, 0);
         }
      }
   }

   public void execute(Runnable var1, DYYMacSudriHuEw var2) {
      this.execute(var1, var2, null);
   }

   public void reset() {
      this.phase = aDXbPRtpCMHNtwFGCJ.IDLE;
      this.swapAction = null;
      this.onComplete = null;
      this.movement.reset();
   }

   public void cancel() {
      if (this.movement.isBlocked()) {
         this.movement.restoreFromCurrent();
      }

      this.reset();
   }

   public boolean XVhiKWhD2f() {
      long var1 = System.currentTimeMillis() - this.phaseStartTime;
      switch (this.phase) {
         case FINISHED:
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            if (var1 >= this.currentDelay) {
               this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.STOPPING, 0);
               return true;
            }
            break;
         case WAIT_STOP:
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.WAIT_STOP, this.settings.randomWaitStopDelay());
            return this.currentDelay == 0;
         case POST_SWAP:
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            boolean var3 = this.movement.isPlayerStopped(this.settings.getVelocityThreshold());
            boolean var4 = var1 >= this.currentDelay;
            if (!var3 && !var4) {
               break;
            }

            this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.PRE_SWAP, this.settings.randomPreSwapDelay());
            return this.currentDelay == 0;
         case IDLE:
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            if (var1 >= this.currentDelay) {
               this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.SWAPPING, 0);
               return true;
            }
            break;
         case RESUMING:
            this.movement.block();
            if (this.settings.shouldStopSprint()) {
               this.movement.stopSprint();
            }

            if (this.swapAction != null) {
               this.swapAction.run();
            }

            this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.POST_SWAP, this.settings.randomPostSwapDelay());
            return this.currentDelay == 0;
         case SWAPPING:
            this.movement.block();
            if (var1 >= this.currentDelay) {
               if (this.settings.shouldCloseInventory()) {
                  KZapcWnjSNNlJ.closeScreen();
               }

               this.KcQLZdGeY(aDXbPRtpCMHNtwFGCJ.RESUMING, this.settings.randomResumeDelay());
               return this.currentDelay == 0;
            }
            break;
         case PRE_SWAP:
            if (var1 >= this.currentDelay) {
               if (this.settings.shouldStopMovement()) {
                  this.movement.restoreFromCurrent();
               }

               this.phase = aDXbPRtpCMHNtwFGCJ.FINISHED;
               if (this.onComplete != null) {
                  this.onComplete.run();
               }

               this.reset();
               return false;
            }
      }

      return false;
   }
}
