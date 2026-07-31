package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public final class FtNewAngle
extends RotateConstructor {
    private long idleSinceMs = -1L;

    public FtNewAngle() {
        super("FT-New");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        AuraModule aura = AuraModule.getInstance();
        StrikeManager handler = aura != null ? aura.getAttackHandlerRaw() : null;
        boolean canHit = entity != null && handler != null && handler.canAttack(aura.getConfig(), 2);
        Angle delta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawDelta = delta.getYaw();
        float pitchDelta = delta.getPitch();
        float hypot = Math.max((float)Math.hypot(Math.abs(yawDelta), Math.abs(pitchDelta)), 1.0E-4f);
        if (canHit) {
            this.idleSinceMs = -1L;
            float yawCap = Math.abs(yawDelta / hypot) * 130.0f;
            float pitchCap = Math.abs(pitchDelta / hypot) * 130.0f;
            float yaw = FtNewAngle.lerp(0.85f, currentAngle.getYaw(), currentAngle.getYaw() + MathHelper.clamp((float)yawDelta, (float)(-yawCap), (float)yawCap));
            float pitch = FtNewAngle.lerp(0.85f, currentAngle.getPitch(), currentAngle.getPitch() + MathHelper.clamp((float)pitchDelta, (float)(-pitchCap), (float)pitchCap));
            return new Angle(yaw, MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f));
        }
        if (this.idleSinceMs < 0L) {
            this.idleSinceMs = System.currentTimeMillis();
        }
        float fade = 1.0f - MathHelper.clamp((float)((float)(System.currentTimeMillis() - this.idleSinceMs) / 1000.0f), (float)0.0f, (float)1.0f);
        float noiseYaw = (float)((double)MathUtils.getRandom(4.0f, 15.0f) * Math.sin((double)System.currentTimeMillis() / 95.0)) * fade;
        float noisePitch = (float)((double)MathUtils.getRandom(6.0f, 7.0f) * Math.cos((double)System.currentTimeMillis() / 45.0)) * fade;
        boolean recentHit = handler != null && !handler.getAttackTimer().finished(535.0);
        float yawCap = Math.abs(yawDelta / hypot) * (recentHit ? 45.0f : 0.0f);
        float pitchCap = Math.abs(pitchDelta / hypot) * (recentHit ? 45.0f : 0.0f);
        float yaw = FtNewAngle.lerp(0.85f, currentAngle.getYaw(), currentAngle.getYaw() + MathHelper.clamp((float)yawDelta, (float)(-yawCap), (float)yawCap) + noiseYaw);
        float pitch = FtNewAngle.lerp(0.85f, currentAngle.getPitch(), currentAngle.getPitch() + MathHelper.clamp((float)pitchDelta, (float)(-pitchCap), (float)pitchCap) + noisePitch);
        return new Angle(yaw, MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f));
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }

    private static float lerp(float t, float from, float to) {
        return from + (to - from) * t;
    }

    public void reset() {
        this.idleSinceMs = -1L;
    }
}

