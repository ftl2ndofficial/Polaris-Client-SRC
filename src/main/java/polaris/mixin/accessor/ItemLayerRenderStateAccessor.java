package polaris.mixin.accessor;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.json.Transformation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ItemRenderState.LayerRenderState.class})
public interface ItemLayerRenderStateAccessor {
    @Accessor(value="glint")
    public ItemRenderState.Glint cataclysm$getFoilType();

    @Accessor(value="transform")
    public Transformation cataclysm$getItemTransform();

    @Accessor(value="useLight")
    public boolean cataclysm$getUsesBlockLight();

    @Accessor(value="specialModelType")
    public SpecialModelRenderer<Object> cataclysm$getSpecialRenderer();

    @Accessor(value="tints")
    public int[] cataclysm$getTintLayers();
}

