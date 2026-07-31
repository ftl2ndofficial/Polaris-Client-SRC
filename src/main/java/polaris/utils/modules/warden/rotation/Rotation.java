package polaris.utils.modules.warden.rotation;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public final class Rotation {
    public float floatValue;
    public float floatValue2;

    public Rotation(Entity entity) {
        this.floatValue = entity.getYaw();
        this.floatValue2 = entity.getPitch();
    }

    public Rotation(float yaw, float pitch) {
        this.floatValue = yaw;
        this.floatValue2 = pitch;
    }

    public float measure(Rotation other) {
        float dy = MathHelper.wrapDegrees((float)(other.floatValue - this.floatValue));
        float dp = other.floatValue2 - this.floatValue2;
        return (float)Math.hypot(Math.abs(dy), Math.abs(dp));
    }

    public double measure2(Rotation other) {
        double dy = MathHelper.wrapDegrees((float)(other.floatValue - this.floatValue));
        double dp = MathHelper.wrapDegrees((float)(other.floatValue2 - this.floatValue2));
        return Math.hypot(dy, dp);
    }
}

