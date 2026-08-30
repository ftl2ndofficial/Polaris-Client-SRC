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


import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;

@VaQXV
public class rCWKCD2fTrqHAfz {
   public XkKvmK6MRjHyQ4 stage = XkKvmK6MRjHyQ4.PREPARE;
   public final HoHb6zipGTKw fireworkTimer;
   public float height;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final hRFlzWP8VhEsVk5U fireworkHandler;
   public boolean silentMode = true;
   public boolean reallyWorldMode;
   public final AxIQkWDSwDUAsYX attackHandler;
   public final jrEZgjgBLG9tSo armorSwapHandler;

   public rCWKCD2fTrqHAfz(jrEZgjgBLG9tSo var1, hRFlzWP8VhEsVk5U var2, AxIQkWDSwDUAsYX var3, HoHb6zipGTKw var4) {
      this.height = 30.0F;
      this.armorSwapHandler = var1;
      this.fireworkHandler = var2;
      this.attackHandler = var3;
      this.fireworkTimer = var4;
   }

   public void setReallyWorldMode(boolean var1) {
      this.reallyWorldMode = var1;
   }

   public void handleAttacking(LivingEntity var1, boolean var2) {
      if (MC.player != null) {
         if (var2 && !this.armorSwapHandler.isActive()) {
            int var3 = KZapcWnjSNNlJ.findChestArmorSlot();
            if (var3 != -1) {
               this.armorSwapHandler.startSwap(var3, this.silentMode);
            }
         } else {
            if (!var2 && !this.armorSwapHandler.isActive() && MC.player.distanceTo(var1) < 5.0F) {
               this.attackHandler.setPendingAttack(true);
               if (this.reallyWorldMode) {
                  this.attackHandler.setShouldDisableAfterAttack(true);
               } else {
                  this.stage = XkKvmK6MRjHyQ4.FLYING_UP;
                  this.fireworkTimer.reset();
               }
            }
         }
      }
   }

   public void handleTargetting(LivingEntity var1) {
      if (MC.player != null) {
         if (KZapcWnjSNNlJ.hasElytra() && MC.player.distanceTo(var1) < 12.0F && !this.armorSwapHandler.isActive()) {
            int var2 = KZapcWnjSNNlJ.findChestArmorSlot();
            if (var2 != -1) {
               this.armorSwapHandler.startSwap(var2, this.silentMode);
            }
         }

         if (MC.player.distanceTo(var1) < 16.0F) {
            this.stage = XkKvmK6MRjHyQ4.ATTACKING;
         }
      }
   }

   public void reset() {
      this.stage = XkKvmK6MRjHyQ4.PREPARE;
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public void setSilentMode(boolean var1) {
      this.silentMode = var1;
   }

   public void handlePrepare(boolean var1) {
      if (!var1) {
         int var2 = KZapcWnjSNNlJ.findElytraSlot();
         if (var2 != -1) {
            this.armorSwapHandler.startSwap(var2, this.silentMode);
         }
      } else {
         this.stage = XkKvmK6MRjHyQ4.FLYING_UP;
         this.fireworkTimer.reset();
      }
   }

   public XkKvmK6MRjHyQ4 getStage() {
      return this.stage;
   }

   public void handleFlyingUp(LivingEntity var1, boolean var2) {
      if (MC.player != null) {
         if (!var2) {
            this.stage = XkKvmK6MRjHyQ4.PREPARE;
         } else {
            if (MC.player.isGliding() && this.fireworkTimer.finished(300.0)) {
               this.fireworkHandler.useFirework(this.silentMode);
               this.fireworkTimer.reset();
            }

            if (MC.player.getY() - var1.getY() >= this.height) {
               this.stage = XkKvmK6MRjHyQ4.TARGETTING;
            }
         }
      }
   }
}
