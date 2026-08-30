package polaris.core;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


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
import net.minecraft.component.type.AttributeModifiersComponent.Entry;

@esYAbDw
@VaQXV
@dtp3NYrM8Z
public final class nj1mEGVkshQmM3pQ {
   public static final List<StatusEffectInstance> ITEMS_4 = List.of(
      new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1), new StatusEffectInstance(StatusEffects.INVISIBILITY, 12000, 1), new StatusEffectInstance(StatusEffects.INSTANT_HEALTH, 0, 1)
   );
   public static final List<StatusEffectInstance> ITEMS = List.of(
      new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 9),
      new StatusEffectInstance(StatusEffects.SPEED, 400, 4),
      new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 9),
      new StatusEffectInstance(StatusEffects.GLOWING, 3600, 0)
   );
   public static final List<StatusEffectInstance> ITEMS_3 = List.of(
      new StatusEffectInstance(StatusEffects.RESISTANCE, 12000, 0),
      new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 12000, 0),
      new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 1200, 2),
      new StatusEffectInstance(StatusEffects.INVISIBILITY, 18000, 0)
   );
   public static final List<StatusEffectInstance> ITEMS_7 = List.of(
      new StatusEffectInstance(StatusEffects.WEAKNESS, 1800, 1),
      new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 200, 1),
      new StatusEffectInstance(StatusEffects.WITHER, 1800, 2),
      new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 0)
   );
   public static final List<StatusEffectInstance> ITEMS_5 = List.of(
      new StatusEffectInstance(StatusEffects.STRENGTH, 1200, 3),
      new StatusEffectInstance(StatusEffects.SPEED, 6000, 2),
      new StatusEffectInstance(StatusEffects.HASTE, 1200, 0),
      new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 0, 1)
   );
   public static final List<StatusEffectInstance> ITEMS_2 = List.of(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 4), new StatusEffectInstance(StatusEffects.SLOWNESS, 600, 3));
   public static final List<StatusEffectInstance> ITEMS_6 = List.of(
      new StatusEffectInstance(StatusEffects.POISON, 1200, 1),
      new StatusEffectInstance(StatusEffects.WITHER, 1200, 1),
      new StatusEffectInstance(StatusEffects.SLOWNESS, 1800, 2),
      new StatusEffectInstance(StatusEffects.HUNGER, 1200, 4),
      new StatusEffectInstance(StatusEffects.GLOWING, 2400, 0)
   );

   public nj1mEGVkshQmM3pQ() {
   }

   public static boolean check59(ItemStack var0) {
      return var0.isOf(Items.ELYTRA)
         && GOPBTFRNd(var0, "Нерушимые элитры")
         && WoisBr(var0, "Нерушимый предмет");
   }

   public static boolean check31(ItemStack var0) {
      return var0.isOf(Items.SPLASH_POTION) && RqIqENLr(var0, ITEMS_7);
   }

   public static boolean check37(ItemStack var0) {
      return var0.isOf(Items.EXPERIENCE_BOTTLE)
         && (
            kUHfPSKBZaa(var0, "Опыт с уровнем 15")
               || kUHfPSKBZaa(var0, "15 ур")
         );
   }

   public static boolean GOPBTFRNd(ItemStack var0, String var1) {
      return var0.getName().getString().contains(var1);
   }

   public static boolean GqgdMZECC(ItemStack var0, String var1) {
      return WTrDDnba(var0, var1);
   }

   public static boolean check48(ItemStack var0) {
      return var0.isOf(Items.STRUCTURE_BLOCK)
         && GOPBTFRNd(var0, "1x1")
         && WoisBr(var0, "(1x1)");
   }

   public static boolean check16(ItemStack var0) {
      return var0.isOf(Items.PLAYER_HEAD)
         && GOPBTFRNd(var0, "Сфера Мороза")
         && WoisBr(var0, "Вечная мерзлота");
   }

   public static boolean check17(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 2.5) && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.1);
   }

   public static boolean check41(ItemStack var0) {
      return var0.isOf(Items.TNT)
         && GOPBTFRNd(var0, "WHITE")
         && WoisBr(var0, "в 10 раз сильнее");
   }

   public static boolean check11(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 1.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.1)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.1);
   }

   public static boolean check39(ItemStack var0) {
      return var0.isOf(Items.EXPERIENCE_BOTTLE)
         && (
            kUHfPSKBZaa(var0, "Опыт с уровнем 50")
               || kUHfPSKBZaa(var0, "50 ур")
         );
   }

   public static boolean WTrDDnba(ItemStack var0, String var1) {
      if (!var0.isOf(Items.PLAYER_HEAD)) {
         return false;
      }

      NbtComponent var2 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      if (var2 == null) {
         return false;
      }

      try {
         NbtCompound var3 = var2.copyNbt();
         return var3.getCompound("SkullOwner")
            .flatMap(var0x -> var0x.getCompound("Properties"))
            .flatMap(var0x -> {
               if (!var0x.contains("textures")) {
                  return Optional.empty();
               }

               NbtList var1x = var0x.getListOrEmpty("textures");
               return var1x.isEmpty() ? Optional.empty() : var1x.getCompound(0);
            })
            .flatMap(var0x -> var0x.getString("Value"))
            .map(var1::equals)
            .orElse(false);
      } catch (Exception var4) {
         return false;
      }
   }

   public static boolean check18(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 7.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, -4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.1);
   }

   public static Map<RegistryEntry<EntityAttribute>, Double> j7fLKMi4n(ItemStack var0) {
      AttributeModifiersComponent var1 = (AttributeModifiersComponent)var0.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      HashMap var2 = new HashMap();
      if (var1 == null) {
         return var2;
      }

      for (Entry var4 : var1.modifiers()) {
         EntityAttributeModifier var5 = var4.modifier();
         var2.put(var4.attribute(), var5.value());
      }

      return var2;
   }

   public static boolean check22(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 3.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR_TOUGHNESS, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 2.0);
   }

   public static boolean check43(ItemStack var0) {
      return var0.isOf(Items.CAMPFIRE)
         && GOPBTFRNd(var0, "Случайный")
         && WoisBr(var0, "Уровень лута: Случайный");
   }

   public static boolean check42(ItemStack var0) {
      return var0.isOf(Items.TNT)
         && GOPBTFRNd(var0, "BLACK")
         && WoisBr(var0, "взорвать обсидиан");
   }

   public static boolean check58(ItemStack var0) {
      return var0.isOf(Items.NETHERITE_PICKAXE)
         && GOPBTFRNd(var0, "мега-бульдозер")
         && WoisBr(var0, "Вскапывает территорию");
   }

   public static boolean check33(ItemStack var0) {
      return var0.isOf(Items.ENDER_EYE)
         && GOPBTFRNd(var0, "Дезориентация")
         && WoisBr(var0, "Чем ближе цель");
   }

   public static boolean check24(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 2.0);
   }

   public static boolean WOpSmWvsa0T(Map<RegistryEntry<EntityAttribute>, Double> var0, RegistryEntry<EntityAttribute> var1, double var2) {
      return Math.abs(var0.getOrDefault(var1, 0.0) - var2) < 1.0E-4;
   }

   public static boolean check57(ItemStack var0) {
      return var0.isOf(Items.GOLDEN_PICKAXE)
         && GOPBTFRNd(var0, "Мощный удар")
         && WoisBr(var0, "Может разрушить бедрок");
   }

   public static boolean kUHfPSKBZaa(ItemStack var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var0.getName().getString().toLowerCase(Locale.ROOT).contains(var2)) {
         return true;
      }

      LoreComponent var3 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var3 == null) {
         return false;
      }

      for (Text var5 : var3.lines()) {
         if (var5.getString().toLowerCase(Locale.ROOT).contains(var2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean check12(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.SUBMERGED_MINING_SPEED, 0.5)
         && WOpSmWvsa0T(var1, EntityAttributes.OXYGEN_BONUS, 0.5);
   }

   public static boolean check49(ItemStack var0) {
      return var0.isOf(Items.BEACON)
         && GOPBTFRNd(var0, "Маяк")
         && WoisBr(var0, "раздающий Монеты");
   }

   public static boolean check29(ItemStack var0) {
      return var0.isOf(Items.SPLASH_POTION) && RqIqENLr(var0, ITEMS_3);
   }

   public static boolean WoisBr(ItemStack var0, String var1) {
      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var2 == null) {
         return false;
      }

      for (Text var4 : var2.lines()) {
         if (var4.getString().contains(var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean check44(ItemStack var0) {
      return var0.isOf(Items.CAMPFIRE)
         && GOPBTFRNd(var0, "Обычный")
         && WoisBr(var0, "Уровень лута: Обычный");
   }

   public static boolean check8(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, -4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 1.5)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 2.5)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.07)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.13)
         && WOpSmWvsa0T(var1, EntityAttributes.GRAVITY, 0.09);
   }

   public static boolean loBBb1(ItemStack var0, String var1) {
      return var0.getName().getString().toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT));
   }

   public static boolean check40(ItemStack var0) {
      return var0.isOf(Items.EXPERIENCE_BOTTLE)
         && (
            kUHfPSKBZaa(var0, "Опыт с уровнем 45")
               || kUHfPSKBZaa(var0, "45 ур")
         );
   }

   public static boolean checkWhirlwind(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.15)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.15);
   }

   public static boolean check54(ItemStack var0) {
      return var0.isOf(Items.PHANTOM_MEMBRANE)
         && GOPBTFRNd(var0, "Божья аура")
         && WoisBr(var0, "Каст: Божественная аура");
   }

   public static boolean check14(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.LUCK, 1.0) && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 2.0) && WOpSmWvsa0T(var1, EntityAttributes.BLOCK_INTERACTION_RANGE, 1.0);
   }

   public static boolean check13(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 2.0) && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 2.0);
   }

   public static boolean check27(ItemStack var0) {
      return var0.isOf(Items.SPLASH_POTION) && RqIqENLr(var0, ITEMS);
   }

   public static boolean check20(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 5.0) && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, -4.0);
   }

   public static boolean check36(ItemStack var0) {
      return var0.isOf(Items.DRIED_KELP)
         && GOPBTFRNd(var0, "Пласт")
         && WoisBr(var0, "Каст: Нерушимая стена");
   }

   public static boolean check23(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 4.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.1)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.1)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, -3.0);
   }

   public static boolean check28(ItemStack var0) {
      return var0.isOf(Items.SPLASH_POTION)
         && (RqIqENLr(var0, ITEMS_4) || GOPBTFRNd(var0, "Святая вода"));
   }

   public static boolean check38(ItemStack var0) {
      return var0.isOf(Items.EXPERIENCE_BOTTLE)
         && (
            kUHfPSKBZaa(var0, "Опыт с уровнем 30")
               || kUHfPSKBZaa(var0, "30 ур")
         );
   }

   public static boolean check47(ItemStack var0) {
      return var0.isOf(Items.JIGSAW)
         && GOPBTFRNd(var0, "Блок дамагер")
         && WoisBr(var0, "Каст: Нанесение урона");
   }

   public static boolean check56(ItemStack var0) {
      return var0.isOf(Items.GOLDEN_PICKAXE)
         && loBBb1(var0, "Божье касание")
         && WoisBr(var0, "Может добыть спавнер");
   }

   public static boolean check21(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, -4.0);
   }

   public static boolean check25(ItemStack var0) {
      if (!var0.isOf(Items.SPLASH_POTION)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      boolean var2 = WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 12.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, 0.6)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.1);
      return var2 || RqIqENLr(var0, ITEMS_5);
   }

   public static boolean check32(ItemStack var0) {
      return var0.isOf(Items.SUGAR)
         && GOPBTFRNd(var0, "Явная пыль")
         && WoisBr(var0, "Каст: Световая вспышка");
   }

   public static boolean check15(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.JUMP_STRENGTH, -0.1)
         && WOpSmWvsa0T(var1, EntityAttributes.ATTACK_SPEED, 0.15);
   }

   public static boolean RqIqENLr(ItemStack var0, List<StatusEffectInstance> var1) {
      PotionContentsComponent var2 = (PotionContentsComponent)var0.get(DataComponentTypes.POTION_CONTENTS);
      if (var2 == null) {
         return false;
      }

      List var3 = var2.customEffects();

      for (StatusEffectInstance var5 : var1) {
         boolean var6 = false;

         for (StatusEffectInstance var8 : (List<StatusEffectInstance>)(List<?>)var3) {
            if (var8.getEffectType().equals(var5.getEffectType()) && var8.getAmplifier() == var5.getAmplifier()) {
               var6 = true;
               break;
            }
         }

         if (!var6) {
            return false;
         }
      }

      return true;
   }

   public static boolean check26(ItemStack var0) {
      if (!var0.isOf(Items.SPLASH_POTION)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 5.0) && RqIqENLr(var0, ITEMS_2);
   }

   public static boolean check52(ItemStack var0) {
      return var0.isOf(Items.FIRE_CHARGE)
         && GOPBTFRNd(var0, "Огненный смерч")
         && WoisBr(var0, "Каст: Огненная волна");
   }

   public static boolean check51(ItemStack var0) {
      return var0.isOf(Items.PAPER)
         && GOPBTFRNd(var0, "Драконий скин")
         && WoisBr(var0, "Драконий скин взамен");
   }

   public static boolean check55(ItemStack var0) {
      return var0.isOf(Items.IRON_NUGGET) && GOPBTFRNd(var0, "Серебро");
   }

   public static boolean check45(ItemStack var0) {
      return var0.isOf(Items.CAMPFIRE)
         && GOPBTFRNd(var0, "Богатый")
         && WoisBr(var0, "Уровень лута: Богатый");
   }

   public static boolean check9(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 2.5)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR_TOUGHNESS, 2.5)
         && WOpSmWvsa0T(var1, EntityAttributes.MOVEMENT_SPEED, -0.15);
   }

   public static boolean check50(ItemStack var0) {
      return var0.isOf(Items.SOUL_LANTERN)
         && GOPBTFRNd(var0, "Проклятая душа")
         && WoisBr(var0, "Обменяй души");
   }

   public static boolean check46(ItemStack var0) {
      return var0.isOf(Items.SOUL_CAMPFIRE)
         && GOPBTFRNd(var0, "Легендарный")
         && WoisBr(var0, "Уровень лута: Легендарный");
   }

   public static boolean check19(ItemStack var0) {
      if (!var0.isOf(Items.TOTEM_OF_UNDYING)) {
         return false;
      }

      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ARMOR, 1.5) && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, 1.5);
   }

   public static boolean check34(ItemStack var0) {
      return var0.isOf(Items.NETHERITE_SCRAP)
         && GOPBTFRNd(var0, "Трапка")
         && WoisBr(var0, "Каст: Нерушимая клетка");
   }

   public static boolean check10(ItemStack var0) {
      Map var1 = j7fLKMi4n(var0);
      return WOpSmWvsa0T(var1, EntityAttributes.ATTACK_DAMAGE, 6.0)
         && WOpSmWvsa0T(var1, EntityAttributes.ARMOR, -2.0)
         && WOpSmWvsa0T(var1, EntityAttributes.MAX_HEALTH, -2.0);
   }

   public static boolean check53(ItemStack var0) {
      return var0.isOf(Items.SNOWBALL)
         && GOPBTFRNd(var0, "Снежок заморозка")
         && WoisBr(var0, "Каст: Ледяная сфера");
   }

   public static String resolve2(ItemStack var0) {
      if (check17(var0)) {
         return "Талисман Демона";
      } else if (check18(var0)) {
         return "Талисман Карателя";
      } else if (check19(var0)) {
         return "Талисман Мрака";
      } else if (check20(var0)) {
         return "Талисман Ярости";
      } else if (check21(var0)) {
         return "Талисман Тирана";
      } else if (check22(var0)) {
         return "Талисман Крушителя";
      } else if (check23(var0)) {
         return "Талисман Раздора";
      } else {
         return check24(var0) ? "Талисман Сары" : "";
      }
   }

   public static boolean check35(ItemStack var0) {
      return var0.isOf(Items.TRIPWIRE_HOOK)
         && GOPBTFRNd(var0, "Отмычка к Сферам")
         && WoisBr(var0, "Открыть хранилище с Сферам");
   }

   public static boolean check30(ItemStack var0) {
      return var0.isOf(Items.SPLASH_POTION) && RqIqENLr(var0, ITEMS_6);
   }
}
