package polaris.mixin;

import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.ESP;
import polaris.api.module.impl.visual.ShaderChams;

@Mixin(value={EntityRenderer.class})
public abstract class EntityRendererMixin<S extends EntityRenderState> {
    @Inject(method={"updateRenderState(Lnet/minecraft/Entity;Lnet/minecraft/EntityRenderState;F)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$hideEspNameTags(Entity entity, S state, float tickDelta, CallbackInfo ci) {
        int chamsColor;
        if (ESP.shouldHideVanillaName(entity)) {
            ((EntityRenderState)state).displayName = null;
        }
        if ((chamsColor = ShaderChams.maskColor(entity)) != 0) {
            ((EntityRenderState)state).outlineColor = chamsColor;
        }
    }

    @Inject(method={"shouldRender(Lnet/minecraft/Entity;Lnet/minecraft/Frustum;DDD)Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$hideEspServerTagEntities(Entity entity, Frustum frustum, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
        if (ESP.shouldSuppressServerTagEntity(entity)) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"getLight(Lnet/minecraft/Entity;F)I"}, at={@At(value="RETURN")}, cancellable=true, require=0)
    private void cataclysm$torchLight(Entity entity, float tickDelta, CallbackInfoReturnable<Integer> cir) {
        if (!Ambience.isTorchLightActive()) {
            return;
        }
        int extra = Ambience.torchLightAt(entity.getX(), entity.getY() + (double)entity.getHeight() * 0.5, entity.getZ());
        if (extra <= 0) {
            return;
        }
        int packed = cir.getReturnValueI();
        if (extra > LightmapTextureManager.getBlockLightCoordinates((int)packed)) {
            cir.setReturnValue((Object)LightmapTextureManager.pack((int)extra, (int)LightmapTextureManager.getSkyLightCoordinates((int)packed)));
        }
    }
}

