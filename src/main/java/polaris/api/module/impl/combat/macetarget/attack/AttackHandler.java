package polaris.api.module.impl.combat.macetarget.attack;

import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.MinecraftClient;
import polaris.utils.inventory.lookup.InventoryUtils;

public class AttackHandler {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private boolean pendingAttack;
    private boolean shouldDisableAfterAttack;

    public boolean isPendingAttack() {
        return this.pendingAttack;
    }

    public void setPendingAttack(boolean pendingAttack) {
        this.pendingAttack = pendingAttack;
    }

    public boolean isShouldDisableAfterAttack() {
        return this.shouldDisableAfterAttack;
    }

    public void setShouldDisableAfterAttack(boolean shouldDisableAfterAttack) {
        this.shouldDisableAfterAttack = shouldDisableAfterAttack;
    }

    public void performAttack(LivingEntity target) {
        if (AttackHandler.MC.player == null || AttackHandler.MC.interactionManager == null || target == null) {
            return;
        }
        int maceSlot = InventoryUtils.findHotbarItem(Items.MACE);
        int prevSlot = AttackHandler.MC.player.getInventory().getSelectedSlot();
        if (maceSlot != -1 && maceSlot != prevSlot && MC.getNetworkHandler() != null) {
            MC.getNetworkHandler().sendPacket((Packet)new UpdateSelectedSlotC2SPacket(maceSlot));
        }
        AttackHandler.MC.interactionManager.attackEntity((PlayerEntity)AttackHandler.MC.player, (Entity)target);
        AttackHandler.MC.player.swingHand(Hand.MAIN_HAND);
        if (maceSlot != -1 && maceSlot != prevSlot && MC.getNetworkHandler() != null) {
            MC.getNetworkHandler().sendPacket((Packet)new UpdateSelectedSlotC2SPacket(prevSlot));
        }
    }

    public void reset() {
        this.pendingAttack = false;
        this.shouldDisableAfterAttack = false;
    }
}

