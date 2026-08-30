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


import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;

@nGBvL
@VaQXV
@esYAbDw
@SRt3sbY
public class Aw5r9MIfAN {
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public boolean sprint;
   public boolean jump;
   public boolean left;
   public boolean forward;
   public boolean right;
   public boolean blocked;
   public boolean back;
   public boolean saved = false;

   public Aw5r9MIfAN() {
      this.blocked = false;
   }

   public boolean isBlocked() {
      return this.blocked;
   }

   public boolean DAqGYIn(KeyBinding var1) {
      return InputUtil.isKeyPressed(mc.getWindow(), InputUtil.fromTranslationKey(var1.getBoundKeyTranslationKey()).getCode());
   }

   public void restore() {
      if (this.saved) {
         mc.options.forwardKey.setPressed(this.forward && this.DAqGYIn(mc.options.forwardKey));
         mc.options.backKey.setPressed(this.back && this.DAqGYIn(mc.options.backKey));
         mc.options.leftKey.setPressed(this.left && this.DAqGYIn(mc.options.leftKey));
         mc.options.rightKey.setPressed(this.right && this.DAqGYIn(mc.options.rightKey));
         mc.options.jumpKey.setPressed(this.jump && this.DAqGYIn(mc.options.jumpKey));
         this.blocked = false;
         this.saved = false;
      }
   }

   public boolean isPlayerStopped(double var1) {
      if (mc.player == null) {
         return true;
      }

      double var3 = Math.abs(mc.player.getVelocity().x);
      double var5 = Math.abs(mc.player.getVelocity().z);
      return var3 < var1 && var5 < var1;
   }

   public void saveState() {
      if (mc.player != null) {
         this.forward = this.TElpIYCp2T(mc.options.forwardKey);
         this.back = this.TElpIYCp2T(mc.options.backKey);
         this.left = this.TElpIYCp2T(mc.options.leftKey);
         this.right = this.TElpIYCp2T(mc.options.rightKey);
         this.jump = this.TElpIYCp2T(mc.options.jumpKey);
         this.sprint = mc.player.isSprinting();
         this.saved = true;
      }
   }

   public void restoreFromCurrent() {
      mc.options.forwardKey.setPressed(this.DAqGYIn(mc.options.forwardKey));
      mc.options.backKey.setPressed(this.DAqGYIn(mc.options.backKey));
      mc.options.leftKey.setPressed(this.DAqGYIn(mc.options.leftKey));
      mc.options.rightKey.setPressed(this.DAqGYIn(mc.options.rightKey));
      mc.options.jumpKey.setPressed(this.DAqGYIn(mc.options.jumpKey));
      mc.options.sprintKey.setPressed(this.DAqGYIn(mc.options.sprintKey));
      this.blocked = false;
   }

   public void reset() {
      this.saved = false;
      this.blocked = false;
   }

   public void block() {
      if (mc.player != null) {
         mc.options.forwardKey.setPressed(false);
         mc.options.backKey.setPressed(false);
         mc.options.leftKey.setPressed(false);
         mc.options.rightKey.setPressed(false);
         mc.options.jumpKey.setPressed(false);
         mc.options.sprintKey.setPressed(false);
         this.blocked = true;
      }
   }

   public void stopSprint() {
      if (mc.player != null) {
         mc.player.setSprinting(false);
         mc.options.sprintKey.setPressed(false);
      }
   }

   public boolean TElpIYCp2T(KeyBinding var1) {
      return var1.isPressed();
   }
}
