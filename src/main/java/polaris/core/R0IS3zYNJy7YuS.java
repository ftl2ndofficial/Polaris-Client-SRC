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
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@VaQXV
public final class R0IS3zYNJy7YuS implements MinecraftInstance {
   public final List<Eo4RDKbmfRt7TGJgoZ> circles;
   private static final Identifier[][] TEXTURES = new Identifier[][]{
      {
            acQay9mEEFc("textures/features/jumpcircle/shtorm1.png"),
            acQay9mEEFc("textures/features/jumpcircle/shtorm2.png"),
            acQay9mEEFc("textures/features/jumpcircle/glow.png")
      },
      {
            acQay9mEEFc("textures/features/jumpcircle/glow.png"),
            acQay9mEEFc("textures/features/jumpcircle/omut2.png"),
            acQay9mEEFc("textures/features/jumpcircle/omut3.png")
      },
      {
            acQay9mEEFc("textures/features/jumpcircle/colso1.png"),
            acQay9mEEFc("textures/features/jumpcircle/omut2.png"),
            acQay9mEEFc("textures/features/jumpcircle/colso3.png")
      },
      {
            acQay9mEEFc("textures/features/jumpcircle/boom1.png"),
            acQay9mEEFc("textures/features/jumpcircle/boom2.png"),
            acQay9mEEFc("textures/features/jumpcircle/glow.png")
      }
   };
   public final ModeSetting enabled = new ModeSetting(
      "Jump Circle", "Expanding textured ring when you jump.", false
   );
   public Vec3d lastGroundPos;
   public final StringSetting speed;
   public final KeybindSetting texture = new KeybindSetting(
      "Circle Texture",
      "Jump circle style.",
      "Storm",
      "Storm",
      "Pool",
      "Rings",
      "Explosion"
   );
   public final KeybindSetting colorMode;
   public final StringSetting lifetime;
   public final StringSetting size = new StringSetting(
      "Circle Size", "Max circle size.", 1.4, 0.5, 3.0, 0.1
   );
   public final ListSetting customColor;
   public boolean wasOnGround;

   public R0IS3zYNJy7YuS() {
      this.speed = new StringSetting(
         "Circle Speed", "Rotation speed.", 4.8, 0.0, 8.0, 0.1
      );
      this.lifetime = new StringSetting(
         "Circle Lifetime",
         "Circle lifetime (ms).",
         650.0,
         250.0,
         1500.0,
         50.0
      );
      this.colorMode = new KeybindSetting(
         "Circle Color",
         "Color mode.",
         "Rainbow",
         "Rainbow",
         "Custom"
      );
      this.customColor = new ListSetting(
         "Circle Custom Color",
         "Circle color.",
         new Color(120, 200, 255, 255)
      );
      this.circles = new ArrayList<>();
      this.customColor.visibleWhen(() -> this.enabled.getValue() && this.colorMode.is("Custom"));
      this.texture.visibleWhen(this.enabled::getValue);
      this.size.visibleWhen(this.enabled::getValue);
      this.speed.visibleWhen(this.enabled::getValue);
      this.lifetime.visibleWhen(this.enabled::getValue);
      this.colorMode.visibleWhen(this.enabled::getValue);
   }

   public void onDisable() {
      this.circles.clear();
      this.lastGroundPos = null;
   }

   public static int Iodqhbzsp(int var0, float var1) {
      float[] var2 = Color.RGBtoHSB(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, null);
      var2[0] = (var2[0] + var1) % 1.0F;
      return Color.HSBtoRGB(var2[0], var2[1], var2[2]) | 0xFF000000;
   }

   public void SzbGXsqkg(MatrixStack var1, VertexConsumer var2, Vec3d var3, Eo4RDKbmfRt7TGJgoZ var4, long var5, float var7) {
      float var8 = MathHelper.clamp((float)(var5 - var4.born) / var7, 0.0F, 1.0F);
      float var9 = 1.0F - var8;
      float var10 = MathHelper.lerp(var8, 0.15F, this.size.getFloat());
      float var11 = (float)(var5 - var4.born) / 1000.0F * 360.0F * this.speed.getFloat();
      int var12 = this.YahgXlVsuKX((int)((var5 - var4.born) / 4L));
      int var13 = ColorUtil.multAlpha(var12, var9 * var9 * 0.45F);
      int var14 = ColorUtil.multAlpha(Iodqhbzsp(var12, 0.5F), var9 * var9);
      double var15 = var4.pos.x - var3.x;
      double var17 = var4.pos.y + 0.04 - var3.y;
      double var19 = var4.pos.z - var3.z;
      var1.push();
      var1.translate(var15, var17, var19);
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
      var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var11));
      float var21 = var10 * 1.22F;
      Entry var22 = var1.peek();
      BatchRenderUtil.textured(var2, var22, -var21, -var21, 0.0F, 0.0F, 0.0F, var13);
      BatchRenderUtil.textured(var2, var22, var21, -var21, 0.0F, 1.0F, 0.0F, var13);
      BatchRenderUtil.textured(var2, var22, var21, var21, 0.0F, 1.0F, 1.0F, var13);
      BatchRenderUtil.textured(var2, var22, -var21, var21, 0.0F, 0.0F, 1.0F, var13);
      float var23 = var10;
      var1.translate(0.0F, 0.0F, -0.002F);
      var22 = var1.peek();
      BatchRenderUtil.textured(var2, var22, -var23, -var23, 0.0F, 0.0F, 0.0F, var14);
      BatchRenderUtil.textured(var2, var22, var23, -var23, 0.0F, 1.0F, 0.0F, var14);
      BatchRenderUtil.textured(var2, var22, var23, var23, 0.0F, 1.0F, 1.0F, var14);
      BatchRenderUtil.textured(var2, var22, -var23, var23, 0.0F, 0.0F, 1.0F, var14);
      var1.pop();
   }

   public void onTick(x5k0diISQJim5igAr var1) {
      if (mc.player != null && mc.world != null) {
         boolean var2 = mc.player.isOnGround();
         if (var2) {
            this.lastGroundPos = mc.player.getEntityPos();
         }

         if (this.wasOnGround && !var2 && mc.player.getVelocity().y > 0.05) {
            Vec3d var3 = this.lastGroundPos == null ? mc.player.getEntityPos() : this.lastGroundPos;
            this.circles.add(new Eo4RDKbmfRt7TGJgoZ(var3, System.currentTimeMillis()));
         }

         this.wasOnGround = var2;
      }
   }

   public void onWorldRender(eCxp6c9nLhwvCfxAZ var1) {
      if (this.enabled.getValue() && !this.circles.isEmpty() && mc.player != null) {
         long var2 = System.currentTimeMillis();
         float var4 = this.lifetime.getFloat();
         Iterator var5 = this.circles.iterator();

         while (var5.hasNext()) {
            if ((float)(var2 - ((Eo4RDKbmfRt7TGJgoZ)var5.next()).born) > var4) {
               var5.remove();
            }
         }

         if (!this.circles.isEmpty()) {
            Camera var6 = mc.gameRenderer.getCamera();
            Vec3d var7 = var6.getCameraPos();
            Identifier[] var8 = TEXTURES[this.qWm3igCp7()];
            Immediate var9 = mc.getBufferBuilders().getEntityVertexConsumers();
            MatrixStack var10 = var1.getStack();

            for (Identifier var14 : var8) {
               RenderLayer var15 = sSCEwTHGySxCdEGPB.WORLD_PARTICLES_GLOW.apply(var14);
               VertexConsumer var16 = var9.getBuffer(var15);

               for (Eo4RDKbmfRt7TGJgoZ var18 : this.circles) {
                  this.SzbGXsqkg(var10, var16, var7, var18, var2, var4);
               }

               var9.draw(var15);
            }
         }
      }
   }

   public int YahgXlVsuKX(int var1) {
      if (this.colorMode.is("Custom")) {
         return this.customColor.getValue().getRGB();
      }

      float var2 = (float)((System.currentTimeMillis() + var1) % 3000L) / 3000.0F;
      return Color.HSBtoRGB(var2, 0.7F, 1.0F) | 0xFF000000;
   }

   public int qWm3igCp7() {
      return switch ((String)this.texture.getValue()) {
         case "Pool" -> 1;
         case "Rings" -> 2;
         case "Explosion" -> 3;
         default -> 0;
      };
   }

   public void onEnable() {
      this.circles.clear();
      this.wasOnGround = mc.player != null && mc.player.isOnGround();
      this.lastGroundPos = mc.player == null ? null : mc.player.getEntityPos();
   }

   public static Identifier acQay9mEEFc(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public boolean isOn() {
      return this.enabled.getValue();
   }

   public List<Setting<?>> settings() {
      return List.of(this.enabled, this.texture, this.size, this.speed, this.lifetime, this.colorMode, this.customColor);
   }
}
