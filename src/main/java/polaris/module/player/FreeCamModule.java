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


import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;

@VaQXV
@dtp3NYrM8Z
public final class FreeCamModule extends Module {
   public Vec3d prevPos;
   public static final int FAKE_PLAYER_ENTITY_ID = -81374659;
   public OtherClientPlayerEntity fakePlayerEntity;
   public Vec3d pos;
   private final StringSetting speedSetting = this.register(
      new StringSetting("Speed", "Free camera speed.", 2.0, 0.5, 5.0, 0.1)
   );
   public static FreeCamModule instance;
   private final ModeSetting freezeSetting = this.register(
      new ModeSetting("Freeze", "Freeze player on place.", false)
   );

   public FreeCamModule() {
      super("Free Cam", "Detached free camera.", Category.PLAYER);
      instance = this;
   }

   public boolean sdXd7vhwXzG(Vec3d var1) {
      return var1 != null && Double.isFinite(var1.x) && Double.isFinite(var1.y) && Double.isFinite(var1.z);
   }

   @F2Bz9ynN4nZas
   public void XxuaJijSkG(MYqfaYtrJkalNiNO var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (!this.sdXd7vhwXzG(this.prevPos) || !this.sdXd7vhwXzG(this.pos)) {
         Vec3d var3 = this.sdXd7vhwXzG(var1.getPos()) ? var1.getPos() : (var2.player != null ? var2.player.getEyePos() : Vec3d.ZERO);
         this.prevPos = var3;
         this.pos = var3;
      }

      if (this.sdXd7vhwXzG(this.pos)) {
         float var4 = var2.getRenderTickCounter() != null ? MathHelper.clamp(var2.getRenderTickCounter().getTickProgress(false), 0.0F, 1.0F) : 1.0F;
         var1.setPos(this.prevPos.lerp(this.pos, var4));
      }

      if (var2.options != null) {
         var2.options.setPerspective(Perspective.FIRST_PERSON);
      }
   }

   public void V9Gp87cn(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         this.c5lnG9tdh0(var1);
         GameProfile var2 = new GameProfile(UUID.randomUUID(), this.y7lrN3iByYx(var1.player.getGameProfile()));
         OtherClientPlayerEntity var3 = new OtherClientPlayerEntity(var1.world, var2);
         var3.setId(-81374659);
         var3.copyPositionAndRotation(var1.player);
         var3.setYaw(var1.player.getYaw());
         var3.setPitch(var1.player.getPitch());
         var3.setHeadYaw(var1.player.getHeadYaw());
         var3.setSprinting(var1.player.isSprinting());
         var3.setSneaking(var1.player.isSneaking());
         var3.setPose(var1.player.getPose());
         var3.setHealth(var1.player.getHealth());
         var3.setAbsorptionAmount(var1.player.getAbsorptionAmount());

         for (int var4 = 0; var4 < var1.player.getInventory().size(); var4++) {
            var3.getInventory().setStack(var4, var1.player.getInventory().getStack(var4).copy());
         }

         var3.getInventory().setSelectedSlot(var1.player.getInventory().getSelectedSlot());
         var1.world.addEntity(var3);
         this.fakePlayerEntity = var3;
      }
   }

   @F2Bz9ynN4nZas
   public void RvlJq2Y(UKwimUNRqQHdyw var1) {
      var1.setCancelled(true);
   }

   @Override
   public void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Vec3d var2 = var1.gameRenderer != null && var1.gameRenderer.getCamera() != null
         ? var1.gameRenderer.getCamera().getCameraPos()
         : (var1.player != null ? var1.player.getEyePos() : Vec3d.ZERO);
      this.prevPos = this.pos = this.sdXd7vhwXzG(var2) ? var2 : Vec3d.ZERO;
      this.V9Gp87cn(var1);
   }

   public Object dBMC6gU(GameProfile var1, String var2) {
      try {
         return GameProfile.class.getMethod(var2).invoke(var1);
      } catch (ReflectiveOperationException var4) {
         return null;
      }
   }

   public void resetRuntimeState() {
      this.pos = null;
      this.prevPos = null;
   }

   public boolean hasDetachedCameraState() {
      return this.sdXd7vhwXzG(this.pos) || this.sdXd7vhwXzG(this.prevPos) || this.fakePlayerEntity != null;
   }

   public void c5lnG9tdh0(MinecraftClient var1) {
      if (var1.world != null) {
         var1.world.removeEntity(-81374659, RemovalReason.DISCARDED);
         if (this.fakePlayerEntity != null && this.fakePlayerEntity.getId() != -81374659) {
            var1.world.removeEntity(this.fakePlayerEntity.getId(), RemovalReason.DISCARDED);
         }
      }

      if (this.fakePlayerEntity != null) {
         this.fakePlayerEntity.discard();
      }

      this.fakePlayerEntity = null;
   }

   @Override
   public void onDisable() {
      this.resetRuntimeState();
      this.c5lnG9tdh0(MinecraftClient.getInstance());
   }

   @F2Bz9ynN4nZas
   public void KuIyGqu(YTg1JxEMt7 var1) {
      if (var1.getPacket() instanceof PlayerMoveC2SPacket && this.freezeSetting.getValue()) {
         var1.setCancelled(true);
      } else if (var1.getPacket() instanceof PlayerRespawnS2CPacket || var1.getPacket() instanceof GameJoinS2CPacket) {
         this.setEnabled(false);
      }
   }

   public String y7lrN3iByYx(GameProfile var1) {
      Object var2 = this.dBMC6gU(var1, "name");
      if (!(var2 instanceof String)) {
         var2 = this.dBMC6gU(var1, "getName");
      }

      return var2 instanceof String var3 ? var3 : "FreeCam";
   }

   public static FreeCamModule getInstance() {
      return instance;
   }

   @F2Bz9ynN4nZas
   public void IrfEnFrQ(DgEtuYpTZlq var1) {
      if (this.pos != null) {
         float var2 = this.speedSetting.getFloat();
         double[] var3 = qivZ0AmtpvWKgoI.calculateDirection(var1.forward(), var1.sideways(), var2);
         this.prevPos = this.pos;
         this.pos = this.pos.add(var3[0], var1.getInput().jump() ? var2 : (var1.getInput().sneak() ? -var2 : 0.0), var3[1]);
         var1.inputNone();
      }
   }
}
