package polaris.theme;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import polaris.theme.ThemePreset;
import polaris.theme.ThemeState;
import polaris.theme.ThemeStyle;

public final class ThemeStorage {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ThemeStorage() {
    }

    public static Path customsPath() {
        return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve("themes").resolve("customs.json");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<ThemePreset> loadCustoms() {
        Path path = ThemeStorage.customsPath();
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            return List.of();
        }
        try (BufferedReader reader = Files.newBufferedReader(path);){
            JsonObject root = (JsonObject)GSON.fromJson((Reader)reader, JsonObject.class);
            if (root == null || !root.has("presets")) {
                List<ThemePreset> list = List.of();
                return list;
            }
            JsonArray arr = root.getAsJsonArray("presets");
            ArrayList<ThemePreset> out = new ArrayList<ThemePreset>();
            for (JsonElement el : arr) {
                ThemePreset p;
                if (!el.isJsonObject() || (p = ThemeStorage.fromJson(el.getAsJsonObject())) == null) continue;
                out.add(p);
            }
            ArrayList<ThemePreset> arrayList = out;
            return arrayList;
        }
        catch (Exception ignored) {
            return List.of();
        }
    }

    public static void saveCustoms(List<ThemePreset> customs) {
        Path path = ThemeStorage.customsPath();
        try {
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            JsonObject root = new JsonObject();
            JsonArray arr = new JsonArray();
            for (ThemePreset p : customs) {
                if (p == null || p.builtIn()) continue;
                arr.add((JsonElement)ThemeStorage.toJson(p));
            }
            root.add("presets", (JsonElement)arr);
            try (BufferedWriter writer = Files.newBufferedWriter(path, new OpenOption[0]);){
                GSON.toJson((JsonElement)root, (Appendable)writer);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static JsonObject toJson(ThemePreset p) {
        JsonObject o = new JsonObject();
        o.addProperty("id", p.id());
        o.addProperty("name", p.name());
        ThemeState s = p.state();
        o.addProperty("accent", (Number)(s.accent.getRGB() & 0xFFFFFF));
        o.addProperty("background", (Number)(s.background.getRGB() & 0xFFFFFF));
        o.addProperty("style", s.style.name());
        o.addProperty("blurRadius", (Number)Float.valueOf(s.blurRadius));
        o.addProperty("opacity", (Number)Float.valueOf(s.opacity));
        o.addProperty("rounding", (Number)Float.valueOf(s.rounding));
        o.addProperty("glassStrength", (Number)Float.valueOf(s.glassStrength));
        o.addProperty("glassDistortion", (Number)Float.valueOf(s.glassDistortion));
        o.addProperty("shine", Boolean.valueOf(s.shine));
        o.addProperty("shineIntensity", (Number)Float.valueOf(s.shineIntensity));
        o.addProperty("glow", Boolean.valueOf(s.glow));
        o.addProperty("glowSize", (Number)Float.valueOf(s.glowSize));
        o.addProperty("glowIntensity", (Number)Float.valueOf(s.glowIntensity));
        return o;
    }

    private static ThemePreset fromJson(JsonObject o) {
        try {
            String id = o.has("id") ? o.get("id").getAsString() : null;
            String name = o.has("name") ? o.get("name").getAsString() : "Custom";
            Color accent = new Color(o.get("accent").getAsInt() & 0xFFFFFF);
            Color background = new Color(o.get("background").getAsInt() & 0xFFFFFF);
            ThemeStyle style = ThemeStyle.valueOf(o.get("style").getAsString());
            ThemeState state = new ThemeState(accent, background, Color.WHITE, ThemeState.deriveOutline(accent), style, o.get("blurRadius").getAsFloat(), o.get("opacity").getAsFloat(), o.get("rounding").getAsFloat(), o.get("glassStrength").getAsFloat(), o.get("glassDistortion").getAsFloat(), o.get("shine").getAsBoolean(), o.get("shineIntensity").getAsFloat(), o.get("glow").getAsBoolean(), o.get("glowSize").getAsFloat(), o.get("glowIntensity").getAsFloat());
            return new ThemePreset(id, name, false, state);
        }
        catch (Exception e) {
            return null;
        }
    }
}

