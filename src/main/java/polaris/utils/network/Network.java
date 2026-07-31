package polaris.utils.network;

import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.util.math.MathHelper;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import polaris.mixin.accessor.BossHealthOverlayAccessor;

public final class Network {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private static long lastPvpMs;
    private static long lastTpsPacketNs;
    private static float tps;
    private static String server;

    private Network() {
    }

    public static void tick() {
        server = Network.detectServer();
        Network.updatePvpState();
    }

    public static void handleTimePacket() {
        long now = System.nanoTime();
        if (lastTpsPacketNs != 0L) {
            float raw = 20.0f * (1.0E9f / (float)(now - lastTpsPacketNs));
            tps = MathHelper.clamp((float)raw, (float)0.0f, (float)20.0f);
        }
        lastTpsPacketNs = now;
    }

    public static float getTPS() {
        return tps;
    }

    public static String getServer() {
        server = Network.detectServer();
        return server;
    }

    public static boolean isPvp() {
        Network.updatePvpState();
        return System.currentTimeMillis() - lastPvpMs <= 500L;
    }

    public static boolean isCopyTime() {
        String current = Network.getServer();
        return "CopyTime".equals(current) || "SpookyTime".equals(current) || "FunTime".equals(current);
    }

    public static boolean isFunTime() {
        return "FunTime".equals(Network.getServer());
    }

    public static boolean isReallyWorld() {
        return "ReallyWorld".equals(Network.getServer());
    }

    public static boolean isGulPvP() {
        return "GulPvP".equals(Network.getServer());
    }

    public static boolean isHolyWorld() {
        return "HolyWorld".equals(Network.getServer());
    }

    public static boolean isSpookyTime() {
        return "SpookyTime".equals(Network.getServer());
    }

    public static boolean isVanilla() {
        return "Vanilla".equals(Network.getServer());
    }

    public static float getResolvedHealth(LivingEntity entity, boolean includeAbsorption) {
        if (entity == null) {
            return 0.0f;
        }
        float health = Math.max(0.0f, entity.getHealth());
        return includeAbsorption ? health + Math.max(0.0f, entity.getAbsorptionAmount()) : health;
    }

    public static String formatHealthValue(float hp) {
        if (hp >= 100.0f) {
            return Integer.toString((int)hp);
        }
        if (hp >= 10.0f) {
            return String.format(Locale.ROOT, "%.1f", Float.valueOf(hp));
        }
        return String.format(Locale.ROOT, "%.2f", Float.valueOf(hp));
    }

    public static int getAnarchyMode() {
        if (Network.MC.world == null) {
            return -1;
        }
        Scoreboard scoreboard = Network.MC.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) {
            return -1;
        }
        String header = Network.clean(objective.getDisplayName().getString());
        int fromHeader = Network.extractNumberAfter(header, "#");
        if (fromHeader != -1) {
            return fromHeader;
        }
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            String row = Network.clean(Team.decorateName((AbstractTeam)scoreboard.getScoreHolderTeam(entry.comp_2127()), (Text)entry.name()).getString());
            int value = Network.extractNumberAfter(row, "#");
            if (value == -1) continue;
            return value;
        }
        return -1;
    }

    private static String detectServer() {
        if (MC.getNetworkHandler() == null || MC.getNetworkHandler().getServerInfo() == null) {
            return "Vanilla";
        }
        String address = Network.safeLower(Network.MC.getNetworkHandler().getServerInfo().address);
        String brand = Network.safeLower(MC.getNetworkHandler().getBrand());
        String normalizedBrand = Network.normalizeServerToken(MC.getNetworkHandler().getBrand());
        if (brand.contains("botfilter") || normalizedBrand.contains("botfilter")) {
            return "FunTime";
        }
        if (address.contains("spooky") || address.contains("pookie") || brand.contains("spooky") || brand.contains("pookie") || normalizedBrand.contains("spookycore") || normalizedBrand.contains("spookytime") || normalizedBrand.contains("pookietime")) {
            return "SpookyTime";
        }
        if (address.contains("funtime") || address.contains("skytime") || address.contains("space-times") || address.contains("funsky")) {
            return "CopyTime";
        }
        if (brand.contains("holyworld") || normalizedBrand.contains("holyworld") || brand.contains("vk.com/idwok")) {
            return "HolyWorld";
        }
        if (address.contains("reallyworld")) {
            return "ReallyWorld";
        }
        if (address.contains("gulpvp")) {
            return "GulPvP";
        }
        return "Vanilla";
    }

    private static void updatePvpState() {
        if (Network.MC.inGameHud == null || Network.MC.inGameHud.getBossBarHud() == null) {
            return;
        }
        Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)Network.MC.inGameHud.getBossBarHud()).cataclysm$getEvents();
        for (ClientBossBar event : events.values()) {
            String name = Network.safeLower(event.getName().getString());
            if (!name.contains("pvp") && !name.contains("\u043f\u0432\u043f")) continue;
            lastPvpMs = System.currentTimeMillis();
            return;
        }
    }

    private static int extractNumberAfter(String value, String marker) {
        int markerIndex = value.indexOf(marker);
        if (markerIndex == -1) {
            return -1;
        }
        int start = markerIndex + marker.length();
        StringBuilder digits = new StringBuilder();
        for (int i = start; i < value.length(); ++i) {
            char c = value.charAt(i);
            if (Character.isDigit(c)) {
                digits.append(c);
                continue;
            }
            if (!digits.isEmpty()) break;
        }
        if (digits.isEmpty()) {
            return -1;
        }
        try {
            return Integer.parseInt(digits.toString());
        }
        catch (NumberFormatException ignored) {
            return -1;
        }
    }

    private static String normalizeServerToken(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        StringBuilder out = new StringBuilder(value.length());
        boolean skip = false;
        for (int i = 0; i < value.length(); ++i) {
            char c = value.charAt(i);
            if (skip) {
                skip = false;
                continue;
            }
            if (c == '\u00a7') {
                skip = true;
                continue;
            }
            if (c == '\u00c2' || Character.isWhitespace(c)) continue;
            out.append(Character.toLowerCase(c));
        }
        return out.toString();
    }

    private static String clean(String value) {
        return Network.normalizeServerToken(value).replace('\u00a0', ' ').trim();
    }

    private static String safeLower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }

    static {
        tps = 20.0f;
        server = "Vanilla";
    }
}

