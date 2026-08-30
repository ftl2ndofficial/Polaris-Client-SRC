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


import net.minecraft.client.MinecraftClient;

@Ml5nP
@dtp3NYrM8Z
@esYAbDw
@VaQXV
@nGBvL
public final class StrafeModule extends Module {
   public final AoE3L6jZfsNi4Co rotation;
   public float lastYaw;
   public float lastPitch;
   public final StringSetting speed;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Strafe mode.",
         "Matrix",
         "Matrix",
         "Grim"
      )
   );

   public StrafeModule() {
      super("Strafe", "Stabilizes directional movement.", Category.MOVEMENT);
      this.speed = this.register(
         new StringSetting("Speed", "Strafe speed.", 0.32, 0.05, 1.0, 0.01)
      );
      this.rotation = new AoE3L6jZfsNi4Co(0.0F, 0.0F);
      this.speed.visibleWhen(() -> this.mode.is("Matrix"));
   }

   @Override
   public void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      this.lastYaw = var1.player != null ? var1.player.getYaw() : 0.0F;
      this.lastPitch = var1.player != null ? var1.player.getPitch() : 0.0F;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         boolean var2 = qivZ0AmtpvWKgoI.hasPlayerMovement();
         float var3 = var1.player.getYaw();
         if (this.mode.is("Matrix")) {
            this.lseYEDNut(var2);
         } else if (this.mode.is("Grim")) {
            this.ujUFNdqqF(var1, var2);
         }

         this.lastYaw = var3;
         this.lastPitch = var1.player.getPitch();
      }
   }

   public void lseYEDNut(boolean var1) {
      if (var1) {
         qivZ0AmtpvWKgoI.moveYaw(MinecraftClient.getInstance().player.getYaw());
         qivZ0AmtpvWKgoI.setVelocity(this.speed.getValue() * 1.5);
      } else {
         qivZ0AmtpvWKgoI.setVelocity(0.0);
      }
   }

   public void ujUFNdqqF(MinecraftClient var1, boolean var2) {
      if (var2) {
         float var3 = qivZ0AmtpvWKgoI.moveYaw(var1.player.getYaw());
         this.rotation.setYaw(var3);
         this.rotation.setPitch(var1.player.getPitch());
         if (AuraModule.target == null) {
            RotationManager.INSTANCE.rotateTo(this.rotation, 1, muAcguSsgkLoLygyj.DEFAULT, DC4uNG7wp8kfVyE3.HIGH_IMPORTANCE_1, this);
         }
      }
   }
}
