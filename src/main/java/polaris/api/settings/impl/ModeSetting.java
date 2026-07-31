package polaris.api.settings.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;

public class ModeSetting
extends Setting<String> {
    private final List<String> modes;
    private final boolean renderDescription;
    private final Set<String> warnedUnknown = new HashSet<String>();

    public ModeSetting(String name, String description, String defaultValue, String ... modes) {
        this(name, description, true, defaultValue, modes);
    }

    public ModeSetting(String name, String description, boolean renderDescription, String defaultValue, String ... modes) {
        super(name, description, defaultValue, SettingType.MODE);
        this.modes = List.of(modes);
        this.renderDescription = renderDescription;
        this.setValue(defaultValue);
    }

    public List<String> getModes() {
        return this.modes;
    }

    public boolean shouldRenderDescription() {
        return this.renderDescription;
    }

    public boolean is(String mode) {
        return ((String)this.getValue()).equals(this.normalize(mode));
    }

    public boolean isSelected(String mode) {
        return this.is(mode);
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive((String)this.getValue());
    }

    @Override
    public void fromJson(JsonElement element) {
        if (element != null && element.isJsonPrimitive()) {
            this.setValue(element.getAsString());
        }
    }

    @Override
    protected String normalize(String value) {
        if (this.modes.isEmpty()) {
            return "";
        }
        if (value == null) {
            return this.modes.getFirst();
        }
        for (String mode : this.modes) {
            if (!mode.equalsIgnoreCase(value)) continue;
            return mode;
        }
        if (this.warnedUnknown.add(value)) {
            System.err.println("[Polaris] Unknown mode '" + value + "' for setting '" + this.getName() + "' \u2014 falling back to '" + this.modes.getFirst() + "'. Known modes: " + String.valueOf(this.modes));
        }
        return this.modes.getFirst();
    }
}

