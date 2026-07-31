package polaris.mixin;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.Ambience;

@Mixin(value={Biome.class})
public abstract class BiomeWeatherMixin {
    @Inject(method={"hasPrecipitation()Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$hasPrecipitation(CallbackInfoReturnable<Boolean> cir) {
        Biome.Precipitation precipitation;
        Ambience ambience = Ambience.getInstance();
        Biome.Precipitation precipitation2 = precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
        if (precipitation != null) {
            cir.setReturnValue((Object)(precipitation != Biome.Precipitation.NONE ? 1 : 0));
        }
    }

    @Inject(method={"getPrecipitation(Lnet/minecraft/BlockPos;I)Lnet/minecraft/Biome$Precipitation;"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$getPrecipitationAt(BlockPos pos, int seaLevel, CallbackInfoReturnable<Biome.Precipitation> cir) {
        Biome.Precipitation precipitation;
        Ambience ambience = Ambience.getInstance();
        Biome.Precipitation precipitation2 = precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
        if (precipitation != null) {
            cir.setReturnValue((Object)precipitation);
        }
    }

    @Inject(method={"isCold(Lnet/minecraft/BlockPos;I)Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$coldEnoughToSnow(BlockPos pos, int seaLevel, CallbackInfoReturnable<Boolean> cir) {
        Biome.Precipitation precipitation;
        Ambience ambience = Ambience.getInstance();
        Biome.Precipitation precipitation2 = precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
        if (precipitation == Biome.Precipitation.SNOW) {
            cir.setReturnValue((Object)true);
        } else if (precipitation == Biome.Precipitation.RAIN || precipitation == Biome.Precipitation.NONE) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"doesNotSnow(Lnet/minecraft/BlockPos;I)Z"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$warmEnoughToRain(BlockPos pos, int seaLevel, CallbackInfoReturnable<Boolean> cir) {
        Biome.Precipitation precipitation;
        Ambience ambience = Ambience.getInstance();
        Biome.Precipitation precipitation2 = precipitation = ambience != null ? ambience.getForcedPrecipitation() : null;
        if (precipitation == Biome.Precipitation.SNOW) {
            cir.setReturnValue((Object)false);
        } else if (precipitation == Biome.Precipitation.RAIN) {
            cir.setReturnValue((Object)true);
        }
    }
}

