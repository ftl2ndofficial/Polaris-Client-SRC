package polaris.screens.csgui.elements;

import java.util.function.Function;

public final class SimpleLinearAnimation {
    private static final long DEFAULT_DURATION_MS = 300L;
    private long startTime;
    private long duration;
    private boolean forward = true;
    private boolean immediate = false;
    private boolean started = false;
    private Function<Float, Float> easing;

    public SimpleLinearAnimation() {
        this(300L);
    }

    public SimpleLinearAnimation(long durationMs) {
        this.duration = durationMs;
        this.easing = t -> t;
        this.forward = false;
    }

    public void setDuration(long durationMs) {
        this.duration = durationMs;
    }

    public void setEasing(Object easingObj) {
    }

    public void show() {
        if (!this.forward) {
            float current = this.getProgress();
            this.forward = true;
            this.immediate = false;
            this.startTime = System.currentTimeMillis() - (long)(current * (float)this.duration);
            this.started = true;
        }
    }

    public void hide() {
        if (this.forward) {
            float current = this.getProgress();
            this.forward = false;
            this.immediate = false;
            this.startTime = System.currentTimeMillis() - (long)((1.0f - current) * (float)this.duration);
            this.started = true;
        }
    }

    public float getProgress() {
        if (this.immediate) {
            return this.forward ? 1.0f : 0.0f;
        }
        if (!this.started) {
            return this.forward ? 1.0f : 0.0f;
        }
        long elapsed = System.currentTimeMillis() - this.startTime;
        if (elapsed >= this.duration) {
            return this.forward ? 1.0f : 0.0f;
        }
        float t = Math.max(0.0f, Math.min(1.0f, (float)elapsed / (float)this.duration));
        if (t >= 1.0f) {
            return this.forward ? 1.0f : 0.0f;
        }
        return this.forward ? this.easing.apply(Float.valueOf(t)).floatValue() : 1.0f - this.easing.apply(Float.valueOf(t)).floatValue();
    }

    public boolean isFinished() {
        if (this.immediate) {
            return true;
        }
        return !this.started || System.currentTimeMillis() - this.startTime >= this.duration;
    }

    public void setImmediate(boolean state) {
        this.immediate = true;
        this.forward = state;
        this.started = true;
        this.startTime = System.currentTimeMillis() - this.duration;
    }

    private float applyEasing(float t) {
        return this.easing.apply(Float.valueOf(t)).floatValue();
    }
}

