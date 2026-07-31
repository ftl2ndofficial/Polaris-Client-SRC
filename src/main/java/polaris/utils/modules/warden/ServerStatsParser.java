package polaris.utils.modules.warden;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import polaris.utils.network.Network;

public final class ServerStatsParser {
    public static final ServerStatsParser INSTANCE = new ServerStatsParser();
    private static final Pattern PATTERN = Pattern.compile("(?iu)(?:\u0430\u043d\u0430\u0440\u0445(?:\u0438\u044f|\u0438\u0438)?|anarchy|an)\\s*[-:#\u2116]?\\s*(\\d{1,5})");
    private static final Pattern PATTERN_2 = Pattern.compile("([a-zA-Z0-9_]{3,16})");
    private static final Pattern PATTERN_3 = Pattern.compile("\u041c\u043e\u043d\u0435\u0442:\\s*(.+)");
    private static final Pattern PATTERN_4 = Pattern.compile("\u0422\u043e\u043a\u0435\u043d\u043e\u0432:\\s*(\\d+)");
    private static final Pattern PATTERN_5 = Pattern.compile("\u0420\u0430\u043d\u0433:\\s*(.+)");
    private static final Pattern PATTERN_6 = Pattern.compile("\u0423\u0431\u0438\u0439\u0441\u0442\u0432:\\s*(\\d+)");
    private static final Pattern PATTERN_7 = Pattern.compile("\u0421\u043c\u0435\u0440\u0442\u0435\u0439:\\s*(\\d+)");
    private static final Pattern PATTERN_8 = Pattern.compile("\u041d\u0430\u0438\u0433\u0440\u0430\u043d\u043e:\\s*(.+)");
    public static String nA = "N/A";
    private String nA2 = "N/A";
    private String nA3 = "N/A";
    private String nA4 = "N/A";
    private String text0 = "0";
    private String text02 = "0";
    private String text03 = "0";
    private String text04 = "0";
    private String text05 = "0";
    private long timestamp;

    private ServerStatsParser() {
    }

    public void invoke(long l) {
        long now = System.currentTimeMillis();
        if (now - this.timestamp >= l) {
            this.timestamp = now;
            this.invoke2();
        }
    }

    public void invoke2() {
        MinecraftClient client = MinecraftClient.getInstance();
        this.nA2 = "N/A";
        this.text0 = "0";
        this.text02 = "0";
        this.text03 = "0";
        this.text04 = "0";
        this.text05 = "0";
        try {
            int an = Network.getAnarchyMode();
            if (an > 0) {
                this.nA2 = Integer.toString(an);
            }
        }
        catch (Throwable an) {
            // empty catch block
        }
        if (client.world == null || client.player == null) {
            return;
        }
        Scoreboard scoreboard = client.world.getScoreboard();
        ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) {
            return;
        }
        String header = objective.getDisplayName().getString();
        Matcher matcher = PATTERN.matcher(this.strip(header));
        if (matcher.find()) {
            this.nA2 = matcher.group(1);
        }
        List<String> lines = this.resolve(scoreboard, objective);
        for (int i = 0; i < lines.size(); ++i) {
            Matcher mPlay;
            Matcher mDeath;
            Matcher mKill;
            Matcher mTok;
            Matcher mCoins;
            Matcher mRank;
            Matcher m3;
            Matcher m2;
            String text2 = lines.get(i);
            String text3 = this.strip(text2);
            if ("N/A".equals(this.nA2) && (m2 = PATTERN.matcher(text3)).find()) {
                this.nA2 = m2.group(1);
            }
            if (i < 5 && !text3.contains(":") && !text3.contains("=") && !text3.trim().isEmpty() && (m3 = PATTERN_2.matcher(text3)).find()) {
                nA = this.nA3 = m3.group(1);
            }
            if ((mRank = PATTERN_5.matcher(text3)).find()) {
                this.nA4 = mRank.group(1).trim();
            }
            if ((mCoins = PATTERN_3.matcher(text3)).find()) {
                this.text0 = mCoins.group(1).replaceAll("[^0-9]", "");
            }
            if ((mTok = PATTERN_4.matcher(text3)).find()) {
                this.text02 = mTok.group(1);
            }
            if ((mKill = PATTERN_6.matcher(text3)).find()) {
                this.text03 = mKill.group(1);
            }
            if ((mDeath = PATTERN_7.matcher(text3)).find()) {
                this.text04 = mDeath.group(1);
            }
            if (!(mPlay = PATTERN_8.matcher(text3)).find()) continue;
            this.text05 = mPlay.group(1);
        }
    }

    private List<String> resolve(Scoreboard scoreboard, ScoreboardObjective objective) {
        ArrayList<String> out = new ArrayList<String>();
        Collection entries = scoreboard.getScoreboardEntries(objective);
        ArrayList<ScoreboardEntry> sorted = new ArrayList<ScoreboardEntry>(entries);
        sorted.sort(Comparator.comparingInt(ScoreboardEntry::comp_2128).reversed());
        int limit = Math.min(sorted.size(), 15);
        for (int i = 0; i < limit; ++i) {
            ScoreboardEntry entry = (ScoreboardEntry)sorted.get(i);
            Team team = scoreboard.getScoreHolderTeam(entry.comp_2127());
            out.add(Team.decorateName((AbstractTeam)team, (Text)Text.literal((String)entry.comp_2127())).getString());
        }
        return out;
    }

    private String strip(String string) {
        return string == null ? "" : string.replaceAll("(?i)\u00a7[0-9a-fk-or]", "").trim();
    }

    public static boolean check() {
        return Network.isPvp();
    }

    public String getNA2() {
        return this.nA2;
    }

    public String getNA3() {
        return this.nA3;
    }

    public String getNA4() {
        return this.nA4;
    }

    public String getText0() {
        return this.text0;
    }

    public String getText02() {
        return this.text02;
    }

    public String getText03() {
        return this.text03;
    }

    public String getText04() {
        return this.text04;
    }

    public String getText05() {
        return this.text05;
    }

    public long getTimestamp() {
        return this.timestamp;
    }
}

