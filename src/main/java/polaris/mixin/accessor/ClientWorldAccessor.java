package polaris.mixin.accessor;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.PendingUpdateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ClientWorld.class})
public interface ClientWorldAccessor {
    @Accessor(value="pendingUpdateManager")
    public PendingUpdateManager getPendingUpdateManager();

    @Invoker(value="getPendingUpdateManager")
    public PendingUpdateManager cataclysm$pending();
}

