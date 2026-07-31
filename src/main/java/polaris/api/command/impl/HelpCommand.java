package polaris.api.command.impl;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.text.HoverEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import polaris.api.command.Command;
import polaris.api.command.CommandManager;
import polaris.api.command.helpers.Paginator;
import polaris.api.command.helpers.TabCompleteHelper;

public final class HelpCommand
extends Command {
    public HelpCommand() {
        super("help", "Shows available commands", new String[0]);
    }

    @Override
    public void execute(String label, String[] args) {
        CommandManager manager = CommandManager.getInstance();
        if (args.length == 0 || this.isInteger(args[0])) {
            int page = args.length > 0 && this.isInteger(args[0]) ? Integer.parseInt(args[0]) : 1;
            List commands = manager.getCommands().stream().filter(command -> !command.hiddenFromHelp()).collect(Collectors.toList());
            Paginator<Command> paginator = new Paginator<Command>(commands);
            paginator.setPage(page);
            paginator.display(() -> {
                this.logDirectRaw(Text.literal((String)HelpCommand.getLine()));
                this.logDirect("Available commands");
                this.logDirectRaw(Text.literal((String)HelpCommand.getLine()));
            }, command -> {
                String fullName = manager.getPrefix() + command.getName();
                MutableText hover = Text.literal((String)fullName).formatted(Formatting.WHITE).append((Text)Text.literal((String)("\n" + command.getShortDesc())).formatted(Formatting.GRAY));
                return Text.literal((String)fullName).formatted(Formatting.WHITE).append((Text)Text.literal((String)(" - " + command.getShortDesc())).formatted(Formatting.GRAY)).styled(style -> style.withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)hover)).withClickEvent((ClickEvent)new ClickEvent.RunCommand(manager.getPrefix() + label + " " + command.getName())));
            }, manager.getPrefix() + label);
            return;
        }
        Command command2 = manager.getCommand(args[0]);
        if (command2 == null) {
            this.logDirect("Command '" + args[0] + "' not found.", Formatting.RED);
            return;
        }
        this.logDirectRaw(Text.literal((String)HelpCommand.getLine()));
        this.logDirect(command2.getName().toUpperCase());
        this.logDirectRaw(Text.literal((String)HelpCommand.getLine()));
        for (String line : command2.getLongDesc()) {
            if (line.isEmpty()) continue;
            this.logDirect(line);
        }
        this.logDirectRaw(Text.literal((String)HelpCommand.getLine()));
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        if (args.length == 1) {
            return new TabCompleteHelper().filterPrefix(args[0]).addCommands(CommandManager.getInstance()).stream();
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Shows command help.", "Usage:", "> help", "> help <command>");
    }

    private boolean isInteger(String value) {
        try {
            Integer.parseInt(value);
            return true;
        }
        catch (NumberFormatException ignored) {
            return false;
        }
    }

    public static String getLine() {
        MinecraftClient mc = MinecraftClient.getInstance();
        int dashCount = mc != null && mc.textRenderer != null ? Math.max(18, Math.min(80, mc.getWindow().getScaledWidth() / Math.max(4, mc.textRenderer.getWidth("-")) / 3)) : 24;
        return "\u0412\u00a78\u0412\u00a7m" + "-".repeat(dashCount);
    }
}

