package polaris.api.module.impl.movement;

import net.minecraft.util.Hand;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.UsingItemEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;
import polaris.utils.inventory.script.Script;

public final class NoSlow
extends Module {
    private final ModeSetting itemMode = this.register(new ModeSetting("Item Mode", "Item slowdown bypass mode.", "ReallyWorld", "Old Grim", "ReallyWorld", "FunTime", "SpookyTime", "FunTimeCrossBow"));
    private final Script script = new Script();
    private int ticks;
    private int cycleCounter;
    private boolean forcedSprintDuringEat;
    private boolean sprintWasPressedBeforeEat;

    public NoSlow() {
        super("No Slow", "Prevents item-use movement slowdown.", ModuleCategory.MOVEMENT);
    }

    @Override
    protected void onDisable() {
        this.resetEatSprintBoostIfNeeded();
        this.ticks = 0;
        this.cycleCounter = 0;
        this.script.cleanup();
    }

    @SubscribeEvent
    private void onUpdate(TickEvent event) {
        MinecraftClient client = event.getClient();
        if (client.player == null) {
            return;
        }
        if (this.itemMode.is("ReallyWorld") || this.itemMode.is("SpookyTime")) {
            if (!client.player.isUsingRiptide()) {
                if (client.player.isUsingItem()) {
                    ++this.ticks;
                } else {
                    this.ticks = 0;
                    this.cycleCounter = 0;
                }
            }
            this.updateEatSprintBoost(client);
        } else {
            this.ticks = client.player.getActiveHand() == Hand.MAIN_HAND || client.player.getActiveHand() == Hand.OFF_HAND ? ++this.ticks : 0;
            this.resetEatSprintBoostIfNeeded();
        }
    }

    @SubscribeEvent
    private void onUsingItem(UsingItemEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        if (event.getType() == 1) {
            while (!this.script.isFinished()) {
                this.script.update();
            }
            return;
        }
        Hand first = client.player.getActiveHand();
        Hand second = first == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        this.handleItemUse(client, event, first, second);
    }

    private void handleItemUse(MinecraftClient client, UsingItemEvent event, Hand first, Hand second) {
        boolean offHandCrossbow;
        boolean mainHandCrossbow;
        if (this.itemMode.is("Old Grim")) {
            if (client.player.getOffHandStack().getUseAction() == UseAction.NONE || client.player.getMainHandStack().getUseAction() == UseAction.NONE) {
                PlayerInteractionHelper.interactItem(first);
                PlayerInteractionHelper.interactItem(second);
                event.setCancelled(true);
            }
            return;
        }
        if (this.itemMode.is("ReallyWorld")) {
            int[] nArray;
            if (client.player.isJumping()) {
                int[] nArray2 = new int[3];
                nArray2[0] = 5;
                nArray2[1] = 5;
                nArray = nArray2;
                nArray2[2] = 4;
            } else {
                int[] nArray3 = new int[3];
                nArray3[0] = 5;
                nArray3[1] = 5;
                nArray = nArray3;
                nArray3[2] = 4;
            }
            int[] thresholds = nArray;
            int threshold = thresholds[this.cycleCounter % thresholds.length];
            if (this.ticks >= threshold) {
                event.setCancelled(true);
                this.ticks = 0;
                ++this.cycleCounter;
            }
            return;
        }
        if (this.itemMode.is("SpookyTime")) {
            int[] thresholds = new int[]{2, 2, 3};
            int threshold = thresholds[this.cycleCounter % 2];
            if (this.ticks >= threshold) {
                event.setCancelled(true);
                this.ticks = 0;
                ++this.cycleCounter;
            }
            return;
        }
        if (this.itemMode.is("FunTimeCrossBow")) {
            mainHandCrossbow = client.player.getMainHandStack().getItem() instanceof CrossbowItem;
            offHandCrossbow = client.player.getOffHandStack().getItem() instanceof CrossbowItem;
            if (mainHandCrossbow || offHandCrossbow) {
                int[] thresholds = new int[]{1, 1, 1};
                int threshold = thresholds[this.cycleCounter % 1];
                if (this.ticks >= threshold) {
                    event.setCancelled(true);
                    this.ticks = 0;
                    ++this.cycleCounter;
                }
                return;
            }
        }
        if (this.itemMode.is("FunTime") && this.ticks > 0 && client.player.getItemUseTime() > 1) {
            mainHandCrossbow = client.player.getMainHandStack().getItem() instanceof CrossbowItem;
            offHandCrossbow = client.player.getOffHandStack().getItem() instanceof CrossbowItem;
            if (mainHandCrossbow || offHandCrossbow) {
                event.setCancelled(true);
                this.ticks = 0;
            } else if (client.player.isOnGround() && this.isOnSnowOrCarpet(client)) {
                client.player.networkHandler.sendPacket((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK, client.player.getBlockPos().up(), Direction.DOWN));
                event.setCancelled(true);
                this.ticks = 0;
            }
        }
    }

    private boolean isOnSnowOrCarpet(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return false;
        }
        BlockPos playerPos = client.player.getBlockPos();
        Block block = client.world.getBlockState(playerPos).getBlock();
        return block == Blocks.SNOW || block == Blocks.WHITE_CARPET || block == Blocks.ORANGE_CARPET || block == Blocks.MAGENTA_CARPET || block == Blocks.LIGHT_BLUE_CARPET || block == Blocks.YELLOW_CARPET || block == Blocks.LIME_CARPET || block == Blocks.PINK_CARPET || block == Blocks.GRAY_CARPET || block == Blocks.LIGHT_GRAY_CARPET || block == Blocks.CYAN_CARPET || block == Blocks.PURPLE_CARPET || block == Blocks.BLUE_CARPET || block == Blocks.BROWN_CARPET || block == Blocks.GREEN_CARPET || block == Blocks.RED_CARPET || block == Blocks.BLACK_CARPET;
    }

    private void updateEatSprintBoost(MinecraftClient client) {
        boolean eating;
        if (client.player == null || client.options == null) {
            return;
        }
        boolean bl = eating = client.player.isUsingItem() && client.player.getActiveItem().getUseAction() == UseAction.EAT;
        if (eating) {
            if (!this.forcedSprintDuringEat) {
                this.sprintWasPressedBeforeEat = client.options.sprintKey.isPressed();
                this.forcedSprintDuringEat = true;
            }
            client.options.sprintKey.setPressed(true);
            client.player.setSprinting(true);
            return;
        }
        this.resetEatSprintBoostIfNeeded();
    }

    private void resetEatSprintBoostIfNeeded() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!this.forcedSprintDuringEat || client.options == null) {
            return;
        }
        if (!this.sprintWasPressedBeforeEat) {
            client.options.sprintKey.setPressed(false);
        }
        this.forcedSprintDuringEat = false;
        this.sprintWasPressedBeforeEat = false;
    }
}

