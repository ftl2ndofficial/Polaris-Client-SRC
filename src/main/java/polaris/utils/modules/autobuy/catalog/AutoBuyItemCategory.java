package polaris.utils.modules.autobuy.catalog;

public enum AutoBuyItemCategory {
    KRUSH("\u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044c"),
    SPHERES("\u0421\u0444\u0435\u0440\u044b"),
    TALISMANS("\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d\u044b"),
    POTIONS("\u0417\u0435\u043b\u044c\u044f"),
    HOLYWORLD("HolyWorld"),
    MISC("\u0420\u0430\u0437\u043d\u043e\u0435");

    private final String displayName;

    private AutoBuyItemCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public boolean isHolyWorld() {
        return this == HOLYWORLD;
    }

    public boolean matchesServer(String serverMode) {
        if (serverMode == null || serverMode.isBlank()) {
            return !this.isHolyWorld();
        }
        boolean holy = serverMode.equalsIgnoreCase("HolyWorld");
        return this.isHolyWorld() == holy;
    }
}

