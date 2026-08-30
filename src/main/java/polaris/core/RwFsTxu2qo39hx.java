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

@esYAbDw
@VaQXV
@SRt3sbY
public final class RwFsTxu2qo39hx {
   public static final Identifier RHOMB_TEXTURE = Identifier.of("cataclysm", "textures/world/cube.png");

   public RwFsTxu2qo39hx() {
   }

   public static void render(MatrixStack var0, Immediate var1, RHIT19a1xBYS var2) {
      VertexConsumer var3 = var1.getBuffer(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(RHOMB_TEXTURE));
      Quaternionf var4 = MinecraftClient.getInstance().gameRenderer.getCamera().getRotation();
      var0.push();
      var0.translate(0.0F, var2.target().getHeight() / 2.0F, 0.0F);
      var0.multiply(var4);
      float var5 = (float)(var2.frameTimeMs() % 6283L) / 1000.0F;
      var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(MathHelper.sin(var5) * 360.0F));
      var0.scale(0.35F, 0.35F, 1.0F);
      int var6 = ColorUtil.withAlpha(var2.primaryColor(), (int)(255.0F * var2.alpha()));
      int var7 = ColorUtil.withAlpha(var2.secondaryColor(), (int)(255.0F * var2.alpha()));
      Entry var8 = var0.peek();
      var3.vertex(var8, -1.0F, -1.0F, 0.0F).texture(0.0F, 0.0F).color(var7);
      var3.vertex(var8, -1.0F, 1.0F, 0.0F).texture(0.0F, 1.0F).color(var6);
      var3.vertex(var8, 1.0F, 1.0F, 0.0F).texture(1.0F, 1.0F).color(var7);
      var3.vertex(var8, 1.0F, -1.0F, 0.0F).texture(1.0F, 0.0F).color(var6);
      var0.pop();
   }

   public static void endBatch(Immediate var0) {
      var0.draw(sSCEwTHGySxCdEGPB.ROMB_ESP.apply(RHOMB_TEXTURE));
   }
}
