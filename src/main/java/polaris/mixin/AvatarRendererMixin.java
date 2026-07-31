package polaris.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.ESP;

@Mixin(value={PlayerEntityRenderer.class})
public abstract class AvatarRendererMixin {
    @Inject(method={"updateRenderState(Lnet/minecraft/PlayerLikeEntity;Lnet/minecraft/PlayerEntityRenderState;F)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$hideEspAvatarLabels(PlayerLikeEntity entity, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (ESP.shouldHideVanillaName((Entity)entity)) {
            ESP.captureServerHealth((Entity)entity, state.playerName);
            state.displayName = null;
            state.playerName = null;
        }
    }
}

