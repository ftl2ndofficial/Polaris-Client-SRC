package polaris.mixin.accessor;

import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.DrawContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={DrawContext.class})
public interface GuiGraphicsExtractorAccessor {
    @Accessor(value="state")
    public GuiRenderState cataclysm$getGuiRenderState();
}

