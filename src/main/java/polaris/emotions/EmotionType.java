package polaris.emotions;

public enum EmotionType {
    DEB("deb", "\u0414\u0435\u0431", 2500L),
    FLOSS("floss", "\u0424\u043b\u043e\u0441\u0441", 4500L),
    MASTURBATE("masturbate", "\u041c\u0430\u0441\u0442\u0443\u0440\u0431\u0430\u0446\u0438\u044f", 3500L),
    HELLO("hello", "\u041f\u0440\u0438\u0432\u0435\u0442\u0441\u0442\u0432\u0438\u0435", 2500L),
    GET_GRIDDY("get_griddy", "Get Griddy", 5500L),
    HAPPY("happy", "\u0420\u0430\u0434\u043e\u0441\u0442\u044c", 2500L);

    private final String name;
    private final String localized;
    private final long durationMs;

    private EmotionType(String name, String localized, long durationMs) {
        this.name = name;
        this.localized = localized;
        this.durationMs = durationMs;
    }

    public String getName() {
        return this.name;
    }

    public String getLocalized() {
        return this.localized;
    }

    public String getTitle() {
        return this.localized;
    }

    public String getDescription() {
        return this.localized;
    }

    public String getShortLabel() {
        return this.name.length() <= 2 ? this.name.toUpperCase() : this.name.substring(0, 2).toUpperCase();
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public String getTexture() {
        return "cataclysm:textures/emotions/" + this.name + ".png";
    }
}

