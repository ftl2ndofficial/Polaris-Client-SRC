package polaris.utils.inventory;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.text.Text;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.DataComponentTypes;
import polaris.IMinecraft;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.movement.InventoryMove;
import polaris.utils.chat.ChatMessage;
import polaris.utils.inventory.InventoryFlowManager;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;
import polaris.utils.inventory.lookup.InventoryUtils;
import polaris.utils.inventory.script.Script;

public final class InventoryTask
implements IMinecraft {
    private static final Script SWAP_AND_USE_SCRIPT = new Script();
    private static final Script HOTBAR_USE_SCRIPT = new Script();

    private InventoryTask() {
    }

    public static void moveItem(Slot from, int to) {
        if (from != null) {
            InventoryTask.moveItem(InventoryTask.getMenuSlotId(from), to, false, false);
        }
    }

    public static void moveItem(Slot from, int to, boolean task) {
        if (from != null) {
            InventoryTask.moveItem(InventoryTask.getMenuSlotId(from), to, task, false);
        }
    }

    public static void moveItem(Slot from, int to, boolean task, boolean updateInventory) {
        if (from != null) {
            InventoryTask.moveItem(InventoryTask.getMenuSlotId(from), to, task, updateInventory);
        }
    }

    public static void moveItem(int from, int to, boolean task, boolean updateInventory) {
        if (from == to || from == -1) {
            return;
        }
        int count = Math.toIntExact(InventoryTask.slots().count()) - 10;
        if (from >= count && count == 36) {
            Runnable action = () -> InventoryTask.clickSlot(to, from - count, SlotActionType.SWAP, false);
            if (task) {
                InventoryFlowManager.addTask(action);
            } else {
                action.run();
            }
            return;
        }
        if (task) {
            InventoryFlowManager.addTask(() -> InventoryTask.moveItem(from, to, updateInventory));
        } else {
            InventoryTask.moveItem(from, to, updateInventory);
        }
    }

    public static void moveItem(int from, int to, boolean updateInventory) {
        InventoryTask.clickSlot(from, 0, SlotActionType.SWAP, false);
        InventoryTask.clickSlot(to, 0, SlotActionType.SWAP, false);
        InventoryTask.clickSlot(from, 0, SlotActionType.SWAP, false);
        if (updateInventory) {
            InventoryTask.updateSlots();
        }
    }

    public static void swapHand(Slot slot, Hand hand, boolean task) {
        InventoryTask.swapHand(slot, hand, task, false);
    }

    public static void swapHand(Slot slot, Hand hand, boolean task, boolean updateInventory) {
        int slotId = InventoryTask.getMenuSlotId(slot);
        if (slot == null || slotId == -1 || InventoryTask.mc.player == null) {
            return;
        }
        int button = hand == Hand.MAIN_HAND ? InventoryTask.mc.player.getInventory().getSelectedSlot() : 40;
        Runnable action = () -> InventoryTask.swap(slotId, button, updateInventory);
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static void swap(int slotId, int button, boolean updateInventory) {
        InventoryTask.clickSlot(slotId, button, SlotActionType.SWAP, false);
        if (updateInventory && "FunTime".equals(InventoryTask.getSelectedMode())) {
            InventoryTask.updateSlots();
        }
    }

    public static void swapAndUse(Slot slot, String text, boolean task) {
        if (slot == null) {
            ChatMessage.brandmessage(text + " - \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        Runnable action = () -> InventoryTask.swapAndUse(slot);
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static void swapAndUse(Item item, boolean task) {
        InventoryTask.swapAndUse(item, task, null);
    }

    public static void swapAndUse(Item item, boolean task, Angle angle) {
        Slot slot = InventoryTask.getSlot(item);
        if (slot == null) {
            ChatMessage.brandmessage(item.getName(item.getDefaultStack()).getString() + " - \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        Runnable action = () -> InventoryTask.swapAndUse(slot, angle);
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static void updateSwapAndUseScript() {
        SWAP_AND_USE_SCRIPT.update();
        HOTBAR_USE_SCRIPT.update();
    }

    public static boolean isSwapAndUseIdle() {
        return SWAP_AND_USE_SCRIPT.isFinished() && HOTBAR_USE_SCRIPT.isFinished();
    }

    public static void swapAndUse(Slot slot) {
        InventoryTask.swapAndUse(slot, null);
    }

    public static void swapAndUse(Slot slot, Angle angle) {
        int delay1;
        SWAP_AND_USE_SCRIPT.cleanup().addTickStep(0, () -> InventoryTask.swapHand(slot, Hand.MAIN_HAND, false)).addTickStep(delay1, () -> PlayerInteractionHelper.interactItem(Hand.MAIN_HAND, angle)).addTickStep(switch (InventoryTask.getSelectedMode()) {
            case "HolyWorld" -> {
                delay1 = 2;
                yield 1;
            }
            case "FunTime" -> {
                delay1 = 0;
                yield 1;
            }
            default -> {
                delay1 = 0;
                yield 0;
            }
        }, () -> InventoryTask.swapHand(slot, Hand.MAIN_HAND, false, true));
    }

    public static void useHotbarItem(int hotbarSlot, int previousSlot, boolean instant) {
        if (InventoryTask.mc.player == null) {
            return;
        }
        int useDelay = switch (InventoryTask.getSelectedMode()) {
            case "HolyWorld" -> {
                if (instant) {
                    yield 1;
                }
                yield 3;
            }
            case "FunTime", "SpookyTime", "CopyTime" -> {
                if (instant) {
                    yield 1;
                }
                yield 2;
            }
            default -> instant ? 0 : 1;
        };
        int restoreDelay = instant ? 1 : 2;
        InventoryTask.useHotbarItem(hotbarSlot, previousSlot, useDelay, restoreDelay);
    }

    public static void useHotbarItem(int hotbarSlot, int previousSlot, int useDelay, int restoreDelay) {
        if (InventoryTask.mc.player == null || InventoryTask.mc.interactionManager == null || hotbarSlot < 0 || hotbarSlot > 8) {
            return;
        }
        int safeUseDelay = Math.max(0, useDelay);
        int safeRestoreDelay = Math.max(1, restoreDelay);
        HOTBAR_USE_SCRIPT.cleanup().addTickStep(0, () -> InventoryTask.switchTo(hotbarSlot)).addTickStep(safeUseDelay, () -> {
            if (InventoryTask.mc.player == null) {
                return;
            }
            PlayerInteractionHelper.interactItem(Hand.MAIN_HAND);
            InventoryTask.mc.player.swingHand(Hand.MAIN_HAND);
        }).addTickStep(safeUseDelay + safeRestoreDelay, () -> {
            if (previousSlot != hotbarSlot) {
                InventoryTask.switchTo(previousSlot);
            }
        });
    }

    public static void updateSlots() {
        if (InventoryTask.mc.player == null || InventoryTask.mc.interactionManager == null) {
            return;
        }
        InventoryTask.mc.interactionManager.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, 0, 0, SlotActionType.PICKUP_ALL, (PlayerEntity)InventoryTask.mc.player);
    }

    public static void closeScreen(boolean packet) {
        if (InventoryTask.mc.player == null) {
            return;
        }
        if (packet) {
            if (mc.getNetworkHandler() != null) {
                mc.getNetworkHandler().sendPacket((Packet)new CloseHandledScreenC2SPacket(InventoryTask.mc.player.currentScreenHandler.syncId));
            }
        } else {
            InventoryTask.mc.player.closeHandledScreen();
        }
    }

    public static void clickSlot(int id, int button, SlotActionType type) {
        if (id == -1 || InventoryTask.mc.interactionManager == null || InventoryTask.mc.player == null) {
            return;
        }
        InventoryTask.mc.interactionManager.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, id, button, type, (PlayerEntity)InventoryTask.mc.player);
    }

    public static void switchTo(int slot) {
        if (InventoryTask.mc.player == null || slot < 0 || slot > 8) {
            return;
        }
        InventoryUtils.syncSelectedHotbarSlot(slot);
    }

    public static void swapSlot(Slot targetSlot) {
        InventoryTask.swapSlot(targetSlot, false);
    }

    public static void swapSlot(Slot targetSlot, boolean task) {
        int slotId = InventoryTask.getMenuSlotId(targetSlot);
        if (targetSlot == null || slotId == -1) {
            return;
        }
        int hotbarSlot = slotId >= 36 && slotId <= 44 ? slotId - 36 : targetSlot.id;
        Runnable action = () -> InventoryTask.switchTo(hotbarSlot);
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static void swapSlot(Item item) {
        InventoryTask.swapSlot(InventoryTask.getSlot(item));
    }

    public static void swapSlot(Item item, boolean task) {
        InventoryTask.swapSlot(InventoryTask.getSlot(item), task);
    }

    public static void clickSlot(Slot slot, int button, SlotActionType ClickType, boolean silent) {
        if (slot != null) {
            InventoryTask.clickSlot(InventoryTask.getMenuSlotId(slot), button, ClickType, silent);
        }
    }

    public static void clickSlot(int slotId, int buttonId, SlotActionType ClickType, boolean silent) {
        if (InventoryTask.mc.player == null) {
            return;
        }
        InventoryTask.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, slotId, buttonId, ClickType, silent, false);
    }

    public static void clickSlot(int slotId, int buttonId, SlotActionType ClickType, boolean silent, boolean task) {
        if (InventoryTask.mc.player == null) {
            return;
        }
        InventoryTask.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, slotId, buttonId, ClickType, silent, task);
    }

    public static void clickSlot(int windowId, int slotId, int buttonId, SlotActionType ClickType, boolean silent) {
        InventoryTask.clickSlot(windowId, slotId, buttonId, ClickType, silent, false);
    }

    public static void clickSlot(int windowId, int slotId, int buttonId, SlotActionType ClickType, boolean silent, boolean task) {
        Runnable action = () -> {
            if (InventoryTask.mc.interactionManager == null || InventoryTask.mc.player == null) {
                return;
            }
            int currentWindowId = InventoryTask.mc.player.currentScreenHandler.syncId;
            if (windowId != currentWindowId) {
                return;
            }
            InventoryTask.mc.interactionManager.clickSlot(currentWindowId, slotId, buttonId, ClickType, (PlayerEntity)InventoryTask.mc.player);
        };
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static Slot getSlot(Item item) {
        return InventoryTask.getSlot(item, (Slot slot) -> true);
    }

    public static Slot getSlot(Item item, Predicate<Slot> filter) {
        return InventoryTask.getSlot(item, Comparator.comparingInt(slot -> 0), filter);
    }

    public static Slot getSlot(Predicate<Slot> filter) {
        return InventoryTask.slots().filter(filter).findFirst().orElse(null);
    }

    public static Slot getSlot(Predicate<Slot> filter, Comparator<Slot> comparator) {
        return InventoryTask.slots().filter(filter).max(comparator).orElse(null);
    }

    public static Slot getSlot(Item item, Comparator<Slot> comparator, Predicate<Slot> filter) {
        return InventoryTask.slots().filter(slot -> slot.getStack().getItem().equals(item)).filter(filter).max(comparator).orElse(null);
    }

    public static Slot getFoodMaxSaturationSlot() {
        return InventoryTask.slots().filter(slot -> {
            FoodComponent food = (FoodComponent)slot.getStack().get(DataComponentTypes.FOOD);
            return food != null && !food.comp_2493();
        }).max(Comparator.comparingDouble(slot -> Objects.requireNonNull((FoodComponent)slot.getStack().get(DataComponentTypes.FOOD)).comp_2492())).orElse(null);
    }

    public static Slot getSlot(List<Item> items) {
        return InventoryTask.slots().filter(slot -> items.contains(slot.getStack().getItem())).findFirst().orElse(null);
    }

    public static Slot getPotion(RegistryEntry<StatusEffect> effect) {
        return InventoryTask.slots().filter(slot -> {
            PotionContentsComponent component = (PotionContentsComponent)slot.getStack().get(DataComponentTypes.POTION_CONTENTS);
            if (component == null) {
                return false;
            }
            return StreamSupport.stream(component.getEffects().spliterator(), false).anyMatch(instance -> instance.getEffectType().equals((Object)effect));
        }).findFirst().orElse(null);
    }

    public static Slot getPotionFromCategory(StatusEffectCategory category) {
        return InventoryTask.slots().filter(slot -> {
            ItemStack stack = slot.getStack();
            PotionContentsComponent component = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
            if (!stack.getItem().equals(Items.SPLASH_POTION) || component == null) {
                return false;
            }
            StatusEffectCategory inverse = category == StatusEffectCategory.BENEFICIAL ? StatusEffectCategory.HARMFUL : StatusEffectCategory.BENEFICIAL;
            long matching = StreamSupport.stream(component.getEffects().spliterator(), false).filter(effect -> ((StatusEffect)effect.getEffectType().comp_349()).getCategory() == category).count();
            long opposite = StreamSupport.stream(component.getEffects().spliterator(), false).filter(effect -> ((StatusEffect)effect.getEffectType().comp_349()).getCategory() == inverse).count();
            return matching >= opposite;
        }).findFirst().orElse(null);
    }

    public static int getInventoryCount(Item item) {
        if (InventoryTask.mc.player == null) {
            return 0;
        }
        return IntStream.range(0, InventoryTask.mc.player.getInventory().size()).filter(i -> InventoryTask.mc.player.getInventory().getStack(i).getItem().equals(item)).map(i -> InventoryTask.mc.player.getInventory().getStack(i).getCount()).sum();
    }

    public static int findFreeHotbarSlot() {
        if (InventoryTask.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 9; ++i) {
            if (!InventoryTask.mc.player.getInventory().getStack(i).isEmpty()) continue;
            return i;
        }
        return 8;
    }

    public static int findHotbarSlot(Item item) {
        if (InventoryTask.mc.player == null) {
            return -1;
        }
        for (int i = 0; i < 9; ++i) {
            if (!InventoryTask.mc.player.getInventory().getStack(i).isOf(item)) continue;
            return i;
        }
        return -1;
    }

    public static int findInventorySlot(Item item) {
        if (InventoryTask.mc.player == null) {
            return -1;
        }
        for (int i = 9; i < 36; ++i) {
            if (!InventoryTask.mc.player.getInventory().getStack(i).isOf(item)) continue;
            return i;
        }
        return -1;
    }

    public static void swapSlots(int fromSlot, int toSlot) {
        if (InventoryTask.mc.interactionManager == null || InventoryTask.mc.player == null) {
            return;
        }
        InventoryTask.mc.interactionManager.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, fromSlot, toSlot, SlotActionType.SWAP, (PlayerEntity)InventoryTask.mc.player);
    }

    public static void swapSlots(int fromSlot, int toSlot, boolean task) {
        if (InventoryTask.mc.interactionManager == null || InventoryTask.mc.player == null) {
            return;
        }
        Runnable action = () -> InventoryTask.mc.interactionManager.clickSlot(InventoryTask.mc.player.currentScreenHandler.syncId, fromSlot, toSlot, SlotActionType.SWAP, (PlayerEntity)InventoryTask.mc.player);
        if (task) {
            InventoryFlowManager.addTask(action);
        } else {
            action.run();
        }
    }

    public static Slot slotByIndex(int index) {
        if (InventoryTask.mc.player == null) {
            return null;
        }
        if (index < 0 || index >= InventoryTask.mc.player.currentScreenHandler.slots.size()) {
            return null;
        }
        return InventoryTask.mc.player.currentScreenHandler.getSlot(index);
    }

    public static void useItemFromSlotMOMENTALNO(int slot) {
        if (InventoryTask.mc.player == null || InventoryTask.mc.interactionManager == null) {
            return;
        }
        ItemStack stack = InventoryTask.mc.player.getInventory().getStack(slot);
        if (stack.isEmpty() || InventoryTask.mc.player.getItemCooldownManager().isCoolingDown(stack)) {
            return;
        }
        int previousSlot = InventoryTask.mc.player.getInventory().getSelectedSlot();
        InventoryUtils.syncSelectedHotbarSlot(slot);
        PlayerInteractionHelper.interactItem(Hand.MAIN_HAND);
        InventoryTask.mc.player.swingHand(Hand.MAIN_HAND);
        InventoryUtils.syncSelectedHotbarSlot(previousSlot);
    }

    public static int getHotbarItems(List<Item> items) {
        if (InventoryTask.mc.player == null) {
            return -1;
        }
        return IntStream.range(0, 9).filter(i -> items.contains(InventoryTask.mc.player.getInventory().getStack(i).getItem())).findFirst().orElse(-1);
    }

    public static int getHotbarSlotId(IntPredicate filter) {
        return IntStream.range(0, 9).filter(filter).findFirst().orElse(-1);
    }

    public static int getCount(Predicate<Slot> filter) {
        return InventoryTask.slots().filter(filter).mapToInt(slot -> slot.getStack().getCount()).sum();
    }

    public static Slot mainHandSlot() {
        int count;
        if (InventoryTask.mc.player == null) {
            return null;
        }
        List<Slot> slots = InventoryTask.slots().toList();
        int offset = (count = slots.size()) == 46 ? 10 : 9;
        int index = count - offset + InventoryTask.mc.player.getInventory().getSelectedSlot();
        if (index < 0 || index >= slots.size()) {
            return null;
        }
        return slots.get(index);
    }

    public static boolean isServerScreen() {
        return InventoryTask.slots().toList().size() != 46;
    }

    public static Stream<Slot> slots() {
        if (InventoryTask.mc.player == null) {
            return Stream.empty();
        }
        return InventoryTask.mc.player.currentScreenHandler.slots.stream();
    }

    public static void selectCompass() {
        Slot slot = InventoryTask.getSlot(Items.COMPASS);
        if (slot == null || InventoryTask.mc.player == null) {
            return;
        }
        int slotId = InventoryTask.getMenuSlotId(slot);
        if (slotId >= 36 && slotId <= 44) {
            InventoryUtils.syncSelectedHotbarSlot(slotId - 36);
        } else {
            InventoryUtils.syncSelectedHotbarSlot(0);
            InventoryTask.swapHand(slot, Hand.MAIN_HAND, false, true);
        }
    }

    public static String getCleanName(Text text) {
        if (text == null) {
            return "";
        }
        String name = text.getString();
        if (name == null) {
            return "";
        }
        return name.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "").toLowerCase();
    }

    public static String getMoveMode() {
        return InventoryTask.getSelectedMode();
    }

    public static boolean isMoveMode(String mode) {
        return mode != null && mode.equals(InventoryTask.getSelectedMode());
    }

    public static int getMenuSlotId(Slot slot) {
        if (slot == null || InventoryTask.mc.player == null || InventoryTask.mc.player.currentScreenHandler == null) {
            return -1;
        }
        DefaultedList slots = InventoryTask.mc.player.currentScreenHandler.slots;
        for (int i = 0; i < slots.size(); ++i) {
            if (slots.get(i) != slot) continue;
            return i;
        }
        return slot.id;
    }

    private static String getSelectedMode() {
        InventoryMove inventoryMove = InventoryMove.getInstance();
        if (inventoryMove == null || !inventoryMove.isEnabled()) {
            return "Normal";
        }
        return InventoryTask.normalizeModeName(inventoryMove.getSelectedMode());
    }

    private static String normalizeModeName(String mode) {
        if (mode == null) {
            return "Normal";
        }
        return switch (mode) {
            case "\u0424\u0430\u043d\u0422\u0430\u0439\u043c", "\u0424\u0430\u043d\u0442\u0430\u0439\u043c" -> "FunTime";
            case "\u0421\u043f\u0443\u043a\u0438\u0422\u0430\u0439\u043c" -> "SpookyTime";
            case "\u0425\u043e\u043b\u0438\u0412\u043e\u0440\u043b\u0434" -> "HolyWorld";
            case "\u0420\u0438\u043b\u043b\u0438\u0412\u043e\u0440\u043b\u0434" -> "ReallyWorld";
            case "\u041a\u043e\u043f\u0438\u0422\u0430\u0439\u043c" -> "CopyTime";
            default -> mode;
        };
    }
}

