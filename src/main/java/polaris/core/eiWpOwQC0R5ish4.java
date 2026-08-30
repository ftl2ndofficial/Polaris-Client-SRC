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


import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.function.BooleanSupplier;

@VaQXV
public class eiWpOwQC0R5ish4 {
   public final List<gTNCsGRxfUwNbGDVH> scriptTickSteps;
   public final HoHb6zipGTKw time = new HoHb6zipGTKw();
   public int currentTickStepIndex;
   public final List<GAGCaXH4b2X> scriptSteps = Lists.newCopyOnWriteArrayList();
   public boolean interrupt;
   public int currentStepIndex;
   public yXGatbZlnyRdHrGNn loopStrategy;

   public eiWpOwQC0R5ish4() {
      this.scriptTickSteps = Lists.newCopyOnWriteArrayList();
      this.loopStrategy = new Td8EBgsyqB0OWPBQ3(1);
      this.cleanup();
   }

   public eiWpOwQC0R5ish4 addStep(int var1, ilADLTSleq var2, int var3) {
      return this.addStep(var1, var2, () -> true, var3);
   }

   public eiWpOwQC0R5ish4 addTickStep(int var1, ilADLTSleq var2, BooleanSupplier var3, int var4) {
      this.scriptTickSteps.add(new gTNCsGRxfUwNbGDVH(var1, var2, var3, var4));
      Collections.sort(this.scriptTickSteps);
      return this;
   }

   public eiWpOwQC0R5ish4 addTickStep(int var1, ilADLTSleq var2, int var3) {
      return this.addTickStep(var1, var2, () -> true, var3);
   }

   public void resetTime() {
      this.time.reset();
   }

   public eiWpOwQC0R5ish4 cleanup() {
      this.scriptSteps.clear();
      this.scriptTickSteps.clear();
      this.resetTime();
      this.resetStepIndex();
      return this;
   }

   public void update() {
      if ((!this.scriptSteps.isEmpty() || !this.scriptTickSteps.isEmpty()) && !this.interrupt) {
         this.scriptSteps.forEach(var1x -> {
            if (this.currentStepIndex < this.scriptSteps.size()) {
               GAGCaXH4b2X var2 = this.scriptSteps.get(this.currentStepIndex);
               if (var2.condition().getAsBoolean() && this.time.finished(var2.delay())) {
                  var2.action().perform();
                  this.currentStepIndex++;
                  this.resetTime();
                  if (this.loopStrategy.shouldLoop(this.currentStepIndex, this.scriptSteps.size())) {
                     this.resetStepIndex();
                     this.loopStrategy.onLoop();
                  }
               }
            }
         });
         if (this.currentTickStepIndex < this.scriptTickSteps.size()) {
            gTNCsGRxfUwNbGDVH var1 = this.scriptTickSteps.get(this.currentTickStepIndex);
            if (var1.condition().getAsBoolean() && var1.ticks() <= 0) {
               var1.action().perform();
               this.currentTickStepIndex++;
               this.resetTime();
               if (this.loopStrategy.shouldLoop(this.currentTickStepIndex, this.scriptTickSteps.size())) {
                  this.resetStepIndex();
                  this.loopStrategy.onLoop();
               }
            } else {
               var1.decrementTicks();
            }
         }

         this.currentStepIndex = Math.min(this.currentStepIndex, this.scriptSteps.size());
         this.currentTickStepIndex = Math.min(this.currentTickStepIndex, this.scriptTickSteps.size());
      }
   }

   public boolean isFinished() {
      return this.currentStepIndex >= this.scriptSteps.size()
         && this.currentTickStepIndex >= this.scriptTickSteps.size()
         && !this.interrupt
         && this.loopStrategy.isFinished();
   }

   public eiWpOwQC0R5ish4 addStep(int var1, ilADLTSleq var2, BooleanSupplier var3, int var4) {
      this.scriptSteps.add(new GAGCaXH4b2X(var1, var2, var3, var4));
      Collections.sort(this.scriptSteps);
      return this;
   }

   public eiWpOwQC0R5ish4 setLoopStrategy(yXGatbZlnyRdHrGNn var1) {
      this.loopStrategy = var1;
      return this;
   }

   public eiWpOwQC0R5ish4 cleanupIfFinished() {
      if (this.isFinished()) {
         this.cleanup();
      }

      return this;
   }

   public eiWpOwQC0R5ish4 addTickStep(int var1, ilADLTSleq var2) {
      return this.addTickStep(var1, var2, () -> true, 0);
   }

   public eiWpOwQC0R5ish4 addStep(int var1, ilADLTSleq var2, BooleanSupplier var3) {
      return this.addStep(var1, var2, var3, 0);
   }

   public eiWpOwQC0R5ish4 addStep(int var1, ilADLTSleq var2) {
      return this.addStep(var1, var2, () -> true, 0);
   }

   public eiWpOwQC0R5ish4 addTickStep(int var1, ilADLTSleq var2, BooleanSupplier var3) {
      return this.addTickStep(var1, var2, var3, 0);
   }

   public void resetStepIndex() {
      this.currentStepIndex = 0;
      this.currentTickStepIndex = 0;
   }
}
