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


@esYAbDw
public class DYYMacSudriHuEw {
   public int waitStopDelayMax;
   public int preSwapDelayMax;
   public int preSwapDelayMin;
   public int waitStopDelayMin;
   public int postSwapDelayMin;
   public double velocityThreshold;
   public int preStopDelayMax;
   public boolean closeInventory;
   public int resumeDelayMax;
   public boolean stopSprint;
   public int preStopDelayMin;
   public boolean stopMovement = true;
   public int resumeDelayMin;
   public int postSwapDelayMax;

   public DYYMacSudriHuEw() {
      this.stopSprint = true;
      this.closeInventory = true;
      this.preStopDelayMin = 0;
      this.preStopDelayMax = 50;
      this.waitStopDelayMin = 50;
      this.waitStopDelayMax = 150;
      this.preSwapDelayMin = 20;
      this.preSwapDelayMax = 100;
      this.postSwapDelayMin = 20;
      this.postSwapDelayMax = 80;
      this.resumeDelayMin = 50;
      this.resumeDelayMax = 150;
      this.velocityThreshold = 0.001;
   }

   public int randomWaitStopDelay() {
      return this.YB3KfWDoa(this.waitStopDelayMin, this.waitStopDelayMax);
   }

   public DYYMacSudriHuEw velocityThreshold(double var1) {
      this.velocityThreshold = var1;
      return this;
   }

   public DYYMacSudriHuEw resumeDelay(int var1, int var2) {
      this.resumeDelayMin = var1;
      this.resumeDelayMax = var2;
      return this;
   }

   public boolean shouldStopMovement() {
      return this.stopMovement;
   }

   public static DYYMacSudriHuEw legit() {
      return new DYYMacSudriHuEw()
         .stopMovement(true)
         .stopSprint(true)
         .preStopDelay(0, 10)
         .waitStopDelay(40, 80)
         .preSwapDelay(15, 40)
         .postSwapDelay(15, 30)
         .resumeDelay(25, 50);
   }

   public DYYMacSudriHuEw stopMovement(boolean var1) {
      this.stopMovement = var1;
      return this;
   }

   public static DYYMacSudriHuEw instantWithStop() {
      return new DYYMacSudriHuEw()
         .stopMovement(true)
         .stopSprint(true)
         .preStopDelay(0, 0)
         .waitStopDelay(15, 30)
         .preSwapDelay(0, 5)
         .postSwapDelay(0, 5)
         .resumeDelay(10, 20);
   }

   public DYYMacSudriHuEw postSwapDelay(int var1, int var2) {
      this.postSwapDelayMin = var1;
      this.postSwapDelayMax = var2;
      return this;
   }

   public int randomResumeDelay() {
      return this.YB3KfWDoa(this.resumeDelayMin, this.resumeDelayMax);
   }

   public DYYMacSudriHuEw waitStopDelay(int var1, int var2) {
      this.waitStopDelayMin = var1;
      this.waitStopDelayMax = var2;
      return this;
   }

   public int randomPreSwapDelay() {
      return this.YB3KfWDoa(this.preSwapDelayMin, this.preSwapDelayMax);
   }

   public int randomPostSwapDelay() {
      return this.YB3KfWDoa(this.postSwapDelayMin, this.postSwapDelayMax);
   }

   public int YB3KfWDoa(int var1, int var2) {
      return var1 >= var2 ? var1 : var1 + (int)(Math.random() * (var2 - var1 + 1));
   }

   public static DYYMacSudriHuEw defaults() {
      return new DYYMacSudriHuEw();
   }

   public DYYMacSudriHuEw closeInventory(boolean var1) {
      this.closeInventory = var1;
      return this;
   }

   public DYYMacSudriHuEw preSwapDelay(int var1, int var2) {
      this.preSwapDelayMin = var1;
      this.preSwapDelayMax = var2;
      return this;
   }

   public boolean shouldStopSprint() {
      return this.stopSprint;
   }

   public int randomPreStopDelay() {
      return this.YB3KfWDoa(this.preStopDelayMin, this.preStopDelayMax);
   }

   public DYYMacSudriHuEw preStopDelay(int var1, int var2) {
      this.preStopDelayMin = var1;
      this.preStopDelayMax = var2;
      return this;
   }

   public static DYYMacSudriHuEw instant() {
      return new DYYMacSudriHuEw()
         .stopMovement(false)
         .stopSprint(false)
         .preStopDelay(0, 0)
         .waitStopDelay(0, 0)
         .preSwapDelay(0, 0)
         .postSwapDelay(0, 0)
         .resumeDelay(0, 0);
   }

   public boolean shouldCloseInventory() {
      return this.closeInventory;
   }

   public DYYMacSudriHuEw stopSprint(boolean var1) {
      this.stopSprint = var1;
      return this;
   }

   public double getVelocityThreshold() {
      return this.velocityThreshold;
   }
}
