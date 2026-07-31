package polaris.api.command;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import polaris.api.command.Command;
import polaris.api.command.impl.AiRotationCommand;
import polaris.api.command.impl.BindCommand;
import polaris.api.command.impl.BlockESPCommand;
import polaris.api.command.impl.ConfigCommand;
import polaris.api.command.impl.FriendCommand;
import polaris.api.command.impl.HelpCommand;
import polaris.api.command.impl.MacroCommand;
import polaris.api.command.impl.PrefixCommand;
import polaris.api.command.impl.StaffCommand;
import polaris.api.command.impl.WayCommand;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.ChatEvent;
import polaris.api.events.impl.TabCompleteEvent;
import polaris.utils.repository.RepositoryStorage;
import polaris.utils.string.chat.ChatMessage;

public final class CommandManager {
    private static CommandManager instance;
    private final List<Command> commands = new CopyOnWriteArrayList<Command>();
    private String prefix = ".";

    public CommandManager() {
        instance = this;
    }

    public static CommandManager getInstance() {
        return instance;
    }

    public void init() {
        JsonObject prefixConfig = RepositoryStorage.readObject("prefix.polaris");
        this.prefix = prefixConfig.has("prefix") ? prefixConfig.get("prefix").getAsString() : ".";
        this.registerCommand(new HelpCommand());
        this.registerCommand(new ConfigCommand());
        this.registerCommand(new FriendCommand());
        this.registerCommand(new MacroCommand());
        this.registerCommand(new BindCommand());
        this.registerCommand(new PrefixCommand());
        this.registerCommand(new WayCommand());
        this.registerCommand(new StaffCommand());
        this.registerCommand(new BlockESPCommand());
        this.registerCommand(new AiRotationCommand());
    }

    public void registerCommand(Command command) {
        this.commands.add(command);
    }

    public Command getCommand(String name) {
        return this.commands.stream().filter(command -> command.matches(name)).findFirst().orElse(null);
    }

    public List<Command> getCommands() {
        return new ArrayList<Command>(this.commands);
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix == null || prefix.isBlank() ? "." : prefix;
        JsonObject object = new JsonObject();
        object.addProperty("prefix", this.prefix);
        RepositoryStorage.write("prefix.polaris", object);
    }

    @SubscribeEvent
    private void onChat(ChatEvent event) {
        String msg = event.getMessage();
        if (!msg.startsWith(this.prefix)) {
            return;
        }
        event.cancel();
        String commandStr = msg.substring(this.prefix.length());
        if (commandStr.trim().isEmpty()) {
            this.execute("help");
            return;
        }
        if (!this.execute(commandStr)) {
            this.sendError("Unknown command. Use " + this.prefix + "help.");
        }
    }

    @SubscribeEvent
    private void onTabComplete(TabCompleteEvent event) {
        String eventPrefix = event.getPrefix();
        if (!eventPrefix.startsWith(this.prefix)) {
            return;
        }
        String msg = eventPrefix.substring(this.prefix.length());
        Stream<String> stream = this.tabComplete(msg);
        String[] parts = msg.split(" ", -1);
        if (parts.length <= 1) {
            stream = stream.map(value -> this.prefix + value);
        }
        event.setCompletions((String[])stream.toArray(String[]::new));
    }

    public boolean execute(String input) {
        if (input == null || input.trim().isEmpty()) {
            return this.execute("help");
        }
        String[] parts = input.trim().split("\\s+", 2);
        String commandName = parts[0];
        String[] args = parts.length > 1 ? parts[1].split("\\s+") : new String[]{};
        Command command = this.getCommand(commandName);
        if (command == null) {
            return false;
        }
        try {
            command.execute(commandName, args);
            return true;
        }
        catch (Exception exception) {
            this.sendError("Command error: " + exception.getMessage());
            exception.printStackTrace();
            return true;
        }
    }

    public Stream<String> tabComplete(String input) {
        String[] args;
        if (input == null) {
            input = "";
        }
        if ((args = input.split("\\s+", -1)).length <= 1) {
            String partial = args.length == 0 ? "" : args[0].toLowerCase();
            return this.getCommandSuggestions(partial);
        }
        Command command = this.getCommand(args[0]);
        if (command != null) {
            return command.tabComplete(args[0], Arrays.copyOfRange(args, 1, args.length));
        }
        return Stream.empty();
    }

    private Stream<String> getCommandSuggestions(String partial) {
        LinkedHashSet<String> suggestions = new LinkedHashSet<String>();
        for (Command command : this.commands) {
            if (command.getName().toLowerCase().startsWith(partial)) {
                suggestions.add(command.getName());
            }
            for (String alias : command.getAliases()) {
                if (!alias.toLowerCase().startsWith(partial)) continue;
                suggestions.add(alias);
            }
        }
        return suggestions.stream().sorted();
    }

    public void sendMessage(String message) {
        ChatMessage.brandmessage(message);
    }

    public void sendSuccess(String message) {
        this.sendRaw((Text)ChatMessage.brandmessage().copy().append((Text)Text.literal((String)" -> ").formatted(Formatting.DARK_GRAY)).append((Text)Text.literal((String)message).formatted(Formatting.GREEN)));
    }

    public void sendError(String message) {
        this.sendRaw((Text)ChatMessage.brandmessage().copy().append((Text)Text.literal((String)" -> ").formatted(Formatting.DARK_GRAY)).append((Text)Text.literal((String)message).formatted(Formatting.RED)));
    }

    public void sendRaw(Text text) {
        if (MinecraftClient.getInstance().player != null) {
            MinecraftClient.getInstance().player.sendMessage(text, false);
        }
    }
}

