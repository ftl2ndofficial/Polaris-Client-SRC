package polaris.utils.modules.auction;

import java.util.Locale;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.Registries;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.DataComponentTypes;
import polaris.utils.modules.autobuy.AuctionUtils;

public final class AuctionFilterUtil {
    private AuctionFilterUtil() {
    }

    public static boolean hasEnchantments(ItemStack stack) {
        ItemEnchantmentsComponent enchants = (ItemEnchantmentsComponent)stack.get(DataComponentTypes.ENCHANTMENTS);
        return enchants != null && !enchants.isEmpty();
    }

    public static NbtCompound getCustomData(ItemStack stack) {
        NbtComponent customData = (NbtComponent)stack.get(DataComponentTypes.CUSTOM_DATA);
        return customData != null ? customData.copyNbt() : new NbtCompound();
    }

    public static int getCustomEnchantmentLevel(ItemStack stack, String type) {
        NbtList list = AuctionFilterUtil.getCustomData(stack).getListOrEmpty("custom-enchantments");
        for (int i = 0; i < list.size(); ++i) {
            NbtCompound compound = list.getCompoundOrEmpty(i);
            String enchantType = compound.getString("type", "");
            if (!enchantType.equals(type)) continue;
            return compound.getInt("level", 0);
        }
        return -1;
    }

    public static int getEnchantmentLevel(ItemStack stack, String enchantId) {
        ItemEnchantmentsComponent enchants = (ItemEnchantmentsComponent)stack.get(DataComponentTypes.ENCHANTMENTS);
        if (enchants == null || enchants.isEmpty()) {
            return -1;
        }
        String needle = enchantId.toLowerCase(Locale.ROOT);
        if (needle.contains(":")) {
            needle = needle.substring(needle.indexOf(58) + 1);
        }
        for (RegistryEntry entry : enchants.getEnchantments()) {
            String full = entry.getKey().map(Object::toString).orElse("").toLowerCase(Locale.ROOT);
            if (!full.contains(needle)) continue;
            int level = enchants.getLevel(entry);
            return level > 0 ? level : -1;
        }
        return -1;
    }

    public static boolean isArmor(ItemStack stack) {
        return AuctionUtils.isArmorItem(stack);
    }

    public static boolean isElytra(ItemStack stack) {
        return stack.isOf(Items.ELYTRA);
    }

    public static boolean isSword(ItemStack stack) {
        return stack.isIn(ItemTags.SWORDS);
    }

    public static boolean isPickaxe(ItemStack stack) {
        return stack.isIn(ItemTags.PICKAXES);
    }

    public static boolean isAxe(ItemStack stack) {
        return stack.isIn(ItemTags.AXES);
    }

    public static boolean isShovel(ItemStack stack) {
        return stack.isIn(ItemTags.SHOVELS);
    }

    public static boolean isHoe(ItemStack stack) {
        return stack.isIn(ItemTags.HOES);
    }

    public static boolean isTrident(ItemStack stack) {
        return stack.isOf(Items.TRIDENT);
    }

    public static boolean isBow(ItemStack stack) {
        return stack.isOf(Items.BOW);
    }

    public static boolean isCrossbow(ItemStack stack) {
        return stack.isOf(Items.CROSSBOW);
    }

    public static boolean isArrow(ItemStack stack) {
        return stack.isIn(ItemTags.ARROWS);
    }

    public static boolean isHorseArmor(ItemStack stack) {
        Item item = stack.getItem();
        Identifier id = Registries.ITEM.getId((Object)item);
        return id != null && "minecraft".equals(id.getNamespace()) && id.getPath().endsWith("_horse_armor");
    }

    public static boolean isChestArmor(ItemStack stack) {
        EquippableComponent equippable = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
        return equippable != null && !stack.isOf(Items.ELYTRA);
    }

    public static int getPrice(ItemStack stack) {
        int price = AuctionUtils.getPrice(stack);
        if (price >= 0) {
            return price;
        }
        return AuctionFilterUtil.readPriceFromTooltipDigits(stack);
    }

    private static int readPriceFromTooltipDigits(ItemStack stack) {
        LoreComponent lore = (LoreComponent)stack.get(DataComponentTypes.LORE);
        if (lore == null || lore.comp_2400().isEmpty()) {
            return -1;
        }
        for (Text line : lore.comp_2400()) {
            String text = line.getString();
            String lower = text.toLowerCase(Locale.ROOT).replace('e', '\u0435').replace('a', '\u0430');
            if (!lower.contains("\u0446\u0435\u043d\u0430") && !lower.contains("price") && !text.contains("$")) continue;
            StringBuilder digits = new StringBuilder();
            for (char c : text.toCharArray()) {
                if (c < '0' || c > '9') continue;
                digits.append(c);
            }
            if (digits.isEmpty()) continue;
            try {
                long value = Long.parseLong(digits.toString());
                if (value > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                return (int)value;
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return -1;
    }
}

