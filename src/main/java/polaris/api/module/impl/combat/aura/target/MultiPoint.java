package polaris.api.module.impl.combat.aura.target;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import polaris.IMinecraft;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.target.RaycastAngle;

public class MultiPoint
implements IMinecraft {
    private static final int DATASET_SWITCH_MIN_HITS = 15;
    private static final int DATASET_SWITCH_MAX_HITS = 17;
    private static final int POINT_SWITCH_MIN_TICKS = 41;
    private static final int POINT_SWITCH_MAX_TICKS = 45;
    private static final int TELEPORT_TOP_CANDIDATES = 4;
    private static final double MAX_OFFSET_LENGTH = 0.5;
    private static final double AIM_ASSIST_HEIGHT = 0.85;
    private static final PointPreset DEFAULT_PRESET = new PointPreset(new AimPoint(0.0, 0.94, 0.0), new AimPoint(0.0, 0.86, 0.0), new AimPoint(0.0, 0.78, 0.0), new AimPoint(0.0, 0.7, 0.0), new AimPoint(0.0, 0.62, 0.0), new AimPoint(0.0, 0.54, 0.0), new AimPoint(0.0, 0.46, 0.0), new AimPoint(0.24, 0.86, 0.0), new AimPoint(-0.24, 0.86, 0.0), new AimPoint(0.0, 0.86, 0.24), new AimPoint(0.0, 0.86, -0.24), new AimPoint(0.24, 0.78, 0.24), new AimPoint(0.24, 0.78, -0.24), new AimPoint(-0.24, 0.78, 0.24), new AimPoint(-0.24, 0.78, -0.24), new AimPoint(0.36, 0.7, 0.0), new AimPoint(-0.36, 0.7, 0.0), new AimPoint(0.0, 0.7, 0.36), new AimPoint(0.0, 0.7, -0.36), new AimPoint(0.22, 0.62, 0.22), new AimPoint(0.22, 0.62, -0.22), new AimPoint(-0.22, 0.62, 0.22), new AimPoint(-0.22, 0.62, -0.22));
    private static final PointPreset SPOOKY_PRESET = MultiPoint.buildSpookyPreset();
    private static final PointDataset[] DATASETS = new PointDataset[]{new PointDataset(0.14, 0.94, 0.7, 6, 0.24, true, 0.25, 0.0, 0.12, 0.16, 0.78), new PointDataset(0.24, 0.98, 0.84, 10, 0.32, true, 0.2, 0.01, 0.16, 0.2, 0.66), new PointDataset(0.1, 0.86, 0.54, 8, 0.38, true, 0.28, 0.02, 0.18, 0.24, 0.62), new PointDataset(0.34, 0.99, 0.9, 12, 0.28, true, 0.18, 0.0, 0.14, 0.18, 0.7), new PointDataset(0.42, 0.96, 0.78, 7, 0.18, false, 0.35, 0.03, 0.08, 0.1, 0.74), new PointDataset(0.18, 0.74, 0.58, 9, 0.44, true, 0.22, 0.01, 0.22, 0.26, 0.58), new PointDataset(0.52, 1.0, 0.92, 11, 0.2, true, 0.42, 0.0, 0.1, 0.14, 0.72), new PointDataset(0.06, 0.68, 0.42, 7, 0.34, true, 0.3, 0.04, 0.2, 0.22, 0.6), new PointDataset(0.3, 0.88, 0.64, 13, 0.46, true, 0.16, 0.02, 0.26, 0.28, 0.52), new PointDataset(0.6, 0.99, 0.86, 6, 0.4, true, 0.24, 0.0, 0.18, 0.2, 0.64), new PointDataset(0.12, 0.98, 0.76, 15, 0.12, false, 0.12, 0.06, 0.14, 0.12, 0.8), new PointDataset(0.2, 0.9, 0.7, 5, 0.5, true, 0.26, 0.0, 0.3, 0.3, 0.48), new PointDataset(0.36, 0.82, 0.72, 8, 0.26, true, 0.38, 0.02, 0.12, 0.18, 0.68), new PointDataset(0.08, 0.52, 0.36, 6, 0.42, true, 0.32, 0.03, 0.24, 0.24, 0.56), new PointDataset(0.7, 1.0, 0.94, 9, 0.3, true, 0.34, 0.01, 0.16, 0.16, 0.76), new PointDataset(0.16, 0.92, 0.62, 12, 0.56, true, 0.18, 0.01, 0.34, 0.32, 0.44), new PointDataset(0.28, 0.94, 0.82, 10, 0.08, false, 0.48, 0.08, 0.06, 0.08, 0.86), new PointDataset(0.04, 0.98, 0.5, 16, 0.36, true, 0.1, 0.03, 0.28, 0.26, 0.5), new PointDataset(0.48, 0.98, 0.88, 14, 0.52, true, 0.2, 0.0, 0.32, 0.34, 0.46), new PointDataset(0.22, 0.78, 0.66, 4, 0.16, false, 0.55, 0.1, 0.04, 0.06, 0.9), new PointDataset(0.1, 1.0, 0.8, 18, 0.48, true, 0.14, 0.02, 0.36, 0.36, 0.42), new PointDataset(0.4, 0.9, 0.56, 9, 0.6, true, 0.24, 0.0, 0.4, 0.38, 0.4), new PointDataset(0.58, 0.98, 0.74, 7, 0.24, true, 0.3, 0.04, 0.18, 0.18, 0.66)};
    private final Random random = new Random();
    private Vec3d offset = Vec3d.ZERO;
    private int datasetIndex = 0;
    private int lockedCandidateIndex = -1;
    private int lockedDatasetIndex = -1;
    private int lockedEntityId = -1;
    private int pointHoldTicks = 0;
    private int nextPointSwitchTicks = 0;
    private int lastAttackCount = 0;
    private int nextDatasetSwitchHitCount = -1;
    private int aimAssistEntityId = -1;
    private double aimAssistHeightNoise;
    private long aimAssistHeightNoiseUpdatedAtMs;
    private double aimAssistCurrentPointX;
    private double aimAssistCurrentPointY;
    private double aimAssistCurrentPointZ;
    private double aimAssistNextPointX;
    private double aimAssistNextPointY;
    private double aimAssistNextPointZ;
    private long aimAssistNextPointChangeAtMs;
    private double aimAssistPointLerpSpeed;

    private static PointPreset buildSpookyPreset() {
        double[] centerHeights;
        ArrayList<AimPoint> points = new ArrayList<AimPoint>();
        for (double y : centerHeights = new double[]{0.98, 0.94, 0.9, 0.86, 0.82, 0.78, 0.74, 0.7, 0.66, 0.62, 0.58, 0.54}) {
            points.add(new AimPoint(0.0, y, 0.0));
        }
        double[] upperHeights = new double[]{0.94, 0.9, 0.86};
        double[] bodyHeights = new double[]{0.8, 0.74};
        double[] lowerHeights = new double[]{0.68, 0.6};
        for (double y : upperHeights) {
            MultiPoint.addCardinalPoints(points, y, 0.12);
            MultiPoint.addCardinalPoints(points, y, 0.2);
            MultiPoint.addDiagonalPoints(points, y, 0.14);
        }
        for (double y : bodyHeights) {
            MultiPoint.addCardinalPoints(points, y, 0.16);
            MultiPoint.addCardinalPoints(points, y, 0.28);
            MultiPoint.addCardinalPoints(points, y, 0.38);
            MultiPoint.addDiagonalPoints(points, y, 0.18);
            MultiPoint.addDiagonalPoints(points, y, 0.28);
        }
        for (double y : lowerHeights) {
            MultiPoint.addCardinalPoints(points, y, 0.18);
            MultiPoint.addCardinalPoints(points, y, 0.32);
            MultiPoint.addDiagonalPoints(points, y, 0.22);
            MultiPoint.addDiagonalPoints(points, y, 0.32);
        }
        return new PointPreset((AimPoint[])points.toArray(AimPoint[]::new));
    }

    private static void addCardinalPoints(List<AimPoint> points, double y, double radius) {
        points.add(new AimPoint(radius, y, 0.0));
        points.add(new AimPoint(-radius, y, 0.0));
        points.add(new AimPoint(0.0, y, radius));
        points.add(new AimPoint(0.0, y, -radius));
    }

    private static void addDiagonalPoints(List<AimPoint> points, double y, double radius) {
        points.add(new AimPoint(radius, y, radius));
        points.add(new AimPoint(radius, y, -radius));
        points.add(new AimPoint(-radius, y, radius));
        points.add(new AimPoint(-radius, y, -radius));
    }

    public Pair<Vec3d, Box> computeVector(LivingEntity entity, float maxDistance, Angle initialAngle, Vec3d velocity, boolean ignoreWalls) {
        if (MultiPoint.mc.player == null) {
            return new Pair((Object)entity.getEyePos(), (Object)entity.getBoundingBox());
        }
        if (this.isFunTimeMode()) {
            Pair<List<Vec3d>, Box> candidatePoints = this.generateFunTimeCandidatePoints(entity, maxDistance, ignoreWalls);
            Vec3d bestVector = this.findTeleportVector(entity, (List)candidatePoints.getLeft(), (Box)candidatePoints.getRight(), initialAngle, this.currentDataset());
            this.offset = Vec3d.ZERO;
            Vec3d fallback = entity.getEyePos();
            return new Pair((Object)(bestVector == null ? fallback : bestVector).add(this.offset), (Object)((Box)candidatePoints.getRight()));
        }
        if (this.isAimAssistMode()) {
            return this.computeAimAssistVector(entity, maxDistance, ignoreWalls);
        }
        PointDataset dataset = this.currentDataset();
        Pair<List<Vec3d>, Box> candidatePoints = this.generatePresetCandidatePoints(entity, maxDistance, ignoreWalls, this.currentPreset());
        Vec3d bestVector = this.findTeleportVector(entity, (List)candidatePoints.getLeft(), (Box)candidatePoints.getRight(), initialAngle, dataset);
        Vec3d fallback = entity.getEyePos();
        return new Pair((Object)(bestVector == null ? fallback : bestVector), (Object)((Box)candidatePoints.getRight()));
    }

    public Pair<List<Vec3d>, Box> generateCandidatePoints(LivingEntity entity, float maxDistance, boolean ignoreWalls) {
        if (this.isFunTimeMode()) {
            return this.generateFunTimeCandidatePoints(entity, maxDistance, ignoreWalls);
        }
        if (this.isAimAssistMode()) {
            Pair<Vec3d, Box> point = this.computeAimAssistVector(entity, maxDistance, ignoreWalls);
            return new Pair(List.of((Vec3d)point.getLeft()), (Object)((Box)point.getRight()));
        }
        return this.generatePresetCandidatePoints(entity, maxDistance, ignoreWalls, this.currentPreset());
    }

    private Pair<Vec3d, Box> computeAimAssistVector(LivingEntity entity, float maxDistance, boolean ignoreWalls) {
        Box entityBox = entity.getBoundingBox();
        if (MultiPoint.mc.player == null) {
            return new Pair((Object)entity.getEyePos(), (Object)entityBox);
        }
        this.updateAimAssistPoint(entity);
        double horizontalRadius = (double)entity.getWidth() * 0.5;
        double clampedHeight = MathHelper.clamp((double)(0.85 + this.aimAssistHeightNoise + this.aimAssistCurrentPointY), (double)0.05, (double)0.95);
        Vec3d point = entity.getEntityPos().add(this.aimAssistCurrentPointX * horizontalRadius, (double)entity.getHeight() * clampedHeight, this.aimAssistCurrentPointZ * horizontalRadius);
        if (!this.isValidPoint(MultiPoint.mc.player.getEyePos(), point, maxDistance, ignoreWalls)) {
            Vec3d fallback = entity.getEyePos();
            if (this.isValidPoint(MultiPoint.mc.player.getEyePos(), fallback, maxDistance, ignoreWalls)) {
                return new Pair((Object)fallback, (Object)entityBox);
            }
        }
        return new Pair((Object)point, (Object)entityBox);
    }

    private Pair<List<Vec3d>, Box> generateFunTimeCandidatePoints(LivingEntity entity, float maxDistance, boolean ignoreWalls) {
        Box entityBox = entity.getBoundingBox();
        double rawStepY = entityBox.getLengthY() / 10.0;
        double stepY = rawStepY <= 0.0 ? 0.1 : rawStepY;
        ArrayList<Vec3d> list = new ArrayList<Vec3d>();
        if (MultiPoint.mc.player == null) {
            return new Pair(list, (Object)entityBox);
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        Vec3d center = entityBox.getCenter();
        for (double y = entityBox.minY; y <= entityBox.maxY + 1.0E-4; y += stepY) {
            Vec3d point = new Vec3d(center.x, y, center.z);
            if (!this.isValidPoint(playerEye, point, maxDistance, ignoreWalls)) continue;
            list.add(point);
        }
        return new Pair(list, (Object)entityBox);
    }

    private Pair<List<Vec3d>, Box> generateCandidatePoints(LivingEntity entity, float maxDistance, boolean ignoreWalls, PointDataset dataset) {
        Box entityBox = entity.getBoundingBox();
        Vec3d center = entityBox.getCenter();
        double height = Math.max(entityBox.getLengthY(), 0.1);
        double minY = entityBox.minY + height * dataset.minHeight;
        double maxY = entityBox.minY + height * dataset.maxHeight;
        double stepY = Math.max((maxY - minY) / (double)Math.max(dataset.verticalSamples, 1), 0.05);
        double lateralRadius = Math.min(entityBox.getLengthX(), entityBox.getLengthZ()) * dataset.lateralRadius;
        ArrayList<Vec3d> list = new ArrayList<Vec3d>();
        if (MultiPoint.mc.player == null) {
            return new Pair(list, (Object)entityBox);
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        for (double y = minY; y <= maxY + 1.0E-4; y += stepY) {
            this.addValidPoint(list, playerEye, new Vec3d(center.x, y, center.z), maxDistance, ignoreWalls);
            if (lateralRadius <= 0.0) continue;
            this.addValidPoint(list, playerEye, new Vec3d(center.x + lateralRadius, y, center.z), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x - lateralRadius, y, center.z), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x, y, center.z + lateralRadius), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x, y, center.z - lateralRadius), maxDistance, ignoreWalls);
            if (!dataset.diagonalPoints) continue;
            double diagonal = lateralRadius * 0.70710678118;
            this.addValidPoint(list, playerEye, new Vec3d(center.x + diagonal, y, center.z + diagonal), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x + diagonal, y, center.z - diagonal), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x - diagonal, y, center.z + diagonal), maxDistance, ignoreWalls);
            this.addValidPoint(list, playerEye, new Vec3d(center.x - diagonal, y, center.z - diagonal), maxDistance, ignoreWalls);
        }
        return new Pair(list, (Object)entityBox);
    }

    private Pair<List<Vec3d>, Box> generatePresetCandidatePoints(LivingEntity entity, float maxDistance, boolean ignoreWalls, PointPreset preset) {
        Box entityBox = entity.getBoundingBox();
        Vec3d center = entityBox.getCenter();
        double height = Math.max(entityBox.getLengthY(), 0.1);
        double halfX = entityBox.getLengthX() * 0.5;
        double halfZ = entityBox.getLengthZ() * 0.5;
        ArrayList<Vec3d> list = new ArrayList<Vec3d>();
        if (MultiPoint.mc.player == null) {
            return new Pair(list, (Object)entityBox);
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        for (AimPoint aimPoint : preset.points) {
            Vec3d point = new Vec3d(center.x + halfX * aimPoint.x, entityBox.minY + height * aimPoint.y, center.z + halfZ * aimPoint.z);
            this.addValidPoint(list, playerEye, point, maxDistance, ignoreWalls);
        }
        return new Pair(list, (Object)entityBox);
    }

    public boolean hasValidPoint(LivingEntity entity, float maxDistance, boolean ignoreWalls) {
        if (MultiPoint.mc.player == null) {
            return false;
        }
        if (this.isFunTimeMode()) {
            return !((List)this.generateFunTimeCandidatePoints(entity, maxDistance, ignoreWalls).getLeft()).isEmpty();
        }
        if (this.isAimAssistMode()) {
            return this.isValidPoint(MultiPoint.mc.player.getEyePos(), (Vec3d)this.computeAimAssistVector(entity, maxDistance, ignoreWalls).getLeft(), maxDistance, ignoreWalls);
        }
        return !((List)this.generateCandidatePoints(entity, maxDistance, ignoreWalls, this.currentDataset()).getLeft()).isEmpty();
    }

    private void addValidPoint(List<Vec3d> points, Vec3d startPoint, Vec3d endPoint, float maxDistance, boolean ignoreWalls) {
        if (this.isValidPoint(startPoint, endPoint, maxDistance, ignoreWalls)) {
            points.add(endPoint);
        }
    }

    private boolean isValidPoint(Vec3d startPoint, Vec3d endPoint, float maxDistance, boolean ignoreWalls) {
        if (startPoint.squaredDistanceTo(endPoint) > (double)(maxDistance * maxDistance)) {
            return false;
        }
        if (ignoreWalls) {
            return true;
        }
        BlockHitResult result = RaycastAngle.raycast(startPoint, endPoint, RaycastContext.ShapeType.COLLIDER);
        return result == null || result.getType() != HitResult.Type.BLOCK;
    }

    private Vec3d findBestVector(List<Vec3d> candidatePoints, Box entityBox, Angle initialAngle, PointDataset dataset) {
        if (MultiPoint.mc.player == null) {
            return null;
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        return candidatePoints.stream().min(Comparator.comparingDouble(point -> this.calculatePointScore(playerEye, (Vec3d)point, entityBox, initialAngle, dataset))).orElse(null);
    }

    private Vec3d findTeleportVector(LivingEntity entity, List<Vec3d> candidatePoints, Box entityBox, Angle initialAngle, PointDataset dataset) {
        boolean shouldSwitchPoint;
        if (candidatePoints.isEmpty()) {
            this.resetLockedPoint();
            return null;
        }
        ++this.pointHoldTicks;
        boolean entityChanged = this.lockedEntityId != entity.getId();
        boolean bl = shouldSwitchPoint = this.nextPointSwitchTicks <= 0 || this.pointHoldTicks >= this.nextPointSwitchTicks;
        if (entityChanged || this.lockedDatasetIndex != this.datasetIndex || this.lockedCandidateIndex < 0 || this.lockedCandidateIndex >= candidatePoints.size() || shouldSwitchPoint) {
            this.lockedCandidateIndex = this.findTeleportVectorIndex(candidatePoints, entityBox, initialAngle, dataset, this.lockedCandidateIndex);
            this.lockedDatasetIndex = this.datasetIndex;
            this.lockedEntityId = entity.getId();
            this.pointHoldTicks = 0;
            this.nextPointSwitchTicks = this.randomPointHoldTicks();
        }
        return candidatePoints.get(this.lockedCandidateIndex);
    }

    private int findTeleportVectorIndex(List<Vec3d> candidatePoints, Box entityBox, Angle initialAngle, PointDataset dataset, int previousIndex) {
        int index;
        int i;
        ArrayList<PointScore> scores = new ArrayList<PointScore>();
        if (MultiPoint.mc.player == null) {
            return 0;
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        for (int i2 = 0; i2 < candidatePoints.size(); ++i2) {
            double score = this.calculatePointScore(playerEye, candidatePoints.get(i2), entityBox, initialAngle, dataset);
            scores.add(new PointScore(i2, score));
        }
        scores.sort(Comparator.comparingDouble(PointScore::score));
        int limit = Math.min(4, scores.size());
        if (limit <= 1) {
            return ((PointScore)scores.getFirst()).index();
        }
        ArrayList<Integer> selectable = new ArrayList<Integer>();
        Vec3d previousPoint = previousIndex >= 0 && previousIndex < candidatePoints.size() ? candidatePoints.get(previousIndex) : null;
        for (i = 0; i < limit; ++i) {
            index = ((PointScore)scores.get(i)).index();
            if (index == previousIndex || previousPoint != null && previousPoint.distanceTo(candidatePoints.get(index)) < 0.045) continue;
            selectable.add(index);
        }
        if (selectable.isEmpty()) {
            for (i = 0; i < limit; ++i) {
                index = ((PointScore)scores.get(i)).index();
                if (index == previousIndex) continue;
                selectable.add(index);
            }
        }
        if (selectable.isEmpty()) {
            return ((PointScore)scores.getFirst()).index();
        }
        return (Integer)selectable.get(this.random.nextInt(selectable.size()));
    }

    private Vec3d findFunTimeBestVector(List<Vec3d> candidatePoints, Angle initialAngle) {
        if (MultiPoint.mc.player == null) {
            return null;
        }
        Vec3d playerEye = MultiPoint.mc.player.getEyePos();
        return candidatePoints.stream().min(Comparator.comparingDouble(point -> this.calculateRotationDifference(playerEye, (Vec3d)point, initialAngle))).orElse(null);
    }

    private double calculatePointScore(Vec3d startPoint, Vec3d endPoint, Box entityBox, Angle initialAngle, PointDataset dataset) {
        double rotationDifference = this.calculateRotationDifference(startPoint, endPoint, initialAngle);
        double height = Math.max(entityBox.getLengthY(), 0.1);
        double heightFactor = (endPoint.y - entityBox.minY) / height;
        double heightPenalty = Math.abs(heightFactor - dataset.preferredHeight) * dataset.heightBias;
        double lateralDistance = Math.hypot(endPoint.x - entityBox.getCenter().x, endPoint.z - entityBox.getCenter().z);
        double lateralPenalty = lateralDistance * dataset.lateralBias;
        double noise = this.random.nextDouble() * dataset.randomScore;
        return rotationDifference + heightPenalty + lateralPenalty + noise;
    }

    private double calculateRotationDifference(Vec3d startPoint, Vec3d endPoint, Angle initialAngle) {
        Angle targetAngle = MathAngle.fromVec3d(endPoint.subtract(startPoint));
        Angle delta = MathAngle.calculateDelta(initialAngle, targetAngle);
        return Math.hypot(delta.getYaw(), delta.getPitch());
    }

    private void updateOffset(Vec3d velocity, PointDataset dataset) {
        Vec3d drift = new Vec3d(this.random.nextGaussian() * dataset.offsetScale * 0.45, this.random.nextGaussian() * dataset.offsetScale * 0.22, this.random.nextGaussian() * dataset.offsetScale * 0.45);
        if (velocity == null) {
            this.offset = this.clampOffset(this.offset.multiply(dataset.offsetRetention).add(drift));
            return;
        }
        Vec3d velocityPush = new Vec3d(this.random.nextGaussian() * velocity.x * dataset.offsetScale * 2.0, this.random.nextGaussian() * velocity.y * dataset.offsetScale * 1.35, this.random.nextGaussian() * velocity.z * dataset.offsetScale * 2.0);
        this.offset = this.clampOffset(this.offset.multiply(dataset.offsetRetention).add(velocityPush).add(drift));
    }

    private void updateFunTimeOffset(Vec3d velocity) {
        if (velocity == null) {
            this.offset = Vec3d.ZERO;
            return;
        }
        this.offset = new Vec3d(this.random.nextGaussian() * velocity.x, this.random.nextGaussian() * velocity.y, this.random.nextGaussian() * velocity.z);
    }

    private boolean isFunTimeMode() {
        AuraModule aura = AuraModule.getInstance();
        return aura != null && aura.isEnabled() && aura.getMode().is("FunTime");
    }

    private boolean isAimAssistMode() {
        AuraModule aura = AuraModule.getInstance();
        return aura != null && aura.isEnabled() && aura.getMode().is("AimAssist");
    }

    private PointPreset currentPreset() {
        AuraModule aura = AuraModule.getInstance();
        if (aura != null && aura.isEnabled() && (aura.getMode().is("SpookyTime") || aura.getMode().is("FunTime") || aura.getMode().is("FunTime FOV"))) {
            return SPOOKY_PRESET;
        }
        return DEFAULT_PRESET;
    }

    private Vec3d clampOffset(Vec3d value) {
        double length = value.length();
        if (length <= 0.5 || length == 0.0) {
            return value;
        }
        return value.multiply(0.5 / length);
    }

    private void updateAimAssistPoint(LivingEntity entity) {
        long now = System.currentTimeMillis();
        if (this.aimAssistEntityId != entity.getId()) {
            this.aimAssistEntityId = entity.getId();
            this.aimAssistCurrentPointX = 0.0;
            this.aimAssistCurrentPointY = 0.0;
            this.aimAssistCurrentPointZ = 0.0;
            this.aimAssistHeightNoise = this.randomDouble(-0.02, 0.02);
            this.aimAssistHeightNoiseUpdatedAtMs = now;
            this.aimAssistPointLerpSpeed = this.randomDouble(0.025, 0.065);
            this.randomizeAimAssistPoint(now);
        }
        if (now - this.aimAssistHeightNoiseUpdatedAtMs > this.randomLong(180L, 450L)) {
            this.aimAssistHeightNoise = MathHelper.clamp((double)(this.aimAssistHeightNoise + this.randomDouble(-0.006, 0.006)), (double)-0.025, (double)0.025);
            this.aimAssistHeightNoiseUpdatedAtMs = now;
        }
        if (now >= this.aimAssistNextPointChangeAtMs) {
            this.randomizeAimAssistPoint(now);
        }
        double lerpSpeed = this.aimAssistPointLerpSpeed + this.randomDouble(-0.002, 0.002);
        this.aimAssistCurrentPointX += (this.aimAssistNextPointX - this.aimAssistCurrentPointX) * lerpSpeed;
        this.aimAssistCurrentPointY += (this.aimAssistNextPointY - this.aimAssistCurrentPointY) * lerpSpeed;
        this.aimAssistCurrentPointZ += (this.aimAssistNextPointZ - this.aimAssistCurrentPointZ) * lerpSpeed;
    }

    private void randomizeAimAssistPoint(long now) {
        this.aimAssistNextPointX = this.randomDouble(-0.35, 0.35);
        this.aimAssistNextPointY = this.randomDouble(-0.12, 0.12);
        this.aimAssistNextPointZ = this.randomDouble(-0.35, 0.35);
        this.aimAssistNextPointChangeAtMs = now + this.randomLong(600L, 1900L);
        this.aimAssistPointLerpSpeed = this.randomDouble(0.008, 0.025);
    }

    private double randomDouble(double min, double max) {
        return min + this.random.nextDouble() * (max - min);
    }

    private long randomLong(long min, long max) {
        return min + (long)(this.random.nextDouble() * (double)(max - min + 1L));
    }

    private PointDataset currentDataset() {
        int attackCount;
        AuraModule aura = AuraModule.getInstance();
        StrikeManager attackHandler = aura == null ? null : aura.getAttackHandlerRaw();
        int n = attackCount = attackHandler == null ? this.lastAttackCount : attackHandler.getCount();
        if (this.nextDatasetSwitchHitCount < 0 || attackCount < this.lastAttackCount) {
            this.lastAttackCount = attackCount;
            this.nextDatasetSwitchHitCount = attackCount + this.randomHitsUntilSwitch();
            return DATASETS[this.datasetIndex];
        }
        this.lastAttackCount = attackCount;
        if (attackCount < this.nextDatasetSwitchHitCount) {
            return DATASETS[this.datasetIndex];
        }
        int step = 1 + this.random.nextInt(DATASETS.length - 1);
        this.datasetIndex = (this.datasetIndex + step) % DATASETS.length;
        this.resetLockedPoint();
        this.nextDatasetSwitchHitCount = attackCount + this.randomHitsUntilSwitch();
        return DATASETS[this.datasetIndex];
    }

    private void resetLockedPoint() {
        this.lockedCandidateIndex = -1;
        this.lockedDatasetIndex = -1;
        this.lockedEntityId = -1;
        this.pointHoldTicks = 0;
        this.nextPointSwitchTicks = 0;
    }

    private int randomPointHoldTicks() {
        return 41 + this.random.nextInt(5);
    }

    private int randomHitsUntilSwitch() {
        return 15 + this.random.nextInt(3);
    }

    private static class AimPoint {
        private final double x;
        private final double y;
        private final double z;

        private AimPoint(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    private static class PointPreset {
        private final AimPoint[] points;

        private PointPreset(AimPoint ... points) {
            this.points = points;
        }
    }

    private static class PointDataset {
        private final double minHeight;
        private final double maxHeight;
        private final double preferredHeight;
        private final int verticalSamples;
        private final double lateralRadius;
        private final boolean diagonalPoints;
        private final double heightBias;
        private final double lateralBias;
        private final double randomScore;
        private final double offsetScale;
        private final double offsetRetention;

        private PointDataset(double minHeight, double maxHeight, double preferredHeight, int verticalSamples, double lateralRadius, boolean diagonalPoints, double heightBias, double lateralBias, double randomScore, double offsetScale, double offsetRetention) {
            this.minHeight = minHeight;
            this.maxHeight = maxHeight;
            this.preferredHeight = preferredHeight;
            this.verticalSamples = verticalSamples;
            this.lateralRadius = lateralRadius;
            this.diagonalPoints = diagonalPoints;
            this.heightBias = heightBias;
            this.lateralBias = lateralBias;
            this.randomScore = randomScore;
            this.offsetScale = offsetScale;
            this.offsetRetention = offsetRetention;
        }
    }

    private record PointScore(int index, double score) {
    }
}

