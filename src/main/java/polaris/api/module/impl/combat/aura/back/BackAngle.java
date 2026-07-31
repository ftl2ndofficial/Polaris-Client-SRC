package polaris.api.module.impl.combat.aura.back;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;

public class BackAngle
extends RotateConstructor {
    private final float speed;

    public BackAngle(float speed) {
        super("UseBack");
        this.speed = MathHelper.clamp((float)speed, (float)0.05f, (float)1.0f);
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        Angle delta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawStep = delta.getYaw() * this.speed;
        float pitchStep = delta.getPitch() * this.speed;
        if (Math.abs(yawStep) < 0.01f) {
            yawStep = delta.getYaw();
        }
        if (Math.abs(pitchStep) < 0.01f) {
            pitchStep = delta.getPitch();
        }
        return new Angle(currentAngle.getYaw() + yawStep, currentAngle.getPitch() + pitchStep);
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }
}

