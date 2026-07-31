package polaris.utils.inventory.lookup;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.util.Hand;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.component.DataComponentTypes;
import polaris.mixin.accessor.ClientWorldAccessor;
import polaris.mixin.accessor.MultiPlayerGameModeAccessor;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.lookup.InventoryResult;
import polaris.utils.inventory.lookup.ItemSearcher;

public final class InventoryUtils {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
    private static int savedSlot = -1;
    private static int silentSlot = -1;

    private InventoryUtils() {
    }

    public static int findItemInHotbar(Item item) {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || stack.getItem() != item) continue;
            return i;
        }
        return -1;
    }

    public static int findItemInInventory(Item item) {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 9; i < 36; ++i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || stack.getItem() != item) continue;
            return i;
        }
        return -1;
    }

    public static int findItemAnywhere(Item item) {
        int hotbar = InventoryUtils.findItemInHotbar(item);
        if (hotbar != -1) {
            return hotbar;
        }
        return InventoryUtils.findItemInInventory(item);
    }

    public static InventoryResult find(Item item) {
        return InventoryUtils.find((ItemStack stack) -> stack.getItem() == item);
    }

    public static InventoryResult find(Item ... items) {
        return InventoryUtils.find(Arrays.asList(items));
    }

    public static InventoryResult find(List<Item> items) {
        return InventoryUtils.find((ItemStack stack) -> items.contains(stack.getItem()));
    }

    public static boolean hasElytra() {
        if (InventoryUtils.mc.player == null) {
            return false;
        }
        return InventoryUtils.mc.player.getEquippedStack(EquipmentSlot.CHEST).get(DataComponentTypes.GLIDER) != null;
    }

    public static boolean isElytraEquipped() {
        if (InventoryUtils.mc.player == null) {
            return false;
        }
        return InventoryUtils.mc.player.getEquippedStack(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
    }

    public static boolean isElytraUsable() {
        if (InventoryUtils.mc.player == null) {
            return false;
        }
        ItemStack stack = InventoryUtils.mc.player.getEquippedStack(EquipmentSlot.CHEST);
        if (stack.getItem() != Items.ELYTRA) {
            return false;
        }
        if (stack.getMaxDamage() <= 0) {
            return true;
        }
        return stack.getDamage() < stack.getMaxDamage() - 1;
    }

    public static int findHotbarItem(Item item) {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 9; ++i) {
            if (InventoryUtils.mc.player.getInventory().getStack(i).getItem() != item) continue;
            return i;
        }
        return -1;
    }

    public static int getHotbarSlotId(IntPredicate filter) {
        if (InventoryUtils.mc.player == null || filter == null) {
            return -1;
        }
        for (int i = 0; i < 9; ++i) {
            if (!filter.test(i)) continue;
            return i;
        }
        return -1;
    }

    public static int findElytraSlot() {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 46; ++i) {
            if (InventoryUtils.mc.player.getInventory().getStack(i).getItem() != Items.ELYTRA) continue;
            return i;
        }
        return -1;
    }

    public static int findChestArmorSlot() {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 46; ++i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            EquippableComponent component = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
            if (component == null || component.comp_3174() != EquipmentSlot.CHEST || stack.getItem() == Items.ELYTRA) continue;
            return i;
        }
        return -1;
    }

    public static int findChestArmorSlot(Item targetItem) {
        if (InventoryUtils.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 36; ++i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            EquippableComponent component = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
            if (component == null || component.comp_3174() != EquipmentSlot.CHEST || !(targetItem == null ? stack.getItem() != Items.ELYTRA : stack.getItem() == targetItem)) continue;
            return i;
        }
        return -1;
    }

    public static InventoryResult find(ItemSearcher searcher) {
        if (InventoryUtils.mc.player == null) {
            return InventoryResult.notFound();
        }
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = InventoryUtils.mc.player.getEquippedStack(slot);
            if (!InventoryUtils.isValid(stack) || !searcher.matches(stack)) continue;
            return new InventoryResult(-2, true, stack);
        }
        for (int i = 35; i >= 0; --i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            if (!InventoryUtils.isValid(stack) || !searcher.matches(stack)) continue;
            return InventoryResult.of(i, stack);
        }
        return InventoryResult.notFound();
    }

    public static InventoryResult findHotbar(Item item) {
        return InventoryUtils.findHotbar((ItemStack stack) -> stack.getItem() == item);
    }

    public static InventoryResult findHotbar(ItemSearcher searcher) {
        if (InventoryUtils.mc.player == null) {
            return InventoryResult.notFound();
        }
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = InventoryUtils.mc.player.getInventory().getStack(i);
            if (!InventoryUtils.isValid(stack) || !searcher.matches(stack)) continue;
            return InventoryResult.of(i, stack);
        }
        return InventoryResult.notFound();
    }

    public static Slot findSlot(Item item) {
        return InventoryUtils.findSlot(s -> s.getStack().getItem() == item, null);
    }

    public static Slot findSlot(Predicate<Slot> filter) {
        return InventoryUtils.findSlot(filter, null);
    }

    public static Slot findSlot(Predicate<Slot> filter, Comparator<Slot> comparator) {
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        Stream<Slot> stream = InventoryUtils.mc.player.currentScreenHandler.slots.stream().filter(filter);
        return comparator != null ? (Slot)stream.max(comparator).orElse(null) : (Slot)stream.findFirst().orElse(null);
    }

    public static Slot findSlot(Item item, Predicate<Slot> extraFilter, Comparator<Slot> comparator) {
        Predicate<Slot> combined = s -> s.getStack().getItem() == item && extraFilter.test((Slot)s);
        return InventoryUtils.findSlot(combined, comparator);
    }

    public static Slot findSlotInHotbar(Item item) {
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        for (int i = 36; i <= 44; ++i) {
            Slot slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != item) continue;
            return slot;
        }
        return null;
    }

    public static Slot findSlotInInventory(Item item) {
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        for (int i = 9; i <= 35; ++i) {
            Slot slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != item) continue;
            return slot;
        }
        return null;
    }

    public static Slot findSlotAnywhere(Item item) {
        Slot hotbar = InventoryUtils.findSlotInHotbar(item);
        if (hotbar != null) {
            return hotbar;
        }
        return InventoryUtils.findSlotInInventory(item);
    }

    public static Slot findRegularTotemSlot() {
        Slot slot;
        int i;
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        for (i = 36; i <= 44; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING || slot.getStack().hasEnchantments()) continue;
            return slot;
        }
        for (i = 9; i <= 35; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING || slot.getStack().hasEnchantments()) continue;
            return slot;
        }
        return null;
    }

    public static Slot findEnchantedTotemSlot() {
        Slot slot;
        int i;
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        for (i = 36; i <= 44; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING || !slot.getStack().hasEnchantments()) continue;
            return slot;
        }
        for (i = 9; i <= 35; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING || !slot.getStack().hasEnchantments()) continue;
            return slot;
        }
        return null;
    }

    public static Slot findTotemSlot(boolean preferNonEnchanted) {
        Slot slot;
        int i;
        if (InventoryUtils.mc.player == null) {
            return null;
        }
        Slot regularTotem = null;
        Slot enchantedTotem = null;
        for (i = 36; i <= 44; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING) continue;
            if (!slot.getStack().hasEnchantments()) {
                if (regularTotem != null) continue;
                regularTotem = slot;
                continue;
            }
            if (enchantedTotem != null) continue;
            enchantedTotem = slot;
        }
        for (i = 9; i <= 35; ++i) {
            slot = InventoryUtils.mc.player.playerScreenHandler.getSlot(i);
            if (slot == null || slot.getStack().isEmpty() || slot.getStack().getItem() != Items.TOTEM_OF_UNDYING) continue;
            if (!slot.getStack().hasEnchantments()) {
                if (regularTotem != null) continue;
                regularTotem = slot;
                continue;
            }
            if (enchantedTotem != null) continue;
            enchantedTotem = slot;
        }
        if (preferNonEnchanted) {
            return regularTotem != null ? regularTotem : enchantedTotem;
        }
        return regularTotem != null ? regularTotem : enchantedTotem;
    }

    public static boolean hasEnchantedTotemInOffhand() {
        if (InventoryUtils.mc.player == null) {
            return false;
        }
        ItemStack offhand = InventoryUtils.mc.player.getOffHandStack();
        return offhand.getItem() == Items.TOTEM_OF_UNDYING && offhand.hasEnchantments();
    }

    public static boolean hasRegularTotemInOffhand() {
        if (InventoryUtils.mc.player == null) {
            return false;
        }
        ItemStack offhand = InventoryUtils.mc.player.getOffHandStack();
        return offhand.getItem() == Items.TOTEM_OF_UNDYING && !offhand.hasEnchantments();
    }

    public static void swap(int from, int to) {
        InventoryUtils.click(from, 0, SlotActionType.PICKUP);
        InventoryUtils.click(to, 0, SlotActionType.PICKUP);
        InventoryUtils.click(from, 0, SlotActionType.PICKUP);
    }

    public static void swapHotbar(int slot, int hotbarSlot) {
        if (InventoryUtils.mc.player != null && InventoryUtils.mc.options != null) {
            boolean fromInventory;
            boolean bl = fromInventory = slot < 36 || slot > 44;
            if (fromInventory) {
                InventoryUtils.mc.player.setSprinting(false);
                InventoryUtils.mc.options.sprintKey.setPressed(false);
            }
        }
        InventoryUtils.click(slot, hotbarSlot, SlotActionType.SWAP);
    }

    public static void swapToOffhand(int slot) {
        InventoryUtils.click(slot, 40, SlotActionType.SWAP);
    }

    public static void swapToOffhand(Slot slot) {
        if (slot != null) {
            InventoryUtils.click(InventoryTask.getMenuSlotId(slot), 40, SlotActionType.SWAP);
        }
    }

    public static void swapOffhandWithSlot(int slotId) {
        if (InventoryUtils.mc.player == null || InventoryUtils.mc.interactionManager == null) {
            return;
        }
        int syncId = InventoryUtils.mc.player.currentScreenHandler.syncId;
        InventoryUtils.mc.interactionManager.clickSlot(syncId, slotId, 40, SlotActionType.SWAP, (PlayerEntity)InventoryUtils.mc.player);
    }

    public static void moveToSlot(int from, int to) {
        InventoryUtils.swap(from, to);
    }

    public static void click(int slot, int button, SlotActionType type) {
        if (InventoryUtils.mc.player == null || InventoryUtils.mc.interactionManager == null || slot == -1) {
            return;
        }
        InventoryUtils.mc.interactionManager.clickSlot(InventoryUtils.mc.player.currentScreenHandler.syncId, slot, button, type, (PlayerEntity)InventoryUtils.mc.player);
    }

    public static void selectSlot(int slot) {
        if (InventoryUtils.mc.player == null || slot < 0 || slot > 8) {
            return;
        }
        if (InventoryUtils.mc.player.getInventory().getSelectedSlot() != slot) {
            InventoryUtils.mc.player.getInventory().setSelectedSlot(slot);
        }
    }

    public static boolean syncSelectedHotbarSlot(int slot) {
        if (InventoryUtils.mc.player == null || InventoryUtils.mc.interactionManager == null || slot < 0 || slot > 8) {
            return false;
        }
        if (InventoryUtils.mc.player.getInventory().getSelectedSlot() == slot) {
            return false;
        }
        InventoryUtils.mc.player.getInventory().setSelectedSlot(slot);
        ((MultiPlayerGameModeAccessor)InventoryUtils.mc.interactionManager).cataclysm$ensureHasSentCarriedItem();
        InventoryUtils.resetSilentSlotTracking();
        return true;
    }

    public static void selectSlotSilent(int slot) {
        InventoryUtils.sendHeldItemChange(slot);
    }

    public static boolean sendHeldItemChange(int slot) {
        if (InventoryUtils.mc.player == null || mc.getNetworkHandler() == null || slot < 0 || slot > 8) {
            return false;
        }
        if (silentSlot == -1) {
            silentSlot = InventoryUtils.mc.player.getInventory().getSelectedSlot();
        }
        if (silentSlot == slot) {
            return false;
        }
        mc.getNetworkHandler().sendPacket((Packet)new UpdateSelectedSlotC2SPacket(slot));
        silentSlot = slot;
        return true;
    }

    public static void resetSilentSlotTracking() {
        if (InventoryUtils.mc.player == null) {
            silentSlot = -1;
            return;
        }
        silentSlot = InventoryUtils.mc.player.getInventory().getSelectedSlot();
    }

    public static void saveSlot() {
        if (InventoryUtils.mc.player != null) {
            savedSlot = InventoryUtils.mc.player.getInventory().getSelectedSlot();
        }
    }

    public static void restoreSlot() {
        if (savedSlot != -1) {
            InventoryUtils.selectSlot(savedSlot);
            savedSlot = -1;
        }
    }

    public static void restoreSlotSilent() {
        if (savedSlot != -1) {
            InventoryUtils.selectSlotSilent(savedSlot);
            savedSlot = -1;
        }
    }

    public static void silentUseHotbarItem(int hotbarSlot) {
        if (InventoryUtils.mc.player == null || mc.getNetworkHandler() == null) {
            return;
        }
        int currentSlot = InventoryUtils.mc.player.getInventory().getSelectedSlot();
        if (hotbarSlot != currentSlot) {
            InventoryUtils.sendHeldItemChange(hotbarSlot);
        }
        InventoryUtils.sendUsePacket(Hand.MAIN_HAND);
        if (hotbarSlot != currentSlot) {
            InventoryUtils.sendHeldItemChange(currentSlot);
        }
    }

    public static void silentSwapUseAndReturn(int inventorySlot) {
        if (InventoryUtils.mc.player == null || mc.getNetworkHandler() == null) {
            return;
        }
        int currentHotbarSlot = InventoryUtils.mc.player.getInventory().getSelectedSlot();
        InventoryUtils.click(inventorySlot, currentHotbarSlot, SlotActionType.SWAP);
        InventoryUtils.sendUsePacket(Hand.MAIN_HAND);
        InventoryUtils.click(inventorySlot, currentHotbarSlot, SlotActionType.SWAP);
    }

    public static void silentUseItem(Item item) {
        if (InventoryUtils.mc.player == null) {
            return;
        }
        int hotbarSlot = InventoryUtils.findItemInHotbar(item);
        if (hotbarSlot != -1) {
            InventoryUtils.silentUseHotbarItem(hotbarSlot);
            return;
        }
        int invSlot = InventoryUtils.findItemInInventory(item);
        if (invSlot != -1) {
            int wrappedSlot = InventoryUtils.wrapSlot(invSlot);
            InventoryUtils.silentSwapUseAndReturn(wrappedSlot);
            InventoryUtils.closeScreen();
        }
    }

    public static void sendUsePacket(Hand hand) {
        if (InventoryUtils.mc.player == null) {
            return;
        }
        InventoryUtils.sendUsePacket(hand, InventoryUtils.mc.player.getYaw(), InventoryUtils.mc.player.getPitch());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void sendUsePacket(Hand hand, float yaw, float pitch) {
        if (InventoryUtils.mc.player == null) return;
        if (mc.getNetworkHandler() == null) return;
        if (InventoryUtils.mc.world == null) {
            return;
        }
        int sequence = 0;
        PendingUpdateManager pendingUpdateManager = null;
        try {
            ClientWorldAccessor worldAccessor = (ClientWorldAccessor)InventoryUtils.mc.world;
            pendingUpdateManager = worldAccessor.getPendingUpdateManager().incrementSequence();
            sequence = pendingUpdateManager.getSequence();
            return;
        }
        catch (Exception exception) {
            try {
                mc.getNetworkHandler().sendPacket((Packet)new PlayerInteractItemC2SPacket(hand, sequence, yaw, pitch));
                return;
            }
            finally {
                if (pendingUpdateManager != null) {
                    try {
                        pendingUpdateManager.close();
                    }
                    catch (Exception exception2) {}
                }
            }
        }
        finally {
            block26: {
                try {
                    mc.getNetworkHandler().sendPacket((Packet)new PlayerInteractItemC2SPacket(hand, sequence, yaw, pitch));
                    if (pendingUpdateManager == null) break block26;
                }
                catch (Throwable throwable) {
                    if (pendingUpdateManager == null) throw throwable;
                    try {
                        pendingUpdateManager.close();
                        throw throwable;
                    }
                    catch (Exception exception) {}
                }
                try {
                    pendingUpdateManager.close();
                }
                catch (Exception exception) {}
            }
        }
    }

    public static void use(Hand hand) {
        if (InventoryUtils.mc.player == null || InventoryUtils.mc.interactionManager == null) {
            return;
        }
        InventoryUtils.sendUsePacket(hand);
    }

    public static void closeScreen() {
        if (InventoryUtils.mc.player == null || mc.getNetworkHandler() == null) {
            return;
        }
        mc.getNetworkHandler().sendPacket((Packet)new CloseHandledScreenC2SPacket(InventoryUtils.mc.player.currentScreenHandler.syncId));
    }

    public static boolean isScreenOpen() {
        return InventoryUtils.mc.currentScreen != null && !(InventoryUtils.mc.currentScreen instanceof ChatScreen);
    }

    public static int wrapSlot(int slot) {
        return slot < 9 ? slot + 36 : slot;
    }

    public static int currentSlot() {
        return InventoryUtils.mc.player != null ? InventoryUtils.mc.player.getInventory().getSelectedSlot() : 0;
    }

    public static ItemStack offhandStack() {
        return InventoryUtils.mc.player != null ? InventoryUtils.mc.player.getOffHandStack() : ItemStack.EMPTY;
    }

    public static ItemStack mainhandStack() {
        return InventoryUtils.mc.player != null ? InventoryUtils.mc.player.getMainHandStack() : ItemStack.EMPTY;
    }

    public static boolean hasTotemInOffhand() {
        return InventoryUtils.mc.player != null && InventoryUtils.mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING;
    }

    public static Item getOffhandItem() {
        return InventoryUtils.mc.player != null ? InventoryUtils.mc.player.getOffHandStack().getItem() : Items.AIR;
    }

    private static boolean isValid(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (stack.getMaxDamage() <= 0) {
            return true;
        }
        return stack.getDamage() < stack.getMaxDamage() - 10;
    }
}

