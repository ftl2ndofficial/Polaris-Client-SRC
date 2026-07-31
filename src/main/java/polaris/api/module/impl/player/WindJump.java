package polaris.api.module.impl.player;

import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConfig;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.impl.LinearConstructor;
import polaris.api.module.impl.combat.aura.util.TaskPriority;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.utils.inventory.InventoryFlowManager;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.lookup.InventoryUtils;

public final class WindJump
extends Module {
    private static final float THROW_PITCH = 90.0f;
    private static final int ROTATION_WAIT_TICKS = 2;
    private static final long USE_TIMEOUT_MS = 750L;
    private final BindSetting keySetting = this.register(new BindSetting("Key", "Wind charge key.", KeyBind.keyboard(-1)));
    private Phase phase = Phase.IDLE;
    private int rotationTicks;
    private long lastThrowTime;
    private long useStartedAt;
    private boolean lastBindDown;

    public WindJump() {
        super("Wind Jump", "Wind charge jump helper.", ModuleCategory.PLAYER);
    }

    @Override
    protected void onDisable() {
        AngleConnection.INSTANCE.startReturning();
        this.resetState();
        this.lastBindDown = false;
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            this.resetState();
            return;
        }
        this.handleBind(client);
        if (this.phase == Phase.ROTATING) {
            boolean waitedEnough;
            Angle throwAngle = new Angle(client.player.getYaw(), 90.0f);
            AngleConnection.INSTANCE.rotateTo(throwAngle, 3, new AngleConfig(new LinearConstructor(), true, true), TaskPriority.HIGH_IMPORTANCE_1, this);
            ++this.rotationTicks;
            Angle currentRotation = AngleConnection.INSTANCE.getRotation();
            boolean rotationReady = currentRotation != null && currentRotation.getPitch() >= 80.0f;
            boolean bl = waitedEnough = this.rotationTicks >= 2;
            if (rotationReady && waitedEnough) {
                this.scheduleUse(client);
                this.phase = Phase.USING;
                this.useStartedAt = System.currentTimeMillis();
                return;
            }
            if (this.rotationTicks > 10) {
                this.finishAndReset();
            }
            return;
        }
        if (this.phase == Phase.USING) {
            if (InventoryTask.isSwapAndUseIdle() && InventoryFlowManager.isIdle() && System.currentTimeMillis() - this.useStartedAt >= 50L) {
                this.finishAndReset();
                return;
            }
            if (System.currentTimeMillis() - this.useStartedAt > 750L) {
                this.finishAndReset();
            }
        }
    }

    public boolean isRunning() {
        return this.phase != Phase.IDLE;
    }

    private void handleBind(MinecraftClient client) {
        if (client.currentScreen != null || this.phase != Phase.IDLE || client.getWindow() == null) {
            this.lastBindDown = false;
            return;
        }
        boolean down = ((KeyBind)this.keySetting.getValue()).isDown(client.getWindow().getHandle());
        if (down && !this.lastBindDown) {
            this.tryUseWindCharge(client);
        }
        this.lastBindDown = down;
    }

    private void tryUseWindCharge(MinecraftClient client) {
        boolean hasInventoryCharge;
        if (System.currentTimeMillis() - this.lastThrowTime < 100L) {
            return;
        }
        boolean hasHotbarCharge = InventoryUtils.findItemInHotbar(Items.WIND_CHARGE) != -1;
        boolean bl = hasInventoryCharge = InventoryUtils.findItemInInventory(Items.WIND_CHARGE) != -1;
        if (!hasHotbarCharge && !hasInventoryCharge) {
            client.player.sendMessage((Text)Text.literal((String)"Wind Charge not found"), false);
            return;
        }
        this.lastThrowTime = System.currentTimeMillis();
        this.phase = Phase.ROTATING;
        this.rotationTicks = 0;
        this.useStartedAt = 0L;
        AngleConnection.INSTANCE.forcePacketRotation(1);
    }

    private void scheduleUse(MinecraftClient client) {
        Angle throwAngle = new Angle(client.player.getYaw(), 90.0f);
        int hotbarSlot = InventoryUtils.findItemInHotbar(Items.WIND_CHARGE);
        if (hotbarSlot != -1) {
            InventoryTask.useHotbarItem(hotbarSlot, client.player.getInventory().getSelectedSlot(), true);
            return;
        }
        InventoryTask.swapAndUse(Items.WIND_CHARGE, true, throwAngle);
    }

    private void finishAndReset() {
        AngleConnection.INSTANCE.startReturning();
        this.resetState();
    }

    private void resetState() {
        this.phase = Phase.IDLE;
        this.rotationTicks = 0;
        this.useStartedAt = 0L;
    }

    private static enum Phase {
        IDLE,
        ROTATING,
        USING;

    }
}

