package polaris.api.module.impl.combat.aura.impl;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;

public class LinearConstructor
extends RotateConstructor {
    public static final LinearConstructor INSTANCE = new LinearConstructor();

    public LinearConstructor() {
        super("Linear");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        float pitchDelta;
        Angle angleDelta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawDelta = angleDelta.getYaw();
        float rotationDifference = (float)Math.hypot(yawDelta, pitchDelta = angleDelta.getPitch());
        if (rotationDifference < 1.0E-4f) {
            rotationDifference = 1.0E-4f;
        }
        float straightLineYaw = Math.abs(yawDelta / rotationDifference) * 360.0f;
        float straightLinePitch = Math.abs(pitchDelta / rotationDifference) * 360.0f;
        return new Angle(currentAngle.getYaw() + Math.min(Math.max(yawDelta, -straightLineYaw), straightLineYaw), currentAngle.getPitch() + Math.min(Math.max(pitchDelta, -straightLinePitch), straightLinePitch));
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }
}

