package polaris.api.module.impl.misc;

import java.util.List;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.HotBarScrollEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.utils.chat.ChatMessage;
import polaris.utils.inventory.InventoryFlowManager;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.bind.InventoryBindHelper;
import polaris.utils.inventory.lookup.InventoryUtils;

public final class ElytraHelper
extends Module {
    private static final int HOTBAR_SELECT_DELAY_TICKS = 0;
    private static final int HOTBAR_RESTORE_DELAY_TICKS = 0;
    private static final int INVENTORY_SELECT_DELAY_TICKS = 0;
    private static final int INVENTORY_RESTORE_DELAY_TICKS = 0;
    private static final List<Item> CHESTPLATES = List.of(Items.NETHERITE_CHESTPLATE, Items.DIAMOND_CHESTPLATE, Items.CHAINMAIL_CHESTPLATE, Items.IRON_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.LEATHER_CHESTPLATE);
    private final BindSetting swapBind = this.register(new BindSetting("Swap Bind", "Swap elytra/chestplate bind.", KeyBind.NONE));
    private final BindSetting fireworkBind = this.register(new BindSetting("Firework Bind", "Use firework bind.", KeyBind.NONE));
    private final BooleanSetting autoTakeoff = this.register(new BooleanSetting("Auto Takeoff", "Automatically toggles jump for elytra takeoff.", false));
    private final BooleanSetting autoFirework = this.register(new BooleanSetting("Auto Firework", "Automatically uses firework after takeoff.", false));
    private final StopWatch autoFireworkTimer = new StopWatch();
    private final StopWatch fireworkUseTimer = new StopWatch();
    private boolean autoFireworkArmed;
    private boolean lastSwapPressed;
    private boolean lastFireworkPressed;
    private FireworkPhase fireworkPhase = FireworkPhase.IDLE;
    private int fireworkPhaseTicks;
    private int previousHotbarSlot = -1;
    private int restoreInventorySlot = -1;

    public ElytraHelper() {
        super("Elytra Helper", "Helps with elytra swapping and fireworks.", ModuleCategory.MISC);
        this.autoFirework.visibleWhen(this.autoTakeoff::getValue);
    }

    @Override
    protected void onDisable() {
        this.resetState();
    }

    @SubscribeEvent
    private void onTick(TickEvent.Pre event) {
        if (ElytraHelper.mc.player == null || ElytraHelper.mc.world == null) {
            this.resetState();
            return;
        }
        this.updateFireworkUse();
        boolean swapPressed = InventoryBindHelper.isHeld(mc, this.swapBind);
        boolean fireworkPressed = InventoryBindHelper.isHeld(mc, this.fireworkBind);
        if (ElytraHelper.mc.currentScreen != null) {
            this.lastSwapPressed = swapPressed;
            this.lastFireworkPressed = fireworkPressed;
            return;
        }
        if (!this.lastSwapPressed && swapPressed && !this.isBusy()) {
            this.startArmorSwap();
        }
        if (!this.lastFireworkPressed && fireworkPressed && !this.isBusy()) {
            this.useFirework();
        }
        this.processAutoFirework();
        this.lastSwapPressed = swapPressed;
        this.lastFireworkPressed = fireworkPressed;
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        if (ElytraHelper.mc.player == null) {
            return;
        }
        if (!(((Boolean)this.autoTakeoff.getValue()).booleanValue() && InventoryUtils.isElytraEquipped() && InventoryUtils.isElytraUsable())) {
            return;
        }
        event.setJumping(ElytraHelper.mc.player.age % 2 == 0);
        if (!ElytraHelper.mc.player.isGliding()) {
            this.autoFireworkTimer.reset();
        }
    }

    @SubscribeEvent
    private void onScroll(HotBarScrollEvent event) {
        if (ElytraHelper.mc.player == null || ElytraHelper.mc.world == null || ElytraHelper.mc.currentScreen != null || this.isBusy()) {
            return;
        }
        if (InventoryBindHelper.matchesScroll(event, this.swapBind)) {
            event.setCancelled(true);
            this.startArmorSwap();
        }
        if (InventoryBindHelper.matchesScroll(event, this.fireworkBind)) {
            event.setCancelled(true);
            this.useFirework();
        }
    }

    private void startArmorSwap() {
        boolean swappingToElytra;
        Slot slot = this.findChestSwapSlot();
        boolean bl = swappingToElytra = !InventoryUtils.isElytraEquipped();
        if (slot == null) {
            ChatMessage.brandmessage(swappingToElytra ? "No elytra found." : "No chestplate found.");
            return;
        }
        InventoryTask.moveItem(slot, 6, this.shouldQueueSwap(), true);
        ChatMessage.brandmessage(swappingToElytra ? "Swapped to elytra." : "Swapped to chestplate.");
        if (swappingToElytra) {
            this.armAutoFirework();
        } else {
            this.autoFireworkArmed = false;
        }
    }

    private Slot findChestSwapSlot() {
        return InventoryUtils.isElytraEquipped() ? InventoryTask.getSlot(CHESTPLATES) : InventoryTask.getSlot(Items.ELYTRA);
    }

    private void useFirework() {
        if (ElytraHelper.mc.player == null || !InventoryUtils.isElytraEquipped()) {
            return;
        }
        if (!this.fireworkUseTimer.finished(1.0)) {
            return;
        }
        if (ElytraHelper.mc.player.getItemCooldownManager().isCoolingDown(Items.FIREWORK_ROCKET.getDefaultStack())) {
            return;
        }
        this.previousHotbarSlot = ElytraHelper.mc.player.getInventory().getSelectedSlot();
        this.restoreInventorySlot = -1;
        if (ElytraHelper.mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
            this.startFireworkPhase(FireworkPhase.USE, 0);
            return;
        }
        int hotbarSlot = InventoryTask.findHotbarSlot(Items.FIREWORK_ROCKET);
        if (hotbarSlot != -1) {
            InventoryUtils.syncSelectedHotbarSlot(hotbarSlot);
            this.startFireworkPhase(FireworkPhase.WAIT_SELECTED, 0);
            return;
        }
        int inventorySlot = InventoryTask.findInventorySlot(Items.FIREWORK_ROCKET);
        if (inventorySlot != -1) {
            this.restoreInventorySlot = inventorySlot;
            this.queueFireworkSwap(inventorySlot, this.previousHotbarSlot);
            this.startFireworkPhase(FireworkPhase.WAIT_SWAP, 0);
        }
    }

    private void updateFireworkUse() {
        if (this.fireworkPhase == FireworkPhase.IDLE) {
            return;
        }
        if (ElytraHelper.mc.player == null || ElytraHelper.mc.interactionManager == null || ElytraHelper.mc.currentScreen != null) {
            this.resetFireworkUse();
            return;
        }
        if (this.fireworkPhaseTicks > 0) {
            --this.fireworkPhaseTicks;
            return;
        }
        switch (this.fireworkPhase.ordinal()) {
            case 1: {
                if (!InventoryFlowManager.isIdle()) {
                    return;
                }
                this.startFireworkPhase(FireworkPhase.WAIT_SELECTED, 0);
                break;
            }
            case 2: {
                this.startFireworkPhase(FireworkPhase.USE, 0);
                break;
            }
            case 3: {
                if (ElytraHelper.mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
                    ElytraHelper.mc.interactionManager.interactItem((PlayerEntity)ElytraHelper.mc.player, Hand.MAIN_HAND);
                    ElytraHelper.mc.player.swingHand(Hand.MAIN_HAND);
                    this.fireworkUseTimer.reset();
                }
                this.startFireworkPhase(FireworkPhase.RESTORE, this.restoreInventorySlot != -1 ? 0 : 0);
                break;
            }
            case 4: {
                if (this.restoreInventorySlot != -1) {
                    this.queueFireworkSwap(this.restoreInventorySlot, this.previousHotbarSlot);
                    this.startFireworkPhase(FireworkPhase.WAIT_RESTORE, 0);
                    break;
                }
                if (this.previousHotbarSlot >= 0 && this.previousHotbarSlot <= 8) {
                    InventoryUtils.syncSelectedHotbarSlot(this.previousHotbarSlot);
                    this.resetFireworkUse();
                    break;
                }
                this.resetFireworkUse();
                break;
            }
            case 5: {
                if (!InventoryFlowManager.isIdle()) {
                    return;
                }
                this.resetFireworkUse();
                break;
            }
            default: {
                this.resetFireworkUse();
            }
        }
    }

    private void startFireworkPhase(FireworkPhase phase, int ticks) {
        this.fireworkPhase = phase;
        this.fireworkPhaseTicks = Math.max(0, ticks);
    }

    private void queueFireworkSwap(int inventorySlot, int hotbarSlot) {
        InventoryFlowManager.addTask(() -> InventoryTask.swap(inventorySlot, hotbarSlot, false));
    }

    private void resetFireworkUse() {
        this.fireworkPhase = FireworkPhase.IDLE;
        this.fireworkPhaseTicks = 0;
        this.previousHotbarSlot = -1;
        this.restoreInventorySlot = -1;
    }

    private void processAutoFirework() {
        if (ElytraHelper.mc.player == null) {
            return;
        }
        if (!((Boolean)this.autoTakeoff.getValue()).booleanValue() || !((Boolean)this.autoFirework.getValue()).booleanValue()) {
            this.autoFireworkArmed = false;
            return;
        }
        if (!this.autoFireworkArmed || ElytraHelper.mc.currentScreen != null || this.isBusy()) {
            return;
        }
        if (!(InventoryUtils.isElytraEquipped() && ElytraHelper.mc.player.isGliding() && this.autoFireworkTimer.finished(75.0))) {
            return;
        }
        this.useFirework();
        this.autoFireworkArmed = false;
        this.autoFireworkTimer.reset();
    }

    private void armAutoFirework() {
        this.autoFireworkArmed = (Boolean)this.autoTakeoff.getValue() != false && (Boolean)this.autoFirework.getValue() != false;
        this.autoFireworkTimer.reset();
    }

    private boolean shouldQueueSwap() {
        return !InventoryTask.isMoveMode("ReallyWorld");
    }

    private boolean isBusy() {
        return !InventoryFlowManager.script.isFinished() || !InventoryFlowManager.postScript.isFinished() || !InventoryTask.isSwapAndUseIdle() || this.fireworkPhase != FireworkPhase.IDLE;
    }

    private void resetState() {
        this.autoFireworkArmed = false;
        this.lastSwapPressed = false;
        this.lastFireworkPressed = false;
        this.autoFireworkTimer.reset();
        this.fireworkUseTimer.reset();
        this.resetFireworkUse();
    }

    private static enum FireworkPhase {
        IDLE,
        WAIT_SWAP,
        WAIT_SELECTED,
        USE,
        RESTORE,
        WAIT_RESTORE;

    }
}

