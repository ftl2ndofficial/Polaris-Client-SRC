package polaris.mixin;

import net.minecraft.client.render.ChunkRenderingDataPreparer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import polaris.api.events.impl.ChunkOcclusionEvent;
import polaris.manager.Manager;

@Mixin(value={ChunkRenderingDataPreparer.class})
public abstract class SectionOcclusionGraphMixin {
    @ModifyVariable(method={"updateSectionOcclusionGraph(ZLnet/minecraft/Camera;Lnet/minecraft/Frustum;Ljava/util/List;Lit/unimi/dsi/fastutil/longs/LongOpenHashSet;)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private boolean cataclysm$disableAdvancedCulling(boolean advancedCulling) {
        ChunkOcclusionEvent event = Manager.postEvent(new ChunkOcclusionEvent());
        return event.isCancelled() ? false : advancedCulling;
    }
}

