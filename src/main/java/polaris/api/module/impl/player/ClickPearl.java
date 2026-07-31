package polaris.api.module.impl.player;

import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.utils.chat.ChatMessage;
import polaris.utils.inventory.lookup.InventoryUtils;

public final class ClickPearl
extends Module {
    private static final long PRE_SWAP_DELAY_MS = 35L;
    private static final long PRE_USE_DELAY_MS = 35L;
    private static final long PRE_RESTORE_DELAY_MS = 35L;
    private static ClickPearl instance;
    private final BindSetting keySetting = this.register(new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430", "\u041a\u043d\u043e\u043f\u043a\u0430 \u0434\u043b\u044f \u0431\u0440\u043e\u0441\u043a\u0430 \u043f\u0435\u0440\u043a\u0438.", KeyBind.keyboard(-1)));
    private boolean throwPearl;
    private boolean lastBindDown;
    private long lastUseTime;
    private long actionTimer;
    private int previousSlot = -1;
    private int pendingHotbarSlot = -1;
    private int pendingInventorySlotId = -1;
    private boolean keysOverridden;
    private boolean wasForwardPressed;
    private boolean wasBackPressed;
    private boolean wasLeftPressed;
    private boolean wasRightPressed;
    private boolean wasJumpPressed;
    private ThrowState throwState = ThrowState.IDLE;
    private ThrowMode throwMode = ThrowMode.NONE;

    public ClickPearl() {
        super("ClickPearl", "Click Pearl", ModuleCategory.PLAYER);
        instance = this;
    }

    public static boolean shouldBypassInventoryMove() {
        return instance != null && ClickPearl.instance.throwMode == ThrowMode.INVENTORY && ClickPearl.instance.throwState != ThrowState.IDLE;
    }

    @Override
    protected void onDisable() {
        this.throwPearl = false;
        this.lastUseTime = 0L;
        this.lastBindDown = false;
        this.restoreMovement();
        this.resetThrowState();
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        MinecraftClient client = event.getClient();
        if (ClickPearl.mc.player == null || ClickPearl.mc.world == null) {
            this.resetThrowState();
            return;
        }
        this.updateBindState(client);
        if (this.throwState != ThrowState.IDLE) {
            this.maintainMovementStop();
            this.processThrow();
            return;
        }
        if (!this.throwPearl || ClickPearl.mc.currentScreen != null) {
            return;
        }
        if (System.currentTimeMillis() - this.lastUseTime < 200L) {
            return;
        }
        this.throwPearl = false;
        if (ClickPearl.mc.player.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())) {
            return;
        }
        if (ClickPearl.mc.player.getOffHandStack().getItem() == Items.ENDER_PEARL) {
            this.startThrow(ThrowMode.OFFHAND, -1, -1);
            return;
        }
        int hotbarSlot = this.findPearlInHotbar();
        if (hotbarSlot != -1) {
            this.startThrow(ThrowMode.HOTBAR, hotbarSlot, -1);
            return;
        }
        int inventorySlot = this.findPearlInInventory();
        if (inventorySlot != -1) {
            this.startThrow(ThrowMode.INVENTORY, -1, InventoryUtils.wrapSlot(inventorySlot));
            return;
        }
        ChatMessage.brandmessage("\u041d\u0435\u0442\u0443 \u0436\u0435\u043c\u0447\u0443\u0433\u0430");
    }

    private void updateBindState(MinecraftClient client) {
        if (client.getWindow() == null || client.currentScreen != null) {
            this.lastBindDown = false;
            return;
        }
        boolean bindDown = ((KeyBind)this.keySetting.getValue()).isDown(client.getWindow().getHandle());
        if (bindDown && !this.lastBindDown) {
            this.throwPearl = true;
        }
        this.lastBindDown = bindDown;
    }

    private void startThrow(ThrowMode mode, int hotbarSlot, int inventorySlotId) {
        this.throwMode = mode;
        this.previousSlot = ClickPearl.mc.player.getInventory().getSelectedSlot();
        this.pendingHotbarSlot = hotbarSlot;
        this.pendingInventorySlotId = inventorySlotId;
        this.wasForwardPressed = ClickPearl.mc.options.forwardKey.isPressed();
        this.wasBackPressed = ClickPearl.mc.options.backKey.isPressed();
        this.wasLeftPressed = ClickPearl.mc.options.leftKey.isPressed();
        this.wasRightPressed = ClickPearl.mc.options.rightKey.isPressed();
        this.wasJumpPressed = ClickPearl.mc.options.jumpKey.isPressed();
        this.keysOverridden = true;
        this.maintainMovementStop();
        if (ClickPearl.mc.player.isSprinting()) {
            ClickPearl.mc.player.setSprinting(false);
        }
        this.throwState = ThrowState.WAIT_BEFORE_SWAP;
        this.actionTimer = System.currentTimeMillis();
    }

    private int findPearlInHotbar() {
        for (int i = 0; i < 9; ++i) {
            if (ClickPearl.mc.player.getInventory().getStack(i).getItem() != Items.ENDER_PEARL) continue;
            return i;
        }
        return -1;
    }

    private int findPearlInInventory() {
        for (int i = 9; i < 36; ++i) {
            if (ClickPearl.mc.player.getInventory().getStack(i).getItem() != Items.ENDER_PEARL) continue;
            return i;
        }
        return -1;
    }

    private void processThrow() {
        switch (this.throwState.ordinal()) {
            case 1: {
                if (System.currentTimeMillis() - this.actionTimer < 35L) {
                    return;
                }
                switch (this.throwMode.ordinal()) {
                    case 1: 
                    case 2: {
                        break;
                    }
                    case 3: {
                        this.startInventoryPearlSwap();
                        break;
                    }
                    default: {
                        this.resetThrowState();
                        return;
                    }
                }
                this.throwState = ThrowState.WAIT_BEFORE_USE;
                this.actionTimer = System.currentTimeMillis();
                break;
            }
            case 2: {
                if (System.currentTimeMillis() - this.actionTimer < 35L) {
                    return;
                }
                switch (this.throwMode.ordinal()) {
                    case 1: {
                        this.useOffhandPearl();
                        break;
                    }
                    case 2: {
                        this.startHotbarPearlUse();
                        break;
                    }
                    case 3: {
                        this.useInventoryPearl();
                        break;
                    }
                    default: {
                        this.resetThrowState();
                        return;
                    }
                }
                this.lastUseTime = System.currentTimeMillis();
                this.throwState = ThrowState.WAIT_BEFORE_RESTORE;
                this.actionTimer = System.currentTimeMillis();
                break;
            }
            case 3: {
                if (System.currentTimeMillis() - this.actionTimer < 35L) {
                    return;
                }
                switch (this.throwMode.ordinal()) {
                    case 2: {
                        this.finishHotbarPearlUse();
                        break;
                    }
                    case 3: {
                        this.finishInventoryPearlUse();
                        break;
                    }
                }
                this.restoreMovement();
                this.resetThrowState();
                break;
            }
        }
    }

    private void useOffhandPearl() {
        ClickPearl.mc.interactionManager.interactItem((PlayerEntity)ClickPearl.mc.player, Hand.OFF_HAND);
        ClickPearl.mc.player.swingHand(Hand.OFF_HAND);
    }

    private void startHotbarPearlUse() {
        this.maintainMovementStop();
        if (this.pendingHotbarSlot != this.previousSlot) {
            InventoryUtils.syncSelectedHotbarSlot(this.pendingHotbarSlot);
        }
        ClickPearl.mc.interactionManager.interactItem((PlayerEntity)ClickPearl.mc.player, Hand.MAIN_HAND);
        ClickPearl.mc.player.swingHand(Hand.MAIN_HAND);
    }

    private void finishHotbarPearlUse() {
        this.maintainMovementStop();
        if (this.pendingHotbarSlot != this.previousSlot && this.previousSlot != -1) {
            InventoryUtils.syncSelectedHotbarSlot(this.previousSlot);
        }
    }

    private void startInventoryPearlSwap() {
        if (this.pendingInventorySlotId == -1 || this.previousSlot == -1) {
            return;
        }
        this.maintainMovementStop();
        InventoryUtils.click(this.pendingInventorySlotId, this.previousSlot, SlotActionType.SWAP);
    }

    private void useInventoryPearl() {
        if (this.pendingInventorySlotId == -1 || this.previousSlot == -1) {
            return;
        }
        this.maintainMovementStop();
        ClickPearl.mc.interactionManager.interactItem((PlayerEntity)ClickPearl.mc.player, Hand.MAIN_HAND);
        ClickPearl.mc.player.swingHand(Hand.MAIN_HAND);
    }

    private void finishInventoryPearlUse() {
        if (this.pendingInventorySlotId == -1 || this.previousSlot == -1) {
            return;
        }
        this.maintainMovementStop();
        InventoryUtils.click(this.pendingInventorySlotId, this.previousSlot, SlotActionType.SWAP);
        InventoryUtils.syncSelectedHotbarSlot(this.previousSlot);
    }

    private void maintainMovementStop() {
        ClickPearl.mc.options.forwardKey.setPressed(false);
        ClickPearl.mc.options.backKey.setPressed(false);
        ClickPearl.mc.options.leftKey.setPressed(false);
        ClickPearl.mc.options.rightKey.setPressed(false);
        ClickPearl.mc.options.jumpKey.setPressed(false);
        ClickPearl.mc.options.sprintKey.setPressed(false);
        if (ClickPearl.mc.player.isSprinting()) {
            ClickPearl.mc.player.setSprinting(false);
        }
    }

    private void restoreMovement() {
        if (!this.keysOverridden) {
            return;
        }
        ClickPearl.mc.options.forwardKey.setPressed(this.wasForwardPressed);
        ClickPearl.mc.options.backKey.setPressed(this.wasBackPressed);
        ClickPearl.mc.options.leftKey.setPressed(this.wasLeftPressed);
        ClickPearl.mc.options.rightKey.setPressed(this.wasRightPressed);
        ClickPearl.mc.options.jumpKey.setPressed(this.wasJumpPressed);
        this.keysOverridden = false;
    }

    private void resetThrowState() {
        this.throwState = ThrowState.IDLE;
        this.throwMode = ThrowMode.NONE;
        this.actionTimer = 0L;
        this.previousSlot = -1;
        this.pendingHotbarSlot = -1;
        this.pendingInventorySlotId = -1;
        this.keysOverridden = false;
    }

    private static enum ThrowState {
        IDLE,
        WAIT_BEFORE_SWAP,
        WAIT_BEFORE_USE,
        WAIT_BEFORE_RESTORE;

    }

    private static enum ThrowMode {
        NONE,
        OFFHAND,
        HOTBAR,
        INVENTORY;

    }
}

