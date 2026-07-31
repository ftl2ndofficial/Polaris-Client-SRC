package polaris.mixin;

import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={ClientWorld.class})
public abstract class ClientLevelMixin {
    @Shadow
    @Final
    private ClientWorld.Properties clientWorldProperties;

    @Inject(method={"tickTime()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$tickTime(CallbackInfo ci) {
        Ambience ambience = Ambience.getInstance();
        if (ambience == null || !ambience.isEnabled()) {
            return;
        }
        ClientWorld level = (ClientWorld)this;
        long time = ambience.getInternalTime();
        this.clientWorldProperties.setTimeOfDay(time);
        ambience.syncWeather(level, this.clientWorldProperties);
        ci.cancel();
    }

    @Inject(method={"addParticleClient(Lnet/minecraft/ParticleEffect;DDDDDD)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$addParticle(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ, CallbackInfo ci) {
        if (ClientLevelMixin.cataclysm$shouldCancelHitParticle(parameters)) {
            ci.cancel();
        }
    }

    @Inject(method={"addParticleClient(Lnet/minecraft/ParticleEffect;ZZDDDDDD)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$addParticle(ParticleEffect parameters, boolean force, boolean canSpawnOnMinimal, double x, double y, double z, double velocityX, double velocityY, double velocityZ, CallbackInfo ci) {
        if (ClientLevelMixin.cataclysm$shouldCancelHitParticle(parameters)) {
            ci.cancel();
        }
    }

    private static boolean cataclysm$shouldCancelHitParticle(ParticleEffect parameters) {
        if (parameters == null || !NoRender.isActive("Hit Particles")) {
            return false;
        }
        return parameters.getType() == ParticleTypes.DAMAGE_INDICATOR || parameters.getType() == ParticleTypes.CRIT || parameters.getType() == ParticleTypes.ENCHANTED_HIT || parameters.getType() == ParticleTypes.SWEEP_ATTACK;
    }
}

