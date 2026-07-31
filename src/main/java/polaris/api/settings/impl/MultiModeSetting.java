package polaris.api.settings.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;

public class MultiModeSetting
extends Setting<Set<String>> {
    private final List<String> modes;
    private final boolean renderDescription;

    public MultiModeSetting(String name, String description, String[] modes, String ... selected) {
        this(name, description, true, modes, selected);
    }

    public MultiModeSetting(String name, String description, boolean renderDescription, String[] modes, String ... selected) {
        super(name, description, new LinkedHashSet<String>(Arrays.asList(selected)), SettingType.MULTI_MODE);
        this.modes = List.of(modes);
        this.renderDescription = renderDescription;
        this.setValue(new LinkedHashSet<String>(Arrays.asList(selected)));
    }

    public List<String> getModes() {
        return this.modes;
    }

    public boolean shouldRenderDescription() {
        return this.renderDescription;
    }

    public boolean isSelected(String mode) {
        return ((Set)this.getValue()).contains(this.normalizeMode(mode));
    }

    public void setSelected(String mode, boolean selected) {
        LinkedHashSet<String> next = new LinkedHashSet<String>((Collection)this.getValue());
        String normalized = this.normalizeMode(mode);
        if (selected) {
            next.add(normalized);
        } else {
            next.remove(normalized);
        }
        this.setValue(next);
    }

    public int selectedCount() {
        return ((Set)this.getValue()).size();
    }

    @Override
    public JsonElement toJson() {
        JsonArray array = new JsonArray();
        for (String value : (Set)this.getValue()) {
            array.add(value);
        }
        return array;
    }

    @Override
    public void fromJson(JsonElement element) {
        if (element == null || !element.isJsonArray()) {
            return;
        }
        LinkedHashSet<String> next = new LinkedHashSet<String>();
        for (JsonElement item : element.getAsJsonArray()) {
            String mode;
            if (!item.isJsonPrimitive() || (mode = this.normalizeMode(item.getAsString())).isEmpty()) continue;
            next.add(mode);
        }
        this.setValue(next);
    }

    @Override
    protected Set<String> normalize(Set<String> value) {
        LinkedHashSet<String> normalized = new LinkedHashSet<String>();
        if (value == null) {
            return normalized;
        }
        for (String mode : value) {
            String normalizedMode = this.normalizeMode(mode);
            if (normalizedMode.isEmpty()) continue;
            normalized.add(normalizedMode);
        }
        return normalized;
    }

    private String normalizeMode(String value) {
        if (value == null) {
            return "";
        }
        for (String mode : this.modes) {
            if (!mode.equalsIgnoreCase(value)) continue;
            return mode;
        }
        return "";
    }
}

