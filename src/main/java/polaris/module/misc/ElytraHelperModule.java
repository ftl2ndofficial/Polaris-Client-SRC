package polaris.module.misc;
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


import java.util.List;
import net.minecraft.util.Hand;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

@nGBvL
@Ml5nP
@esYAbDw
public final class ElytraHelperModule extends Module {
   public boolean lastFireworkPressed;
   private final BindSetting swapBind = this.register(
      new BindSetting("Swap Bind", "Swap elytra/chestplate bind.", BGQxgKlDWAZ9mTia.NONE)
   );
   public final ModeSetting autoFirework;
   public boolean autoFireworkArmed;
   public wlKXqMzjWkHcKYqb fireworkPhase;
   public final HoHb6zipGTKw fireworkUseTimer;
   public static final List<Item> CHESTPLATES = List.of(
      Items.NETHERITE_CHESTPLATE, Items.DIAMOND_CHESTPLATE, Items.CHAINMAIL_CHESTPLATE, Items.IRON_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.LEATHER_CHESTPLATE
   );
   public static final int HOTBAR_RESTORE_DELAY_TICKS = 0;
   public static final int INVENTORY_SELECT_DELAY_TICKS = 0;
   public int restoreInventorySlot;
   public boolean lastSwapPressed;
   public final ModeSetting autoTakeoff;
   private final BindSetting fireworkBind = this.register(
      new BindSetting("Firework Bind", "Use firework bind.", BGQxgKlDWAZ9mTia.NONE)
   );
   public int previousHotbarSlot;
   public final HoHb6zipGTKw autoFireworkTimer;
   public static final int HOTBAR_SELECT_DELAY_TICKS = 0;
   public int fireworkPhaseTicks;
   public static final int INVENTORY_RESTORE_DELAY_TICKS = 0;

   public ElytraHelperModule() {
      super(
         "Elytra Helper",
         "Helps with elytra swapping and fireworks.",
         Category.MISC
      );
      this.autoTakeoff = this.register(
         new ModeSetting(
            "Auto Takeoff",
            "Automatically toggles jump for elytra takeoff.",
            false
         )
      );
      this.autoFirework = this.register(
         new ModeSetting(
            "Auto Firework",
            "Automatically uses firework after takeoff.",
            false
         )
      );
      this.autoFireworkTimer = new HoHb6zipGTKw();
      this.fireworkUseTimer = new HoHb6zipGTKw();
      this.fireworkPhase = wlKXqMzjWkHcKYqb.IDLE;
      this.previousHotbarSlot = -1;
      this.restoreInventorySlot = -1;
      this.autoFirework.visibleWhen(this.autoTakeoff::getValue);
   }

   public void RuPmoNwSm() {
      this.autoFireworkArmed = this.autoTakeoff.getValue() && this.autoFirework.getValue();
      this.autoFireworkTimer.reset();
   }

   @F2Bz9ynN4nZas
   public void c2YC9kn95ApG(DgEtuYpTZlq var1) {
      if (mc.player != null) {
         if (this.autoTakeoff.getValue() && KZapcWnjSNNlJ.isElytraEquipped() && KZapcWnjSNNlJ.isElytraUsable()) {
            var1.setJumping(mc.player.age % 2 == 0);
            if (!mc.player.isGliding()) {
               this.autoFireworkTimer.reset();
            }
         }
      }
   }

   public Slot yOYrcxiNx5() {
      return KZapcWnjSNNlJ.isElytraEquipped() ? xAMMaal5bV.getSlot(CHESTPLATES) : xAMMaal5bV.getSlot(Items.ELYTRA);
   }

   public void rNNcTMNcds(wlKXqMzjWkHcKYqb var1, int var2) {
      this.fireworkPhase = var1;
      this.fireworkPhaseTicks = Math.max(0, var2);
   }

   @F2Bz9ynN4nZas
   public void rcRXyfX6c(FKPigiXjLUwOf0 var1) {
      if (mc.player != null && mc.world != null) {
         this.EEc4cH();
         boolean var2 = HcY9pqyxa3C0jHE2s.isHeld(mc, this.swapBind);
         boolean var3 = HcY9pqyxa3C0jHE2s.isHeld(mc, this.fireworkBind);
         if (mc.currentScreen != null) {
            this.lastSwapPressed = var2;
            this.lastFireworkPressed = var3;
         } else {
            if (!this.lastSwapPressed && var2 && !this.DsffHU()) {
               this.vyXoIHZHa();
            }

            if (!this.lastFireworkPressed && var3 && !this.DsffHU()) {
               this.FWVELLEmTib();
            }

            this.HamAliwV();
            this.lastSwapPressed = var2;
            this.lastFireworkPressed = var3;
         }
      } else {
         this.ZdYmBDI();
      }
   }

   public void HamAliwV() {
      if (mc.player != null) {
         if (!this.autoTakeoff.getValue() || !this.autoFirework.getValue()) {
            this.autoFireworkArmed = false;
         } else if (this.autoFireworkArmed && mc.currentScreen == null && !this.DsffHU()) {
            if (KZapcWnjSNNlJ.isElytraEquipped() && mc.player.isGliding() && this.autoFireworkTimer.finished(75.0)) {
               this.FWVELLEmTib();
               this.autoFireworkArmed = false;
               this.autoFireworkTimer.reset();
            }
         }
      }
   }

   public void ZdYmBDI() {
      this.autoFireworkArmed = false;
      this.lastSwapPressed = false;
      this.lastFireworkPressed = false;
      this.autoFireworkTimer.reset();
      this.fireworkUseTimer.reset();
      this.yySjnXs();
   }

   public void EEc4cH() {
      if (this.fireworkPhase != wlKXqMzjWkHcKYqb.IDLE) {
         if (mc.player == null || mc.interactionManager == null || mc.currentScreen != null) {
            this.yySjnXs();
         } else if (this.fireworkPhaseTicks > 0) {
            this.fireworkPhaseTicks--;
         } else {
            switch (this.fireworkPhase) {
               case WAIT_SWAP:
                  if (!dnDbeO1iju1PmjV.isIdle()) {
                     return;
                  }

                  this.rNNcTMNcds(wlKXqMzjWkHcKYqb.WAIT_SELECTED, 0);
                  break;
               case WAIT_SELECTED:
                  this.rNNcTMNcds(wlKXqMzjWkHcKYqb.USE, 0);
                  break;
               case WAIT_RESTORE:
                  if (mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
                     mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                     mc.player.swingHand(Hand.MAIN_HAND);
                     this.fireworkUseTimer.reset();
                  }

                  this.rNNcTMNcds(wlKXqMzjWkHcKYqb.RESTORE, this.restoreInventorySlot != -1 ? 0 : 0);
                  break;
               case USE:
                  if (this.restoreInventorySlot != -1) {
                     this.Tu1eqUcYE(this.restoreInventorySlot, this.previousHotbarSlot);
                     this.rNNcTMNcds(wlKXqMzjWkHcKYqb.WAIT_RESTORE, 0);
                  } else if (this.previousHotbarSlot >= 0 && this.previousHotbarSlot <= 8) {
                     KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.previousHotbarSlot);
                     this.yySjnXs();
                  } else {
                     this.yySjnXs();
                  }
                  break;
               case IDLE:
                  if (!dnDbeO1iju1PmjV.isIdle()) {
                     return;
                  }

                  this.yySjnXs();
                  break;
               default:
                  this.yySjnXs();
            }
         }
      }
   }

   public void vyXoIHZHa() {
      Slot var1 = this.yOYrcxiNx5();
      boolean var2 = !KZapcWnjSNNlJ.isElytraEquipped();
      if (var1 == null) {
         Bh6VZ2uTGrXY.brandmessage(var2 ? "No elytra found." : "No chestplate found.");
      } else {
         xAMMaal5bV.moveItem(var1, 6, this.aaChAs(), true);
         Bh6VZ2uTGrXY.brandmessage(
            var2 ? "Swapped to elytra." : "Swapped to chestplate."
         );
         if (var2) {
            this.RuPmoNwSm();
         } else {
            this.autoFireworkArmed = false;
         }
      }
   }

   public boolean aaChAs() {
      return !xAMMaal5bV.isMoveMode("ReallyWorld");
   }

   public void FWVELLEmTib() {
      if (mc.player != null && KZapcWnjSNNlJ.isElytraEquipped()) {
         if (this.fireworkUseTimer.finished(1.0)) {
            if (!mc.player.getItemCooldownManager().isCoolingDown(Items.FIREWORK_ROCKET.getDefaultStack())) {
               this.previousHotbarSlot = mc.player.getInventory().getSelectedSlot();
               this.restoreInventorySlot = -1;
               if (mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
                  this.rNNcTMNcds(wlKXqMzjWkHcKYqb.USE, 0);
               } else {
                  int var1 = xAMMaal5bV.findHotbarSlot(Items.FIREWORK_ROCKET);
                  if (var1 != -1) {
                     KZapcWnjSNNlJ.syncSelectedHotbarSlot(var1);
                     this.rNNcTMNcds(wlKXqMzjWkHcKYqb.WAIT_SELECTED, 0);
                  } else {
                     int var2 = xAMMaal5bV.findInventorySlot(Items.FIREWORK_ROCKET);
                     if (var2 != -1) {
                        this.restoreInventorySlot = var2;
                        this.Tu1eqUcYE(var2, this.previousHotbarSlot);
                        this.rNNcTMNcds(wlKXqMzjWkHcKYqb.WAIT_SWAP, 0);
                     }
                  }
               }
            }
         }
      }
   }

   public void yySjnXs() {
      this.fireworkPhase = wlKXqMzjWkHcKYqb.IDLE;
      this.fireworkPhaseTicks = 0;
      this.previousHotbarSlot = -1;
      this.restoreInventorySlot = -1;
   }

   public boolean DsffHU() {
      return !dnDbeO1iju1PmjV.script.isFinished()
         || !dnDbeO1iju1PmjV.postScript.isFinished()
         || !xAMMaal5bV.isSwapAndUseIdle()
         || this.fireworkPhase != wlKXqMzjWkHcKYqb.IDLE;
   }

   @Override
   public void onDisable() {
      this.ZdYmBDI();
   }

   public void Tu1eqUcYE(int var1, int var2) {
      dnDbeO1iju1PmjV.addTask(() -> xAMMaal5bV.swap(var1, var2, false));
   }

   @F2Bz9ynN4nZas
   public void GN4E1pE(UrHI40hxoTZhRF7K var1) {
      if (mc.player != null && mc.world != null && mc.currentScreen == null && !this.DsffHU()) {
         if (HcY9pqyxa3C0jHE2s.matchesScroll(var1, this.swapBind)) {
            var1.setCancelled(true);
            this.vyXoIHZHa();
         }

         if (HcY9pqyxa3C0jHE2s.matchesScroll(var1, this.fireworkBind)) {
            var1.setCancelled(true);
            this.FWVELLEmTib();
         }
      }
   }
}
