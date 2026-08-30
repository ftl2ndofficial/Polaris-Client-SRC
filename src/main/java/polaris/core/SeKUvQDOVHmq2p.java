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


import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@esYAbDw
public final class SeKUvQDOVHmq2p {
   public static final Identifier GHOST_TEXTURE = Identifier.of("cataclysm", "textures/particles/ghost-glow.png");

   public SeKUvQDOVHmq2p() {
   }

   public static void Me8cSIhqAr(MatrixStack var0, VertexConsumer var1, RHIT19a1xBYS var2, ZSTMHYPKXA9TD var3) {
      double var4 = 0.8F;
      double var6 = 20.0;
      float var8 = 1.0F;
      byte var9 = 1;
      int var10 = Math.max(4, Math.round(10.0F * var2.alpha()));

      for (int var11 = 0; var11 < var10; var11++) {
         var0.push();
         double var12 = 0.2 * (var2.frameTimeMs() * 0.55 - var11 * var6) / 40.0;
         double var14 = Math.sin(var12) * var4;
         double var16 = Math.cos(var12) * var4;
         Vec3d var18 = var3.make(var14, var16);
         var0.translate(var18.x, var18.y, var18.z);
         var0.multiply(MinecraftClient.getInstance().gameRenderer.getCamera().getRotation());
         float var19 = (float)var2.frameTimeMs() * 0.1F - var11 * 10.0F;
         var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var19));
         var0.translate(var8 / 2.0F, var8 / 2.0F, 0.0F);
         int var20 = (int)((255 - var11 * var9) * var2.alpha());
         int var21 = ColorUtil.withAlpha(var2.primaryColor(), var20);
         int var22 = ColorUtil.withAlpha(var2.secondaryColor(), var20);
         Entry var23 = var0.peek();
         var1.vertex(var23, 0.0F, -var8, 0.0F).texture(0.0F, 0.0F).color(var22);
         var1.vertex(var23, -var8, -var8, 0.0F).texture(0.0F, 1.0F).color(var22);
         var1.vertex(var23, -var8, 0.0F, 0.0F).texture(1.0F, 1.0F).color(var21);
         var1.vertex(var23, 0.0F, 0.0F, 0.0F).texture(1.0F, 0.0F).color(var21);
         var0.pop();
      }
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.GHOSTS_ESP.apply(GHOST_TEXTURE));
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      VertexConsumer var3 = var1.getBuffer(sSCEwTHGySxCdEGPB.GHOSTS_ESP.apply(GHOST_TEXTURE));
      var0.push();
      var0.translate(0.0F, var2.target().getHeight() * 0.6F, 0.0F);
      Me8cSIhqAr(var0, var3, var2, ZSTMHYPKXA9TD.FIRST);
      Me8cSIhqAr(var0, var3, var2, ZSTMHYPKXA9TD.SECOND);
      Me8cSIhqAr(var0, var3, var2, ZSTMHYPKXA9TD.THIRD);
      var0.pop();
   }
}
