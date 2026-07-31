package polaris.api.module.impl.combat;

import java.util.Set;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Pair;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.RotationUpdateEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.types.EventPhase;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.aura.attack.StrikeManager;
import polaris.api.module.impl.combat.aura.attack.StrikerConstructor;
import polaris.api.module.impl.combat.aura.attack.TriggerController;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.impl.RotateConstructor;
import polaris.api.module.impl.combat.aura.target.MultiPoint;
import polaris.api.module.impl.combat.aura.target.TargetFinder;
import polaris.api.module.impl.combat.aura.util.MathUtils;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.player.BaritoneMovementHelper;

public class TriggerBot
extends Module
implements TriggerController {
    private static TriggerBot instance;
    private final TargetFinder targetSelector = new TargetFinder();
    private final MultiPoint pointFinder = new MultiPoint();
    private final StrikerConstructor attackPerpetrator = new StrikerConstructor();
    public LivingEntity target;
    private int sprintSuppressUntilTick = -1;
    private final NumberSetting attackRange = this.register(new NumberSetting("Attack Range", "Attack distance to the target.", 3.0, 1.0, 6.0, 0.1));
    private final NumberSetting attackDelay = this.register(new NumberSetting("Attack Delay", "Minimum delay between attacks.", 0.0, 0.0, 1000.0, 10.0));
    private final MultiModeSetting targetType = this.register(new MultiModeSetting("Targets", "Target type filter.", new String[]{"Players", "Friends", "Mobs", "Animals", "Invisible", "Armor Stands"}, "Players", "Mobs", "Animals"));
    private final MultiModeSetting attackSetting = this.register(new MultiModeSetting("Options", "Attack options.", new String[]{"Only Critical", "Break Shield", "Release Shield", "Pause While Using", "Ignore Walls", "Hit Chance"}, "Only Critical", "Break Shield"));
    private final NumberSetting hitChance = this.register(new NumberSetting("Hit Chance", "Chance to attack the target.", 100.0, 1.0, 100.0, 1.0));
    private final BooleanSetting smartCrits = this.register(new BooleanSetting("Smart Crits", "Allow smart ground hits while waiting for critical timing.", false));
    private final BooleanSetting tpsSync = this.register(new BooleanSetting("Sync TPS", "Adjust attack timing to current server TPS.", true));
    private final ModeSetting sprintReset = this.register(new ModeSetting("Sprint Reset", "Sprint reset mode before attack.", "Legit", "Legit", "SpookyTime"));

    public TriggerBot() {
        super("TriggerBot", "Trigger Bot", ModuleCategory.COMBAT);
        instance = this;
        this.hitChance.visibleWhen(() -> this.attackSetting.isSelected("Hit Chance"));
        this.smartCrits.visibleWhen(() -> this.attackSetting.isSelected("Only Critical"));
    }

    public static TriggerBot getInstance() {
        return instance;
    }

    @Override
    protected void onDisable() {
        this.target = null;
        this.sprintSuppressUntilTick = -1;
        this.attackPerpetrator.getAttackHandler().resetPendingState();
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        MinecraftClient client = event.getClient();
        if (client == null || client.player == null || client.world == null) {
            this.targetSelector.releaseTarget();
            this.target = null;
            return;
        }
        this.attackPerpetrator.tick();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        this.attackPerpetrator.onPacket(event);
    }

    @SubscribeEvent
    private void onRotationUpdate(RotationUpdateEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            this.targetSelector.releaseTarget();
            this.target = null;
            return;
        }
        if (BaritoneMovementHelper.isBaritoneActive(client.player)) {
            this.targetSelector.releaseTarget();
            this.target = null;
            return;
        }
        if (event.getPhase() == EventPhase.PRE) {
            this.target = this.updateTarget(client);
            return;
        }
        if (event.getPhase() == EventPhase.POST && this.target != null) {
            this.attackPerpetrator.performTriggerAttack(this.getConfig(client), this);
        }
    }

    private LivingEntity updateTarget(MinecraftClient client) {
        TargetFinder.EntityFilter filter = new TargetFinder.EntityFilter((Set)this.targetType.getValue());
        float range = this.attackRange.getFloat();
        this.targetSelector.searchTargets(client.world.getEntities(), range, 360.0f, this.isAttackSettingSelected("Ignore Walls"), filter::isValid);
        this.targetSelector.validateTarget(filter::isValid);
        return this.targetSelector.getCurrentTarget();
    }

    public StrikerConstructor.AttackPerpetratorConfigurable getConfig(MinecraftClient client) {
        float range = this.attackRange.getFloat();
        Pair<Vec3d, Box> point = this.pointFinder.computeVector(this.target, range, AngleConnection.INSTANCE.getRotation(), this.getSmoothMode().randomValue(), this.isAttackSettingSelected("Ignore Walls"));
        Vec3d computedPoint = (Vec3d)point.getLeft();
        Box hitbox = (Box)point.getRight();
        Angle angle = MathAngle.fromVec3d(computedPoint.subtract(client.player.getEyePos()));
        return new StrikerConstructor.AttackPerpetratorConfigurable(this.target, angle, range, (Set)this.attackSetting.getValue(), null, hitbox, this.isAttackSettingSelected("Only Critical"), (Boolean)this.tpsSync.getValue(), false);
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

    public boolean shouldPreventSprinting() {
        boolean shouldPrevent;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.isEnabled() || this.target == null || client.player == null || !this.isOnlyCrits()) {
            return false;
        }
        if (client.player.age <= this.sprintSuppressUntilTick) {
            return true;
        }
        StrikerConstructor.AttackPerpetratorConfigurable config = this.getConfig(client);
        StrikeManager attackHandler = this.attackPerpetrator.getAttackHandler();
        boolean bl = shouldPrevent = attackHandler.canAttack(config, 4) && !attackHandler.canCrit(config, 4);
        if (shouldPrevent) {
            this.sprintSuppressUntilTick = client.player.age + 1;
        }
        return shouldPrevent;
    }

    @Override
    public boolean isResetSprintLegit() {
        return this.sprintReset.is("Legit");
    }

    public boolean isResetSprintPacket() {
        return false;
    }

    public boolean isRandomizeCrit() {
        return false;
    }

    @Override
    public boolean isSmartCritsEnabled() {
        return this.isOnlyCrits() && (Boolean)this.smartCrits.getValue() != false;
    }

    @Override
    public boolean isOnlyCrits() {
        return this.isAttackSettingSelected("Only Critical");
    }

    @Override
    public int getAttackDelayMs() {
        return Math.max(0, ((Double)this.attackDelay.getValue()).intValue());
    }

    @Override
    public boolean shouldPassHitChance() {
        return !this.isAttackSettingSelected("Hit Chance") || MathUtils.getRandom(0.0f, 100.0f) < this.hitChance.getFloat();
    }

    public ModeSetting getSprintReset() {
        return this.sprintReset;
    }

    @Override
    public long getActivationTimeMs() {
        return 0L;
    }
}

