package polaris.api.module.impl.player;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.BlockBreakingEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.NumberSetting;
import polaris.mixin.accessor.MultiPlayerGameModeAccessor;

public final class FastBreak
extends Module {
    private final NumberSetting multiplier = this.register(new NumberSetting("Multiplier", "Block breaking speed multiplier.", 1.5, 1.0, 3.0, 0.05));

    public FastBreak() {
        super("Fast Break", "Speeds up block breaking.", ModuleCategory.PLAYER);
    }

    @SubscribeEvent
    private void onBlockBreaking(BlockBreakingEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.interactionManager == null || client.player == null || client.world == null) {
            return;
        }
        float multiplierValue = this.multiplier.getFloat();
        if (multiplierValue <= 1.0f) {
            return;
        }
        BlockPos blockPos = event.blockPos();
        BlockState state = client.world.getBlockState(blockPos);
        if (state.isAir()) {
            return;
        }
        MultiPlayerGameModeAccessor controller = (MultiPlayerGameModeAccessor)client.interactionManager;
        controller.cataclysm$setDestroyDelay(0);
        float delta = state.calcBlockBreakingDelta((PlayerEntity)client.player, (BlockView)client.player.getEntityWorld(), blockPos);
        float extraProgress = delta * (multiplierValue - 1.0f);
        float breakingProgress = controller.cataclysm$getDestroyProgress() + extraProgress;
        controller.cataclysm$setDestroyProgress(Math.min(1.0f, breakingProgress));
    }
}

