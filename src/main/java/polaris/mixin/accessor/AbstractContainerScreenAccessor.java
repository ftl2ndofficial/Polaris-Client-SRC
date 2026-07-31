package polaris.mixin.accessor;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={HandledScreen.class})
public interface AbstractContainerScreenAccessor {
    @Accessor(value="x")
    public int cataclysm$getLeftPos();

    @Accessor(value="y")
    public int cataclysm$getTopPos();
}

