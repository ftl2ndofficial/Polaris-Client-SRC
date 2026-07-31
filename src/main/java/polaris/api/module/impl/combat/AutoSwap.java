package polaris.api.module.impl.combat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Set;
import net.minecraft.util.Hand;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.Registries;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.DataComponentTypes;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.ClickSlotEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.autoswaputil.AutoSwapWheelScreen;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.inventory.InventoryTask;
import polaris.utils.inventory.interaction.PlayerInteractionHelper;

public class AutoSwap
extends Module {
    private static AutoSwap instance;
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Swap mode.", "Double", "Double", "Triple"));
    private final ModeSetting firstItem = this.register(new ModeSetting("First Item", "First offhand item.", "Totem", "Totem", "Head", "GApple", "Shield"));
    private final ModeSetting secondItem = this.register(new ModeSetting("Second Item", "Second offhand item.", "Totem", "Totem", "Head", "GApple", "Shield"));
    private final BindSetting swapBind = this.register(new BindSetting("Swap Bind", "Uses AutoSwap without toggling the module.", KeyBind.NONE));
    private final BooleanSetting autoDamage = this.register(new BooleanSetting("Auto Damage", "Swaps to max-damage item by conditions.", false));
    private final MultiModeSetting autoDamageConditions = this.register(new MultiModeSetting("Conditions", "Auto damage conditions.", new String[]{"Target Low HP", "Target No Sword"}, "Target Low HP"));
    private final NumberSetting lowHpThreshold = this.register(new NumberSetting("HP Threshold", "Low target HP threshold.", 10.0, 1.0, 20.0, 1.0));
    private final StringSetting tripleSlotOneId = this.hiddenText("TripleSlotOneId");
    private final StringSetting tripleSlotOneName = this.hiddenText("TripleSlotOneName");
    private final StringSetting tripleSlotTwoId = this.hiddenText("TripleSlotTwoId");
    private final StringSetting tripleSlotTwoName = this.hiddenText("TripleSlotTwoName");
    private final StringSetting tripleSlotThreeId = this.hiddenText("TripleSlotThreeId");
    private final StringSetting tripleSlotThreeName = this.hiddenText("TripleSlotThreeName");
    private final WheelSlotItem[] wheelSlots = new WheelSlotItem[3];
    private Integer selectingSlotIndex;
    private ItemStack savedOffhandItem = ItemStack.EMPTY;
    private boolean autoDamageActive;
    private boolean swapBindWasDown;
    private Text lastSwapDisplayName;
    private long lastSwapTimeMs;

    public AutoSwap() {
        super("AutoSwap", "Quickly swaps combat offhand items.", ModuleCategory.COMBAT);
        instance = this;
        this.autoDamageConditions.visibleWhen(this.autoDamage::getValue);
        this.lowHpThreshold.visibleWhen(() -> (Boolean)this.autoDamage.getValue() != false && this.autoDamageConditions.isSelected("Target Low HP"));
        this.syncWheelSlotsFromSettings();
    }

    public static AutoSwap getInstance() {
        return instance;
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.syncWheelSlotsFromSettings();
        if (client.player == null || client.world == null || client.getWindow() == null) {
            return;
        }
        boolean bindDown = ((KeyBind)this.swapBind.getValue()).isDown(client.getWindow().getHandle());
        if (client.currentScreen != null) {
            this.swapBindWasDown = bindDown;
            return;
        }
        if (bindDown && !this.swapBindWasDown) {
            this.useSwap();
        }
        this.swapBindWasDown = bindDown;
        if (((Boolean)this.autoDamage.getValue()).booleanValue()) {
            this.handleAutoDamage();
        }
    }

    @SubscribeEvent
    private void onClickSlot(ClickSlotEvent event) {
        Slot clickedSlot;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (this.selectingSlotIndex == null || !(mc.currentScreen instanceof InventoryScreen) || mc.player == null) {
            return;
        }
        Slot slot2 = clickedSlot = event.getSlotId() >= 0 && event.getSlotId() < mc.player.currentScreenHandler.slots.size() ? mc.player.currentScreenHandler.getSlot(event.getSlotId()) : null;
        if (clickedSlot == null || !clickedSlot.hasStack() || clickedSlot.inventory != mc.player.getInventory()) {
            return;
        }
        ItemStack stack = clickedSlot.getStack();
        if (stack.isEmpty()) {
            return;
        }
        this.setWheelSlotItem(this.selectingSlotIndex, stack.getItem(), stack.getName().getString());
        this.selectingSlotIndex = null;
        event.cancel();
        mc.setScreen(null);
    }

    @Override
    protected void onDisable() {
        this.selectingSlotIndex = null;
        this.autoDamageActive = false;
        this.savedOffhandItem = ItemStack.EMPTY;
        this.lastSwapDisplayName = null;
        this.lastSwapTimeMs = 0L;
        this.swapBindWasDown = false;
    }

    private void useSwap() {
        Slot validSlot;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }
        if (this.mode.isSelected("Triple")) {
            if (this.hasConfiguredWheelSlot() && !this.hasAvailableWheelStack()) {
                return;
            }
            mc.setScreen((Screen)new AutoSwapWheelScreen(this));
            return;
        }
        Slot first = this.findConfiguredSlot(this.getItemByType((String)this.firstItem.getValue()));
        Slot second = this.findConfiguredSlot(this.getItemByType((String)this.secondItem.getValue()));
        Slot slot2 = validSlot = first != null && mc.player.getOffHandStack().getItem() != first.getStack().getItem() ? first : second;
        if (validSlot != null) {
            this.swapToSlot(validSlot);
        }
    }

    private void handleAutoDamage() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.currentScreen != null) {
            return;
        }
        LivingEntity target = AuraModule.target;
        boolean shouldSwapToDamage = false;
        if (target != null && target.isAlive()) {
            PlayerEntity player;
            boolean lowHpCondition = this.autoDamageConditions.isSelected("Target Low HP") && target.getHealth() <= this.lowHpThreshold.getFloat() && target.getHealth() < mc.player.getHealth();
            boolean noSwordCondition = this.autoDamageConditions.isSelected("Target No Sword") && target instanceof PlayerEntity && this.getAttackDamage((player = (PlayerEntity)target).getMainHandStack()) <= 0.0;
            boolean bl = shouldSwapToDamage = ((Set)this.autoDamageConditions.getValue()).isEmpty() || lowHpCondition || noSwordCondition;
        }
        if (shouldSwapToDamage && !this.autoDamageActive) {
            this.savedOffhandItem = mc.player.getOffHandStack().copy();
            ItemStack bestDamageItem = this.findBestDamageItem();
            if (!bestDamageItem.isEmpty()) {
                this.swapToItemStack(bestDamageItem);
                this.autoDamageActive = true;
            }
            return;
        }
        if (!shouldSwapToDamage && this.autoDamageActive) {
            if (!this.savedOffhandItem.isEmpty()) {
                this.swapToItemStack(this.savedOffhandItem);
            }
            this.autoDamageActive = false;
            this.savedOffhandItem = ItemStack.EMPTY;
        }
    }

    private ItemStack findBestDamageItem() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            return ItemStack.EMPTY;
        }
        ArrayList<ItemStack> damageItems = new ArrayList<ItemStack>();
        PlayerInventory inventory = mc.player.getInventory();
        for (int i = 0; i < inventory.size(); ++i) {
            ItemStack stack = inventory.getStack(i);
            if (stack.isEmpty() || stack.getItem() != Items.PLAYER_HEAD && stack.getItem() != Items.TOTEM_OF_UNDYING || !(this.getAttackDamage(stack) > 0.0)) continue;
            damageItems.add(stack);
        }
        return damageItems.stream().max(Comparator.comparingDouble(this::getAttackDamage)).orElse(ItemStack.EMPTY);
    }

    private double getAttackDamage(ItemStack stack) {
        AttributeModifiersComponent modifiers = (AttributeModifiersComponent)stack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
        if (modifiers == null) {
            return 0.0;
        }
        double totalDamage = 0.0;
        for (AttributeModifiersComponent.Entry entry : modifiers.comp_2393()) {
            if (entry.comp_2395().comp_349() != EntityAttributes.ATTACK_DAMAGE.comp_349()) continue;
            totalDamage += entry.comp_2396().comp_2449();
        }
        return totalDamage;
    }

    private void swapToItemStack(ItemStack targetStack) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen != null) {
            return;
        }
        if (targetStack == null || targetStack.isEmpty()) {
            return;
        }
        Slot foundSlot = this.findSlotByStack(targetStack);
        if (foundSlot != null) {
            this.swapToSlot(foundSlot);
        }
    }

    private void swapToSlot(Slot slot) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen != null || mc.player == null || slot == null || !slot.hasStack() || !this.isValidInventorySlot(slot)) {
            return;
        }
        ItemStack swappedTo = slot.getStack().copy();
        mc.player.setSprinting(false);
        InventoryTask.swapHand(slot, Hand.OFF_HAND, true, true);
        this.triggerSwapToast(swappedTo);
    }

    private Slot findSlotByStack(ItemStack targetStack) {
        return InventoryTask.slots().filter(this::isValidInventorySlot).filter(slot -> slot.getStack().getItem() == targetStack.getItem()).filter(slot -> slot.getStack().getName().getString().equals(targetStack.getName().getString())).findFirst().or(() -> InventoryTask.slots().filter(this::isValidInventorySlot).filter(slot -> slot.getStack().getItem() == targetStack.getItem()).findFirst()).orElse(null);
    }

    private Slot findConfiguredSlot(Item item) {
        return InventoryTask.getSlot(item, Comparator.comparing(slot -> slot.getStack().hasGlint()), this::isValidInventorySlot);
    }

    private boolean isValidInventorySlot(Slot slot) {
        int slotId = InventoryTask.getMenuSlotId(slot);
        return slotId != 45 && slotId != 46;
    }

    private void triggerSwapToast(ItemStack swappedTo) {
        if (swappedTo == null || swappedTo.isEmpty()) {
            return;
        }
        this.lastSwapTimeMs = System.currentTimeMillis();
        this.lastSwapDisplayName = swappedTo.getName();
    }

    public Item getItemByType(String itemType) {
        return switch (itemType) {
            case "Totem" -> Items.TOTEM_OF_UNDYING;
            case "Head" -> Items.PLAYER_HEAD;
            case "GApple" -> Items.GOLDEN_APPLE;
            case "Shield" -> Items.SHIELD;
            default -> Items.AIR;
        };
    }

    public void setWheelSlotItem(int index, Item item, String itemName) {
        if (index < 0 || index >= this.wheelSlots.length) {
            return;
        }
        if (item == null || item == Items.AIR) {
            this.wheelSlots[index] = null;
            this.updateWheelSlotSettings(index, "", "");
            return;
        }
        String normalizedName = itemName == null ? "" : itemName;
        this.wheelSlots[index] = new WheelSlotItem(item, normalizedName);
        this.updateWheelSlotSettings(index, Registries.ITEM.getId((Object)item).toString(), normalizedName);
    }

    public void startSelectingItem(int wheelSlotIndex) {
        MinecraftClient mc = MinecraftClient.getInstance();
        this.selectingSlotIndex = wheelSlotIndex;
        if (mc.player != null) {
            this.closeCurrentContainerBeforeInventory(mc);
            mc.setScreen((Screen)new InventoryScreen((PlayerEntity)mc.player));
        }
    }

    private void closeCurrentContainerBeforeInventory(MinecraftClient mc) {
        if (mc.player == null || mc.player.currentScreenHandler == mc.player.playerScreenHandler) {
            return;
        }
        if (mc.getNetworkHandler() != null) {
            PlayerInteractionHelper.sendPacketWithOutEvent(new CloseHandledScreenC2SPacket(mc.player.currentScreenHandler.syncId));
        }
        mc.player.currentScreenHandler = mc.player.playerScreenHandler;
    }

    public ItemStack getWheelSlotStack(int index) {
        this.syncWheelSlotsFromSettings();
        if (index < 0 || index >= this.wheelSlots.length) {
            return ItemStack.EMPTY;
        }
        WheelSlotItem slotItem = this.wheelSlots[index];
        if (slotItem == null || slotItem.item() == null || slotItem.item() == Items.AIR) {
            return ItemStack.EMPTY;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) {
            return ItemStack.EMPTY;
        }
        PlayerInventory inventory = mc.player.getInventory();
        ItemStack sameItemFallback = ItemStack.EMPTY;
        for (int i = 0; i < inventory.size(); ++i) {
            ItemStack stack = inventory.getStack(i);
            if (stack.isEmpty() || stack.getItem() != slotItem.item()) continue;
            if (stack.getName().getString().equals(slotItem.itemName())) {
                return stack;
            }
            if (!sameItemFallback.isEmpty()) continue;
            sameItemFallback = stack;
        }
        return sameItemFallback;
    }

    public void startSwapToItemStack(ItemStack stack) {
        this.swapToItemStack(stack);
    }

    private boolean hasConfiguredWheelSlot() {
        this.syncWheelSlotsFromSettings();
        for (WheelSlotItem slotItem : this.wheelSlots) {
            if (slotItem == null || slotItem.item() == null || slotItem.item() == Items.AIR) continue;
            return true;
        }
        return false;
    }

    private boolean hasAvailableWheelStack() {
        for (int i = 0; i < this.wheelSlots.length; ++i) {
            if (this.getWheelSlotStack(i).isEmpty()) continue;
            return true;
        }
        return false;
    }

    private void syncWheelSlotsFromSettings() {
        this.syncWheelSlot(0, this.tripleSlotOneId, this.tripleSlotOneName);
        this.syncWheelSlot(1, this.tripleSlotTwoId, this.tripleSlotTwoName);
        this.syncWheelSlot(2, this.tripleSlotThreeId, this.tripleSlotThreeName);
    }

    private void syncWheelSlot(int index, StringSetting idSetting, StringSetting nameSetting) {
        String itemId = this.normalizeSettingText(idSetting);
        String itemName = this.normalizeSettingText(nameSetting);
        if (itemId.isEmpty()) {
            this.wheelSlots[index] = null;
            return;
        }
        Identifier identifier = Identifier.tryParse((String)itemId);
        if (identifier == null || !Registries.ITEM.containsId(identifier)) {
            this.wheelSlots[index] = null;
            return;
        }
        Item item = (Item)Registries.ITEM.get(identifier);
        WheelSlotItem current = this.wheelSlots[index];
        if (current == null || current.item() != item || !current.itemName().equals(itemName)) {
            this.wheelSlots[index] = new WheelSlotItem(item, itemName);
        }
    }

    private void updateWheelSlotSettings(int index, String itemId, String itemName) {
        this.wheelSlotIdSetting(index).setValue(itemId);
        this.wheelSlotNameSetting(index).setValue(itemName);
    }

    private StringSetting wheelSlotIdSetting(int index) {
        return switch (index) {
            case 0 -> this.tripleSlotOneId;
            case 1 -> this.tripleSlotTwoId;
            case 2 -> this.tripleSlotThreeId;
            default -> throw new IllegalArgumentException("Invalid wheel slot index: " + index);
        };
    }

    private StringSetting wheelSlotNameSetting(int index) {
        return switch (index) {
            case 0 -> this.tripleSlotOneName;
            case 1 -> this.tripleSlotTwoName;
            case 2 -> this.tripleSlotThreeName;
            default -> throw new IllegalArgumentException("Invalid wheel slot index: " + index);
        };
    }

    private String normalizeSettingText(StringSetting setting) {
        return setting.getValue() == null ? "" : ((String)setting.getValue()).trim();
    }

    private StringSetting hiddenText(String name) {
        StringSetting setting = new StringSetting(name, "", "", 256);
        setting.visibleWhen(() -> false);
        return this.register(setting);
    }

    private record WheelSlotItem(Item item, String itemName) {
    }
}

