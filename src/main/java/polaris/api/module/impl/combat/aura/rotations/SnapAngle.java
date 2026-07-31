package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;

public class SnapAngle
extends RotateConstructor {
    public SnapAngle() {
        super("Snap");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        AuraModule aura = AuraModule.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (aura == null || client.player == null) {
            return currentAngle;
        }
        StrikeManager attackHandler = aura.getAttackHandlerRaw();
        if (entity != null && attackHandler != null && attackHandler.canAttack(aura.getConfig(), 1)) {
            return this.step(currentAngle, targetAngle, aura.getSpeedValue().getFloat() * 1.5f);
        }
        Angle playerViewAngle = new Angle(client.player.getYaw(), client.player.getPitch());
        float speed = attackHandler != null && !attackHandler.getAttackTimer().finished((Double)aura.getTimeOnTick().getValue()) ? 0.0f : aura.getSpeedValue().getFloat() / 1.5f;
        return this.step(currentAngle, playerViewAngle, speed);
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }

    private Angle step(Angle currentAngle, Angle targetAngle, float speed) {
        Angle delta = MathAngle.calculateDelta(currentAngle, targetAngle);
        float yawDelta = delta.getYaw();
        float pitchDelta = delta.getPitch();
        float difference = (float)Math.hypot(Math.abs(yawDelta), Math.abs(pitchDelta));
        if (difference < 1.0E-4f) {
            difference = 1.0E-4f;
        }
        float straightLineYaw = Math.abs(yawDelta / difference) * speed;
        float straightLinePitch = Math.abs(pitchDelta / difference) * speed;
        return new Angle(currentAngle.getYaw() + Math.min(Math.max(yawDelta, -straightLineYaw), straightLineYaw), currentAngle.getPitch() + Math.min(Math.max(pitchDelta, -straightLinePitch), straightLinePitch));
    }
}

