package polaris.utils.render.animation.fx;

public final class AnimationFxMath {
    public static final float PI = (float)Math.PI;
    public static final float TAU = (float)Math.PI * 2;

    private AnimationFxMath() {
    }

    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    public static float saturate(float value) {
        return AnimationFxMath.clamp(value, 0.0f, 1.0f);
    }

    public static float sin01(float value) {
        return (float)(0.5 + 0.5 * Math.sin(value));
    }

    public static float cos01(float value) {
        return (float)(0.5 + 0.5 * Math.cos(value));
    }

    public static float smooth(float value) {
        value = AnimationFxMath.saturate(value);
        return value * value * (3.0f - 2.0f * value);
    }

    public static float smoother(float value) {
        value = AnimationFxMath.saturate(value);
        return value * value * value * (value * (value * 6.0f - 15.0f) + 10.0f);
    }

    public static float triangle(float value) {
        value -= (float)Math.floor(value);
        return 1.0f - Math.abs(value * 2.0f - 1.0f);
    }

    public static float cycle(float value) {
        return value - (float)Math.floor(value);
    }

    public static float impulse(float value, float power) {
        value = AnimationFxMath.saturate(value);
        return (float)(Math.pow(value, Math.max(0.01f, power)) * Math.exp(1.0f - value));
    }

    public static float elastic(float value) {
        if ((value = AnimationFxMath.saturate(value)) == 0.0f || value == 1.0f) {
            return value;
        }
        return (float)(Math.pow(2.0, -10.0 * (double)value) * Math.sin(((double)value * 10.0 - 0.75) * 2.094395160675049) + 1.0);
    }

    public static float elasticInOut(float value) {
        if ((value = AnimationFxMath.saturate(value)) == 0.0f || value == 1.0f) {
            return value;
        }
        return value < 0.5f ? (float)(-(Math.pow(2.0, 20.0 * (double)value - 10.0) * Math.sin((20.0 * (double)value - 11.125) * 1.3962634404500325)) / 2.0) : (float)(Math.pow(2.0, -20.0 * (double)value + 10.0) * Math.sin((20.0 * (double)value - 11.125) * 1.3962634404500325) / 2.0 + 1.0);
    }

    public static float backOut(float value) {
        value = AnimationFxMath.saturate(value);
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        return 1.0f + c3 * (float)Math.pow(value - 1.0f, 3.0) + c1 * (float)Math.pow(value - 1.0f, 2.0);
    }

    public static float backInOut(float value) {
        value = AnimationFxMath.saturate(value);
        float c1 = 1.70158f;
        float c2 = c1 * 1.525f;
        return value < 0.5f ? (float)(Math.pow(2.0f * value, 2.0) * (double)((c2 + 1.0f) * 2.0f * value - c2) / 2.0) : (float)((Math.pow(2.0f * value - 2.0f, 2.0) * (double)((c2 + 1.0f) * (value * 2.0f - 2.0f) + c2) + 2.0) / 2.0);
    }

    public static float bounceOut(float value) {
        value = AnimationFxMath.saturate(value);
        float n1 = 7.5625f;
        float d1 = 2.75f;
        if (value < 1.0f / d1) {
            return n1 * value * value;
        }
        if (value < 2.0f / d1) {
            return n1 * (value -= 1.5f / d1) * value + 0.75f;
        }
        if (value < 2.5f / d1) {
            return n1 * (value -= 2.25f / d1) * value + 0.9375f;
        }
        return n1 * (value -= 2.625f / d1) * value + 0.984375f;
    }

    public static float bounceInOut(float value) {
        return (value = AnimationFxMath.saturate(value)) < 0.5f ? (1.0f - AnimationFxMath.bounceOut(1.0f - 2.0f * value)) * 0.5f : (1.0f + AnimationFxMath.bounceOut(2.0f * value - 1.0f)) * 0.5f;
    }

    public static float expoInOut(float value) {
        if ((value = AnimationFxMath.saturate(value)) == 0.0f || value == 1.0f) {
            return value;
        }
        return value < 0.5f ? (float)Math.pow(2.0, 20.0 * (double)value - 10.0) * 0.5f : (2.0f - (float)Math.pow(2.0, -20.0 * (double)value + 10.0)) * 0.5f;
    }

    public static float circOut(float value) {
        value = AnimationFxMath.saturate(value);
        return (float)Math.sqrt(1.0 - Math.pow(value - 1.0f, 2.0));
    }

    public static float dampedSpring(float value, float frequency, float damping) {
        value = AnimationFxMath.saturate(value);
        return (float)(1.0 - Math.exp(-damping * value) * Math.cos(frequency * ((float)Math.PI * 2) * value));
    }

    public static float softStep(float edge0, float edge1, float value) {
        if (edge0 == edge1) {
            return value >= edge1 ? 1.0f : 0.0f;
        }
        return AnimationFxMath.smooth((value - edge0) / (edge1 - edge0));
    }
}

