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


import java.awt.Color;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import org.joml.Matrix4f;

@SRt3sbY
@nGBvL
@esYAbDw
public class KillEffectModule extends Module {
   public static final String VIGNETTE_TEXTURE = "cataclysm:textures/effects/frag/lightarroundscreen_alpha.png";
   public final StringSetting speed;
   public boolean animate;
   public final ModeSetting scanlines;
   public final ModeSetting screenOverlay;
   public final BooleanSetting effectTargets;
   public final ListSetting effectColor;
   public static KillEffectModule instance;
   public long effectStartMillis;
   public final K6sRTqCPE4R0TefdS deathMemoryTracker;
   public float activeEffectSpeedMultiplier;
   public final BdSbm2Mf7O8jSwrEsZ particleSystem;
   private final FCzxGiuHhHG0U6YXoi soundQueue = new FCzxGiuHhHG0U6YXoi();
   public final ModeSetting changeSaturation;
   public static final long BASE_EFFECT_DURATION_MS = 5200L;

   public KillEffectModule() {
      super(
         "Kill Effect",
         "Kill effect with vignette, scan wave, particles and sounds.",
         Category.VISUAL
      );
      this.deathMemoryTracker = new K6sRTqCPE4R0TefdS();
      this.particleSystem = new BdSbm2Mf7O8jSwrEsZ();
      this.speed = this.register(
         new StringSetting(
            "Speed", "Controls effect playback speed.", 100.0, 25.0, 200.0, 1.0
         )
      );
      this.effectColor = this.register(
         new ListSetting(
            "Color", "Primary kill effect color.", new Color(-50116, true)
         )
      );
      this.effectTargets = this.register(
         new BooleanSetting(
            "Targets",
            "Entities that can trigger the kill effect.",
            new String[]{
               "Players",
               "Friends",
               "Mobs",
               "Animals"
            },
            "Players",
            "Friends",
            "Mobs",
            "Animals"
         )
      );
      this.screenOverlay = this.register(
         new ModeSetting(
            "Screen Overlay",
            "Shows the screen vignette during the kill effect.",
            true
         )
      );
      this.scanlines = this.register(
         new ModeSetting("Scanlines", "Shows scan stripes inside the wave.", true)
      );
      this.changeSaturation = this.register(
         new ModeSetting(
            "Change Saturation",
            "Temporarily lowers world saturation during the effect.",
            false
         )
      );
      this.effectStartMillis = System.currentTimeMillis();
      this.activeEffectSpeedMultiplier = 1.0F;
      instance = this;
   }

   public int g7iOHnGv5z() {
      return this.scanlines.getValue() ? YZOHxmpYtElZ(this.mleWyQfz6IrO(), 0.6F) : 0;
   }

   @F2Bz9ynN4nZas
   public void zF4zoFba2C0u(eCxp6c9nLhwvCfxAZ var1) {
      this.particleSystem.render(var1.getPartialTicks());
   }

   public float LfbhCv() {
      long var1 = this.hFQyEkAQKyMH();
      float var3 = this.animate ? Math.min((float)this.mC5YUrkI() / (float)var1, 1.0F) : 0.0F;
      if (var3 >= 1.0F) {
         this.animate = false;
      }

      return var3;
   }

   public long VBiAD8A(long var1) {
      return this.RFJRNYaUDaV(var1, this.activeEffectSpeedMultiplier);
   }

   public long RFJRNYaUDaV(long var1, float var3) {
      return var1 <= 0L ? 0L : Math.max(1L, Math.round((float)var1 / Math.clamp(var3, 0.25F, 2.0F)));
   }

   public static int YZOHxmpYtElZ(int var0, float var1) {
      float var2 = Math.clamp(var1, 0.0F, 1.0F);
      int var3 = ColorUtil.getRed(var0);
      int var4 = ColorUtil.getGreen(var0);
      int var5 = ColorUtil.getBlue(var0);
      int var6 = ColorUtil.getAlpha(var0);
      return ColorUtil.rgba(
         Math.clamp(Math.round(var3 + (255 - var3) * var2), 0, 255),
         Math.clamp(Math.round(var4 + (255 - var4) * var2), 0, 255),
         Math.clamp(Math.round(var5 + (255 - var5) * var2), 0, 255),
         var6
      );
   }

   public int mleWyQfz6IrO() {
      Color var1 = this.effectColor.getValue();
      return ColorUtil.rgba(var1.getRed(), var1.getGreen(), var1.getBlue(), 255);
   }

   public static float getWorldSaturationMultiplier() {
      KillEffectModule var0 = getInstanceIfReady();
      if (var0 != null && var0.isEnabled() && var0.changeSaturation.getValue()) {
         float var1 = var0.Hm7NUfji(1950L, 260L, 760L);
         return var1 <= 0.0F ? 1.0F : Math.clamp(1.0F - var1, 0.0F, 1.0F);
      } else {
         return 1.0F;
      }
   }

   @Override
   public void onDisable() {
      this.FYrrpGLTEDk();
   }

   public boolean MomsbPEmLz(LivingEntity var1) {
      return var1 != null && var1 != mc.player && var1.isAlive() && var1.getHealth() > 0.0F && this.SMcws5T1(var1);
   }

   public int UeulcYOSY() {
      return Y1AizEi(this.mleWyQfz6IrO(), 0.18F);
   }

   public void i9UjckE8dw() {
      if (this.screenOverlay.getValue()) {
         float var1 = this.LfbhCv();
         if (!(var1 <= 0.0F)) {
            float var2 = this.nbDpCBMHpRTG(380L, 1100L);
            if (!(var2 <= 0.0F)) {
               float var3 = yoWci4chSkrUFYggVQ.quintOut(var1);
               float var4 = Math.min((var3 > 0.5F ? 1.0F - var3 : var3) * 4.25F, 1.0F);
               float var5 = mc.getWindow().getScaledWidth();
               float var6 = mc.getWindow().getScaledHeight();
               float var7 = var5 * 0.5F * (1.0F - var4);
               float var8 = var6 * 0.5F * (1.0F - var4);
               int var9 = ColorUtil.withAlpha(
                  ColorUtil.interpolateColor(YZOHxmpYtElZ(this.mleWyQfz6IrO(), 0.22F), ColorUtil.WHITE, var1), Math.round(80.0F * var2)
               );
               GuiRenderUtil.image(
                  "cataclysm:textures/effects/frag/lightarroundscreen_alpha.png", -var7, -var8, var5 + var7 * 2.0F, var6 + var8 * 2.0F, 0.0F, var9
               );
            }
         }
      }
   }

   public void QaE7INREQvW(float var1) {
      this.animate = true;
      this.activeEffectSpeedMultiplier = Math.clamp(var1, 0.25F, 2.0F);
      this.effectStartMillis = System.currentTimeMillis();
   }

   @F2Bz9ynN4nZas
   public void kOEYfiNRM(yWEoGzoRQFHKL5 var1) {
      if (var1.getTarget() instanceof LivingEntity var3) {
         if (var3.isAlive() && !(var3.getHealth() <= 0.0F) && this.MomsbPEmLz(var3)) {
            this.deathMemoryTracker.remember(var3, true);
         }
      }
   }

   public void FYrrpGLTEDk() {
      this.animate = false;
      this.activeEffectSpeedMultiplier = this.fL3nrMo();
      this.soundQueue.clear();
      this.deathMemoryTracker.clear();
      this.particleSystem.clear();
      RvjVEzPn9DsBllFpDv.clear();
   }

   public int TktRCrkKYL() {
      return this.scanlines.getValue() ? Y1AizEi(this.mleWyQfz6IrO(), 0.35F) : 0;
   }

   public static int Y1AizEi(int var0, float var1) {
      float var2 = 1.0F - Math.clamp(var1, 0.0F, 1.0F);
      return ColorUtil.rgba(
         Math.clamp(Math.round(ColorUtil.getRed(var0) * var2), 0, 255),
         Math.clamp(Math.round(ColorUtil.getGreen(var0) * var2), 0, 255),
         Math.clamp(Math.round(ColorUtil.getBlue(var0) * var2), 0, 255),
         ColorUtil.getAlpha(var0)
      );
   }

   @F2Bz9ynN4nZas
   public void S7qWlv6UUf4b(x5k0diISQJim5igAr var1) {
      if (mc.player != null && mc.world != null) {
         LivingEntity var2 = AuraModule.target;
         if (var2 != null && var2.isAlive() && var2.getHealth() > 0.0F && this.MomsbPEmLz(var2)) {
            this.deathMemoryTracker.remember(var2, true);
         }

         this.deathMemoryTracker.tick(this::JDEldvp);
         this.particleSystem.tick();
         this.soundQueue.tick();
      } else {
         this.FYrrpGLTEDk();
      }
   }

   public float nbDpCBMHpRTG(long var1, long var3) {
      if (!this.animate) {
         return 0.0F;
      } else {
         long var5 = this.hFQyEkAQKyMH();
         long var7 = Math.min(this.mC5YUrkI(), var5);
         if (var7 <= 0L) {
            return 0.0F;
         } else {
            long var9 = Math.clamp(this.VBiAD8A(var1), 1L, var5);
            long var11 = Math.clamp(this.VBiAD8A(var3), 1L, var5);
            long var13 = Math.max(var5 - var11, var9);
            if (var7 < var9) {
               return yoWci4chSkrUFYggVQ.sineOut((float)var7 / (float)var9);
            } else if (var7 >= var13) {
               float var15 = Math.clamp((float)(var7 - var13) / (float)var11, 0.0F, 1.0F);
               return 1.0F - yoWci4chSkrUFYggVQ.sineInOut(var15);
            } else {
               return 1.0F;
            }
         }
      }
   }

   public long hFQyEkAQKyMH() {
      return this.VBiAD8A(5200L);
   }

   public float fL3nrMo() {
      return Math.clamp(this.speed.getFloat() / 100.0F, 0.25F, 2.0F);
   }

   public static KillEffectModule getInstance() {
      return instance;
   }

   public int koskaEhO5() {
      return ColorUtil.interpolateColor(this.mleWyQfz6IrO(), ColorUtil.WHITE, 0.28F);
   }

   public void JDEldvp(LivingEntity var1) {
      if (this.SMcws5T1(var1)) {
         Vec3d var2 = var1.getEyePos();
         float var3 = this.fL3nrMo();
         this.QaE7INREQvW(var3);
         RvjVEzPn9DsBllFpDv.ping(var2, var3);
         this.particleSystem.spawnBurst(var2, 480, 900, 1.9F, 22, 0.012F);
         this.KOPqcms47fT();
      }
   }

   public int X7VjFne() {
      return YZOHxmpYtElZ(this.mleWyQfz6IrO(), 0.45F);
   }

   public float Hm7NUfji(long var1, long var3, long var5) {
      if (!this.animate) {
         return 0.0F;
      } else {
         long var7 = this.hFQyEkAQKyMH();
         long var9 = Math.clamp(this.VBiAD8A(var1), 1L, var7);
         long var11 = Math.min(this.mC5YUrkI(), var9);
         if (var11 <= 0L) {
            return 0.0F;
         } else {
            long var13 = Math.clamp(this.VBiAD8A(var3), 1L, var9);
            long var15 = Math.clamp(this.VBiAD8A(var5), 1L, var9);
            long var17 = Math.max(var9 - var15, var13);
            if (var11 < var13) {
               return yoWci4chSkrUFYggVQ.sineOut((float)var11 / (float)var13);
            } else if (var11 >= var17) {
               float var19 = Math.clamp((float)(var11 - var17) / (float)var15, 0.0F, 1.0F);
               return 1.0F - yoWci4chSkrUFYggVQ.sineInOut(var19);
            } else {
               return 1.0F;
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void Ty41UZPi(Render3DEvent var1) {
      this.i9UjckE8dw();
   }

   public int xUeei0S2IijQ() {
      return YZOHxmpYtElZ(this.mleWyQfz6IrO(), 0.7F);
   }

   public boolean SMcws5T1(LivingEntity var1) {
      if (var1 == null || var1 == mc.player) {
         return false;
      } else if (var1 instanceof PlayerEntity var2) {
         return XLOymh3OITXWHWZBBe.isFriend(var2)
            ? this.effectTargets.isSelected("Friends")
            : this.effectTargets.isSelected("Players");
      } else if (var1 instanceof AnimalEntity) {
         return this.effectTargets.isSelected("Animals");
      } else {
         return var1 instanceof MobEntity ? this.effectTargets.isSelected("Mobs") : false;
      }
   }

   public long mC5YUrkI() {
      return System.currentTimeMillis() - this.effectStartMillis;
   }

   public static KillEffectModule getInstanceIfReady() {
      uwxDcxudgh var0 = SEM94wVxyfftRmvERT.getModules();
      return var0 == null ? null : var0.getByType(KillEffectModule.class).orElse(instance);
   }

   public void KOPqcms47fT() {
      long var1 = this.VBiAD8A(150L);
      this.soundQueue.schedule(vqvJiHgFexTE4hcl.FRAG_EFFECT_PULSE, 0L, 1.0F);
      this.soundQueue.schedule(vqvJiHgFexTE4hcl.FRAG_EFFECT_KNOCK_MAIN, var1, 1.0F);
      this.soundQueue.schedule(vqvJiHgFexTE4hcl.FRAG_EFFECT_SPARKS_COLLISION, var1 * 2L, 0.2F);
      this.soundQueue.schedule(vqvJiHgFexTE4hcl.FRAG_EFFECT_ECHO_MAIN, var1 * 3L, 0.6F);
   }

   public int GLGT5ucNfn() {
      return YZOHxmpYtElZ(this.mleWyQfz6IrO(), 0.18F);
   }

   public int olnQWxfhg2fa() {
      return Y1AizEi(this.mleWyQfz6IrO(), 0.08F);
   }

   public void onAfterTranslucent(Framebuffer var1, Matrix4f var2, Matrix4f var3, Vec3d var4) {
      if (this.isEnabled()) {
         if (!WiOGBcsT4VFTbov.shouldDisableFragEffectScanShader() && !RvjVEzPn9DsBllFpDv.isDisabledAfterError()) {
            RvjVEzPn9DsBllFpDv.render(
               var1,
               var2,
               var3,
               var4,
               this.activeEffectSpeedMultiplier,
               this.X7VjFne(),
               this.GLGT5ucNfn(),
               this.UeulcYOSY(),
               this.g7iOHnGv5z(),
               this.xUeei0S2IijQ(),
               this.koskaEhO5(),
               this.olnQWxfhg2fa(),
               this.TktRCrkKYL()
            );
         }
      }
   }
}
