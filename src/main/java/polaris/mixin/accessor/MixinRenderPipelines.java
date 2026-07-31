package polaris.mixin.accessor;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={RenderPipelines.class})
public interface MixinRenderPipelines {
    @Accessor(value="RENDERTYPE_LINES_SNIPPET")
    public static RenderPipeline.Snippet cataclysm$getLinesSnippet() {
        throw new AssertionError();
    }
}

