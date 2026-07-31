package polaris.api.settings.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import polaris.api.drag.impl.HudTheme;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;

public class ColorSetting
extends Setting<Color> {
    private boolean syncTheme = false;

    public ColorSetting(String name, String description, Color defaultValue) {
        super(name, description, defaultValue, SettingType.COLOR);
    }

    public boolean isSyncTheme() {
        return this.syncTheme;
    }

    public void setSyncTheme(boolean syncTheme) {
        if (this.syncTheme == syncTheme) {
            return;
        }
        this.syncTheme = syncTheme;
        this.fireChanged();
    }

    public Color getRawValue() {
        return (Color)super.getValue();
    }

    @Override
    public Color getValue() {
        if (this.syncTheme) {
            try {
                int rgb = HudTheme.current().accentColorRgb;
                int alpha = ((Color)super.getValue()).getAlpha();
                return new Color(rgb >> 16 & 0xFF, rgb >> 8 & 0xFF, rgb & 0xFF, alpha);
            }
            catch (Throwable ignored) {
                return (Color)super.getValue();
            }
        }
        return (Color)super.getValue();
    }

    @Override
    public JsonElement toJson() {
        Color color = (Color)super.getValue();
        JsonObject object = new JsonObject();
        object.addProperty("red", (Number)color.getRed());
        object.addProperty("green", (Number)color.getGreen());
        object.addProperty("blue", (Number)color.getBlue());
        object.addProperty("alpha", (Number)color.getAlpha());
        object.addProperty("rgba", (Number)color.getRGB());
        object.addProperty("syncTheme", Boolean.valueOf(this.syncTheme));
        return object;
    }

    @Override
    public void fromJson(JsonElement element) {
        if (element == null || !element.isJsonObject()) {
            return;
        }
        JsonObject object = element.getAsJsonObject();
        if (object.has("syncTheme")) {
            this.syncTheme = object.get("syncTheme").getAsBoolean();
        }
        if (object.has("rgba")) {
            this.setValue(new Color(object.get("rgba").getAsInt(), true));
            return;
        }
        int red = object.has("red") ? object.get("red").getAsInt() : ((Color)super.getValue()).getRed();
        int green = object.has("green") ? object.get("green").getAsInt() : ((Color)super.getValue()).getGreen();
        int blue = object.has("blue") ? object.get("blue").getAsInt() : ((Color)super.getValue()).getBlue();
        int alpha = object.has("alpha") ? object.get("alpha").getAsInt() : ((Color)super.getValue()).getAlpha();
        this.setValue(new Color(this.clamp(red), this.clamp(green), this.clamp(blue), this.clamp(alpha)));
    }

    @Override
    protected Color normalize(Color value) {
        return value == null ? new Color(255, 255, 255, 255) : value;
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}

