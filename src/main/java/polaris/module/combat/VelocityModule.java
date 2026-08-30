package polaris.module.combat;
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


import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

@SRt3sbY
@dtp3NYrM8Z
@nGBvL
@VaQXV
@Ml5nP
public class VelocityModule extends Module {
   public int ccCooldown;
   public Vec3d pendingVelocity;
   public int grimTicks;
   public boolean flag;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Knockback reduce mode.",
         "New Grim",
         "New Grim",
         "Old Grim",
         "Matrix",
         "Normal"
      )
   );

   public VelocityModule() {
      super("Velocity", "Reduces or cancels knockback.", Category.COMBAT);
   }

   public void tdPMUOUqn(MinecraftClient var1) {
      if (this.pendingVelocity != null) {
         var1.player.setVelocity(this.pendingVelocity);
         this.pendingVelocity = null;
      }

      if (var1.player.hurtTime > 0 && !var1.player.isOnGround()) {
         double var2 = var1.player.getYaw() * (float) (Math.PI / 180.0);
         double var4 = Math.hypot(var1.player.getVelocity().x, var1.player.getVelocity().z);
         var1.player.setVelocity(-Math.sin(var2) * var4, var1.player.getVelocity().y, Math.cos(var2) * var4);
         var1.player.setSprinting(var1.player.age % 2 != 0);
      }
   }

   public void sFlWEmNLFb(MinecraftClient var1) {
      if (this.ccCooldown <= 0) {
         var1.player
            .networkHandler
            .sendPacket(
               new Full(
                  var1.player.getX(),
                  var1.player.getY(),
                  var1.player.getZ(),
                  var1.player.getYaw(),
                  var1.player.getPitch(),
                  var1.player.isOnGround(),
                  false
               )
            );
         var1.player
            .networkHandler
            .sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, BlockPos.ofFloored(var1.player.getEntityPos()), Direction.DOWN));
      }

      this.flag = false;
   }

   @Override
   public void onEnable() {
      this.grimTicks = 0;
      this.flag = false;
      this.ccCooldown = 0;
      this.pendingVelocity = null;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && !var1.player.isTouchingWater() && !var1.player.isSubmergedInWater()) {
         if (this.mode.is("Matrix")) {
            this.tdPMUOUqn(var1);
         }

         if (this.mode.is("New Grim") && this.flag) {
            this.sFlWEmNLFb(var1);
         }

         if (this.grimTicks > 0) {
            this.grimTicks--;
         }
      }
   }

   @F2Bz9ynN4nZas
   public void yBfqzM(YTg1JxEMt7 var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1.isReceive() && var2.player != null && !var2.player.isTouchingWater() && !var2.player.isSubmergedInWater() && !var2.player.isInLava()) {
         if (this.ccCooldown > 0) {
            this.ccCooldown--;
         } else {
            if (var1.getPacket() instanceof EntityVelocityUpdateS2CPacket var3 && var3.getEntityId() == var2.player.getId()) {
               this.bRQOPwaX(var1, var3);
            }

            if (this.mode.is("Old Grim") && var1.getPacket() instanceof CommonPingS2CPacket && this.grimTicks > 0) {
               var1.cancel();
               this.grimTicks--;
            }

            if (var1.getPacket() instanceof PlayerPositionLookS2CPacket && this.mode.is("New Grim")) {
               this.ccCooldown = 5;
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.pendingVelocity = null;
   }

   public void bRQOPwaX(YTg1JxEMt7 var1, EntityVelocityUpdateS2CPacket var2) {
      Vec3d var3 = var2.getVelocity();
      if (this.mode.is("Matrix")) {
         if (!this.flag) {
            var1.cancel();
            this.flag = true;
         } else {
            this.flag = false;
            var1.cancel();
            this.pendingVelocity = new Vec3d(var3.x * -0.1, var3.y, var3.z * -0.1);
         }
      } else if (this.mode.is("Normal")) {
         var1.cancel();
      } else if (this.mode.is("Old Grim")) {
         var1.cancel();
         this.grimTicks = 6;
      } else if (this.mode.is("New Grim")) {
         var1.cancel();
         this.flag = true;
      }
   }
}
