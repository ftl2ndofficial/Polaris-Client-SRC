package polaris.api.module.impl.combat;

import java.util.Set;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.Pair;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.RotationUpdateEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.types.EventPhase;
import polaris.api.events.types.EventPriority;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConfig;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.attack.StrikerConstructor;
import polaris.api.module.impl.combat.aura.context.AutoRegressionContext;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.rotations.AiAngle;
import polaris.api.module.impl.combat.aura.rotations.CustomAngle;
import polaris.api.module.impl.combat.aura.rotations.FovSnapAngle;
import polaris.api.module.impl.combat.aura.rotations.FtNewAngle;
import polaris.api.module.impl.combat.aura.rotations.LegitAngle;
import polaris.api.module.impl.combat.aura.rotations.MatrixAngle;
import polaris.api.module.impl.combat.aura.rotations.SnapAngle;
import polaris.api.module.impl.combat.aura.rotations.SpookyFinalAngle;
import polaris.api.module.impl.combat.aura.target.MultiPoint;
import polaris.api.module.impl.combat.aura.target.TargetFinder;
import polaris.api.module.impl.combat.aura.util.TaskPriority;
import polaris.api.module.impl.movement.ElytraTarget;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.screens.ailab.AiLabScreen;
import polaris.screens.rotationbuilder.RotationBuilderScreen;
import polaris.utils.modules.warden.rotation.FreeLookController;
import polaris.utils.modules.warden.rotation.RotationController;
import polaris.utils.player.BaritoneMovementHelper;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;

public class AuraModule
extends Module {
    private static AuraModule instance;
    public static LivingEntity target;
    private final TargetFinder targetSelector = new TargetFinder();
    private final MultiPoint pointFinder = new MultiPoint();
    private final StrikerConstructor attackPerpetrator = new StrikerConstructor();
    public final ModeSetting mode = this.register(new ModeSetting("Mode", "Aura rotation mode.", "Matrix", "Matrix", "Snap", "SpookyTime", "FT-New", "Legit", "FOV", "Custom"));
    public final NumberSetting timeOnTick = this.register(new NumberSetting("Snap Hold", "How long Snap keeps target after hit.", 50.0, 1.0, 300.0, 1.0));
    public final NumberSetting speedValue = this.register(new NumberSetting("Snap Speed", "Snap enter/return speed.", 50.0, 15.0, 180.0, 1.0));
    public final ModeSetting snapMode = this.register(new ModeSetting("Snap Style", "FOV/Snap sub-style.", "Fast", "Fast", "Smooth", "Random"));
    public final NumberSetting legitSpeed = this.register(new NumberSetting("Legit Speed", "Legit yaw blend speed (metaculture DirectAimStrategy).", 0.08, 0.02, 0.4, 0.01));
    public final NumberSetting aiJitter = this.register(new NumberSetting("AI Jitter", "AI residual jitter strength.", 1.0, 0.0, 2.0, 0.05));
    public final BooleanSetting aiHumanMisses = this.register(new BooleanSetting("AI Human Misses", "Occasionally overshoot like a human.", false));
    public final BooleanSetting aiDebugLog = this.register(new BooleanSetting("AI Debug Log", "Log AI train/replay debug to chat and file.", false));
    public final ButtonSetting aiLabButton = this.register(new ButtonSetting("AI Lab", "Open AI Lab (train / learn / compare).", () -> MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen((Screen)new AiLabScreen()))));
    public final ButtonSetting customBuilderButton = this.register(new ButtonSetting("\u041a\u043e\u043d\u0441\u0442\u0440\u0443\u043a\u0442\u043e\u0440 \u0440\u043e\u0442\u0430\u0446\u0438\u0438", "Open Custom rotation builder.", () -> MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen((Screen)new RotationBuilderScreen()))));
    public final NumberSetting funTimeFov = this.register(new NumberSetting("FOV", "FOV cone radius from crosshair (degrees).", 90.0, 5.0, 180.0, 1.0));
    public final NumberSetting attackRange = this.register(new NumberSetting("Range", "Maximum attack distance.", 3.0, 2.5, 6.0, 0.1));
    public final NumberSetting lookRange = this.register(new NumberSetting("Look Range", "Extra target search distance.", 1.5, 0.5, 10.0, 0.1));
    public final MultiModeSetting targetType = this.register(new MultiModeSetting("Targets", "Target type filter.", new String[]{"Players", "Friends", "Mobs", "Animals", "Invisible", "Armor Stands"}, "Players"));
    public final ModeSetting targetPriority = this.register(new ModeSetting("Priority", "Target sort priority.", "Distance", "Distance", "Health", "Armor", "FOV", "Combined"));
    public final MultiModeSetting options = this.register(new MultiModeSetting("Options", "Aura options.", new String[]{"Pause While Using", "Ignore Walls", "Release Shield", "Sync TPS"}, "Pause While Using"));
    public final ModeSetting moveFix = this.register(new ModeSetting("Move Fix", "Movement correction mode.", "Focused", "Focused", "Free", "Chase", "Target"));
    public final BooleanSetting onlyCriticals = this.register(new BooleanSetting("Only Crits", "Attack only with critical hits.", true));
    public final BooleanSetting smartCriticals = this.register(new BooleanSetting("Smart Crits", "Only force smart criticals while jumping.", false));
    private final MatrixAngle matrixSmooth = new MatrixAngle();
    private final SnapAngle snapSmooth = new SnapAngle();
    private final SpookyFinalAngle spookySmooth = new SpookyFinalAngle();
    private final FtNewAngle ftNewAngle = new FtNewAngle();
    private final LegitAngle legitAngle = new LegitAngle();
    private final FovSnapAngle fovSnapAngle = new FovSnapAngle();
    private final CustomAngle customAngle = new CustomAngle();
    private final AiAngle aiAngle = new AiAngle();
    private final LinearConstructor linearSmooth = new LinearConstructor();
    private LivingEntity lastTarget;
    private long activationTimeMs;
    private float tps = 20.0f;
    private float adjustTicks;
    private long timestamp;
    private int reducedHitboxAttackCounter;
    private boolean wasForwardPressed;
    private boolean wasBackPressed;
    private boolean wasLeftPressed;
    private boolean wasRightPressed;
    private boolean wasJumpPressed;
    private boolean keysOverridden;
    private boolean inventoryOpened;
    private boolean packetsHeld;

    public AuraModule() {
        super("Aura", "Automatically attacks nearby targets.", ModuleCategory.COMBAT);
        this.timeOnTick.visibleWhen(() -> this.mode.is("Snap"));
        this.speedValue.visibleWhen(() -> this.mode.is("Snap"));
        this.snapMode.visibleWhen(() -> this.mode.is("FOV") || this.mode.is("Snap"));
        this.legitSpeed.visibleWhen(() -> this.mode.is("Legit"));
        this.aiJitter.visibleWhen(() -> this.mode.is("AI"));
        this.aiHumanMisses.visibleWhen(() -> this.mode.is("AI"));
        this.aiDebugLog.visibleWhen(() -> this.mode.is("AI"));
        this.aiLabButton.visibleWhen(() -> this.mode.is("AI"));
        this.customBuilderButton.visibleWhen(() -> this.mode.is("Custom"));
        this.funTimeFov.visibleWhen(() -> this.mode.is("FOV"));
        this.smartCriticals.visibleWhen(this.onlyCriticals::getValue);
        instance = this;
    }

    public static AuraModule getInstance() {
        return instance;
    }

    public static float activeTps() {
        return instance == null ? 20.0f : AuraModule.instance.tps;
    }

    @Override
    protected void onEnable() {
        this.activationTimeMs = System.currentTimeMillis();
        this.timestamp = System.nanoTime();
        this.tps = 20.0f;
        this.adjustTicks = 0.0f;
        this.reducedHitboxAttackCounter = 0;
        AutoRegressionContext context = AutoRegressionContext.getInstance();
        context.setCdMinecraft(83L);
        context.hitContentClear();
    }

    @Override
    protected void onDisable() {
        this.activationTimeMs = 0L;
        this.timestamp = 0L;
        this.tps = 20.0f;
        this.adjustTicks = 0.0f;
        this.reducedHitboxAttackCounter = 0;
        this.targetSelector.releaseTarget();
        target = null;
        this.lastTarget = null;
        this.attackPerpetrator.getAttackHandler().resetPendingState();
        AutoRegressionContext.getInstance().hitContentClear();
        this.lastTarget = null;
        this.legitAngle.reset();
        this.ftNewAngle.reset();
        this.fovSnapAngle.reset();
        this.customAngle.reset();
        this.aiAngle.reset();
        this.finishRotationOnRelease(MinecraftClient.getInstance());
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client == null || client.player == null || client.world == null) {
            this.targetSelector.releaseTarget();
            target = null;
            this.releaseAimState();
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    private void onPreTick(TickEvent.Pre event) {
        MinecraftClient client = event.getClient();
        if (client == null || client.player == null || client.world == null) {
            return;
        }
        this.attackPerpetrator.tick();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        this.attackPerpetrator.onPacket(event);
        if (!(this.isSyncWithTpsEnabled() && event.isReceive() && event.getPacket() instanceof WorldTimeUpdateS2CPacket)) {
            return;
        }
        long currentTime = System.nanoTime();
        if (this.timestamp == 0L) {
            this.timestamp = currentTime;
            return;
        }
        long delay = currentTime - this.timestamp;
        if (delay <= 0L) {
            this.timestamp = currentTime;
            return;
        }
        float boundedTPS = MathHelper.clamp((float)(20.0f * (1.0E9f / (float)delay)), (float)0.0f, (float)20.0f);
        this.tps = (float)this.limitDecimals(boundedTPS, 2);
        this.adjustTicks = boundedTPS - 20.0f;
        this.timestamp = currentTime;
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        boolean shouldPrepareAttack;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isEnabled() || client.player == null || client.world == null || event.getInput() == null) {
            return;
        }
        if (BaritoneMovementHelper.isBaritoneActive(client.player)) {
            return;
        }
        PlayerInput input = event.getInput();
        if (target == null || !target.isAlive()) {
            return;
        }
        boolean inWater = client.player.isTouchingWater() || client.player.isSubmergedInWater();
        StrikeManager attackHandler = this.getAttackHandlerRaw();
        attackHandler.syncShieldState();
        boolean targetFix = this.moveFix.is("Target");
        boolean chaseFix = this.moveFix.is("Chase");
        boolean focusedFixSelected = this.moveFix.is("Focused");
        StrikerConstructor.AttackPerpetratorConfigurable config = this.getConfig();
        float targetDistance = client.player.distanceTo((Entity)target);
        boolean bl = shouldPrepareAttack = attackHandler.canAttack(config, 1) && targetDistance <= this.attackDistance() && !inWater;
        if (focusedFixSelected && shouldPrepareAttack) {
            event.setDirectionalLow(false, false, false, false);
        }
        if (!focusedFixSelected && shouldPrepareAttack) {
            event.setSprinting(false);
            client.player.setSprinting(false);
        }
        if (target != null && attackHandler.canAttack(config, 1) && client.player.distanceTo((Entity)target) <= this.attackDistance() && !client.player.isSwimming()) {
            event.setDirectionalLow(false, false, false, false);
        }
        if (!(focusedFixSelected || targetFix || chaseFix)) {
            PlayerInput patchedInput = event.getInput();
            event.setInput(new PlayerInput(input.comp_3159(), input.comp_3160(), input.comp_3161(), input.comp_3162(), input.comp_3163(), input.comp_3164(), patchedInput.comp_3165()));
        }
        if (focusedFixSelected && shouldPrepareAttack) {
            event.setDirectionalLow(false, false, false, false);
        }
        boolean w = client.options.forwardKey.isPressed();
        boolean s = client.options.backKey.isPressed();
        boolean a = client.options.leftKey.isPressed();
        boolean d = client.options.rightKey.isPressed();
        if (inWater) {
            return;
        }
        if (targetFix && (client.options.forwardKey.isPressed() || client.options.backKey.isPressed() || client.options.leftKey.isPressed() || client.options.rightKey.isPressed())) {
            this.moveToward(event, client.player.getEntityPos(), target.getEntityPos(), AngleConnection.INSTANCE.getRotation().getYaw());
            return;
        }
        if (!chaseFix) {
            return;
        }
        if (!(w || s || a || d)) {
            return;
        }
        Vec3d playerPos = client.player.getEntityPos();
        Box targetBox = target.getBoundingBox();
        Vec3d center = targetBox.getCenter();
        float targetYaw = target.getYaw();
        double rad = Math.toRadians(targetYaw);
        Vec3d forwardDir = new Vec3d(-Math.sin(rad), 0.0, Math.cos(rad)).normalize();
        Vec3d rightDir = new Vec3d(-forwardDir.z, 0.0, forwardDir.x).normalize();
        Vec3d leftDir = rightDir.multiply(-1.0);
        double offset = (double)target.getWidth() / 2.0 + 0.1;
        Vec3d offsetVec = Vec3d.ZERO;
        if (w) {
            offsetVec = offsetVec.add(forwardDir);
        }
        if (s) {
            offsetVec = offsetVec.add(forwardDir.multiply(-1.0));
        }
        if (a) {
            offsetVec = offsetVec.add(leftDir);
        }
        if (d) {
            offsetVec = offsetVec.add(rightDir);
        }
        Vec3d moveTargetVec = center;
        if (offsetVec.lengthSquared() > 0.0) {
            moveTargetVec = center.add(offsetVec.normalize().multiply(offset));
        }
        this.moveToward(event, playerPos, moveTargetVec, AngleConnection.INSTANCE.getRotation().getYaw());
    }

    @SubscribeEvent
    private void onRotationUpdate(RotationUpdateEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isEnabled() || client.player == null || client.world == null) {
            return;
        }
        if (BaritoneMovementHelper.isBaritoneActive(client.player)) {
            this.targetSelector.releaseTarget();
            target = null;
            this.lastTarget = null;
            return;
        }
        if (event.getPhase() == EventPhase.PRE) {
            target = this.updateTarget();
            if (target != null && this.isTargetInsideFov(target)) {
                this.rotateToTarget(this.getConfig());
                this.lastTarget = target;
            } else {
                if (target != null && !this.isTargetInsideFov(target)) {
                    this.targetSelector.releaseTarget();
                    target = null;
                }
                if (this.lastTarget != null) {
                    this.lastTarget = null;
                    this.releaseAimState();
                }
            }
            return;
        }
        if (event.getPhase() == EventPhase.POST && target != null && this.isTargetInsideFov(target)) {
            this.performAuraAttack(this.getConfig());
        }
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (!this.isEnabled() || event.getLayer() != DrawEvent.Layer.GAME) {
            return;
        }
        if (this.mode.is("Legit") && target != null && target.isAlive()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                FreeLookController.beginMouseCapture();
                Angle next = this.legitAngle.stepFrame((Entity)target);
                client.player.setYaw(next.getYaw());
                client.player.headYaw = next.getYaw();
            }
        }
        if (this.mode.is("FOV")) {
            this.drawFunTimeFovCircle();
        }
    }

    public float finalDistance() {
        ElytraTarget elytraTarget = ElytraTarget.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.player.isGliding() && elytraTarget != null && elytraTarget.isEnabled()) {
            return elytraTarget.getRange();
        }
        return this.attackRange.getFloat() + this.lookRange.getFloat();
    }

    public float attackDistance() {
        return this.attackRange.getFloat();
    }

    public StrikerConstructor.AttackPerpetratorConfigurable getConfig() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (target == null || client.player == null) {
            Box fallbackBox = client.player != null ? client.player.getBoundingBox() : new Box(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
            return new StrikerConstructor.AttackPerpetratorConfigurable((LivingEntity)client.player, MathAngle.cameraAngle(), this.attackDistance(), (Set)this.options.getValue(), this.mode, fallbackBox, (Boolean)this.onlyCriticals.getValue());
        }
        Pair<Vec3d, Box> point = this.pointFinder.computeVector(target, this.attackDistance(), AngleConnection.INSTANCE.getRotation(), this.getSmoothMode().randomValue(), this.options.isSelected("Ignore Walls"));
        Vec3d computedPoint = (Vec3d)point.getLeft();
        Box box = this.adjustAttackBox((Box)point.getRight());
        if (client.player.isGliding() && target.isGliding()) {
            Vec3d targetVelocity = target.getVelocity();
            double targetSpeed = targetVelocity.horizontalLength();
            float leadTicks = 0.0f;
            ElytraTarget elytraTarget = ElytraTarget.getInstance();
            if (ElytraTarget.shouldElytraTarget && elytraTarget != null && elytraTarget.isEnabled()) {
                leadTicks = elytraTarget.getForward();
            }
            if (targetSpeed > 0.35) {
                Vec3d predictedPos = target.getEntityPos().add(targetVelocity.multiply((double)leadTicks));
                computedPoint = predictedPos.add(0.0, (double)target.getHeight() / 2.0, 0.0);
                box = this.adjustAttackBox(new Box(predictedPos.x - (double)target.getWidth() / 2.0, predictedPos.y, predictedPos.z - (double)target.getWidth() / 2.0, predictedPos.x + (double)target.getWidth() / 2.0, predictedPos.y + (double)target.getHeight(), predictedPos.z + (double)target.getWidth() / 2.0));
            }
        }
        Angle angle = MathAngle.fromVec3d(computedPoint.subtract(client.player.getEyePos()));
        return new StrikerConstructor.AttackPerpetratorConfigurable(target, angle, this.attackDistance(), (Set)this.options.getValue(), this.mode, box, (Boolean)this.onlyCriticals.getValue(), this.options.isSelected("Sync TPS"), false);
    }

    public AngleConfig getRotationConfig() {
        return new AngleConfig(this.getSmoothMode(), true, this.moveFix.is("Free"));
    }

    public RotateConstructor getSmoothMode() {
        MinecraftClient client = MinecraftClient.getInstance();
        ElytraTarget elytraTarget = ElytraTarget.getInstance();
        if (client.player != null && client.player.isGliding() && elytraTarget != null && elytraTarget.isEnabled()) {
            return this.linearSmooth;
        }
        return switch ((String)this.mode.getValue()) {
            case "Matrix" -> this.matrixSmooth;
            case "Snap" -> this.snapSmooth;
            case "SpookyTime" -> this.spookySmooth;
            case "FT-New" -> this.ftNewAngle;
            case "Legit" -> this.legitAngle;
            case "FOV" -> this.fovSnapAngle;
            case "Custom" -> this.customAngle;
            default -> this.linearSmooth;
        };
    }

    private void applyTargetOrChaseCorrection(InputEvent event, MinecraftClient client) {
        boolean attackReady;
        LivingEntity currentTarget = target;
        if (currentTarget == null || !currentTarget.isAlive() || client.player.isTouchingWater() || client.player.isSubmergedInWater()) {
            return;
        }
        if (!(this.moveFix.is("Target") || this.moveFix.is("Chase") || this.moveFix.is("Focused"))) {
            return;
        }
        StrikeManager attackHandler = this.getAttackHandlerRaw();
        if (attackHandler == null) {
            return;
        }
        boolean bl = attackReady = attackHandler.canAttack(this.getConfig(), 1) && client.player.distanceTo((Entity)currentTarget) <= this.attackDistance();
        if (this.moveFix.is("Focused")) {
            if (attackReady) {
                event.setDirectionalLow(false, false, false, false);
            }
            return;
        }
        if (this.moveFix.is("Target")) {
            this.moveToward(event, client.player.getEntityPos(), currentTarget.getEntityPos(), AngleConnection.INSTANCE.getMoveRotation().getYaw());
            return;
        }
        PlayerInput input = event.getInput();
        if (!(input.comp_3159() || input.comp_3160() || input.comp_3161() || input.comp_3162())) {
            return;
        }
        Vec3d playerPos = client.player.getEntityPos();
        Vec3d center = currentTarget.getBoundingBox().getCenter();
        float targetYaw = currentTarget.getYaw();
        double rad = Math.toRadians(targetYaw);
        Vec3d forwardDir = new Vec3d(-Math.sin(rad), 0.0, Math.cos(rad)).normalize();
        Vec3d rightDir = new Vec3d(-forwardDir.z, 0.0, forwardDir.x).normalize();
        Vec3d offsetVec = Vec3d.ZERO;
        if (input.comp_3159()) {
            offsetVec = offsetVec.add(forwardDir);
        }
        if (input.comp_3160()) {
            offsetVec = offsetVec.add(forwardDir.multiply(-1.0));
        }
        if (input.comp_3161()) {
            offsetVec = offsetVec.add(rightDir.multiply(-1.0));
        }
        if (input.comp_3162()) {
            offsetVec = offsetVec.add(rightDir);
        }
        double offset = (double)currentTarget.getWidth() / 2.0 + 0.1;
        Vec3d moveTarget = offsetVec.lengthSquared() > 0.0 ? center.add(offsetVec.normalize().multiply(offset)) : center;
        this.moveToward(event, playerPos, moveTarget, AngleConnection.INSTANCE.getMoveRotation().getYaw());
    }

    private void moveToward(InputEvent event, Vec3d playerPos, Vec3d targetPos, float yaw) {
        Vec3d targetFlat = new Vec3d(targetPos.x, playerPos.y, targetPos.z);
        Vec3d dir = targetFlat.subtract(playerPos);
        if (dir.lengthSquared() < 1.0E-7) {
            event.setDirectionalLow(false, false, false, false);
            return;
        }
        float moveAngle = (float)Math.toDegrees(Math.atan2(dir.z, dir.x)) - 90.0f;
        float angleDiff = MathHelper.wrapDegrees((float)(moveAngle - yaw));
        boolean forward = false;
        boolean back = false;
        boolean left = false;
        boolean right = false;
        if (angleDiff >= -22.5f && angleDiff < 22.5f) {
            forward = true;
        } else if (angleDiff >= 22.5f && angleDiff < 67.5f) {
            forward = true;
            right = true;
        } else if (angleDiff >= 67.5f && angleDiff < 112.5f) {
            right = true;
        } else if (angleDiff >= 112.5f && angleDiff < 157.5f) {
            back = true;
            right = true;
        } else if (angleDiff >= -67.5f && angleDiff < -22.5f) {
            forward = true;
            left = true;
        } else if (angleDiff >= -112.5f && angleDiff < -67.5f) {
            left = true;
        } else if (angleDiff >= -157.5f && angleDiff < -112.5f) {
            back = true;
            left = true;
        } else {
            back = true;
        }
        event.setDirectionalLow(forward, back, left, right);
    }

    public boolean shouldCancelInteractItem(Hand hand) {
        if (this.shouldCancelUseInteractions()) {
            return true;
        }
        StrikeManager attackHandler = this.getAttackHandler();
        return attackHandler != null && attackHandler.shouldCancelShieldUse(hand);
    }

    public boolean shouldSuppressAirUsePacket(Hand hand) {
        return this.shouldCancelInteractItem(hand);
    }

    public boolean shouldCancelInteractBlock() {
        if (this.shouldCancelUseInteractions()) {
            return true;
        }
        StrikeManager attackHandler = this.getAttackHandler();
        return attackHandler != null && attackHandler.shouldCancelUseItemOn();
    }

    public boolean shouldSuppressBlockUsePacket() {
        return this.shouldCancelInteractBlock();
    }

    public boolean shouldCancelEntityInteraction() {
        if (this.shouldCancelUseInteractions()) {
            return true;
        }
        StrikeManager attackHandler = this.getAttackHandler();
        return attackHandler != null && attackHandler.shouldCancelEntityInteraction();
    }

    public boolean shouldSuppressEntityUsePacket() {
        return this.shouldCancelEntityInteraction();
    }

    public boolean shouldBlockUseInteractions() {
        return false;
    }

    public boolean shouldPauseForUse() {
        return false;
    }

    public boolean shouldCancelUseInteractions() {
        return false;
    }

    public boolean isSyncWithTpsEnabled() {
        return this.options.isSelected("Sync TPS");
    }

    public StrikeManager getAttackHandler() {
        return this.isEnabled() ? this.attackPerpetrator.getAttackHandler() : null;
    }

    public StrikeManager getAttackHandlerRaw() {
        return this.attackPerpetrator.getAttackHandler();
    }

    public boolean hasQueuedAttack() {
        return false;
    }

    public void flushQueuedAttack() {
    }

    public ModeSetting getMode() {
        return this.mode;
    }

    public NumberSetting getTimeOnTick() {
        return this.timeOnTick;
    }

    public NumberSetting getSpeedValue() {
        return this.speedValue;
    }

    public NumberSetting getLegitSpeed() {
        return this.legitSpeed;
    }

    public ModeSetting getSnapMode() {
        return this.snapMode;
    }

    public NumberSetting getAiJitter() {
        return this.aiJitter;
    }

    public BooleanSetting getAiHumanMisses() {
        return this.aiHumanMisses;
    }

    public BooleanSetting getAiDebugLog() {
        return this.aiDebugLog;
    }

    public NumberSetting getAimAssistSpeed() {
        return null;
    }

    public NumberSetting getAimAssistSmoothness() {
        return null;
    }

    public NumberSetting getRange() {
        return this.attackRange;
    }

    public NumberSetting getLookRange() {
        return this.lookRange;
    }

    public NumberSetting getFunTimeFov() {
        return this.funTimeFov;
    }

    public boolean isFunTimeFovMode() {
        return this.mode.is("FOV");
    }

    public boolean isTargetInsideAuraFov(LivingEntity entity) {
        return this.isTargetInsideFov(entity);
    }

    public MultiModeSetting getTargets() {
        return this.targetType;
    }

    public ModeSetting getTargetPriority() {
        return this.targetPriority;
    }

    public MultiModeSetting getOptions() {
        return this.options;
    }

    public ModeSetting getMoveFix() {
        return this.moveFix;
    }

    public BooleanSetting getOnlyCrits() {
        return this.onlyCriticals;
    }

    public BooleanSetting getOnlyCriticals() {
        return this.onlyCriticals;
    }

    public BooleanSetting getSmartCrits() {
        return this.smartCriticals;
    }

    public BooleanSetting getSmartCriticals() {
        return this.smartCriticals;
    }

    public boolean isLegitMode() {
        return this.mode.is("Legit");
    }

    public boolean isLegitPitchCorrecting() {
        return false;
    }

    public long getActivationTimeMs() {
        return this.activationTimeMs;
    }

    public float getTps() {
        return this.tps;
    }

    public float getAdjustTicks() {
        return this.adjustTicks;
    }

    private LivingEntity updateTarget() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            this.targetSelector.releaseTarget();
            return null;
        }
        TargetFinder.EntityFilter filter = new TargetFinder.EntityFilter((Set)this.targetType.getValue());
        float maxFov = this.isFunTimeFovMode() ? this.funTimeFov.getFloat() : 360.0f;
        this.targetSelector.searchTargets(client.world.getEntities(), this.finalDistance(), maxFov, this.options.isSelected("Ignore Walls"), filter::isValid);
        this.targetSelector.validateTarget(filter::isValid);
        LivingEntity found = this.targetSelector.getCurrentTarget();
        if (found != null && this.isFunTimeFovMode() && !this.isTargetInsideFov(found)) {
            this.targetSelector.releaseTarget();
            return null;
        }
        return this.targetSelector.getCurrentTarget();
    }

    public boolean isTargetInsideFov(LivingEntity entity) {
        if (!this.isFunTimeFovMode() || entity == null) {
            return true;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return false;
        }
        Angle toTarget = MathAngle.calculateAngle(entity.getBoundingBox().getCenter());
        double angleDiff = AngleConnection.computeRotationDifference(MathAngle.cameraAngle(), toTarget);
        return angleDiff <= (Double)this.funTimeFov.getValue();
    }

    private void drawFunTimeFovCircle() {
        int height;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.currentScreen != null || client.getWindow() == null) {
            return;
        }
        int width = client.getWindow().getScaledWidth();
        float radius = this.calculateFovCircleRadius(width, height = client.getWindow().getScaledHeight());
        if (radius < 1.0f) {
            return;
        }
        float diameter = radius * 2.0f;
        boolean hasTarget = target != null && target.isAlive() && this.isTargetInsideFov(target);
        int color = hasTarget ? ColorUtil.rgba(127, 242, 255, 165) : ColorUtil.rgba(255, 255, 255, 95);
        Render2D.outline360((float)width * 0.5f - radius, (float)height * 0.5f - radius, diameter, diameter, radius, 1.2f, color, Render2D.outline360Range(0.0f, 360.0f, color));
    }

    private float calculateFovCircleRadius(int width, int height) {
        double gameFov;
        double gameHalf;
        float maxRadius = Math.max(0.0f, (float)Math.min(width, height) * 0.5f - 2.0f);
        if (maxRadius <= 0.0f) {
            return 0.0f;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        double aimHalf = MathHelper.clamp((double)((Double)this.funTimeFov.getValue()), (double)0.1, (double)89.9);
        if (aimHalf >= (gameHalf = MathHelper.clamp((double)((gameFov = MathHelper.clamp((double)((Integer)client.options.getFov().getValue()).intValue(), (double)30.0, (double)170.0)) * 0.5), (double)1.0, (double)89.9))) {
            return maxRadius;
        }
        double radius = Math.tan(Math.toRadians(aimHalf)) / Math.tan(Math.toRadians(gameHalf)) * ((double)Math.min(width, height) * 0.5);
        return (float)MathHelper.clamp((double)radius, (double)0.0, (double)maxRadius);
    }

    private void finishRotationOnRelease(MinecraftClient client) {
        this.releaseAimState();
    }

    private void releaseAimState() {
        RotationController.hardReset();
        AiRotationTrainer.clearSilent();
        AngleConnection.INSTANCE.restoreVanillaLook();
        this.legitAngle.reset();
        this.fovSnapAngle.reset();
    }

    private void rotateToTarget(StrikerConstructor.AttackPerpetratorConfigurable config) {
        if (this.isLegitMode()) {
            return;
        }
        AngleConnection controller = AngleConnection.INSTANCE;
        Angle.VecRotation rotation = new Angle.VecRotation(config.getAngle(), config.getAngle().toVector());
        controller.rotateTo(rotation, target, 1, this.getRotationConfig(), TaskPriority.HIGH_IMPORTANCE_1, this);
    }

    private void performAuraAttack(StrikerConstructor.AttackPerpetratorConfigurable config) {
        if (!this.isTargetInsideFov(target)) {
            return;
        }
        StrikeManager attackHandler = this.attackPerpetrator.getAttackHandler();
        int before = attackHandler.getCount();
        this.attackPerpetrator.performAttack(config);
        int performed = attackHandler.getCount() - before;
        if (performed > 0) {
            this.reducedHitboxAttackCounter += performed;
        }
    }

    private Box adjustAttackBox(Box box) {
        if (box == null || !this.shouldUseReducedHitbox()) {
            return box;
        }
        Vec3d center = box.getCenter();
        double halfX = Math.max(box.getLengthX() * 0.4, 0.01);
        double halfZ = Math.max(box.getLengthZ() * 0.4, 0.01);
        return new Box(center.x - halfX, box.minY, center.z - halfZ, center.x + halfX, box.maxY, center.z + halfZ);
    }

    private boolean shouldUseReducedHitbox() {
        return this.reducedHitboxAttackCounter % 4 < 2;
    }

    private double limitDecimals(double value, int decimalPlaces) {
        return (double)Math.round(value * Math.pow(10.0, decimalPlaces)) / Math.pow(10.0, decimalPlaces);
    }
}

