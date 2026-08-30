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


import net.minecraft.util.Hand;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;

@nGBvL
@esYAbDw
@SRt3sbY
@VaQXV
public final class ClickpearlModule extends Module {
   public boolean wasForwardPressed;
   public static final long PRE_USE_DELAY_MS = 35L;
   public boolean wasBackPressed;
   public long lastUseTime;
   public static ClickpearlModule instance;
   public boolean keysOverridden;
   public boolean throwPearl;
   public int previousSlot;
   public int pendingHotbarSlot;
   private final BindSetting keySetting = this.register(
      new BindSetting(
         "Кнопка",
         "Кнопка для броска перки.",
         BGQxgKlDWAZ9mTia.keyboard(-1)
      )
   );
   public ZCBoD5xOlWFInW throwState;
   public boolean wasJumpPressed;
   public int pendingInventorySlotId;
   public boolean lastBindDown;
   public Kklzk5LomN6puO throwMode;
   public boolean wasLeftPressed;
   public static final long PRE_SWAP_DELAY_MS = 35L;
   public static final long PRE_RESTORE_DELAY_MS = 35L;
   public long actionTimer;
   public boolean wasRightPressed;

   public ClickpearlModule() {
      super("ClickPearl", "Click Pearl", Category.PLAYER);
      this.previousSlot = -1;
      this.pendingHotbarSlot = -1;
      this.pendingInventorySlotId = -1;
      this.throwState = ZCBoD5xOlWFInW.IDLE;
      this.throwMode = Kklzk5LomN6puO.NONE;
      instance = this;
   }

   @F2Bz9ynN4nZas
   public void VU8EVdtscPv(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = var1.getClient();
      if (mc.player != null && mc.world != null) {
         this.AQWcU1j(var2);
         if (this.throwState != ZCBoD5xOlWFInW.IDLE) {
            this.mCXADZ1suRrp();
            this.LZWELqXwq();
         } else if (this.throwPearl && mc.currentScreen == null) {
            if (System.currentTimeMillis() - this.lastUseTime >= 200L) {
               this.throwPearl = false;
               if (!mc.player.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())) {
                  if (mc.player.getOffHandStack().getItem() == Items.ENDER_PEARL) {
                     this.VtMHtTk(Kklzk5LomN6puO.OFFHAND, -1, -1);
                  } else {
                     int var3 = this.u3VPkmE();
                     if (var3 != -1) {
                        this.VtMHtTk(Kklzk5LomN6puO.HOTBAR, var3, -1);
                     } else {
                        int var4 = this.gXoGPuOEinvc();
                        if (var4 != -1) {
                           this.VtMHtTk(Kklzk5LomN6puO.INVENTORY, -1, KZapcWnjSNNlJ.wrapSlot(var4));
                        } else {
                           Bh6VZ2uTGrXY.brandmessage("Нету жемчуга");
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.LsRBJupv();
      }
   }

   public void fE1gOxVCNn() {
      this.mCXADZ1suRrp();
      if (this.pendingHotbarSlot != this.previousSlot && this.previousSlot != -1) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.previousSlot);
      }
   }

   public int gXoGPuOEinvc() {
      for (int var1 = 9; var1 < 36; var1++) {
         if (mc.player.getInventory().getStack(var1).getItem() == Items.ENDER_PEARL) {
            return var1;
         }
      }

      return -1;
   }

   public void LsRBJupv() {
      this.throwState = ZCBoD5xOlWFInW.IDLE;
      this.throwMode = Kklzk5LomN6puO.NONE;
      this.actionTimer = 0L;
      this.previousSlot = -1;
      this.pendingHotbarSlot = -1;
      this.pendingInventorySlotId = -1;
      this.keysOverridden = false;
   }

   public void yvvYmPe() {
      mc.interactionManager.interactItem(mc.player, Hand.OFF_HAND);
      mc.player.swingHand(Hand.OFF_HAND);
   }

   public void HY4ZRdsAMS() {
      if (this.pendingInventorySlotId != -1 && this.previousSlot != -1) {
         this.mCXADZ1suRrp();
         KZapcWnjSNNlJ.click(this.pendingInventorySlotId, this.previousSlot, SlotActionType.SWAP);
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.previousSlot);
      }
   }

   public static boolean shouldBypassInventoryMove() {
      return instance != null && instance.throwMode == Kklzk5LomN6puO.INVENTORY && instance.throwState != ZCBoD5xOlWFInW.IDLE;
   }

   public void VtMHtTk(Kklzk5LomN6puO var1, int var2, int var3) {
      this.throwMode = var1;
      this.previousSlot = mc.player.getInventory().getSelectedSlot();
      this.pendingHotbarSlot = var2;
      this.pendingInventorySlotId = var3;
      this.wasForwardPressed = mc.options.forwardKey.isPressed();
      this.wasBackPressed = mc.options.backKey.isPressed();
      this.wasLeftPressed = mc.options.leftKey.isPressed();
      this.wasRightPressed = mc.options.rightKey.isPressed();
      this.wasJumpPressed = mc.options.jumpKey.isPressed();
      this.keysOverridden = true;
      this.mCXADZ1suRrp();
      if (mc.player.isSprinting()) {
         mc.player.setSprinting(false);
      }

      this.throwState = ZCBoD5xOlWFInW.WAIT_BEFORE_SWAP;
      this.actionTimer = System.currentTimeMillis();
   }

   public void mCXADZ1suRrp() {
      mc.options.forwardKey.setPressed(false);
      mc.options.backKey.setPressed(false);
      mc.options.leftKey.setPressed(false);
      mc.options.rightKey.setPressed(false);
      mc.options.jumpKey.setPressed(false);
      mc.options.sprintKey.setPressed(false);
      if (mc.player.isSprinting()) {
         mc.player.setSprinting(false);
      }
   }

   public void pVlX0SwqFPx() {
      this.mCXADZ1suRrp();
      if (this.pendingHotbarSlot != this.previousSlot) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.pendingHotbarSlot);
      }

      mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
      mc.player.swingHand(Hand.MAIN_HAND);
   }

   public void KRWOXacwHC() {
      if (this.keysOverridden) {
         mc.options.forwardKey.setPressed(this.wasForwardPressed);
         mc.options.backKey.setPressed(this.wasBackPressed);
         mc.options.leftKey.setPressed(this.wasLeftPressed);
         mc.options.rightKey.setPressed(this.wasRightPressed);
         mc.options.jumpKey.setPressed(this.wasJumpPressed);
         this.keysOverridden = false;
      }
   }

   @Override
   public void onDisable() {
      this.throwPearl = false;
      this.lastUseTime = 0L;
      this.lastBindDown = false;
      this.KRWOXacwHC();
      this.LsRBJupv();
   }

   public void AQWcU1j(MinecraftClient var1) {
      if (var1.getWindow() != null && var1.currentScreen == null) {
         boolean var2 = this.keySetting.getValue().isDown(var1.getWindow().getHandle());
         if (var2 && !this.lastBindDown) {
            this.throwPearl = true;
         }

         this.lastBindDown = var2;
      } else {
         this.lastBindDown = false;
      }
   }

   public void RGxrbKj() {
      if (this.pendingInventorySlotId != -1 && this.previousSlot != -1) {
         this.mCXADZ1suRrp();
         mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
         mc.player.swingHand(Hand.MAIN_HAND);
      }
   }

   public void LZWELqXwq() {
      switch (this.throwState) {
         case IDLE:
            if (System.currentTimeMillis() - this.actionTimer < 35L) {
               return;
            }

            switch (this.throwMode) {
               case NONE:
                  this.xOJvJCBQ();
               case HOTBAR:
               case OFFHAND:
                  this.throwState = ZCBoD5xOlWFInW.WAIT_BEFORE_USE;
                  this.actionTimer = System.currentTimeMillis();
                  return;
               default:
                  this.LsRBJupv();
                  return;
            }
         case WAIT_BEFORE_RESTORE:
            if (System.currentTimeMillis() - this.actionTimer < 35L) {
               return;
            }

            switch (this.throwMode) {
               case HOTBAR:
                  this.yvvYmPe();
                  break;
               case OFFHAND:
                  this.pVlX0SwqFPx();
                  break;
               case NONE:
                  this.RGxrbKj();
                  break;
               default:
                  this.LsRBJupv();
                  return;
            }

            this.lastUseTime = System.currentTimeMillis();
            this.throwState = ZCBoD5xOlWFInW.WAIT_BEFORE_RESTORE;
            this.actionTimer = System.currentTimeMillis();
            break;
         case WAIT_BEFORE_USE:
            if (System.currentTimeMillis() - this.actionTimer < 35L) {
               return;
            }

            switch (this.throwMode) {
               case OFFHAND:
                  this.fE1gOxVCNn();
                  break;
               case NONE:
                  this.HY4ZRdsAMS();
            }

            this.KRWOXacwHC();
            this.LsRBJupv();
      }
   }

   public int u3VPkmE() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (mc.player.getInventory().getStack(var1).getItem() == Items.ENDER_PEARL) {
            return var1;
         }
      }

      return -1;
   }

   public void xOJvJCBQ() {
      if (this.pendingInventorySlotId != -1 && this.previousSlot != -1) {
         this.mCXADZ1suRrp();
         KZapcWnjSNNlJ.click(this.pendingInventorySlotId, this.previousSlot, SlotActionType.SWAP);
      }
   }
}
