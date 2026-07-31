package polaris.utils.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import polaris.api.config.ConfigManager;

public final class RepositoryStorage {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private RepositoryStorage() {
    }

    public static Path root() {
        return ConfigManager.systemDirectory();
    }

    public static List<String> loadStringList(String fileName, String key) {
        ArrayList<String> result = new ArrayList<String>();
        Path file = RepositoryStorage.resolveForRead(fileName);
        if (!Files.exists(file, new LinkOption[0])) {
            return result;
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);){
            JsonObject object = JsonParser.parseReader((Reader)reader).getAsJsonObject();
            JsonArray array = object.has(key) && object.get(key).isJsonArray() ? object.getAsJsonArray(key) : new JsonArray();
            for (JsonElement element : array) {
                if (!element.isJsonPrimitive()) continue;
                result.add(element.getAsString());
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return result;
    }

    public static void saveStringList(String fileName, String key, List<String> values) {
        JsonObject object = new JsonObject();
        JsonArray array = new JsonArray();
        if (values != null) {
            for (String value : values) {
                array.add(value);
            }
        }
        object.add(key, (JsonElement)array);
        RepositoryStorage.write(fileName, object);
    }

    public static JsonObject readObject(String fileName) {
        JsonObject jsonObject;
        block9: {
            Path file = RepositoryStorage.resolveForRead(fileName);
            if (!Files.exists(file, new LinkOption[0])) {
                return new JsonObject();
            }
            BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
            try {
                JsonElement element = JsonParser.parseReader((Reader)reader);
                JsonObject jsonObject2 = jsonObject = element != null && element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
                if (reader == null) break block9;
            }
            catch (Throwable throwable) {
                try {
                    if (reader != null) {
                        try {
                            ((Reader)reader).close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (Exception ignored) {
                    return new JsonObject();
                }
            }
            ((Reader)reader).close();
        }
        return jsonObject;
    }

    public static void write(String fileName, JsonObject object) {
        try {
            Files.createDirectories(RepositoryStorage.root(), new FileAttribute[0]);
            try (BufferedWriter writer = Files.newBufferedWriter(RepositoryStorage.resolveForWrite(fileName), StandardCharsets.UTF_8, new OpenOption[0]);){
                GSON.toJson((JsonElement)object, (Appendable)writer);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static String cataclysmFile(String baseName) {
        String normalized;
        String string = normalized = baseName == null ? "" : baseName.trim();
        if (normalized.endsWith(".polaris")) {
            return normalized;
        }
        int dot = normalized.lastIndexOf(46);
        if (dot >= 0) {
            normalized = normalized.substring(0, dot);
        }
        return normalized + ".polaris";
    }

    private static Path resolveForWrite(String fileName) {
        return RepositoryStorage.root().resolve(RepositoryStorage.cataclysmFile(fileName));
    }

    private static Path resolveForRead(String fileName) {
        Path currentFile = RepositoryStorage.resolveForWrite(fileName);
        if (Files.exists(currentFile, new LinkOption[0])) {
            return currentFile;
        }
        Path legacyFile = RepositoryStorage.root().resolve(fileName);
        if (Files.exists(legacyFile, new LinkOption[0])) {
            return legacyFile;
        }
        Path oldConfigFile = ConfigManager.legacyDirectory().resolve(fileName);
        if (Files.exists(oldConfigFile, new LinkOption[0])) {
            return oldConfigFile;
        }
        Path oldConfigCurrentFile = ConfigManager.legacyDirectory().resolve(RepositoryStorage.cataclysmFile(fileName));
        if (Files.exists(oldConfigCurrentFile, new LinkOption[0])) {
            return oldConfigCurrentFile;
        }
        Path legacyCataclysmExtensionFile = RepositoryStorage.resolveLegacyCataclysmFile(fileName);
        if (Files.exists(legacyCataclysmExtensionFile, new LinkOption[0])) {
            return legacyCataclysmExtensionFile;
        }
        Path oldLegacyCataclysmExtensionFile = ConfigManager.legacyDirectory().resolve(RepositoryStorage.legacyCataclysmFile(fileName));
        if (Files.exists(oldLegacyCataclysmExtensionFile, new LinkOption[0])) {
            return oldLegacyCataclysmExtensionFile;
        }
        return currentFile;
    }

    private static Path resolveLegacyCataclysmFile(String fileName) {
        return RepositoryStorage.root().resolve(RepositoryStorage.legacyCataclysmFile(fileName));
    }

    private static String legacyCataclysmFile(String baseName) {
        String normalized;
        String string = normalized = baseName == null ? "" : baseName.trim();
        if (normalized.endsWith(".cataclysm")) {
            return normalized;
        }
        int dot = normalized.lastIndexOf(46);
        if (dot >= 0) {
            normalized = normalized.substring(0, dot);
        }
        return normalized + ".cataclysm";
    }
}

