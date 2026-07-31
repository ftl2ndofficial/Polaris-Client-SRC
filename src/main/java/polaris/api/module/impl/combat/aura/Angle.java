package polaris.api.module.impl.combat.aura;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.util.MathUtils;

public class Angle {
    public static final Angle DEFAULT = new Angle(0.0f, 0.0f);
    private float yaw;
    private float pitch;

    public Angle(float yaw, float pitch) {
        this.yaw = yaw;
        this.pitch = MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f);
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setYaw(float yaw) {
        this.yaw = yaw;
    }

    public void setPitch(float pitch) {
        this.pitch = MathHelper.clamp((float)pitch, (float)-90.0f, (float)90.0f);
    }

    public Angle adjustSensitivity() {
        double gcd = MathUtils.computeGcd();
        Angle previous = AngleConnection.INSTANCE.getServerAngle();
        return new Angle(this.adjustAxis(this.yaw, previous.getYaw(), gcd, true), MathHelper.clamp((float)this.adjustAxis(this.pitch, previous.getPitch(), gcd, false), (float)-90.0f, (float)90.0f));
    }

    public Angle random(float radius) {
        return new Angle(this.yaw + MathUtils.getRandom(-radius, radius), this.pitch + MathUtils.getRandom(-radius, radius));
    }

    public Angle addYaw(float yaw) {
        return new Angle(this.yaw + yaw, this.pitch);
    }

    public Angle addPitch(float pitch) {
        this.pitch = MathHelper.clamp((float)(this.pitch + pitch), (float)-90.0f, (float)90.0f);
        return this;
    }

    public Angle of(Angle angle) {
        return new Angle(angle.getYaw(), angle.getPitch());
    }

    public Vec3d toVector() {
        float pitchRadians = this.pitch * ((float)Math.PI / 180);
        float yawRadians = -this.yaw * ((float)Math.PI / 180);
        float yawCos = MathHelper.cos((double)yawRadians);
        float yawSin = MathHelper.sin((double)yawRadians);
        float pitchCos = MathHelper.cos((double)pitchRadians);
        float pitchSin = MathHelper.sin((double)pitchRadians);
        return new Vec3d((double)(yawSin * pitchCos), (double)(-pitchSin), (double)(yawCos * pitchCos));
    }

    private float adjustAxis(float axisValue, float previousValue, double gcd, boolean wrap) {
        if (gcd <= 0.0) {
            return wrap ? MathHelper.wrapDegrees((float)axisValue) : axisValue;
        }
        float delta = wrap ? MathHelper.wrapDegrees((float)(axisValue - previousValue)) : axisValue - previousValue;
        return previousValue + (float)Math.round((double)delta / gcd) * (float)gcd;
    }

    public String toString() {
        return "Angle{yaw=" + this.yaw + ", pitch=" + this.pitch + "}";
    }

    public static final class VecRotation {
        private final Angle angle;
        private final Vec3d vec;

        public VecRotation(Angle angle, Vec3d vec) {
            this.angle = angle;
            this.vec = vec;
        }

        public Angle getAngle() {
            return this.angle;
        }

        public Vec3d getVec() {
            return this.vec;
        }
    }
}

