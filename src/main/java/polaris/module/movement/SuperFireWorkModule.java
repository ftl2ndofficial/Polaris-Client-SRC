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


import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;

@VaQXV
@Ml5nP
@SRt3sbY
@esYAbDw
public final class SuperFireWorkModule extends Module {
   public final StringSetting customSpeedSetting;
   private final KeybindSetting modeSetting = this.register(
      new KeybindSetting(
         "Mode",
         "Firework boost mode.",
         "BravoHvH",
         "BravoHvH",
         "ReallyWorld",
         "PulseHVH",
         "Custom"
      )
   );
   public final ModeSetting nearBoostSetting;

   public SuperFireWorkModule() {
      super(
         "Super Fire Work",
         "Amplifies elytra firework boost.",
         Category.MOVEMENT
      );
      this.customSpeedSetting = this.register(
         new StringSetting("Speed", "Custom firework speed.", 1.963, 1.5, 3.0, 0.001)
      );
      this.nearBoostSetting = this.register(
         new ModeSetting("Near Boost", "Boosts when a player is close.", false)
      );
      this.customSpeedSetting.visibleWhen(() -> this.modeSetting.is("Custom"));
   }

   public void mIGsev(MinecraftClient var1, BCZHafNpFA var2, float var3) {
      boolean var4 = this.Rp6xXtJc(var3, 16.0F);
      boolean var5 = this.ZNekODGL(var1, 5.0F);
      double var8 = 1.66;
      double var6;
      if (var4) {
         var6 = this.customSpeedSetting.getValue();
      } else if (this.nearBoostSetting.getValue() && var5) {
         var6 = this.customSpeedSetting.getValue() - 0.1;
         var8 = 1.67;
      } else {
         var6 = 1.675;
      }

      this.lGpVyEdV(var2, var6, var8);
   }

   public boolean Rp6xXtJc(float var1, float var2) {
      for (float var6 : new float[]{45.0F, 135.0F, 225.0F, 315.0F}) {
         float var7 = Math.abs(var1 - var6);
         var7 = Math.min(var7, 360.0F - var7);
         if (var7 <= var2) {
            return true;
         }
      }

      return false;
   }

   public boolean ZNekODGL(MinecraftClient var1, float var2) {
      if (this.nearBoostSetting.getValue() && var1.world != null && var1.player != null) {
         for (PlayerEntity var4 : var1.world.getPlayers()) {
            if (var4 != var1.player && var4.distanceTo(var1.player) <= var2) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void uJ5uAprqs3a(BCZHafNpFA var1, float var2) {
      float var3 = 180.0F;

      for (float var7 : new float[]{45.0F, 135.0F, 225.0F, 315.0F}) {
         float var8 = Math.abs(var2 - var7);
         var8 = Math.min(var8, 360.0F - var8);
         if (var8 < var3) {
            var3 = var8;
         }
      }

      double var9 = 1.5;
      double var11 = 1.5;
      if (var3 <= 4.0F) {
         var9 = 2.2;
      } else if (var3 <= 8.0F) {
         var9 = 2.06;
      } else if (var3 <= 12.0F) {
         var9 = 1.98;
      } else if (var3 <= 16.0F) {
         var9 = 1.87;
      } else if (var3 <= 20.0F) {
         var9 = 1.8;
      } else if (var3 <= 24.0F) {
         var9 = 1.74;
      } else if (var3 <= 28.0F) {
         var9 = 1.7;
      } else if (var3 <= 32.0F) {
         var9 = 1.65;
      } else if (var3 <= 36.0F) {
         var9 = 1.63;
      } else {
         var9 = 1.61;
         var11 = 1.61;
      }

      this.lGpVyEdV(var1, var9, var11);
   }

   public void Rtvrqym(MinecraftClient var1, BCZHafNpFA var2, float var3) {
      boolean var4 = this.Rp6xXtJc(var3, 16.0F);
      boolean var5 = this.ZNekODGL(var1, 4.0F);
      double var8 = 1.66;
      double var6;
      if (var4) {
         var6 = 1.963;
      } else if (this.nearBoostSetting.getValue() && var5) {
         var6 = 1.82;
         var8 = 1.67;
      } else {
         var6 = 1.675;
      }

      this.lGpVyEdV(var2, var6, var8);
   }

   @F2Bz9ynN4nZas
   public void W8LTWc(BCZHafNpFA var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.player.isGliding()) {
         float var3 = RotationManager.INSTANCE.getRotation().getYaw() % 360.0F;
         if (var3 < 0.0F) {
            var3 += 360.0F;
         }

         if (this.modeSetting.is("ReallyWorld")) {
            this.uJ5uAprqs3a(var1, var3);
         } else if (this.modeSetting.is("BravoHvH")) {
            this.Rtvrqym(var2, var1, var3);
         } else if (this.modeSetting.is("PulseHVH")) {
            this.KkwlGrEk6C(var2, var1, var3);
         } else if (this.modeSetting.is("Custom")) {
            this.mIGsev(var2, var1, var3);
         }
      }
   }

   public void KkwlGrEk6C(MinecraftClient var1, BCZHafNpFA var2, float var3) {
      boolean var4 = this.Rp6xXtJc(var3, 16.0F);
      boolean var5 = this.ZNekODGL(var1, 5.0F);
      double var8 = 1.66;
      double var6;
      if (var4) {
         var6 = 1.963;
      } else if (this.nearBoostSetting.getValue() && var5) {
         var6 = 1.82;
         var8 = 1.67;
      } else {
         var6 = 1.675;
      }

      this.lGpVyEdV(var2, var6, var8);
   }

   public void lGpVyEdV(BCZHafNpFA var1, double var2, double var4) {
      Vec3d var6 = RotationManager.INSTANCE.getMoveRotation().toVector();
      Vec3d var7 = var1.getVector();
      var1.setVector(
         var7.add(
            var6.x * 0.1 + (var6.x * var2 - var7.x) * 0.5,
            var6.y * 0.1 + (var6.y * var4 - var7.y) * 0.5,
            var6.z * 0.1 + (var6.z * var2 - var7.z) * 0.5
         )
      );
   }
}
