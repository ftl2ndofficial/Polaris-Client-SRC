package polaris.theme;

import java.awt.Color;
import java.util.Objects;
import polaris.theme.ThemeStyle;

public final class ThemeState {
    public final Color accent;
    public final Color background;
    public final Color text;
    public final Color outline;
    public final ThemeStyle style;
    public final float blurRadius;
    public final float opacity;
    public final float rounding;
    public final float glassStrength;
    public final float glassDistortion;
    public final boolean shine;
    public final float shineIntensity;
    public final boolean glow;
    public final float glowSize;
    public final float glowIntensity;

    public ThemeState(Color accent, Color background, Color text, Color outline, ThemeStyle style, float blurRadius, float opacity, float rounding, float glassStrength, float glassDistortion, boolean shine, float shineIntensity, boolean glow, float glowSize, float glowIntensity) {
        this.accent = ThemeState.safeColor(accent, new Color(120, 180, 255));
        this.background = ThemeState.safeColor(background, new Color(7, 7, 9));
        this.text = ThemeState.safeColor(text, Color.WHITE);
        this.outline = ThemeState.safeColor(outline, ThemeState.deriveOutline(this.accent));
        this.style = style == null ? ThemeStyle.BLUR : style;
        this.blurRadius = ThemeState.clamp(blurRadius, 0.0f, 60.0f);
        this.opacity = ThemeState.clamp(opacity, 0.2f, 1.0f);
        this.rounding = ThemeState.clamp(rounding, 0.0f, 16.0f);
        this.glassStrength = ThemeState.clamp(glassStrength, 1.0f, 100.0f);
        this.glassDistortion = ThemeState.clamp(glassDistortion, -0.2f, 0.2f);
        this.shine = shine;
        this.shineIntensity = ThemeState.clamp(shineIntensity, 0.0f, 1.0f);
        this.glow = glow;
        this.glowSize = ThemeState.clamp(glowSize, 0.0f, 20.0f);
        this.glowIntensity = ThemeState.clamp(glowIntensity, 0.0f, 1.0f);
    }

    public static ThemeState defaults() {
        Color accent = new Color(120, 180, 255);
        return new ThemeState(accent, new Color(7, 7, 9), Color.WHITE, ThemeState.deriveOutline(accent), ThemeStyle.BLUR, 26.0f, 0.94f, 7.0f, 25.0f, 0.08f, true, 0.32f, true, 6.0f, 0.5f);
    }

    public ThemeState withAccent(Color c) {
        Color a = ThemeState.safeColor(c, this.accent);
        return this.copy(a, this.background, this.text, ThemeState.deriveOutline(a), this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withBackground(Color c) {
        return this.copy(this.accent, ThemeState.safeColor(c, this.background), this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withStyle(ThemeStyle s) {
        return this.copy(this.accent, this.background, this.text, this.outline, s, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withBlurRadius(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, v, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withOpacity(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, v, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withRounding(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, v, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withGlassStrength(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, v, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withGlassDistortion(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, v, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withShine(boolean on) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, on, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withShineIntensity(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, v, this.glow, this.glowSize, this.glowIntensity);
    }

    public ThemeState withGlow(boolean on) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, on, this.glowSize, this.glowIntensity);
    }

    public ThemeState withGlowSize(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, v, this.glowIntensity);
    }

    public ThemeState withGlowIntensity(float v) {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, v);
    }

    public ThemeState copy() {
        return this.copy(this.accent, this.background, this.text, this.outline, this.style, this.blurRadius, this.opacity, this.rounding, this.glassStrength, this.glassDistortion, this.shine, this.shineIntensity, this.glow, this.glowSize, this.glowIntensity);
    }

    private ThemeState copy(Color accent, Color background, Color text, Color outline, ThemeStyle style, float blurRadius, float opacity, float rounding, float glassStrength, float glassDistortion, boolean shine, float shineIntensity, boolean glow, float glowSize, float glowIntensity) {
        return new ThemeState(accent, background, text, outline, style, blurRadius, opacity, rounding, glassStrength, glassDistortion, shine, shineIntensity, glow, glowSize, glowIntensity);
    }

    public static Color deriveOutline(Color accent) {
        Color a = ThemeState.safeColor(accent, new Color(120, 180, 255));
        return new Color(Math.min(255, 40 + a.getRed() / 6), Math.min(255, 46 + a.getGreen() / 6), Math.min(255, 58 + a.getBlue() / 6));
    }

    public static Color additionalFromBackground(Color background) {
        Color b = ThemeState.safeColor(background, new Color(7, 7, 9));
        return new Color(Math.min(255, b.getRed() + 10), Math.min(255, b.getGreen() + 10), Math.min(255, b.getBlue() + 12));
    }

    private static Color safeColor(Color c, Color fallback) {
        return c == null ? fallback : c;
    }

    private static float clamp(float v, float min, float max) {
        return Math.max(min, Math.min(max, v));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ThemeState)) {
            return false;
        }
        ThemeState that = (ThemeState)o;
        return Float.compare(that.blurRadius, this.blurRadius) == 0 && Float.compare(that.opacity, this.opacity) == 0 && Float.compare(that.rounding, this.rounding) == 0 && Float.compare(that.glassStrength, this.glassStrength) == 0 && Float.compare(that.glassDistortion, this.glassDistortion) == 0 && this.shine == that.shine && Float.compare(that.shineIntensity, this.shineIntensity) == 0 && this.glow == that.glow && Float.compare(that.glowSize, this.glowSize) == 0 && Float.compare(that.glowIntensity, this.glowIntensity) == 0 && Objects.equals(ThemeState.rgb(this.accent), ThemeState.rgb(that.accent)) && Objects.equals(ThemeState.rgb(this.background), ThemeState.rgb(that.background)) && this.style == that.style;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{ThemeState.rgb(this.accent), ThemeState.rgb(this.background), this.style, Float.valueOf(this.blurRadius), Float.valueOf(this.opacity), Float.valueOf(this.rounding)});
    }

    private static int rgb(Color c) {
        return c.getRGB() & 0xFFFFFF;
    }
}

