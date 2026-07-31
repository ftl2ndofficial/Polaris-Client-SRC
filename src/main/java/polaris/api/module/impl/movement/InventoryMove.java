package polaris.api.module.impl.movement;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.Window;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import org.lwjgl.glfw.GLFW;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.CloseScreenEvent;
import polaris.api.events.impl.HotBarScrollEvent;
import polaris.api.events.impl.InputEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.screens.clickgui.ClickGui;
import polaris.utils.inventory.InventoryFlowManager;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;

public final class InventoryMove
extends Module {
    private static final long DEFAULT_PHASE_DELAY_MS = 0L;
    private static final long FUN_TIME_PHASE_DELAY_MS = 0L;
    private static final long FUN_TIME_CLOSE_DELAY_MS = 0L;
    private static final long FUN_TIME_CLOSE_MAX_DELAY_MS = 0L;
    private static final long FUN_TIME_RESTORE_DELAY_MS = 0L;
    private static final long FUN_TIME_SOFT_CLICK_DELAY_MS = 1L;
    private static final double FUN_TIME_CLOSE_MAX_SPEED_SQ = 1.0E-4;
    private static final int FUN_TIME_PACKETS_PER_TICK = 440;
    private static final int FUN_TIME_CLOSE_PACKETS_PER_TICK = 440;
    private static InventoryMove instance;
    private final ModeSetting mode = new ModeSetting("Mode", "Inventory move bypass mode.", "Normal", "Normal", "FunTime");
    private final List<Packet<?>> packets = new ArrayList();
    private MovePhase movePhase = MovePhase.READY;
    private long actionStartTime = 0L;
    private boolean playerFullyStopped = false;
    private boolean wasForwardPressed;
    private boolean wasBackPressed;
    private boolean wasLeftPressed;
    private boolean wasRightPressed;
    private boolean wasJumpPressed;
    private boolean keysOverridden = false;
    private boolean inventoryOpened = false;
    private boolean packetsHeld = false;
    private boolean closingScreen = false;
    private boolean delayedClosePending = false;
    private boolean bypassCloseEvent = false;
    private boolean softClickSlowdown = false;

    public InventoryMove() {
        super("Inventory Move", "Allows movement while screens are open.", ModuleCategory.MOVEMENT);
        this.register(this.mode);
        instance = this;
    }

    public static InventoryMove getInstance() {
        return instance;
    }

    public String getSelectedMode() {
        return (String)this.mode.getValue();
    }

    public boolean shouldPreserveInventoryMovementInput() {
        return this.isEnabled() && !this.isClickGuiOpen() && this.isInventoryScreenOpen() && InventoryFlowManager.isMovementAllowed() && !this.shouldFreezeCloseInput();
    }

    public boolean shouldSuppressSprintInput() {
        if (this.softClickSlowdown && !this.delayedClosePending) {
            return false;
        }
        return !this.isClickGuiOpen() && (this.closingScreen || this.movePhase != MovePhase.READY && !this.shouldForceInventorySprint());
    }

    @Override
    protected void onDisable() {
        InventoryFlowManager.reset();
        this.resetState();
    }

    @Override
    public void onTick(MinecraftClient client) {
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        MinecraftClient client = event.getClient();
        if (client.player == null || client.world == null) {
            this.resetState();
            return;
        }
        this.processLegitMovement();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        Packet<?> packet2;
        if (event.isSend() && event.getPacket() instanceof CloseHandledScreenC2SPacket && this.isFunTimeMode() && this.shouldDelayCloseScreen(InventoryMove.mc.currentScreen) && !this.bypassCloseEvent) {
            event.setCancelled(true);
            this.startDelayedClose();
            return;
        }
        if (event.isSend() && (packet2 = event.getPacket()) instanceof ClickSlotC2SPacket) {
            ClickSlotC2SPacket packet = (ClickSlotC2SPacket)packet2;
            if (this.isFunTimeMode() && (this.packetsHeld || this.hasDirectionalMovementInput()) && InventoryFlowManager.shouldSkipExecution()) {
                this.packets.add((Packet<?>)packet);
                event.setCancelled(true);
                this.packetsHeld = true;
                this.startSlowdownForInventoryClick(packet);
                return;
            }
        }
        if (event.isReceive() && event.getPacket() instanceof CloseScreenS2CPacket && this.shouldIgnoreServerClosePacket()) {
            event.setCancelled(true);
        }
    }

    @SubscribeEvent
    private void onCloseScreen(CloseScreenEvent event) {
        if (this.bypassCloseEvent) {
            return;
        }
        this.closingScreen = true;
        this.stopPlayerSprintBeforeClose();
        if (this.isFunTimeMode() && this.delayedClosePending) {
            event.setCancelled(true);
            return;
        }
        if (this.shouldDelayCloseScreen(event.getScreen())) {
            event.setCancelled(true);
            this.startDelayedClose();
            return;
        }
        if (this.packetsHeld && this.movePhase == MovePhase.ALLOW_MOVEMENT) {
            if (this.isFunTimeMode()) {
                event.setCancelled(true);
                this.delayedClosePending = true;
            }
            this.movePhase = MovePhase.SLOWING_DOWN;
            this.actionStartTime = System.currentTimeMillis();
        }
    }

    @SubscribeEvent
    private void onInput(InputEvent event) {
        if (event == null || InventoryMove.mc.player == null) {
            return;
        }
        if (this.shouldFreezeCloseInput()) {
            event.inputNone();
            return;
        }
        if (this.shouldForceSoftClickSprint()) {
            event.setSprinting(true);
            return;
        }
        if (this.shouldForceInventorySprint()) {
            event.setSprinting(true);
        } else if (this.shouldSuppressSprintInput()) {
            event.setSprinting(false);
        }
    }

    @SubscribeEvent
    private void onScroll(HotBarScrollEvent event) {
        if (MinecraftClient.getInstance().currentScreen != null && !(MinecraftClient.getInstance().currentScreen instanceof ChatScreen)) {
            event.setCancelled(true);
        }
    }

    private void processLegitMovement() {
        boolean hasOpenScreen;
        if (this.isClickGuiOpen()) {
            return;
        }
        boolean bl = hasOpenScreen = InventoryMove.mc.currentScreen != null;
        if (hasOpenScreen && !this.inventoryOpened && this.movePhase == MovePhase.READY) {
            this.closingScreen = false;
            this.startLegitMovement();
            this.inventoryOpened = true;
        }
        if (!hasOpenScreen && this.inventoryOpened) {
            this.stopInventorySprint();
            if (this.packetsHeld && this.movePhase == MovePhase.ALLOW_MOVEMENT) {
                this.movePhase = MovePhase.SLOWING_DOWN;
                this.actionStartTime = System.currentTimeMillis();
            } else if (!this.packetsHeld) {
                this.resetState();
            }
            this.inventoryOpened = false;
            this.closingScreen = this.packetsHeld || this.delayedClosePending;
            return;
        }
        if (this.movePhase != MovePhase.READY) {
            this.handleMovementStates();
        }
    }

    private void startLegitMovement() {
        this.captureMovementKeyStates();
        this.movePhase = MovePhase.ALLOW_MOVEMENT;
        this.keysOverridden = false;
        this.packetsHeld = false;
    }

    private void handleMovementStates() {
        for (int phaseBudget = 0; phaseBudget < 6; ++phaseBudget) {
            long elapsed = System.currentTimeMillis() - this.actionStartTime;
            boolean continueSameTick = false;
            switch (this.movePhase.ordinal()) {
                case 1: {
                    long slowdownDelay;
                    if (this.softClickSlowdown) {
                        this.keepSoftClickMovement();
                    } else if (!this.keysOverridden) {
                        InventoryMove.mc.options.forwardKey.setPressed(false);
                        InventoryMove.mc.options.backKey.setPressed(false);
                        InventoryMove.mc.options.leftKey.setPressed(false);
                        InventoryMove.mc.options.rightKey.setPressed(false);
                        InventoryMove.mc.options.jumpKey.setPressed(false);
                        this.keysOverridden = true;
                    }
                    if (!this.softClickSlowdown) {
                        this.stopInventorySprint();
                    }
                    if (!this.hasDelayElapsed(elapsed, slowdownDelay = this.getSlowdownDelayMs())) {
                        return;
                    }
                    this.movePhase = MovePhase.SEND_PACKETS;
                    this.actionStartTime = System.currentTimeMillis();
                    continueSameTick = this.isInstantDelay(slowdownDelay);
                    break;
                }
                case 2: {
                    if (!this.isInventoryScreenOpen()) break;
                    InventoryFlowManager.updateMoveKeys();
                    this.forceInventorySprint();
                    break;
                }
                case 5: {
                    if (this.softClickSlowdown) {
                        this.keepSoftClickMovement();
                    } else {
                        this.stopInventorySprint();
                    }
                    if (!this.packets.isEmpty()) {
                        if (this.isFunTimeMode()) {
                            if (!this.hasDelayElapsed(elapsed, 0L)) {
                                return;
                            }
                            int packetLimit = this.delayedClosePending ? 440 : 440;
                            int packetsToSend = Math.min(packetLimit, this.packets.size());
                            for (int i = 0; i < packetsToSend; ++i) {
                                this.sendHeldPacket(this.packets.remove(0));
                            }
                            this.actionStartTime = System.currentTimeMillis();
                            if (!this.packets.isEmpty()) {
                                return;
                            }
                        }
                        if (!this.packets.isEmpty()) {
                            this.packets.forEach(this::sendHeldPacket);
                            this.packets.clear();
                        }
                    }
                    this.packetsHeld = false;
                    if (this.delayedClosePending) {
                        this.movePhase = MovePhase.CLOSE_SCREEN;
                        this.actionStartTime = System.currentTimeMillis();
                        continueSameTick = this.isInstantDelay(0L);
                        break;
                    }
                    this.movePhase = MovePhase.SPEEDING_UP;
                    this.actionStartTime = System.currentTimeMillis();
                    continueSameTick = this.isInstantDelay(this.getRestoreDelayMs());
                    break;
                }
                case 3: {
                    this.stopPlayerSprintBeforeClose();
                    if (this.shouldWaitBeforeClose(elapsed)) {
                        return;
                    }
                    this.closeDelayedScreen();
                    this.movePhase = MovePhase.SPEEDING_UP;
                    this.actionStartTime = System.currentTimeMillis();
                    continueSameTick = this.isInstantDelay(this.getRestoreDelayMs());
                    break;
                }
                case 4: {
                    long restoreDelay = this.getRestoreDelayMs();
                    if (!this.hasDelayElapsed(elapsed, restoreDelay)) {
                        if (this.softClickSlowdown) {
                            this.keepSoftClickMovement();
                        } else if (this.isFunTimeMode()) {
                            this.stopPlayerSprintBeforeClose();
                        }
                        return;
                    }
                    if (this.keysOverridden) {
                        this.restoreKeyStates();
                    }
                    this.movePhase = MovePhase.FINISHED;
                    continueSameTick = true;
                    break;
                }
                case 6: {
                    this.resetState();
                    return;
                }
                default: {
                    return;
                }
            }
            if (continueSameTick) continue;
            return;
        }
    }

    private void restoreKeyStates() {
        boolean currentForward = this.isKeyPressed(InventoryMove.mc.options.forwardKey);
        boolean currentBack = this.isKeyPressed(InventoryMove.mc.options.backKey);
        boolean currentLeft = this.isKeyPressed(InventoryMove.mc.options.leftKey);
        boolean currentRight = this.isKeyPressed(InventoryMove.mc.options.rightKey);
        boolean currentJump = this.isKeyPressed(InventoryMove.mc.options.jumpKey);
        InventoryMove.mc.options.forwardKey.setPressed(this.wasForwardPressed && currentForward);
        InventoryMove.mc.options.backKey.setPressed(this.wasBackPressed && currentBack);
        InventoryMove.mc.options.leftKey.setPressed(this.wasLeftPressed && currentLeft);
        InventoryMove.mc.options.rightKey.setPressed(this.wasRightPressed && currentRight);
        InventoryMove.mc.options.jumpKey.setPressed(this.wasJumpPressed && currentJump);
        this.keysOverridden = false;
    }

    private float lerp(float start, float end, float delta) {
        return start + (end - start) * delta;
    }

    private void resetState() {
        if (this.keysOverridden) {
            this.restoreKeyStates();
        }
        this.movePhase = MovePhase.READY;
        this.playerFullyStopped = false;
        this.inventoryOpened = false;
        this.packetsHeld = false;
        this.closingScreen = false;
        this.delayedClosePending = false;
        this.bypassCloseEvent = false;
        this.softClickSlowdown = false;
        this.packets.clear();
        this.restoreSprintKeyState();
    }

    private void stopInventorySprint() {
        if (InventoryMove.mc.options != null) {
            InventoryMove.mc.options.sprintKey.setPressed(false);
        }
    }

    private void forceInventorySprint() {
        if (!this.hasDirectionalMovementInput()) {
            this.stopPlayerSprintBeforeClose();
            return;
        }
        if (InventoryMove.mc.options != null) {
            InventoryMove.mc.options.sprintKey.setPressed(true);
        }
        if (InventoryMove.mc.player != null && !InventoryMove.mc.player.isSprinting()) {
            InventoryMove.mc.player.setSprinting(true);
        }
    }

    private void stopPlayerSprintBeforeClose() {
        this.stopInventorySprint();
        if (InventoryMove.mc.player != null) {
            InventoryMove.mc.player.setSprinting(false);
        }
    }

    private void keepSoftClickMovement() {
        if (this.isInventoryScreenOpen()) {
            InventoryFlowManager.updateMoveKeys();
            this.forceInventorySprint();
        }
    }

    private void restoreSprintKeyState() {
        if (InventoryMove.mc.options != null) {
            InventoryMove.mc.options.sprintKey.setPressed(this.isKeyPressed(InventoryMove.mc.options.sprintKey));
        }
    }

    private boolean isInventoryScreenOpen() {
        return InventoryMove.mc.currentScreen != null && !(InventoryMove.mc.currentScreen instanceof ChatScreen);
    }

    private boolean isClickGuiOpen() {
        return InventoryMove.mc.currentScreen instanceof ClickGui;
    }

    private boolean shouldForceInventorySprint() {
        return !this.closingScreen && InventoryFlowManager.isMovementAllowed() && this.isInventoryScreenOpen() && this.hasDirectionalMovementInput() && (this.movePhase == MovePhase.READY || this.movePhase == MovePhase.ALLOW_MOVEMENT);
    }

    private boolean shouldForceSoftClickSprint() {
        return this.softClickSlowdown && !this.delayedClosePending && InventoryFlowManager.isMovementAllowed() && this.isInventoryScreenOpen() && this.hasDirectionalMovementInput();
    }

    private boolean shouldFreezeCloseInput() {
        if (this.softClickSlowdown && !this.delayedClosePending) {
            return false;
        }
        return this.isFunTimeMode() && (this.delayedClosePending || this.movePhase == MovePhase.SLOWING_DOWN || this.movePhase == MovePhase.SEND_PACKETS || this.movePhase == MovePhase.CLOSE_SCREEN || this.movePhase == MovePhase.SPEEDING_UP);
    }

    private long getSlowdownDelayMs() {
        if (this.softClickSlowdown) {
            return 1L;
        }
        return this.isFunTimeMode() ? 0L : 0L;
    }

    private long getRestoreDelayMs() {
        return this.isFunTimeMode() ? 0L : 0L;
    }

    private boolean hasDelayElapsed(long elapsed, long delayMs) {
        return this.isInstantDelay(delayMs) || elapsed >= delayMs;
    }

    private boolean isInstantDelay(long delayMs) {
        return delayMs <= 1L;
    }

    private boolean shouldWaitBeforeClose(long elapsed) {
        return !this.hasDelayElapsed(elapsed, 0L);
    }

    private boolean isFunTimeMode() {
        return "FunTime".equals(this.mode.getValue());
    }

    private boolean shouldDelayCloseScreen(Screen screen) {
        return this.isFunTimeMode() && screen != null && !(screen instanceof ChatScreen) && !(screen instanceof ClickGui);
    }

    private boolean shouldIgnoreServerClosePacket() {
        return this.isFunTimeMode() && (this.delayedClosePending || this.closingScreen || this.packetsHeld || this.movePhase == MovePhase.SLOWING_DOWN || this.movePhase == MovePhase.SEND_PACKETS || this.movePhase == MovePhase.CLOSE_SCREEN || this.movePhase == MovePhase.SPEEDING_UP);
    }

    private void startSlowdownForInventoryClick(ClickSlotC2SPacket packet) {
        if (!this.isFunTimeMode() || this.movePhase != MovePhase.ALLOW_MOVEMENT || !this.hasDirectionalMovementInput()) {
            return;
        }
        SlotActionType clickType = packet.comp_3846();
        if (clickType != SlotActionType.PICKUP && clickType != SlotActionType.QUICK_CRAFT && clickType != SlotActionType.PICKUP_ALL && clickType != SlotActionType.QUICK_MOVE && clickType != SlotActionType.THROW) {
            return;
        }
        this.softClickSlowdown = true;
        this.keepSoftClickMovement();
        this.movePhase = MovePhase.SLOWING_DOWN;
        this.actionStartTime = System.currentTimeMillis();
    }

    private void sendHeldPacket(Packet<?> packet) {
        if (packet instanceof ClickSlotC2SPacket) {
            ClickSlotC2SPacket clickPacket = (ClickSlotC2SPacket)packet;
            if (InventoryMove.mc.player != null && clickPacket.comp_3842() != InventoryMove.mc.player.currentScreenHandler.syncId) {
                return;
            }
        }
        PlayerInteractionHelper.sendPacketWithOutEvent(packet);
    }

    private boolean hasCloseMovement() {
        if (InventoryMove.mc.player == null) {
            return false;
        }
        double motionX = InventoryMove.mc.player.getVelocity().x;
        double motionZ = InventoryMove.mc.player.getVelocity().z;
        return motionX * motionX + motionZ * motionZ > 1.0E-4;
    }

    private void startDelayedClose() {
        this.delayedClosePending = true;
        this.closingScreen = true;
        this.softClickSlowdown = false;
        this.stopPlayerSprintBeforeClose();
        if (this.movePhase == MovePhase.READY) {
            this.captureMovementKeyStates();
            this.keysOverridden = false;
            this.inventoryOpened = true;
            this.movePhase = MovePhase.ALLOW_MOVEMENT;
        }
        if (this.movePhase == MovePhase.ALLOW_MOVEMENT) {
            this.movePhase = MovePhase.SLOWING_DOWN;
            this.actionStartTime = System.currentTimeMillis();
        }
    }

    private void captureMovementKeyStates() {
        this.wasForwardPressed = this.isKeyPressed(InventoryMove.mc.options.forwardKey);
        this.wasBackPressed = this.isKeyPressed(InventoryMove.mc.options.backKey);
        this.wasLeftPressed = this.isKeyPressed(InventoryMove.mc.options.leftKey);
        this.wasRightPressed = this.isKeyPressed(InventoryMove.mc.options.rightKey);
        this.wasJumpPressed = this.isKeyPressed(InventoryMove.mc.options.jumpKey);
    }

    private boolean hasDirectionalMovementInput() {
        return InventoryMove.mc.options != null && (this.isKeyPressed(InventoryMove.mc.options.forwardKey) || this.isKeyPressed(InventoryMove.mc.options.backKey) || this.isKeyPressed(InventoryMove.mc.options.leftKey) || this.isKeyPressed(InventoryMove.mc.options.rightKey));
    }

    private void closeDelayedScreen() {
        if (!this.delayedClosePending || InventoryMove.mc.player == null) {
            return;
        }
        this.bypassCloseEvent = true;
        try {
            InventoryTask.closeScreen(false);
        }
        finally {
            this.bypassCloseEvent = false;
            this.delayedClosePending = false;
        }
    }

    private boolean isKeyPressed(KeyBinding key) {
        if (mc.getWindow() == null) {
            return false;
        }
        InputUtil.Key inputKey = InputUtil.fromTranslationKey((String)key.getBoundKeyTranslationKey());
        long handle = mc.getWindow().getHandle();
        return switch (inputKey.getCategory()) {
            case InputUtil.Type.KEYSYM -> InputUtil.isKeyPressed((Window)mc.getWindow(), (int)inputKey.getCode());
            case InputUtil.Type.MOUSE -> {
                if (GLFW.glfwGetMouseButton((long)handle, (int)inputKey.getCode()) == 1) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    private static enum MovePhase {
        READY,
        SLOWING_DOWN,
        ALLOW_MOVEMENT,
        CLOSE_SCREEN,
        SPEEDING_UP,
        SEND_PACKETS,
        FINISHED;

    }
}

