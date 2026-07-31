package polaris.api.module.impl.combat;

import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AntiBot;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.repository.friend.FriendUtils;

public class AutoTotem
extends Module {
    private static final long EQUIP_ATTEMPT_COOLDOWN_MS = 250L;
    private static final long SLOWING_DOWN_DELAY_MS = 1L;
    private static final long SWAP_DELAY_MS = 25L;
    private static final long AWAIT_SWITCH_TIMEOUT_MS = 50L;
    private static final long RESTORE_SLOT_DELAY_MS = 25L;
    private static final long SPEEDING_UP_DELAY_MS = 25L;
    private final NumberSetting healthThreshold = this.register(new NumberSetting("Health", "Health threshold.", 4.5, 1.0, 20.0, 0.5));
    private final NumberSetting elytraHealth = this.register(new NumberSetting("Elytra Health", "Elytra health threshold.", 8.5, 1.0, 20.0, 0.5));
    private final MultiModeSetting triggers = this.register(new MultiModeSetting("Triggers", "Totem equip triggers.", new String[]{"Crystal", "Fall", "Elytra", "Mace"}, "Crystal", "Fall", "Elytra", "Mace"));
    private final BooleanSetting returnItem = this.register(new BooleanSetting("Return Item", "Return offhand item after danger.", true));
    private final NumberSetting crystalDistance = this.register(new NumberSetting("Crystal Distance", "Danger crystal distance.", 4.0, 1.0, 6.0, 0.5));
    private final NumberSetting crystalHeight = this.register(new NumberSetting("Crystal Height", "Danger crystal vertical distance.", 2.5, 0.5, 8.0, 0.5));
    private final NumberSetting fallHeight = this.register(new NumberSetting("Fall Height", "Danger fall height.", 15.0, 5.0, 50.0, 1.0));
    private final NumberSetting maceDistance = this.register(new NumberSetting("Mace Distance", "Horizontal radius around you to watch for mace players.", 6.0, 2.0, 12.0, 0.5));
    private final BooleanSetting maceOnlyAir = this.register(new BooleanSetting("Mace Only Air", "React only when the mace player is airborne (diving). Off = any nearby mace.", true));
    private final BooleanSetting maceIgnoreFriends = this.register(new BooleanSetting("Mace Ignore Friends", "Do not treat friends holding a mace as a threat.", true));
    private int savedSlot = -1;
    private int totemSlot = -1;
    private int previousOffhandSourceSlot = -1;
    private float fallStartY;
    private boolean wasFalling;
    private boolean keysOverridden;
    private boolean wasForwardPressed;
    private boolean wasBackPressed;
    private boolean wasLeftPressed;
    private boolean wasRightPressed;
    private boolean wasJumpPressed;
    private boolean wasSprintPressed;
    private ItemStack previousOffhandStack = ItemStack.EMPTY;
    private boolean needsReturn;
    private long actionStartTime;
    private long lastEquipAttemptMs;
    private Phase phase = Phase.READY;

    public AutoTotem() {
        super("Auto Totem", "Automatically equips totems.", ModuleCategory.COMBAT);
        this.crystalDistance.visibleWhen(() -> this.triggers.isSelected("Crystal"));
        this.crystalHeight.visibleWhen(() -> this.triggers.isSelected("Crystal"));
        this.fallHeight.visibleWhen(() -> this.triggers.isSelected("Fall"));
        this.elytraHealth.visibleWhen(() -> this.triggers.isSelected("Elytra"));
        this.maceDistance.visibleWhen(() -> this.triggers.isSelected("Mace"));
        this.maceOnlyAir.visibleWhen(() -> this.triggers.isSelected("Mace"));
        this.maceIgnoreFriends.visibleWhen(() -> this.triggers.isSelected("Mace"));
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null || client.world == null) {
            this.resetState();
            this.clearReturnState();
            return;
        }
        this.updateFallTracking(client);
        if (this.phase != Phase.READY) {
            this.execute(client);
            return;
        }
        boolean shouldEquip = this.shouldEquipTotem(client);
        if (shouldEquip) {
            long now = System.currentTimeMillis();
            if (now - this.lastEquipAttemptMs >= 250L) {
                this.tryEquipTotem(client);
            }
            return;
        }
        if (this.needsReturn && ((Boolean)this.returnItem.getValue()).booleanValue() && !this.previousOffhandStack.isEmpty()) {
            if (this.isTotemInOffhand(client)) {
                this.startLegitReturn(client);
            } else {
                this.clearReturnState();
            }
        }
    }

    @Override
    protected void onDisable() {
        this.resetState();
        this.clearReturnState();
    }

    private void tryEquipTotem(MinecraftClient client) {
        if (this.phase != Phase.READY || client.currentScreen != null || this.isPreferredTotemAlreadyInOffhand(client)) {
            return;
        }
        this.lastEquipAttemptMs = System.currentTimeMillis();
        Slot slot = this.findPreferredTotemSlot(client);
        if (slot == null) {
            return;
        }
        int slotId = this.getMenuSlotId(client, slot);
        if (slotId == -1) {
            return;
        }
        this.savedSlot = client.player.getInventory().getSelectedSlot();
        this.totemSlot = slotId;
        this.previousOffhandStack = client.player.getOffHandStack().copy();
        this.previousOffhandSourceSlot = slotId;
        this.needsReturn = !this.previousOffhandStack.isEmpty();
        this.startLegitEquip(client);
    }

    private void startLegitEquip(MinecraftClient client) {
        this.captureKeyStates(client);
        this.phase = Phase.SLOWING_DOWN;
        this.actionStartTime = System.currentTimeMillis();
        this.keysOverridden = false;
    }

    private void startLegitReturn(MinecraftClient client) {
        this.captureKeyStates(client);
        this.phase = Phase.RETURN_SLOWING_DOWN;
        this.actionStartTime = System.currentTimeMillis();
        this.keysOverridden = false;
    }

    private void execute(MinecraftClient client) {
        if (client.player == null || client.interactionManager == null || client.currentScreen != null) {
            this.resetState();
            return;
        }
        long elapsed = System.currentTimeMillis() - this.actionStartTime;
        switch (this.phase.ordinal()) {
            case 1: {
                this.stopPlayerInput(client);
                if (elapsed <= 1L) break;
                this.phase = Phase.SWAP_TOTEM;
                this.actionStartTime = System.currentTimeMillis();
                break;
            }
            case 2: {
                this.stopPlayerInput(client);
                if (elapsed <= 25L) {
                    return;
                }
                if (this.totemSlot == -1 || !this.clickOffhandSwap(client, this.totemSlot)) {
                    this.resetState();
                    return;
                }
                this.phase = Phase.AWAIT_SWITCH;
                this.actionStartTime = System.currentTimeMillis();
                break;
            }
            case 3: {
                this.stopPlayerInput(client);
                if (!this.isTotemInOffhand(client) && elapsed <= 50L) break;
                this.phase = Phase.RESTORE_SLOT;
                this.actionStartTime = System.currentTimeMillis();
                break;
            }
            case 4: {
                this.stopPlayerInput(client);
                if (elapsed <= 25L) {
                    return;
                }
                if (this.savedSlot >= 0 && this.savedSlot <= 8) {
                    InventoryTask.switchTo(this.savedSlot);
                }
                this.phase = Phase.SPEEDING_UP;
                this.actionStartTime = System.currentTimeMillis();
                break;
            }
            case 5: {
                this.stopPlayerInput(client);
                if (elapsed <= 1L) break;
                this.phase = Phase.RETURN_ITEM;
                this.actionStartTime = System.currentTimeMillis();
                break;
            }
            case 6: {
                this.stopPlayerInput(client);
                if (elapsed <= 25L) {
                    return;
                }
                if (this.attemptReturnPreviousItem(client)) {
                    this.clearReturnState();
                    this.phase = Phase.SPEEDING_UP;
                    this.actionStartTime = System.currentTimeMillis();
                    break;
                }
                this.resetState();
                this.clearReturnState();
                break;
            }
            case 7: {
                if (elapsed < 25L) break;
                this.restoreKeyStates(client);
                this.resetState();
                break;
            }
        }
    }

    private void updateFallTracking(MinecraftClient client) {
        boolean falling;
        boolean bl = falling = client.player.getVelocity().y < -0.1 && !client.player.isOnGround() && !client.player.isClimbing() && !client.player.isTouchingWater();
        if (falling && !this.wasFalling) {
            this.fallStartY = (float)client.player.getY();
        }
        if (client.player.isOnGround() || client.player.isTouchingWater() || client.player.isClimbing()) {
            this.fallStartY = (float)client.player.getY();
        }
        this.wasFalling = falling;
    }

    private boolean shouldEquipTotem(MinecraftClient client) {
        if (client.player.getHealth() <= this.healthThreshold.getFloat()) {
            return true;
        }
        if (this.triggers.isSelected("Elytra") && client.player.isGliding() && client.player.getHealth() <= this.elytraHealth.getFloat()) {
            return true;
        }
        if (this.triggers.isSelected("Fall") && this.fallStartY - (float)client.player.getY() >= this.fallHeight.getFloat() && client.player.getVelocity().y < -0.1) {
            return true;
        }
        if (this.triggers.isSelected("Mace") && this.checkMaceDanger(client)) {
            return true;
        }
        return this.triggers.isSelected("Crystal") && this.checkCrystalDanger(client);
    }

    private boolean checkMaceDanger(MinecraftClient client) {
        double maxHorizontal = (Double)this.maceDistance.getValue();
        for (PlayerEntity other : client.world.getPlayers()) {
            double horizontal;
            double dy;
            if (other == client.player || !other.isAlive() || other.isSpectator() || ((Boolean)this.maceIgnoreFriends.getValue()).booleanValue() && FriendUtils.isFriend((Entity)other) || AntiBot.shouldIgnore(other) || !this.isHoldingMace(other) || (dy = other.getY() - client.player.getY()) < -2.0 || (horizontal = Math.hypot(other.getX() - client.player.getX(), other.getZ() - client.player.getZ())) > maxHorizontal || ((Boolean)this.maceOnlyAir.getValue()).booleanValue() && other.isOnGround()) continue;
            return true;
        }
        return false;
    }

    private boolean isHoldingMace(PlayerEntity player) {
        return player.getMainHandStack().getItem() == Items.MACE || player.getOffHandStack().getItem() == Items.MACE;
    }

    private boolean checkCrystalDanger(MinecraftClient client) {
        double maxHorizontal = (Double)this.crystalDistance.getValue();
        double maxVertical = (Double)this.crystalHeight.getValue();
        for (Entity entity : client.world.getEntities()) {
            double horizontal;
            double vertical;
            if (!(entity instanceof EndCrystalEntity) || (vertical = Math.abs(entity.getY() - client.player.getY())) > maxVertical || !((horizontal = Math.hypot(entity.getX() - client.player.getX(), entity.getZ() - client.player.getZ())) <= maxHorizontal)) continue;
            return true;
        }
        return false;
    }

    private Slot findPreferredTotemSlot(MinecraftClient client) {
        Slot plain = this.findSlot(client, this::isPlainTotem);
        if (plain != null) {
            return plain;
        }
        Slot nonSphere = this.findSlot(client, this::isTotemButNotSphere);
        if (nonSphere != null) {
            return nonSphere;
        }
        return this.findSlot(client, stack -> stack.getItem() == Items.TOTEM_OF_UNDYING);
    }

    private Slot findSlot(MinecraftClient client, Predicate<ItemStack> predicate) {
        for (int i = 0; i < client.player.playerScreenHandler.slots.size(); ++i) {
            ItemStack stack;
            Slot slot = client.player.playerScreenHandler.getSlot(i);
            if (!this.isValidInventorySlot(client, i, slot) || (stack = slot.getStack()).isEmpty() || !predicate.test(stack)) continue;
            return slot;
        }
        return null;
    }

    private boolean isValidInventorySlot(MinecraftClient client, int slotId, Slot slot) {
        return slot != null && slot.inventory == client.player.getInventory() && slotId != 45 && slotId != 46;
    }

    private boolean isPlainTotem(ItemStack stack) {
        return this.isTotemButNotSphere(stack) && !stack.hasEnchantments();
    }

    private boolean isTotemButNotSphere(ItemStack stack) {
        return stack.getItem() == Items.TOTEM_OF_UNDYING && !this.isSphereTotem(stack);
    }

    private boolean isSphereTotem(ItemStack stack) {
        if (stack.getItem() != Items.TOTEM_OF_UNDYING) {
            return false;
        }
        String name = stack.getName().getString().toLowerCase(Locale.ROOT);
        return name.contains("sphere");
    }

    private boolean isTotemInOffhand(MinecraftClient client) {
        return client.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING;
    }

    private boolean isPreferredTotemAlreadyInOffhand(MinecraftClient client) {
        if (!this.isTotemInOffhand(client)) {
            return false;
        }
        ItemStack offhand = client.player.getOffHandStack();
        return this.isPlainTotem(offhand) || this.findSlot(client, this::isPlainTotem) == null;
    }

    private boolean attemptReturnPreviousItem(MinecraftClient client) {
        Slot restoreSlot;
        if (!((Boolean)this.returnItem.getValue()).booleanValue() || this.previousOffhandStack.isEmpty() || !this.isTotemInOffhand(client)) {
            return false;
        }
        if (this.isValidMenuSlot(client, this.previousOffhandSourceSlot) && this.stackMatchesForReturn((restoreSlot = client.player.playerScreenHandler.getSlot(this.previousOffhandSourceSlot)).getStack())) {
            return this.clickOffhandSwap(client, this.previousOffhandSourceSlot);
        }
        Slot exactSlot = this.findSlot(client, this::stackMatchesForReturn);
        if (exactSlot != null) {
            return this.clickOffhandSwap(client, this.getMenuSlotId(client, exactSlot));
        }
        Slot sameItemSlot = this.findSlot(client, stack -> !stack.isEmpty() && stack.getItem() == this.previousOffhandStack.getItem());
        return sameItemSlot != null && this.clickOffhandSwap(client, this.getMenuSlotId(client, sameItemSlot));
    }

    private boolean stackMatchesForReturn(ItemStack stack) {
        if (stack == null || stack.isEmpty() || this.previousOffhandStack.isEmpty()) {
            return false;
        }
        return stack.getItem() == this.previousOffhandStack.getItem() && stack.hasEnchantments() == this.previousOffhandStack.hasEnchantments() && stack.getName().getString().equals(this.previousOffhandStack.getName().getString());
    }

    private boolean clickOffhandSwap(MinecraftClient client, int slotId) {
        if (!this.isValidMenuSlot(client, slotId)) {
            return false;
        }
        client.interactionManager.clickSlot(client.player.playerScreenHandler.syncId, slotId, 40, SlotActionType.SWAP, (PlayerEntity)client.player);
        return true;
    }

    private boolean isValidMenuSlot(MinecraftClient client, int slotId) {
        return slotId >= 0 && slotId < client.player.playerScreenHandler.slots.size();
    }

    private int getMenuSlotId(MinecraftClient client, Slot slot) {
        if (slot == null) {
            return -1;
        }
        for (int i = 0; i < client.player.playerScreenHandler.slots.size(); ++i) {
            if (client.player.playerScreenHandler.getSlot(i) != slot) continue;
            return i;
        }
        return -1;
    }

    private void captureKeyStates(MinecraftClient client) {
        this.wasForwardPressed = this.isCurrentlyPressed(client, client.options.forwardKey);
        this.wasBackPressed = this.isCurrentlyPressed(client, client.options.backKey);
        this.wasLeftPressed = this.isCurrentlyPressed(client, client.options.leftKey);
        this.wasRightPressed = this.isCurrentlyPressed(client, client.options.rightKey);
        this.wasJumpPressed = this.isCurrentlyPressed(client, client.options.jumpKey);
        this.wasSprintPressed = this.isCurrentlyPressed(client, client.options.sprintKey);
    }

    private void stopPlayerInput(MinecraftClient client) {
        client.player.setSprinting(false);
        if (client.options == null) {
            return;
        }
        client.options.forwardKey.setPressed(false);
        client.options.backKey.setPressed(false);
        client.options.leftKey.setPressed(false);
        client.options.rightKey.setPressed(false);
        client.options.jumpKey.setPressed(false);
        client.options.sprintKey.setPressed(false);
        this.keysOverridden = true;
    }

    private void restoreKeyStates(MinecraftClient client) {
        if (!this.keysOverridden || client.options == null) {
            return;
        }
        client.options.forwardKey.setPressed(this.wasForwardPressed && this.isCurrentlyPressed(client, client.options.forwardKey));
        client.options.backKey.setPressed(this.wasBackPressed && this.isCurrentlyPressed(client, client.options.backKey));
        client.options.leftKey.setPressed(this.wasLeftPressed && this.isCurrentlyPressed(client, client.options.leftKey));
        client.options.rightKey.setPressed(this.wasRightPressed && this.isCurrentlyPressed(client, client.options.rightKey));
        client.options.jumpKey.setPressed(this.wasJumpPressed && this.isCurrentlyPressed(client, client.options.jumpKey));
        client.options.sprintKey.setPressed(this.wasSprintPressed && this.isCurrentlyPressed(client, client.options.sprintKey));
        this.keysOverridden = false;
    }

    private boolean isCurrentlyPressed(MinecraftClient client, KeyBinding key) {
        if (client.getWindow() == null || key == null) {
            return false;
        }
        return InputUtil.isKeyPressed((Window)client.getWindow(), (int)InputUtil.fromTranslationKey((String)key.getBoundKeyTranslationKey()).getCode());
    }

    private void clearReturnState() {
        this.previousOffhandStack = ItemStack.EMPTY;
        this.previousOffhandSourceSlot = -1;
        this.needsReturn = false;
    }

    private void resetState() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            this.restoreKeyStates(client);
        }
        this.savedSlot = -1;
        this.totemSlot = -1;
        this.actionStartTime = 0L;
        this.phase = Phase.READY;
        this.keysOverridden = false;
    }

    private static enum Phase {
        READY,
        SLOWING_DOWN,
        SWAP_TOTEM,
        AWAIT_SWITCH,
        RESTORE_SLOT,
        RETURN_SLOWING_DOWN,
        RETURN_ITEM,
        SPEEDING_UP;

    }
}

