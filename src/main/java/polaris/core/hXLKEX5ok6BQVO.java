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


import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.RenderSetup.Builder;
import org.jetbrains.annotations.Nullable;
import polaris.mixin.accessor.MixinRenderType;

@esYAbDw
@SRt3sbY
@VaQXV
public final class hXLKEX5ok6BQVO {
   public hXLKEX5ok6BQVO() {
   }

   public static RenderLayer create(String var0, int var1, RenderPipeline var2) {
      return create(var0, var1, var2, null);
   }

   public static RenderLayer create(String var0, int var1, RenderPipeline var2, @Nullable Identifier var3) {
      Builder var4 = RenderSetup.builder(var2).expectedBufferSize(var1);
      if (var3 != null) {
         var4.texture("Sampler0", var3);
      }

      return MixinRenderType.cataclysm$create(var0, var4.build());
   }
}
