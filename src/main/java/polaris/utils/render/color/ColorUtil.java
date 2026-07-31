package polaris.utils.render.color;

public final class ColorUtil {
    public static final int WHITE = ColorUtil.rgba(255, 255, 255, 255);
    public static final int TRANSPARENT = ColorUtil.rgba(0, 0, 0, 0);

    private ColorUtil() {
    }

    public static int rgba(int red, int green, int blue, int alpha) {
        return ColorUtil.clamp(alpha) << 24 | ColorUtil.clamp(red) << 16 | ColorUtil.clamp(green) << 8 | ColorUtil.clamp(blue);
    }

    public static int rgba(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, Math.round((float)alpha * alphaMultiplier));
    }

    public static int getAlpha(int color) {
        return color >>> 24 & 0xFF;
    }

    public static int getRed(int color) {
        return color >>> 16 & 0xFF;
    }

    public static int getGreen(int color) {
        return color >>> 8 & 0xFF;
    }

    public static int getBlue(int color) {
        return color & 0xFF;
    }

    public static int withAlpha(int color, int alpha) {
        return ColorUtil.rgba(ColorUtil.getRed(color), ColorUtil.getGreen(color), ColorUtil.getBlue(color), alpha);
    }

    public static int multAlpha(int color, float alphaMultiplier) {
        return ColorUtil.withAlpha(color, Math.round((float)ColorUtil.getAlpha(color) * ColorUtil.clamp01(alphaMultiplier)));
    }

    public static int multRed(int color, float multiplier) {
        float safeMultiplier = Math.max(1.0E-4f, multiplier);
        return ColorUtil.rgba(ColorUtil.getRed(color), Math.round(Math.min(255.0f, (float)ColorUtil.getGreen(color) / safeMultiplier)), Math.round(Math.min(255.0f, (float)ColorUtil.getBlue(color) / safeMultiplier)), ColorUtil.getAlpha(color));
    }

    public static int scaleAlpha(int color, float alphaMultiplier) {
        return ColorUtil.multAlpha(color, alphaMultiplier);
    }

    public static int lerpColor(int first, int second, float factor) {
        float t = ColorUtil.clamp01(factor);
        return ColorUtil.rgba(Math.round((float)ColorUtil.getRed(first) + (float)(ColorUtil.getRed(second) - ColorUtil.getRed(first)) * t), Math.round((float)ColorUtil.getGreen(first) + (float)(ColorUtil.getGreen(second) - ColorUtil.getGreen(first)) * t), Math.round((float)ColorUtil.getBlue(first) + (float)(ColorUtil.getBlue(second) - ColorUtil.getBlue(first)) * t), Math.round((float)ColorUtil.getAlpha(first) + (float)(ColorUtil.getAlpha(second) - ColorUtil.getAlpha(first)) * t));
    }

    public static int interpolateColor(int first, int second, float factor) {
        return ColorUtil.lerpColor(first, second, factor);
    }

    public static int tintForDamage(int color, float hurtProgress) {
        return ColorUtil.lerpColor(color, ColorUtil.rgba(255, 60, 60, ColorUtil.getAlpha(color)), ColorUtil.clamp01(hurtProgress) * 0.45f);
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}

