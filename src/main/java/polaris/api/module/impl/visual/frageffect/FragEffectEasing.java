package polaris.api.module.impl.visual.frageffect;

public final class FragEffectEasing {
    private FragEffectEasing() {
    }

    public static float quintOut(float value) {
        float t = 1.0f - Math.clamp(value, 0.0f, 1.0f);
        return 1.0f - t * t * t * t * t;
    }

    public static float quartInOut(float value) {
        float t = Math.clamp(value, 0.0f, 1.0f);
        return t < 0.5f ? 8.0f * t * t * t * t : 1.0f - (float)Math.pow(-2.0f * t + 2.0f, 4.0) / 2.0f;
    }

    public static float sineOut(float value) {
        return (float)Math.sin((double)Math.clamp(value, 0.0f, 1.0f) * Math.PI / 2.0);
    }

    public static float sineInOut(float value) {
        return -((float)(Math.cos(Math.PI * (double)Math.clamp(value, 0.0f, 1.0f)) - 1.0)) / 2.0f;
    }

    public static float expoIn(float value) {
        float t = Math.clamp(value, 0.0f, 1.0f);
        return t <= 0.0f ? 0.0f : (float)Math.pow(2.0, 10.0f * t - 10.0f);
    }

    public static float expoInOut(float value) {
        float t = Math.clamp(value, 0.0f, 1.0f);
        if (t <= 0.0f) {
            return 0.0f;
        }
        if (t >= 1.0f) {
            return 1.0f;
        }
        return t < 0.5f ? (float)Math.pow(2.0, 20.0f * t - 10.0f) / 2.0f : (2.0f - (float)Math.pow(2.0, -20.0f * t + 10.0f)) / 2.0f;
    }

    public static float backInOut(float value) {
        float c1 = 1.70158f;
        float c2 = c1 * 1.525f;
        float t = Math.clamp(value, 0.0f, 1.0f);
        if (t < 0.5f) {
            float x = 2.0f * t;
            return x * x * ((c2 + 1.0f) * x - c2) / 2.0f;
        }
        float x = 2.0f * t - 2.0f;
        return (x * x * ((c2 + 1.0f) * x + c2) + 2.0f) / 2.0f;
    }
}

