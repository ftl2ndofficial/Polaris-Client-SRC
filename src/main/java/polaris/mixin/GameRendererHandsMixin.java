package polaris.mixin;

import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.utils.render.hands.HandsFlameRenderer;
import polaris.utils.render.hands.ShaderHandRenderer;

@Mixin(value={GameRenderer.class})
public abstract class GameRendererHandsMixin {
    @Shadow
    @Final
    private RenderDispatcher entityRenderDispatcher;
    @Shadow
    @Final
    private BufferBuilderStorage buffers;

    @Inject(method={"renderHand(FZLorg/joml/Matrix4f;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/HeldItemRenderer;renderItem(FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;Lnet/minecraft/ClientPlayerEntity;I)V")}, require=0)
    private void cataclysm$captureHandsScene(float partialTicks, boolean renderBlockOutline, Matrix4f projectionMatrix, CallbackInfo ci) {
        HandsFlameRenderer.captureBeforeHandRender();
        ShaderHandRenderer.armForHandRender();
    }

    @Inject(method={"renderWorld(Lnet/minecraft/RenderTickCounter;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/InGameOverlayRenderer;renderOverlays(ZFLnet/minecraft/OrderedRenderCommandQueue;)V")}, require=0)
    private void cataclysm$renderHandsFlameBeforeScreenEffects(RenderTickCounter deltaTracker, CallbackInfo ci) {
        boolean flame = HandsFlameRenderer.hasCapturedHands();
        boolean shaderHand = ShaderHandRenderer.isArmed();
        if (!flame && !shaderHand) {
            return;
        }
        this.entityRenderDispatcher.render();
        this.buffers.getEntityVertexConsumers().draw();
        if (shaderHand) {
            ShaderHandRenderer.renderAfterHands();
        } else if (flame) {
            HandsFlameRenderer.renderCapturedHandsFlame();
        }
    }
}

