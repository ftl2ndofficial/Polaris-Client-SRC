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


import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@esYAbDw
public final class aCnahVYdAgHm5c implements MinecraftInstance {
   public final ModeSetting hideFirstPerson;
   public final Deque<Vec3d> trail;
   public final KeybindSetting particleTexture;
   public final StringSetting pointSize;
   public Vec3d lastPoint;
   public final StringSetting particleSize;
   public final Set<RenderLayer> used;
   public final KeybindSetting mode;
   public final StringSetting particleCount;
   public int moveTicks;
   public static final Identifier SNOW = Identifier.of("cataclysm", "textures/features/particles/snowflake.png");
   public final StringSetting particleLifetime;
   public final StringSetting particleSpeed;
   public final KeybindSetting colorMode;
   public static final Identifier GLOW = Identifier.of("cataclysm", "textures/features/jumpcircle/glowboost.png");
   public static final Identifier HEART = Identifier.of("cataclysm", "textures/features/particles/heart.png");
   public int idleTicks;
   public static final Identifier FIREFLY = Identifier.of("cataclysm", "textures/features/particles/firefly.png");
   public final StringSetting opacity;
   public final List<jFZ1G6f9hRGn> particles;
   public final StringSetting length;
   public static final Identifier STAR = Identifier.of("cataclysm", "textures/features/particles/star.png");
   public final ListSetting customColor;
   public final ModeSetting enabled = new ModeSetting(
      "Trail", "Glowing trail behind you while moving.", false
   );

   public aCnahVYdAgHm5c() {
      this.mode = new KeybindSetting(
         "Trail Mode",
         "Trail style.",
         "Trails",
         "Particles",
         "Trails"
      );
      this.particleTexture = new KeybindSetting(
         "Trail Particle Texture",
         "Sprite for particle mode.",
         "Firefly",
         "Firefly",
         "Star",
         "Heart",
         "Snow"
      );
      this.hideFirstPerson = new ModeSetting(
         "Trail Hide First Person",
         "Hide trail in first person.",
         false
      );
      this.length = new StringSetting(
         "Trail Length", "Trail point capacity.", 150.0, 50.0, 300.0, 10.0
      );
      this.pointSize = new StringSetting(
         "Trail Point Size", "Trail sprite size.", 0.5, 0.1, 2.0, 0.1
      );
      this.opacity = new StringSetting(
         "Trail Opacity", "Trail opacity %.", 100.0, 10.0, 100.0, 5.0
      );
      this.particleCount = new StringSetting(
         "Trail Particle Count",
         "Spawn count while moving.",
         5.0,
         1.0,
         10.0,
         1.0
      );
      this.particleSize = new StringSetting(
         "Trail Particle Size", "Particle scale.", 0.2, 0.1, 3.0, 0.1
      );
      this.particleSpeed = new StringSetting(
         "Trail Particle Speed",
         "Particle velocity.",
         1.3,
         0.1,
         3.0,
         0.1
      );
      this.particleLifetime = new StringSetting(
         "Trail Particle Lifetime",
         "Lifetime in ticks.",
         40.0,
         10.0,
         100.0,
         5.0
      );
      this.colorMode = new KeybindSetting(
         "Trail Color",
         "Color mode.",
         "Rainbow",
         "Rainbow",
         "Custom"
      );
      this.customColor = new ListSetting(
         "Trail Custom Color",
         "Trail color.",
         new Color(120, 200, 255, 255)
      );
      this.trail = new ArrayDeque<>();
      this.particles = new ArrayList<>();
      this.used = new HashSet<>();
      this.particleTexture.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Particles"));
      this.length.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Trails"));
      this.pointSize.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Trails"));
      this.opacity.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Trails"));
      this.particleCount.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Particles"));
      this.particleSize.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Particles"));
      this.particleSpeed.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Particles"));
      this.particleLifetime.visibleWhen(() -> this.enabled.getValue() && this.mode.is("Particles"));
      this.customColor.visibleWhen(() -> this.enabled.getValue() && this.colorMode.is("Custom"));
      this.mode.visibleWhen(this.enabled::getValue);
      this.hideFirstPerson.visibleWhen(this.enabled::getValue);
      this.colorMode.visibleWhen(this.enabled::getValue);
   }

   public boolean isOn() {
      return this.enabled.getValue();
   }

   public void KnluOoslv(MatrixStack var1, Immediate var2, Identifier var3, Vec3d var4, Quaternionf var5, float var6, int var7) {
      var1.push();
      var1.translate(var4.x, var4.y, var4.z);
      var1.multiply(var5);
      this.LBCBNNpS(var2, var1.peek(), var3, var6, var7);
      var1.pop();
   }

   public void JBGLgmAtMaq(MatrixStack var1, Immediate var2, float var3) {
      Camera var4 = mc.gameRenderer.getCamera();
      Vec3d var5 = var4.getCameraPos();
      Quaternionf var6 = var4.getRotation();

      for (jFZ1G6f9hRGn var8 : this.particles) {
         float var9 = 1.0F - (float)var8.life / var8.maxLife;
         float var10 = var9 < 0.2F ? var9 / 0.2F : (var9 > 0.75F ? (1.0F - var9) / 0.25F : 1.0F);
         Vec3d var11 = var8.prev.lerp(var8.pos, var3).subtract(var5);
         int var12 = ColorUtil.multAlpha(var8.color, Math.max(0.0F, Math.min(1.0F, var10)));
         this.KnluOoslv(var1, var2, GLOW, var11, var6, var8.size * 1.7F, ColorUtil.multAlpha(var12, 0.25F));
         this.pSwnXef(var1, var2, var8.tex, var11, var6, var8.size, var12, var8.spin);
      }
   }

   public int uGYUSdz(int var1) {
      if (this.colorMode.is("Custom")) {
         return this.customColor.getValue().getRGB();
      }

      float var2 = (float)((System.currentTimeMillis() + var1 * 20L) % 3000L) / 3000.0F;
      return Color.HSBtoRGB(var2, 0.7F, 1.0F) | 0xFF000000;
   }

   public void LBCBNNpS(Immediate var1, Entry var2, Identifier var3, float var4, int var5) {
      if (!(var4 <= 1.0E-4F) && ColorUtil.getAlpha(var5) > 0) {
         RenderLayer var6 = sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(var3);
         this.used.add(var6);
         VertexConsumer var7 = var1.getBuffer(var6);
         BatchRenderUtil.textured(var7, var2, -var4, -var4, 0.0F, 0.0F, 0.0F, var5);
         BatchRenderUtil.textured(var7, var2, var4, -var4, 0.0F, 1.0F, 0.0F, var5);
         BatchRenderUtil.textured(var7, var2, var4, var4, 0.0F, 1.0F, 1.0F, var5);
         BatchRenderUtil.textured(var7, var2, -var4, var4, 0.0F, 0.0F, 1.0F, var5);
      }
   }

   public List<Setting<?>> settings() {
      return List.of(
         this.enabled,
         this.mode,
         this.particleTexture,
         this.hideFirstPerson,
         this.length,
         this.pointSize,
         this.opacity,
         this.particleCount,
         this.particleSize,
         this.particleSpeed,
         this.particleLifetime,
         this.colorMode,
         this.customColor
      );
   }

      public Identifier jpGfZPyNzk() {
      String val = (String) this.particleTexture.getValue();
      if ("heart".equalsIgnoreCase(val)) return HEART;
      if ("snow".equalsIgnoreCase(val)) return SNOW;
      if ("firefly".equalsIgnoreCase(val)) return FIREFLY;
      return STAR;
   }

   public void wCsuKSJPs26(Vec3d var1, Vec3d var2) {
      ThreadLocalRandom var3 = ThreadLocalRandom.current();
      int var4 = this.particleCount.getValue().intValue();
      float var5 = this.particleSpeed.getFloat();
      Vec3d var6 = var2.lengthSquared() > 1.0E-6 ? var2.normalize().multiply(-1.0) : Vec3d.ZERO;
      Identifier var7 = this.jpGfZPyNzk();
      int var8 = this.particleLifetime.getValue().intValue();

      for (int var9 = 0; var9 < var4; var9++) {
         double var10 = var3.nextDouble(-0.3, 0.3);
         double var12 = var3.nextDouble(-mc.player.getHeight() / 2.1, mc.player.getHeight() / 2.0);
         double var14 = var3.nextDouble(-0.3, 0.3);
         Vec3d var16 = var1.add(var6.x * 0.3 + var10, var12, var6.z * 0.3 + var14);
         double var17 = var3.nextDouble(0.0, Math.PI * 2);
         double var19 = var3.nextDouble(-Math.PI / 4, Math.PI / 4);
         double var21 = Math.cos(var19);
         double var23 = Math.sin(var19);
         Vec3d var25 = new Vec3d(
            Math.cos(var17) * var21 * var3.nextDouble(0.02, 0.06) * var5,
            var23 * var3.nextDouble(0.02, 0.06) * var5,
            Math.sin(var17) * var21 * var3.nextDouble(0.02, 0.06) * var5
         );
         int var26 = var3.nextInt(Math.max(1, var8 / 2), Math.max(2, var8));
         float var27 = this.particleSize.getFloat() * var3.nextFloat(0.7F, 1.3F);
         this.particles.add(new jFZ1G6f9hRGn(var16, var25, var26, var27, this.uGYUSdz(var9 * 10), var7, var3.nextFloat(360.0F), var3.nextFloat(-2.0F, 2.0F)));
      }
   }

   public void onTick(x5k0diISQJim5igAr var1) {
      if (mc.player != null && mc.world != null) {
         if (this.mode.is("Particles")) {
            this.LGLEvgzNQ();
         } else {
            this.IaldpaYxoFy();
         }
      }
   }

   public void onWorldRender(eCxp6c9nLhwvCfxAZ var1) {
      if (this.enabled.getValue() && mc.player != null) {
         if (!this.hideFirstPerson.getValue() || !mc.options.getPerspective().isFirstPerson()) {
            this.used.clear();
            Immediate var2 = mc.getBufferBuilders().getEntityVertexConsumers();
            if (this.mode.is("Particles")) {
               this.JBGLgmAtMaq(var1.getStack(), var2, var1.getPartialTicks());
            } else if (this.trail.size() >= 2) {
               this.ENKa2V9(var1.getStack(), var2);
            }

            for (RenderLayer var4 : this.used) {
               var2.draw(var4);
            }

            this.used.clear();
         }
      }
   }

   public void onDisable() {
      this.trail.clear();
      this.particles.clear();
      this.lastPoint = null;
      this.idleTicks = 0;
      this.moveTicks = 0;
   }

   public void pSwnXef(MatrixStack var1, Immediate var2, Identifier var3, Vec3d var4, Quaternionf var5, float var6, int var7, float var8) {
      var1.push();
      var1.translate(var4.x, var4.y, var4.z);
      var1.multiply(var5);
      var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var8));
      this.LBCBNNpS(var2, var1.peek(), var3, var6, var7);
      var1.pop();
   }

   public void ENKa2V9(MatrixStack var1, Immediate var2) {
      Camera var3 = mc.gameRenderer.getCamera();
      Vec3d var4 = var3.getCameraPos();
      Quaternionf var5 = var3.getRotation();
      float var6 = this.pointSize.getFloat();
      float var7 = this.opacity.getFloat() / 100.0F * 0.85F;
      int var8 = 0;
      int var9 = this.trail.size();

      for (Vec3d var11 : (java.util.Collection<Vec3d>)(java.util.Collection<?>)this.trail) {
         float var12 = (float)var8 / Math.max(1, var9);
         float var13 = var12 * var12 * var7;
         if (var13 >= 0.02F) {
            float var14 = var6 * (0.2F + var12 * 0.8F);
            int var15 = ColorUtil.multAlpha(this.uGYUSdz(var8 * 2), var13);
            this.KnluOoslv(var1, var2, FIREFLY, var11.subtract(var4), var5, var14 * 1.8F, ColorUtil.multAlpha(var15, 0.4F));
            this.KnluOoslv(var1, var2, FIREFLY, var11.subtract(var4), var5, var14, var15);
         }

         var8++;
      }
   }

   public void LGLEvgzNQ() {
      Vec3d var1 = mc.player.getBoundingBox().getCenter();
      Vec3d var2 = mc.player.getVelocity();
      boolean var3 = Math.abs(var2.x) > 0.05 || Math.abs(var2.z) > 0.05 || Math.abs(var2.y) > 0.15;
      if (var3) {
         this.moveTicks++;
         if (this.moveTicks >= 2) {
            this.moveTicks = 0;
            this.wCsuKSJPs26(var1, var2);
         }
      }

      Iterator var4 = this.particles.iterator();

      while (var4.hasNext()) {
         jFZ1G6f9hRGn var5 = (jFZ1G6f9hRGn)var4.next();
         var5.prev = var5.pos;
         var5.life--;
         if (var5.life > 0 && !(var5.pos.y <= mc.world.getBottomY())) {
            float var6 = 1.0F - (float)var5.life / var5.maxLife;
            Vec3d var7 = var5.vel;
            if (var6 > 0.6F) {
               float var8 = (var6 - 0.6F) / 0.4F;
               var7 = new Vec3d(var7.x * 0.98, var7.y - 0.003 * var8, var7.z * 0.98);
            } else {
               var7 = var7.multiply(0.98);
            }

            var5.vel = var7;
            var5.pos = var5.pos.add(var7);
            var5.spin = var5.spin + var5.spinSpeed;
         } else {
            var4.remove();
         }
      }
   }

   public void IaldpaYxoFy() {
      int var1 = this.length.getValue().intValue();
      Vec3d var2 = mc.player.getEntityPos().add(0.0, mc.player.getHeight() * 0.5, 0.0);
      if (this.lastPoint == null) {
         this.trail.addLast(var2);
         this.lastPoint = var2;
         this.idleTicks = 0;
      } else {
         double var3 = this.lastPoint.squaredDistanceTo(var2);
         if (var3 > 9.0E-6) {
            int var5 = Math.max(1, (int)(var3 / 0.02));
            if (var5 > 1000) {
               var5 = 0;
            }

            for (int var6 = 1; var6 <= var5; var6++) {
               this.trail.addLast(this.lastPoint.lerp(var2, (double)var6 / var5));
            }

            this.lastPoint = var2;
            this.idleTicks = 0;

            while (this.trail.size() > var1) {
               this.trail.pollFirst();
            }
         } else {
            this.idleTicks++;
            if (this.idleTicks > 2) {
               for (int var7 = 0; var7 < 3 && !this.trail.isEmpty(); var7++) {
                  this.trail.pollFirst();
               }
            }
         }
      }
   }
}
