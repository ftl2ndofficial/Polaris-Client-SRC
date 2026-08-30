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


import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@esYAbDw
@Ml5nP
@nGBvL
public final class HyYFAnXbRzig {
   public static final Identifier SKULL_TEXTURE = Identifier.of("cataclysm", "textures/features/targetesp/skull.png");

   public HyYFAnXbRzig() {
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      VertexConsumer var3 = var1.getBuffer(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(SKULL_TEXTURE));
      Quaternionf var4 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
      float var5 = wyIFiDuO4oree.easeOutCubic(var2.chainImpactProgress());
      float var6 = 0.48F * (1.0F - 0.14F * var5);
      float var7 = var2.target().getHeight() * 0.5F;
      float var8 = Math.min(1.0F, var2.alpha() * 1.85F);
      int var9 = ColorUtil.withAlpha(var2.primaryColor(), (int)(255.0F * var8));
      int var10 = ColorUtil.withAlpha(var2.secondaryColor(), (int)(255.0F * var8));
      int var11 = ColorUtil.withAlpha(var2.primaryColor(), (int)(250.0F * var8));
      int var12 = ColorUtil.withAlpha(var2.secondaryColor(), (int)(250.0F * var8));
      var0.push();
      var0.translate(0.0F, var7, 0.0F);
      var0.multiply(var4);
      var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180.0F));
      var0.scale(var6, var6, 1.0F);
      Entry var13 = var0.peek();
      var3.vertex(var13, -0.8F, -0.8F, 0.0F).texture(0.0F, 0.0F).color(var9);
      var3.vertex(var13, -0.8F, 0.8F, 0.0F).texture(0.0F, 1.0F).color(var10);
      var3.vertex(var13, 0.8F, 0.8F, 0.0F).texture(1.0F, 1.0F).color(var11);
      var3.vertex(var13, 0.8F, -0.8F, 0.0F).texture(1.0F, 0.0F).color(var12);
      var0.pop();
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(SKULL_TEXTURE));
   }
}
