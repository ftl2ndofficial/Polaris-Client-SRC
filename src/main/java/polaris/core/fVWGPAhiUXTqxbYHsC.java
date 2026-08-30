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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@dtp3NYrM8Z
@Ml5nP
@esYAbDw
public final class fVWGPAhiUXTqxbYHsC implements MinecraftInstance {
   public final ModeSetting players;
   public static final Identifier BLOOM = Identifier.of("cataclysm", "textures/features/dashtrail/dashbloom.png");
   public final StringSetting lifetimeMs;
   public static final int CLIENT_A = ColorUtil.rgba(127, 242, 255, 255);
   public final ModeSetting self;
   public final StringSetting opacity;
   public static final int MAX_POINTS = 480;
   public final StringSetting spread;
   public final ModeSetting friends;
   public final Random random = new Random();
   public final StringSetting density;
   public static final Identifier GLOW = Identifier.of("cataclysm", "textures/masks/glow.png");
   public final Set<Integer> seenIds;
   public final Map<Integer, Vec3d> lastPositions;
   public final List<uNArqESPksBHp> points = new ArrayList<>();
   public final ModeSetting doubleLayer;
   public static final double MIN_SPEED = 0.06;
   public final ModeSetting softGlow;
   public final ModeSetting enabled;
   public static final Identifier CIRCLE = Identifier.of("cataclysm", "textures/masks/circle.png");
   public static final int CLIENT_B = ColorUtil.rgba(255, 50, 150, 255);
   public final StringSetting height;
   public final StringSetting maxDistance;
   public final Set<RenderLayer> usedTypes;
   public final ListSetting customColor;
   public final KeybindSetting colorMode;
   public final StringSetting endSize;
   public final StringSetting startSize;

   public fVWGPAhiUXTqxbYHsC() {
      this.lastPositions = new HashMap<>();
      this.seenIds = new HashSet<>();
      this.usedTypes = new HashSet<>();
      this.enabled = new ModeSetting(
         "Dash Trail", "3D circular trail behind moving players.", false
      );
      this.self = new ModeSetting(
         "Dash Self", "Draw trail for you.", true
      );
      this.players = new ModeSetting(
         "Dash Players", "Draw trail for other players.", false
      );
      this.friends = new ModeSetting(
         "Dash Friends", "Draw trail for friends.", true
      );
      this.colorMode = new KeybindSetting(
         "Dash Color Mode",
         "Trail color mode.",
         "Client",
         "Client",
         "Custom",
         "Rainbow",
         "Random"
      );
      this.customColor = new ListSetting(
         "Dash Color",
         "Custom trail color.",
         new Color(140, 200, 255, 255)
      );
      this.lifetimeMs = new StringSetting(
         "Dash Lifetime",
         "How long each circle lives (ms).",
         900.0,
         200.0,
         2500.0,
         50.0
      );
      this.startSize = new StringSetting(
         "Dash Start Size",
         "Circle size at spawn.",
         0.38,
         0.12,
         1.2,
         0.02
      );
      this.endSize = new StringSetting(
         "Dash End Size",
         "Circle size at death (smaller = taper).",
         0.06,
         0.01,
         0.6,
         0.01
      );
      this.density = new StringSetting(
         "Dash Density",
         "How many circles spawn while moving.",
         1.0,
         0.3,
         3.0,
         0.1
      );
      this.spread = new StringSetting(
         "Dash Spread",
         "Random offset around the body.",
         0.12,
         0.0,
         0.45,
         0.01
      );
      this.height = new StringSetting(
         "Dash Height",
         "Vertical spawn bias (0 = feet, 1 = head).",
         0.45,
         0.0,
         1.0,
         0.05
      );
      this.maxDistance = new StringSetting(
         "Dash Max Distance",
         "Max distance to render others.",
         30.0,
         10.0,
         100.0,
         1.0
      );
      this.softGlow = new ModeSetting(
         "Dash Soft Glow", "Extra bloom around circles.", true
      );
      this.doubleLayer = new ModeSetting(
         "Dash Double Layer", "Core circle + outer glow.", true
      );
      this.opacity = new StringSetting(
         "Dash Opacity", "Overall trail opacity.", 0.9, 0.2, 1.0, 0.05
      );
      this.colorMode.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.customColor.visibleWhen(() -> this.enabled.getValue() && this.colorMode.is("Custom") && this.ICKdQMO());
      this.lifetimeMs.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.startSize.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.endSize.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.density.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.spread.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.height.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.maxDistance.visibleWhen(() -> this.enabled.getValue() && (this.players.getValue() || this.friends.getValue()));
      this.softGlow.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.doubleLayer.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.opacity.visibleWhen(() -> this.enabled.getValue() && this.ICKdQMO());
      this.self.visibleWhen(this.enabled::getValue);
      this.players.visibleWhen(this.enabled::getValue);
      this.friends.visibleWhen(this.enabled::getValue);
   }

   public void onWorldRender(eCxp6c9nLhwvCfxAZ var1) {
      long var2 = System.currentTimeMillis();
      this.points.removeIf(var2x -> var2x.jMGFGc1gxgnr(var2));
      if (!this.points.isEmpty() && mc.gameRenderer != null) {
         MatrixStack var4 = var1.getStack();
         Immediate var5 = mc.getBufferBuilders().getEntityVertexConsumers();
         Vec3d var6 = mc.gameRenderer.getCamera().getCameraPos();
         Quaternionf var7 = mc.gameRenderer.getCamera().getRotation();
         float var8 = var1.getPartialTicks();
         float var9 = this.opacity.getFloat();
         this.usedTypes.clear();

         for (uNArqESPksBHp var11 : this.points) {
            float var12 = var11.T5lFVloi(var2);
            float var13 = fvM9HaTOQZ(var12) * var9;
            if (!(var13 <= 0.02F)) {
               float var14 = MathHelper.lerp(var12, this.startSize.getFloat(), this.endSize.getFloat());
               var14 *= var11.scale;
               if (!(var14 <= 0.005F)) {
                  Vec3d var15 = var11.TXybdCyC(var8);
                  int var16 = ColorUtil.multAlpha(var11.color, var13);
                  if (this.softGlow.getValue()) {
                     float var17 = var14 * (1.85F + 0.35F * (1.0F - var12));
                     int var18 = ColorUtil.multAlpha(ColorUtil.lerpColor(var11.color, ColorUtil.WHITE, 0.15F), var13 * 0.28F);
                     this.cXabCfxQtzF(var4, var5, BLOOM, var15, var6, var7, var17, var18);
                  }

                  if (this.doubleLayer.getValue()) {
                     int var22 = ColorUtil.multAlpha(var11.color, var13 * 0.55F);
                     this.cXabCfxQtzF(var4, var5, GLOW, var15, var6, var7, var14 * 1.15F, var22);
                     int var23 = ColorUtil.multAlpha(ColorUtil.lerpColor(var11.color, ColorUtil.WHITE, 0.35F), var13);
                     this.cXabCfxQtzF(var4, var5, CIRCLE, var15, var6, var7, var14 * 0.72F, var23);
                  } else {
                     this.cXabCfxQtzF(var4, var5, GLOW, var15, var6, var7, var14, var16);
                  }
               }
            }
         }

         for (RenderLayer var20 : this.usedTypes) {
            var5.draw(var20);
         }

         this.usedTypes.clear();
      }
   }

   public int ReKDxlSVtG() {
      if (this.colorMode.is("Custom")) {
         return this.customColor.getValue().getRGB() | 0xFF000000;
      }

      if (this.colorMode.is("Rainbow")) {
         float var2 = (float)(System.currentTimeMillis() % 2000L) / 2000.0F;
         return Color.HSBtoRGB(var2, 0.85F, 1.0F) | 0xFF000000;
      }

      if (this.colorMode.is("Random")) {
         return Color.getHSBColor(this.random.nextFloat(), 0.9F, 1.0F).getRGB() | 0xFF000000;
      }

      float var1 = (MathHelper.sin((float)System.currentTimeMillis() / 520.0F) + 1.0F) * 0.5F;
      return ColorUtil.lerpColor(CLIENT_A, CLIENT_B, var1);
   }

   public List<Setting<?>> settings() {
      return List.of(
         this.enabled,
         this.self,
         this.players,
         this.friends,
         this.colorMode,
         this.customColor,
         this.lifetimeMs,
         this.startSize,
         this.endSize,
         this.density,
         this.spread,
         this.height,
         this.maxDistance,
         this.softGlow,
         this.doubleLayer,
         this.opacity
      );
   }

   public static float fvM9HaTOQZ(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      if (var1 < 0.08F) {
         return var1 / 0.08F;
      } else {
         return var1 > 0.65F ? 1.0F - (var1 - 0.65F) / 0.35F : 1.0F;
      }
   }

   public boolean ICKdQMO() {
      return this.self.getValue() || this.players.getValue() || this.friends.getValue();
   }

   public void onTick(MinecraftClient var1) {
      if (var1 != null && var1.world != null && var1.player != null) {
         long var2 = System.currentTimeMillis();
         this.points.removeIf(var2x -> var2x.jMGFGc1gxgnr(var2));
         if (!this.ICKdQMO()) {
            this.lastPositions.clear();
         } else {
            this.seenIds.clear();

            for (PlayerEntity var5 : var1.world.getPlayers()) {
               if (this.beR4iLe7yyD(var5, var1)) {
                  this.seenIds.add(var5.getId());
                  this.R4bkH3(var5, var2);
               }
            }

            this.lastPositions.keySet().removeIf(var1x -> !this.seenIds.contains(var1x));

            for (uNArqESPksBHp var7 : this.points) {
               var7.ZqAgVf();
            }

            this.aiVTQRhw();
         }
      } else {
         this.points.clear();
         this.lastPositions.clear();
      }
   }

   public boolean isOn() {
      return this.enabled.getValue();
   }

   public void cXabCfxQtzF(MatrixStack var1, Immediate var2, Identifier var3, Vec3d var4, Vec3d var5, Quaternionf var6, float var7, int var8) {
      if (!(var7 <= 0.001F) && ColorUtil.getAlpha(var8) > 0) {
         RenderLayer var9 = sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(var3);
         this.usedTypes.add(var9);
         VertexConsumer var10 = var2.getBuffer(var9);
         float var11 = var7 * 0.5F;
         var1.push();
         var1.translate(var4.x - var5.x, var4.y - var5.y, var4.z - var5.z);
         var1.multiply(var6);
         Entry var12 = var1.peek();
         BatchRenderUtil.textured(var10, var12, -var11, -var11, 0.0F, 0.0F, 0.0F, var8);
         BatchRenderUtil.textured(var10, var12, var11, -var11, 0.0F, 1.0F, 0.0F, var8);
         BatchRenderUtil.textured(var10, var12, var11, var11, 0.0F, 1.0F, 1.0F, var8);
         BatchRenderUtil.textured(var10, var12, -var11, var11, 0.0F, 0.0F, 1.0F, var8);
         BatchRenderUtil.textured(var10, var12, -var11, var11, 0.0F, 0.0F, 1.0F, var8);
         BatchRenderUtil.textured(var10, var12, var11, var11, 0.0F, 1.0F, 1.0F, var8);
         BatchRenderUtil.textured(var10, var12, var11, -var11, 0.0F, 1.0F, 0.0F, var8);
         BatchRenderUtil.textured(var10, var12, -var11, -var11, 0.0F, 0.0F, 0.0F, var8);
         var1.pop();
      }
   }

   public void aiVTQRhw() {
      int var1 = this.points.size() - 480;
      if (var1 > 0) {
         this.points.subList(0, var1).clear();
      }
   }

   public void R4bkH3(PlayerEntity var1, long var2) {
      Vec3d var4 = var1.getEntityPos();
      Vec3d var5 = this.lastPositions.put(var1.getId(), var4);
      if (var5 != null) {
         Vec3d var6 = var4.subtract(var5);
         double var7 = Math.sqrt(var6.x * var6.x + var6.z * var6.z);
         if (!(var7 < 0.06) && !(var6.lengthSquared() > 36.0)) {
            float var9 = this.density.getFloat();
            int var10 = MathHelper.clamp((int)Math.ceil(var6.length() / 0.06 * var9), 1, 20);
            int var11 = Math.max(100, Math.round(this.lifetimeMs.getFloat()));
            double var12 = this.spread.getValue();
            double var14 = this.height.getValue();
            double var16 = var1.getHeight();

            for (int var18 = 0; var18 < var10; var18++) {
               float var19 = var10 == 1 ? 0.5F : (float)var18 / var10;
               double var20 = var4.x - var6.x * var19 + (this.random.nextDouble() - 0.5) * var12 * 2.0;
               double var22 = var4.y + var16 * var14 + (this.random.nextDouble() - 0.5) * var12 * 0.8;
               double var24 = var4.z - var6.z * var19 + (this.random.nextDouble() - 0.5) * var12 * 2.0;
               Vec3d var26 = var6.multiply(0.02)
                  .add((this.random.nextDouble() - 0.5) * 0.01, (this.random.nextDouble() - 0.3) * 0.008, (this.random.nextDouble() - 0.5) * 0.01);
               float var27 = 0.85F + this.random.nextFloat() * 0.3F;
               int var28 = Math.round(var11 * (0.85F + this.random.nextFloat() * 0.3F));
               this.points.add(new uNArqESPksBHp(new Vec3d(var20, var22, var24), var26, this.ReKDxlSVtG(), var28, var27));
            }

            this.aiVTQRhw();
         }
      }
   }

   public void onDisable() {
      this.points.clear();
      this.lastPositions.clear();
      this.usedTypes.clear();
   }

   public boolean beR4iLe7yyD(PlayerEntity var1, MinecraftClient var2) {
      if (var1 == null || !var1.isAlive()) {
         return false;
      }

      if (var1 == var2.player) {
         return this.self.getValue();
      }

      double var3 = this.maxDistance.getValue();
      return var2.player.squaredDistanceTo(var1) > var3 * var3 ? false : XLOymh3OITXWHWZBBe.isFriend(var1) ? this.friends.getValue() : this.players.getValue();
   }
}
