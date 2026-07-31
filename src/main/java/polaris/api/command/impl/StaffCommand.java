package polaris.api.command.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import polaris.api.command.Command;
import polaris.api.command.helpers.TabCompleteHelper;
import polaris.utils.repository.staff.StaffUtils;

public final class StaffCommand
extends Command {
    public StaffCommand() {
        super("staff", "Manage staff list", new String[0]);
    }

    @Override
    public void execute(String label, String[] args) {
        String action;
        switch (action = args.length > 0 ? args[0].toLowerCase(Locale.ROOT) : "list") {
            case "add": {
                if (args.length < 2) {
                    this.logDirect("Usage: staff add <name>", Formatting.RED);
                    return;
                }
                StaffUtils.addStaffAndSave(args[1]);
                this.logDirect(args[1] + " added to staff.", Formatting.GREEN);
                break;
            }
            case "remove": 
            case "del": 
            case "delete": {
                if (args.length < 2) {
                    this.logDirect("Usage: staff remove <name>", Formatting.RED);
                    return;
                }
                StaffUtils.removeStaffAndSave(args[1]);
                this.logDirect(args[1] + " removed from staff.", Formatting.GREEN);
                break;
            }
            case "clear": {
                int count = StaffUtils.size();
                StaffUtils.clearAndSave();
                this.logDirect("Staff list cleared. Removed: " + count, Formatting.GREEN);
                break;
            }
            case "list": {
                List<String> staff = StaffUtils.getStaffNames();
                if (staff.isEmpty()) {
                    this.logDirect("Staff list is empty.", Formatting.RED);
                    return;
                }
                this.logDirect("Staff (" + staff.size() + "): " + String.join((CharSequence)", ", staff));
                break;
            }
            default: {
                this.logDirect("Usage: staff add/remove/list/clear");
            }
        }
    }

    @Override
    public Stream<String> tabComplete(String label, String[] args) {
        if (args.length == 1) {
            return new TabCompleteHelper().append("add", "remove", "list", "clear").sortAlphabetically().filterPrefix(args[0]).stream();
        }
        if (args.length == 2) {
            String action = args[0].toLowerCase(Locale.ROOT);
            if (action.equals("add")) {
                return new TabCompleteHelper().append(this.getOnlinePlayers().toArray(new String[0])).filterPrefix(args[1]).stream();
            }
            if (action.equals("remove")) {
                return new TabCompleteHelper().append(StaffUtils.getStaffNames().toArray(new String[0])).filterPrefix(args[1]).stream();
            }
        }
        return Stream.empty();
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Manages staff list.", "Usage:", "> staff add <name>", "> staff remove <name>", "> staff list", "> staff clear");
    }

    private List<String> getOnlinePlayers() {
        ArrayList<String> players = new ArrayList<String>();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getNetworkHandler() != null) {
            for (PlayerListEntry info : mc.getNetworkHandler().getPlayerList()) {
                players.add(info.getProfile().name());
            }
        }
        return players;
    }
}

