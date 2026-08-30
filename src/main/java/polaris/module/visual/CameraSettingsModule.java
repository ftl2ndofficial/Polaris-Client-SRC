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


import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;

@Ml5nP
@VaQXV
@nGBvL
@dtp3NYrM8Z
@SRt3sbY
public class CameraSettingsModule extends Module {
   public float smoothDistance;
   public boolean transitionActive;
   public final StringSetting transitionSpeed;
   public float smoothReverse;
   public Perspective lastType;
   public final StringSetting smoothSpeed;
   public final StringSetting distance;
   public float transitionProgress;
   private final ModeSetting clipThroughBlocks = this.register(
      new ModeSetting(
         "Сквозь блоки",
         "Камера проходит сквозь блоки в 3-м лице.",
         true
      )
   );
   public boolean hadWorld;
   public static CameraSettingsModule instance;
   public float switchPunch;
   public final ModeSetting worldTransition;

   public CameraSettingsModule() {
      super(
         "Camera Settings",
         "Custom F5 distance, smooth perspective and world transition.",
         Category.VISUAL
      );
      this.distance = this.register(
         new StringSetting(
            "Дистанция F5",
            "Расстояние камеры в третьем лице.",
            4.0,
            1.0,
            12.0,
            0.1
         )
      );
      this.smoothSpeed = this.register(
         new StringSetting(
            "Скорость F5", "Базовая скорость анимации F5 (вкл/выкл — в модуле Animations).", 0.14, 0.04, 0.5, 0.01
         )
      );
      this.worldTransition = this.register(
         new ModeSetting("Анимация мира", "Наклон камеры вниз при смене мира / выходе.", true)
      );
      this.transitionSpeed = this.register(
         new StringSetting(
            "Скорость перехода",
            "Скорость анимации наклона камеры.",
            0.12,
            0.03,
            0.4,
            0.01
         )
      );
      instance = this;
      this.setEnabled(true);
   }

   public static CameraSettingsModule getInstance() {
      return instance;
   }

   @F2Bz9ynN4nZas
   public void onCamera(bpfUFhlWM1Nd3lXDWl var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.options != null) {
         this.v4ciVxvWRGWW(var2);
         Perspective var3 = NyEJFaInp(var2);
         if (this.lastType == null) {
            this.lastType = var3;
         }

         if (var3 != this.lastType) {
            if (mxJzJz()) {
               this.switchPunch = 1.0F;
               if (!CpCLxKMS(this.lastType) || !CpCLxKMS(var3) || this.HKq3nR(this.lastType) == this.HKq3nR(var3)) {
                  if (!CpCLxKMS(this.lastType) && CpCLxKMS(var3)) {
                     this.smoothDistance = Math.min(this.smoothDistance, 0.15F);
                     this.smoothReverse = this.HKq3nR(var3);
                  } else if (CpCLxKMS(this.lastType) && !CpCLxKMS(var3)) {
                  }
               }
            } else {
               this.smoothDistance = this.SFcrnOEiAYu(var3);
               this.smoothReverse = this.HKq3nR(var3);
            }

            this.lastType = var3;
         }

         float var4 = this.SFcrnOEiAYu(var3);
         float var5 = this.HKq3nR(var3);
         if (mxJzJz()) {
            float var6 = MathHelper.clamp(this.smoothSpeed.getFloat() * mSzKA0jZtZ.perspectiveRate(), 0.02F, 1.0F);
            float var7 = var6 * (1.0F + this.switchPunch * 0.35F);
            float var8 = var6 * 0.85F;
            this.smoothDistance = this.smoothDistance + (var4 - this.smoothDistance) * var7;
            this.smoothReverse = this.smoothReverse + (var5 - this.smoothReverse) * var8;
            this.switchPunch = this.switchPunch + (0.0F - this.switchPunch) * Math.min(1.0F, var6 * 1.6F);
            if (Math.abs(var4 - this.smoothDistance) < 0.01F) {
               this.smoothDistance = var4;
            }

            if (Math.abs(var5 - this.smoothReverse) < 0.005F) {
               this.smoothReverse = var5;
            }

            if (this.switchPunch < 0.01F) {
               this.switchPunch = 0.0F;
            }
         } else {
            this.smoothDistance = var4;
            this.smoothReverse = var5;
            this.switchPunch = 0.0F;
         }

         float var12 = this.switchPunch * Math.max(0.35F, this.distance.getFloat() * 0.18F);
         float var13 = Math.max(0.0F, this.smoothDistance + var12);
         boolean var14 = var13 > 0.04F || this.smoothReverse > 0.01F || CpCLxKMS(var3);
         if (var14) {
            var1.setCameraClip(this.clipThroughBlocks.getValue());
            var1.setDistance(Math.max(0.05F, var13));
            var1.setReverseAmount(MathHelper.clamp(this.smoothReverse, 0.0F, 1.0F));
            AoE3L6jZfsNi4Co var9 = FreeLookModule.getActiveAngle();
            if (var9 != null) {
               var1.setAngle(var9);
            } else {
               var1.setAngle(new AoE3L6jZfsNi4Co(var2.player.getYaw(), var2.player.getPitch()));
            }

            if (this.worldTransition.getValue() && this.transitionProgress > 0.001F) {
               AoE3L6jZfsNi4Co var10 = var1.getAngle();
               if (var10 != null) {
                  float var11 = var10.getPitch() + (90.0F - var10.getPitch()) * this.transitionProgress;
                  var1.setAngle(new AoE3L6jZfsNi4Co(var10.getYaw(), var11));
               }
            }

            var1.setCancelled(true);
         }
      }
   }

   @Override
   public void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Perspective var2 = NyEJFaInp(var1);
      this.lastType = var2;
      this.smoothDistance = this.SFcrnOEiAYu(var2);
      this.smoothReverse = this.HKq3nR(var2);
      this.switchPunch = 0.0F;
      this.transitionProgress = 0.0F;
      this.hadWorld = var1.world != null;
      this.transitionActive = false;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.v4ciVxvWRGWW(var1);
   }

   public void v4ciVxvWRGWW(MinecraftClient var1) {
      if (this.worldTransition.getValue() && var1 != null) {
         boolean var2 = var1.world != null && var1.player != null;
         if (this.hadWorld && !var2) {
            this.transitionActive = true;
            this.transitionProgress = 1.0F;
         } else if (!this.hadWorld && var2) {
            this.transitionActive = true;
            this.transitionProgress = 1.0F;
         }

         this.hadWorld = var2;
         if (var2) {
            boolean var3 = var1.isWindowFocused();
            float var4 = !this.transitionActive && var3 ? 0.0F : 1.0F;
            if (var3 && this.transitionProgress > 0.95F) {
               this.transitionActive = false;
               var4 = 0.0F;
            }

            float var5 = MathHelper.clamp(this.transitionSpeed.getFloat(), 0.01F, 1.0F);
            this.transitionProgress = this.transitionProgress + (var4 - this.transitionProgress) * var5;
            if (Math.abs(var4 - this.transitionProgress) < 0.01F) {
               this.transitionProgress = var4;
            }
         }
      } else {
         this.transitionProgress = 0.0F;
         this.transitionActive = false;
         this.hadWorld = var1 != null && var1.world != null;
      }
   }

   public static boolean CpCLxKMS(Perspective var0) {
      return var0 != null && !var0.isFirstPerson();
   }

   public static float applyTransitionPitch(float var0) {
      CameraSettingsModule var1 = instance;
      if (var1 != null && var1.isEnabled() && var1.worldTransition.getValue()) {
         float var2 = var1.transitionProgress;
         return var2 <= 0.001F ? var0 : var0 + (90.0F - var0) * var2;
      } else {
         return var0;
      }
   }

   public static boolean isAnimatingDetached() {
      CameraSettingsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.smoothDistance > 0.04F;
   }

   @Override
   public void onDisable() {
      this.smoothDistance = 0.0F;
      this.smoothReverse = 0.0F;
      this.switchPunch = 0.0F;
      this.transitionProgress = 0.0F;
      this.transitionActive = false;
      this.lastType = null;
   }

   public static boolean mxJzJz() {
      return mSzKA0jZtZ.perspectiveEnabled();
   }

   public static Perspective NyEJFaInp(MinecraftClient var0) {
      return var0 != null && var0.options != null ? var0.options.getPerspective() : Perspective.FIRST_PERSON;
   }

   public float HKq3nR(Perspective var1) {
      return var1 == Perspective.THIRD_PERSON_FRONT ? 1.0F : 0.0F;
   }

   public float SFcrnOEiAYu(Perspective var1) {
      return CpCLxKMS(var1) ? this.distance.getFloat() : 0.0F;
   }
}
