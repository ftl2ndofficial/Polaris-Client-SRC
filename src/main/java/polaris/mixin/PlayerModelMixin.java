package polaris.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.emotions.EmotionWheelManager;

@Mixin(value={PlayerEntityModel.class})
public abstract class PlayerModelMixin {
    @Inject(method={"setAngles(Lnet/minecraft/PlayerEntityRenderState;)V"}, at={@At(value="RETURN")})
    private void polaris$emotionsAfterPlayerSetup(PlayerEntityRenderState state, CallbackInfo ci) {
        EmotionWheelManager manager = EmotionWheelManager.getInstance();
        if (manager == null) {
            return;
        }
        BipedEntityModel model = (BipedEntityModel)this;
        manager.applyToModel(state, model.head, model.hat, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg);
    }
}

