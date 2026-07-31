package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.target.RaycastAngle;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public final class SpookyFinalAngle
extends RotateConstructor {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private float animatedYawStep;
    private float animatedPitchStep;
    private float animProgress = 1.0f;
    private float startYaw;
    private float startPitch;
    private float lastTargetYaw;
    private float lastTargetPitch;

    public SpookyFinalAngle() {
        super("SpookyFinalAngle");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        StrikeManager attackHandler;
        AuraModule aura = AuraModule.getInstance();
        Angle angleDelta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawDelta = angleDelta.getYaw();
        float pitchDelta = angleDelta.getPitch();
        float rotationDifference = (float)Math.hypot(Math.abs(yawDelta), Math.abs(pitchDelta));
        if (rotationDifference < 1.0E-4f) {
            rotationDifference = 1.0E-4f;
        }
        float on1 = MathUtils.getRandom(25.0f, 360.0f);
        float on2 = MathUtils.getRandom(4.0f, 10.0f);
        float yawJit = (float)(5.0 * Math.cos((double)System.currentTimeMillis() / 70.0));
        float pitchJit = (float)(4.0 * Math.sin((double)System.currentTimeMillis() / 70.0));
        boolean rayHit = entity != null && RaycastAngle.rayTrace(16.0, entity.getBoundingBox());
        boolean attackWindow = false;
        if (aura != null && (attackHandler = aura.getAttackHandler()) != null && attackHandler.getAttackTimer() != null) {
            boolean bl = attackWindow = !attackHandler.getAttackTimer().finished(MathUtils.getRandom(50.0f, 100.0f));
        }
        if (rayHit || attackWindow) {
            on1 = 0.0f;
            on2 = 0.0f;
            yawJit = 0.0f;
            pitchJit = 0.0f;
        }
        float straightLineYaw = Math.abs(yawDelta / rotationDifference) * on1;
        float straightLinePitch = Math.abs(pitchDelta / rotationDifference) * on2;
        float fyaw = currentAngle.getYaw() + Math.clamp(yawDelta, -straightLineYaw, straightLineYaw);
        float fpitch = MathHelper.clamp((float)(currentAngle.getPitch() + Math.clamp(pitchDelta, -straightLinePitch, straightLinePitch)), (float)-89.0f, (float)89.0f);
        return this.animate(currentAngle, fyaw + yawJit, fpitch + pitchJit, MathUtils.getRandom(0.1f, 0.4f));
    }

    private Angle animate(Angle from, float targetYaw, float targetPitch, float speed) {
        float targetChangedYaw = Math.abs(MathHelper.wrapDegrees((float)(targetYaw - this.lastTargetYaw)));
        float targetChangedPitch = Math.abs(targetPitch - this.lastTargetPitch);
        if (this.animProgress >= 1.0f || targetChangedYaw > 6.0f || targetChangedPitch > 6.0f) {
            this.startYaw = from.getYaw();
            this.startPitch = from.getPitch();
            this.lastTargetYaw = targetYaw;
            this.lastTargetPitch = targetPitch;
            this.animProgress = 0.0f;
        }
        this.animProgress = MathHelper.clamp((float)(this.animProgress + speed), (float)0.0f, (float)1.0f);
        float eased = this.easeOutBack(this.animProgress);
        float yawDelta = MathHelper.wrapDegrees((float)(this.lastTargetYaw - this.startYaw));
        float pitchDelta = this.lastTargetPitch - this.startPitch;
        float yaw = this.startYaw + yawDelta * eased;
        float pitch = MathHelper.clamp((float)(this.startPitch + pitchDelta * eased), (float)-89.0f, (float)89.0f);
        return new Angle(yaw, pitch);
    }

    private float easeOutBack(float x) {
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        return 1.0f + c3 * (float)Math.pow(x - 1.0f, 3.0) + c1 * (float)Math.pow(x - 1.0f, 2.0);
    }

    @Override
    public Vec3d randomValue() {
        return new Vec3d((double)0.2f, 0.0, 5.0);
    }
}

