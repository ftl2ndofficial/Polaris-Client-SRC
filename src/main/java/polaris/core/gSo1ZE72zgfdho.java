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
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Matrix3f;
import org.joml.Vector3f;

@dtp3NYrM8Z
@nGBvL
@Ml5nP
public final class gSo1ZE72zgfdho extends Module {
   public final List<GWWLsyCNek7tiGibm> meteors;
   public boolean meshesLoaded;
   public final ListSetting customColor;
   public final Set<RenderLayer> used;
   public final ColorSetting createParticles = this.register(
      new ColorSetting(
         "Создать партиклы",
         ZTQCLHvB4.tM0MpRdQ(
            "uZSoGW/VZeBX7TW6fhpF1iNPG4XCOcg3WViwgalwuYVIL9cbYLhqgFDmoSRpGiyDZZl8c02M7qaqh62R6X7Wg5BFzR47pqAo5C+xgUO5j9GbEFJavbZaWZg5q7XICybYh3DJvRyvvEYhGr0sxkFXpr0V2gjnnZtd0+Q2"
         ),
         gSo1ZE72zgfdho::PTiGFsEnAd
      )
   );
   public final KeybindSetting hitPhysics;
   public final BooleanSetting effects;
   public final Vector3f[] cubeVerts;
   public final Map<MxYKXsBntYy, List<kaxaGGv5ZVW>> orbits;
   public final BooleanSetting hitTypes;
   public final List<WPtWdrtGswGfsUT8p> hits;
   public final Map<String, List<kaxaGGv5ZVW>> customOrbits;
   public final ModeSetting hitBounce;
   public final StringSetting count;
   public final Random rng;
   public final StringSetting hitCount;
   public final ModeSetting hitOnlyCrit;
   public static gSo1ZE72zgfdho instance;
   public final StringSetting hitScale;
   public final Vector3f tmpA;
   public final Map<MxYKXsBntYy, vzc12Cma41Hd3B> meshes;
   public final StringSetting glow;
   public final StringSetting hitSpeed;
   public final ModeSetting customParticles = this.register(
      new ModeSetting(
         "Custom 3D Particles",
         "Отображать 3D партиклы из редактора.",
         true
      )
   );
   public final StringSetting hitLifetime;
   public final KeybindSetting colorMode;
   public final StringSetting size;
   public final StringSetting tailLength;
   public final Vector3f tmpB;
   public static final Identifier DASH_BLOOM = Identifier.of("cataclysm", "textures/world/dashbloom.png");
   public final StringSetting radius;
   public static final Identifier GLOWBOOST = Identifier.of("cataclysm", "textures/features/jumpcircle/glowboost.png");
   public final Matrix3f rot;
   public final StringSetting lifetime;
   public final ModeSetting hit;
   private static final int[] CUBE_EDGES = new int[]{0, 1, 1, 2, 2, 3, 3, 0, 0, 4, 1, 5, 2, 6, 3, 7, 4, 5, 5, 6, 6, 7, 7, 4};

   public gSo1ZE72zgfdho() {
      super("Particles", "", Category.VISUAL);
      this.effects = this.register(
         new BooleanSetting(
            "Effects",
            "",
            qC2G5z(),
            "Meteor",
            "Cubes",
            "Stars"
         )
      );
      this.count = this.register(new StringSetting("Count", "", 14.0, 1.0, 80.0, 1.0));
      this.lifetime = this.register(new StringSetting("Lifetime", "", 1600.0, 500.0, 5000.0, 100.0));
      this.size = this.register(new StringSetting("Size", "", 0.45, 0.1, 1.5, 0.05));
      this.radius = this.register(new StringSetting("Radius", "", 8.0, 0.5, 40.0, 0.5));
      this.tailLength = this.register(new StringSetting("Tail Length", "", 0.3, 0.05, 0.7, 0.05));
      this.glow = this.register(new StringSetting("Glow", "", 1.0, 0.0, 3.0, 0.1));
      this.hit = this.register(new ModeSetting("Hit Particles", "", true));
      this.hitTypes = this.register(
         new BooleanSetting(
            "Hit Types",
            "",
            new String[]{"Cubes", "Diamond", "Triangle"},
            "Cubes",
            "Diamond"
         )
      );
      this.hitPhysics = this.register(
         new KeybindSetting(
            "Hit Physics",
            "",
            "Both",
            "Drop",
            "Fly",
            "Both"
         )
      );
      this.hitCount = this.register(new StringSetting("Hit Count", "", 10.0, 1.0, 20.0, 1.0));
      this.hitLifetime = this.register(new StringSetting("Hit Lifetime", "", 1000.0, 100.0, 3000.0, 50.0));
      this.hitSpeed = this.register(new StringSetting("Hit Speed", "", 1.0, 0.1, 3.0, 0.1));
      this.hitScale = this.register(new StringSetting("Hit Scale", "", 1.0, 0.5, 1.5, 0.1));
      this.hitOnlyCrit = this.register(new ModeSetting("Hit Only Crit", "", false));
      this.hitBounce = this.register(new ModeSetting("Hit Bounce", "", false));
      this.colorMode = this.register(
         new KeybindSetting(
            "Color",
            "",
            "Rainbow",
            "Rainbow",
            "Custom"
         )
      );
      this.customColor = this.register(new ListSetting("Custom Color", "", new Color(120, 200, 255, 255)));
      this.meteors = new ArrayList<>();
      this.orbits = new EnumMap<>(MxYKXsBntYy.class);
      this.meshes = new EnumMap<>(MxYKXsBntYy.class);
      this.customOrbits = new HashMap<>();
      this.hits = new ArrayList<>();
      this.used = new HashSet<>();
      this.rng = new Random();
      this.rot = new Matrix3f();
      this.tmpA = new Vector3f();
      this.tmpB = new Vector3f();
      this.cubeVerts = new Vector3f[8];
      this.hitTypes.visibleWhen(this.hit::getValue);
      this.hitPhysics.visibleWhen(this.hit::getValue);
      this.hitCount.visibleWhen(this.hit::getValue);
      this.hitLifetime.visibleWhen(this.hit::getValue);
      this.hitSpeed.visibleWhen(this.hit::getValue);
      this.hitScale.visibleWhen(this.hit::getValue);
      this.hitOnlyCrit.visibleWhen(this.hit::getValue);
      this.hitBounce.visibleWhen(() -> this.hit.getValue() && !this.hitPhysics.is("Fly"));
      this.tailLength.visibleWhen(() -> this.effects.isSelected("Meteor"));
      this.customColor.visibleWhen(() -> this.colorMode.is("Custom"));

      for (int var1 = 0; var1 < 8; var1++) {
         this.cubeVerts[var1] = new Vector3f();
      }

      instance = this;
   }

   public static gSo1ZE72zgfdho getInstance() {
      return instance;
   }

   public boolean WLTdaL(double var1, double var3, double var5) {
      if (mc.world == null) {
         return false;
      }

      BlockPos var7 = BlockPos.ofFloored(var1, var3, var5);
      return !mc.world.getBlockState(var7).getCollisionShape(mc.world, var7).isEmpty();
   }

   public static void PTiGFsEnAd() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null) {
         var0.setScreen(new xGjH0hsyBj7iv2Z(var0.currentScreen));
      }
   }

   public static void u6QX0TagSaSd(MatrixStack var0, VertexConsumer var1, Camera var2, Vec3d var3, Vec3d var4, float var5, int var6) {
      if (ColorUtil.getAlpha(var6) > 0 && !(var5 <= 0.001F)) {
         var0.push();
         var0.translate((float)(var4.x - var3.x), (float)(var4.y - var3.y), (float)(var4.z - var3.z));
         var0.multiply(var2.getRotation());
         Entry var7 = var0.peek();
         float var8 = var5 * 0.5F;
         var1.vertex(var7, -var8, -var8, 0.0F).texture(0.0F, 0.0F).color(var6);
         var1.vertex(var7, var8, -var8, 0.0F).texture(1.0F, 0.0F).color(var6);
         var1.vertex(var7, var8, var8, 0.0F).texture(1.0F, 1.0F).color(var6);
         var1.vertex(var7, -var8, var8, 0.0F).texture(0.0F, 1.0F).color(var6);
         var0.pop();
      }
   }

   public void cEbx1RngnJ1(long var1) {
      if (mc.player != null) {
         Vec3d var3 = mc.player.getEntityPos();
         double var4 = Math.max(1.5, this.radius.getFloat());
         int var6 = Math.max(1, this.count.getValue().intValue());

         for (oBBsB1lerLZQQu var9 : qvmtB1xPwi.getInstance().getCustomParticles()) {
            List var10 = this.customOrbits.computeIfAbsent(var9.getId(), var0 -> new ArrayList<>());
            this.MVBQaqGsE0(var10, true, var3, var4, var6, var1, var9.getRx(), var9.getRy(), var9.getRz());
            vzc12Cma41Hd3B var11 = var9.buildWireMesh();
            if (!var11.isEmpty()) {
               this.sBDRMs(var10, var11, var1, this.size.getFloat() * var9.getScale(), 0.6F, 0.6F);
            }
         }
      }
   }

   public void gjEb7Sa(Vector3f var1, Vector3f var2, Vec3d var3, int var4) {
      U40czXlVcs.drawLine(
         new Vec3d(var3.x + var1.x, var3.y + var1.y, var3.z + var1.z),
         new Vec3d(var3.x + var2.x, var3.y + var2.y, var3.z + var2.z),
         var4,
         1.6F,
         true
      );
   }

   public void MVBQaqGsE0(List<kaxaGGv5ZVW> var1, boolean var2, Vec3d var3, double var4, int var6, long var7, float var9, float var10, float var11) {
      if (!var2) {
         var1.clear();
      } else {
         var1.removeIf(var2x -> var7 - var2x.born > var2x.life);

         while (var1.size() > var6) {
            var1.remove(0);
         }

         while (var1.size() < var6) {
            var1.add(this.VpUmDaI9N(var3, var7, var9, var10, var11));
         }
      }
   }

   public static float eagLK1yUfMlN(float var0) {
      if (var0 < 0.15F) {
         return var0 / 0.15F;
      } else {
         return var0 > 0.75F ? Math.max(0.0F, (1.0F - var0) / 0.25F) : 1.0F;
      }
   }

   public void ygZF8pA(long var1) {
      Iterator var3 = this.hits.iterator();

      while (var3.hasNext()) {
         WPtWdrtGswGfsUT8p var4 = (WPtWdrtGswGfsUT8p)var3.next();
         if (var1 - var4.born >= var4.life) {
            var3.remove();
         } else {
            var4.prev = var4.pos;
            if (var4.bounce) {
               if (this.WLTdaL(var4.pos.x, var4.pos.y, var4.pos.z + var4.vel.z)) {
                  var4.vel = new Vec3d(var4.vel.x, var4.vel.y, -var4.vel.z * 0.7);
               }

               if (this.WLTdaL(var4.pos.x, var4.pos.y + var4.vel.y, var4.pos.z)) {
                  var4.vel = new Vec3d(var4.vel.x * 0.95, -var4.vel.y * 0.55, var4.vel.z * 0.95);
               }

               if (this.WLTdaL(var4.pos.x + var4.vel.x, var4.pos.y, var4.pos.z)) {
                  var4.vel = new Vec3d(-var4.vel.x * 0.7, var4.vel.y, var4.vel.z);
               }

               var4.vel = var4.vel.multiply(0.98).add(0.0, -0.003, 0.0);
            } else {
               var4.vel = var4.vel.multiply(0.985).add(0.0, -0.0015, 0.0);
            }

            var4.pos = var4.pos.add(var4.vel);
            double var5 = this.COwZyVNK(var4.pos.x, var4.pos.z) + 0.2;
            if (var4.pos.y < var5) {
               var4.pos = new Vec3d(var4.pos.x, var5, var4.pos.z);
               if (var4.vel.y < 0.0) {
                  var4.vel = new Vec3d(var4.vel.x * 0.9, var4.bounce ? -var4.vel.y * 0.45 : 0.0, var4.vel.z * 0.9);
               }
            }

            var4.spin += 0.12F;
         }
      }
   }

   public double COwZyVNK(double var1, double var3) {
      if (mc.world != null && mc.player != null) {
         try {
            BlockPos var5 = mc.world.getTopPosition(Type.MOTION_BLOCKING, BlockPos.ofFloored(var1, 0.0, var3));
            return var5.getY();
         } catch (Throwable var6) {
            return mc.player.getY();
         }
      } else {
         return 0.0;
      }
   }

   public Vec3d BIT2K5q(Vec3d var1, double var2) {
      double var4 = this.COwZyVNK(var1.x, var1.z) + var2;
      return var1.y < var4 ? new Vec3d(var1.x, var4, var1.z) : var1;
   }

   public void KUwvvprb(MatrixStack var1, VertexConsumer var2, Camera var3, Vec3d var4, List<kaxaGGv5ZVW> var5, long var6, float var8, float var9) {
      for (kaxaGGv5ZVW var11 : var5) {
         float var12 = (float)(var6 - var11.born) / (float)var11.life;
         if (!(var12 >= 1.0F)) {
            float var13 = eagLK1yUfMlN(var12);
            if (!(var13 <= 0.01F)) {
               Vec3d var14 = this.BIT2K5q(var11.posAt(var12), 0.25);
               float var15 = var8 * (0.55F + var12 * 0.15F);
               float var16 = 4.0F * var15;
               int var17 = TQ1UBkV(Math.round(255.0F * var13 * 0.4F * Math.min(1.0F, var9)));
               if (var17 != 0) {
                  int var18 = ColorUtil.withAlpha(var11.color, var17);
                  u6QX0TagSaSd(var1, var2, var3, var4, var14, var16, var18);
               }
            }
         }
      }
   }

   public void vYmQy4q() {
      this.meteors.clear();
      this.orbits.clear();
      this.customOrbits.clear();
      this.hits.clear();
   }

   @F2Bz9ynN4nZas
   public void QlIeMc(eCxp6c9nLhwvCfxAZ var1) {
      if (this.isEnabled() && mc.player != null && mc.world != null) {
         this.f7KwOKTs();
         long var2 = System.currentTimeMillis();
         this.dbokxeRkIK(var2);
         this.ygZF8pA(var2);
         Camera var4 = mc.gameRenderer.getCamera();
         Vec3d var5 = U40czXlVcs.lastCameraPos;
         MatrixStack var6 = var1.getStack();
         Immediate var7 = mc.getBufferBuilders().getEntityVertexConsumers();
         if (this.glow.getFloat() > 0.01F) {
            this.honpiP8cVaXc(var6, var7, var4, var5, var2);
         }

         if (this.effects.isSelected("Meteor") && !this.meteors.isEmpty()) {
            this.iXMRtOVSY(var6, var7, var4, var5, var2);
         }

         for (MxYKXsBntYy var11 : MxYKXsBntYy.VALUES) {
            if (this.uQnSXHbRaj(var11)) {
               vzc12Cma41Hd3B var12 = this.NoqyfoH(var11);
               if (!var12.isEmpty()) {
                  this.sBDRMs(this.alCYOK(var11), var12, var2, this.size.getFloat() * var11.base, var11.growBase, var11.growAge);
               }
            }
         }

         if (this.customParticles.getValue()) {
            this.cEbx1RngnJ1(var2);
         }

         if (this.hit.getValue() && !this.hits.isEmpty()) {
            this.zgIjHD(var6, var7, var4, var5, var2);
         }
      }
   }

   public void dbokxeRkIK(long var1) {
      Vec3d var3 = mc.player.getEntityPos();
      double var4 = Math.max(1.5, this.radius.getFloat());
      int var6 = Math.max(1, this.count.getValue().intValue());
      long var7 = this.lifetime.getValue().longValue();
      if (this.effects.isSelected("Meteor")) {
         this.JMPgIqNR5B2(var1);

         while (this.meteors.size() < var6) {
            this.meteors.add(this.PWpUQhuaq(var3, var4, var1, var7));
         }
      } else {
         this.meteors.clear();
      }

      for (MxYKXsBntYy var12 : MxYKXsBntYy.VALUES) {
         this.MVBQaqGsE0(this.alCYOK(var12), this.uQnSXHbRaj(var12), var3, var4, var6, var1, var12.rx, var12.ry, var12.rz);
      }
   }

   @F2Bz9ynN4nZas
   public void lYUgWuln(YTg1JxEMt7 var1) {
      if (var1.isReceive() && mc.world != null && this.uQnSXHbRaj(MxYKXsBntYy.TOTEM)) {
         if (var1.getPacket() instanceof EntityStatusS2CPacket var2 && var2.getStatus() == 35 && var2.getEntity(mc.world) instanceof LivingEntity var4) {
            long var5 = System.currentTimeMillis();
            Vec3d var7 = var4.getEntityPos().add(0.0, var4.getHeight() * 0.5, 0.0);
            List var8 = this.alCYOK(MxYKXsBntYy.TOTEM);

            for (int var9 = 0; var9 < 12; var9++) {
               var8.add(this.VpUmDaI9N(var7, var5, MxYKXsBntYy.TOTEM.rx, MxYKXsBntYy.TOTEM.ry, MxYKXsBntYy.TOTEM.rz));
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void VTeKnV(yWEoGzoRQFHKL5 var1) {
      if (this.hit.getValue() && mc.player != null) {
         if (!this.hitOnlyCrit.getValue() || !(mc.player.fallDistance <= 0.0) && !mc.player.isOnGround()) {
            Entity var2 = var1.getTarget();
            if (var2 instanceof LivingEntity && var2 != mc.player) {
               Vec3d var3 = var2.getBoundingBox().getCenter();
               ArrayList var4 = new ArrayList();
               if (this.hitTypes.isSelected("Cubes")) {
                  var4.add(n6uQEVazKFzHsGsrVl.CUBE);
               }

               if (this.hitTypes.isSelected("Diamond")) {
                  var4.add(n6uQEVazKFzHsGsrVl.DIAMOND);
               }

               if (this.hitTypes.isSelected("Triangle")) {
                  var4.add(n6uQEVazKFzHsGsrVl.TRIANGLE);
               }

               if (!var4.isEmpty()) {
                  int var5 = this.hitCount.getValue().intValue();
                  long var6 = this.hitLifetime.getValue().longValue();
                  float var8 = this.hitSpeed.getFloat() * 2.0F;
                  float var9 = 0.1F + this.size.getFloat() * 0.2F * this.hitScale.getFloat();
                  long var10 = System.currentTimeMillis();

                  for (int var12 = 0; var12 < var5; var12++) {
                     n6uQEVazKFzHsGsrVl var13 = (n6uQEVazKFzHsGsrVl)var4.get(var12 % var4.size());
                     boolean var14 = this.hitPhysics.is("Drop")
                        || this.hitPhysics.is("Both") && this.rng.nextBoolean();
                     Vec3d var15;
                     if (var14) {
                        var15 = new Vec3d(this.TN5Vuuud9HRm(-1.0, 1.0), 0.2 + this.rng.nextDouble() * 0.8, this.TN5Vuuud9HRm(-1.0, 1.0))
                           .normalize()
                           .multiply(var8 * 0.08);
                     } else {
                        var15 = new Vec3d(this.TN5Vuuud9HRm(-1.0, 1.0), this.TN5Vuuud9HRm(-0.75, 0.75), this.TN5Vuuud9HRm(-1.0, 1.0))
                           .normalize()
                           .multiply(var8 * 0.08);
                     }

                     this.hits
                        .add(
                           new WPtWdrtGswGfsUT8p(
                              var3,
                              var15,
                              var13,
                              this.C5ErDxPW(var12 * 17),
                              var9,
                              var10,
                              var6,
                              var14 && this.hitBounce.getValue(),
                              this.rng.nextFloat() * 2.0F - 1.0F,
                              this.rng.nextFloat() * 2.0F - 1.0F,
                              this.rng.nextFloat() * 2.0F - 1.0F
                           )
                        );
                  }
               }
            }
         }
      }
   }

   public double TN5Vuuud9HRm(double var1, double var3) {
      return var1 + (var3 - var1) * this.rng.nextDouble();
   }

   public boolean uQnSXHbRaj(MxYKXsBntYy var1) {
      return this.effects.isSelected(var1.displayName);
   }

   private static String[] qC2G5z() {
      String[] var0 = MxYKXsBntYy.displayNames();
      String[] var1 = new String[var0.length + 1];
      var1[0] = "Meteor";
      System.arraycopy(var0, 0, var1, 1, var0.length);
      return var1;
   }

   public int C5ErDxPW(int var1) {
      if (this.colorMode.is("Custom")) {
         return this.customColor.getValue().getRGB() | 0xFF000000;
      }

      float var2 = (float)((System.currentTimeMillis() + var1 * 20L) % 3000L) / 3000.0F;
      return Color.HSBtoRGB(var2, 0.75F, 1.0F) | 0xFF000000;
   }

   public kaxaGGv5ZVW VpUmDaI9N(Vec3d var1, long var2, float var4, float var5, float var6) {
      double var7 = this.rng.nextDouble() * Math.PI * 2.0;
      double var9 = Math.acos(2.0 * this.rng.nextDouble() - 1.0);
      double var11 = 1.5;
      double var13 = Math.max(1.6, this.radius.getFloat());
      double var15 = var11 + this.rng.nextDouble() * (var13 - var11);
      double var17 = Math.sin(var9);
      Vec3d var19 = this.BIT2K5q(
         new Vec3d(
            var1.x + var17 * Math.cos(var7) * var15, var1.y + 1.0 + Math.cos(var9) * var15, var1.z + var17 * Math.sin(var7) * var15
         ),
         0.35
      );
      double var20 = this.rng.nextDouble() * Math.PI * 2.0;
      double var22 = Math.acos(2.0 * this.rng.nextDouble() - 1.0);
      double var24 = 1.6 + this.rng.nextDouble() * 1.8;
      double var26 = Math.sin(var22);
      double var28 = Math.abs(Math.cos(var22) * var24) * 0.85 + 0.4;
      Vec3d var30 = new Vec3d(var26 * Math.cos(var20) * var24, var28, var26 * Math.sin(var20) * var24);
      long var31 = Math.max(50L, Math.round(this.lifetime.getFloat() * (0.75 + this.rng.nextFloat() * 0.5)));
      return new kaxaGGv5ZVW(
         var19,
         var30,
         var2,
         var31,
         this.C5ErDxPW(this.rng.nextInt(180)),
         (this.rng.nextFloat() - 0.5F) * var4,
         (this.rng.nextFloat() - 0.5F) * var5,
         (this.rng.nextFloat() - 0.5F) * var6
      );
   }

   public void honpiP8cVaXc(MatrixStack var1, Immediate var2, Camera var3, Vec3d var4, long var5) {
      if (!(this.glow.getFloat() <= 0.01F)) {
         float var7 = this.size.getFloat();
         float var8 = MathHelper.clamp(this.glow.getFloat(), 0.0F, 3.0F);
         RenderLayer var9 = sSCEwTHGySxCdEGPB.BLOOM_ESP.apply(DASH_BLOOM);
         VertexConsumer var10 = var2.getBuffer(var9);

         for (MxYKXsBntYy var14 : MxYKXsBntYy.VALUES) {
            if (this.uQnSXHbRaj(var14)) {
               this.KUwvvprb(var1, var10, var3, var4, this.alCYOK(var14), var5, var7 * var14.base, var8);
            }
         }

         var2.draw(var9);
      }
   }

   public void zgIjHD(MatrixStack var1, Immediate var2, Camera var3, Vec3d var4, long var5) {
      float var7 = this.glow.getFloat();
      if (var7 > 0.01F) {
         RenderLayer var8 = sSCEwTHGySxCdEGPB.BLOOM_ESP.apply(DASH_BLOOM);
         VertexConsumer var9 = var2.getBuffer(var8);

         for (WPtWdrtGswGfsUT8p var11 : this.hits) {
            float var12 = (float)(var5 - var11.born) / (float)var11.life;
            float var13 = eagLK1yUfMlN(var12);
            if (!(var13 <= 0.01F)) {
               float var14 = var11.scale * (0.8F + var12 * 0.2F);
               int var15 = ColorUtil.withAlpha(var11.color, TQ1UBkV(Math.round(255.0F * var13 * 0.4F * Math.min(1.0F, var7))));
               u6QX0TagSaSd(var1, var9, var3, var4, var11.pos, 4.0F * var14, var15);
            }
         }

         var2.draw(var8);
      }

      for (WPtWdrtGswGfsUT8p var21 : this.hits) {
         float var22 = (float)(var5 - var21.born) / (float)var21.life;
         float var23 = eagLK1yUfMlN(var22);
         int var24 = ColorUtil.multAlpha(var21.color, var23);
         float var25 = var21.scale * (0.8F + var22 * 0.4F);
         this.rot.identity().rotateX(var21.rx * var21.spin).rotateY(var21.ry * var21.spin).rotateZ(var21.rz * var21.spin);
         switch (var21.kind) {
            case TRIANGLE:
               float var28 = var25 * 0.5F;

               for (int var31 = 0; var31 < 8; var31++) {
                  this.cubeVerts[var31].set((var31 & 1) == 0 ? -var28 : var28, (var31 & 2) == 0 ? -var28 : var28, (var31 & 4) == 0 ? -var28 : var28);
                  this.rot.transform(this.cubeVerts[var31]);
               }

               for (byte var32 = 0; var32 < CUBE_EDGES.length; var32 += 2) {
                  this.gjEb7Sa(this.cubeVerts[CUBE_EDGES[var32]], this.cubeVerts[CUBE_EDGES[var32 + 1]], var21.pos, var24);
               }
               break;
            case DIAMOND:
               Vector3f var27 = new Vector3f(0.0F, var25 * 0.56F, 0.0F);
               this.rot.transform(var27);
               Vector3f var30 = new Vector3f(0.0F, -var25 * 0.56F, 0.0F);
               this.rot.transform(var30);
               Vector3f var33 = new Vector3f(var25 * 0.4F, 0.0F, 0.0F);
               this.rot.transform(var33);
               Vector3f var34 = new Vector3f(-var25 * 0.4F, 0.0F, 0.0F);
               this.rot.transform(var34);
               Vector3f var18 = new Vector3f(0.0F, 0.0F, var25 * 0.4F);
               this.rot.transform(var18);
               Vector3f var19 = new Vector3f(0.0F, 0.0F, -var25 * 0.4F);
               this.rot.transform(var19);
               this.gjEb7Sa(var27, var33, var21.pos, var24);
               this.gjEb7Sa(var27, var34, var21.pos, var24);
               this.gjEb7Sa(var27, var18, var21.pos, var24);
               this.gjEb7Sa(var27, var19, var21.pos, var24);
               this.gjEb7Sa(var30, var33, var21.pos, var24);
               this.gjEb7Sa(var30, var34, var21.pos, var24);
               this.gjEb7Sa(var30, var18, var21.pos, var24);
               this.gjEb7Sa(var30, var19, var21.pos, var24);
               this.gjEb7Sa(var33, var19, var21.pos, var24);
               this.gjEb7Sa(var19, var34, var21.pos, var24);
               this.gjEb7Sa(var34, var18, var21.pos, var24);
               this.gjEb7Sa(var18, var33, var21.pos, var24);
               break;
            case CUBE:
               Vector3f var26 = new Vector3f(0.0F, var25 * 0.62F, 0.0F);
               this.rot.transform(var26);
               Vector3f var29 = new Vector3f(var25 * 0.56F, -var25 * 0.24F, 0.0F);
               this.rot.transform(var29);
               Vector3f var16 = new Vector3f(-var25 * 0.28F, -var25 * 0.24F, var25 * 0.4816F);
               this.rot.transform(var16);
               Vector3f var17 = new Vector3f(-var25 * 0.28F, -var25 * 0.24F, -var25 * 0.4816F);
               this.rot.transform(var17);
               this.gjEb7Sa(var26, var29, var21.pos, var24);
               this.gjEb7Sa(var26, var16, var21.pos, var24);
               this.gjEb7Sa(var26, var17, var21.pos, var24);
               this.gjEb7Sa(var29, var16, var21.pos, var24);
               this.gjEb7Sa(var16, var17, var21.pos, var24);
               this.gjEb7Sa(var17, var29, var21.pos, var24);
         }
      }
   }

   public static void khd9kARO(MatrixStack var0, VertexConsumer var1, Camera var2, Vec3d var3, Vec3d var4, float var5, int var6, boolean var7) {
      int var8 = var7 ? ColorUtil.multAlpha(var6, 0.45F) : var6;
      u6QX0TagSaSd(var0, var1, var2, var3, var4, var5 * 1.9F, var8);
      if (var7) {
         u6QX0TagSaSd(var0, var1, var2, var3, var4, var5, var6);
      }
   }

   public List<kaxaGGv5ZVW> alCYOK(MxYKXsBntYy var1) {
      return this.orbits.computeIfAbsent(var1, var0 -> new ArrayList<>());
   }

   public void iXMRtOVSY(MatrixStack var1, Immediate var2, Camera var3, Vec3d var4, long var5) {
      float var7 = this.size.getFloat();
      float var8 = Math.max(0.025F, var7 * 0.24F);
      float var9 = Math.max(0.05F, this.tailLength.getFloat());
      RenderLayer var10 = sSCEwTHGySxCdEGPB.BLOOM_ESP.apply(GLOWBOOST);
      VertexConsumer var11 = var2.getBuffer(var10);

      for (GWWLsyCNek7tiGibm var13 : this.meteors) {
         float var14 = (float)(var5 - var13.born) / (float)var13.life;
         if (!(var14 >= 1.0F)) {
            Vec3d var15 = var13.start.add(var13.vel.multiply(var14));
            var13.pushHistory(var15, var5);
            float var16 = eagLK1yUfMlN(var14);
            long var17 = Math.max(1L, (long)((float)var13.life * var9));
            int var19 = var13.histCount - 1;

            while (var19 > 0 && var5 - var13.histTime[var19] > var17) {
               var19--;
            }

            for (int var20 = var19; var20 > 0; var20--) {
               double var21 = var13.histX[var20];
               double var23 = var13.histY[var20];
               double var25 = var13.histZ[var20];
               double var27 = var13.histX[var20 - 1];
               double var29 = var13.histY[var20 - 1];
               double var31 = var13.histZ[var20 - 1];
               double var33 = var27 - var21;
               double var35 = var29 - var23;
               double var37 = var31 - var25;
               double var39 = Math.sqrt(var33 * var33 + var35 * var35 + var37 * var37);
               int var41 = Math.min(20, Math.max(1, (int)Math.ceil(var39 / var8)));

               for (int var42 = 0; var42 < var41; var42++) {
                  float var43 = (float)var42 / var41;
                  long var44 = var13.histTime[var20] + (long)((double)(var13.histTime[var20 - 1] - var13.histTime[var20]) * var43);
                  float var46 = MathHelper.clamp((float)(var5 - var44) / (float)var17, 0.0F, 1.0F);
                  float var47 = (1.0F - var46) * (1.0F - var46);
                  if (!(var47 <= 0.0F)) {
                     float var48 = var7 * (0.34F + (float)Math.sqrt(var47) * 0.86F);
                     int var49 = ColorUtil.withAlpha(var13.color, TQ1UBkV(Math.round(255.0F * var16 * var47 * 0.5F)));
                     khd9kARO(var1, var11, var3, var4, new Vec3d(var21 + var33 * var43, var23 + var35 * var43, var25 + var37 * var43), var48, var49, false);
                  }
               }
            }

            if (var13.histCount > 0) {
               Vec3d var50 = new Vec3d(var13.histX[0], var13.histY[0], var13.histZ[0]);
               int var51 = ColorUtil.withAlpha(var13.color, TQ1UBkV(Math.round(255.0F * var16)));
               khd9kARO(var1, var11, var3, var4, var50, var7, var51, true);
            }
         }
      }

      var2.draw(var10);
   }

   @Override
   public void onDisable() {
      this.vYmQy4q();
   }

   public static int TQ1UBkV(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public GWWLsyCNek7tiGibm PWpUQhuaq(Vec3d var1, double var2, long var4, long var6) {
      double var8 = this.rng.nextDouble() * Math.PI * 2.0;
      double var10 = Math.acos(2.0 * this.rng.nextDouble() - 1.0);
      double var12 = 1.5 + this.rng.nextDouble() * Math.max(0.5, var2 - 1.5);
      double var14 = Math.sin(var10);
      Vec3d var16 = this.BIT2K5q(
         new Vec3d(
            var1.x + var14 * Math.cos(var8) * var12, var1.y + 1.0 + Math.cos(var10) * var12, var1.z + var14 * Math.sin(var8) * var12
         ),
         0.35
      );
      double var17 = this.rng.nextDouble() * Math.PI * 2.0;
      double var19 = Math.acos(2.0 * this.rng.nextDouble() - 1.0);
      double var21 = 4.0 + this.rng.nextDouble() * 7.0;
      double var23 = Math.sin(var19);
      Vec3d var25 = new Vec3d(var23 * Math.cos(var17) * var21, Math.cos(var19) * var21 * 0.55 - 1.2, var23 * Math.sin(var17) * var21);
      long var26 = Math.max(80L, Math.round(var6 * (0.75 + this.rng.nextFloat() * 0.5)));
      return new GWWLsyCNek7tiGibm(var16, var25, var4, var26, this.C5ErDxPW(this.rng.nextInt(180)));
   }

   public void f7KwOKTs() {
      if (!this.meshesLoaded) {
         this.meshesLoaded = true;

         for (MxYKXsBntYy var4 : MxYKXsBntYy.VALUES) {
            if (this.uQnSXHbRaj(var4)) {
               this.NoqyfoH(var4);
            }
         }
      }
   }

   public void JMPgIqNR5B2(long var1) {
      this.meteors.removeIf(var2 -> var1 - var2.born > var2.life);

      while (this.meteors.size() > this.count.getValue().intValue()) {
         this.meteors.remove(0);
      }
   }

   public vzc12Cma41Hd3B NoqyfoH(MxYKXsBntYy var1) {
      return this.meshes.computeIfAbsent(var1, var0 -> {
         vzc12Cma41Hd3B var1x = var0.loader.get();
         return var1x == null ? vzc12Cma41Hd3B.unitCube() : var1x;
      });
   }

   public void sBDRMs(List<kaxaGGv5ZVW> var1, vzc12Cma41Hd3B var2, long var3, float var5, float var6, float var7) {
      float[] var8 = var2.edges();
      if (var8.length >= 6) {
         for (kaxaGGv5ZVW var10 : var1) {
            float var11 = (float)(var3 - var10.born) / (float)var10.life;
            if (!(var11 >= 1.0F)) {
               Vec3d var12 = this.BIT2K5q(var10.posAt(var11), 0.25);
               float var13 = eagLK1yUfMlN(var11);
               float var14 = var5 * (var6 + var11 * var7);
               this.rot.identity().rotateY(var10.ry * var11).rotateX(var10.rx * var11).rotateZ(var10.rz * var11);
               int var15 = ColorUtil.multAlpha(var10.color, var13);
               float var16 = Math.max(0.5F, this.glow.getFloat());
               float var17 = 1.2F + var16 * 0.4F;

               for (byte var18 = 0; var18 + 5 < var8.length; var18 += 6) {
                  this.tmpA.set(var8[var18] * var14, var8[var18 + 1] * var14, var8[var18 + 2] * var14);
                  this.tmpB.set(var8[var18 + 3] * var14, var8[var18 + 4] * var14, var8[var18 + 5] * var14);
                  this.rot.transform(this.tmpA);
                  this.rot.transform(this.tmpB);
                  U40czXlVcs.drawLine(
                     new Vec3d(var12.x + this.tmpA.x, var12.y + this.tmpA.y, var12.z + this.tmpA.z),
                     new Vec3d(var12.x + this.tmpB.x, var12.y + this.tmpB.y, var12.z + this.tmpB.z),
                     var15,
                     var17,
                     true
                  );
               }
            }
         }
      }
   }
}
