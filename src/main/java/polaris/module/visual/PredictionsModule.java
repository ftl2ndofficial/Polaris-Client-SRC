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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;

@SRt3sbY
public final class PredictionsModule extends Module {
   public static final String TEXTURE_SNOWFLAKE = "Snowflake";
   public static final String TEXTURE_CUBE = "Cube";
   public final List<I4shxeqs4oJCkS8> particles;
   public static final Identifier PARTICLE_CROSS = Identifier.of("cataclysm", "textures/features/predictions/particles/cross.png");
   public static final String TEXTURE_RANDOM = "Random";
   public final ListSetting lineColor;
   public static final long PARTICLE_SPAWN_INTERVAL_MS = 42L;
   public long lastParticleUpdateMs;
   public static final Identifier PARTICLE_LIGHTNING = Identifier.of("cataclysm", "textures/features/predictions/particles/lightning.png");
   private final Map<Integer, Long> lastParticleSpawnMs;
   public final KeybindSetting particleTexture;
   public final Random random;
   public final List<Vec3d> simulationPoints;
   public static final EYeP4AteRP1XCsLo PROFILE_ITEM = new EYeP4AteRP1XCsLo(0.98, 0.04);
   public final Matrix4f inverseProjection;
   public static final Identifier PARTICLE_SQUARE = Identifier.of("cataclysm", "textures/features/predictions/particles/square.png");
   public static final Identifier PARTICLE_CUBE = Identifier.of("cataclysm", "textures/features/predictions/particles/cube.png");
   public static final Identifier PARTICLE_STAR = Identifier.of("cataclysm", "textures/features/predictions/particles/star.png");
   public static final String TEXTURE_GLOW = "Glow";
   public static final String TEXTURE_SQUARE = "Square";
   private static final String[] PARTICLE_TEXTURE_MODES = new String[]{
      "Glow",
      "Star",
      "Heart",
      "Lightning",
      "Triangle",
      "Cross",
      "Crown",
      "Dollar",
      "Rhombus",
      "Snowflake",
      "Skull",
      "Cube",
      "Square",
      "Random"
   };
   public final ListSetting particleColor;
   public final Set<RenderLayer> usedParticleRenderTypes;
   public static final String TEXTURE_DOLLAR = "Dollar";
   public final Vector4f unprojectScratch;
   public static final Identifier PARTICLE_HEART = Identifier.of("cataclysm", "textures/features/predictions/particles/heart.png");
   public static final int MAX_PARTICLES = 650;
   public static final Identifier PARTICLE_GLOW = Identifier.of("cataclysm", "textures/features/predictions/particles/glow.png");
   public static final Identifier PARTICLE_SNOWFLAKE = Identifier.of("cataclysm", "textures/features/predictions/particles/snowflake.png");
   public final StringSetting range;
   public final StringSetting particleSize;
   public static final Identifier PARTICLE_TRIANGLE = Identifier.of("cataclysm", "textures/features/predictions/particles/triangle.png");
   public static final Identifier PARTICLE_CROWN = Identifier.of("cataclysm", "textures/features/predictions/particles/crown.png");
   public final StringSetting particleCount;
   public static final Identifier PARTICLE_DOLLAR = Identifier.of("cataclysm", "textures/features/predictions/particles/dollar.png");
   public static final String TEXTURE_CROSS = "Cross";
   public final Matrix4f inverseView;
   public final StringSetting particleLifetime;
   public static final String TEXTURE_STAR = "Star";
   public final ModeSetting particleWhiteCenter;
   public static final EYeP4AteRP1XCsLo PROFILE_ARROW = new EYeP4AteRP1XCsLo(0.99, 0.05);
   public static final String TEXTURE_TRIANGLE = "Triangle";
   public static final String TEXTURE_LIGHTNING = "Lightning";
   public final StringSetting particleSpeed;
   public static final String TEXTURE_RHOMBUS = "Rhombus";
   public final ModeSetting particleSpin;
   public final StringSetting lineWidth;
   public static final String TEXTURE_SKULL = "Skull";
   public static final Identifier PARTICLE_SKULL = Identifier.of("cataclysm", "textures/features/predictions/particles/skull.png");
   public final BooleanSetting render;
   public static final EYeP4AteRP1XCsLo PROFILE_PEARL = new EYeP4AteRP1XCsLo(0.99, 0.03);
   public static final String TEXTURE_CROWN = "Crown";
   public final ModeSetting randomParticleColor;
   public static final String TEXTURE_HEART = "Heart";
   private final BooleanSetting targets = this.register(
      new BooleanSetting(
         "Targets",
         "Objects rendered by predictions.",
         new String[]{
            "Held",
            "Pearls",
            "Arrows",
            "Tridents",
            "Items"
         },
         "Held",
         "Pearls",
         "Arrows",
         "Tridents",
         "Items"
      )
   );

   public PredictionsModule() {
      super(
         "Predictions",
         "Draws projectile and thrown item trajectories.",
         Category.VISUAL
      );
      this.render = this.register(
         new BooleanSetting(
            "Render",
            "Prediction visuals.",
            new String[]{
               "Trajectory", "Landing", "Particles"
            },
            "Trajectory",
            "Landing",
            "Particles"
         )
      );
      this.range = this.register(
         new StringSetting(
            "Range", "Maximum prediction render distance.", 128.0, 16.0, 256.0, 1.0
         )
      );
      this.lineWidth = this.register(
         new StringSetting("Line Width", "Trajectory line width.", 2.0, 1.0, 2.5, 0.1)
      );
      this.particleTexture = this.register(
         new KeybindSetting(
            "Particle Texture",
            "Texture used for projectile particles.",
            "Glow",
            PARTICLE_TEXTURE_MODES
         )
      );
      this.particleCount = this.register(
         new StringSetting(
            "Particle Count",
            "Particles spawned per moving projectile pulse.",
            4.0,
            1.0,
            10.0,
            1.0
         )
      );
      this.particleSize = this.register(
         new StringSetting(
            "Particle Size",
            "Projectile particle quad size.",
            0.23,
            0.05,
            0.75,
            0.01
         )
      );
      this.particleSpeed = this.register(
         new StringSetting(
            "Particle Speed",
            "Projectile particle scatter speed.",
            0.3,
            0.05,
            1.5,
            0.01
         )
      );
      this.particleLifetime = this.register(
         new StringSetting(
            "Particle Lifetime",
            "Projectile particle lifetime in milliseconds.",
            900.0,
            250.0,
            2500.0,
            50.0
         )
      );
      this.randomParticleColor = this.register(
         new ModeSetting(
            "Random Particle Color", "Uses random particle colors.", false
         )
      );
      this.particleWhiteCenter = this.register(
         new ModeSetting(
            "White Center",
            "Draws a bright center inside projectile particles.",
            true
         )
      );
      this.particleSpin = this.register(
         new ModeSetting("Particle Spin", "Rotates projectile particles.", true)
      );
      this.lineColor = this.register(
         new ListSetting(
            "Line Color", "Prediction line color.", new Color(127, 242, 255, 230)
         )
      );
      this.particleColor = this.register(
         new ListSetting(
            "Particle Color",
            "Thrown object trail color.",
            new Color(185, 125, 255, 215)
         )
      );
      this.random = new Random();
      this.particles = new ArrayList<>();
      this.simulationPoints = new ArrayList<>(181);
      this.lastParticleSpawnMs = new HashMap<>();
      this.usedParticleRenderTypes = new HashSet<>();
      this.inverseProjection = new Matrix4f();
      this.inverseView = new Matrix4f();
      this.unprojectScratch = new Vector4f();
      this.particleTexture.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleCount.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleSize.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleSpeed.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleLifetime.visibleWhen(() -> this.render.isSelected("Particles"));
      this.randomParticleColor.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleWhiteCenter.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleSpin.visibleWhen(() -> this.render.isSelected("Particles"));
      this.particleColor.visibleWhen(() -> this.render.isSelected("Particles") && !this.randomParticleColor.getValue());
   }

   public double XYHZooUK() {
      double var1 = this.range.getFloat();
      return var1 * var1 * 4.0;
   }

   public void qmMmJxJNl(List<Vec3d> var1, boolean var2, int var3, float var4, boolean var5) {
      if (var1.size() >= 2) {
         int var6 = var1.size() - 1;

         for (int var7 = 1; var7 < var1.size(); var7++) {
            float var8 = 1.0F - (float)(var7 - 1) / var6 * 0.55F;
            float var9 = 1.0F - (float)var7 / var6 * 0.55F;
            U40czXlVcs.drawLineGradient(
               (Vec3d)var1.get(var7 - 1), (Vec3d)var1.get(var7), ColorUtil.multAlpha(var3, var8), ColorUtil.multAlpha(var3, var9), var4, false
            );
         }

         if (var5 && var2) {
            Vec3d var11 = (Vec3d)var1.get(var1.size() - 1);
            double var12 = 0.11;
            Box var10 = new Box(
               var11.x - var12,
               var11.y - 0.015,
               var11.z - var12,
               var11.x + var12,
               var11.y + 0.015,
               var11.z + var12
            );
            U40czXlVcs.drawBox(var10, ColorUtil.multAlpha(var3, 0.65F), 1.0F, true, true, false);
            U40czXlVcs.drawBoxOverlay(var10, ColorUtil.multAlpha(var3, 0.85F), 1.25F);
         }
      }
   }

   public void FEg30wNbMya(Entity var1, Vec3d var2, Vec3d var3, long var4) {
      long var6 = this.lastParticleSpawnMs.getOrDefault(var1.getId(), 0L);
      if (var4 - var6 >= 42L) {
         this.lastParticleSpawnMs.put(var1.getId(), var4);
         int var8 = Math.max(1, (int)Math.round(this.particleCount.getValue()));
         double var9 = Math.max(0.12, var1.getWidth() * 0.8);
         double var11 = Math.max(0.12, var1.getHeight());
         double var13 = this.particleSpeed.getFloat() / 18.0;

         for (int var15 = 0; var15 < var8; var15++) {
            Vec3d var16 = var2.add(this.DK8VZtH(-var9, var9), this.random.nextDouble() * var11, this.DK8VZtH(-var9, var9));
            Vec3d var17 = new Vec3d(this.DK8VZtH(-var13, var13), this.DK8VZtH(-var13, var13), this.DK8VZtH(-var13, var13))
               .add(var3.multiply(-0.018));
            this.particles
               .add(
                  new I4shxeqs4oJCkS8(
                     this.b2RlYrzt4(),
                     var16,
                     var17,
                     var4,
                     Math.round(this.particleLifetime.getFloat()),
                     this.mwt6fO7q(),
                     this.random.nextFloat() * 360.0F,
                     this.DK8VZtH(-5.0, 5.0),
                     0.78F + this.random.nextFloat() * 0.5F
                  )
               );
         }

         int var18 = this.particles.size() - 650;
         if (var18 > 0) {
            this.particles.subList(0, var18).clear();
         }
      }
   }

   public QECuusqcVeof ndDkHWPGam(Camera var1) {
      Vec3d var2 = U40czXlVcs.lastCameraPos;
      if (var2 == null || !this.KRFDQiw85YV(var2)) {
         var2 = var1.getCameraPos();
      }

      QECuusqcVeof var3 = this.YWjfY9GOacCD(var2);
      if (var3 != null) {
         return var3;
      }

      Vec3d var4 = this.uBEYeJhB(var1.getPitch(), var1.getYaw());
      return this.KRFDQiw85YV(var4) && var4.lengthSquared() > 1.0E-6 ? new QECuusqcVeof(var2, var4) : null;
   }

   public boolean KRFDQiw85YV(Vec3d var1) {
      return var1 != null && Double.isFinite(var1.x) && Double.isFinite(var1.y) && Double.isFinite(var1.z);
   }

   public QECuusqcVeof YWjfY9GOacCD(Vec3d var1) {
      try {
         this.inverseProjection.set(U40czXlVcs.lastProjMat).invert();
         this.inverseView.set(U40czXlVcs.lastModMat).invert();
         Vec3d var2 = this.MkASSaJ(this.inverseProjection, this.inverseView, -1.0F);
         Vec3d var3 = this.MkASSaJ(this.inverseProjection, this.inverseView, 1.0F);
         if (this.KRFDQiw85YV(var2) && this.KRFDQiw85YV(var3)) {
            Vec3d var4 = var3.subtract(var2);
            return var4.lengthSquared() < 1.0E-8 ? null : new QECuusqcVeof(var1.add(var2), var4.normalize());
         } else {
            return null;
         }
      } catch (RuntimeException var5) {
         return null;
      }
   }

   public Identifier b2RlYrzt4() {
      String var1 = this.particleTexture.getValue();
      if ("Random".equals(var1)) {
         var1 = PARTICLE_TEXTURE_MODES[this.random.nextInt(PARTICLE_TEXTURE_MODES.length - 1)];
      }
      return switch (var1) {
         case "Star" -> PARTICLE_STAR;
         case "Heart" -> PARTICLE_HEART;
         case "Lightning" -> PARTICLE_LIGHTNING;
         case "Triangle" -> PARTICLE_TRIANGLE;
         case "Cross" -> PARTICLE_CROSS;
         case "Crown" -> PARTICLE_CROWN;
         case "Dollar" -> PARTICLE_DOLLAR;
         case "Rhombus", "Square" -> PARTICLE_SQUARE;
         case "Snowflake" -> PARTICLE_SNOWFLAKE;
         case "Skull" -> PARTICLE_SKULL;
         case "Cube" -> PARTICLE_CUBE;
         default -> PARTICLE_GLOW;
      };
   }

   public Vec3d uBEYeJhB(float var1, float var2) {
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = -var2 * (float) (Math.PI / 180.0);
      float var5 = MathHelper.cos(var3);
      return new Vec3d(MathHelper.sin(var4) * var5, -MathHelper.sin(var3), MathHelper.cos(var4) * var5).normalize();
   }

   public boolean j0WMgM1WCE(PlayerEntity var1, ItemStack var2) {
      return var1.isUsingItem() && !var1.getActiveItem().isEmpty() && var1.getActiveItem().getItem() == var2.getItem();
   }

   public boolean jxNZxi(Entity var1) {
      float var2 = this.range.getFloat();
      return var2 <= 0.0F || mc.player == null || mc.player.squaredDistanceTo(var1) <= var2 * var2;
   }

   public void XFPa3Q4zZdVB(float var1, long var2) {
      if (!this.particles.isEmpty()) {
         this.particles.removeIf(var2x -> var2x.sIJQ1wcC(var2));

         for (I4shxeqs4oJCkS8 var5 : this.particles) {
            var5.wugikJ(var1);
         }
      }
   }

   public void o5YY9FBm(MatrixStack var1, Immediate var2, Vec3d var3, Quaternionf var4, I4shxeqs4oJCkS8 var5, long var6) {
      float var8 = var5.J3iROqu(var6);
      if (!(var8 <= 0.01F)) {
         float var9 = this.particleSize.getFloat() * var5.Wt5pMrjN() * (0.55F + var8 * 0.45F);
         int var10 = ColorUtil.multAlpha(var5.PoJ30HBofEW(), var8);
         float var11 = this.particleSpin.getValue() ? var5.kXksGIHcDRB() : 3.15F;
         this.pQwV4m(var1, var2, var5.QaYsxY(), var5.SUMPIDxpAxBi(), var3, var4, var9, var11, var10);
         if (this.particleWhiteCenter.getValue()) {
            this.pQwV4m(
               var1, var2, var5.QaYsxY(), var5.SUMPIDxpAxBi(), var3, var4, var9 * 0.42F, var11, ColorUtil.rgba(255, 255, 255, Math.round(230.0F * var8))
            );
         }
      }
   }

   public void pQwV4m(MatrixStack var1, Immediate var2, Identifier var3, Vec3d var4, Vec3d var5, Quaternionf var6, float var7, float var8, int var9) {
      if (var3 != null && !(var7 <= 0.001F) && ColorUtil.getAlpha(var9) > 0) {
         RenderLayer var10 = sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(var3);
         this.usedParticleRenderTypes.add(var10);
         VertexConsumer var11 = var2.getBuffer(var10);
         var1.push();
         var1.translate(var4.x - var5.x, var4.y - var5.y, var4.z - var5.z);
         var1.multiply(var6);
         var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var8));
         Entry var12 = var1.peek();
         float var13 = var7 * 0.5F;
         BatchRenderUtil.textured(var11, var12, -var13, -var13, 0.0F, 0.0F, 0.0F, var9);
         BatchRenderUtil.textured(var11, var12, var13, -var13, 0.0F, 1.0F, 0.0F, var9);
         BatchRenderUtil.textured(var11, var12, var13, var13, 0.0F, 1.0F, 1.0F, var9);
         BatchRenderUtil.textured(var11, var12, -var13, var13, 0.0F, 0.0F, 1.0F, var9);
         var1.pop();
      }
   }

   public void qn87MVf(float var1, double var2, float var4, boolean var5) {
      if (this.targets.isSelected("Held") && mc.player != null) {
         anjme5HxQIOUEq var6 = this.eqxu2G(mc.player, mc.player.getMainHandStack());
         if (var6 == null) {
            var6 = this.eqxu2G(mc.player, mc.player.getOffHandStack());
         }

         if (var6 != null && this.targets.isSelected(var6.target().pgwPK8uR())) {
            QECuusqcVeof var7 = this.ndDkHWPGam(mc.gameRenderer.getCamera());
            if (var7 != null && !(var7.direction().lengthSquared() < 1.0E-6)) {
               Vec3d var8 = var7.origin().add(var7.direction().multiply(0.05));
               Vec3d var9 = var7.direction().multiply(var6.speed());
               boolean var10 = this.Ab7NVSv2IlhX(var8, var9, this.Pdoe0jkQ(var6.target()), 180, mc.player, var2, this.simulationPoints);
               this.qmMmJxJNl(this.simulationPoints, var10, this.lineColor.getValue().getRGB(), var4, var5);
            }
         }
      }
   }

   public ePaUCrXVsDW tfctPe(Entity var1) {
      if (var1 instanceof EnderPearlEntity) {
         return ePaUCrXVsDW.PEARLS;
      } else if (var1 instanceof TridentEntity) {
         return ePaUCrXVsDW.TRIDENTS;
      } else if (var1 instanceof PersistentProjectileEntity) {
         return ePaUCrXVsDW.ARROWS;
      } else {
         return var1 instanceof ItemEntity var2 && !var2.getStack().isEmpty() ? ePaUCrXVsDW.ITEMS : null;
      }
   }

   @Override
   public void onDisable() {
      this.particles.clear();
      this.lastParticleSpawnMs.clear();
      this.usedParticleRenderTypes.clear();
      this.lastParticleUpdateMs = 0L;
   }

   public void JmbPhBNC(eCxp6c9nLhwvCfxAZ var1, long var2) {
      if (!this.particles.isEmpty() && mc.gameRenderer != null) {
         MatrixStack var4 = var1.getStack();
         Immediate var5 = mc.getBufferBuilders().getEntityVertexConsumers();
         Vec3d var6 = mc.gameRenderer.getCamera().getCameraPos();
         Quaternionf var7 = mc.gameRenderer.getCamera().getRotation();
         this.usedParticleRenderTypes.clear();

         for (I4shxeqs4oJCkS8 var9 : this.particles) {
            this.o5YY9FBm(var4, var5, var6, var7, var9, var2);
         }

         for (RenderLayer var11 : this.usedParticleRenderTypes) {
            var5.draw(var11);
         }

         this.usedParticleRenderTypes.clear();
      }
   }

   public Vec3d MkASSaJ(Matrix4f var1, Matrix4f var2, float var3) {
      Vector4f var4 = this.unprojectScratch.set(0.0F, 0.0F, var3, 1.0F);
      var1.transform(var4);
      if (Math.abs(var4.w) > 1.0E-6F) {
         var4.div(var4.w);
      }

      var2.transform(var4);
      if (Math.abs(var4.w) > 1.0E-6F) {
         var4.div(var4.w);
      }

      return new Vec3d(var4.x, var4.y, var4.z);
   }

   public double DK8VZtH(double var1, double var3) {
      return var1 + (var3 - var1) * this.random.nextDouble();
   }

   public boolean lkKwIVsqp09(Entity var1, Vec3d var2) {
      return !(var1 instanceof ItemEntity var3) ? var2.lengthSquared() > 1.0E-5 : !this.qUMeUL(var3, var2) && var2.lengthSquared() > 1.0E-5;
   }

   public anjme5HxQIOUEq eqxu2G(PlayerEntity var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty()) {
         if (var2.getItem() == Items.ENDER_PEARL) {
            return new anjme5HxQIOUEq(ePaUCrXVsDW.PEARLS, 1.5);
         }

         if (var2.getItem() instanceof BowItem) {
            if (!this.j0WMgM1WCE(var1, var2)) {
               return null;
            }

            float var5 = BowItem.getPullProgress(var1.getItemUseTime());
            return var5 > 0.1F ? new anjme5HxQIOUEq(ePaUCrXVsDW.ARROWS, var5 * 3.0) : null;
         } else if (var2.getItem() instanceof CrossbowItem) {
            if (CrossbowItem.isCharged(var2)) {
               return new anjme5HxQIOUEq(ePaUCrXVsDW.ARROWS, 3.15);
            }

            if (!this.j0WMgM1WCE(var1, var2)) {
               return null;
            }

            float var4 = (float)var1.getItemUseTime() / CrossbowItem.getPullTime(var2, var1);
            return var4 > 0.1F ? new anjme5HxQIOUEq(ePaUCrXVsDW.ARROWS, 3.15 * MathHelper.clamp(var4, 0.0F, 1.0F)) : null;
         } else {
            if (!(var2.getItem() instanceof TridentItem)) {
               return null;
            }

            if (!this.j0WMgM1WCE(var1, var2)) {
               return null;
            }

            float var3 = MathHelper.clamp(var1.getItemUseTime() / 10.0F, 0.0F, 1.0F);
            return var3 > 0.1F ? new anjme5HxQIOUEq(ePaUCrXVsDW.TRIDENTS, 2.5 * var3) : null;
         }
      } else {
         return null;
      }
   }

   @F2Bz9ynN4nZas
   public void Xv5kB8Y(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         boolean var2 = this.render.isSelected("Trajectory");
         boolean var3 = this.render.isSelected("Particles");
         boolean var4 = this.render.isSelected("Landing");
         if (!var2 && !var3) {
            this.particles.clear();
            this.lastParticleSpawnMs.clear();
         } else {
            long var5 = System.currentTimeMillis();
            float var7 = this.hN83KQ9oF4E0(var5);
            double var8 = this.XYHZooUK();
            float var10 = this.lineWidth.getFloat();
            if (var2) {
               this.qn87MVf(var1.getPartialTicks(), var8, var10, var4);
            }

            for (Entity var12 : mc.world.getEntities()) {
               ePaUCrXVsDW var13 = this.tfctPe(var12);
               if (var13 != null && this.targets.isSelected(var13.pgwPK8uR()) && this.jxNZxi(var12)) {
                  Vec3d var14 = var12.getVelocity();
                  if (this.lkKwIVsqp09(var12, var14)) {
                     EYeP4AteRP1XCsLo var15 = this.Pdoe0jkQ(var13);
                     Vec3d var16 = var12.getLerpedPos(var1.getPartialTicks());
                     if (var2) {
                        boolean var17 = this.Ab7NVSv2IlhX(var16, var14, var15, 180, var12, var8, this.simulationPoints);
                        this.qmMmJxJNl(this.simulationPoints, var17, this.lineColor.getValue().getRGB(), var10, var4);
                     }

                     if (var3) {
                        this.FEg30wNbMya(var12, var16, var14, var5);
                     }
                  }
               }
            }

            if (var3) {
               this.XFPa3Q4zZdVB(var7, var5);
               this.JmbPhBNC(var1, var5);
               this.lastParticleSpawnMs.entrySet().removeIf(var2x -> var5 - var2x.getValue() > 2000L);
            } else {
               this.particles.clear();
               this.lastParticleSpawnMs.clear();
            }
         }
      } else {
         this.particles.clear();
         this.lastParticleSpawnMs.clear();
      }
   }

   public float hN83KQ9oF4E0(long var1) {
      if (this.lastParticleUpdateMs == 0L) {
         this.lastParticleUpdateMs = var1;
         return 1.0F;
      } else {
         long var3 = Math.max(1L, Math.min(50L, var1 - this.lastParticleUpdateMs));
         this.lastParticleUpdateMs = var1;
         return MathHelper.clamp((float)var3 / 16.6667F, 0.25F, 3.0F);
      }
   }

   public int mwt6fO7q() {
      return this.randomParticleColor.getValue() ? Color.HSBtoRGB(this.random.nextFloat(), 0.78F, 1.0F) | 0xFF000000 : this.particleColor.getValue().getRGB();
   }

   public EYeP4AteRP1XCsLo Pdoe0jkQ(ePaUCrXVsDW var1) {
      return switch (var1) {
         case PEARLS -> PROFILE_PEARL;
         case TRIDENTS, ITEMS -> PROFILE_ARROW;
         case ARROWS -> PROFILE_ITEM;
      };
   }

   public boolean Ab7NVSv2IlhX(Vec3d var1, Vec3d var2, EYeP4AteRP1XCsLo var3, int var4, Entity var5, double var6, List<Vec3d> var8) {
      var8.clear();
      var8.add(var1);
      Vec3d var9 = var1;
      Vec3d var10 = var2;
      boolean var11 = false;

      for (int var12 = 0; var12 < var4; var12++) {
         Vec3d var13 = var9.add(var10);
         BlockHitResult var14 = mc.world.raycast(new RaycastContext(var9, var13, ShapeType.COLLIDER, FluidHandling.NONE, var5));
         if (var14 != null && var14.getType() != net.minecraft.util.hit.HitResult.Type.MISS) {
            var8.add(var14.getPos());
            var11 = true;
            break;
         }

         var8.add(var13);
         var9 = var13;
         var10 = var10.multiply(var3.drag()).add(0.0, -var3.gravity(), 0.0);
         if (var9.y < -128.0 || var9.squaredDistanceTo(var1) > var6) {
            break;
         }
      }

      return var11;
   }

   public boolean qUMeUL(ItemEntity var1, Vec3d var2) {
      if (var1.isOnGround()) {
         return true;
      }

      if (mc.world == null) {
         return false;
      }

      Box var3 = var1.getBoundingBox();
      Vec3d var4 = new Vec3d(var1.getX(), var3.minY + 0.08, var1.getZ());
      Vec3d var5 = new Vec3d(var1.getX(), var3.minY - 0.16, var1.getZ());
      BlockHitResult var6 = mc.world.raycast(new RaycastContext(var4, var5, ShapeType.COLLIDER, FluidHandling.NONE, var1));
      boolean var7 = var6 != null && var6.getType() != net.minecraft.util.hit.HitResult.Type.MISS;
      return var7 && var2.y > -0.08;
   }
}
