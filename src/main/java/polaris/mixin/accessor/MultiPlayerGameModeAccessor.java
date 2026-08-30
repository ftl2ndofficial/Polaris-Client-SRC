package polaris.mixin.accessor;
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


import net.minecraft.util.math.BlockPos;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface MultiPlayerGameModeAccessor {
   @Accessor("breakingBlock")
   void cataclysm$setDestroying(boolean var1);

   @Accessor("breakingBlock")
   boolean cataclysm$isDestroying();

   @Accessor("currentBreakingPos")
   BlockPos cataclysm$getDestroyBlockPos();

   @Invoker("syncSelectedSlot")
   void cataclysm$ensureHasSentCarriedItem();

   @Accessor("blockBreakingCooldown")
   void cataclysm$setDestroyDelay(int var1);

   @Accessor("currentBreakingProgress")
   float cataclysm$getDestroyProgress();

   @Accessor("currentBreakingProgress")
   void cataclysm$setDestroyProgress(float var1);
}
