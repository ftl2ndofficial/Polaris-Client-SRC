package polaris.utils.color;

import java.awt.Color;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.ColorHelper;

public final class ColorAssist {
    public static final int green = new Color(64, 255, 64).getRGB();
    public static final int yellow = new Color(255, 255, 64).getRGB();
    public static final int orange = new Color(255, 128, 32).getRGB();
    public static final int red = new Color(255, 64, 64).getRGB();

    private ColorAssist() {
    }

    public static int colorForRectsCustom$() {
        return new Color(91, 63, 212, 255).getRGB();
    }

    public static int colorForRectsBlack$() {
        return new Color(26, 26, 26, 255).getRGB();
    }

    public static int colorForTextWhite$() {
        return new Color(255, 255, 255, 255).getRGB();
    }

    public static int colorForTextCustom$() {
        return new Color(130, 100, 210, 255).getRGB();
    }

    public static int red(int color) {
        return color >> 16 & 0xFF;
    }

    public static int green(int color) {
        return color >> 8 & 0xFF;
    }

    public static int blue(int color) {
        return color & 0xFF;
    }

    public static int alpha(int color) {
        return color >> 24 & 0xFF;
    }

    public static float redf(int color) {
        return (float)ColorAssist.red(color) / 255.0f;
    }

    public static float greenf(int color) {
        return (float)ColorAssist.green(color) / 255.0f;
    }

    public static float bluef(int color) {
        return (float)ColorAssist.blue(color) / 255.0f;
    }

    public static float alphaf(int color) {
        return (float)ColorAssist.alpha(color) / 255.0f;
    }

    public static int[] getRGB(int color) {
        return new int[]{ColorAssist.red(color), ColorAssist.green(color), ColorAssist.blue(color)};
    }

    public static int getColor(int brightness, int alpha) {
        return ColorAssist.getColor(brightness, brightness, brightness, alpha);
    }

    public static int getColor(int brightness, float alpha) {
        return ColorAssist.getColor(brightness, Math.round(alpha * 255.0f));
    }

    public static int getColor(int brightness) {
        return ColorAssist.getColor(brightness, brightness, brightness);
    }

    public static int getColor(int red, int green, int blue) {
        return ColorAssist.getColor(red, green, blue, 255);
    }

    public static int getColor(int red, int green, int blue, int alpha) {
        return ColorHelper.getArgb((int)MathHelper.clamp((int)alpha, (int)0, (int)255), (int)MathHelper.clamp((int)red, (int)0, (int)255), (int)MathHelper.clamp((int)green, (int)0, (int)255), (int)MathHelper.clamp((int)blue, (int)0, (int)255));
    }

    public static int applyOpacity(int hex, float opacity) {
        return ColorHelper.getArgb((int)((int)((float)ColorHelper.getAlpha((int)hex) * (opacity / 255.0f))), (int)ColorHelper.getRed((int)hex), (int)ColorHelper.getGreen((int)hex), (int)ColorHelper.getBlue((int)hex));
    }

    public static int calculateHuyDegrees(int divisor, int offset) {
        long currentTime = System.currentTimeMillis();
        long calculatedValue = (currentTime / (long)Math.max(1, divisor) + (long)offset) % 360L;
        return (int)calculatedValue;
    }

    public static int reAlphaInt(int color, int alpha) {
        return MathHelper.clamp((int)alpha, (int)0, (int)255) << 24 | color & 0xFFFFFF;
    }

    public static int astolfo(int speed, int index, float saturation, float brightness, float alpha) {
        float hueStep = 90.0f;
        float baseHue = ColorAssist.calculateHuyDegrees(speed, index);
        float hue = (baseHue + (float)index * hueStep) % 360.0f;
        int rgb = Color.HSBtoRGB(hue / 360.0f, MathHelper.clamp((float)saturation, (float)0.0f, (float)1.0f), MathHelper.clamp((float)brightness, (float)0.0f, (float)1.0f));
        return ColorAssist.reAlphaInt(rgb, MathHelper.clamp((int)((int)(alpha * 255.0f)), (int)0, (int)255));
    }

    public static int toColor(String hexColor) {
        if (hexColor == null || !hexColor.startsWith("#")) {
            return ColorAssist.colorForTextWhite$();
        }
        int rgb = Integer.parseInt(hexColor.substring(1), 16);
        return ColorAssist.setAlpha(rgb, 255);
    }

    public static int setAlpha(int color, int alpha) {
        return color & 0xFFFFFF | MathHelper.clamp((int)alpha, (int)0, (int)255) << 24;
    }

    public static int interpolateColor(int color1, int color2, float amount) {
        float value = MathHelper.clamp((float)amount, (float)0.0f, (float)1.0f);
        int red = ColorAssist.interpolateInt(ColorAssist.getRed(color1), ColorAssist.getRed(color2), value);
        int green = ColorAssist.interpolateInt(ColorAssist.getGreen(color1), ColorAssist.getGreen(color2), value);
        int blue = ColorAssist.interpolateInt(ColorAssist.getBlue(color1), ColorAssist.getBlue(color2), value);
        int alpha = ColorAssist.interpolateInt(ColorAssist.getAlpha(color1), ColorAssist.getAlpha(color2), value);
        return ColorAssist.getColor(red, green, blue, alpha);
    }

    public static Double interpolateD(double oldValue, double newValue, double interpolationValue) {
        return oldValue + (newValue - oldValue) * interpolationValue;
    }

    public static int interpolateInt(int oldValue, int newValue, double interpolationValue) {
        return ColorAssist.interpolateD(oldValue, newValue, interpolationValue).intValue();
    }

    public static int getRed(int hex) {
        return hex >> 16 & 0xFF;
    }

    public static int getGreen(int hex) {
        return hex >> 8 & 0xFF;
    }

    public static int getBlue(int hex) {
        return hex & 0xFF;
    }

    public static int getAlpha(int hex) {
        return hex >> 24 & 0xFF;
    }

    public static int overCol(int color1, int color2, float percent01) {
        float percent = MathHelper.clamp((float)percent01, (float)0.0f, (float)1.0f);
        return ColorAssist.getColor(MathHelper.lerp((float)percent, (int)ColorAssist.red(color1), (int)ColorAssist.red(color2)), MathHelper.lerp((float)percent, (int)ColorAssist.green(color1), (int)ColorAssist.green(color2)), MathHelper.lerp((float)percent, (int)ColorAssist.blue(color1), (int)ColorAssist.blue(color2)), MathHelper.lerp((float)percent, (int)ColorAssist.alpha(color1), (int)ColorAssist.alpha(color2)));
    }

    public static int multRedAndAlpha(int color, float red, float alpha) {
        if (red == 0.0f || Float.isNaN(red)) {
            return ColorAssist.getColor(ColorAssist.red(color), ColorAssist.green(color), ColorAssist.blue(color), Math.round((float)ColorAssist.alpha(color) * alpha));
        }
        return ColorAssist.getColor(ColorAssist.red(color), Math.round((float)ColorAssist.green(color) / red), Math.round((float)ColorAssist.blue(color) / red), Math.round((float)ColorAssist.alpha(color) * alpha));
    }

    public static int rgba(int red, int green, int blue, int alpha) {
        return ColorAssist.getColor(red, green, blue, alpha);
    }

    public static float[] rgba(int color) {
        return new float[]{(float)(color >> 16 & 0xFF) / 255.0f, (float)(color >> 8 & 0xFF) / 255.0f, (float)(color & 0xFF) / 255.0f, (float)(color >> 24 & 0xFF) / 255.0f};
    }

    public static int interpolate(int start, int end, float value) {
        return ColorAssist.interpolateColor(start, end, value);
    }

    public static int[] genGradientForText(int color1, int color2, int length) {
        int safeLength = Math.max(0, length);
        int[] gradient = new int[safeLength];
        if (safeLength == 0) {
            return gradient;
        }
        if (safeLength == 1) {
            gradient[0] = color1;
            return gradient;
        }
        for (int i = 0; i < safeLength; ++i) {
            gradient[i] = ColorAssist.overCol(color1, color2, (float)i / (float)(safeLength - 1));
        }
        return gradient;
    }
}

