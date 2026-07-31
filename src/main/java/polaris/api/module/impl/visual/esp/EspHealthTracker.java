package polaris.api.module.impl.visual.esp;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;

public final class EspHealthTracker {
    private static final long SERVER_HEALTH_TIMEOUT_MS = 3000L;
    private static final Pattern HEALTH_NUMBER_PATTERN = Pattern.compile("\\d+(?:[.,]\\d+)?");
    private final Map<UUID, ServerHealth> serverHealthByPlayer = new HashMap<UUID, ServerHealth>();

    public void clear() {
        this.serverHealthByPlayer.clear();
    }

    public void prune() {
        long now = System.currentTimeMillis();
        this.serverHealthByPlayer.entrySet().removeIf(entry -> now - ((ServerHealth)entry.getValue()).timestampMs() > 3000L);
    }

    public void capture(Entity entity, Text scoreText) {
        if (!(entity instanceof PlayerEntity)) {
            return;
        }
        PlayerEntity player = (PlayerEntity)entity;
        if (scoreText == null) {
            this.serverHealthByPlayer.remove(player.getUuid());
            return;
        }
        Float health = this.parseServerHealth(scoreText.getString());
        if (health != null) {
            this.serverHealthByPlayer.put(player.getUuid(), new ServerHealth(health.floatValue(), System.currentTimeMillis()));
        }
    }

    public float resolveDisplayHealth(LivingEntity entity) {
        return this.resolveDisplayHealth(entity, true);
    }

    public float resolveDisplayHealth(LivingEntity entity, boolean includeAbsorption) {
        PlayerEntity player;
        Float trackedHealth;
        if (entity instanceof PlayerEntity && (trackedHealth = this.resolveTrackedHealth(player = (PlayerEntity)entity)) != null) {
            return trackedHealth.floatValue();
        }
        float health = Math.max(0.0f, entity.getHealth());
        return includeAbsorption ? health + Math.max(0.0f, entity.getAbsorptionAmount()) : health;
    }

    public String formatHealth(float health) {
        int scaled = Math.max(0, Math.round(health * 10.0f));
        int whole = scaled / 10;
        int fraction = scaled % 10;
        if (fraction == 0) {
            return Integer.toString(whole);
        }
        return whole + "." + fraction;
    }

    private Float parseServerHealth(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        Matcher matcher = HEALTH_NUMBER_PATTERN.matcher(text);
        if (!matcher.find()) {
            return null;
        }
        try {
            float value = Float.parseFloat(matcher.group().replace(',', '.'));
            return Float.isFinite(value) && value >= 0.0f ? Float.valueOf(value) : null;
        }
        catch (NumberFormatException ignored) {
            return null;
        }
    }

    private Float resolveScoreboardHealth(PlayerEntity player) {
        try {
            if (player.getEntityWorld() == null) {
                return null;
            }
            Scoreboard scoreboard = player.getEntityWorld().getScoreboard();
            ScoreboardObjective objective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
            if (objective == null) {
                return null;
            }
            ReadableScoreboardScore score = scoreboard.getScore((ScoreHolder)player, objective);
            if (score == null) {
                return null;
            }
            float health = score.getScore();
            return this.isValidServerHealth(player, health) ? Float.valueOf(health) : null;
        }
        catch (Exception ignored) {
            return null;
        }
    }

    private Float resolveTrackedHealth(PlayerEntity player) {
        Float scoreboardHealth = this.resolveScoreboardHealth(player);
        if (scoreboardHealth != null) {
            return scoreboardHealth;
        }
        ServerHealth serverHealth = this.serverHealthByPlayer.get(player.getUuid());
        if (serverHealth != null && System.currentTimeMillis() - serverHealth.timestampMs() <= 3000L) {
            return Float.valueOf(Math.max(0.0f, serverHealth.health()));
        }
        return null;
    }

    private boolean isValidServerHealth(PlayerEntity player, float health) {
        if (!Float.isFinite(health) || health < 0.0f || health > 500.0f) {
            return false;
        }
        float maxHealth = Math.max(1.0f, player.getMaxHealth() + player.getAbsorptionAmount());
        return health <= Math.max(maxHealth * 8.0f, 200.0f);
    }

    private record ServerHealth(float health, long timestampMs) {
    }
}

