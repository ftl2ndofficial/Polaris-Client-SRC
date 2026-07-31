package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;

public final class AiAngle
extends RotateConstructor {
    public AiAngle() {
        super("AI");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !(entity instanceof LivingEntity)) {
            return currentAngle;
        }
        LivingEntity living = (LivingEntity)entity;
        AiRotationTrainer.invoke3(living);
        Angle silent = AiRotationTrainer.getSilentAngle();
        return silent != null ? silent : (currentAngle != null ? currentAngle : targetAngle);
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }

    public void reset() {
        AiRotationTrainer.invoke10();
        AiRotationTrainer.clearSilent();
    }
}

