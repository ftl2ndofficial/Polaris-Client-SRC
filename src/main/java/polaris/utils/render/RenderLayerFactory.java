package polaris.utils.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import polaris.mixin.accessor.MixinRenderType;

public final class RenderLayerFactory {
    private RenderLayerFactory() {
    }

    public static RenderLayer create(String name, int expectedBufferSize, RenderPipeline pipeline) {
        return RenderLayerFactory.create(name, expectedBufferSize, pipeline, null);
    }

    public static RenderLayer create(String name, int expectedBufferSize, RenderPipeline pipeline, @Nullable Identifier texture) {
        RenderSetup.Builder builder = RenderSetup.builder((RenderPipeline)pipeline).expectedBufferSize(expectedBufferSize);
        if (texture != null) {
            builder.texture("Sampler0", texture);
        }
        return MixinRenderType.cataclysm$create(name, builder.build());
    }
}

