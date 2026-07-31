package polaris.api.drag.impl;

public final class BakekAnimation {
    public static final Bezier SIZE = Bezier.of(0.27f, 1.09f, 0.49f, 1.06f);
    public static final Bezier BAKEK = Bezier.of(0.45f, 1.45f, 0.49f, 1.15f);
    public static final Bezier FIGMA = Bezier.of(0.42f, 0.0f, 0.58f, 1.0f);
    public static final Bezier LINEAR = Bezier.of(0.0f, 0.0f, 1.0f, 1.0f);
    private final long durationMs;
    private final Bezier easing;
    private float value;
    private float startValue;
    private float targetValue;
    private long startTime;
    private boolean done = true;

    public BakekAnimation(long durationMs, float initial, Bezier easing) {
        this.durationMs = Math.max(1L, durationMs);
        this.easing = easing == null ? LINEAR : easing;
        this.value = initial;
        this.startValue = initial;
        this.targetValue = initial;
        this.startTime = System.currentTimeMillis();
    }

    public BakekAnimation(long durationMs, Bezier easing) {
        this(durationMs, 0.0f, easing);
    }

    public float update(float newTarget) {
        long elapsed;
        long now = System.currentTimeMillis();
        if (newTarget != this.targetValue) {
            this.startValue = this.value;
            this.targetValue = newTarget;
            this.startTime = now;
            this.done = false;
        }
        if ((elapsed = now - this.startTime) >= this.durationMs) {
            this.value = this.targetValue;
            this.done = true;
            return this.value;
        }
        float progress = (float)elapsed / (float)this.durationMs;
        float eased = this.easing.ease(progress);
        this.value = this.startValue + (this.targetValue - this.startValue) * eased;
        return this.value;
    }

    public float update(boolean toOne) {
        return this.update(toOne ? 1.0f : 0.0f);
    }

    public float get() {
        return this.value;
    }

    public void set(float v) {
        this.startValue = this.targetValue = v;
        this.value = this.targetValue;
        this.done = true;
    }

    public boolean isDone() {
        return this.done;
    }

    public record Bezier(float x1, float y1, float x2, float y2) {
        public static Bezier of(float x1, float y1, float x2, float y2) {
            return new Bezier(x1, y1, x2, y2);
        }

        public float ease(float progress) {
            if (progress <= 0.0f) {
                return 0.0f;
            }
            if (progress >= 1.0f) {
                return 1.0f;
            }
            float t = Bezier.solveT(this.x1, this.x2, progress);
            return Bezier.bezierY(t, this.y1, this.y2);
        }

        private static float solveT(float x1, float x2, float progress) {
            float t = progress;
            for (int i = 0; i < 8; ++i) {
                float x = Bezier.bezierX(t, x1, x2);
                float dx = Bezier.bezierDX(t, x1, x2);
                if (Math.abs(x - progress) < 1.0E-5f || Math.abs(dx) < 1.0E-6f) break;
                if ((t -= (x - progress) / dx) < 0.0f) {
                    t = 0.0f;
                }
                if (!(t > 1.0f)) continue;
                t = 1.0f;
            }
            return t;
        }

        private static float bezierX(float t, float x1, float x2) {
            float u = 1.0f - t;
            return 3.0f * u * u * t * x1 + 3.0f * u * t * t * x2 + t * t * t;
        }

        private static float bezierDX(float t, float x1, float x2) {
            return 3.0f * ((1.0f - t) * (1.0f - 3.0f * t) * x1 + (2.0f * t - 3.0f * t * t) * x2) + 3.0f * t * t;
        }

        private static float bezierY(float t, float y1, float y2) {
            float u = 1.0f - t;
            return 3.0f * u * u * t * y1 + 3.0f * u * t * t * y2 + t * t * t;
        }
    }
}

