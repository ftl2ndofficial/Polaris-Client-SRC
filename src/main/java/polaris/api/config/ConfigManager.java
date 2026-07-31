package polaris.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import polaris.api.config.ModuleConfigStorage;
import polaris.api.config.exception.ConfigException;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.visual.Hud;
import polaris.theme.ThemeManager;

public final class ConfigManager {
    public static final String ROOT_FOLDER = "Polaris";
    public static final String USER_CONFIG_FOLDER = "config";
    public static final String SYSTEM_FOLDER = "system";
    public static final String CONFIG_EXTENSION = ".polaris";
    private static final long AUTO_SAVE_DELAY_MS = 1000L;
    private static final long AUTO_SAVE_RETRY_DELAY_MS = 5000L;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private final Path systemDirectory = ConfigManager.systemDirectory();
    private final Path modulesFile = this.systemDirectory.resolve("modules.polaris");
    private final ModuleConfigStorage moduleStorage;
    private boolean dirty;
    private long dirtySince;

    public ConfigManager(ModuleManager moduleManager) {
        this.moduleStorage = new ModuleConfigStorage(moduleManager);
    }

    public static Path rootDirectory() {
        return FabricLoader.getInstance().getGameDir().resolve(ROOT_FOLDER);
    }

    public static Path userConfigDirectory() {
        return ConfigManager.rootDirectory().resolve(USER_CONFIG_FOLDER);
    }

    public static Path systemDirectory() {
        return ConfigManager.rootDirectory().resolve(SYSTEM_FOLDER);
    }

    public static Path legacyDirectory() {
        return FabricLoader.getInstance().getConfigDir().resolve("cataclysm");
    }

    public void init() {
        try {
            Files.createDirectories(ConfigManager.userConfigDirectory(), new FileAttribute[0]);
            Files.createDirectories(this.systemDirectory, new FileAttribute[0]);
        }
        catch (IOException exception) {
            throw new ConfigException("Failed to create config directories under: " + String.valueOf(ConfigManager.rootDirectory()), exception);
        }
    }

    public void loadAll() {
        this.loadModules();
        try {
            Hud hud = Hud.getInstance();
            if (hud != null) {
                ThemeManager.get().loadFromHud(hud);
            }
        }
        catch (Throwable throwable) {
            System.err.println("[Polaris] Failed to rebuild theme from HUD settings: " + String.valueOf(throwable));
            throwable.printStackTrace();
        }
        this.dirty = false;
    }

    public void saveAll() {
        this.saveModules();
        this.dirty = false;
    }

    public List<String> listUserConfigs() {
        try {
            Files.createDirectories(ConfigManager.userConfigDirectory(), new FileAttribute[0]);
            ArrayList<String> result = new ArrayList<String>();
            try (Stream<Path> paths = Files.list(ConfigManager.userConfigDirectory());){
                paths.filter(x$0 -> Files.isRegularFile(x$0, new LinkOption[0])).map(Path::getFileName).map(Path::toString).filter(name -> name.endsWith(CONFIG_EXTENSION)).map(name -> name.substring(0, name.length() - CONFIG_EXTENSION.length())).sorted(String.CASE_INSENSITIVE_ORDER).forEach(result::add);
            }
            return result;
        }
        catch (IOException exception) {
            return List.of();
        }
    }

    public boolean savePreset(String name) {
        String normalized = this.normalizePresetName(name);
        if (normalized == null) {
            return false;
        }
        this.saveAll();
        Path target = ConfigManager.userConfigDirectory().resolve(normalized + CONFIG_EXTENSION);
        try {
            Files.createDirectories(ConfigManager.userConfigDirectory(), new FileAttribute[0]);
            Files.copy(this.modulesFile, target, StandardCopyOption.REPLACE_EXISTING);
            return true;
        }
        catch (IOException exception) {
            return false;
        }
    }

    public boolean loadPreset(String name) {
        String normalized = this.normalizePresetName(name);
        if (normalized == null) {
            return false;
        }
        Path source = ConfigManager.userConfigDirectory().resolve(normalized + CONFIG_EXTENSION);
        if (!Files.exists(source, new LinkOption[0])) {
            return false;
        }
        try {
            Files.createDirectories(this.systemDirectory, new FileAttribute[0]);
            Files.copy(source, this.modulesFile, StandardCopyOption.REPLACE_EXISTING);
            this.loadAll();
            return true;
        }
        catch (IOException exception) {
            return false;
        }
    }

    public boolean deletePreset(String name) {
        String normalized = this.normalizePresetName(name);
        if (normalized == null) {
            return false;
        }
        Path source = ConfigManager.userConfigDirectory().resolve(normalized + CONFIG_EXTENSION);
        try {
            return Files.deleteIfExists(source);
        }
        catch (IOException exception) {
            return false;
        }
    }

    private String normalizePresetName(String name) {
        if (name == null) {
            return null;
        }
        String normalized = name.trim();
        if (normalized.isEmpty()) {
            return null;
        }
        return (normalized = normalized.replaceAll("[\\\\/:*?\"<>|]", "_")).isEmpty() ? null : normalized;
    }

    public void markDirty() {
        if (!this.dirty) {
            this.dirtySince = System.currentTimeMillis();
        }
        this.dirty = true;
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        if (this.dirty && System.currentTimeMillis() - this.dirtySince >= 1000L) {
            try {
                this.saveAll();
            }
            catch (Exception exception) {
                this.dirtySince = System.currentTimeMillis() + 5000L - 1000L;
                System.err.println("[Polaris] Auto-save failed, retrying in 5s: " + exception.getMessage());
                exception.printStackTrace();
            }
        }
    }

    private void loadModules() {
        Path file = this.resolveModulesFileForRead();
        if (!Files.exists(file, new LinkOption[0])) {
            this.saveModules();
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);){
            JsonObject root = JsonParser.parseReader((Reader)reader).getAsJsonObject();
            this.moduleStorage.load(root);
        }
        catch (Exception exception) {
            System.err.println("[Polaris] Failed to load module config (" + String.valueOf(file) + "): " + exception.getMessage());
            exception.printStackTrace();
        }
    }

    private void saveModules() {
        try {
            Files.createDirectories(this.systemDirectory, new FileAttribute[0]);
            Path temporary = this.modulesFile.resolveSibling(String.valueOf(this.modulesFile.getFileName()) + ".tmp");
            try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8, new OpenOption[0]);){
                this.gson.toJson((JsonElement)this.moduleStorage.save(), (Appendable)writer);
            }
            try {
                Files.move(temporary, this.modulesFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporary, this.modulesFile, StandardCopyOption.REPLACE_EXISTING);
            }
        }
        catch (IOException exception) {
            throw new ConfigException("Failed to save module config: " + String.valueOf(this.modulesFile), exception);
        }
    }

    private Path resolveModulesFileForRead() {
        if (Files.exists(this.modulesFile, new LinkOption[0])) {
            return this.modulesFile;
        }
        Path legacyJson = ConfigManager.legacyDirectory().resolve("modules.json");
        if (Files.exists(legacyJson, new LinkOption[0])) {
            return legacyJson;
        }
        return this.modulesFile;
    }
}

