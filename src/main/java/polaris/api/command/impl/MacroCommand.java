package polaris.api.command.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import polaris.api.command.Command;
import polaris.api.command.helpers.TabCompleteHelper;
import polaris.utils.repository.macro.Macro;
import polaris.utils.repository.macro.MacroRepository;
import polaris.utils.string.KeyHelper;

public final class MacroCommand
extends Command {
    public MacroCommand() {
        super("macro", "Manage macros", new String[0]);
    }

    @Override
    public void execute(String label, String[] args) {
        String action;
        MacroRepository repository = MacroRepository.getInstance();
        switch (action = args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : "list") {
            case "add": {
                if (args.length < 4) {
                    this.logDirect("Usage: macro add <key> <name> <message>", Formatting.RED);
                    return;
                }
                int key = KeyHelper.getKeyCode(args[1]);
                if (key < 0) {
                    this.logDirect("Unknown key: " + args[1], Formatting.RED);
                    return;
                }
                String name = args[2];
                String message = String.join((CharSequence)" ", Arrays.copyOfRange(args, 3, args.length));
                repository.addMacroAndSave(name, message, key);
                this.logDirect("Macro " + name + " added.", Formatting.GREEN);
                break;
            }
            case "remove": 
            case "del": 
            case "delete": {
                if (args.length < 2) {
                    this.logDirect("Usage: macro remove <name>", Formatting.RED);
                    return;
                }
                repository.deleteMacroAndSave(args[1]);
                this.logDirect("Macro " + args[1] + " removed.", Formatting.GREEN);
                break;
            }
            case "clear": {
                int count = repository.size();
                repository.clearListAndSave();
                this.logDirect("Macros cleared. Removed: " + count, Formatting.GREEN);
                break;
            }
            case "list": {
                if (repository.getMacroList().isEmpty()) {
                    this.logDirect("Macro list is empty.", Formatting.RED);
                    return;
                }
                for (Macro macro : repository.getMacroList()) {
                    this.logDirect("\u0412\u00a7f" + macro.name() + " \u0412\u00a78[" + KeyHelper.getKeyName(macro.key()) + "] \u0412\u00a77" + macro.message());
                }
                break;
            }
            default: {
                this.logDirect("Usage: macro add/remove/list/clear");
            }
        }
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        if (args.length == 1) {
            return new TabCompleteHelper().append("add", "remove", "list", "clear").sortAlphabetically().filterPrefix(args[0]).stream();
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("add")) {
            return new TabCompleteHelper().append(KeyHelper.getAllKeyNames()).filterPrefix(args[1]).stream();
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("remove")) {
            return new TabCompleteHelper().append(MacroRepository.getInstance().getMacroNames().toArray(new String[0])).filterPrefix(args[1]).stream();
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Manages macros.", "Usage:", "> macro add <key> <name> <message>", "> macro remove <name>", "> macro list", "> macro clear");
    }
}

