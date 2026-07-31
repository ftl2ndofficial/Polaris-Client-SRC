package polaris.api.module.impl.player;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.ClickSlotEvent;
import polaris.api.events.impl.HandledScreenEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.aura.util.StopWatch;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;

public final class ItemScroller
extends Module {
    private final StopWatch stopWatch = new StopWatch();
    private final NumberSetting scrollDelay = this.register(new NumberSetting("Scroll Delay", "Delay between item scroll clicks.", 50.0, 0.0, 200.0, 1.0));

    public ItemScroller() {
        super("ItemScroller", "Item Scroller", ModuleCategory.PLAYER);
    }

    @SubscribeEvent
    private void onHandledScreen(HandledScreenEvent event) {
        int slotId;
        SlotActionType actionType;
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.interactionManager == null) {
            return;
        }
        Slot hoverSlot = event.getSlotHover();
        Object object = PlayerInteractionHelper.isKey(client.options.dropKey) ? SlotActionType.THROW : (actionType = PlayerInteractionHelper.isKey(client.options.attackKey) ? SlotActionType.QUICK_MOVE : null);
        if (PlayerInteractionHelper.isKey(client.options.sneakKey) && !PlayerInteractionHelper.isKey(client.options.sprintKey) && hoverSlot != null && hoverSlot.hasStack() && actionType != null && this.stopWatch.every((Double)this.scrollDelay.getValue()) && (slotId = InventoryTask.getMenuSlotId(hoverSlot)) != -1) {
            client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, slotId, actionType == SlotActionType.THROW ? 1 : 0, actionType, (PlayerEntity)client.player);
        }
    }

    @SubscribeEvent
    private void onClickSlot(ClickSlotEvent event) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.interactionManager == null) {
            return;
        }
        int slotId = event.getSlotId();
        if (slotId < 0 || slotId >= client.player.currentScreenHandler.slots.size()) {
            return;
        }
        Slot slot = client.player.currentScreenHandler.getSlot(slotId);
        if (!slot.hasStack()) {
            return;
        }
        Item item = slot.getStack().getItem();
        if (item != null && PlayerInteractionHelper.isKey(client.options.sneakKey) && PlayerInteractionHelper.isKey(client.options.sprintKey) && this.stopWatch.every(50.0)) {
            InventoryTask.slots().filter(scrolledSlot -> scrolledSlot.hasStack() && scrolledSlot.getStack().getItem().equals(item) && scrolledSlot.inventory.equals((Object)slot.inventory)).forEach(scrolledSlot -> {
                int scrolledSlotId = InventoryTask.getMenuSlotId(scrolledSlot);
                if (scrolledSlotId != -1) {
                    client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, scrolledSlotId, 1, event.getActionType(), (PlayerEntity)client.player);
                }
            });
        }
    }
}

