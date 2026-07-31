package polaris.api.module.impl.combat.aura.rotations;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public final class FovSnapAngle
extends RotateConstructor {
    private int snapTicks;

    public FovSnapAngle() {
        super("FOV");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        float speed;
        MinecraftClient mc = MinecraftClient.getInstance();
        AuraModule aura = AuraModule.getInstance();
        if (mc.player == null || aura == null || !(entity instanceof LivingEntity)) {
            return currentAngle;
        }
        LivingEntity living = (LivingEntity)entity;
        float wobbleY = 0.25f * (float)Math.cos((double)System.currentTimeMillis() / 1500.0);
        float wobbleX = 0.2f * (float)Math.cos((double)System.currentTimeMillis() / 700.0);
        float wobbleZ = 0.2f * (float)Math.cos((double)System.currentTimeMillis() / 900.0);
        Vec3d eye = mc.player.getEyePos();
        Vec3d dir = living.getEntityPos().add((double)wobbleZ, MathHelper.clamp((double)(eye.y - living.getY()), (double)0.0, (double)0.8) - (double)wobbleY, (double)wobbleX).subtract(eye).normalize();
        float aimYaw = (float)Math.toDegrees(Math.atan2(-dir.x, dir.z));
        float aimPitch = (float)MathHelper.clamp((double)(-Math.toDegrees(Math.atan2(dir.y, Math.hypot(dir.x, dir.z)))), (double)-90.0, (double)90.0);
        StrikeManager handler = aura.getAttackHandlerRaw();
        boolean inFov = aura.isTargetInsideAuraFov(living);
        boolean canHit = inFov && handler != null && handler.canAttack(aura.getConfig(), 0);
        String snap = aura.getSnapMode() != null ? (String)aura.getSnapMode().getValue() : "Fast";
        float yaw = currentAngle.getYaw();
        float pitch = currentAngle.getPitch();
        if (snap.contains("Smooth")) {
            speed = 24.0f;
            if (canHit) {
                this.snapTicks = 2;
                speed = 130.0f;
            }
            if (this.snapTicks > 0) {
                yaw = aimYaw;
                pitch = aimPitch;
                --this.snapTicks;
            }
        } else if (snap.contains("Random")) {
            speed = MathUtils.getRandom(30.0f, 35.0f);
            if (canHit) {
                this.snapTicks = 2;
            }
            if (this.snapTicks > 0) {
                speed = MathUtils.getRandom(200.0f, 280.0f);
                yaw = aimYaw;
                pitch = aimPitch;
                --this.snapTicks;
            }
            float jy = ThreadLocalRandom.current().nextFloat(-3.0f, 3.0f) + (float)((double)MathUtils.getRandom(4.0f, 5.0f) * Math.cos((double)System.currentTimeMillis() / 150.0)) + (float)((double)MathUtils.getRandom(4.0f, 5.0f) * Math.sin((double)System.currentTimeMillis() / 50.0));
            float jp = ThreadLocalRandom.current().nextFloat(-1.0f, 1.0f) + (float)((double)MathUtils.getRandom(2.0f, 3.0f) * Math.cos((double)System.currentTimeMillis() / 170.0));
            yaw += jy / 4.0f;
            pitch += jp;
        } else {
            speed = MathUtils.getRandom(280.0f, 360.0f);
            if (canHit) {
                yaw = aimYaw;
                pitch = aimPitch;
            }
        }
        Angle desired = new Angle(yaw, pitch);
        Angle delta = MathAngle.calculateDelta(currentAngle, desired);
        return new Angle(currentAngle.getYaw() + MathHelper.clamp((float)delta.getYaw(), (float)(-speed), (float)speed), MathHelper.clamp((float)(currentAngle.getPitch() + MathHelper.clamp((float)delta.getPitch(), (float)(-speed), (float)speed)), (float)-90.0f, (float)90.0f));
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }

    public void reset() {
        this.snapTicks = 0;
    }
}

