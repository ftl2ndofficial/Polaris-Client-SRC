package polaris.utils.player;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalXZ;
import java.util.List;
import java.util.Locale;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public final class BaritoneMovementHelper {
    private BaritoneMovementHelper() {
    }

    public static boolean isAvailable() {
        try {
            return BaritoneAPI.getProvider() != null && BaritoneAPI.getProvider().getPrimaryBaritone() != null;
        }
        catch (Throwable t) {
            return false;
        }
    }

    public static IBaritone getPrimary() {
        try {
            return BaritoneAPI.getProvider().getPrimaryBaritone();
        }
        catch (Throwable t) {
            return null;
        }
    }

    public static boolean isBaritoneActive() {
        return BaritoneMovementHelper.isBaritoneActive(MinecraftClient.getInstance().player);
    }

    public static boolean isBaritoneActive(ClientPlayerEntity player) {
        if (BaritoneMovementHelper.isPathing()) {
            return true;
        }
        return BaritoneMovementHelper.isMovementControlled(player);
    }

    public static boolean isPathing() {
        try {
            IBaritone baritone = BaritoneMovementHelper.getPrimary();
            return baritone != null && baritone.getPathingBehavior() != null && baritone.getPathingBehavior().isPathing();
        }
        catch (Throwable t) {
            return false;
        }
    }

    public static boolean isMovementControlled(ClientPlayerEntity player) {
        if (player == null || player.input == null) {
            return false;
        }
        String inputName = player.input.getClass().getName().toLowerCase(Locale.ROOT);
        return inputName.contains("baritone") || inputName.contains("playermovementinput");
    }

    public static void cancel() {
        try {
            IBaritone baritone = BaritoneMovementHelper.getPrimary();
            if (baritone != null && baritone.getPathingBehavior() != null) {
                baritone.getPathingBehavior().cancelEverything();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean isBusy() {
        if (BaritoneMovementHelper.isPathing()) {
            return true;
        }
        try {
            IBaritone b = BaritoneMovementHelper.getPrimary();
            if (b == null) {
                return false;
            }
            if (b.getBuilderProcess() != null && b.getBuilderProcess().isActive()) {
                return true;
            }
            if (b.getCustomGoalProcess() != null && b.getCustomGoalProcess().isActive()) {
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return BaritoneMovementHelper.isMovementControlled(MinecraftClient.getInstance().player);
    }

    public static boolean startTunnel(float yawDeg, int height, int width, int depth) {
        try {
            IBaritone baritone = BaritoneMovementHelper.getPrimary();
            if (baritone == null) {
                return false;
            }
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player != null) {
                mc.player.setYaw(yawDeg);
                mc.player.setHeadYaw(yawDeg);
                mc.player.bodyYaw = yawDeg;
            }
            BaritoneMovementHelper.cancel();
            height = Math.max(1, Math.min(10, height));
            width = Math.max(1, Math.min(10, width));
            String cmd = depth > 0 ? "tunnel " + height + " " + width + " " + depth : "tunnel " + height + " " + width;
            if (baritone.getCommandManager() != null && baritone.getCommandManager().execute(cmd)) {
                return true;
            }
            return baritone.getCommandManager() != null && baritone.getCommandManager().execute("tunnel");
        }
        catch (Throwable t) {
            return false;
        }
    }

    public static boolean startTunnel(float yawDeg) {
        return BaritoneMovementHelper.startTunnel(yawDeg, 2, 1, 0);
    }

    public static void goNear(BlockPos pos, int range) {
        if (pos == null) {
            return;
        }
        try {
            IBaritone baritone = BaritoneMovementHelper.getPrimary();
            if (baritone == null) {
                return;
            }
            GoalNear goal = new GoalNear(pos, Math.max(0, range));
            baritone.getCustomGoalProcess().setGoalAndPath((Goal)goal);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void goOnBlock(BlockPos pos) {
        BaritoneMovementHelper.goNear(pos, 0);
    }

    public static void goXZ(int x, int z) {
        try {
            IBaritone baritone = BaritoneMovementHelper.getPrimary();
            if (baritone == null) {
                return;
            }
            baritone.getCustomGoalProcess().setGoalAndPath((Goal)new GoalXZ(x, z));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void setAllowSprint(boolean allow) {
        try {
            BaritoneAPI.getSettings().allowSprint.value = allow;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static boolean getAllowSprint() {
        try {
            return Boolean.TRUE.equals(BaritoneAPI.getSettings().allowSprint.value);
        }
        catch (Throwable t) {
            return true;
        }
    }

    public static void applySmoothDigProfile(boolean allowBreak, boolean allowPlace) {
        try {
            Settings s = BaritoneAPI.getSettings();
            BaritoneMovementHelper.setBool(s, "allowBreak", allowBreak);
            BaritoneMovementHelper.setBool(s, "allowPlace", allowPlace);
            BaritoneMovementHelper.setBool(s, "allowParkour", false);
            BaritoneMovementHelper.setBool(s, "allowParkourPlace", false);
            BaritoneMovementHelper.setBool(s, "allowParkourAscend", false);
            BaritoneMovementHelper.setBool(s, "allowDiagonalAscend", true);
            BaritoneMovementHelper.setBool(s, "allowDiagonalDescend", true);
            BaritoneMovementHelper.setBool(s, "allowSprint", true);
            BaritoneMovementHelper.setBool(s, "sprintAscend", true);
            BaritoneMovementHelper.setBool(s, "antiCheatCompatibility", true);
            BaritoneMovementHelper.setBool(s, "chatDebug", false);
            BaritoneMovementHelper.setBool(s, "chatControl", false);
            BaritoneMovementHelper.setBool(s, "freeLook", true);
            BaritoneMovementHelper.setBool(s, "blockFreeLook", false);
            BaritoneMovementHelper.setDouble(s, "blockPlacementPenalty", 2.0);
            BaritoneMovementHelper.setDouble(s, "blockBreakAdditionalPenalty", 1.5);
            BaritoneMovementHelper.setDouble(s, "jumpPenalty", 3.0);
            BaritoneMovementHelper.setDouble(s, "costHeuristic", 3.5);
            BaritoneMovementHelper.setDouble(s, "pathCutoffFactor", 0.92);
            BaritoneMovementHelper.setLong(s, "primaryTimeoutMS", 2500L);
            BaritoneMovementHelper.setLong(s, "failureTimeoutMS", 4000L);
            BaritoneMovementHelper.setInt(s, "maxFallHeightNoWater", 3);
            BaritoneMovementHelper.setInt(s, "planningTickLookahead", 140);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void goForwardXZ(double yawDeg, int distanceBlocks) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            return;
        }
        double rad = Math.toRadians(yawDeg);
        double dx = -Math.sin(rad) * (double)distanceBlocks;
        double dz = Math.cos(rad) * (double)distanceBlocks;
        int tx = (int)Math.floor(mc.player.getX() + dx);
        int tz = (int)Math.floor(mc.player.getZ() + dz);
        BaritoneMovementHelper.goXZ(tx, tz);
    }

    public static void avoidSoftTerrain() {
        String[] soft;
        for (String id : soft = new String[]{"minecraft:dirt", "minecraft:grass_block", "minecraft:dirt_path", "minecraft:coarse_dirt", "minecraft:rooted_dirt", "minecraft:mud", "minecraft:muddy_mangrove_roots", "minecraft:podzol", "minecraft:mycelium", "minecraft:farmland", "minecraft:gravel", "minecraft:sand", "minecraft:red_sand", "minecraft:clay", "minecraft:soul_sand", "minecraft:soul_soil", "minecraft:snow", "minecraft:snow_block", "minecraft:powder_snow", "minecraft:suspicious_sand", "minecraft:suspicious_gravel", "minecraft:pale_moss_block", "minecraft:moss_block"}) {
            BaritoneMovementHelper.addToAvoidBreaking(id);
            BaritoneMovementHelper.addToAvoidWalking(id);
        }
    }

    private static void addToAvoidBreaking(String id) {
        try {
            Settings s = BaritoneAPI.getSettings();
            Object field = s.getClass().getField("blocksToAvoidBreaking").get(s);
            Object value = field.getClass().getField("value").get(field);
            if (value instanceof List) {
                List list;
                List mut = list = (List)value;
                BaritoneMovementHelper.addAvoidEntry(mut, id);
            }
        }
        catch (Throwable ignored) {
            try {
                Settings s = BaritoneAPI.getSettings();
                Object field = s.getClass().getField("blocksToDisallowBreaking").get(s);
                Object value = field.getClass().getField("value").get(field);
                if (value instanceof List) {
                    List list;
                    List mut = list = (List)value;
                    BaritoneMovementHelper.addAvoidEntry(mut, id);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void addToAvoidWalking(String id) {
        try {
            Settings s = BaritoneAPI.getSettings();
            Object field = s.getClass().getField("blocksToAvoid").get(s);
            Object value = field.getClass().getField("value").get(field);
            if (value instanceof List) {
                List list;
                List mut = list = (List)value;
                BaritoneMovementHelper.addAvoidEntry(mut, id);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public static void avoidBreakingEmeraldOre() {
        try {
            Settings s = BaritoneAPI.getSettings();
            Object field = s.getClass().getField("blocksToAvoidBreaking").get(s);
            Object value = field.getClass().getField("value").get(field);
            if (value instanceof List) {
                List list;
                List mut = list = (List)value;
                BaritoneMovementHelper.addAvoidEntry(mut, "minecraft:emerald_ore");
                BaritoneMovementHelper.addAvoidEntry(mut, "minecraft:deepslate_emerald_ore");
            }
        }
        catch (Throwable ignored) {
            try {
                Settings s = BaritoneAPI.getSettings();
                Object field = s.getClass().getField("blocksToDisallowBreaking").get(s);
                Object value = field.getClass().getField("value").get(field);
                if (value instanceof List) {
                    List list;
                    List mut = list = (List)value;
                    BaritoneMovementHelper.addAvoidEntry(mut, "minecraft:emerald_ore");
                    BaritoneMovementHelper.addAvoidEntry(mut, "minecraft:deepslate_emerald_ore");
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static void addAvoidEntry(List<Object> list, String id) {
        if (list == null || id == null) {
            return;
        }
        for (Object o : list) {
            if (o == null || !id.equalsIgnoreCase(String.valueOf(o))) continue;
            return;
        }
        try {
            list.add(id);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setBool(Object settings, String name, boolean value) {
        try {
            Object field = settings.getClass().getField(name).get(settings);
            field.getClass().getField("value").set(field, value);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setDouble(Object settings, String name, double value) {
        try {
            Object field = settings.getClass().getField(name).get(settings);
            field.getClass().getField("value").set(field, value);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setLong(Object settings, String name, long value) {
        try {
            Object field = settings.getClass().getField(name).get(settings);
            field.getClass().getField("value").set(field, value);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void setInt(Object settings, String name, int value) {
        try {
            Object field = settings.getClass().getField(name).get(settings);
            field.getClass().getField("value").set(field, value);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

