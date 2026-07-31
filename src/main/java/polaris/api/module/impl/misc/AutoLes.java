package polaris.api.module.impl.misc;

import java.util.Locale;
import net.minecraft.util.Hand;
import net.minecraft.world.BlockView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.network.Network;

public final class AutoLes
extends Module {
    private static final int SEARCH_RANGE = 6;
    private static final double SEARCH_RANGE_SQUARED = 36.0;
    private static final int STOP_PACKETS_PER_TICK = 3;
    private static final double MILLIS_PER_MINUTE = 60000.0;
    private final StopWatch sellWatch = new StopWatch();
    private final StopWatch payWatch = new StopWatch();
    private final StopWatch restartWatch = new StopWatch();
    private final BooleanSetting autoPay = this.register(new BooleanSetting("Auto Pay", "Send money.", false));
    private final StringSetting payName = this.register(new StringSetting("Name", "Pay target nickname.", "nick", 32));
    private final NumberSetting payAmount = this.register(new NumberSetting("Amount", "Pay amount.", 1000.0, 500.0, 25000.0, 100.0));
    private final NumberSetting delay = this.register(new NumberSetting("Delay", "Delay in seconds.", 20.0, 1.0, 60.0, 1.0));
    private final BooleanSetting restart = this.register(new BooleanSetting("Restart", "Restart module by timer.", false));
    private final NumberSetting restartDelay = this.register(new NumberSetting("Restart Time", "Restart delay in minutes.", 5.0, 1.0, 30.0, 1.0));
    private BlockPos currentTarget;
    private BlockPos breakingTarget;

    public AutoLes() {
        super("Auto Les", "Automates routines on /warp les.", ModuleCategory.MISC);
        this.payName.visibleWhen(this.autoPay::getValue);
        this.payAmount.visibleWhen(this.autoPay::getValue);
        this.delay.visibleWhen(this.autoPay::getValue);
        this.restartDelay.visibleWhen(this.restart::getValue);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (!Network.isReallyWorld()) {
            this.setEnabled(false);
            return;
        }
        ClientPlayerEntity player = client.player;
        ClientWorld level = client.world;
        ClientPlayNetworkHandler connection = client.getNetworkHandler();
        if (player == null || level == null || connection == null) {
            this.resetBreakState();
            return;
        }
        this.runRestartTimer();
        if (!this.isEnabled()) {
            return;
        }
        this.runSell(player);
        this.runPay(player);
        this.runNuker(player, level, connection);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!Network.isReallyWorld() || client.player == null || client.world == null || client.getNetworkHandler() == null) {
            this.setEnabled(false);
            return;
        }
        this.resetTimers();
        this.resetBreakState();
    }

    @Override
    protected void onDisable() {
        this.resetTimers();
        this.resetBreakState();
    }

    private void runRestartTimer() {
        if (!((Boolean)this.restart.getValue()).booleanValue()) {
            this.restartWatch.reset();
            return;
        }
        if (this.restartWatch.finished((Double)this.restartDelay.getValue() * 60000.0)) {
            this.restartModule();
        }
    }

    private void runSell(ClientPlayerEntity player) {
        if (this.sellWatch.finished(70500.0)) {
            player.networkHandler.sendChatCommand("sellwood");
            this.sellWatch.reset();
        }
    }

    private void runPay(ClientPlayerEntity player) {
        String targetName;
        if (!((Boolean)this.autoPay.getValue()).booleanValue()) {
            return;
        }
        String string = targetName = this.payName.getValue() == null ? "" : ((String)this.payName.getValue()).trim();
        if (targetName.isEmpty()) {
            return;
        }
        if (this.payWatch.finished((Double)this.delay.getValue() * 500.0 + 200.0)) {
            player.networkHandler.sendChatCommand("pay " + targetName + " " + ((Double)this.payAmount.getValue()).intValue());
            this.payWatch.reset();
        }
    }

    private void runNuker(ClientPlayerEntity player, ClientWorld level, ClientPlayNetworkHandler connection) {
        BlockPos activeTarget;
        BlockPos target = this.resolveTarget(player.getBlockPos(), level);
        if (target == null) {
            this.currentTarget = null;
            this.clearBreakingState();
            return;
        }
        if (!target.equals((Object)this.currentTarget)) {
            this.clearBreakingState();
            this.currentTarget = target;
        }
        if ((activeTarget = this.currentTarget) == null || !this.isValidWoodTarget(activeTarget, level)) {
            this.currentTarget = null;
            this.clearBreakingState();
            return;
        }
        if (!activeTarget.equals((Object)this.breakingTarget)) {
            this.sendBreakPacket(connection, PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, activeTarget);
            this.breakingTarget = activeTarget;
        }
        for (int i = 0; i < 3; ++i) {
            if (level.getBlockState(activeTarget).isAir()) {
                this.currentTarget = null;
                this.clearBreakingState(false);
                return;
            }
            this.sendBreakPacket(connection, PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, activeTarget);
        }
        if (level.getBlockState(activeTarget).isAir()) {
            this.currentTarget = null;
            this.clearBreakingState(false);
            return;
        }
        player.swingHand(Hand.MAIN_HAND);
    }

    private BlockPos resolveTarget(BlockPos playerPos, ClientWorld level) {
        if (this.currentTarget != null && this.isValidWoodTarget(this.currentTarget, level)) {
            return this.currentTarget;
        }
        return this.findNearestWood(playerPos, level);
    }

    private BlockPos findNearestWood(BlockPos playerPos, ClientWorld level) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) {
            return null;
        }
        BlockPos closest = null;
        double closestDistance = Double.MAX_VALUE;
        for (int x = -6; x <= 6; ++x) {
            for (int y = -6; y <= 6; ++y) {
                for (int z = -6; z <= 6; ++z) {
                    double distance;
                    BlockPos position = playerPos.add(x, y, z);
                    if (!this.isValidWoodTarget(position, level) || !((distance = player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)position))) < closestDistance)) continue;
                    closest = position;
                    closestDistance = distance;
                }
            }
        }
        return closest;
    }

    private boolean isValidWoodTarget(BlockPos position, ClientWorld level) {
        if (!this.isWithinRange(position)) {
            return false;
        }
        BlockState state = level.getBlockState(position);
        return this.isWoodState(state) && this.canBreak(state, level, position);
    }

    private boolean isWoodState(BlockState state) {
        String name = state.getBlock().getTranslationKey().toLowerCase(Locale.ROOT);
        return name.contains("log") || name.contains("wood") || name.contains("stem") || state.isIn(BlockTags.LOGS);
    }

    private boolean canBreak(BlockState state, ClientWorld level, BlockPos position) {
        return !state.isAir() && state.getHardness((BlockView)level, position) >= 0.0f;
    }

    private void sendBreakPacket(ClientPlayNetworkHandler connection, PlayerActionC2SPacket.Action action, BlockPos target) {
        connection.sendPacket((Packet)new PlayerActionC2SPacket(action, target, Direction.UP));
    }

    private boolean isWithinRange(BlockPos position) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        return player != null && player.squaredDistanceTo(Vec3d.ofCenter((Vec3i)position)) <= 36.0;
    }

    private void clearBreakingState() {
        this.clearBreakingState(true);
    }

    private void clearBreakingState(boolean abort) {
        ClientPlayNetworkHandler connection = MinecraftClient.getInstance().getNetworkHandler();
        if (abort && this.breakingTarget != null && connection != null) {
            this.sendBreakPacket(connection, PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, this.breakingTarget);
        }
        this.breakingTarget = null;
    }

    private void resetBreakState() {
        this.currentTarget = null;
        this.clearBreakingState();
    }

    private void resetTimers() {
        this.sellWatch.reset();
        this.payWatch.reset();
        this.restartWatch.reset();
    }

    private void restartModule() {
        this.setEnabled(false);
        this.setEnabled(true);
    }
}

