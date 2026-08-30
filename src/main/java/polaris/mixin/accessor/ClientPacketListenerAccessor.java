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


import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.registry.RegistryKey;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayNetworkHandler.class)
public interface ClientPacketListenerAccessor {
   @Accessor("chunkLoadDistance")
   void cataclysm$setServerChunkRadius(int var1);

   @Accessor("worldKeys")
   void cataclysm$setLevels(Set<RegistryKey<World>> var1);

   @Accessor("simulationDistance")
   int cataclysm$getServerSimulationDistance();

   @Accessor("world")
   void cataclysm$setLevel(ClientWorld var1);

   @Accessor("worldProperties")
   Properties cataclysm$getLevelData();

   @Accessor("worldProperties")
   void cataclysm$setLevelData(Properties var1);

   @Accessor("chunkLoadDistance")
   int cataclysm$getServerChunkRadius();

   @Accessor("simulationDistance")
   void cataclysm$setServerSimulationDistance(int var1);
}
