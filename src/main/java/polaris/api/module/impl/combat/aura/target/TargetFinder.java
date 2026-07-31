package polaris.api.module.impl.combat.aura.target;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.AntiBot;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.target.MultiPoint;
import polaris.utils.repository.friend.FriendUtils;

public class TargetFinder {
    private final MultiPoint pointFinder = new MultiPoint();
    private LivingEntity currentTarget;
    private List<LivingEntity> potentialTargets = List.of();

    public LivingEntity getCurrentTarget() {
        return this.currentTarget;
    }

    public void releaseTarget() {
        this.currentTarget = null;
    }

    public void validateTarget(Predicate<LivingEntity> predicate) {
        if (this.currentTarget != null && predicate.test(this.currentTarget) && this.potentialTargets.contains(this.currentTarget)) {
            return;
        }
        LivingEntity nextTarget = this.findFirstMatch(predicate).orElse(null);
        if (nextTarget == null) {
            if (this.currentTarget != null && !predicate.test(this.currentTarget)) {
                this.releaseTarget();
            }
            return;
        }
        this.currentTarget = nextTarget;
    }

    public void searchTargets(Iterable<Entity> entities, float maxDistance, float maxFov, boolean ignoreWalls) {
        this.searchTargets(entities, maxDistance, maxFov, ignoreWalls, entity -> true);
    }

    public void searchTargets(Iterable<Entity> entities, float maxDistance, float maxFov, boolean ignoreWalls, Predicate<LivingEntity> predicate) {
        boolean needsFov;
        SortMode sortMode = this.resolveSortMode();
        boolean bl = needsFov = maxFov < 360.0f || sortMode == SortMode.FOV || sortMode == SortMode.COMBINED;
        if (this.currentTarget != null && (!predicate.test(this.currentTarget) || !this.pointFinder.hasValidPoint(this.currentTarget, maxDistance, ignoreWalls) || needsFov && this.getFov(this.currentTarget, maxDistance, ignoreWalls) > (double)maxFov)) {
            this.releaseTarget();
        }
        this.potentialTargets = this.createTargets(entities, maxDistance, maxFov, ignoreWalls, predicate, sortMode, needsFov);
    }

    private double getFov(LivingEntity entity, float maxDistance, boolean ignoreWalls) {
        Vec3d attackVector = (Vec3d)this.pointFinder.computeVector(entity, maxDistance, MathAngle.cameraAngle(), new LinearConstructor().randomValue(), ignoreWalls).getLeft();
        return AngleConnection.computeRotationDifference(MathAngle.cameraAngle(), MathAngle.calculateAngle(attackVector));
    }

    private List<LivingEntity> createTargets(Iterable<Entity> entities, float maxDistance, float maxFov, boolean ignoreWalls, Predicate<LivingEntity> predicate, SortMode sortMode, boolean needsFov) {
        ArrayList<TargetCandidate> candidates = new ArrayList<TargetCandidate>();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return List.of();
        }
        double maxDistanceSqr = maxDistance * maxDistance;
        for (Entity entity : entities) {
            LivingEntity living;
            if (!(entity instanceof LivingEntity) || !predicate.test(living = (LivingEntity)entity) || living.squaredDistanceTo((Entity)client.player) > maxDistanceSqr || !this.pointFinder.hasValidPoint(living, maxDistance, ignoreWalls)) continue;
            double fov = 0.0;
            if (needsFov && (fov = this.getFov(living, maxDistance, ignoreWalls)) >= (double)maxFov) continue;
            candidates.add(new TargetCandidate(living, living.distanceTo((Entity)client.player), living.getHealth() + living.getAbsorptionAmount(), living.getArmor(), fov));
        }
        PriorityBounds bounds = PriorityBounds.of(candidates);
        candidates.sort(this.getComparator(sortMode, bounds));
        ArrayList<LivingEntity> result = new ArrayList<LivingEntity>(candidates.size());
        for (TargetCandidate candidate : candidates) {
            result.add(candidate.entity());
        }
        return result;
    }

    private Optional<LivingEntity> findFirstMatch(Predicate<LivingEntity> predicate) {
        return this.potentialTargets.stream().filter(predicate).findFirst();
    }

    private SortMode resolveSortMode() {
        AuraModule aura = AuraModule.getInstance();
        if (aura == null || aura.getTargetPriority() == null) {
            return SortMode.DISTANCE;
        }
        return switch ((String)aura.getTargetPriority().getValue()) {
            case "Health" -> SortMode.HEALTH;
            case "Armor" -> SortMode.ARMOR;
            case "FOV" -> SortMode.FOV;
            case "Combined" -> SortMode.COMBINED;
            default -> SortMode.DISTANCE;
        };
    }

    private Comparator<TargetCandidate> getComparator(SortMode sortMode, PriorityBounds bounds) {
        return switch (sortMode.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> Comparator.comparingDouble(TargetCandidate::health).thenComparing(Comparator.comparingInt(TargetCandidate::armor).reversed()).thenComparingDouble(TargetCandidate::distance).thenComparingDouble(TargetCandidate::fov);
            case 2 -> Comparator.comparingInt(TargetCandidate::armor).reversed().thenComparingDouble(TargetCandidate::health).thenComparingDouble(TargetCandidate::distance).thenComparingDouble(TargetCandidate::fov);
            case 3 -> Comparator.comparingDouble(TargetCandidate::fov).thenComparingDouble(TargetCandidate::distance).thenComparingDouble(TargetCandidate::health).thenComparing(Comparator.comparingInt(TargetCandidate::armor).reversed());
            case 4 -> Comparator.comparingDouble(bounds::combinedScore).thenComparingDouble(TargetCandidate::distance).thenComparingDouble(TargetCandidate::health).thenComparing(Comparator.comparingInt(TargetCandidate::armor).reversed()).thenComparingDouble(TargetCandidate::fov);
            case 0 -> Comparator.comparingDouble(TargetCandidate::distance);
        };
    }

    public static enum SortMode {
        DISTANCE,
        HEALTH,
        ARMOR,
        FOV,
        COMBINED;

    }

    private record TargetCandidate(LivingEntity entity, float distance, float health, int armor, double fov) {
    }

    private record PriorityBounds(float minDistance, float maxDistance, float minHealth, float maxHealth, int minArmor, int maxArmor, double minFov, double maxFov) {
        private static PriorityBounds of(List<TargetCandidate> candidates) {
            if (candidates.isEmpty()) {
                return new PriorityBounds(0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0, 0.0);
            }
            float minDistance = Float.MAX_VALUE;
            float maxDistance = -3.4028235E38f;
            float minHealth = Float.MAX_VALUE;
            float maxHealth = -3.4028235E38f;
            int minArmor = Integer.MAX_VALUE;
            int maxArmor = Integer.MIN_VALUE;
            double minFov = Double.MAX_VALUE;
            double maxFov = -1.7976931348623157E308;
            for (TargetCandidate candidate : candidates) {
                minDistance = Math.min(minDistance, candidate.distance());
                maxDistance = Math.max(maxDistance, candidate.distance());
                minHealth = Math.min(minHealth, candidate.health());
                maxHealth = Math.max(maxHealth, candidate.health());
                minArmor = Math.min(minArmor, candidate.armor());
                maxArmor = Math.max(maxArmor, candidate.armor());
                minFov = Math.min(minFov, candidate.fov());
                maxFov = Math.max(maxFov, candidate.fov());
            }
            return new PriorityBounds(minDistance, maxDistance, minHealth, maxHealth, minArmor, maxArmor, minFov, maxFov);
        }

        private double combinedScore(TargetCandidate candidate) {
            return this.normalize(candidate.distance(), this.minDistance, this.maxDistance) + this.normalize(candidate.health(), this.minHealth, this.maxHealth) + 1.0 - this.normalize(candidate.armor(), this.minArmor, this.maxArmor) + this.normalize(candidate.fov(), this.minFov, this.maxFov);
        }

        private double normalize(double value, double min, double max) {
            return Double.compare(max, min) == 0 ? 0.0 : (value - min) / (max - min);
        }
    }

    public static class EntityFilter {
        private final Set<String> targetSettings;

        public EntityFilter(Set<String> targetSettings) {
            this.targetSettings = targetSettings;
        }

        public boolean isValid(LivingEntity entity) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || entity == client.player || !entity.isAlive() || entity.getHealth() <= 0.0f) {
                return false;
            }
            if (entity.isInvisible() && !this.targetSettings.contains("Invisible")) {
                return false;
            }
            if (entity instanceof PlayerEntity) {
                PlayerEntity player = (PlayerEntity)entity;
                if (AntiBot.shouldIgnore(player)) {
                    return false;
                }
                return FriendUtils.isFriend((Entity)player) ? this.targetSettings.contains("Friends") : this.targetSettings.contains("Players");
            }
            if (entity instanceof AnimalEntity) {
                return this.targetSettings.contains("Animals");
            }
            if (entity instanceof MobEntity) {
                return this.targetSettings.contains("Mobs");
            }
            if (entity instanceof ArmorStandEntity) {
                return this.targetSettings.contains("Armor Stands");
            }
            return false;
        }
    }
}

