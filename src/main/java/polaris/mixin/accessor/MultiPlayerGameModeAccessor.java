package polaris.mixin.accessor;

import net.minecraft.util.math.BlockPos;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ClientPlayerInteractionManager.class})
public interface MultiPlayerGameModeAccessor {
    @Accessor(value="breakingBlock")
    public void cataclysm$setDestroying(boolean var1);

    @Accessor(value="breakingBlock")
    public boolean cataclysm$isDestroying();

    @Accessor(value="currentBreakingPos")
    public BlockPos cataclysm$getDestroyBlockPos();

    @Invoker(value="syncSelectedSlot")
    public void cataclysm$ensureHasSentCarriedItem();

    @Accessor(value="blockBreakingCooldown")
    public void cataclysm$setDestroyDelay(int var1);

    @Accessor(value="currentBreakingProgress")
    public float cataclysm$getDestroyProgress();

    @Accessor(value="currentBreakingProgress")
    public void cataclysm$setDestroyProgress(float var1);
}

