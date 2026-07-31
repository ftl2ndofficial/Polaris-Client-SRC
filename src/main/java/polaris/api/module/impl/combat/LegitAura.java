package polaris.api.module.impl.combat;

import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.TridentItem;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.RegistryKey;
import net.minecraft.item.MaceItem;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.RotationUpdateEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.types.EventPhase;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AntiBot;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikerConstructor;
import polaris.api.module.impl.combat.aura.attack.TriggerController;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.target.MultiPoint;
import polaris.api.module.impl.combat.aura.target.TargetFinder;
import polaris.api.module.impl.combat.aura.util.MathUtils;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.player.BaritoneMovementHelper;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.repository.friend.FriendUtils;

public class LegitAura
extends Module
implements TriggerController {
    private static LegitAura instance;
    private final BooleanSetting aimEnabled = this.register(new BooleanSetting("Aim Assist", "Enable the aim assist part.", true));
    private final BooleanSetting triggerEnabled = this.register(new BooleanSetting("Trigger Bot", "Enable the trigger bot part.", true));
    private final MultiModeSetting aimTargets = this.register(new MultiModeSetting("Aim Targets", "Aim target type filter.", new String[]{"Players", "Naked Players", "Mobs", "Animals", "Friends", "Invisible", "Armor Stands"}, "Players", "Mobs", "Animals"));
    private final NumberSetting aimDistance = this.register(new NumberSetting("Aim Distance", "Maximum aim target distance.", 6.0, 1.0, 6.0, 0.1));
    private final NumberSetting fovSetting = this.register(new NumberSetting("FOV", "Aim capture field of view.", 360.0, 20.0, 360.0, 1.0));
    private final BooleanSetting drawFovRadiusSetting = this.register(new BooleanSetting("Draw FOV", "Draws aim assist FOV circle.", false));
    private final NumberSetting speedSetting = this.register(new NumberSetting("Aim Speed", "Base aiming speed.", 4.0, 0.5, 10.0, 0.1));
    private final NumberSetting smoothnessSetting = this.register(new NumberSetting("Smoothness", "Aiming smoothing amount.", 6.0, 1.0, 10.0, 0.1));
    private final NumberSetting aimHeightSetting = this.register(new NumberSetting("Aim Height", "Aim point height on target.", 0.85, 0.0, 1.0, 0.01));
    private final ModeSetting prioritySetting = this.register(new ModeSetting("Priority", "Aim target priority.", "Distance", "Distance", "Health"));
    private final BooleanSetting onlyWithWeaponSetting = this.register(new BooleanSetting("Only Weapon", "Aim only while holding a weapon.", false));
    private final BooleanSetting onlyPlayersSetting = this.register(new BooleanSetting("Aim Only Players", "Aim only at players.", false));
    private final BooleanSetting noAimInInventorySetting = this.register(new BooleanSetting("No Inventory Aim", "Do not aim while a container screen is open.", true));
    private final BooleanSetting hitInvisibleSetting = this.register(new BooleanSetting("Aim Invisible", "Aim at invisible entities.", false));
    private final BooleanSetting onlyArmoredSetting = this.register(new BooleanSetting("Only Armored", "Aim only at armored players.", false));
    private final BooleanSetting ignoreNakedSetting = this.register(new BooleanSetting("Ignore Naked", "Ignore players without armor.", false));
    private final BooleanSetting onlyYawSetting = this.register(new BooleanSetting("Only Yaw", "Only change horizontal rotation.", false));
    private final BooleanSetting multipointSetting = this.register(new BooleanSetting("Multipoint", "Use randomized aim points inside the hitbox.", true));
    private final BooleanSetting wallCheckSetting = this.register(new BooleanSetting("Wall Check", "Skip targets behind full blocks.", false));
    private final BooleanSetting disableOnWorldChangeSetting = this.register(new BooleanSetting("Disable On World", "Disable module after world change.", false));
    private final BooleanSetting microMovementsSetting = this.register(new BooleanSetting("Micro Movements", "Adds small aiming noise and profile variation.", true));
    private final NumberSetting attackRange = this.register(new NumberSetting("Trigger Range", "Attack distance to the target.", 3.0, 1.0, 6.0, 0.1));
    private final NumberSetting attackDelay = this.register(new NumberSetting("Attack Delay", "Minimum delay between attacks.", 0.0, 0.0, 1000.0, 10.0));
    private final MultiModeSetting triggerTargets = this.register(new MultiModeSetting("Trigger Targets", "Trigger target type filter.", new String[]{"Players", "Friends", "Mobs", "Animals", "Invisible", "Armor Stands"}, "Players", "Mobs", "Animals"));
    private final MultiModeSetting attackSetting = this.register(new MultiModeSetting("Options", "Attack options.", new String[]{"Only Critical", "Break Shield", "Release Shield", "Pause While Using", "Ignore Walls", "Hit Chance"}, "Only Critical", "Break Shield"));
    private final NumberSetting hitChance = this.register(new NumberSetting("Hit Chance", "Chance to attack the target.", 100.0, 1.0, 100.0, 1.0));
    private final BooleanSetting smartCrits = this.register(new BooleanSetting("Smart Crits", "Allow smart ground hits while waiting for critical timing.", false));
    private final BooleanSetting tpsSync = this.register(new BooleanSetting("Sync TPS", "Adjust attack timing to current server TPS.", true));
    private final ModeSetting sprintReset = this.register(new ModeSetting("Sprint Reset", "Sprint reset mode before attack.", "Legit", "Legit", "SpookyTime"));
    private Entity aimTarget;
    private long targetAcquiredAtMs;
    private long lastFrameNs;
    private long lastRenderAimNs;
    private double previousYawStep;
    private double previousPitchStep;
    private double aimYawVelocity;
    private double aimPitchVelocity;
    private double yawWavePhase;
    private double pitchWavePhase;
    private double yawWaveSpeed;
    private double pitchWaveSpeed;
    private double speedMultiplier;
    private double heightNoise;
    private long heightNoiseUpdatedAtMs;
    private double currentPointX;
    private double currentPointY;
    private double currentPointZ;
    private double nextPointX;
    private double nextPointY;
    private double nextPointZ;
    private long nextPointChangeAtMs;
    private double pointLerpSpeed;
    private RegistryKey<World> worldKey;
    private final TargetFinder targetSelector = new TargetFinder();
    private final MultiPoint pointFinder = new MultiPoint();
    private final StrikerConstructor attackPerpetrator = new StrikerConstructor();
    public LivingEntity triggerTarget;

    public LegitAura() {
        super("LegitAura", "Aim Assist + Trigger Bot in one module.", ModuleCategory.COMBAT);
        instance = this;
        for (Setting s : new Setting[]{this.aimTargets, this.aimDistance, this.fovSetting, this.drawFovRadiusSetting, this.speedSetting, this.smoothnessSetting, this.aimHeightSetting, this.prioritySetting, this.onlyWithWeaponSetting, this.onlyPlayersSetting, this.noAimInInventorySetting, this.hitInvisibleSetting, this.onlyArmoredSetting, this.onlyYawSetting, this.multipointSetting, this.wallCheckSetting, this.disableOnWorldChangeSetting, this.microMovementsSetting}) {
            s.visibleWhen(this.aimEnabled::getValue);
        }
        this.ignoreNakedSetting.visibleWhen(() -> (Boolean)this.aimEnabled.getValue() != false && (Boolean)this.onlyArmoredSetting.getValue() == false);
        for (Setting s : new Setting[]{this.attackRange, this.attackDelay, this.triggerTargets, this.attackSetting, this.tpsSync, this.sprintReset}) {
            s.visibleWhen(this.triggerEnabled::getValue);
        }
        this.hitChance.visibleWhen(() -> (Boolean)this.triggerEnabled.getValue() != false && this.attackSetting.isSelected("Hit Chance"));
        this.smartCrits.visibleWhen(() -> (Boolean)this.triggerEnabled.getValue() != false && this.attackSetting.isSelected("Only Critical"));
    }

    public static LegitAura getInstance() {
        return instance;
    }

    @Override
    protected void onEnable() {
        this.resetAimState();
    }

    @Override
    protected void onDisable() {
        this.resetAimState();
        this.triggerTarget = null;
        this.targetSelector.releaseTarget();
        this.attackPerpetrator.getAttackHandler().resetPendingState();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (!((Boolean)this.aimEnabled.getValue()).booleanValue()) {
            return;
        }
        long now = System.nanoTime();
        if (this.lastRenderAimNs == 0L || now - this.lastRenderAimNs > 75000000L) {
            this.updateAim(client);
        }
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (!((Boolean)this.aimEnabled.getValue()).booleanValue()) {
            return;
        }
        if (event.getLayer() == DrawEvent.Layer.GAME) {
            this.lastRenderAimNs = System.nanoTime();
            this.updateAim(MinecraftClient.getInstance());
        }
        this.drawFovRadius();
    }

    private void updateAim(MinecraftClient client) {
        if (client == null || client.player == null || client.world == null) {
            this.resetAimState();
            return;
        }
        RegistryKey currentWorldKey = client.world.getRegistryKey();
        if (this.worldKey == null) {
            this.worldKey = currentWorldKey;
        } else if (!this.worldKey.equals((Object)currentWorldKey)) {
            if (((Boolean)this.disableOnWorldChangeSetting.getValue()).booleanValue()) {
                this.setEnabled(false);
                return;
            }
            this.resetAimMotionState();
            this.worldKey = currentWorldKey;
            return;
        }
        if (((Boolean)this.onlyWithWeaponSetting.getValue()).booleanValue() && !this.isHoldingWeapon(client) || ((Boolean)this.noAimInInventorySetting.getValue()).booleanValue() && client.currentScreen instanceof HandledScreen) {
            this.resetAimMotionState();
            return;
        }
        long frameNs = System.nanoTime();
        double frameScale = this.lastFrameNs > 0L ? (double)(frameNs - this.lastFrameNs) / 1.66666667E7 : 1.0;
        frameScale = MathHelper.clamp((double)frameScale, (double)0.05, (double)3.0);
        this.lastFrameNs = frameNs;
        Entity selectedTarget = this.findAimTarget(client);
        if (selectedTarget == null) {
            if (this.aimTarget != null) {
                this.resetAimMotionState();
            }
            return;
        }
        if (selectedTarget != this.aimTarget) {
            this.aimTarget = selectedTarget;
            this.targetAcquiredAtMs = System.currentTimeMillis();
            this.randomizeProfile();
        }
        this.rotateToTarget(client, selectedTarget, frameScale);
    }

    private void rotateToTarget(MinecraftClient client, Entity selectedTarget, double frameScale) {
        double deltaLength;
        double effectivePitchDelta;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        boolean humanized = (Boolean)this.microMovementsSetting.getValue();
        long now = System.currentTimeMillis();
        if (humanized && now - this.heightNoiseUpdatedAtMs > random.nextLong(180L, 450L)) {
            this.heightNoise = MathHelper.clamp((double)(this.heightNoise + random.nextDouble(-0.006, 0.006)), (double)-0.025, (double)0.025);
            this.heightNoiseUpdatedAtMs = now;
        }
        if (((Boolean)this.multipointSetting.getValue()).booleanValue() && now >= this.nextPointChangeAtMs) {
            this.randomizePoint(random);
        }
        if (((Boolean)this.multipointSetting.getValue()).booleanValue()) {
            double lerpSpeed = this.pointLerpSpeed + (humanized ? random.nextDouble(-0.002, 0.002) : 0.0);
            this.currentPointX += (this.nextPointX - this.currentPointX) * lerpSpeed;
            this.currentPointY += (this.nextPointY - this.currentPointY) * lerpSpeed;
            this.currentPointZ += (this.nextPointZ - this.currentPointZ) * lerpSpeed;
        }
        double[] rotations = this.calculateRotations(client, selectedTarget);
        float currentYaw = client.player.getYaw();
        float currentPitch = client.player.getPitch();
        boolean yawOnly = (Boolean)this.onlyYawSetting.getValue();
        double yawDelta = MathHelper.wrapDegrees((double)(rotations[0] - (double)currentYaw));
        double pitchDelta = rotations[1] - (double)currentPitch;
        if (yawOnly) {
            double pitchDeadZone = humanized ? 8.0 + random.nextDouble(4.0) : 10.0;
            double absPitch = Math.abs(pitchDelta);
            if (absPitch > pitchDeadZone) {
                double pull = humanized ? 0.06 + random.nextDouble(0.06) : 0.08;
                effectivePitchDelta = (pitchDelta - Math.signum(pitchDelta) * pitchDeadZone) * pull;
            } else {
                effectivePitchDelta = 0.0;
            }
        } else {
            effectivePitchDelta = pitchDelta;
        }
        double d = deltaLength = yawOnly ? Math.abs(yawDelta) : Math.sqrt(yawDelta * yawDelta + effectivePitchDelta * effectivePitchDelta);
        if (deltaLength < 0.05) {
            this.aimYawVelocity *= 0.35;
            this.aimPitchVelocity *= 0.35;
            return;
        }
        double speed = (Double)this.speedSetting.getValue() * (humanized ? this.speedMultiplier : 1.0);
        double smoothness = MathHelper.clamp((double)(((Double)this.smoothnessSetting.getValue() - 1.0) / 9.0), (double)0.0, (double)1.0);
        double distanceResponse = MathHelper.clamp((double)(deltaLength / 35.0), (double)0.0, (double)1.0);
        double responseScale = 1.0 - smoothness * 0.18 + distanceResponse * 0.18;
        double microScale = 1.0 - smoothness * 0.85;
        double warmup = MathHelper.clamp((double)((double)(now - this.targetAcquiredAtMs) / 180.0), (double)0.0, (double)1.0);
        double stiffness = (0.012 + speed * 0.0026) * (0.45 + warmup * 0.55) * responseScale;
        double damping = (humanized ? 0.74 : 0.78) - smoothness * 0.035;
        double maxYawSpeed = (0.55 + speed * 0.5) * (1.0 + distanceResponse * 0.55 - smoothness * 0.04);
        double maxPitchSpeed = (0.36 + speed * 0.36) * (1.0 + distanceResponse * 0.42 - smoothness * 0.04);
        if (deltaLength > 25.0) {
            double boost = MathHelper.clamp((double)((deltaLength - 25.0) / 55.0), (double)0.0, (double)1.0);
            stiffness *= 1.0 + boost * 0.55;
            maxYawSpeed *= 1.0 + boost * 0.35;
            maxPitchSpeed *= 1.0 + boost * 0.25;
        }
        this.aimYawVelocity += yawDelta * stiffness * frameScale;
        this.aimPitchVelocity += effectivePitchDelta * stiffness * frameScale;
        this.aimYawVelocity *= damping;
        this.aimPitchVelocity *= damping;
        this.aimYawVelocity = MathHelper.clamp((double)this.aimYawVelocity, (double)(-maxYawSpeed), (double)maxYawSpeed);
        this.aimPitchVelocity = MathHelper.clamp((double)this.aimPitchVelocity, (double)(-maxPitchSpeed), (double)maxPitchSpeed);
        if (Math.abs(yawDelta) < 1.2) {
            this.aimYawVelocity *= 0.55;
        }
        if (Math.abs(effectivePitchDelta) < 1.2) {
            this.aimPitchVelocity *= 0.55;
        }
        double yawStep = this.aimYawVelocity;
        double pitchStep = this.aimPitchVelocity;
        if (humanized) {
            this.yawWavePhase += this.yawWaveSpeed * 0.45;
            this.pitchWavePhase += this.pitchWaveSpeed * 0.45;
            yawStep += Math.sin(this.yawWavePhase) * 0.012 * microScale;
            pitchStep += Math.cos(this.pitchWavePhase) * 0.008 * microScale;
        }
        double stepResponse = 0.62 - smoothness * 0.22 + distanceResponse * 0.22;
        yawStep = this.smoothStep(this.previousYawStep, yawStep, stepResponse);
        pitchStep = this.smoothStep(this.previousPitchStep, pitchStep, stepResponse);
        double stepLimitScale = 1.0 - smoothness * 0.1 + distanceResponse * 0.3;
        double yawStepLimit = (humanized ? 0.2 + speed * 0.22 : 0.2 + speed * 0.26) * stepLimitScale;
        double pitchStepLimit = (humanized ? 0.1 + speed * 0.16 : 0.1 + speed * 0.2) * stepLimitScale;
        yawStep = this.clampStep(yawStep, this.previousYawStep, yawStepLimit);
        pitchStep = this.clampStep(pitchStep, this.previousPitchStep, pitchStepLimit);
        yawStep = this.clampToRemaining(yawStep, yawDelta);
        pitchStep = this.clampToRemaining(pitchStep, effectivePitchDelta);
        this.previousYawStep = yawStep;
        this.previousPitchStep = pitchStep;
        if (Math.abs(yawStep) < 0.003 && Math.abs(pitchStep) < 0.003) {
            return;
        }
        client.player.setYaw(currentYaw + (float)yawStep);
        client.player.setPitch(MathHelper.clamp((float)(currentPitch + (float)pitchStep), (float)-90.0f, (float)90.0f));
    }

    private Entity findAimTarget(MinecraftClient client) {
        LivingEntity livingEntity;
        Entity entity2 = this.aimTarget;
        if (entity2 instanceof LivingEntity && this.isStillValidLockedTarget(client, this.aimTarget, livingEntity = (LivingEntity)entity2)) {
            return this.aimTarget;
        }
        double maxDistance = (Double)this.aimDistance.getValue();
        double halfFov = (Double)this.fovSetting.getValue() / 2.0;
        boolean healthPriority = this.prioritySetting.isSelected("Health");
        Entity bestTarget = null;
        double bestScore = Double.MAX_VALUE;
        Vec3d eyePos = client.player.getEyePos();
        Vec3d lookVec = client.player.getRotationVector();
        for (Entity entity : client.world.getEntities()) {
            double distance;
            LivingEntity livingEntity2;
            if (!(entity instanceof LivingEntity) || !this.isValidAimTarget(entity, livingEntity2 = (LivingEntity)entity) || (distance = (double)client.player.distanceTo(entity)) > maxDistance || distance < 0.5 || ((Boolean)this.wallCheckSetting.getValue()).booleanValue() && this.isBlockedByWall(client, eyePos, this.getAimPoint(entity)) || this.getAngleTo(eyePos, lookVec, entity) > halfFov) continue;
            double d = healthPriority ? (double)livingEntity2.getHealth() : distance;
            double score = d;
            if (!(score < bestScore)) continue;
            bestScore = score;
            bestTarget = entity;
        }
        return bestTarget;
    }

    private boolean isStillValidLockedTarget(MinecraftClient client, Entity entity, LivingEntity livingEntity) {
        Vec3d lookVec;
        if (!entity.isAlive() || !this.isValidAimTarget(entity, livingEntity)) {
            return false;
        }
        double distance = client.player.distanceTo(entity);
        if (distance > (Double)this.aimDistance.getValue() || distance < 0.5) {
            return false;
        }
        Vec3d eyePos = client.player.getEyePos();
        if (this.getAngleTo(eyePos, lookVec = client.player.getRotationVector(), entity) > (Double)this.fovSetting.getValue() / 2.0) {
            return false;
        }
        return (Boolean)this.wallCheckSetting.getValue() == false || !this.isBlockedByWall(client, eyePos, this.getAimPoint(entity));
    }

    private boolean isValidAimTarget(Entity entity, LivingEntity livingEntity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || entity == client.player || !entity.isAlive() || livingEntity.getHealth() <= 0.0f) {
            return false;
        }
        if (((Boolean)this.onlyPlayersSetting.getValue()).booleanValue() && !(entity instanceof PlayerEntity)) {
            return false;
        }
        if (livingEntity.isInvisible() && !this.isInvisibleAimAllowed()) {
            return false;
        }
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity)entity;
            if (!(!AntiBot.shouldIgnore(player) || player.isInvisible() && this.isInvisibleAimAllowed())) {
                return false;
            }
            boolean hasArmor = this.hasArmor(livingEntity);
            if (((Boolean)this.onlyArmoredSetting.getValue()).booleanValue() && !hasArmor) {
                return false;
            }
            if (((Boolean)this.ignoreNakedSetting.getValue()).booleanValue() && !hasArmor) {
                return false;
            }
            if (FriendUtils.isFriend((Entity)player)) {
                return this.aimTargets.isSelected("Friends");
            }
            return this.aimTargets.isSelected("Players") || !hasArmor && this.aimTargets.isSelected("Naked Players");
        }
        if (entity instanceof AnimalEntity) {
            return this.aimTargets.isSelected("Animals");
        }
        if (entity instanceof MobEntity) {
            return this.aimTargets.isSelected("Mobs");
        }
        if (entity instanceof ArmorStandEntity) {
            return this.aimTargets.isSelected("Armor Stands");
        }
        return false;
    }

    private boolean isInvisibleAimAllowed() {
        return (Boolean)this.hitInvisibleSetting.getValue() != false || this.aimTargets.isSelected("Invisible");
    }

    private Vec3d getAimPoint(Entity entity) {
        return entity.getEntityPos().add(0.0, (double)entity.getHeight() * (Double)this.aimHeightSetting.getValue(), 0.0);
    }

    private double getAngleTo(Vec3d eyePos, Vec3d lookVec, Entity entity) {
        Vec3d targetVec = this.getAimPoint(entity).subtract(eyePos);
        double length = targetVec.length();
        if (length < 0.001) {
            return 0.0;
        }
        targetVec = targetVec.multiply(1.0 / length);
        double dot = lookVec.x * targetVec.x + lookVec.y * targetVec.y + lookVec.z * targetVec.z;
        return Math.toDegrees(Math.acos(MathHelper.clamp((double)dot, (double)-1.0, (double)1.0)));
    }

    private double[] calculateRotations(MinecraftClient client, Entity entity) {
        Vec3d eyePos = client.player.getEyePos();
        boolean humanized = (Boolean)this.microMovementsSetting.getValue();
        double height = (Double)this.aimHeightSetting.getValue();
        double adjustedHeight = humanized ? height + this.heightNoise : height;
        double offsetX = 0.0;
        double offsetY = 0.0;
        double offsetZ = 0.0;
        if (((Boolean)this.multipointSetting.getValue()).booleanValue()) {
            double horizontalRadius = (double)entity.getWidth() * 0.5;
            offsetX = this.currentPointX * horizontalRadius;
            offsetY = this.currentPointY;
            offsetZ = this.currentPointZ * horizontalRadius;
        }
        double clampedHeight = MathHelper.clamp((double)(adjustedHeight + offsetY), (double)0.05, (double)0.95);
        Vec3d targetPoint = entity.getEntityPos().add(offsetX, (double)entity.getHeight() * clampedHeight, offsetZ);
        double diffX = targetPoint.x - eyePos.x;
        double diffY = targetPoint.y - eyePos.y;
        double diffZ = targetPoint.z - eyePos.z;
        double horizontal = Math.sqrt(diffX * diffX + diffZ * diffZ);
        double yaw = horizontal < 0.001 ? (double)client.player.getYaw() : Math.toDegrees(Math.atan2(-diffX, diffZ));
        double distance = Math.sqrt(diffX * diffX + diffY * diffY + diffZ * diffZ);
        double pitch = distance < 0.001 ? (double)client.player.getPitch() : -Math.toDegrees(Math.asin(MathHelper.clamp((double)(diffY / distance), (double)-1.0, (double)1.0)));
        return new double[]{yaw, pitch};
    }

    private void drawFovRadius() {
        int height;
        if (!((Boolean)this.drawFovRadiusSetting.getValue()).booleanValue() || LegitAura.mc.player == null || LegitAura.mc.world == null || LegitAura.mc.currentScreen != null || mc.getWindow() == null) {
            return;
        }
        int width = mc.getWindow().getScaledWidth();
        float radius = this.calculateFovRadius(width, height = mc.getWindow().getScaledHeight());
        if (radius < 1.0f) {
            return;
        }
        float diameter = radius * 2.0f;
        int color = this.aimTarget != null ? ColorUtil.rgba(127, 242, 255, 165) : ColorUtil.rgba(255, 255, 255, 95);
        Render2D.outline360((float)width * 0.5f - radius, (float)height * 0.5f - radius, diameter, diameter, radius, 1.2f, color, Render2D.outline360Range(0.0f, 360.0f, color));
    }

    private float calculateFovRadius(int width, int height) {
        double gameFov;
        float maxRadius = Math.max(0.0f, (float)Math.min(width, height) * 0.5f - 2.0f);
        if (maxRadius <= 0.0f) {
            return 0.0f;
        }
        double aimFov = (Double)this.fovSetting.getValue();
        if (aimFov >= (gameFov = MathHelper.clamp((double)((Integer)LegitAura.mc.options.getFov().getValue()).intValue(), (double)30.0, (double)170.0))) {
            return maxRadius;
        }
        double aimHalf = MathHelper.clamp((double)(aimFov * 0.5), (double)0.1, (double)89.9);
        double gameHalf = MathHelper.clamp((double)(gameFov * 0.5), (double)1.0, (double)89.9);
        double radius = Math.tan(Math.toRadians(aimHalf)) / Math.tan(Math.toRadians(gameHalf)) * ((double)Math.min(width, height) * 0.5);
        return (float)MathHelper.clamp((double)radius, (double)0.0, (double)maxRadius);
    }

    private void resetAimState() {
        this.worldKey = null;
        this.resetAimMotionState();
    }

    private void resetAimMotionState() {
        this.aimTarget = null;
        this.targetAcquiredAtMs = 0L;
        this.lastFrameNs = 0L;
        this.lastRenderAimNs = 0L;
        this.previousYawStep = 0.0;
        this.previousPitchStep = 0.0;
        this.aimYawVelocity = 0.0;
        this.aimPitchVelocity = 0.0;
        this.currentPointX = 0.0;
        this.currentPointY = 0.0;
        this.currentPointZ = 0.0;
        this.nextPointX = 0.0;
        this.nextPointY = 0.0;
        this.nextPointZ = 0.0;
        this.nextPointChangeAtMs = 0L;
        this.randomizeProfile();
    }

    private void randomizeProfile() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        this.yawWavePhase = random.nextDouble(Math.PI * 2);
        this.pitchWavePhase = random.nextDouble(Math.PI * 2);
        this.yawWaveSpeed = random.nextDouble(0.08, 0.25);
        this.pitchWaveSpeed = random.nextDouble(0.06, 0.2);
        this.speedMultiplier = random.nextDouble(0.75, 1.25);
        this.heightNoise = random.nextDouble(-0.02, 0.02);
        this.heightNoiseUpdatedAtMs = System.currentTimeMillis();
        this.pointLerpSpeed = random.nextDouble(0.025, 0.065);
        this.randomizePoint(random);
    }

    private void randomizePoint(ThreadLocalRandom random) {
        this.nextPointX = random.nextDouble(-0.35, 0.35);
        this.nextPointY = random.nextDouble(-0.12, 0.12);
        this.nextPointZ = random.nextDouble(-0.35, 0.35);
        this.nextPointChangeAtMs = System.currentTimeMillis() + random.nextLong(600L, 1900L);
        this.pointLerpSpeed = random.nextDouble(0.008, 0.025);
    }

    private boolean isHoldingWeapon(MinecraftClient client) {
        if (client.player == null) {
            return false;
        }
        Item item = client.player.getMainHandStack().getItem();
        return item == Items.WOODEN_SWORD || item == Items.STONE_SWORD || item == Items.IRON_SWORD || item == Items.GOLDEN_SWORD || item == Items.DIAMOND_SWORD || item == Items.NETHERITE_SWORD || item instanceof AxeItem || item instanceof TridentItem || item instanceof MaceItem;
    }

    private boolean hasArmor(LivingEntity entity) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = entity.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            return true;
        }
        return false;
    }

    private boolean isBlockedByWall(MinecraftClient client, Vec3d from, Vec3d to) {
        if (client.world == null) {
            return false;
        }
        BlockHitResult hitResult = client.world.raycast(new RaycastContext(from, to, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)client.player));
        if (hitResult.getType() == HitResult.Type.MISS) {
            return false;
        }
        BlockState state = client.world.getBlockState(hitResult.getBlockPos());
        return state.isFullCube((BlockView)client.world, hitResult.getBlockPos()) && state.isOpaqueFullCube();
    }

    private double clampStep(double value, double previousValue, double maxDelta) {
        double delta = value - previousValue;
        if (Math.abs(delta) > maxDelta) {
            return previousValue + Math.signum(delta) * maxDelta;
        }
        return value;
    }

    private double smoothStep(double previousValue, double targetValue, double response) {
        double clampedResponse = MathHelper.clamp((double)response, (double)0.05, (double)1.0);
        return previousValue + (targetValue - previousValue) * clampedResponse;
    }

    private double clampToRemaining(double step, double remaining) {
        if (Math.abs(step) > Math.abs(remaining)) {
            return remaining;
        }
        return step;
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        if (!((Boolean)this.triggerEnabled.getValue()).booleanValue()) {
            return;
        }
        MinecraftClient client = event.getClient();
        if (client == null || client.player == null || client.world == null) {
            this.targetSelector.releaseTarget();
            this.triggerTarget = null;
            return;
        }
        this.attackPerpetrator.tick();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!((Boolean)this.triggerEnabled.getValue()).booleanValue()) {
            return;
        }
        this.attackPerpetrator.onPacket(event);
    }

    @SubscribeEvent
    private void onRotationUpdate(RotationUpdateEvent event) {
        if (!((Boolean)this.triggerEnabled.getValue()).booleanValue()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            this.targetSelector.releaseTarget();
            this.triggerTarget = null;
            return;
        }
        if (BaritoneMovementHelper.isBaritoneActive(client.player)) {
            this.targetSelector.releaseTarget();
            this.triggerTarget = null;
            return;
        }
        if (event.getPhase() == EventPhase.PRE) {
            this.triggerTarget = this.updateTriggerTarget(client);
            return;
        }
        if (event.getPhase() == EventPhase.POST && this.triggerTarget != null) {
            this.attackPerpetrator.performTriggerAttack(this.getConfig(client), this);
        }
    }

    private LivingEntity updateTriggerTarget(MinecraftClient client) {
        TargetFinder.EntityFilter filter = new TargetFinder.EntityFilter((Set)this.triggerTargets.getValue());
        float range = this.attackRange.getFloat();
        this.targetSelector.searchTargets(client.world.getEntities(), range, 360.0f, this.isAttackSettingSelected("Ignore Walls"), filter::isValid);
        this.targetSelector.validateTarget(filter::isValid);
        return this.targetSelector.getCurrentTarget();
    }

    public StrikerConstructor.AttackPerpetratorConfigurable getConfig(MinecraftClient client) {
        float range = this.attackRange.getFloat();
        Pair<Vec3d, Box> point = this.pointFinder.computeVector(this.triggerTarget, range, AngleConnection.INSTANCE.getRotation(), this.getSmoothMode().randomValue(), this.isAttackSettingSelected("Ignore Walls"));
        Vec3d computedPoint = (Vec3d)point.getLeft();
        Box hitbox = (Box)point.getRight();
        Angle angle = MathAngle.fromVec3d(computedPoint.subtract(client.player.getEyePos()));
        return new StrikerConstructor.AttackPerpetratorConfigurable(this.triggerTarget, angle, range, (Set)this.attackSetting.getValue(), null, hitbox, this.isAttackSettingSelected("Only Critical"), (Boolean)this.tpsSync.getValue(), false);
    }

    public RotateConstructor getSmoothMode() {
        return LinearConstructor.INSTANCE;
    }

    private boolean isAttackSettingSelected(String ... names) {
        for (String name : names) {
            if (!this.attackSetting.isSelected(name)) continue;
            return true;
        }
        return false;
    }

    @Override
    public int getAttackDelayMs() {
        return Math.max(0, ((Double)this.attackDelay.getValue()).intValue());
    }

    @Override
    public boolean isResetSprintLegit() {
        return this.sprintReset.is("Legit");
    }

    @Override
    public boolean shouldPassHitChance() {
        return !this.isAttackSettingSelected("Hit Chance") || MathUtils.getRandom(0.0f, 100.0f) < this.hitChance.getFloat();
    }

    @Override
    public boolean isOnlyCrits() {
        return this.isAttackSettingSelected("Only Critical");
    }

    @Override
    public boolean isSmartCritsEnabled() {
        return this.isOnlyCrits() && (Boolean)this.smartCrits.getValue() != false;
    }

    @Override
    public long getActivationTimeMs() {
        return 0L;
    }
}

