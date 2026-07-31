package polaris.mixin;

import net.minecraft.world.dimension.DimensionType;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={LightmapTextureManager.class})
public class LightmapRenderStateExtractorMixin {
    @Redirect(method={"update(F)V"}, at=@At(value="INVOKE", target="Ljava/lang/Double;floatValue()F", ordinal=1), require=0)
    private float cataclysm$getBrightness(Double value) {
        float baseValue = value.floatValue();
        Ambience ambience = Ambience.getInstance();
        if (ambience != null && ambience.isEnabled()) {
            float gamma = ambience.getGammaOverride();
            if (gamma >= 0.0f) {
                return gamma;
            }
            float brightness = ambience.getBrightnessValue();
            if (brightness >= 0.0f) {
                return Math.max(baseValue, brightness * 10.0f);
            }
            return Math.max(baseValue * (1.0f + brightness), 0.08f);
        }
        return baseValue;
    }

    @Redirect(method={"update(F)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/DimensionType;comp_656()F"), require=0)
    private float cataclysm$getAmbientLight(DimensionType dimensionType) {
        float baseValue = dimensionType.comp_656();
        Ambience ambience = Ambience.getInstance();
        if (ambience == null) {
            return baseValue;
        }
        float floor = ambience.getAmbientLightFloor();
        return floor >= 0.0f ? Math.max(baseValue, floor) : baseValue;
    }

    @Inject(method={"getDarkness(Lnet/minecraft/LivingEntity;FF)F"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$removeDarkness(CallbackInfoReturnable<Float> cir) {
        if (NoRender.isActive("Darkness")) {
            cir.setReturnValue((Object)Float.valueOf(0.0f));
        }
    }
}

