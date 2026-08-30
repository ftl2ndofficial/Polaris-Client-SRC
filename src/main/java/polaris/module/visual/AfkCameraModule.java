package polaris.module.visual;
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


import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;

@Ml5nP
@SRt3sbY
public final class AfkCameraModule extends Module {
   public float smoothPitch;
   public static AfkCameraModule instance;
   public final ModeSetting onlyWhenStanding;
   public long fadeStartNs;
   private final StringSetting delayMinutes = this.register(
      new StringSetting(
         "AFK (мин)",
         "Через сколько минут бездействия включить камеру.",
         3.0,
         1.0,
         30.0,
         1.0
      )
   );
   public long lastActivityMs;
   public long cinematicStartNs;
   public boolean cinematic;
   public float startOrbitDeg;
   public final ModeSetting hideHud;
   private final StringSetting orbitSpeed = this.register(
      new StringSetting("Скорость", "Скорость вращения камеры (град/сек).", 8.0, 1.0, 40.0, 0.5)
   );
   public boolean savedHideGui;
   public float fadeIn;
   public Perspective savedCameraType;
   public float smoothYaw;
   public AoE3L6jZfsNi4Co lookAngle;
   public boolean lookInit;
   public final StringSetting lookPitch;
   private final StringSetting distance = this.register(
      new StringSetting(
         "Дистанция",
         "Радиус орбиты вокруг игрока.",
         5.5,
         2.0,
         16.0,
         0.1
      )
   );
   public boolean hideGuiTouched;
   private final StringSetting height = this.register(
      new StringSetting(
         "Высота",
         "Смещение камеры по Y относительно глаз.",
         0.6,
         -1.5,
         4.0,
         0.1
      )
   );

   public AfkCameraModule() {
      super(
         "AFK Camera",
         "Cinematic orbit camera after AFK idle time.",
         Category.VISUAL
      );
      this.lookPitch = this.register(
         new StringSetting(
            "Наклон",
            "Дополнительный наклон взгляда вниз (+).",
            8.0,
            -20.0,
            35.0,
            1.0
         )
      );
      this.hideHud = this.register(new ModeSetting("Скрыть HUD", "Прячет HUD / хотбар / боссбар как F1.", true));
      this.onlyWhenStanding = this.register(
         new ModeSetting("Только стоя", "Не запускать если игрок двигается / в воздухе / в GUI.", true)
      );
      instance = this;
      this.lastActivityMs = System.currentTimeMillis();
   }

   @Override
   public void onEnable() {
      this.qHSbuag();
      this.fEqNeOV(false);
   }

   public static boolean shouldHideAllHud() {
      return isCinematicActive() && instance.hideHud.getValue();
   }

   public static float TyDExKzN(float var0) {
      var0 = MathHelper.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   @F2Bz9ynN4nZas
   public void onCamera(bpfUFhlWM1Nd3lXDWl var1) {
      if (this.cinematic && this.lookAngle != null) {
         var1.setAngle(this.lookAngle);
         var1.setDistance(0.05F);
         var1.setReverseAmount(0.0F);
         var1.setCameraClip(true);
         var1.setCancelled(true);
      }
   }

   public static AoE3L6jZfsNi4Co getActiveAngle() {
      AfkCameraModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.cinematic && var0.lookAngle != null ? var0.lookAngle : null;
   }

   @F2Bz9ynN4nZas
   public void onKey(KeyEvent var1) {
      if (var1.action() != 0) {
         if (this.cinematic) {
            this.fEqNeOV(true);
         }

         this.qHSbuag();
      }
   }

   public void qHSbuag() {
      this.lastActivityMs = System.currentTimeMillis();
   }

   public void zlFcJ3rIb(MinecraftClient var1) {
      if (!this.cinematic && var1.player != null) {
         this.cinematic = true;
         this.cinematicStartNs = System.nanoTime();
         this.fadeStartNs = this.cinematicStartNs;
         this.fadeIn = 0.0F;
         this.startOrbitDeg = var1.player.getYaw() + 180.0F;
         this.lookInit = false;
         this.lookAngle = null;
         if (var1.options != null) {
            this.savedCameraType = var1.options.getPerspective();
            this.savedHideGui = var1.options.hudHidden;
            if (this.hideHud.getValue()) {
               var1.options.hudHidden = true;
               this.hideGuiTouched = true;
            }

            var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         }
      }
   }

   public static AfkCameraModule getInstance() {
      return instance;
   }

   @Override
   public void onDisable() {
      this.fEqNeOV(true);
   }

   public void fEqNeOV(boolean var1) {
      if (!this.cinematic) {
         this.cinematic = false;
         this.lookAngle = null;
         this.lookInit = false;
         this.fadeIn = 0.0F;
      } else {
         this.cinematic = false;
         this.lookAngle = null;
         this.lookInit = false;
         this.fadeIn = 0.0F;
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.options != null) {
            if (var1 && this.hideGuiTouched) {
               var2.options.hudHidden = this.savedHideGui;
            }

            if (this.savedCameraType != null) {
               var2.options.setPerspective(this.savedCameraType);
            }
         }

         this.hideGuiTouched = false;
         this.savedCameraType = null;
      }
   }

   @F2Bz9ynN4nZas
   public void onMouse(bMJaKQqgfVGKKVKQK var1) {
      if (Math.abs(var1.getCursorDeltaX()) > 0.01 || Math.abs(var1.getCursorDeltaY()) > 0.01) {
         if (this.cinematic) {
            this.fEqNeOV(true);
         }

         this.qHSbuag();
      }
   }

   public static boolean isCinematicActive() {
      return instance != null && instance.isEnabled() && instance.cinematic;
   }

   public static boolean G7IgiuS(MinecraftClient var0) {
      if (var0.player == null) {
         return true;
      }

      Vec3d var1 = var0.player.getVelocity();
      return !(var1.horizontalLengthSquared() > 1.0E-4) && !(Math.abs(var1.y) > 0.08)
         ? var0.player.handSwinging || var0.player.isUsingItem() || var0.player.hurtTime > 0
         : true;
   }

   @F2Bz9ynN4nZas
   public void onCameraPosition(MYqfaYtrJkalNiNO var1) {
      if (this.cinematic) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.player != null) {
            float var3 = var2.getRenderTickCounter() != null ? MathHelper.clamp(var2.getRenderTickCounter().getTickProgress(false), 0.0F, 1.0F) : 1.0F;
            double var4 = (System.nanoTime() - this.cinematicStartNs) / 1.0E9;
            float var6 = this.startOrbitDeg + (float)(var4 * this.orbitSpeed.getFloat());
            double var7 = Math.toRadians(var6);
            double var9 = this.distance.getValue();
            double var11 = this.height.getValue();
            Vec3d var13 = var2.player.getCameraPosVec(var3).add(0.0, -0.15, 0.0);
            double var14 = var13.x + -Math.sin(var7) * var9;
            double var16 = var13.z + Math.cos(var7) * var9;
            double var18 = var13.y + var11;
            Vec3d var20 = new Vec3d(var14, var18, var16);
            double var21 = (System.nanoTime() - this.fadeStartNs) / 1.0E9;
            this.fadeIn = MathHelper.clamp((float)(var21 / 1.6), 0.0F, 1.0F);
            float var23 = TyDExKzN(this.fadeIn);
            Vec3d var24 = var2.player.getCameraPosVec(var3);
            Vec3d var25 = var24.lerp(var20, var23);
            var1.setPos(var25);
            double var26 = var13.x - var25.x;
            double var28 = var13.y - var25.y;
            double var30 = var13.z - var25.z;
            double var32 = Math.sqrt(var26 * var26 + var30 * var30);
            float var34 = (float)(MathHelper.atan2(var30, var26) * (180.0 / Math.PI)) - 90.0F;
            float var35 = (float)(-(MathHelper.atan2(var28, var32) * (180.0 / Math.PI)));
            var35 = MathHelper.clamp(var35 + this.lookPitch.getFloat(), -89.0F, 89.0F);
            if (!this.lookInit) {
               this.smoothYaw = var34;
               this.smoothPitch = var35;
               this.lookInit = true;
            } else {
               float var36 = MathHelper.wrapDegrees(var34 - this.smoothYaw);
               this.smoothYaw += var36 * 0.22F;
               this.smoothPitch = this.smoothPitch + (var35 - this.smoothPitch) * 0.22F;
            }

            this.lookAngle = new AoE3L6jZfsNi4Co(this.smoothYaw, this.smoothPitch);
            if (var2.options != null) {
               var2.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void onInput(DgEtuYpTZlq var1) {
      if (Math.abs(var1.forward()) > 0.01F || Math.abs(var1.sideways()) > 0.01F || var1.getInput().jump() || var1.getInput().sneak()) {
         if (this.cinematic) {
            this.fEqNeOV(true);
         }

         this.qHSbuag();
      }
   }

   @F2Bz9ynN4nZas
   public void onTick(x5k0diISQJim5igAr var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null) {
         FreeCamModule var3 = FreeCamModule.getInstance();
         if (var3 != null && var3.isEnabled()) {
            if (this.cinematic) {
               this.fEqNeOV(true);
            }

            this.qHSbuag();
         } else if (this.cinematic) {
            if (!G7IgiuS(var2) && !QgcAPNM(var2) && var2.currentScreen == null) {
               if (this.hideHud.getValue() && var2.options != null && !var2.options.hudHidden) {
                  var2.options.hudHidden = true;
               }
            } else {
               this.fEqNeOV(true);
               this.qHSbuag();
            }
         } else if (!G7IgiuS(var2) && !QgcAPNM(var2) && var2.currentScreen == null) {
            if (!this.onlyWhenStanding.getValue()
               || var2.player.isOnGround() && !var2.player.hasVehicle() && !var2.player.isSwimming() && !var2.player.isGliding()) {
               long var4 = (long)(this.delayMinutes.getValue() * 60000.0);
               if (System.currentTimeMillis() - this.lastActivityMs >= var4) {
                  this.zlFcJ3rIb(var2);
               }
            } else {
               this.qHSbuag();
            }
         } else {
            this.qHSbuag();
         }
      } else {
         this.fEqNeOV(true);
         this.qHSbuag();
      }
   }

   public static boolean QgcAPNM(MinecraftClient var0) {
      if (var0.player != null && var0.player.input != null) {
         Vec2f var1 = var0.player.input.getMovementInput();
         return Math.abs(var1.x) > 0.01F
            || Math.abs(var1.y) > 0.01F
            || var0.player.input.playerInput.jump()
            || var0.player.input.playerInput.sneak();
      } else {
         return false;
      }
   }
}
