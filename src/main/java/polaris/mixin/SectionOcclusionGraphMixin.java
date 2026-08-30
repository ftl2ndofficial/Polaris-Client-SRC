package polaris.mixin;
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


import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.UKwimUNRqQHdyw;
import net.minecraft.client.render.ChunkRenderingDataPreparer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChunkRenderingDataPreparer.class)
public abstract class SectionOcclusionGraphMixin {
   @ModifyVariable(
      method = "updateSectionOcclusionGraph(ZLnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;Ljava/util/List;Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private boolean cataclysm$disableAdvancedCulling(boolean advancedCulling) {
      UKwimUNRqQHdyw event = SEM94wVxyfftRmvERT.postEvent(new UKwimUNRqQHdyw());
      return event.isCancelled() ? false : advancedCulling;
   }
}
