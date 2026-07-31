package polaris.theme;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import polaris.api.module.impl.visual.Hud;
import polaris.theme.ThemeBuiltins;
import polaris.theme.ThemePreset;
import polaris.theme.ThemeState;
import polaris.theme.ThemeStorage;
import polaris.theme.ThemeStyle;

public final class ThemeManager {
    private static final ThemeManager INSTANCE = new ThemeManager();
    private static final int MAX_CUSTOM = 24;
    private final List<ThemePreset> builtins;
    private final List<ThemePreset> customs = new CopyOnWriteArrayList<ThemePreset>();
    private volatile ThemeState active = ThemeState.defaults();
    private volatile String activePresetId = "ocean";
    private boolean loadedFromHud;

    private ThemeManager() {
        this.builtins = List.copyOf(ThemeBuiltins.create());
        if (!this.builtins.isEmpty()) {
            this.active = this.builtins.get(0).state().copy();
            this.activePresetId = this.builtins.get(0).id();
        }
    }

    public static ThemeManager get() {
        return INSTANCE;
    }

    public ThemeState active() {
        return this.active;
    }

    public String activePresetId() {
        return this.activePresetId;
    }

    public List<ThemePreset> builtins() {
        return this.builtins;
    }

    public List<ThemePreset> customs() {
        return Collections.unmodifiableList(this.customs);
    }

    public List<ThemePreset> allPresets() {
        ArrayList<ThemePreset> all = new ArrayList<ThemePreset>(this.builtins.size() + this.customs.size());
        all.addAll(this.builtins);
        all.addAll(this.customs);
        return all;
    }

    public synchronized void applyPreset(String id) {
        ThemePreset preset = this.findPreset(id);
        if (preset == null) {
            return;
        }
        this.active = preset.state().copy();
        this.activePresetId = preset.id();
        this.writeToHud();
    }

    public synchronized void setActive(ThemeState state) {
        if (state == null) {
            return;
        }
        this.active = state.copy();
        this.activePresetId = this.matchPresetId(this.active);
        this.writeToHud();
    }

    public synchronized void mutate(ThemeState state) {
        this.setActive(state);
    }

    public synchronized ThemePreset saveCustom(String name) {
        String n = name == null || name.isBlank() ? this.nextCustomName() : name.trim();
        ThemePreset preset = ThemePreset.custom(n, this.active.copy());
        this.customs.removeIf(p -> !p.builtIn() && p.name().equalsIgnoreCase(n));
        while (this.customs.size() >= 24) {
            this.customs.remove(0);
        }
        this.customs.add(preset);
        this.activePresetId = preset.id();
        this.writeToHud();
        ThemeStorage.saveCustoms(this.customs);
        return preset;
    }

    public synchronized boolean deleteCustom(String id) {
        boolean removed = this.customs.removeIf(p -> !p.builtIn() && p.id().equals(id));
        if (removed) {
            if (id.equals(this.activePresetId)) {
                this.activePresetId = this.matchPresetId(this.active);
            }
            ThemeStorage.saveCustoms(this.customs);
        }
        return removed;
    }

    public synchronized void loadFromHud(Hud hud) {
        if (hud == null) {
            return;
        }
        this.customs.clear();
        this.customs.addAll(ThemeStorage.loadCustoms());
        this.active = ThemeManager.readHudState(hud);
        this.activePresetId = this.matchPresetId(this.active);
        this.loadedFromHud = true;
    }

    public synchronized void writeToHud() {
        Hud hud = Hud.getInstance();
        if (hud == null) {
            return;
        }
        ThemeManager.writeHudState(hud, this.active);
    }

    public boolean isLoadedFromHud() {
        return this.loadedFromHud;
    }

    public ThemePreset findPreset(String id) {
        if (id == null) {
            return null;
        }
        for (ThemePreset p : this.builtins) {
            if (!p.id().equals(id)) continue;
            return p;
        }
        for (ThemePreset p : this.customs) {
            if (!p.id().equals(id)) continue;
            return p;
        }
        return null;
    }

    private String matchPresetId(ThemeState state) {
        for (ThemePreset p : this.allPresets()) {
            if (!p.state().equals(state)) continue;
            return p.id();
        }
        return "";
    }

    private String nextCustomName() {
        String candidate;
        int n = 1;
        block0: while (true) {
            candidate = "\u0421\u0432\u043e\u044f " + n;
            for (ThemePreset p : this.customs) {
                if (!p.name().equalsIgnoreCase(candidate)) continue;
                ++n;
                continue block0;
            }
            break;
        }
        return candidate;
    }

    private static ThemeState readHudState(Hud hud) {
        Color accent = hud.accentSetting().getRawValue();
        Color background = hud.backgroundSetting().getRawValue();
        ThemeStyle style = ThemeStyle.fromHud((String)hud.styleSetting().getValue());
        float opacity = (float)((Double)hud.opacitySetting().getValue() / 100.0);
        float shineIntensity = (float)((Double)hud.shineIntensitySetting().getValue() / 100.0);
        float glowIntensity = (float)((Double)hud.glowIntensitySetting().getValue() / 100.0);
        return new ThemeState(accent, background, Color.WHITE, ThemeState.deriveOutline(accent), style, hud.blurStrengthSetting().getFloat(), opacity, hud.roundingSetting().getFloat(), hud.glassStrengthSetting().getFloat(), hud.glassDistortionSetting().getFloat(), (Boolean)hud.shineSetting().getValue(), shineIntensity, (Boolean)hud.glowSetting().getValue(), hud.glowSizeSetting().getFloat(), glowIntensity);
    }

    private static void writeHudState(Hud hud, ThemeState s) {
        hud.accentSetting().setValue(new Color(s.accent.getRed(), s.accent.getGreen(), s.accent.getBlue(), 255));
        hud.backgroundSetting().setValue(new Color(s.background.getRed(), s.background.getGreen(), s.background.getBlue(), 255));
        hud.styleSetting().setValue(s.style.toHudMode());
        hud.blurStrengthSetting().setValue(Double.valueOf(s.blurRadius));
        hud.opacitySetting().setValue(Double.valueOf(Math.round(s.opacity * 100.0f)));
        hud.roundingSetting().setValue(Double.valueOf(s.rounding));
        hud.glassStrengthSetting().setValue(Double.valueOf(s.glassStrength));
        hud.glassDistortionSetting().setValue(Double.valueOf(s.glassDistortion));
        hud.shineSetting().setValue(s.shine);
        hud.shineIntensitySetting().setValue(Double.valueOf(Math.round(s.shineIntensity * 100.0f)));
        hud.glowSetting().setValue(s.glow);
        hud.glowSizeSetting().setValue(Double.valueOf(s.glowSize));
        hud.glowIntensitySetting().setValue(Double.valueOf(Math.round(s.glowIntensity * 100.0f)));
    }
}

