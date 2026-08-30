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
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.joml.Quaternionf;

@nGBvL
@SRt3sbY
@esYAbDw
@VaQXV
public final class OnscoUjgsmiQgAZv {
   public static final Identifier MARKER_TEXTURE = Identifier.of("cataclysm", "textures/features/targetesp/marker.png");

   public OnscoUjgsmiQgAZv() {
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      VertexConsumer var3 = var1.getBuffer(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(MARKER_TEXTURE));
      Quaternionf var4 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
      var0.push();
      var0.translate(0.0F, var2.target().getHeight() / 2.0F, 0.0F);
      var0.multiply(var4);
      float var5 = (float)(var2.frameTimeMs() % 3600L) / 3600.0F * 360.0F;
      float var6 = 1.0F + MathHelper.sin((float)(var2.frameTimeMs() % 1400L) / 1400.0F * (float) (Math.PI * 2)) * 0.08F;
      var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5));
      var0.scale(0.65F * var6, 0.65F * var6, 1.0F);
      int var7 = ColorUtil.withAlpha(var2.primaryColor(), (int)(255.0F * var2.alpha()));
      int var8 = ColorUtil.withAlpha(var2.secondaryColor(), (int)(255.0F * var2.alpha()));
      int var9 = ColorUtil.withAlpha(var2.primaryColor(), (int)(215.0F * var2.alpha()));
      int var10 = ColorUtil.withAlpha(var2.secondaryColor(), (int)(215.0F * var2.alpha()));
      Entry var11 = var0.peek();
      var3.vertex(var11, -1.0F, -1.0F, 0.0F).texture(0.0F, 0.0F).color(var7);
      var3.vertex(var11, -1.0F, 1.0F, 0.0F).texture(0.0F, 1.0F).color(var8);
      var3.vertex(var11, 1.0F, 1.0F, 0.0F).texture(1.0F, 1.0F).color(var9);
      var3.vertex(var11, 1.0F, -1.0F, 0.0F).texture(1.0F, 0.0F).color(var10);
      var0.pop();
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(MARKER_TEXTURE));
   }
}
