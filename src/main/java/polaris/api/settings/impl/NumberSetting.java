package polaris.api.settings.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.math.RoundingMode;
import polaris.api.settings.Setting;
import polaris.api.settings.SettingType;

public class NumberSetting
extends Setting<Double> {
    private final double min;
    private final double max;
    private final double step;

    public NumberSetting(String name, String description, double defaultValue, double min, double max, double step) {
        super(name, description, defaultValue, SettingType.NUMBER);
        this.min = min;
        this.max = max;
        this.step = step <= 0.0 ? 0.1 : step;
        this.setValue(defaultValue);
    }

    public double getMin() {
        return this.min;
    }

    public double getMax() {
        return this.max;
    }

    public double getStep() {
        return this.step;
    }

    public float getFloat() {
        return ((Double)this.getValue()).floatValue();
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive((Number)this.getValue());
    }

    @Override
    public void fromJson(JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        try {
            if (element.isJsonObject()) {
                JsonObject object = element.getAsJsonObject();
                if (object.has("value")) {
                    this.parseAndSet(object.get("value"));
                }
                return;
            }
            this.parseAndSet(element);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void parseAndSet(JsonElement element) {
        if (element == null || !element.isJsonPrimitive()) {
            return;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            this.setValue(primitive.getAsDouble());
            return;
        }
        if (primitive.isString()) {
            String raw = primitive.getAsString().trim();
            if (raw.isEmpty()) {
                return;
            }
            if ("true".equalsIgnoreCase(raw) || "false".equalsIgnoreCase(raw)) {
                return;
            }
            this.setValue(Double.parseDouble(raw));
        }
    }

    @Override
    protected Double normalize(Double value) {
        double safeValue = value == null ? this.min : value;
        double clamped = Math.max(this.min, Math.min(this.max, safeValue));
        double snapped = this.min + (double)Math.round((clamped - this.min) / this.step) * this.step;
        return NumberSetting.stripResidue(Math.max(this.min, Math.min(this.max, snapped)));
    }

    private static double stripResidue(double value) {
        if (!Double.isFinite(value)) {
            return value;
        }
        return BigDecimal.valueOf(value).setScale(9, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
    }
}

