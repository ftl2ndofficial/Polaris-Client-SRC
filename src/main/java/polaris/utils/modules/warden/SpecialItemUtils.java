package polaris.utils.modules.warden;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

public final class SpecialItemUtils {
    private static final List<StatusEffectInstance> ITEMS = List.of(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 9), new StatusEffectInstance(StatusEffects.SPEED, 400, 4), new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 9), new StatusEffectInstance(StatusEffects.GLOWING, 3600, 0));
    private static final List<StatusEffectInstance> ITEMS_2 = List.of(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 4), new StatusEffectInstance(StatusEffects.SLOWNESS, 600, 3));
    private static final List<StatusEffectInstance> ITEMS_3 = List.of(new StatusEffectInstance(StatusEffects.RESISTANCE, 12000, 0), new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 12000, 0), new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 1200, 2), new StatusEffectInstance(StatusEffects.INVISIBILITY, 18000, 0));
    private static final List<StatusEffectInstance> ITEMS_4 = List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1), new StatusEffectInstance(StatusEffects.INVISIBILITY, 12000, 1), new StatusEffectInstance(StatusEffects.INSTANT_HEALTH, 0, 1));
    private static final List<StatusEffectInstance> ITEMS_5 = List.of(new StatusEffectInstance(StatusEffects.STRENGTH, 1200, 3), new StatusEffectInstance(StatusEffects.SPEED, 6000, 2), new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 0, 1));
    private static final List<StatusEffectInstance> ITEMS_6 = List.of(new StatusEffectInstance(StatusEffects.POISON, 1200, 1), new StatusEffectInstance(StatusEffects.WITHER, 1200, 1), new StatusEffectInstance(StatusEffects.SLOWNESS, 1800, 2), new StatusEffectInstance(StatusEffects.HUNGER, 1200, 4), new StatusEffectInstance(StatusEffects.GLOWING, 2400, 0));
    private static final List<StatusEffectInstance> ITEMS_7 = List.of(new StatusEffectInstance(StatusEffects.WEAKNESS, 1800, 1), new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 200, 1), new StatusEffectInstance(StatusEffects.WITHER, 1800, 2), new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 0));

    private SpecialItemUtils() {
    }

    private static Map<RegistryEntry<EntityAttribute>, Double> resolve(ItemStack itemStack) {
        AttributeModifiersComponent modifiers = (AttributeModifiersComponent)itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
        HashMap<RegistryEntry<EntityAttribute>, Double> map = new HashMap<RegistryEntry<EntityAttribute>, Double>();
        if (modifiers == null) {
            return map;
        }
        for (AttributeModifiersComponent.Entry entry : modifiers.comp_2393()) {
            EntityAttributeModifier modifier = entry.comp_2396();
            map.put((RegistryEntry<EntityAttribute>)entry.comp_2395(), modifier.comp_2449());
        }
        return map;
    }

    private static boolean check(Map<RegistryEntry<EntityAttribute>, Double> map, RegistryEntry<EntityAttribute> attribute, double d) {
        return Math.abs(map.getOrDefault(attribute, 0.0) - d) < 1.0E-4;
    }

    private static boolean check2(ItemStack itemStack, String textureValue) {
        if (!itemStack.isOf(Items.PLAYER_HEAD)) {
            return false;
        }
        NbtComponent customData = (NbtComponent)itemStack.get(DataComponentTypes.CUSTOM_DATA);
        if (customData == null) {
            return false;
        }
        try {
            NbtCompound root = customData.copyNbt();
            return root.getCompound("SkullOwner").flatMap(skull -> skull.getCompound("Properties")).flatMap(props -> {
                if (!props.contains("textures")) {
                    return Optional.empty();
                }
                NbtList textures = props.getListOrEmpty("textures");
                if (textures.isEmpty()) {
                    return Optional.empty();
                }
                return textures.getCompound(0);
            }).flatMap(tex -> tex.getString("Value")).map(textureValue::equals).orElse(false);
        }
        catch (Exception ignored) {
            return false;
        }
    }

    private static boolean check3(ItemStack itemStack, List<StatusEffectInstance> list) {
        PotionContentsComponent potionContents = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
        if (potionContents == null) {
            return false;
        }
        List customEffects = potionContents.comp_2380();
        for (StatusEffectInstance wanted : list) {
            boolean found = false;
            for (StatusEffectInstance actual : customEffects) {
                if (!actual.getEffectType().equals((Object)wanted.getEffectType()) || actual.getAmplifier() != wanted.getAmplifier()) continue;
                found = true;
                break;
            }
            if (found) continue;
            return false;
        }
        return true;
    }

    private static boolean check4(ItemStack itemStack, String string) {
        return itemStack.getName().getString().contains(string);
    }

    private static boolean check5(ItemStack itemStack, String string) {
        return itemStack.getName().getString().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT));
    }

    private static boolean check6(ItemStack itemStack, String string) {
        LoreComponent lore = (LoreComponent)itemStack.get(DataComponentTypes.LORE);
        if (lore == null) {
            return false;
        }
        for (Text text : lore.comp_2400()) {
            if (!text.getString().contains(string)) continue;
            return true;
        }
        return false;
    }

    private static boolean check7(ItemStack itemStack, String string) {
        String needle = string.toLowerCase(Locale.ROOT);
        if (itemStack.getName().getString().toLowerCase(Locale.ROOT).contains(needle)) {
            return true;
        }
        LoreComponent lore = (LoreComponent)itemStack.get(DataComponentTypes.LORE);
        if (lore == null) {
            return false;
        }
        for (Text text : lore.comp_2400()) {
            if (!text.getString().toLowerCase(Locale.ROOT).contains(needle)) continue;
            return true;
        }
        return false;
    }

    public static boolean check8(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, -4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 1.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 2.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, 0.07) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.13) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.GRAVITY, 0.09);
    }

    public static boolean check9(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 2.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR_TOUGHNESS, 2.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, -0.15);
    }

    public static boolean check10(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 6.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, -2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, -2.0);
    }

    public static boolean check11(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 1.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, 0.1) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.1);
    }

    public static boolean check12(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.SUBMERGED_MINING_SPEED, 0.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.OXYGEN_BONUS, 0.5);
    }

    public static boolean check13(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 2.0);
    }

    public static boolean check14(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.LUCK, 1.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.BLOCK_INTERACTION_RANGE, 1.0);
    }

    public static boolean check15(ItemStack itemStack) {
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.JUMP_STRENGTH, -0.1) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.15);
    }

    public static boolean check16(ItemStack itemStack) {
        return itemStack.isOf(Items.PLAYER_HEAD) && SpecialItemUtils.check4(itemStack, "\u0421\u0444\u0435\u0440\u0430 \u041c\u043e\u0440\u043e\u0437\u0430") && SpecialItemUtils.check6(itemStack, "\u0412\u0435\u0447\u043d\u0430\u044f \u043c\u0435\u0440\u0437\u043b\u043e\u0442\u0430");
    }

    public static boolean check17(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 2.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.1);
    }

    public static boolean check18(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 7.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, -4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, 0.1);
    }

    public static boolean check19(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 1.5) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 1.5);
    }

    public static boolean check20(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 5.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, -4.0);
    }

    public static boolean check21(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, -4.0);
    }

    public static boolean check22(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 3.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR_TOUGHNESS, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, 2.0);
    }

    public static boolean check23(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 4.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 2.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, 0.1) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.1) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ARMOR, -3.0);
    }

    public static boolean check24(ItemStack itemStack) {
        if (!itemStack.isOf(Items.TOTEM_OF_UNDYING)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MAX_HEALTH, 2.0);
    }

    public static String resolve2(ItemStack itemStack) {
        if (SpecialItemUtils.check17(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0414\u0435\u043c\u043e\u043d\u0430";
        }
        if (SpecialItemUtils.check18(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041a\u0430\u0440\u0430\u0442\u0435\u043b\u044f";
        }
        if (SpecialItemUtils.check19(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041c\u0440\u0430\u043a\u0430";
        }
        if (SpecialItemUtils.check20(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u042f\u0440\u043e\u0441\u0442\u0438";
        }
        if (SpecialItemUtils.check21(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0422\u0438\u0440\u0430\u043d\u0430";
        }
        if (SpecialItemUtils.check22(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u041a\u0440\u0443\u0448\u0438\u0442\u0435\u043b\u044f";
        }
        if (SpecialItemUtils.check23(itemStack)) {
            return "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0420\u0430\u0437\u0434\u043e\u0440\u0430";
        }
        return SpecialItemUtils.check24(itemStack) ? "\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d \u0421\u0430\u0440\u044b" : "";
    }

    public static boolean check25(ItemStack itemStack) {
        if (!itemStack.isOf(Items.SPLASH_POTION)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        boolean attrs = SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 12.0) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.MOVEMENT_SPEED, 0.6) && SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_SPEED, 0.1);
        return attrs || SpecialItemUtils.check3(itemStack, ITEMS_5);
    }

    public static boolean check26(ItemStack itemStack) {
        if (!itemStack.isOf(Items.SPLASH_POTION)) {
            return false;
        }
        Map<RegistryEntry<EntityAttribute>, Double> m = SpecialItemUtils.resolve(itemStack);
        return SpecialItemUtils.check(m, (RegistryEntry<EntityAttribute>)EntityAttributes.ATTACK_DAMAGE, 5.0) && SpecialItemUtils.check3(itemStack, ITEMS_2);
    }

    public static boolean check27(ItemStack itemStack) {
        return itemStack.isOf(Items.SPLASH_POTION) && SpecialItemUtils.check3(itemStack, ITEMS);
    }

    public static boolean check28(ItemStack itemStack) {
        return itemStack.isOf(Items.SPLASH_POTION) && (SpecialItemUtils.check3(itemStack, ITEMS_4) || SpecialItemUtils.check4(itemStack, "\u0421\u0432\u044f\u0442\u0430\u044f \u0432\u043e\u0434\u0430"));
    }

    public static boolean check29(ItemStack itemStack) {
        return itemStack.isOf(Items.SPLASH_POTION) && SpecialItemUtils.check3(itemStack, ITEMS_3);
    }

    public static boolean check30(ItemStack itemStack) {
        return itemStack.isOf(Items.SPLASH_POTION) && SpecialItemUtils.check3(itemStack, ITEMS_6);
    }

    public static boolean check31(ItemStack itemStack) {
        return itemStack.isOf(Items.SPLASH_POTION) && SpecialItemUtils.check3(itemStack, ITEMS_7);
    }

    public static boolean check32(ItemStack itemStack) {
        return itemStack.isOf(Items.SUGAR) && SpecialItemUtils.check4(itemStack, "\u042f\u0432\u043d\u0430\u044f \u043f\u044b\u043b\u044c") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u0421\u0432\u0435\u0442\u043e\u0432\u0430\u044f \u0432\u0441\u043f\u044b\u0448\u043a\u0430");
    }

    public static boolean check33(ItemStack itemStack) {
        return itemStack.isOf(Items.ENDER_EYE) && SpecialItemUtils.check4(itemStack, "\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f") && SpecialItemUtils.check6(itemStack, "\u0427\u0435\u043c \u0431\u043b\u0438\u0436\u0435 \u0446\u0435\u043b\u044c");
    }

    public static boolean check34(ItemStack itemStack) {
        return itemStack.isOf(Items.NETHERITE_SCRAP) && SpecialItemUtils.check4(itemStack, "\u0422\u0440\u0430\u043f\u043a\u0430") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u041d\u0435\u0440\u0443\u0448\u0438\u043c\u0430\u044f \u043a\u043b\u0435\u0442\u043a\u0430");
    }

    public static boolean check35(ItemStack itemStack) {
        return itemStack.isOf(Items.TRIPWIRE_HOOK) && SpecialItemUtils.check4(itemStack, "\u041e\u0442\u043c\u044b\u0447\u043a\u0430 \u043a \u0421\u0444\u0435\u0440\u0430\u043c") && SpecialItemUtils.check6(itemStack, "\u041e\u0442\u043a\u0440\u044b\u0442\u044c \u0445\u0440\u0430\u043d\u0438\u043b\u0438\u0449\u0435 \u0441 \u0421\u0444\u0435\u0440\u0430\u043c");
    }

    public static boolean check36(ItemStack itemStack) {
        return itemStack.isOf(Items.DRIED_KELP) && SpecialItemUtils.check4(itemStack, "\u041f\u043b\u0430\u0441\u0442") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u041d\u0435\u0440\u0443\u0448\u0438\u043c\u0430\u044f \u0441\u0442\u0435\u043d\u0430");
    }

    public static boolean check37(ItemStack itemStack) {
        return itemStack.isOf(Items.EXPERIENCE_BOTTLE) && (SpecialItemUtils.check7(itemStack, "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 15") || SpecialItemUtils.check7(itemStack, "15 \u0443\u0440"));
    }

    public static boolean check38(ItemStack itemStack) {
        return itemStack.isOf(Items.EXPERIENCE_BOTTLE) && (SpecialItemUtils.check7(itemStack, "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 30") || SpecialItemUtils.check7(itemStack, "30 \u0443\u0440"));
    }

    public static boolean check39(ItemStack itemStack) {
        return itemStack.isOf(Items.EXPERIENCE_BOTTLE) && (SpecialItemUtils.check7(itemStack, "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 50") || SpecialItemUtils.check7(itemStack, "50 \u0443\u0440"));
    }

    public static boolean check40(ItemStack itemStack) {
        return itemStack.isOf(Items.EXPERIENCE_BOTTLE) && (SpecialItemUtils.check7(itemStack, "\u041e\u043f\u044b\u0442 \u0441 \u0443\u0440\u043e\u0432\u043d\u0435\u043c 45") || SpecialItemUtils.check7(itemStack, "45 \u0443\u0440"));
    }

    public static boolean check41(ItemStack itemStack) {
        return itemStack.isOf(Items.TNT) && SpecialItemUtils.check4(itemStack, "WHITE") && SpecialItemUtils.check6(itemStack, "\u0432 10 \u0440\u0430\u0437 \u0441\u0438\u043b\u044c\u043d\u0435\u0435");
    }

    public static boolean check42(ItemStack itemStack) {
        return itemStack.isOf(Items.TNT) && SpecialItemUtils.check4(itemStack, "BLACK") && SpecialItemUtils.check6(itemStack, "\u0432\u0437\u043e\u0440\u0432\u0430\u0442\u044c \u043e\u0431\u0441\u0438\u0434\u0438\u0430\u043d");
    }

    public static boolean check43(ItemStack itemStack) {
        return itemStack.isOf(Items.CAMPFIRE) && SpecialItemUtils.check4(itemStack, "\u0421\u043b\u0443\u0447\u0430\u0439\u043d\u044b\u0439") && SpecialItemUtils.check6(itemStack, "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043b\u0443\u0442\u0430: \u0421\u043b\u0443\u0447\u0430\u0439\u043d\u044b\u0439");
    }

    public static boolean check44(ItemStack itemStack) {
        return itemStack.isOf(Items.CAMPFIRE) && SpecialItemUtils.check4(itemStack, "\u041e\u0431\u044b\u0447\u043d\u044b\u0439") && SpecialItemUtils.check6(itemStack, "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043b\u0443\u0442\u0430: \u041e\u0431\u044b\u0447\u043d\u044b\u0439");
    }

    public static boolean check45(ItemStack itemStack) {
        return itemStack.isOf(Items.CAMPFIRE) && SpecialItemUtils.check4(itemStack, "\u0411\u043e\u0433\u0430\u0442\u044b\u0439") && SpecialItemUtils.check6(itemStack, "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043b\u0443\u0442\u0430: \u0411\u043e\u0433\u0430\u0442\u044b\u0439");
    }

    public static boolean check46(ItemStack itemStack) {
        return itemStack.isOf(Items.SOUL_CAMPFIRE) && SpecialItemUtils.check4(itemStack, "\u041b\u0435\u0433\u0435\u043d\u0434\u0430\u0440\u043d\u044b\u0439") && SpecialItemUtils.check6(itemStack, "\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043b\u0443\u0442\u0430: \u041b\u0435\u0433\u0435\u043d\u0434\u0430\u0440\u043d\u044b\u0439");
    }

    public static boolean check47(ItemStack itemStack) {
        return itemStack.isOf(Items.JIGSAW) && SpecialItemUtils.check4(itemStack, "\u0411\u043b\u043e\u043a \u0434\u0430\u043c\u0430\u0433\u0435\u0440") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u041d\u0430\u043d\u0435\u0441\u0435\u043d\u0438\u0435 \u0443\u0440\u043e\u043d\u0430");
    }

    public static boolean check48(ItemStack itemStack) {
        return itemStack.isOf(Items.STRUCTURE_BLOCK) && SpecialItemUtils.check4(itemStack, "1x1") && SpecialItemUtils.check6(itemStack, "(1x1)");
    }

    public static boolean check49(ItemStack itemStack) {
        return itemStack.isOf(Items.BEACON) && SpecialItemUtils.check4(itemStack, "\u041c\u0430\u044f\u043a") && SpecialItemUtils.check6(itemStack, "\u0440\u0430\u0437\u0434\u0430\u044e\u0449\u0438\u0439 \u041c\u043e\u043d\u0435\u0442\u044b");
    }

    public static boolean check50(ItemStack itemStack) {
        return itemStack.isOf(Items.SOUL_LANTERN) && SpecialItemUtils.check4(itemStack, "\u041f\u0440\u043e\u043a\u043b\u044f\u0442\u0430\u044f \u0434\u0443\u0448\u0430") && SpecialItemUtils.check6(itemStack, "\u041e\u0431\u043c\u0435\u043d\u044f\u0439 \u0434\u0443\u0448\u0438");
    }

    public static boolean check51(ItemStack itemStack) {
        return itemStack.isOf(Items.PAPER) && SpecialItemUtils.check4(itemStack, "\u0414\u0440\u0430\u043a\u043e\u043d\u0438\u0439 \u0441\u043a\u0438\u043d") && SpecialItemUtils.check6(itemStack, "\u0414\u0440\u0430\u043a\u043e\u043d\u0438\u0439 \u0441\u043a\u0438\u043d \u0432\u0437\u0430\u043c\u0435\u043d");
    }

    public static boolean check52(ItemStack itemStack) {
        return itemStack.isOf(Items.FIRE_CHARGE) && SpecialItemUtils.check4(itemStack, "\u041e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0441\u043c\u0435\u0440\u0447") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u041e\u0433\u043d\u0435\u043d\u043d\u0430\u044f \u0432\u043e\u043b\u043d\u0430");
    }

    public static boolean check53(ItemStack itemStack) {
        return itemStack.isOf(Items.SNOWBALL) && SpecialItemUtils.check4(itemStack, "\u0421\u043d\u0435\u0436\u043e\u043a \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0430") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u041b\u0435\u0434\u044f\u043d\u0430\u044f \u0441\u0444\u0435\u0440\u0430");
    }

    public static boolean check54(ItemStack itemStack) {
        return itemStack.isOf(Items.PHANTOM_MEMBRANE) && SpecialItemUtils.check4(itemStack, "\u0411\u043e\u0436\u044c\u044f \u0430\u0443\u0440\u0430") && SpecialItemUtils.check6(itemStack, "\u041a\u0430\u0441\u0442: \u0411\u043e\u0436\u0435\u0441\u0442\u0432\u0435\u043d\u043d\u0430\u044f \u0430\u0443\u0440\u0430");
    }

    public static boolean check55(ItemStack itemStack) {
        return itemStack.isOf(Items.IRON_NUGGET) && SpecialItemUtils.check4(itemStack, "\u0421\u0435\u0440\u0435\u0431\u0440\u043e");
    }

    public static boolean check56(ItemStack itemStack) {
        return itemStack.isOf(Items.GOLDEN_PICKAXE) && SpecialItemUtils.check5(itemStack, "\u0411\u043e\u0436\u044c\u0435 \u043a\u0430\u0441\u0430\u043d\u0438\u0435") && SpecialItemUtils.check6(itemStack, "\u041c\u043e\u0436\u0435\u0442 \u0434\u043e\u0431\u044b\u0442\u044c \u0441\u043f\u0430\u0432\u043d\u0435\u0440");
    }

    public static boolean check57(ItemStack itemStack) {
        return itemStack.isOf(Items.GOLDEN_PICKAXE) && SpecialItemUtils.check4(itemStack, "\u041c\u043e\u0449\u043d\u044b\u0439 \u0443\u0434\u0430\u0440") && SpecialItemUtils.check6(itemStack, "\u041c\u043e\u0436\u0435\u0442 \u0440\u0430\u0437\u0440\u0443\u0448\u0438\u0442\u044c \u0431\u0435\u0434\u0440\u043e\u043a");
    }

    public static boolean check58(ItemStack itemStack) {
        return itemStack.isOf(Items.NETHERITE_PICKAXE) && SpecialItemUtils.check4(itemStack, "\u043c\u0435\u0433\u0430-\u0431\u0443\u043b\u044c\u0434\u043e\u0437\u0435\u0440") && SpecialItemUtils.check6(itemStack, "\u0412\u0441\u043a\u0430\u043f\u044b\u0432\u0430\u0435\u0442 \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u044e");
    }

    public static boolean check59(ItemStack itemStack) {
        return itemStack.isOf(Items.ELYTRA) && SpecialItemUtils.check4(itemStack, "\u041d\u0435\u0440\u0443\u0448\u0438\u043c\u044b\u0435 \u044d\u043b\u0438\u0442\u0440\u044b") && SpecialItemUtils.check6(itemStack, "\u041d\u0435\u0440\u0443\u0448\u0438\u043c\u044b\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442");
    }

    private static boolean textureMatch(ItemStack stack, String v) {
        return SpecialItemUtils.check2(stack, v);
    }
}

