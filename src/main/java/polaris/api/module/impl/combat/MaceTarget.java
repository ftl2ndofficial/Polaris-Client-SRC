package polaris.api.module.impl.combat;

import java.util.Set;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.RotationUpdateEvent;
import polaris.api.events.types.EventPhase;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConfig;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.target.TargetFinder;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.module.impl.combat.aura.util.TaskPriority;
import polaris.api.module.impl.combat.macetarget.armor.ArmorSwapHandler;
import polaris.api.module.impl.combat.macetarget.armor.FireworkHandler;
import polaris.api.module.impl.combat.macetarget.attack.AttackHandler;
import polaris.api.module.impl.combat.macetarget.flight.FlightController;
import polaris.api.module.impl.combat.macetarget.prediction.TargetPredictor;
import polaris.api.module.impl.combat.macetarget.stage.StageHandler;
import polaris.api.module.impl.combat.macetarget.state.MaceState;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.inventory.lookup.InventoryUtils;
import polaris.utils.inventory.swap.SwapSettings;

public class MaceTarget
extends Module {
    private static MaceTarget instance;
    private final ModeSetting serverMode = this.register(new ModeSetting("Server", "Server mode.", "Standard", "Standard", "ReallyWorld"));
    private final NumberSetting height = this.register(new NumberSetting("Height", "Flight height above target.", 30.0, 20.0, 60.0, 1.0));
    private final MultiModeSetting targetType = this.register(new MultiModeSetting("Targets", "Target type filter.", new String[]{"Players", "Mobs", "Animals"}, "Players"));
    private final BooleanSetting autoEquipChest = this.register(new BooleanSetting("Auto Chestplate", "Equip chestplate on disable when possible.", true));
    private final BooleanSetting predictMovement = this.register(new BooleanSetting("Predict", "Predict target movement.", true));
    private final TargetPredictor predictor = new TargetPredictor();
    private final FlightController flightController = new FlightController(this.predictor);
    private final AttackHandler attackHandler = new AttackHandler();
    private final ArmorSwapHandler armorSwapHandler = new ArmorSwapHandler(this::buildSettings);
    private final FireworkHandler fireworkHandler = new FireworkHandler(this::buildSettings);
    private final StopWatch fireworkTimer = new StopWatch();
    private final StageHandler stageHandler = new StageHandler(this.armorSwapHandler, this.fireworkHandler, this.attackHandler, this.fireworkTimer);
    private final TargetFinder targetFinder = new TargetFinder();
    private LivingEntity target;

    public MaceTarget() {
        super("Mace Target", "Mace combat target helper.", ModuleCategory.COMBAT);
        instance = this;
    }

    public static MaceTarget getInstance() {
        return instance;
    }

    @Override
    protected void onEnable() {
        this.stageHandler.reset();
        this.target = null;
        this.attackHandler.reset();
        this.armorSwapHandler.reset();
        this.fireworkHandler.reset();
        this.predictor.reset();
        this.fireworkTimer.reset();
    }

    @Override
    protected void onDisable() {
        if (((Boolean)this.autoEquipChest.getValue()).booleanValue() && MinecraftClient.getInstance().player != null) {
            this.equipChestplateOnDisable();
        }
        this.armorSwapHandler.forceRestore();
        this.fireworkHandler.forceRestore();
        this.target = null;
        this.targetFinder.releaseTarget();
        this.armorSwapHandler.reset();
        this.fireworkHandler.reset();
        this.attackHandler.reset();
        this.predictor.reset();
        this.stageHandler.reset();
        AngleConnection.INSTANCE.startReturning();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            this.resetAllStates();
            return;
        }
        this.armorSwapHandler.processLoop();
        this.fireworkHandler.processLoop();
        if (this.armorSwapHandler.isActive() || this.fireworkHandler.isActive()) {
            return;
        }
        if (this.target == null || !this.target.isAlive()) {
            return;
        }
        this.processStage();
    }

    @SubscribeEvent
    private void onRotationUpdate(RotationUpdateEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            return;
        }
        if (event.getPhase() == EventPhase.PRE) {
            this.updateHandlers();
            if (this.target == null || !this.target.isAlive()) {
                this.findTarget();
            }
            if (this.target == null) {
                return;
            }
            this.predictor.update(this.target);
            MaceState.Stage currentStage = this.stageHandler.getStage();
            if (currentStage == MaceState.Stage.FLYING_UP) {
                if (InventoryUtils.hasElytra() && client.player.isGliding()) {
                    this.rotateTo(this.flightController.calculateAngle(this.target, currentStage));
                }
            } else if (currentStage == MaceState.Stage.TARGETTING || currentStage == MaceState.Stage.ATTACKING) {
                this.rotateTo(this.flightController.calculateAngle(this.target, currentStage));
            }
            return;
        }
        if (event.getPhase() == EventPhase.POST) {
            this.handlePostRotation();
        }
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        if (this.armorSwapHandler.getMovement().isBlocked() || this.fireworkHandler.getMovement().isBlocked()) {
            event.setDirectionalLow(false, false, false, false);
            event.setJumping(false);
            event.setSprinting(false);
            client.player.setSprinting(false);
        }
        if (this.target != null && InventoryUtils.hasElytra() && this.stageHandler.getStage() == MaceState.Stage.FLYING_UP) {
            if (client.player.isOnGround()) {
                event.setJumping(true);
            } else if (!client.player.isGliding() && !client.player.getAbilities().flying) {
                event.setJumping(client.player.age % 2 == 0);
            }
        }
    }

    private SwapSettings buildSettings() {
        return SwapSettings.instant();
    }

    private void updateHandlers() {
        this.stageHandler.setSilentMode(true);
        this.stageHandler.setReallyWorldMode(this.serverMode.is("ReallyWorld"));
        this.stageHandler.setHeight(this.height.getFloat());
        this.flightController.setPredictionEnabled((Boolean)this.predictMovement.getValue());
        this.flightController.setHeight(this.height.getFloat());
    }

    private void findTarget() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            this.targetFinder.releaseTarget();
            this.target = null;
            return;
        }
        TargetFinder.EntityFilter filter = new TargetFinder.EntityFilter((Set)this.targetType.getValue());
        this.targetFinder.searchTargets(client.world.getEntities(), 128.0f, 360.0f, true);
        this.targetFinder.validateTarget(filter::isValid);
        this.target = this.targetFinder.getCurrentTarget();
    }

    private void processStage() {
        boolean hasElytra = InventoryUtils.hasElytra();
        switch (this.stageHandler.getStage()) {
            case PREPARE: {
                this.stageHandler.handlePrepare(hasElytra);
                break;
            }
            case FLYING_UP: {
                this.stageHandler.handleFlyingUp(this.target, hasElytra);
                break;
            }
            case TARGETTING: {
                this.stageHandler.handleTargetting(this.target);
                break;
            }
            case ATTACKING: {
                this.stageHandler.handleAttacking(this.target, hasElytra);
            }
        }
    }

    private void handlePostRotation() {
        if (!this.attackHandler.isPendingAttack()) {
            return;
        }
        this.attackHandler.performAttack(this.target);
        this.attackHandler.setPendingAttack(false);
        if (this.attackHandler.isShouldDisableAfterAttack()) {
            this.attackHandler.setShouldDisableAfterAttack(false);
            this.setEnabled(false);
        }
    }

    private void rotateTo(Angle angle) {
        AngleConnection.INSTANCE.rotateTo(new Angle.VecRotation(angle, angle.toVector()), this.target, 1, new AngleConfig(new LinearConstructor(), true, false), TaskPriority.HIGH_IMPORTANCE_1, this);
    }

    private void equipChestplateOnDisable() {
        int slot;
        if (InventoryUtils.hasElytra() && (slot = InventoryUtils.findChestArmorSlot()) != -1) {
            InventoryUtils.swap(InventoryUtils.wrapSlot(slot), 6);
            InventoryUtils.closeScreen();
        }
    }

    private void resetAllStates() {
        this.armorSwapHandler.reset();
        this.fireworkHandler.reset();
        this.attackHandler.reset();
        this.predictor.reset();
        this.target = null;
        this.targetFinder.releaseTarget();
        this.stageHandler.reset();
    }
}

