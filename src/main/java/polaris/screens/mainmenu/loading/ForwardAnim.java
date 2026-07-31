package polaris.screens.mainmenu.loading;

public final class ForwardAnim {
    private long startMs = System.currentTimeMillis();
    private int durationMs = 300;
    private boolean forward;
    private Ease ease = Ease.OUT_CIRC;

    public ForwardAnim duration(int ms) {
        this.durationMs = Math.max(1, ms);
        return this;
    }

    public ForwardAnim ease(Ease ease) {
        this.ease = ease == null ? Ease.OUT_CIRC : ease;
        return this;
    }

    public ForwardAnim finishAt(boolean forward) {
        this.forward = forward;
        this.startMs = System.currentTimeMillis() - (long)this.durationMs;
        return this;
    }

    public ForwardAnim setForward(boolean forward) {
        if (this.forward == forward) {
            return this;
        }
        float displayed = this.getLinear();
        this.forward = forward;
        float progress = forward ? displayed : 1.0f - displayed;
        progress = Math.max(0.0f, Math.min(1.0f, progress));
        this.startMs = System.currentTimeMillis() - (long)(progress * (float)this.durationMs);
        return this;
    }

    public boolean isForward() {
        return this.forward;
    }

    public boolean finished() {
        return this.elapsed() >= (long)this.durationMs && this.forward;
    }

    public boolean finished(boolean wantForward) {
        return this.elapsed() >= (long)this.durationMs && this.forward == wantForward;
    }

    public float get() {
        float t = Math.min(1.0f, (float)this.elapsed() / (float)this.durationMs);
        float e = this.applyEase(t);
        return this.forward ? e : 1.0f - e;
    }

    public float getLinear() {
        float t = Math.min(1.0f, (float)this.elapsed() / (float)this.durationMs);
        return this.forward ? t : 1.0f - t;
    }

    private long elapsed() {
        return System.currentTimeMillis() - this.startMs;
    }

    private float applyEase(float x) {
        return switch (this.ease.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> (float)(-(Math.cos(Math.PI * (double)x) - 1.0) / 2.0);
            case 0 -> (float)Math.sqrt(1.0 - Math.pow((double)x - 1.0, 2.0));
        };
    }

    public static enum Ease {
        OUT_CIRC,
        BOTH_SINE;

    }
}

