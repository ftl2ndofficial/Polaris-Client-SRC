package polaris.api.command.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import polaris.IMinecraft;
import polaris.api.command.Command;
import polaris.api.command.helpers.TabCompleteHelper;
import polaris.utils.repository.way.Way;
import polaris.utils.repository.way.WayRepository;

public final class WayCommand
extends Command
implements IMinecraft {
    public WayCommand() {
        super("way", "\u0423\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 \u0442\u043e\u0447\u043a\u0430\u043c\u0438", "waypoint", "wp");
    }

    @Override
    public void execute(String label, String[] args) {
        String action;
        if (WayCommand.mc.player == null) {
            this.logDirect("\u0418\u0433\u0440\u043e\u043a \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d.", Formatting.RED);
            return;
        }
        WayRepository repository = WayRepository.getInstance();
        switch (action = args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : "list") {
            case "add": {
                this.addWaypoint(repository, args);
                break;
            }
            case "remove": 
            case "del": 
            case "delete": {
                this.removeWaypoint(repository, args);
                break;
            }
            case "clear": {
                this.clearCurrentServer(repository);
                break;
            }
            case "clearall": {
                int count = repository.size();
                repository.clearListAndSave();
                this.logDirect("\u0423\u0434\u0430\u043b\u0435\u043d\u044b \u0432\u0441\u0435 \u0442\u043e\u0447\u043a\u0438: " + count, Formatting.GREEN);
                break;
            }
            case "list": {
                this.listWaypoints(repository);
                break;
            }
            default: {
                this.logDirect("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: .way add/remove/list/clear/clearall");
            }
        }
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        String action;
        WayRepository repository = WayRepository.getInstance();
        if (args.length == 1) {
            return new TabCompleteHelper().append("add", "remove", "list", "clear", "clearall").sortAlphabetically().filterPrefix(args[0]).stream();
        }
        String string = action = args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : "";
        if (args.length == 2 && action.equals("add")) {
            return new TabCompleteHelper().append("\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435").filterPrefix(args[1]).stream();
        }
        if (args.length == 2 && this.isRemoveAction(action)) {
            return new TabCompleteHelper().append(repository.getWayNamesForServer(repository.getCurrentServer()).toArray(new String[0])).filterPrefix(args[1]).stream();
        }
        if (action.equals("add") && args.length >= 3 && args.length <= 5) {
            return this.coordinateSuggestions(args.length, args[args.length - 1]);
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("\u0423\u043f\u0440\u0430\u0432\u043b\u044f\u0435\u0442 \u0441\u0435\u0440\u0432\u0435\u0440\u043d\u044b\u043c\u0438 \u0442\u043e\u0447\u043a\u0430\u043c\u0438.", "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435:", "> way add <\u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435> [x y z]", "> way remove <\u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435>", "> way list", "> way clear");
    }

    private void addWaypoint(WayRepository repository, String[] args) {
        if (args.length < 2) {
            this.logDirect("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: .way add <\u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435> [x y z]", Formatting.RED);
            return;
        }
        if (args.length != 2 && args.length != 5) {
            this.logDirect("\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b \u0443\u043a\u0430\u0437\u044b\u0432\u0430\u044e\u0442\u0441\u044f \u043f\u043e\u043b\u043d\u043e\u0441\u0442\u044c\u044e: x y z.", Formatting.RED);
            return;
        }
        String server = repository.getCurrentServer();
        if (server.isBlank()) {
            this.logDirect("\u0422\u043e\u0447\u043a\u0443 \u043c\u043e\u0436\u043d\u043e \u043f\u043e\u0441\u0442\u0430\u0432\u0438\u0442\u044c \u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0435.", Formatting.RED);
            return;
        }
        String name = args[1];
        if (repository.hasWay(name, server)) {
            this.logDirect("\u0422\u043e\u0447\u043a\u0430 \u0441 \u0442\u0430\u043a\u0438\u043c \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435\u043c \u0443\u0436\u0435 \u0435\u0441\u0442\u044c \u043d\u0430 \u044d\u0442\u043e\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0435.", Formatting.RED);
            return;
        }
        BlockPos pos = WayCommand.mc.player.getBlockPos();
        if (args.length == 5) {
            try {
                pos = new BlockPos(Integer.parseInt(args[2]), Integer.parseInt(args[3]), Integer.parseInt(args[4]));
            }
            catch (NumberFormatException exception) {
                this.logDirect("\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0435 \u043a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b.", Formatting.RED);
                return;
            }
        }
        repository.addWayAndSave(name, pos, server);
        this.logDirect("\u0422\u043e\u0447\u043a\u0430 " + name + " \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d\u0430: " + pos.getX() + " " + pos.getY() + " " + pos.getZ(), Formatting.GREEN);
    }

    private void removeWaypoint(WayRepository repository, String[] args) {
        if (args.length < 2) {
            this.logDirect("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: .way remove <\u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435>", Formatting.RED);
            return;
        }
        String server = repository.getCurrentServer();
        if (server.isBlank()) {
            this.logDirect("\u0422\u043e\u0447\u043a\u0438 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u044b \u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0435.", Formatting.RED);
            return;
        }
        String name = args[1];
        if (!repository.hasWay(name, server)) {
            this.logDirect("\u0422\u0430\u043a\u043e\u0439 \u0442\u043e\u0447\u043a\u0438 \u043d\u0430 \u044d\u0442\u043e\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0435 \u043d\u0435\u0442.", Formatting.RED);
            return;
        }
        repository.deleteWayAndSave(name, server);
        this.logDirect("\u0422\u043e\u0447\u043a\u0430 " + name + " \u0443\u0434\u0430\u043b\u0435\u043d\u0430.", Formatting.GREEN);
    }

    private void clearCurrentServer(WayRepository repository) {
        String server = repository.getCurrentServer();
        if (server.isBlank()) {
            this.logDirect("\u0422\u043e\u0447\u043a\u0438 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u044b \u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0435.", Formatting.RED);
            return;
        }
        int removed = repository.clearServerAndSave(server);
        this.logDirect("\u0423\u0434\u0430\u043b\u0435\u043d\u043e \u0442\u043e\u0447\u0435\u043a \u043d\u0430 \u044d\u0442\u043e\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0435: " + removed, Formatting.GREEN);
    }

    private void listWaypoints(WayRepository repository) {
        String server = repository.getCurrentServer();
        if (server.isBlank()) {
            this.logDirect("\u0422\u043e\u0447\u043a\u0438 \u0434\u043e\u0441\u0442\u0443\u043f\u043d\u044b \u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0435.", Formatting.RED);
            return;
        }
        List<Way> ways = repository.getWaysForServer(server);
        if (ways.isEmpty()) {
            this.logDirect("\u041d\u0430 \u044d\u0442\u043e\u043c \u0441\u0435\u0440\u0432\u0435\u0440\u0435 \u0442\u043e\u0447\u0435\u043a \u043d\u0435\u0442.", Formatting.RED);
            return;
        }
        for (Way way : ways) {
            BlockPos pos = way.pos();
            this.logDirect("\u0412\u00a7f" + way.name() + " \u0412\u00a78[" + pos.getX() + " " + pos.getY() + " " + pos.getZ() + "]");
        }
    }

    private Stream<String> coordinateSuggestions(int argCount, String prefix) {
        BlockPos pos;
        TabCompleteHelper helper = new TabCompleteHelper();
        BlockPos blockPos2 = pos = WayCommand.mc.player == null ? BlockPos.ORIGIN : WayCommand.mc.player.getBlockPos();
        if (argCount == 3) {
            helper.append(String.valueOf(pos.getX()), "x");
        } else if (argCount == 4) {
            helper.append(String.valueOf(pos.getY()), "y");
        } else if (argCount == 5) {
            helper.append(String.valueOf(pos.getZ()), "z");
        }
        return helper.filterPrefix(prefix).stream();
    }

    private boolean isRemoveAction(String action) {
        return action.equals("remove") || action.equals("del") || action.equals("delete");
    }
}

