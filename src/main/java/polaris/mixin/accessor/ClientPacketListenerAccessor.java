package polaris.mixin.accessor;

import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.registry.RegistryKey;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ClientPlayNetworkHandler.class})
public interface ClientPacketListenerAccessor {
    @Accessor(value="world")
    public void cataclysm$setLevel(ClientWorld var1);

    @Accessor(value="worldProperties")
    public void cataclysm$setLevelData(ClientWorld.Properties var1);

    @Accessor(value="worldProperties")
    public ClientWorld.Properties cataclysm$getLevelData();

    @Accessor(value="chunkLoadDistance")
    public void cataclysm$setServerChunkRadius(int var1);

    @Accessor(value="chunkLoadDistance")
    public int cataclysm$getServerChunkRadius();

    @Accessor(value="simulationDistance")
    public void cataclysm$setServerSimulationDistance(int var1);

    @Accessor(value="simulationDistance")
    public int cataclysm$getServerSimulationDistance();

    @Accessor(value="worldKeys")
    public void cataclysm$setLevels(Set<RegistryKey<World>> var1);
}

