package polaris.api.module.impl.player;

import java.util.Comparator;
import net.minecraft.util.Hand;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.BlockBreakingEvent;
import polaris.api.events.impl.HotBarScrollEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.script.Script;
import polaris.utils.inventory.script.ScriptAction;

public final class AutoTool
extends Module {
    private final StopWatch swap = new StopWatch();
    private final StopWatch breaking = new StopWatch();
    private final Script swapBackScript = new Script();
    private BlockPos lastBreakPos;
    private int previousSelectedSlot = -1;

    public AutoTool() {
        super("Auto Tool", "Automatically selects the best tool for blocks.", ModuleCategory.PLAYER);
    }

    @Override
    protected void onEnable() {
        this.resetState();
    }

    @Override
    protected void onDisable() {
        this.resetState();
    }

    private void resetState() {
        this.lastBreakPos = null;
        this.previousSelectedSlot = -1;
        this.swap.reset();
        this.breaking.reset();
        this.swapBackScript.cleanup();
    }

    @SubscribeEvent
    private void onHotBarScroll(HotBarScrollEvent event) {
        if (!this.swapBackScript.isFinished()) {
            event.setCancelled(true);
        }
    }

    @SubscribeEvent
    private void onBlockBreaking(BlockBreakingEvent event) {
        final MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            return;
        }
        this.breaking.reset();
        this.lastBreakPos = event.blockPos();
        if (client.player.isCreative() || !this.swapBackScript.isFinished() || !this.swap.finished(350.0)) {
            return;
        }
        final Slot bestSlot = this.findBestTool(this.lastBreakPos);
        Slot mainHandSlot = InventoryTask.mainHandSlot();
        if (bestSlot == null || this.sameSlot(bestSlot, mainHandSlot)) {
            return;
        }
        int hotbarSlot = this.getHotbarSlotFromSlot(bestSlot);
        if (hotbarSlot != -1) {
            if (this.previousSelectedSlot == -1) {
                this.previousSelectedSlot = client.player.getInventory().getSelectedSlot();
            }
            InventoryTask.switchTo(hotbarSlot);
            this.swapBackScript.cleanup().addTickStep(0, new ScriptActionAdapter(){

                @Override
                public void perform() {
                    if (AutoTool.this.previousSelectedSlot != -1 && client.player != null) {
                        InventoryTask.switchTo(AutoTool.this.previousSelectedSlot);
                        AutoTool.this.previousSelectedSlot = -1;
                    }
                }
            });
        } else {
            InventoryTask.swapHand(bestSlot, Hand.MAIN_HAND, true, true);
            this.swapBackScript.cleanup().addTickStep(0, new ScriptActionAdapter(this){

                @Override
                public void perform() {
                    InventoryTask.swapHand(bestSlot, Hand.MAIN_HAND, true, true);
                }
            });
        }
        this.swap.reset();
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        Slot mainHandSlot;
        Slot bestSlot;
        MinecraftClient client = event.getClient();
        if (client.player == null || client.world == null) {
            return;
        }
        if (!this.swapBackScript.isFinished() && this.swap.finished(350.0) && (!this.sameSlot(bestSlot = this.findBestTool(this.lastBreakPos), mainHandSlot = InventoryTask.mainHandSlot()) || this.breaking.finished(100.0))) {
            if (this.previousSelectedSlot != -1) {
                InventoryTask.switchTo(this.previousSelectedSlot);
                this.previousSelectedSlot = -1;
            }
            this.swapBackScript.update();
            this.swap.reset();
        }
    }

    private Slot findBestTool(BlockPos blockPos) {
        MinecraftClient client = MinecraftClient.getInstance();
        Slot mainHandSlot = InventoryTask.mainHandSlot();
        if (client.player == null || client.world == null || blockPos == null) {
            return mainHandSlot;
        }
        BlockState state = client.world.getBlockState(blockPos);
        if (state.isAir()) {
            return mainHandSlot;
        }
        Slot bestHotbarTool = null;
        double bestHotbarSpeed = 0.0;
        for (int i = 0; i < 9; ++i) {
            double speed;
            Slot hotbarSlot = client.player.playerScreenHandler.getSlot(36 + i);
            if (hotbarSlot == null || hotbarSlot.getStack().isEmpty() || (speed = (double)hotbarSlot.getStack().getMiningSpeedMultiplier(state)) == 1.0 || !(speed > bestHotbarSpeed)) continue;
            bestHotbarSpeed = speed;
            bestHotbarTool = hotbarSlot;
        }
        if (bestHotbarTool != null && bestHotbarSpeed > 1.0) {
            return bestHotbarTool;
        }
        return client.player.playerScreenHandler.slots.stream().filter(slot -> !slot.getStack().isEmpty()).filter(slot -> slot.getStack().getMiningSpeedMultiplier(state) != 1.0f).max(Comparator.comparingDouble(slot -> slot.getStack().getMiningSpeedMultiplier(state))).orElse(mainHandSlot);
    }

    private int getHotbarSlotFromSlot(Slot slot) {
        if (slot == null) {
            return -1;
        }
        int slotId = InventoryTask.getMenuSlotId(slot);
        return slotId >= 36 && slotId <= 44 ? slotId - 36 : -1;
    }

    private boolean sameSlot(Slot first, Slot second) {
        if (first == null || second == null) {
            return first == second;
        }
        return InventoryTask.getMenuSlotId(first) == InventoryTask.getMenuSlotId(second);
    }

    private static abstract class ScriptActionAdapter
    implements ScriptAction {
        private ScriptActionAdapter() {
        }
    }
}

