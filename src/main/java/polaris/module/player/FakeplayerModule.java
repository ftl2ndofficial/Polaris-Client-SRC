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
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;

@Ml5nP
@dtp3NYrM8Z
public class FakeplayerModule extends Module {
   public double spawnY;
   public static final int FAKE_PLAYER_ENTITY_ID = -1337001;
   public float spawnPitch;
   public double spawnZ;
   public static final UUID FAKE_UUID = UUID.fromString("66123666-6666-6666-6666-666666666600");
   public ClientWorld lastWorld;
   public OtherClientPlayerEntity fake;
   public double spawnX;
   public static final float HIT_DAMAGE = 1.0F;
   public float spawnYaw;

   public FakeplayerModule() {
      super(
         "FakePlayer",
         "Spawns a fake player for practice.",
         Category.PLAYER
      );
   }

   public void hznXmHTdXLUb(MinecraftClient var1) {
      if (var1 != null && var1.world != null) {
         var1.world.removeEntity(-1337001, RemovalReason.DISCARDED);
         if (this.fake != null && this.fake.getId() != -1337001) {
            var1.world.removeEntity(this.fake.getId(), RemovalReason.DISCARDED);
         }
      }

      if (this.fake != null) {
         this.fake.discard();
      }

      this.fake = null;
      this.lastWorld = null;
   }

   public static String qBeVqNAMuzk(MinecraftClient var0) {
      if (var0.player != null) {
         GameProfile var1 = var0.player.getGameProfile();

         try {
            if (GameProfile.class.getMethod("name").invoke(var1) instanceof String var3 && !var3.isBlank()) {
               return var3;
            }
         } catch (ReflectiveOperationException var6) {
         }

         try {
            if (GameProfile.class.getMethod("getName").invoke(var1) instanceof String var8 && !var8.isBlank()) {
               return var8;
            }
         } catch (ReflectiveOperationException var5) {
         }
      }

      try {
         if (var0.getSession() != null && var0.getSession().getUsername() != null && !var0.getSession().getUsername().isBlank()) {
            return var0.getSession().getUsername();
         }
      } catch (Throwable var4) {
      }

      return "Player";
   }

   @F2Bz9ynN4nZas
   public void onAttack(yWEoGzoRQFHKL5 var1) {
      if (this.fake != null && var1.getTarget() != null) {
         if (var1.getTarget() == this.fake || var1.getTarget().getId() == this.fake.getId()) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2.player != null && var2.world != null) {
               if (this.fake.timeUntilRegen <= 0 && this.fake.hurtTime <= 0) {
                  float var3 = 1.0F;
                  if (var2.player.fallDistance > 0.0 && !var2.player.isOnGround()) {
                     var3++;
                  }

                  float var4 = this.fake.getAbsorptionAmount();
                  float var5 = var3;
                  if (var4 > 0.0F) {
                     float var6 = Math.min(var4, var5);
                     this.fake.setAbsorptionAmount(var4 - var6);
                     var5 -= var6;
                  }

                  if (var5 > 0.0F) {
                     this.fake.setHealth(Math.max(0.0F, this.fake.getHealth() - var5));
                  }

                  float var8 = (float)(
                     MathHelper.atan2(
                              var2.player.getZ() - this.fake.getZ(), var2.player.getX() - this.fake.getX()
                           )
                           * (180.0 / Math.PI)
                        - this.fake.getYaw()
                  );
                  this.fake.animateDamage(var8);
                  this.fake.hurtTime = 10;
                  this.fake.maxHurtTime = 10;
                  this.fake.timeUntilRegen = 10;
                  this.fake.knockedBack = true;
                  boolean var7 = var2.player.fallDistance > 0.0 && !var2.player.isOnGround();
                  var2.world
                     .playSoundClient(
                        this.fake.getX(),
                        this.fake.getY(),
                        this.fake.getZ(),
                        var7 ? SoundEvents.ENTITY_PLAYER_ATTACK_CRIT : SoundEvents.ENTITY_PLAYER_ATTACK_STRONG,
                        SoundCategory.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  var2.world
                     .playSoundClient(
                        this.fake.getX(),
                        this.fake.getY(),
                        this.fake.getZ(),
                        SoundEvents.ENTITY_PLAYER_HURT,
                        SoundCategory.PLAYERS,
                        1.0F,
                        1.0F,
                        false
                     );
                  if (this.fake.getHealth() <= 0.0F) {
                     this.fake.setHealth(this.fake.getMaxHealth());
                     this.fake.setAbsorptionAmount(4.0F);
                     this.fake.equipStack(EquipmentSlot.OFFHAND, new ItemStack(Items.TOTEM_OF_UNDYING));
                     this.fake.handleStatus((byte)35);
                     var2.world
                        .playSoundClient(
                           this.fake.getX(),
                           this.fake.getY(),
                           this.fake.getZ(),
                           SoundEvents.ITEM_TOTEM_USE,
                           SoundCategory.PLAYERS,
                           1.0F,
                           1.0F,
                           false
                        );
                     this.fake.timeUntilRegen = 20;
                  }
               }
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void onTick(x5k0diISQJim5igAr var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player == null || var2.world == null || this.fake == null) {
         this.setEnabled(false);
      } else if (var2.world == this.lastWorld && !this.fake.isRemoved()) {
         this.fake.setPosition(this.spawnX, this.spawnY, this.spawnZ);
         this.fake.lastX = this.spawnX;
         this.fake.lastY = this.spawnY;
         this.fake.lastZ = this.spawnZ;
         this.fake.setYaw(this.spawnYaw);
         this.fake.setPitch(this.spawnPitch);
         this.fake.setHeadYaw(this.spawnYaw);
         this.fake.setBodyYaw(this.spawnYaw);
         this.fake.setVelocity(Vec3d.ZERO);
         this.fake.setNoGravity(true);
         if (this.fake.hurtTime > 0) {
            this.fake.hurtTime--;
         }

         if (this.fake.timeUntilRegen > 0) {
            this.fake.timeUntilRegen--;
         }
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      this.hznXmHTdXLUb(MinecraftClient.getInstance());
      super.onDisable();
   }

   @Override
   public void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null) {
         this.hznXmHTdXLUb(var1);
         String var2 = qBeVqNAMuzk(var1) + "_fake";
         if (var2.length() > 16) {
            var2 = var2.substring(0, 16);
         }

         GameProfile var3 = new GameProfile(FAKE_UUID, var2);
         this.fake = new OtherClientPlayerEntity(var1.world, var3);
         this.fake.setId(-1337001);
         this.spawnX = var1.player.getX();
         this.spawnY = var1.player.getY();
         this.spawnZ = var1.player.getZ();
         this.spawnYaw = var1.player.getYaw();
         this.spawnPitch = var1.player.getPitch();
         this.fake.copyPositionAndRotation(var1.player);
         this.fake.setPosition(this.spawnX, this.spawnY, this.spawnZ);
         this.fake.setYaw(this.spawnYaw);
         this.fake.setPitch(this.spawnPitch);
         this.fake.setHeadYaw(this.spawnYaw);
         this.fake.setBodyYaw(this.spawnYaw);
         this.fake.setHealth(this.fake.getMaxHealth());
         this.fake.setAbsorptionAmount(4.0F);
         this.fake.setNoGravity(true);
         this.fake.setVelocity(Vec3d.ZERO);
         this.fake.setCustomNameVisible(false);
         this.fake.setPose(var1.player.getPose());
         this.fake.timeUntilRegen = 0;
         this.fake.hurtTime = 0;
         this.fake.maxHurtTime = 0;

         for (int var4 = 0; var4 < var1.player.getInventory().size(); var4++) {
            this.fake.getInventory().setStack(var4, var1.player.getInventory().getStack(var4).copy());
         }

         this.fake.getInventory().setSelectedSlot(var1.player.getInventory().getSelectedSlot());
         this.fake.equipStack(EquipmentSlot.OFFHAND, new ItemStack(Items.TOTEM_OF_UNDYING));
         var1.world.addEntity(this.fake);
         this.lastWorld = var1.world;
         super.onEnable();
      } else {
         this.setEnabled(false);
      }
   }

   public boolean isFakeEntity(Entity var1) {
      return var1 != null && this.fake != null && var1.getId() == this.fake.getId();
   }
}
