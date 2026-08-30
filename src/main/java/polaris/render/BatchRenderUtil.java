package polaris.render;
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


import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.util.math.MatrixStack.Entry;

@VaQXV
@Ml5nP
public final class BatchRenderUtil {
   public static final int FULL_BRIGHT = 15728880;

   public BatchRenderUtil() {
   }

   public static void textured(VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var0.vertex(var1, var2, var3, var4)
         .texture(var5, var6)
         .color(var7)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(15728880)
         .normal(var1, 0.0F, 0.0F, 1.0F);
   }
}
