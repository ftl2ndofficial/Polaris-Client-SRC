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


import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public class ktgg5yd8qombKny {
   public final WErXqkMygdJtLqnCta geckolibRenderer = WErXqkMygdJtLqnCta.getInstance();
   public final iyt1gcSJuijc stack = new iyt1gcSJuijc();
   public static ktgg5yd8qombKny instance;

   public boolean HbLLETFRAdb(Sw4DPrJGq22pEVn4y var1) {
      if (var1 == null) {
         return false;
      }

      String var2 = var1.getName() != null ? var1.getName().toLowerCase() : "";
      return var2.contains("backpack")
         || var2.contains("рюкзак")
         || var2.contains("bag")
         || var2.contains("пак");
   }

   public static ktgg5yd8qombKny getInstance() {
      if (instance == null) {
         instance = new ktgg5yd8qombKny();
      }

      return instance;
   }

   public float B81pMrlsG(Sw4DPrJGq22pEVn4y var1, AbstractClientPlayerEntity var2, PlayerEntityModel var3) {
      float var4 = 0.0F;
      JxCyruNnVHR var5 = var1.getPosition();
      if (var3 == null) {
         return var4;
      }

      switch (var5) {
         case HEAD:
            this.aEJoZoWgKwU(var3.head);
            var4 = this.qvy3ewTZ(var1, false);
            break;
         case ABOVE_HEAD:
            this.aEJoZoWgKwU(var3.head);
            var4 = this.qvy3ewTZ(var1, true);
            break;
         case BODY:
            this.aEJoZoWgKwU(var3.body);
            var4 = -0.3F;
            if (this.HbLLETFRAdb(var1)) {
               this.stack.translate(0.0F, 0.0F, 0.14F);
            }
            break;
         case RIGHT_ARM:
            this.aEJoZoWgKwU(var3.rightArm);
            var4 = -0.25F;
            break;
         case LEFT_ARM:
            this.aEJoZoWgKwU(var3.leftArm);
            var4 = -0.25F;
            break;
         case RIGHT_LEG:
            this.aEJoZoWgKwU(var3.rightLeg);
            var4 = -0.35F;
            break;
         case LEFT_LEG:
            this.aEJoZoWgKwU(var3.leftLeg);
            var4 = -0.35F;
         case FREE:
      }

      return var4;
   }

   public void ylKdvXRWH2g(Sw4DPrJGq22pEVn4y var1) {
      float var2 = 0.0F;
      float var3 = 0.35F;
      float var4 = 0.0F;
      float var5 = 0.7F;
      zorle4kmxtuYkO var6 = this.geckolibRenderer.getModel(var1);
      if (var6 != null && var6.maxBoundY >= var6.minBoundY) {
         var2 = (var6.minBoundX + var6.maxBoundX) * 0.03125F;
         var3 = (var6.minBoundY + var6.maxBoundY) * 0.03125F;
         var4 = (var6.minBoundZ + var6.maxBoundZ) * 0.03125F;
         float var7 = Math.max(0.08F, (var6.maxBoundX - var6.minBoundX) / 16.0F);
         float var8 = Math.max(0.08F, (var6.maxBoundY - var6.minBoundY) / 16.0F);
         float var9 = Math.max(0.08F, (var6.maxBoundZ - var6.minBoundZ) / 16.0F);
         var5 = Math.max(var7, Math.max(var8, var9));
      }

      float var10 = Math.max(0.4F, Math.min(2.2F, 0.78F / var5));
      this.stack.translate(0.0F, 0.9F, 0.0F);
      this.stack.rotateZDegrees(180.0F);
      this.stack.scale(var10, var10, var10);
      this.stack.translate(-var2, -var3, -var4);
   }

   public void renderCosmetic(Sw4DPrJGq22pEVn4y var1, AbstractClientPlayerEntity var2, MatrixStack var3, VertexConsumerProvider var4, int var5, PlayerEntityModel var6, float var7) {
      this.renderCosmetic(var1, var2, var3, var4, var5, var6, var7, mrvEVcoJhv.isPreviewSolo(), null);
   }

   public void renderCosmetic(
      Sw4DPrJGq22pEVn4y var1, AbstractClientPlayerEntity var2, MatrixStack var3, VertexConsumerProvider var4, int var5, PlayerEntityModel var6, float var7, boolean var8, PlayerEntityRenderState var9
   ) {
      if (var1 != null && var1.getTextureId() != null && var1.isWearable()) {
         if (var1.isCape()) {
            this.stack.update(var3);
            HfWOkmDwdnwSDo1.render(var1, this.stack.get(), var4, var5, var6, var9);
         } else {
            this.stack.update(var3);
            this.stack.push();
            if (var8) {
               this.ylKdvXRWH2g(var1);
            } else {
               JxCyruNnVHR var10 = var1.getPosition();
               float var11 = this.B81pMrlsG(var1, var2, var6);
               float var12 = var10 != JxCyruNnVHR.HEAD && var10 != JxCyruNnVHR.ABOVE_HEAD ? var1.getY() + var1.getAdjustY() : var1.getAdjustY();
               this.stack.rotateZDegrees(180.0F);
               this.stack.translate(var1.getX() + var1.getAdjustX(), var12 + var11, var1.getZ());
               this.stack.rotateYDegrees(var1.getYaw());
               this.stack.rotateXDegrees(var1.getPitch());
               this.stack.rotateZDegrees(var1.getRoll());
               float var13 = var1.getScale();
               if (var13 > 0.0F && var13 != 1.0F) {
                  this.stack.scale(var13, var13, var13);
               }
            }

            this.geckolibRenderer.renderCosmetic(var1, this.stack.get(), var4, var5);
            this.stack.pop();
         }
      }
   }

   public void aEJoZoWgKwU(ModelPart var1) {
      if (var1 != null) {
         var1.applyTransform(this.stack.get());
      }
   }

   public float iV2s1j(Sw4DPrJGq22pEVn4y var1, boolean var2) {
      if (var2) {
         return 0.75F;
      }

      String var3 = var1.getName() != null ? var1.getName().toLowerCase() : "";

      return switch (var3) {
         case "bro9i_hat mask", "pulse_bear hat" -> 0.25F;
         case "pulse_dark hat" -> 0.125F;
         case "pulse_leaf hat" -> 0.375F;
         case "pulse_nimb" -> 0.6875F;
         default -> 0.375F;
      };
   }

   public float FL1YEg4T(float var1) {
      return var1;
   }

   public void renderCosmetic(Sw4DPrJGq22pEVn4y var1, AbstractClientPlayerEntity var2, MatrixStack var3, VertexConsumerProvider var4, int var5, PlayerEntityModel var6, float var7, boolean var8) {
      this.renderCosmetic(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public float qvy3ewTZ(Sw4DPrJGq22pEVn4y var1, boolean var2) {
      float var3 = this.iV2s1j(var1, var2);
      zorle4kmxtuYkO var4 = this.geckolibRenderer.getModel(var1);
      return var4 != null && !(var4.minBoundY > var4.maxBoundY) ? this.FL1YEg4T(var3) - var4.minBoundY / 16.0F : this.FL1YEg4T(var3);
   }
}
