package polaris.mixin.accessor;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.client.network.ClientConfigurationNetworkHandler;
import net.minecraft.client.network.ClientRegistries;
import net.minecraft.client.resource.ClientDataPackManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientConfigurationNetworkHandler.class})
public interface ClientConfigurationPacketListenerAccessor {
    @Accessor(value="clientRegistries")
    public ClientRegistries cataclysm$getRegistryDataCollector();

    @Accessor(value="registryManager")
    public DynamicRegistryManager.Immutable cataclysm$getReceivedRegistries();

    @Accessor(value="enabledFeatures")
    public FeatureSet cataclysm$getEnabledFeatures();

    @Accessor(value="dataPackManager")
    public ClientDataPackManager cataclysm$getKnownPacks();

    @Accessor(value="chatState")
    public ChatHud.ChatState cataclysm$getChatState();
}

