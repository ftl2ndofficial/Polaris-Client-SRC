package polaris.api.module.impl.combat.aura.attack;

import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.world.BlockView;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.entity.EntityPose;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import polaris.IMinecraft;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.UsingItemEvent;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.Criticals;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.attack.Pressing;
import polaris.api.module.impl.combat.aura.attack.StrikerConstructor;
import polaris.api.module.impl.combat.aura.attack.TriggerController;
import polaris.api.module.impl.combat.aura.context.AutoRegressionContext;
import polaris.api.module.impl.combat.aura.target.RaycastAngle;
import polaris.api.module.impl.combat.aura.util.MathUtils;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.module.impl.movement.ElytraTarget;
import polaris.api.module.impl.player.FreeCam;
import polaris.mixin.accessor.LivingEntityAccessor;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;
import polaris.utils.inventory.swap.SwapExecutor;
import polaris.utils.player.PlayerSimulation;

public class StrikeManager
implements IMinecraft {
    private static final long CRIT_STARTUP_HOLD_MS = 450L;
    private long nextAttackDelayMs = 550L;
    private final StopWatch attackTimer = new StopWatch();
    private final Pressing clickScheduler = new Pressing();
    private final SwapExecutor shieldSwapExecutor = new SwapExecutor();
    private int count = 0;
    private int tickCounter = 0;
    private int shieldSuppressedUntilTick = -1;
    private int lastShieldReleaseTick = -1;
    private boolean waitingForPostReleaseTick = false;

    void tick() {
        if (this.shieldSwapExecutor.isRunning()) {
            this.shieldSwapExecutor.tick();
        }
        ++this.tickCounter;
        this.syncShieldState();
    }

    void onPacket(PacketEvent e) {
        if (!e.isSend()) {
            return;
        }
        Packet<?> packet = e.getPacket();
        if (packet instanceof HandSwingC2SPacket || packet instanceof UpdateSelectedSlotC2SPacket) {
            this.clickScheduler.recalculate();
            return;
        }
        if (packet instanceof PlayerMoveC2SPacket || packet instanceof ClientTickEndC2SPacket) {
            this.waitingForPostReleaseTick = false;
            return;
        }
        if (packet instanceof PlayerInteractEntityC2SPacket) {
            PlayerInteractEntityC2SPacket interactPacket = (PlayerInteractEntityC2SPacket)packet;
            if (this.waitingForPostReleaseTick && this.isRightClickInteraction(interactPacket)) {
                e.cancel();
            }
        }
    }

    void onUsingItem(UsingItemEvent e) {
    }

    public boolean unpressShield() {
        return false;
    }

    public void resetPendingState() {
        if (this.shieldSwapExecutor.isRunning()) {
            this.shieldSwapExecutor.cancel();
        }
        this.shieldSuppressedUntilTick = -1;
        this.lastShieldReleaseTick = -1;
        this.waitingForPostReleaseTick = false;
    }

    public boolean shouldCancelShieldUse(Hand hand) {
        if (StrikeManager.mc.player == null || hand == null) {
            return false;
        }
        this.syncShieldState();
        if (this.waitingForPostReleaseTick) {
            return true;
        }
        return this.tickCounter <= this.shieldSuppressedUntilTick && StrikeManager.mc.player.getStackInHand(hand).getItem() == Items.SHIELD;
    }

    public boolean shouldCancelUseItemOn() {
        return this.waitingForPostReleaseTick;
    }

    public boolean shouldCancelEntityInteraction() {
        return this.waitingForPostReleaseTick;
    }

    public void handleAttack(StrikerConstructor.AttackPerpetratorConfigurable config) {
        if (this.canAttack(config, 1)) {
            this.preAttackEntity(config);
        }
        if (this.checkElytraMode(config) && !this.checkElytraRaycast(config)) {
            return;
        }
        if (this.shouldDelayRandomAttack(config)) {
            return;
        }
        boolean raytrace = RaycastAngle.rayTrace(config);
        boolean sprint = StrikeManager.mc.player.isSprinting();
        if (StrikeManager.mc.player.isSwimming()) {
            sprint = false;
        }
        PlayerSimulation simulated = PlayerSimulation.simulateLocalPlayer(0);
        boolean wallSprintBypass = sprint && this.shouldBypassSprintGateInTightSpace(config, simulated);
        boolean effectiveSprint = sprint && !wallSprintBypass;
        boolean canAttackNow = this.canAttack(config, 0);
        if (raytrace && canAttackNow && effectiveSprint && this.shouldDropGuiSprintForCritical(config)) {
            this.stopSprintForAttack();
            effectiveSprint = false;
        }
        if (raytrace && canAttackNow && !effectiveSprint) {
            if (config.isShouldUnPressShield() && this.waitingForPostReleaseTick) {
                return;
            }
            if (config.isShouldUnPressShield() && this.lastShieldReleaseTick == this.tickCounter) {
                return;
            }
            if (config.isShouldUnPressShield() && this.releaseShieldForAttack()) {
                return;
            }
            this.attackEntity(config);
        }
    }

    void handleTriggerAttack(StrikerConstructor.AttackPerpetratorConfigurable config, TriggerController triggerBot) {
        if (triggerBot == null || config == null || config.getTarget() == null || !config.getTarget().isAlive()) {
            return;
        }
        if (!this.attackTimer.finished(triggerBot.getAttackDelayMs())) {
            return;
        }
        if (this.canAttackTrigger(config, triggerBot, 1) && !this.preAttackEntity(config)) {
            return;
        }
        boolean raytrace = RaycastAngle.rayTrace(config);
        if (raytrace && this.canAttackTrigger(config, triggerBot, 0)) {
            if (this.shouldDelayAttackAfterShieldRelease(config)) {
                return;
            }
            if (!triggerBot.shouldPassHitChance()) {
                return;
            }
            if (triggerBot.isResetSprintLegit()) {
                this.stopSprintForAttack();
            }
            this.attackEntity(config);
        }
    }

    boolean preAttackEntity(StrikerConstructor.AttackPerpetratorConfigurable config) {
        return true;
    }

    private boolean shouldDelayRandomAttack(StrikerConstructor.AttackPerpetratorConfigurable config) {
        return this.isRandomAttackDelayMode(config) && this.count > 0 && !this.attackTimer.finished(this.nextAttackDelayMs);
    }

    private boolean isRandomAttackDelayMode(StrikerConstructor.AttackPerpetratorConfigurable config) {
        if (config == null || config.getAimMode() == null) {
            return false;
        }
        String aimMode = (String)config.getAimMode().getValue();
        return "SpookyTime".equals(aimMode) || "FunTime".equals(aimMode);
    }

    private boolean shouldDelayAttackAfterShieldRelease(StrikerConstructor.AttackPerpetratorConfigurable config) {
        if (config == null || !config.isShouldUnPressShield()) {
            return false;
        }
        if (this.waitingForPostReleaseTick) {
            return true;
        }
        if (this.lastShieldReleaseTick == this.tickCounter) {
            return true;
        }
        return this.releaseShieldForAttack();
    }

    private boolean shouldDropGuiSprintForCritical(StrikerConstructor.AttackPerpetratorConfigurable config) {
        return config != null && config.isOnlyCritical() && StrikeManager.mc.currentScreen != null && StrikeManager.mc.player != null && !StrikeManager.mc.player.isSwimming();
    }

    private void stopSprintForAttack() {
        if (StrikeManager.mc.options != null) {
            StrikeManager.mc.options.sprintKey.setPressed(false);
        }
        if (StrikeManager.mc.player != null) {
            StrikeManager.mc.player.setSprinting(false);
        }
    }

    public void syncShieldState() {
        if (StrikeManager.mc.options == null || !StrikeManager.mc.options.useKey.isPressed()) {
            this.shieldSuppressedUntilTick = -1;
        }
    }

    private boolean releaseShieldForAttack() {
        if (StrikeManager.mc.player == null || StrikeManager.mc.interactionManager == null) {
            return false;
        }
        if (!StrikeManager.mc.player.isUsingItem() || StrikeManager.mc.player.getActiveItem().isEmpty() || StrikeManager.mc.player.getActiveItem().getItem() != Items.SHIELD) {
            return false;
        }
        StrikeManager.mc.interactionManager.stopUsingItem((PlayerEntity)StrikeManager.mc.player);
        StrikeManager.mc.player.clearActiveItem();
        this.lastShieldReleaseTick = this.tickCounter;
        this.shieldSuppressedUntilTick = this.tickCounter;
        this.waitingForPostReleaseTick = true;
        return true;
    }

    void attackEntity(StrikerConstructor.AttackPerpetratorConfigurable config) {
        StrikeManager.mc.interactionManager.attackEntity((PlayerEntity)StrikeManager.mc.player, (Entity)config.getTarget());
        StrikeManager.mc.player.swingHand(Hand.MAIN_HAND);
        this.attackTimer.reset();
        ++this.count;
        if (this.isRandomAttackDelayMode(config)) {
            this.nextAttackDelayMs = (long)MathUtils.getRandom(500.0f, 600.0f);
        }
        if (config != null && config.getAimMode() != null && "FunTime".equals(config.getAimMode().getValue())) {
            AutoRegressionContext context = AutoRegressionContext.getInstance();
            context.updateLastAttackTime();
            context.hitContentQueue();
        }
    }

    private boolean isRightClickInteraction(PlayerInteractEntityC2SPacket packet) {
        final boolean[] interaction = new boolean[]{false};
        packet.handle(new PlayerInteractEntityC2SPacket.Handler(){

            public void interact(Hand hand) {
                interaction[0] = true;
            }

            public void interactAt(Hand hand, Vec3d pos) {
                interaction[0] = true;
            }

            public void attack() {
                interaction[0] = false;
            }
        });
        return interaction[0];
    }

    private int findAxeInHotbar() {
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = StrikeManager.mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || !(stack.getItem() instanceof AxeItem)) continue;
            return i;
        }
        return -1;
    }

    private Slot findAxeInInventory() {
        for (int i = 9; i <= 35; ++i) {
            Slot slot = StrikeManager.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || !(slot.getStack().getItem() instanceof AxeItem)) continue;
            return slot;
        }
        return null;
    }

    public boolean canAttack(StrikerConstructor.AttackPerpetratorConfigurable config, int ticks) {
        for (int i = 0; i <= ticks; ++i) {
            if (!this.canCrit(config, i)) continue;
            return true;
        }
        return false;
    }

    public boolean canCrit(StrikerConstructor.AttackPerpetratorConfigurable config, int ticks) {
        if (StrikeManager.mc.player == null || StrikeManager.mc.options == null || config == null) {
            return false;
        }
        if (StrikeManager.mc.player.isUsingItem() && StrikeManager.mc.player.getActiveItem().getItem() != Items.SHIELD && config.isEatAndAttack()) {
            return false;
        }
        if (!this.clickScheduler.isCooldownComplete(config.isTpsSync(), ticks)) {
            return false;
        }
        if (config.isOnlyCritical() && !this.hasCriticalAttackStrength(ticks)) {
            return false;
        }
        PlayerSimulation simulated = PlayerSimulation.simulateLocalPlayer(ticks);
        if (!config.isOnlyCritical()) {
            return true;
        }
        if (this.isAirAttackMode(simulated)) {
            return true;
        }
        if (this.hasMovementRestrictions(simulated)) {
            return true;
        }
        boolean tightSpaceCritical = this.isInsideTightSpace(simulated);
        boolean smartCritJumpRequired = this.isSmartCritJumpRequired();
        boolean smartCritJumpIntent = smartCritJumpRequired && this.isSmartCritJumpIntent();
        boolean debuffFallback = this.hasDebuffThatBreaksCrit(simulated);
        if (this.shouldHoldCriticalOnStartup(simulated, smartCritJumpRequired, smartCritJumpIntent)) {
            return false;
        }
        if (smartCritJumpRequired && !smartCritJumpIntent && !debuffFallback) {
            return !tightSpaceCritical;
        }
        if (debuffFallback) {
            return true;
        }
        if (tightSpaceCritical) {
            return this.isTightSpaceCriticalWindow(simulated);
        }
        return this.isPlayerInCriticalState(simulated, ticks);
    }

    private boolean canAttackTrigger(StrikerConstructor.AttackPerpetratorConfigurable config, TriggerController triggerBot, int ticks) {
        for (int i = 0; i <= ticks; ++i) {
            if (!this.canCritTrigger(config, triggerBot, i)) continue;
            return true;
        }
        return false;
    }

    private boolean canCritTrigger(StrikerConstructor.AttackPerpetratorConfigurable config, TriggerController triggerBot, int ticks) {
        if (StrikeManager.mc.player.isUsingItem() && !StrikeManager.mc.player.getActiveItem().getItem().equals(Items.SHIELD) && config.isEatAndAttack()) {
            return false;
        }
        if (!this.clickScheduler.isCooldownComplete(false, ticks)) {
            return false;
        }
        if (triggerBot.isOnlyCrits() && !this.hasCriticalAttackStrength(ticks)) {
            return false;
        }
        PlayerSimulation simulated = PlayerSimulation.simulateLocalPlayer(ticks);
        if (this.isFreeCamMode()) {
            if (triggerBot.isOnlyCrits()) {
                return this.isFreeCamCritWindow(simulated);
            }
            return true;
        }
        if (this.isAirAttackMode(simulated)) {
            return true;
        }
        if (triggerBot.isOnlyCrits()) {
            boolean smartCritJumpIntent;
            if (this.hasMovementRestrictions(simulated)) {
                return true;
            }
            boolean tightSpaceCritical = this.isInsideTightSpace(simulated);
            boolean debuffFallback = this.hasDebuffThatBreaksCrit(simulated);
            boolean smartCritJumpRequired = triggerBot.isSmartCritsEnabled();
            boolean bl = smartCritJumpIntent = smartCritJumpRequired && this.isSmartCritJumpIntent();
            if (this.shouldHoldCriticalOnStartupTrigger(simulated, triggerBot, smartCritJumpRequired, smartCritJumpIntent)) {
                return false;
            }
            if (smartCritJumpRequired && !smartCritJumpIntent && !debuffFallback) {
                return !tightSpaceCritical;
            }
            if (debuffFallback) {
                return true;
            }
            if (tightSpaceCritical) {
                return this.isTightSpaceCriticalWindow(simulated);
            }
            return this.isPlayerInCriticalState(simulated);
        }
        return true;
    }

    private boolean hasMovementRestrictions(PlayerSimulation simulated) {
        return simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.BLINDNESS) || simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.LEVITATION) || PlayerInteractionHelper.isBoxInBlock(simulated.boundingBox.expand(-0.001), Blocks.COBWEB) || simulated.isSubmergedInWater() || simulated.isInLava() || simulated.isClimbing() || simulated.player.getAbilities().flying;
    }

    private boolean isInsideTightSpace(PlayerSimulation simulated) {
        return !PlayerInteractionHelper.canChangeIntoPose(EntityPose.STANDING, simulated.pos) || simulated.horizontalCollision || this.hasHorizontalBoxPressure(simulated) || this.countBlockingSides(simulated) >= 2;
    }

    private boolean isTightSpaceCriticalWindow(PlayerSimulation simulated) {
        if (this.isPvpTradeCriticalWindow(simulated)) {
            return true;
        }
        float requiredFallDistance = this.resolveCriticalFallDistance(simulated, true);
        double requiredVelocity = this.resolveCriticalVelocity(simulated, true);
        if (simulated.horizontalCollision || this.hasHorizontalBoxPressure(simulated)) {
            requiredFallDistance = Math.min(requiredFallDistance, 0.004f);
            requiredVelocity = Math.max(requiredVelocity, -0.01);
        }
        return !simulated.onGround && simulated.fallDistance > requiredFallDistance && simulated.velocity.y < requiredVelocity;
    }

    private boolean hasHorizontalBoxPressure(PlayerSimulation simulated) {
        if (StrikeManager.mc.world == null || simulated == null) {
            return false;
        }
        Box expandedBox = simulated.boundingBox.expand(0.22, 0.0, 0.22).contract(1.0E-7);
        return !StrikeManager.mc.world.isSpaceEmpty((Entity)simulated.player, expandedBox);
    }

    private int countBlockingSides(PlayerSimulation simulated) {
        int blockingSides = 0;
        if (this.isLateralSideBlocked(simulated, 0.72, 0.0)) {
            ++blockingSides;
        }
        if (this.isLateralSideBlocked(simulated, -0.72, 0.0)) {
            ++blockingSides;
        }
        if (this.isLateralSideBlocked(simulated, 0.0, 0.72)) {
            ++blockingSides;
        }
        if (this.isLateralSideBlocked(simulated, 0.0, -0.72)) {
            ++blockingSides;
        }
        return blockingSides;
    }

    private boolean isLateralSideBlocked(PlayerSimulation simulated, double offsetX, double offsetZ) {
        if (StrikeManager.mc.world == null || simulated == null) {
            return false;
        }
        double footY = simulated.boundingBox.minY + 0.1;
        double bodyY = Math.min(simulated.boundingBox.maxY - 0.1, simulated.boundingBox.minY + 0.95);
        return this.isSolidCollisionBlock(BlockPos.ofFloored((double)(simulated.pos.x + offsetX), (double)footY, (double)(simulated.pos.z + offsetZ))) || this.isSolidCollisionBlock(BlockPos.ofFloored((double)(simulated.pos.x + offsetX), (double)bodyY, (double)(simulated.pos.z + offsetZ)));
    }

    private boolean isSolidCollisionBlock(BlockPos pos) {
        if (StrikeManager.mc.world == null) {
            return false;
        }
        BlockState state = StrikeManager.mc.world.getBlockState(pos);
        return !state.isAir() && !state.getCollisionShape((BlockView)StrikeManager.mc.world, pos).isEmpty();
    }

    private boolean shouldBypassSprintGateInTightSpace(StrikerConstructor.AttackPerpetratorConfigurable config, PlayerSimulation simulated) {
        boolean wallPressure;
        if (StrikeManager.mc.player == null || config == null || simulated == null || config.getTarget() == null) {
            return false;
        }
        if (!this.isInsideTightSpace(simulated)) {
            return false;
        }
        boolean bl = wallPressure = simulated.horizontalCollision || this.hasHorizontalBoxPressure(simulated) || this.countBlockingSides(simulated) >= 1;
        if (!wallPressure) {
            return false;
        }
        double distance = StrikeManager.mc.player.distanceTo((Entity)config.getTarget());
        return distance <= (double)Math.min(config.getMaximumRange() + 0.35f, 2.35f);
    }

    private boolean hasCriticalAttackStrength(float ticks) {
        return StrikeManager.mc.player != null && StrikeManager.mc.player.getAttackCooldownProgress(ticks) > 0.88f;
    }

    private boolean hasCriticalRestrictions(PlayerSimulation simulated) {
        return simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.BLINDNESS) || simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.LEVITATION) || simulated.isSubmergedInWater() || simulated.isInLava() || simulated.isClimbing() || simulated.isSwimming || simulated.isFallFlying || simulated.player.getAbilities().flying;
    }

    private boolean hasDebuffThatBreaksCrit(PlayerSimulation simulated) {
        return simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.BLINDNESS) || simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.LEVITATION);
    }

    private boolean isSmartCritJumpRequired() {
        AuraModule aura = AuraModule.getInstance();
        return aura != null && aura.isEnabled() && (Boolean)aura.getOnlyCriticals().getValue() != false && (Boolean)aura.getSmartCriticals().getValue() != false;
    }

    private boolean isSmartCritJumpIntent() {
        if (StrikeManager.mc.player == null) {
            return false;
        }
        if (StrikeManager.mc.options.jumpKey.isPressed()) {
            return true;
        }
        LivingEntityAccessor accessor = (LivingEntityAccessor)StrikeManager.mc.player;
        if (accessor.cataclysm$isJumping()) {
            return true;
        }
        if (accessor.cataclysm$getJumpingCooldown() > 0 && !StrikeManager.mc.player.isOnGround()) {
            return true;
        }
        return !StrikeManager.mc.player.isOnGround() && StrikeManager.mc.player.getVelocity().y > 0.08;
    }

    private boolean isAirAttackMode(PlayerSimulation simulated) {
        return simulated.isFallFlying || simulated.player.getAbilities().flying || StrikeManager.mc.player.isGliding();
    }

    private boolean shouldHoldCriticalOnStartup(PlayerSimulation simulated, boolean smartCritJumpRequired, boolean smartCritJumpIntent) {
        AuraModule aura = AuraModule.getInstance();
        if (aura == null || !aura.isEnabled() || !((Boolean)aura.getOnlyCriticals().getValue()).booleanValue()) {
            return false;
        }
        if (smartCritJumpRequired && !smartCritJumpIntent) {
            return false;
        }
        long activatedAt = aura.getActivationTimeMs();
        if (activatedAt <= 0L || System.currentTimeMillis() - activatedAt > 450L) {
            return false;
        }
        if (simulated.onGround) {
            return false;
        }
        if (simulated.fallDistance > 0.0f) {
            return false;
        }
        return simulated.velocity.y > -0.03;
    }

    private boolean shouldHoldCriticalOnStartupTrigger(PlayerSimulation simulated, TriggerController triggerBot, boolean smartCritJumpRequired, boolean smartCritJumpIntent) {
        if (triggerBot == null || !triggerBot.isEnabled() || !triggerBot.isOnlyCrits()) {
            return false;
        }
        if (smartCritJumpRequired && !smartCritJumpIntent) {
            return false;
        }
        long activatedAt = triggerBot.getActivationTimeMs();
        if (activatedAt <= 0L || System.currentTimeMillis() - activatedAt > 450L) {
            return false;
        }
        if (simulated.onGround) {
            return false;
        }
        if (simulated.fallDistance > 0.0f) {
            return false;
        }
        return simulated.velocity.y > -0.03;
    }

    private boolean isFreeCamMode() {
        FreeCam freeCam = FreeCam.getInstance();
        return freeCam != null && freeCam.isEnabled();
    }

    private boolean isFreeCamCritWindow(PlayerSimulation simulated) {
        return !simulated.onGround && simulated.velocity.y <= -0.01 && !this.hasCriticalRestrictions(simulated);
    }

    private boolean checkElytraMode(StrikerConstructor.AttackPerpetratorConfigurable config) {
        return AuraModule.target != null && AuraModule.target.isGliding() && StrikeManager.mc.player.isGliding() && ElytraTarget.getInstance() != null && ElytraTarget.getInstance().isEnabled();
    }

    private boolean checkElytraRaycast(StrikerConstructor.AttackPerpetratorConfigurable config) {
        Vec3d targetVelocity = config.getTarget().getVelocity();
        float leadTicks = 0.0f;
        ElytraTarget elytraTarget = ElytraTarget.getInstance();
        if (ElytraTarget.shouldElytraTarget && elytraTarget != null) {
            leadTicks = elytraTarget.getForward();
        }
        Vec3d predictedPos = config.getTarget().getEntityPos().add(targetVelocity.multiply((double)leadTicks));
        Box predictedBox = new Box(predictedPos.x - (double)(config.getTarget().getWidth() / 2.0f), predictedPos.y, predictedPos.z - (double)(config.getTarget().getWidth() / 2.0f), predictedPos.x + (double)(config.getTarget().getWidth() / 2.0f), predictedPos.y + (double)config.getTarget().getHeight(), predictedPos.z + (double)(config.getTarget().getWidth() / 2.0f));
        Vec3d eyePos = StrikeManager.mc.player.getEyePos();
        Vec3d lookVec = AngleConnection.INSTANCE.getRotation().toVector();
        return predictedBox.raycast(eyePos, eyePos.add(lookVec.multiply((double)config.getMaximumRange()))).isPresent();
    }

    private boolean isPlayerInCriticalState(PlayerSimulation simulated, int ticks) {
        boolean fallingByVelocity;
        if (simulated.onGround || this.hasCriticalRestrictions(simulated)) {
            return false;
        }
        if (this.isPvpTradeCriticalWindow(simulated)) {
            return true;
        }
        boolean fallingByDistance = simulated.fallDistance > this.resolveCriticalFallDistance(simulated, false);
        boolean bl = fallingByVelocity = simulated.velocity.y < this.resolveCriticalVelocity(simulated, false);
        boolean leavingGroundSoon = ticks > 0 ? !PlayerSimulation.simulateLocalPlayer((int)ticks).onGround : !simulated.onGround;
        return fallingByDistance && fallingByVelocity && leavingGroundSoon;
    }

    private boolean isPlayerInCriticalState(PlayerSimulation simulated) {
        boolean inCobweb = PlayerInteractionHelper.isBoxInBlock(simulated.boundingBox.expand(-0.001), Blocks.COBWEB);
        Criticals criticals = Criticals.getInstance();
        if (criticals != null && criticals.isEnabled() && inCobweb) {
            return !simulated.onGround || inCobweb || simulated.fallDistance > 0.001f;
        }
        if (simulated.onGround || this.hasCriticalRestrictions(simulated)) {
            return false;
        }
        if (this.isPvpTradeCriticalWindow(simulated)) {
            return true;
        }
        boolean fallingByDistance = simulated.fallDistance > this.resolveCriticalFallDistance(simulated, false);
        boolean fallingByVelocity = simulated.velocity.y < this.resolveCriticalVelocity(simulated, false);
        return !simulated.onGround && fallingByDistance && fallingByVelocity;
    }

    private boolean isPvpTradeCriticalWindow(PlayerSimulation simulated) {
        return this.isPvpPressureState(simulated) && !simulated.onGround && simulated.fallDistance > 0.0f && simulated.velocity.y < -0.01;
    }

    private boolean isPvpPressureState(PlayerSimulation simulated) {
        return StrikeManager.mc.player != null && StrikeManager.mc.player.hurtTime > 0 || simulated.hasStatusEffect((RegistryEntry<StatusEffect>)StatusEffects.SLOWNESS);
    }

    private float resolveCriticalFallDistance(PlayerSimulation simulated, boolean tightSpace) {
        float required;
        float f = required = tightSpace ? 0.01f : 0.03f;
        if (this.isPvpPressureState(simulated)) {
            required = Math.min(required, tightSpace ? 0.008f : 0.012f);
        }
        if (simulated.horizontalCollision) {
            required = Math.min(required, 0.012f);
        }
        return required;
    }

    private double resolveCriticalVelocity(PlayerSimulation simulated, boolean tightSpace) {
        double required;
        double d = required = tightSpace ? -0.02 : -0.03;
        if (this.isPvpPressureState(simulated)) {
            required = Math.max(required, tightSpace ? -0.012 : -0.018);
        }
        if (simulated.horizontalCollision) {
            required = Math.max(required, -0.015);
        }
        return required;
    }

    public StopWatch getAttackTimer() {
        return this.attackTimer;
    }

    public int getCount() {
        return this.count;
    }
}

