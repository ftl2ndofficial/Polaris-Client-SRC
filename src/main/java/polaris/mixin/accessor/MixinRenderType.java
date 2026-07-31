package polaris.mixin.accessor;

import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={RenderLayer.class})
public interface MixinRenderType {
    @Invoker(value="of")
    public static RenderLayer cataclysm$create(String name, RenderSetup setup) {
        throw new AssertionError();
    }
}

