package polaris.api.command.impl;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import polaris.api.command.Command;
import polaris.api.config.ConfigManager;
import polaris.manager.Manager;
import polaris.utils.repository.RepositoryStorage;

public final class ConfigCommand
extends Command {
    public ConfigCommand() {
        super("config", "Configuration management", "cfg");
    }

    @Override
    public void execute(String label, String[] args) {
        String action;
        switch (action = args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : "save") {
            case "save": {
                if (Manager.getInstance() != null && Manager.getInstance().getConfigManager() != null) {
                    Manager.getInstance().getConfigManager().saveAll();
                }
                this.logDirect("Config saved.", Formatting.GREEN);
                break;
            }
            case "dir": {
                try {
                    this.openDirectory(ConfigManager.userConfigDirectory());
                    this.logDirect("Config folder opened.", Formatting.GREEN);
                }
                catch (IOException exception) {
                    this.logDirect("Failed to open config folder: " + exception.getMessage(), Formatting.RED);
                }
                break;
            }
            case "system": {
                try {
                    this.openDirectory(RepositoryStorage.root());
                    this.logDirect("System folder opened.", Formatting.GREEN);
                }
                catch (IOException exception) {
                    this.logDirect("Failed to open system folder: " + exception.getMessage(), Formatting.RED);
                }
                break;
            }
            default: {
                this.logDirect("Usage: config save | config dir | config system");
            }
        }
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        return args.length == 1 ? Stream.of("save", "dir", "system").filter(value -> value.startsWith(args[0].toLowerCase())) : Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Saves current config or opens config directories.", "Usage:", "> config save", "> config dir", "> config system");
    }

    private void openDirectory(Path directory) throws IOException {
        String os = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        ProcessBuilder builder = os.contains("win") ? new ProcessBuilder("explorer.exe", directory.toAbsolutePath().toString()) : (os.contains("mac") ? new ProcessBuilder("open", directory.toAbsolutePath().toString()) : new ProcessBuilder("xdg-open", directory.toAbsolutePath().toString()));
        builder.start();
    }
}

