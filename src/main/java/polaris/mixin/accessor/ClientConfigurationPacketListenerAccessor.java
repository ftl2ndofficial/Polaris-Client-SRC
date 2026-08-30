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


import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.client.network.ClientConfigurationNetworkHandler;
import net.minecraft.client.network.ClientRegistries;
import net.minecraft.client.resource.ClientDataPackManager;
import net.minecraft.client.gui.hud.ChatHud.ChatState;
import net.minecraft.registry.DynamicRegistryManager.Immutable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientConfigurationNetworkHandler.class)
public interface ClientConfigurationPacketListenerAccessor {
   @Accessor("registryManager")
   Immutable cataclysm$getReceivedRegistries();

   @Accessor("chatState")
   ChatState cataclysm$getChatState();

   @Accessor("enabledFeatures")
   FeatureSet cataclysm$getEnabledFeatures();

   @Accessor("dataPackManager")
   ClientDataPackManager cataclysm$getKnownPacks();

   @Accessor("clientRegistries")
   ClientRegistries cataclysm$getRegistryDataCollector();
}
