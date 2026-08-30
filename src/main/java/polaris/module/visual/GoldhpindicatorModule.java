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


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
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

@nGBvL
@SRt3sbY
public final class GoldhpindicatorModule extends Module {
   public final StringSetting lifetime;
   public long lastTickTime;
   public final StringSetting spawnRate;
   public final StringSetting spread;
   public static final Random RANDOM = new Random();
   public static GoldhpindicatorModule instance;
   private final StringSetting heartSize = this.register(
      new StringSetting("Size", "Heart particle size.", 0.25, 0.05, 0.8, 0.05)
   );
   public final StringSetting riseSpeed;
   public static final Identifier HEART_TEXTURE = Identifier.of("cataclysm", "textures/particles/heart1.png");
   public final List<dmH9EgLVgiVd> particles;

   public GoldhpindicatorModule() {
      super(
         "GoldHPIndicator",
         "Golden hearts on players with absorption.",
         Category.VISUAL
      );
      this.spawnRate = this.register(
         new StringSetting(
            "Spawn Rate", "Hearts per second per player.", 3.0, 0.5, 10.0, 0.5
         )
      );
      this.lifetime = this.register(
         new StringSetting("Lifetime", "Heart lifetime ms.", 1500.0, 500.0, 4000.0, 100.0)
      );
      this.spread = this.register(
         new StringSetting("Spread", "Horizontal spread.", 0.4, 0.0, 1.0, 0.05)
      );
      this.riseSpeed = this.register(
         new StringSetting("Rise Speed", "Upward speed.", 0.03, 0.005, 0.1, 0.005)
      );
      this.particles = new ArrayList<>();
      this.lastTickTime = System.currentTimeMillis();
      instance = this;
   }

   @F2Bz9ynN4nZas
   public void YLUCpxyWIwv(eCxp6c9nLhwvCfxAZ var1) {
      if (!this.particles.isEmpty() && mc.world != null) {
         Camera var2 = mc.gameRenderer.getCamera();
         Vec3d var3 = var2.getCameraPos();
         Quaternionf var4 = var2.getRotation();
         MatrixStack var5 = var1.getStack();
         Immediate var6 = mc.getBufferBuilders().getEntityVertexConsumers();

         for (dmH9EgLVgiVd var8 : this.particles) {
            float var9 = Math.min(1.0F, (float)var8.age / (float)var8.lifetime);
            int var10 = (int)(255.0F * (1.0F - var9));
            if (var10 > 0) {
               int var11 = ColorUtil.rgba(255, 215, 0, var10);
               float var12 = var8.size * (1.0F - var9 * 0.3F);
               var5.push();
               var5.translate(var8.x - var3.x, var8.y - var3.y, var8.z - var3.z);
               var5.multiply(var4);
               var5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180.0F));
               Entry var13 = var5.peek();
               RenderLayer var14 = sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(HEART_TEXTURE);
               VertexConsumer var15 = var6.getBuffer(var14);
               BatchRenderUtil.textured(var15, var13, -var12, -var12, 0.0F, 0.0F, 0.0F, var11);
               BatchRenderUtil.textured(var15, var13, var12, -var12, 0.0F, 1.0F, 0.0F, var11);
               BatchRenderUtil.textured(var15, var13, var12, var12, 0.0F, 1.0F, 1.0F, var11);
               BatchRenderUtil.textured(var15, var13, -var12, var12, 0.0F, 0.0F, 1.0F, var11);
               var5.pop();
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void OezrpvRtmshs(x5k0diISQJim5igAr var1) {
      if (mc.world != null && mc.player != null) {
         long var2 = System.currentTimeMillis();
         float var4 = Math.min(0.1F, (float)(var2 - this.lastTickTime) / 1000.0F);
         this.lastTickTime = var2;

         for (Entity var6 : mc.world.getEntities()) {
            if (var6 instanceof PlayerEntity var7 && var7 != mc.player && var7.isAlive()) {
               float var8 = var7.getAbsorptionAmount();
               if (var8 > 0.0F) {
                  float var9 = this.spawnRate.getFloat();
                  float var10 = var9 * var4;
                  if (RANDOM.nextFloat() < var10) {
                     this.mDCsSlu(var7);
                  }
               }
            }
         }

         Iterator var11 = this.particles.iterator();

         while (var11.hasNext()) {
            dmH9EgLVgiVd var12 = (dmH9EgLVgiVd)var11.next();
            var12.age += (long)(var4 * 1000.0F);
            var12.y = var12.y + this.riseSpeed.getFloat() * var4 * 60.0F;
            var12.x = var12.x + var12.motionX * var4;
            var12.z = var12.z + var12.motionZ * var4;
            if (var12.age >= var12.lifetime) {
               var11.remove();
            }
         }
      }
   }

   public static GoldhpindicatorModule getInstance() {
      return instance;
   }

   public void mDCsSlu(LivingEntity var1) {
      double var2 = var1.getX() + (RANDOM.nextDouble() - 0.5) * this.spread.getValue() * 2.0;
      double var4 = var1.getY() + var1.getHeight() * 0.8 + RANDOM.nextDouble() * 0.3;
      double var6 = var1.getZ() + (RANDOM.nextDouble() - 0.5) * this.spread.getValue() * 2.0;
      double var8 = (RANDOM.nextDouble() - 0.5) * 0.008;
      double var10 = (RANDOM.nextDouble() - 0.5) * 0.008;
      long var12 = this.lifetime.getValue().longValue() + RANDOM.nextLong(500L);
      this.particles.add(new dmH9EgLVgiVd(var2, var4, var6, var8, var10, var12, this.heartSize.getFloat()));
   }
}
