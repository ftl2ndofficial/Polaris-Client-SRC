package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.attack.StrikerConstructor;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.target.RaycastAngle;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public class MatrixAngle
extends RotateConstructor {
    public MatrixAngle() {
        super("Matrix");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        float jitterY;
        AuraModule aura = AuraModule.getInstance();
        if (aura == null) {
            return currentAngle;
        }
        StrikeManager attackHandler = aura.getAttackHandlerRaw();
        if (attackHandler == null) {
            return currentAngle;
        }
        StrikerConstructor.AttackPerpetratorConfigurable config = aura.getConfig();
        Angle angleDelta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawDelta = angleDelta.getYaw();
        float pitchDelta = angleDelta.getPitch();
        float rotationDifference = (float)Math.hypot(Math.abs(yawDelta), Math.abs(pitchDelta));
        if (rotationDifference < 1.0E-4f) {
            rotationDifference = 1.0E-4f;
        }
        boolean shouldAttack = entity != null && attackHandler.canAttack(config, 2);
        boolean shouldAttack2 = entity != null && attackHandler.canAttack(config, 0);
        boolean shouldAttack3 = entity != null && attackHandler.canAttack(config, 5);
        boolean rayTrace = entity != null && RaycastAngle.rayTrace(aura.attackDistance(), config.getBox());
        float straightLineYaw = Math.abs(yawDelta / rotationDifference) * (shouldAttack2 ? 100.0f : MathUtils.getRandom(25.0f, 50.0f));
        float straightLinePitch = Math.abs(pitchDelta / rotationDifference) * (shouldAttack2 ? 100.0f : MathUtils.getRandom(5.0f, 25.0f));
        if (!attackHandler.getAttackTimer().finished(MathUtils.getRandom(0.0f, 300.0f))) {
            straightLinePitch = 0.0f;
            straightLineYaw = 0.0f;
        }
        float f = shouldAttack3 ? (!rayTrace && shouldAttack ? 0.0f : MathUtils.getRandom(3.0f, -3.0f)) : (jitterY = 0.0f);
        float jitterX = shouldAttack3 ? (!rayTrace && shouldAttack ? 0.0f : MathUtils.getRandom(3.0f, -3.0f)) : 0.0f;
        return new Angle(currentAngle.getYaw() + Math.min(Math.max(yawDelta, -straightLineYaw), straightLineYaw) + jitterX, currentAngle.getPitch() + Math.min(Math.max(pitchDelta, -straightLinePitch), straightLinePitch) + jitterY);
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }
}

