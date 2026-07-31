package polaris.api.module.impl.combat.aura.rotations;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;

public final class LegitAngle
extends RotateConstructor {
    private long lastFrameNs;
    private Angle lastOut = new Angle(0.0f, 0.0f);

    public LegitAngle() {
        super("Legit");
    }

    @Override
    public Angle limitAngleChange(Angle currentAngle, Angle targetAngle, Vec3d vec3d, Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.player != null) {
            return new Angle(mc.player.getYaw(), mc.player.getPitch());
        }
        return currentAngle != null ? currentAngle : new Angle(0.0f, 0.0f);
    }

    public Angle stepFrame(Entity entity) {
        MinecraftClient mc = MinecraftClient.getInstance();
        AuraModule aura = AuraModule.getInstance();
        if (mc == null || mc.player == null || aura == null || !(entity instanceof LivingEntity)) {
            float y = mc != null && mc.player != null ? mc.player.getYaw() : 0.0f;
            float p = mc != null && mc.player != null ? mc.player.getPitch() : 0.0f;
            this.lastOut = new Angle(y, p);
            return this.lastOut;
        }
        LivingEntity living = (LivingEntity)entity;
        Vec3d dir = living.getEntityPos().add(0.0, MathHelper.clamp((double)(mc.player.getEyeY() - living.getY()), (double)0.0, (double)1.0), 0.0).subtract(mc.player.getEyePos());
        if (dir.lengthSquared() < 1.0E-8) {
            this.lastOut = new Angle(mc.player.getYaw(), mc.player.getPitch());
            return this.lastOut;
        }
        dir = dir.normalize();
        float aimYaw = (float)Math.toDegrees(Math.atan2(-dir.x, dir.z));
        float currentYaw = mc.player.getYaw();
        float yawDelta = MathHelper.wrapDegrees((float)(aimYaw - currentYaw));
        float speed = 0.08f;
        if (aura.getLegitSpeed() != null) {
            speed = MathHelper.clamp((float)aura.getLegitSpeed().getFloat(), (float)0.02f, (float)0.4f);
        }
        float frameScale = MathHelper.clamp((float)this.frameDelta(), (float)0.25f, (float)4.0f);
        float factor = 1.0f - (float)Math.pow(1.0f - speed, frameScale);
        float newYaw = currentYaw + yawDelta * factor;
        this.lastOut = new Angle(newYaw, mc.player.getPitch());
        return this.lastOut;
    }

    public Angle getLast() {
        return this.lastOut;
    }

    private float frameDelta() {
        long now = System.nanoTime();
        if (this.lastFrameNs == 0L) {
            this.lastFrameNs = now;
            return 1.0f;
        }
        float scale = (float)(now - this.lastFrameNs) / 1.6666667E7f;
        this.lastFrameNs = now;
        return scale;
    }

    @Override
    public Vec3d randomValue() {
        return Vec3d.ZERO;
    }

    public void reset() {
        this.lastFrameNs = 0L;
        this.lastOut = new Angle(0.0f, 0.0f);
    }
}

