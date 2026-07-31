package polaris.api.module.impl.combat;

import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.inventory.lookup.InventoryUtils;

public class AutoCrystal
extends Module {
    private final BooleanSetting autoAddCrystal = this.register(new BooleanSetting("Auto Place", "Automatically places end crystals.", true));
    private final NumberSetting addCooldown = this.register(new NumberSetting("Place Delay", "Delay between crystal placements in ticks.", 0.0, 0.0, 5.0, 1.0));
    private final NumberSetting attackCooldown = this.register(new NumberSetting("Attack Delay", "Delay between crystal attacks in ticks.", 0.0, 0.0, 5.0, 1.0));
    private final NumberSetting attackRange = this.register(new NumberSetting("Attack Range", "Range for 360 crystal attacks.", 6.0, 1.0, 6.0, 0.1));
    private int attackCrystalCooldown;
    private int addCrystalCooldown;
    private int previousCrystalSlot = -1;
    private int restoreSlot = -1;
    private int restoreDelay;
    private int pendingInventorySlot = -1;
    private int pendingHotbarSlot = -1;
    private int restoreInventorySlot = -1;
    private int restoreHotbarSlot = -1;
    private int restoreInventoryDelay;

    public AutoCrystal() {
        super("Auto Crystal", "Places and attacks end crystals.", ModuleCategory.COMBAT);
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        MinecraftClient client = event.getClient();
        if (client.player == null || client.world == null || client.interactionManager == null) {
            this.resetCooldowns();
            return;
        }
        boolean restoring = this.tickRestoreInventory() | this.tickRestoreSlot(client);
        if (!restoring && ((Boolean)this.autoAddCrystal.getValue()).booleanValue()) {
            this.addCrystal(client);
        }
        this.attackCrystal(client);
    }

    @Override
    protected void onEnable() {
        this.resetCooldowns();
    }

    private void addCrystal(MinecraftClient client) {
        HitResult ItemStackParticleEffect = client.crosshairTarget;
        if (!(ItemStackParticleEffect instanceof BlockHitResult)) {
            this.cancelPendingInventorySwap();
            return;
        }
        BlockHitResult obsidianTarget = (BlockHitResult)ItemStackParticleEffect;
        BlockPos targetPos = obsidianTarget.getBlockPos();
        BlockState state = client.world.getBlockState(targetPos);
        if (state.getBlock() != Blocks.OBSIDIAN && state.getBlock() != Blocks.BEDROCK) {
            this.cancelPendingInventorySwap();
            return;
        }
        if ((double)this.addCrystalCooldown < (Double)this.addCooldown.getValue()) {
            ++this.addCrystalCooldown;
            return;
        }
        if (this.hasCrystalOn(client, targetPos)) {
            this.cancelPendingInventorySwap();
            return;
        }
        int crystalSlot = InventoryUtils.findHotbarItem(Items.END_CRYSTAL);
        if (crystalSlot == -1) {
            int inventorySlot = InventoryUtils.findItemInInventory(Items.END_CRYSTAL);
            if (inventorySlot == -1) {
                this.cancelPendingInventorySwap();
                return;
            }
            this.swapCrystalFromInventory(client, inventorySlot);
            return;
        }
        int selectedSlot = client.player.getInventory().getSelectedSlot();
        if (selectedSlot != crystalSlot) {
            this.previousCrystalSlot = selectedSlot;
            InventoryUtils.syncSelectedHotbarSlot(crystalSlot);
            return;
        }
        ActionResult result = client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, obsidianTarget);
        if (result.isAccepted()) {
            client.player.swingHand(Hand.MAIN_HAND);
            this.scheduleRestoreSlot();
            this.scheduleRestoreInventory();
        }
        this.addCrystalCooldown = 0;
    }

    private void attackCrystal(MinecraftClient client) {
        if ((double)this.attackCrystalCooldown < (Double)this.attackCooldown.getValue()) {
            ++this.attackCrystalCooldown;
            return;
        }
        EndCrystalEntity crystal = this.findCrystal360(client);
        if (crystal == null) {
            return;
        }
        client.interactionManager.attackEntity((PlayerEntity)client.player, (Entity)crystal);
        client.player.swingHand(Hand.MAIN_HAND);
        this.attackCrystalCooldown = 0;
    }

    private EndCrystalEntity findCrystal360(MinecraftClient client) {
        double range = (Double)this.attackRange.getValue();
        double rangeSq = range * range;
        EndCrystalEntity bestCrystal = null;
        double bestDistance = Double.MAX_VALUE;
        for (Entity entity2 : client.world.getOtherEntities((Entity)client.player, client.player.getBoundingBox().expand(range), entity -> entity instanceof EndCrystalEntity)) {
            double distanceSq;
            EndCrystalEntity crystal;
            if (!(entity2 instanceof EndCrystalEntity) || !(crystal = (EndCrystalEntity)entity2).isAlive() || (distanceSq = client.player.squaredDistanceTo((Entity)crystal)) > rangeSq || distanceSq >= bestDistance) continue;
            bestDistance = distanceSq;
            bestCrystal = crystal;
        }
        return bestCrystal;
    }

    private boolean hasCrystalOn(MinecraftClient client, BlockPos basePos) {
        BlockPos crystalPos = basePos.up();
        Box searchBox = new Box((double)crystalPos.getX(), (double)crystalPos.getY(), (double)crystalPos.getZ(), (double)crystalPos.getX() + 1.0, (double)crystalPos.getY() + 2.0, (double)crystalPos.getZ() + 1.0).expand(0.1);
        for (Entity entity2 : client.world.getOtherEntities((Entity)client.player, searchBox, entity -> entity instanceof EndCrystalEntity)) {
            if (!entity2.isAlive()) continue;
            return true;
        }
        return false;
    }

    private void resetCooldowns() {
        this.attackCrystalCooldown = 0;
        this.addCrystalCooldown = 0;
        this.previousCrystalSlot = -1;
        this.restoreSlot = -1;
        this.restoreDelay = 0;
        this.pendingInventorySlot = -1;
        this.pendingHotbarSlot = -1;
        this.restoreInventorySlot = -1;
        this.restoreHotbarSlot = -1;
        this.restoreInventoryDelay = 0;
    }

    private void scheduleRestoreSlot() {
        if (this.previousCrystalSlot == -1) {
            return;
        }
        this.restoreSlot = this.previousCrystalSlot;
        this.restoreDelay = 2;
        this.previousCrystalSlot = -1;
    }

    private boolean tickRestoreSlot(MinecraftClient client) {
        if (this.restoreSlot == -1) {
            return false;
        }
        if (this.restoreDelay > 0) {
            --this.restoreDelay;
            return true;
        }
        int slot = this.restoreSlot;
        this.restoreSlot = -1;
        if (client.player.getInventory().getSelectedSlot() != slot) {
            InventoryUtils.syncSelectedHotbarSlot(slot);
        }
        return true;
    }

    private void swapCrystalFromInventory(MinecraftClient client, int inventorySlot) {
        int wrappedSlot;
        if (this.pendingInventorySlot != -1 || this.restoreInventorySlot != -1) {
            return;
        }
        int selectedSlot = client.player.getInventory().getSelectedSlot();
        this.pendingInventorySlot = wrappedSlot = InventoryUtils.wrapSlot(inventorySlot);
        this.pendingHotbarSlot = selectedSlot;
        InventoryUtils.click(wrappedSlot, selectedSlot, SlotActionType.SWAP);
    }

    private void scheduleRestoreInventory() {
        if (this.pendingInventorySlot == -1 || this.pendingHotbarSlot == -1) {
            return;
        }
        this.restoreInventorySlot = this.pendingInventorySlot;
        this.restoreHotbarSlot = this.pendingHotbarSlot;
        this.restoreInventoryDelay = 2;
        this.pendingInventorySlot = -1;
        this.pendingHotbarSlot = -1;
    }

    private void cancelPendingInventorySwap() {
        if (this.pendingInventorySlot == -1 || this.pendingHotbarSlot == -1 || this.restoreInventorySlot != -1) {
            return;
        }
        this.restoreInventorySlot = this.pendingInventorySlot;
        this.restoreHotbarSlot = this.pendingHotbarSlot;
        this.restoreInventoryDelay = 1;
        this.pendingInventorySlot = -1;
        this.pendingHotbarSlot = -1;
    }

    private boolean tickRestoreInventory() {
        if (this.restoreInventorySlot == -1 || this.restoreHotbarSlot == -1) {
            return false;
        }
        if (this.restoreInventoryDelay > 0) {
            --this.restoreInventoryDelay;
            return true;
        }
        int inventorySlot = this.restoreInventorySlot;
        int hotbarSlot = this.restoreHotbarSlot;
        this.restoreInventorySlot = -1;
        this.restoreHotbarSlot = -1;
        InventoryUtils.click(inventorySlot, hotbarSlot, SlotActionType.SWAP);
        return true;
    }
}

