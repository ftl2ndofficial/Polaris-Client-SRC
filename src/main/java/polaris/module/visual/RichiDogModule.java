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


import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@esYAbDw
@nGBvL
@SRt3sbY
@Ml5nP
public final class RichiDogModule extends Module {
   public final KkFqGNasYgvVnABdYU brain;
   public static final Identifier TEX_DACHSHUND = Identifier.of("cataclysm", "textures/taksa.png");
   public final KeybindSetting skin;
   public static final Identifier TEX_JACK_RUSSELL = Identifier.of("cataclysm", "textures/djekrussel.png");
   private final eJQBvggV9RlYLtDMK model = new eJQBvggV9RlYLtDMK();

   public RichiDogModule() {
      super("Richi Dog", "A loyal follower dog.", Category.VISUAL);
      this.brain = new KkFqGNasYgvVnABdYU();
      this.skin = this.register(
         new KeybindSetting(
            "Skin",
            "Dog breed.",
            "Jack Russell",
            "Jack Russell",
            "Dachshund"
         )
      );
   }

   @F2Bz9ynN4nZas
   public void UgNWeCfn(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         this.brain.setEntity(mc.player);
         MatrixStack var2 = var1.getStack();
         Immediate var3 = mc.getBufferBuilders().getEntityVertexConsumers();
         Vec3d var4 = mc.gameRenderer.getCamera().getCameraPos();
         Vec3d var5 = this.brain.getPos().subtract(var4);
         Identifier var6 = this.skin.is("Dachshund") ? TEX_DACHSHUND : TEX_JACK_RUSSELL;
         VertexConsumer var7 = var3.getBuffer(RenderLayers.entityCutoutNoCull(var6));
         var2.push();
         var2.translate(var5.x, var5.y, var5.z);
         this.model.setupAnim(mc.player.age + var1.getPartialTicks(), this.brain);
         this.model.render(var2, var7, 15728880, OverlayTexture.DEFAULT_UV, this.brain);
         var2.pop();
         var3.draw(RenderLayers.entityCutoutNoCull(var6));
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null) {
         this.brain.setEntity(var1.player);
         this.brain.onUpdate();
      }
   }

   @Override
   public void onDisable() {
      this.brain.setEntity(null);
   }
}
