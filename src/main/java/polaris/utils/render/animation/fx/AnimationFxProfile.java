package polaris.utils.render.animation.fx;

import polaris.utils.render.animation.fx.AnimationFxMath;

public enum AnimationFxProfile {
    ELASTIC_POP(0.72f, 0.58f, 1.38f, 9.0f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.elastic(cycle);
        }
    }
    ,
    BOUNCE_DROP(0.82f, 0.66f, 1.24f, 8.0f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.bounceOut(cycle);
        }
    }
    ,
    BACK_PUNCH(0.76f, 0.62f, 1.3f, 7.0f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.backOut(cycle);
        }
    }
    ,
    JELLY(0.62f, 0.72f, 1.34f, 6.0f){

        @Override
        protected float compute(float cycle) {
            float base = AnimationFxMath.elasticInOut(cycle);
            float wobble = (float)Math.sin(cycle * ((float)Math.PI * 2) * 3.0f) * (1.0f - cycle) * 0.18f;
            return base + wobble;
        }
    }
    ,
    RUBBER(0.68f, 0.64f, 1.42f, 10.0f){

        @Override
        protected float compute(float cycle) {
            float pulse = AnimationFxMath.triangle(cycle);
            return AnimationFxMath.backInOut(pulse);
        }
    }
    ,
    SPRING(0.7f, 0.58f, 1.36f, 11.0f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.dampedSpring(cycle, 2.45f, 5.4f);
        }
    }
    ,
    HEARTBEAT(0.92f, 0.72f, 1.32f, 5.0f){

        @Override
        protected float compute(float cycle) {
            float first = AnimationFxMath.impulse(AnimationFxMath.triangle(cycle * 1.0f), 0.34f) * 0.62f;
            float second = AnimationFxMath.impulse(AnimationFxMath.triangle(cycle * 1.0f + 0.22f), 0.52f) * 0.38f;
            return AnimationFxMath.saturate(first + second);
        }
    }
    ,
    SNAP(1.05f, 0.5f, 1.28f, 7.5f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.expoInOut(AnimationFxMath.triangle(cycle));
        }
    }
    ,
    FLOAT_BOUNCE(0.55f, 0.78f, 1.18f, 12.0f){

        @Override
        protected float compute(float cycle) {
            return AnimationFxMath.smoother(AnimationFxMath.sin01(cycle * ((float)Math.PI * 2)));
        }
    }
    ,
    POP_CORNER(0.88f, 0.56f, 1.4f, 8.5f){

        @Override
        protected float compute(float cycle) {
            float kick = AnimationFxMath.circOut(AnimationFxMath.triangle(cycle));
            float recoil = AnimationFxMath.bounceInOut(cycle) * 0.28f;
            return kick + recoil;
        }
    };

    private final float speed;
    private final float minScale;
    private final float maxScale;
    private final float offset;

    private AnimationFxProfile(float speed, float minScale, float maxScale, float offset) {
        this.speed = speed;
        this.minScale = minScale;
        this.maxScale = maxScale;
        this.offset = offset;
    }

    public float value(long millis, int index, int total) {
        return AnimationFxMath.saturate(this.raw(millis, index, total));
    }

    public float scale(long millis, int index, int total) {
        float raw = this.raw(millis, index, total);
        return this.minScale + (this.maxScale - this.minScale) * raw;
    }

    public float offset(long millis, int index, int total) {
        return this.wave(millis, index, total) * this.offset;
    }

    public float wave(long millis, int index, int total) {
        int safeTotal = Math.max(1, total);
        float time = (float)millis / 1000.0f * this.speed;
        float phase = (float)index / (float)safeTotal;
        return AnimationFxMath.triangle(time + phase) * 2.0f - 1.0f;
    }

    private float raw(long millis, int index, int total) {
        int safeTotal = Math.max(1, total);
        float time = (float)millis / 1000.0f * this.speed;
        float phase = (float)index / (float)safeTotal;
        return this.compute(AnimationFxMath.cycle(time + phase));
    }

    protected abstract float compute(float var1);
}

