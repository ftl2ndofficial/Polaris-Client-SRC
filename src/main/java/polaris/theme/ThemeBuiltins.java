package polaris.theme;

import java.awt.Color;
import java.util.List;
import polaris.theme.ThemePreset;
import polaris.theme.ThemeState;
import polaris.theme.ThemeStyle;

public final class ThemeBuiltins {
    private ThemeBuiltins() {
    }

    public static List<ThemePreset> create() {
        return List.of(ThemeBuiltins.pack("ocean", "Ocean", new Color(120, 180, 255), new Color(7, 7, 9), ThemeStyle.BLUR), ThemeBuiltins.pack("violet", "Violet", new Color(123, 92, 250), new Color(12, 10, 18), ThemeStyle.BLUR), ThemeBuiltins.pack("crimson", "Crimson", new Color(255, 90, 120), new Color(14, 8, 10), ThemeStyle.BLUR), ThemeBuiltins.pack("emerald", "Emerald", new Color(80, 220, 160), new Color(7, 12, 10), ThemeStyle.BLUR), ThemeBuiltins.pack("amber", "Amber", new Color(255, 170, 60), new Color(14, 12, 8), ThemeStyle.BLUR), ThemeBuiltins.pack("midnight", "Midnight", new Color(90, 140, 255), new Color(6, 8, 14), ThemeStyle.GLASS), ThemeBuiltins.pack("snow", "Snow", new Color(220, 230, 255), new Color(18, 18, 22), ThemeStyle.BLUR), ThemeBuiltins.pack("magenta", "Magenta", new Color(230, 120, 255), new Color(14, 8, 16), ThemeStyle.GLASS));
    }

    private static ThemePreset pack(String id, String name, Color accent, Color bg, ThemeStyle style) {
        ThemeState state = new ThemeState(accent, bg, Color.WHITE, ThemeState.deriveOutline(accent), style, style == ThemeStyle.GLASS ? 18.0f : 26.0f, 0.94f, 7.0f, style == ThemeStyle.GLASS ? 32.0f : 25.0f, 0.08f, true, 0.32f, true, 6.0f, 0.5f);
        return ThemePreset.builtin(id, name, state);
    }
}

