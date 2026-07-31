package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.custom.AimPointMode;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public final class CustomAngle
extends RotateConstructor {
    public CustomAngle() {
        super("Custom");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return currentAngle;
        }
        LivingEntity living = (LivingEntity)entity;
        return AimPointMode.aim(living, currentAngle);
    }

    @Override
    public Vec3d randomValue() {
        return new Vec3d((double)MathUtils.getRandom(-0.05f, 0.05f), (double)MathUtils.getRandom(-0.05f, 0.05f), (double)MathUtils.getRandom(-0.05f, 0.05f));
    }

    public void reset() {
        AimPointMode.reset();
    }
}

