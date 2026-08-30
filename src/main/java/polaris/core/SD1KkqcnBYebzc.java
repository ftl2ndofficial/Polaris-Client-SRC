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


import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@esYAbDw
@nGBvL
@SRt3sbY
public final class SD1KkqcnBYebzc {
   public SD1KkqcnBYebzc() {
   }

   public static void end(Immediate var0, Identifier var1) {
      var0.draw(RenderLayers.entityTranslucent(var1));
   }

   public static void billboard(MatrixStack var0, Immediate var1, Identifier var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      VertexConsumer var10 = var1.getBuffer(RenderLayers.entityTranslucent(var2));
      Quaternionf var11 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
      var0.push();
      var0.translate(0.0F, var3, 0.0F);
      var0.multiply(var11);
      if (var5 != 0.0F) {
         var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5));
      }

      var0.scale(var4, var4, 1.0F);
      Entry var12 = var0.peek();
      BatchRenderUtil.textured(var10, var12, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F, var6);
      BatchRenderUtil.textured(var10, var12, -1.0F, 1.0F, 0.0F, 0.0F, 1.0F, var7);
      BatchRenderUtil.textured(var10, var12, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F, var8);
      BatchRenderUtil.textured(var10, var12, 1.0F, -1.0F, 0.0F, 1.0F, 0.0F, var9);
      var0.pop();
   }
}
