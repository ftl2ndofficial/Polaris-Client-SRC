package polaris.module.player;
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
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import polaris.mixin.accessor.MultiPlayerGameModeAccessor;

@VaQXV
@Ml5nP
@SRt3sbY
@nGBvL
public final class FastBreakModule extends Module {
   private final StringSetting multiplier = this.register(
      new StringSetting(
         "Multiplier", "Block breaking speed multiplier.", 1.5, 1.0, 3.0, 0.05
      )
   );

   public FastBreakModule() {
      super("Fast Break", "Speeds up block breaking.", Category.PLAYER);
   }

   @F2Bz9ynN4nZas
   public void sCmR8bp7N5Au(IEeCQHFZBBqEwyC var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.interactionManager != null && var2.player != null && var2.world != null) {
         float var3 = this.multiplier.getFloat();
         if (!(var3 <= 1.0F)) {
            BlockPos var4 = var1.blockPos();
            BlockState var5 = var2.world.getBlockState(var4);
            if (!var5.isAir()) {
               MultiPlayerGameModeAccessor var6 = (MultiPlayerGameModeAccessor)var2.interactionManager;
               var6.cataclysm$setDestroyDelay(0);
               float var7 = var5.calcBlockBreakingDelta(var2.player, var2.player.getEntityWorld(), var4);
               float var8 = var7 * (var3 - 1.0F);
               float var9 = var6.cataclysm$getDestroyProgress() + var8;
               var6.cataclysm$setDestroyProgress(Math.min(1.0F, var9));
            }
         }
      }
   }
}
