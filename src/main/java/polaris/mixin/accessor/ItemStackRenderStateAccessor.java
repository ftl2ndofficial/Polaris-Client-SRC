package polaris.mixin.accessor;

import net.minecraft.client.render.item.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ItemRenderState.class})
public interface ItemStackRenderStateAccessor {
    @Accessor(value="layerCount")
    public int cataclysm$getActiveLayerCount();

    @Accessor(value="layers")
    public ItemRenderState.LayerRenderState[] cataclysm$getLayers();
}

