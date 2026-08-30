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


import java.util.ArrayList;
import java.util.List;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil.Key;
import org.lwjgl.glfw.GLFW;

@Ml5nP
@SRt3sbY
@VaQXV
@esYAbDw
public final class InventoryMoveModule extends Module {
   public boolean softClickSlowdown;
   public static final long DEFAULT_PHASE_DELAY_MS = 0L;
   public boolean closingScreen;
   public OhQpXvHuex movePhase;
   public long actionStartTime;
   public boolean wasBackPressed;
   public static final long FUN_TIME_CLOSE_MAX_DELAY_MS = 0L;
   public static final int FUN_TIME_CLOSE_PACKETS_PER_TICK = 440;
   public static final long FUN_TIME_CLOSE_DELAY_MS = 0L;
   public static InventoryMoveModule instance;
   public boolean wasRightPressed;
   public static final long FUN_TIME_RESTORE_DELAY_MS = 0L;
   public boolean playerFullyStopped;
   public static final double FUN_TIME_CLOSE_MAX_SPEED_SQ = 1.0E-4;
   public boolean inventoryOpened;
   public boolean bypassCloseEvent;
   public boolean keysOverridden;
   public boolean wasLeftPressed;
   public boolean packetsHeld;
   public boolean wasJumpPressed;
   public static final int FUN_TIME_PACKETS_PER_TICK = 440;
   public boolean delayedClosePending;
   private final KeybindSetting mode = new KeybindSetting(
      "Mode",
      "Inventory move bypass mode.",
      "Normal",
      "Normal",
      "FunTime"
   );
   public static final long FUN_TIME_PHASE_DELAY_MS = 0L;
   private final List<Packet<?>> packets = new ArrayList<>();
   public static final long FUN_TIME_SOFT_CLICK_DELAY_MS = 1L;
   public boolean wasForwardPressed;

   public InventoryMoveModule() {
      super(
         "Inventory Move",
         "Allows movement while screens are open.",
         Category.MOVEMENT
      );
      this.movePhase = OhQpXvHuex.READY;
      this.actionStartTime = 0L;
      this.playerFullyStopped = false;
      this.keysOverridden = false;
      this.inventoryOpened = false;
      this.packetsHeld = false;
      this.closingScreen = false;
      this.delayedClosePending = false;
      this.bypassCloseEvent = false;
      this.softClickSlowdown = false;
      this.register(this.mode);
      instance = this;
   }

   public void illTA9eQhs() {
      this.delayedClosePending = true;
      this.closingScreen = true;
      this.softClickSlowdown = false;
      this.vdWBvrCMQ();
      if (this.movePhase == OhQpXvHuex.READY) {
         this.K8imBSS();
         this.keysOverridden = false;
         this.inventoryOpened = true;
         this.movePhase = OhQpXvHuex.ALLOW_MOVEMENT;
      }

      if (this.movePhase == OhQpXvHuex.ALLOW_MOVEMENT) {
         this.movePhase = OhQpXvHuex.SLOWING_DOWN;
         this.actionStartTime = System.currentTimeMillis();
      }
   }

   @F2Bz9ynN4nZas
   public void sQdEF2JNrhN(DgEtuYpTZlq var1) {
      if (var1 != null && mc.player != null) {
         if (this.bCaN1J7F()) {
            var1.inputNone();
         } else if (this.Jea1IYACE()) {
            var1.setSprinting(true);
         } else {
            if (this.FFoJGdhBsO()) {
               var1.setSprinting(true);
            } else if (this.shouldSuppressSprintInput()) {
               var1.setSprinting(false);
            }
         }
      }
   }

   public boolean shouldSuppressSprintInput() {
      return this.softClickSlowdown && !this.delayedClosePending
         ? false
         : !this.PrRFeXdu8kI() && (this.closingScreen || this.movePhase != OhQpXvHuex.READY && !this.FFoJGdhBsO());
   }

   public long sYzHNj6cvj() {
      return this.LNB9rg() ? 0L : 0L;
   }

   public void Trr56ue(ClickSlotC2SPacket var1) {
      if (this.LNB9rg() && this.movePhase == OhQpXvHuex.ALLOW_MOVEMENT && this.Hxll0BxxRCc()) {
         SlotActionType var2 = var1.actionType();
         if (var2 == SlotActionType.PICKUP
            || var2 == SlotActionType.QUICK_CRAFT
            || var2 == SlotActionType.PICKUP_ALL
            || var2 == SlotActionType.QUICK_MOVE
            || var2 == SlotActionType.THROW) {
            this.softClickSlowdown = true;
            this.cFRyUKY();
            this.movePhase = OhQpXvHuex.SLOWING_DOWN;
            this.actionStartTime = System.currentTimeMillis();
         }
      }
   }

   public boolean bCaN1J7F() {
      return this.softClickSlowdown && !this.delayedClosePending
         ? false
         : this.LNB9rg()
            && (
               this.delayedClosePending
                  || this.movePhase == OhQpXvHuex.SLOWING_DOWN
                  || this.movePhase == OhQpXvHuex.SEND_PACKETS
                  || this.movePhase == OhQpXvHuex.CLOSE_SCREEN
                  || this.movePhase == OhQpXvHuex.SPEEDING_UP
            );
   }

   public void vdWBvrCMQ() {
      this.h1VweHS2ncM();
      if (mc.player != null) {
         mc.player.setSprinting(false);
      }
   }

   public boolean LNB9rg() {
      return "FunTime".equals(this.mode.getValue());
   }

   public void TSVFuB(Packet<?> var1) {
      if (!(var1 instanceof ClickSlotC2SPacket var2 && mc.player != null && var2.syncId() != mc.player.currentScreenHandler.syncId)) {
         sMogy9Rf9lD8m.sendPacketWithOutEvent(var1);
      }
   }

   public void OVk2tw() {
      if (mc.options != null) {
         mc.options.sprintKey.setPressed(this.ji9LBBmE(mc.options.sprintKey));
      }
   }

   public void kuYRaxMpwq() {
      if (!this.Hxll0BxxRCc()) {
         this.vdWBvrCMQ();
      } else {
         if (mc.options != null) {
            mc.options.sprintKey.setPressed(true);
         }

         if (mc.player != null && !mc.player.isSprinting()) {
            mc.player.setSprinting(true);
         }
      }
   }

   @F2Bz9ynN4nZas
   public void basF8jObZm(oCVjFdrMWuHqCUu9JJ var1) {
      if (!this.bypassCloseEvent) {
         this.closingScreen = true;
         this.vdWBvrCMQ();
         if (this.LNB9rg() && this.delayedClosePending) {
            var1.setCancelled(true);
         } else if (this.usmjgTo2(var1.getScreen())) {
            var1.setCancelled(true);
            this.illTA9eQhs();
         } else {
            if (this.packetsHeld && this.movePhase == OhQpXvHuex.ALLOW_MOVEMENT) {
               if (this.LNB9rg()) {
                  var1.setCancelled(true);
                  this.delayedClosePending = true;
               }

               this.movePhase = OhQpXvHuex.SLOWING_DOWN;
               this.actionStartTime = System.currentTimeMillis();
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void ofefUV(YTg1JxEMt7 var1) {
      if (var1.isSend() && var1.getPacket() instanceof CloseHandledScreenC2SPacket && this.LNB9rg() && this.usmjgTo2(mc.currentScreen) && !this.bypassCloseEvent) {
         var1.setCancelled(true);
         this.illTA9eQhs();
      } else if (var1.isSend()
         && var1.getPacket() instanceof ClickSlotC2SPacket var2
         && this.LNB9rg()
         && (this.packetsHeld || this.Hxll0BxxRCc())
         && dnDbeO1iju1PmjV.shouldSkipExecution()) {
         this.packets.add(var2);
         var1.setCancelled(true);
         this.packetsHeld = true;
         this.Trr56ue(var2);
      } else {
         if (var1.isReceive() && var1.getPacket() instanceof CloseScreenS2CPacket && this.o9aeuNX()) {
            var1.setCancelled(true);
         }
      }
   }

   public void ZGBwyKK6() {
      this.K8imBSS();
      this.movePhase = OhQpXvHuex.ALLOW_MOVEMENT;
      this.keysOverridden = false;
      this.packetsHeld = false;
   }

   public boolean o9aeuNX() {
      return this.LNB9rg()
         && (
            this.delayedClosePending
               || this.closingScreen
               || this.packetsHeld
               || this.movePhase == OhQpXvHuex.SLOWING_DOWN
               || this.movePhase == OhQpXvHuex.SEND_PACKETS
               || this.movePhase == OhQpXvHuex.CLOSE_SCREEN
               || this.movePhase == OhQpXvHuex.SPEEDING_UP
         );
   }

   @F2Bz9ynN4nZas
   public void SoIakwXyL(UrHI40hxoTZhRF7K var1) {
      if (MinecraftClient.getInstance().currentScreen != null && !(MinecraftClient.getInstance().currentScreen instanceof ChatScreen)) {
         var1.setCancelled(true);
      }
   }

   public boolean Jea1IYACE() {
      return this.softClickSlowdown && !this.delayedClosePending && dnDbeO1iju1PmjV.isMovementAllowed() && this.kOTiAZNoJj() && this.Hxll0BxxRCc();
   }

   public void K8imBSS() {
      this.wasForwardPressed = this.ji9LBBmE(mc.options.forwardKey);
      this.wasBackPressed = this.ji9LBBmE(mc.options.backKey);
      this.wasLeftPressed = this.ji9LBBmE(mc.options.leftKey);
      this.wasRightPressed = this.ji9LBBmE(mc.options.rightKey);
      this.wasJumpPressed = this.ji9LBBmE(mc.options.jumpKey);
   }

   public boolean FFoJGdhBsO() {
      return !this.closingScreen
         && dnDbeO1iju1PmjV.isMovementAllowed()
         && this.kOTiAZNoJj()
         && this.Hxll0BxxRCc()
         && (this.movePhase == OhQpXvHuex.READY || this.movePhase == OhQpXvHuex.ALLOW_MOVEMENT);
   }

   public boolean eggwnTP(long var1, long var3) {
      return this.toEiBL(var3) || var1 >= var3;
   }

   @Override
   public void onDisable() {
      dnDbeO1iju1PmjV.reset();
      this.RALJU1KpZE();
   }

   public void TExnNExC5() {
      for (int var1 = 0; var1 < 6; var1++) {
         long var2 = System.currentTimeMillis() - this.actionStartTime;
         boolean var4 = false;
         switch (this.movePhase) {
            case SPEEDING_UP:
               if (this.softClickSlowdown) {
                  this.cFRyUKY();
               } else if (!this.keysOverridden) {
                  mc.options.forwardKey.setPressed(false);
                  mc.options.backKey.setPressed(false);
                  mc.options.leftKey.setPressed(false);
                  mc.options.rightKey.setPressed(false);
                  mc.options.jumpKey.setPressed(false);
                  this.keysOverridden = true;
               }

               if (!this.softClickSlowdown) {
                  this.h1VweHS2ncM();
               }

               long var9 = this.OUVNJ4();
               if (!this.eggwnTP(var2, var9)) {
                  return;
               }

               this.movePhase = OhQpXvHuex.SEND_PACKETS;
               this.actionStartTime = System.currentTimeMillis();
               var4 = this.toEiBL(var9);
               break;
            case READY:
               if (this.kOTiAZNoJj()) {
                  dnDbeO1iju1PmjV.updateMoveKeys();
                  this.kuYRaxMpwq();
               }
               break;
            case SLOWING_DOWN:
               this.vdWBvrCMQ();
               if (this.gwDRA5XtyrqX(var2)) {
                  return;
               }

               this.TDtxaYSsL();
               this.movePhase = OhQpXvHuex.SPEEDING_UP;
               this.actionStartTime = System.currentTimeMillis();
               var4 = this.toEiBL(this.sYzHNj6cvj());
               break;
            case ALLOW_MOVEMENT:
               long var8 = this.sYzHNj6cvj();
               if (!this.eggwnTP(var2, var8)) {
                  if (this.softClickSlowdown) {
                     this.cFRyUKY();
                  } else if (this.LNB9rg()) {
                     this.vdWBvrCMQ();
                  }

                  return;
               }

               if (this.keysOverridden) {
                  this.B0Fci6Yi();
               }

               this.movePhase = OhQpXvHuex.FINISHED;
               var4 = true;
               break;
            case CLOSE_SCREEN:
               if (this.softClickSlowdown) {
                  this.cFRyUKY();
               } else {
                  this.h1VweHS2ncM();
               }

               if (!this.packets.isEmpty()) {
                  if (this.LNB9rg()) {
                     if (!this.eggwnTP(var2, 0L)) {
                        return;
                     }

                     int var5 = this.delayedClosePending ? 440 : 440;
                     int var6 = Math.min(var5, this.packets.size());

                     for (int var7 = 0; var7 < var6; var7++) {
                        this.TSVFuB(this.packets.remove(0));
                     }

                     this.actionStartTime = System.currentTimeMillis();
                     if (!this.packets.isEmpty()) {
                        return;
                     }
                  }

                  if (!this.packets.isEmpty()) {
                     this.packets.forEach(this::TSVFuB);
                     this.packets.clear();
                  }
               }

               this.packetsHeld = false;
               if (this.delayedClosePending) {
                  this.movePhase = OhQpXvHuex.CLOSE_SCREEN;
                  this.actionStartTime = System.currentTimeMillis();
                  var4 = this.toEiBL(0L);
               } else {
                  this.movePhase = OhQpXvHuex.SPEEDING_UP;
                  this.actionStartTime = System.currentTimeMillis();
                  var4 = this.toEiBL(this.sYzHNj6cvj());
               }
               break;
            case FINISHED:
               this.RALJU1KpZE();
               return;
            default:
               return;
         }

         if (!var4) {
            return;
         }
      }
   }

   public static InventoryMoveModule getInstance() {
      return instance;
   }

   public void sWiUWtuvWWD() {
      if (!this.PrRFeXdu8kI()) {
         boolean var1 = mc.currentScreen != null;
         if (var1 && !this.inventoryOpened && this.movePhase == OhQpXvHuex.READY) {
            this.closingScreen = false;
            this.ZGBwyKK6();
            this.inventoryOpened = true;
         }

         if (!var1 && this.inventoryOpened) {
            this.h1VweHS2ncM();
            if (this.packetsHeld && this.movePhase == OhQpXvHuex.ALLOW_MOVEMENT) {
               this.movePhase = OhQpXvHuex.SLOWING_DOWN;
               this.actionStartTime = System.currentTimeMillis();
            } else if (!this.packetsHeld) {
               this.RALJU1KpZE();
            }

            this.inventoryOpened = false;
            this.closingScreen = this.packetsHeld || this.delayedClosePending;
         } else {
            if (this.movePhase != OhQpXvHuex.READY) {
               this.TExnNExC5();
            }
         }
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
   }

   public boolean gwDRA5XtyrqX(long var1) {
      return !this.eggwnTP(var1, 0L);
   }

   public boolean usmjgTo2(Screen var1) {
      return this.LNB9rg() && var1 != null && !(var1 instanceof ChatScreen) && !(var1 instanceof rmQUkw6BvfSi);
   }

   public boolean toEiBL(long var1) {
      return var1 <= 1L;
   }

   public boolean PrRFeXdu8kI() {
      return mc.currentScreen instanceof rmQUkw6BvfSi;
   }

   @F2Bz9ynN4nZas
   public void r2mGwpx4l(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null) {
         this.sWiUWtuvWWD();
      } else {
         this.RALJU1KpZE();
      }
   }

   public boolean Hxll0BxxRCc() {
      return mc.options != null
         && (
            this.ji9LBBmE(mc.options.forwardKey)
               || this.ji9LBBmE(mc.options.backKey)
               || this.ji9LBBmE(mc.options.leftKey)
               || this.ji9LBBmE(mc.options.rightKey)
         );
   }

   public boolean shouldPreserveInventoryMovementInput() {
      return this.isEnabled() && !this.PrRFeXdu8kI() && this.kOTiAZNoJj() && dnDbeO1iju1PmjV.isMovementAllowed() && !this.bCaN1J7F();
   }

   public long OUVNJ4() {
      if (this.softClickSlowdown) {
         return 1L;
      } else {
         return this.LNB9rg() ? 0L : 0L;
      }
   }

   public boolean QLgpihrGO() {
      if (mc.player == null) {
         return false;
      }

      double var1 = mc.player.getVelocity().x;
      double var3 = mc.player.getVelocity().z;
      return var1 * var1 + var3 * var3 > 1.0E-4;
   }

   public float R8IkrKpA(float var1, float var2, float var3) {
      return var1 + (var2 - var1) * var3;
   }

   public void B0Fci6Yi() {
      boolean var1 = this.ji9LBBmE(mc.options.forwardKey);
      boolean var2 = this.ji9LBBmE(mc.options.backKey);
      boolean var3 = this.ji9LBBmE(mc.options.leftKey);
      boolean var4 = this.ji9LBBmE(mc.options.rightKey);
      boolean var5 = this.ji9LBBmE(mc.options.jumpKey);
      mc.options.forwardKey.setPressed(this.wasForwardPressed && var1);
      mc.options.backKey.setPressed(this.wasBackPressed && var2);
      mc.options.leftKey.setPressed(this.wasLeftPressed && var3);
      mc.options.rightKey.setPressed(this.wasRightPressed && var4);
      mc.options.jumpKey.setPressed(this.wasJumpPressed && var5);
      this.keysOverridden = false;
   }

   public void h1VweHS2ncM() {
      if (mc.options != null) {
         mc.options.sprintKey.setPressed(false);
      }
   }

   public void TDtxaYSsL() {
      if (this.delayedClosePending && mc.player != null) {
         this.bypassCloseEvent = true;

         try {
            xAMMaal5bV.closeScreen(false);
         } finally {
            this.bypassCloseEvent = false;
            this.delayedClosePending = false;
         }
      }
   }

   public void RALJU1KpZE() {
      if (this.keysOverridden) {
         this.B0Fci6Yi();
      }

      this.movePhase = OhQpXvHuex.READY;
      this.playerFullyStopped = false;
      this.inventoryOpened = false;
      this.packetsHeld = false;
      this.closingScreen = false;
      this.delayedClosePending = false;
      this.bypassCloseEvent = false;
      this.softClickSlowdown = false;
      this.packets.clear();
      this.OVk2tw();
   }

   public boolean ji9LBBmE(KeyBinding var1) {
      if (mc.getWindow() == null) {
         return false;
      }

      Key var2 = InputUtil.fromTranslationKey(var1.getBoundKeyTranslationKey());
      long var3 = mc.getWindow().getHandle();

      return switch (var2.getCategory()) {
         case KEYSYM -> InputUtil.isKeyPressed(mc.getWindow(), var2.getCode());
         case MOUSE -> GLFW.glfwGetMouseButton(var3, var2.getCode()) == 1;
         default -> false;
      };
   }

   public String getSelectedMode() {
      return this.mode.getValue();
   }

   public boolean kOTiAZNoJj() {
      return mc.currentScreen != null && !(mc.currentScreen instanceof ChatScreen);
   }

   public void cFRyUKY() {
      if (this.kOTiAZNoJj()) {
         dnDbeO1iju1PmjV.updateMoveKeys();
         this.kuYRaxMpwq();
      }
   }
}
