package polaris.mixin;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import polaris.api.module.impl.visual.Animations;

@Mixin(value={InGameHud.class})
public class GuiTabListMixin {
    @Redirect(method={"renderPlayerList(Lnet/minecraft/DrawContext;Lnet/minecraft/RenderTickCounter;)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/KeyBinding;isPressed()Z"), require=0)
    private boolean cataclysm$keepTabVisible(KeyBinding keyMapping) {
        return Animations.keepTabVisible(keyMapping.isPressed());
    }
}

