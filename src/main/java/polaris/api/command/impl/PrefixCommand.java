package polaris.api.command.impl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import polaris.api.command.Command;
import polaris.api.command.CommandManager;

public final class PrefixCommand
extends Command {
    public PrefixCommand() {
        super("prefix", "Changes command prefix", new String[0]);
    }

    @Override
    public void execute(String label, String[] args) {
        CommandManager manager = CommandManager.getInstance();
        if (args.length == 0) {
            this.logDirect("Current prefix: " + manager.getPrefix());
            this.logDirect("Usage: prefix set <symbol>");
            return;
        }
        if (!args[0].equalsIgnoreCase("set") || args.length < 2) {
            this.logDirect("Usage: prefix set <symbol>", Formatting.RED);
            return;
        }
        String newPrefix = args[1];
        if (newPrefix.length() > 3 || newPrefix.contains(" ")) {
            this.logDirect("Prefix must be 1-3 chars without spaces.", Formatting.RED);
            return;
        }
        manager.setPrefix(newPrefix);
        this.logDirect("Prefix changed to: " + newPrefix, Formatting.GREEN);
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        if (args.length == 1) {
            return Stream.of("set").filter(value -> value.startsWith(args[0].toLowerCase()));
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
            return Stream.of(".", "!", "$", "#", "-", "/").filter(value -> value.startsWith(args[1]));
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Changes command prefix.", "Usage:", "> prefix", "> prefix set <symbol>");
    }
}

