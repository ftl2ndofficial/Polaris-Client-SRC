package polaris.mixin;

import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={AbstractBlock.AbstractBlockState.class})
public abstract class BlockStateRenderTypeMixin {
    @Inject(method={"getRenderType()Lnet/minecraft/BlockRenderType;"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$getRenderShape(CallbackInfoReturnable<BlockRenderType> cir) {
        NoRender noRender = NoRender.getInstance();
        if (noRender != null && noRender.shouldHidePlants() && noRender.isPlantState((BlockState)this)) {
            cir.setReturnValue((Object)BlockRenderType.INVISIBLE);
        }
    }
}

