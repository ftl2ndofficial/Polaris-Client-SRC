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


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@dtp3NYrM8Z
@VaQXV
@esYAbDw
@nGBvL
public final class cnJNclGgcxmgtD {
   public static final List<psINzlTMyj4mh> ITEMS = new ArrayList<>();

   static {
      Gya8nUGXorXk(
         "Незеритовый меч",
         Items.NETHERITE_SWORD,
         1,
         true,
         true,
         C4YkizSOVcNaxbKCDC.of(Items.NETHERITE_SWORD)
      );
      Gya8nUGXorXk("Булава", Items.MACE, 1, true, true, C4YkizSOVcNaxbKCDC.of(Items.MACE));
      Gya8nUGXorXk("Трезубец", Items.TRIDENT, 1, true, true, C4YkizSOVcNaxbKCDC.of(Items.TRIDENT));
      Gya8nUGXorXk(
         "Незеритовый шлем",
         Items.NETHERITE_HELMET,
         1,
         true,
         true,
         C4YkizSOVcNaxbKCDC.of(Items.NETHERITE_HELMET)
      );
      Gya8nUGXorXk(
         "Незеритовый нагрудник",
         Items.NETHERITE_CHESTPLATE,
         1,
         true,
         true,
         C4YkizSOVcNaxbKCDC.of(Items.NETHERITE_CHESTPLATE)
      );
      Gya8nUGXorXk(
         "Незеритовые поножи",
         Items.NETHERITE_LEGGINGS,
         1,
         true,
         true,
         C4YkizSOVcNaxbKCDC.of(Items.NETHERITE_LEGGINGS)
      );
      Gya8nUGXorXk(
         "Незеритовые ботинки",
         Items.NETHERITE_BOOTS,
         1,
         true,
         true,
         C4YkizSOVcNaxbKCDC.of(Items.NETHERITE_BOOTS)
      );
      Gya8nUGXorXk("Трапка", Items.NETHERITE_SCRAP, 8, true, false, nj1mEGVkshQmM3pQ::check34);
      Gya8nUGXorXk("Явная пыль", Items.SUGAR, 12, true, false, nj1mEGVkshQmM3pQ::check32);
      Gya8nUGXorXk("Божья аура", Items.PHANTOM_MEMBRANE, 4, true, false, nj1mEGVkshQmM3pQ::check54);
      Gya8nUGXorXk("Дезориентация", Items.ENDER_EYE, 16, true, false, nj1mEGVkshQmM3pQ::check33);
      Gya8nUGXorXk(
         "Заряд ветра", Items.WIND_CHARGE, 32, true, false, C4YkizSOVcNaxbKCDC.of(Items.WIND_CHARGE)
      );
      Gya8nUGXorXk("Пласт", Items.DRIED_KELP, 16, true, false, nj1mEGVkshQmM3pQ::check36);
      Gya8nUGXorXk("Снежок заморозка", Items.SNOWBALL, 4, true, false, nj1mEGVkshQmM3pQ::check53);
      Gya8nUGXorXk("Перка", Items.ENDER_PEARL, 16, true, false, C4YkizSOVcNaxbKCDC.of(Items.ENDER_PEARL));
      Gya8nUGXorXk(
         "Тотем бессмертия",
         Items.TOTEM_OF_UNDYING,
         1,
         true,
         false,
         var0 -> var0.isOf(Items.TOTEM_OF_UNDYING) && nj1mEGVkshQmM3pQ.resolve2(var0).isEmpty()
      );
      Gya8nUGXorXk("Арбалет", Items.CROSSBOW, 1, true, false, C4YkizSOVcNaxbKCDC.of(Items.CROSSBOW));
      Gya8nUGXorXk(
         "Золотое яблоко",
         Items.GOLDEN_APPLE,
         16,
         true,
         false,
         C4YkizSOVcNaxbKCDC.of(Items.GOLDEN_APPLE)
      );
      Gya8nUGXorXk(
         "Зачарованное золотое яб",
         Items.ENCHANTED_GOLDEN_APPLE,
         8,
         true,
         false,
         C4YkizSOVcNaxbKCDC.of(Items.ENCHANTED_GOLDEN_APPLE)
      );
      Gya8nUGXorXk(
         "Золотая морковь",
         Items.GOLDEN_CARROT,
         64,
         true,
         false,
         C4YkizSOVcNaxbKCDC.of(Items.GOLDEN_CARROT)
      );
      Gya8nUGXorXk("Хорус", Items.CHORUS_FRUIT, 64, true, false, C4YkizSOVcNaxbKCDC.of(Items.CHORUS_FRUIT));
      Gya8nUGXorXk("Элитры", Items.ELYTRA, 1, true, false, C4YkizSOVcNaxbKCDC.of(Items.ELYTRA));
      Gya8nUGXorXk(
         "Фейерверк", Items.FIREWORK_ROCKET, 64, true, false, C4YkizSOVcNaxbKCDC.of(Items.FIREWORK_ROCKET)
      );
      Gya8nUGXorXk("Хлопушка", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.popper());
      Gya8nUGXorXk("Святая вода", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.holyWater());
      Gya8nUGXorXk("Зелье Гнева", Items.SPLASH_POTION, 1, true, true, C4YkizSOVcNaxbKCDC.rage());
      Gya8nUGXorXk("Зелье Палладина", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.paladin());
      Gya8nUGXorXk(
         "Зелье Ассасина", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.assassin()
      );
      Gya8nUGXorXk(
         "Зелье Радиации", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.radiation()
      );
      Gya8nUGXorXk("Снотворное", Items.SPLASH_POTION, 1, true, false, C4YkizSOVcNaxbKCDC.sleeping());
      Gya8nUGXorXk(
         "Зелье",
         Items.POTION,
         1,
         true,
         false,
         C4YkizSOVcNaxbKCDC.lore(
            Items.POTION, "скорость", "сила", "speed", "strength"
         )
      );
      Gya8nUGXorXk(
         "Зелье регенерации",
         Items.POTION,
         1,
         true,
         false,
         C4YkizSOVcNaxbKCDC.lore(Items.POTION, "регенерац")
      );
      Gya8nUGXorXk(
         "Кровавая стрела",
         Items.TIPPED_ARROW,
         32,
         true,
         false,
         C4YkizSOVcNaxbKCDC.lore(Items.TIPPED_ARROW, "кровавая")
      );
      Gya8nUGXorXk(
         "Стрела обледенения",
         Items.TIPPED_ARROW,
         64,
         false,
         false,
         C4YkizSOVcNaxbKCDC.lore(Items.TIPPED_ARROW, "обледенен")
      );
      Gya8nUGXorXk(
         "Мучительная стрела",
         Items.TIPPED_ARROW,
         64,
         false,
         false,
         C4YkizSOVcNaxbKCDC.lore(Items.TIPPED_ARROW, "мучительн")
      );
   }

   public cnJNclGgcxmgtD() {
   }

   public static void Gya8nUGXorXk(String var0, Item var1, int var2, boolean var3, boolean var4, Predicate<ItemStack> var5) {
      ITEMS.add(new psINzlTMyj4mh(var0, var1, var2, var3, var4, var5));
   }

   public static List<psINzlTMyj4mh> all() {
      return Collections.unmodifiableList(ITEMS);
   }
}
