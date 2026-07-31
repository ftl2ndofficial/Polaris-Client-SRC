package polaris.utils.render.ui.font;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public enum FontType {
    SEMIBOLD("semibold", "semibold"),
    SEMI_BOLD("semi-bold", "semi-bold"),
    BOLD("bold", "bold"),
    INTER_SEMI("inter_semi", "inter-semi"),
    INTER_BOLD("inter_bold", "inter-bold"),
    INTER_MEDIUM("inter_medium", "inter-medium"),
    INTER_EXTRA_BOLD("inter_extrabold", "inter-extrabold"),
    ICONS("icons", "icons"),
    ICONSTYPETHO("iconstypetho", "iconstypetho"),
    GUI_ICONS("guiicons", "guiicons"),
    HUD_ICONS("hudicons", "hudicons"),
    CATEGORY_ICONS("categoryicons", "categoryicons"),
    WATERMARK_ICONS("watermarkicons", "watermarkicons"),
    DEFAULT("default", "default"),
    REGULAR("regular", "regular"),
    TEST("test", "test"),
    REGULARNEW("regularnew", "regularnew"),
    MAINMENUSCREEN("mainmenuicons", "mainmenuicons"),
    MEDIA_PLAYER_ICONS("mediaplayericons", "icons3");

    private static final Map<String, String> REGISTRY;
    private final String name;
    private final String path;

    private FontType(String name, String path) {
        this.name = name;
        this.path = path;
    }

    public String fontName() {
        return this.name;
    }

    public String path() {
        return this.path;
    }

    public static Map<String, String> registry() {
        return REGISTRY;
    }

    public static String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            return DEFAULT.fontName();
        }
        return name.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
    }

    public boolean msdf() {
        return switch (this.ordinal()) {
            case 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18 -> true;
            default -> false;
        };
    }

    static {
        REGISTRY = new LinkedHashMap<String, String>();
        for (FontType font : FontType.values()) {
            REGISTRY.put(font.name, font.path);
        }
    }
}

