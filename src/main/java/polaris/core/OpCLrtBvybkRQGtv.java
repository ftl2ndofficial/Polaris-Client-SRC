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
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.util.Formatting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.text.Text;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

@Ml5nP
@VaQXV
public final class OpCLrtBvybkRQGtv {
   public static final List<AuctionItem> ITEMS = new ArrayList<>();
   public static boolean built;
   public static final Set<String> SEEN_IDS = new HashSet<>();

   public OpCLrtBvybkRQGtv() {
   }

   public static Supplier<ItemStack> g14lZnGW(Item var0, String var1) {
      return () -> {
         ItemStack var2 = new ItemStack(var0);
         var2.set(DataComponentTypes.CUSTOM_NAME, Text.literal(var1).formatted(new Formatting[]{Formatting.BOLD, Formatting.DARK_RED}));
         var2.set(
            DataComponentTypes.LORE,
            new LoreComponent(
               List.of(
                  Text.literal("[★] Оригинальный предмет")
                     .formatted(Formatting.GRAY)
               )
            )
         );
         return var2;
      };
   }

   public static void XFhN13y9aetm(AuctionItem var0, Predicate<ItemStack> var1) {
      if (var0 != null && var1 != null) {
         var0.withMatch(var1);
         OonjTFf(var0);
      }
   }

   public static AuctionItem XsKLIykTCa(String var0, int var1, String... var2) {
      return ubIiEe2c(var0, AuctionCategory.FUNTIME, var1, Items.TOTEM_OF_UNDYING, var2);
   }

   public static void t5Aae0Jlqha() {
      XFhN13y9aetm(hxHW1hP("Зелье Ассасина", 25000, 3355443), nj1mEGVkshQmM3pQ::check25);
      XFhN13y9aetm(hxHW1hP("Зелье Гнева", 25000, 10040115), nj1mEGVkshQmM3pQ::check26);
      XFhN13y9aetm(hxHW1hP("Хлопушка", 20000, 16738740), nj1mEGVkshQmM3pQ::check27);
      XFhN13y9aetm(
         hxHW1hP("Святая Вода", 20000, 16777215, "Святая вода"),
         nj1mEGVkshQmM3pQ::check28
      );
      XFhN13y9aetm(hxHW1hP("Зелье Палладина", 30000, 65535), nj1mEGVkshQmM3pQ::check29);
      XFhN13y9aetm(hxHW1hP("Зелье Радиации", 25000, 3329330), nj1mEGVkshQmM3pQ::check30);
      XFhN13y9aetm(hxHW1hP("Снотворное", 20000, 4737096), nj1mEGVkshQmM3pQ::check31);
   }

   public static AuctionItem ylvTiQ02H(String var0, AuctionCategory var1, int var2, Item var3, String... var4) {
      return ubIiEe2c(var0, var1, var2, var3, var4);
   }

   public static void OonjTFf(AuctionItem var0) {
      if (var0 != null && !var0.getId().isEmpty()) {
         if (SEEN_IDS.add(var0.getId())) {
            ITEMS.add(var0);
         }
      }
   }

   public static void GKk2FpfY() {
      XFhN13y9aetm(
         OrbhcdbPS1("Шлем Крушителя", 150000, Items.NETHERITE_HELMET), U8JKqPYC4PsWdmD.krushHelmet()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Нагрудник Крушителя", 250000, Items.NETHERITE_CHESTPLATE),
         U8JKqPYC4PsWdmD.krushChestplate()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Поножи Крушителя", 200000, Items.NETHERITE_LEGGINGS),
         U8JKqPYC4PsWdmD.krushLeggings()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Ботинки Крушителя", 150000, Items.NETHERITE_BOOTS),
         U8JKqPYC4PsWdmD.krushBoots()
      );
      XFhN13y9aetm(OrbhcdbPS1("Меч Крушителя", 300000, Items.NETHERITE_SWORD), U8JKqPYC4PsWdmD.krushSword());
      XFhN13y9aetm(
         OrbhcdbPS1(
            "Булава Крушителя",
            280000,
            Items.MACE,
            "Булава"
         ),
         U8JKqPYC4PsWdmD.krushMace()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Кирка Крушителя", 200000, Items.NETHERITE_PICKAXE), U8JKqPYC4PsWdmD.krushPickaxe()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Трезубец Крушителя", 220000, Items.TRIDENT),
         U8JKqPYC4PsWdmD.krushTrident()
      );
      XFhN13y9aetm(
         OrbhcdbPS1("Арбалет Крушителя", 180000, Items.CROSSBOW),
         U8JKqPYC4PsWdmD.krushCrossbow()
      );
   }

   public static List<AuctionItem> forFunTimeFamily() {
      return all();
   }

   public static List<AuctionItem> byCategoryForServer(AuctionCategory var0, String var1) {
      return all();
   }

   public static AuctionItem JaPCEJhqmqE(String var0, AuctionCategory var1, int var2, Supplier<ItemStack> var3, String... var4) {
      return new AuctionItem(var0, var1, var2, var3, var4);
   }

   public static List<AuctionItem> byCategory(AuctionCategory var0) {
      return all();
   }

   public static AuctionItem hxHW1hP(String var0, int var1, int var2, String... var3) {
      Supplier var4 = () -> {
         ItemStack var2x = new ItemStack(Items.SPLASH_POTION);
         var2x.set(DataComponentTypes.CUSTOM_NAME, Text.literal(var0).formatted(Formatting.AQUA));
         var2x.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(var2), List.of(), Optional.empty()));
         var2x.set(DataComponentTypes.LORE, new LoreComponent(List.of(Text.literal(var0))));
         return var2x;
      };
      return new AuctionItem(var0, AuctionCategory.FUNTIME, var1, var4, var3);
   }

   public static List<AuctionItem> forHolyWorld() {
      return List.of();
   }

   public static void REPNafTA() {
      XFhN13y9aetm(
         ylvTiQ02H(
            "Отмычка к сферам",
            AuctionCategory.FUNTIME,
            50000,
            Items.TRIPWIRE_HOOK,
            "Отмычка к Сферам",
            "Отмычка"
         ),
         nj1mEGVkshQmM3pQ::check35
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Чарка",
            AuctionCategory.FUNTIME,
            25000,
            Items.ENCHANTED_GOLDEN_APPLE,
            "Зачарованное золотое яблоко"
         ),
         U8JKqPYC4PsWdmD.item(Items.ENCHANTED_GOLDEN_APPLE)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Маяк", AuctionCategory.FUNTIME, 80000, Items.BEACON),
         U8JKqPYC4PsWdmD.item(Items.BEACON)
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Модификатор полёта",
            AuctionCategory.FUNTIME,
            60000,
            Items.FEATHER,
            "Модификатор полета"
         ),
         U8JKqPYC4PsWdmD.itemAndLore(Items.FEATHER, "доступ к /fly")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Модификатор починки", AuctionCategory.FUNTIME, 60000, Items.ANVIL),
         U8JKqPYC4PsWdmD.itemAndLore(Items.ANVIL, "доступ к /fix")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Незеритовый слиток", AuctionCategory.FUNTIME, 3000, Items.NETHERITE_INGOT),
         U8JKqPYC4PsWdmD.item(Items.NETHERITE_INGOT)
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Явная Пыль",
            AuctionCategory.FUNTIME,
            15000,
            Items.SUGAR,
            "Явная пыль"
         ),
         nj1mEGVkshQmM3pQ::check32
      );
      XFhN13y9aetm(
         ylvTiQ02H("Дезориентация", AuctionCategory.FUNTIME, 15000, Items.ENDER_EYE),
         nj1mEGVkshQmM3pQ::check33
      );
      XFhN13y9aetm(
         ylvTiQ02H("Трапка", AuctionCategory.FUNTIME, 40000, Items.NETHERITE_SCRAP), nj1mEGVkshQmM3pQ::check34
      );
      XFhN13y9aetm(ylvTiQ02H("Пласт", AuctionCategory.FUNTIME, 30000, Items.DRIED_KELP), nj1mEGVkshQmM3pQ::check36);
      XFhN13y9aetm(
         ylvTiQ02H("Снежок заморозка", AuctionCategory.FUNTIME, 15000, Items.SNOWBALL),
         nj1mEGVkshQmM3pQ::check53
      );
      XFhN13y9aetm(
         ylvTiQ02H("Божья аура", AuctionCategory.FUNTIME, 20000, Items.PHANTOM_MEMBRANE), nj1mEGVkshQmM3pQ::check54
      );
      XFhN13y9aetm(
         ylvTiQ02H("Божье касание", AuctionCategory.FUNTIME, 40000, Items.GOLDEN_PICKAXE),
         nj1mEGVkshQmM3pQ::check56
      );
      XFhN13y9aetm(
         ylvTiQ02H("Мощный удар", AuctionCategory.FUNTIME, 40000, Items.GOLDEN_PICKAXE),
         nj1mEGVkshQmM3pQ::check57
      );
      XFhN13y9aetm(
         ylvTiQ02H("Блок дамагер", AuctionCategory.FUNTIME, 25000, Items.JIGSAW),
         nj1mEGVkshQmM3pQ::check47
      );
      XFhN13y9aetm(
         ylvTiQ02H("Обычный мист", AuctionCategory.FUNTIME, 10000, Items.CAMPFIRE),
         nj1mEGVkshQmM3pQ::check44
      );
      XFhN13y9aetm(
         ylvTiQ02H("Богатый мист", AuctionCategory.FUNTIME, 20000, Items.CAMPFIRE),
         nj1mEGVkshQmM3pQ::check45
      );
      XFhN13y9aetm(
         ylvTiQ02H("Легендарный мист", AuctionCategory.FUNTIME, 40000, Items.SOUL_CAMPFIRE),
         nj1mEGVkshQmM3pQ::check46
      );
      XFhN13y9aetm(
         ylvTiQ02H("Драконий скин", AuctionCategory.FUNTIME, 80000, Items.PAPER),
         nj1mEGVkshQmM3pQ::check51
      );
      XFhN13y9aetm(
         ylvTiQ02H("Неизбежный скин", AuctionCategory.FUNTIME, 80000, Items.PAPER),
         U8JKqPYC4PsWdmD.itemAndLore(Items.PAPER, "неизбежный скин")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Прогрузчик чанков [1x1]", AuctionCategory.FUNTIME, 30000, Items.STRUCTURE_BLOCK),
         nj1mEGVkshQmM3pQ::check48
      );
      XFhN13y9aetm(
         ylvTiQ02H("Прогрузчик чанков [3x3]", AuctionCategory.FUNTIME, 50000, Items.STRUCTURE_BLOCK),
         U8JKqPYC4PsWdmD.itemAndLore(Items.STRUCTURE_BLOCK, "прогружаемой области (3x3)")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Прогрузчик чанков [5x5]", AuctionCategory.FUNTIME, 80000, Items.STRUCTURE_BLOCK),
         U8JKqPYC4PsWdmD.itemAndLore(Items.STRUCTURE_BLOCK, "прогружаемой области (5x5)")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Регион 25x25", AuctionCategory.FUNTIME, 40000, Items.PAPER),
         U8JKqPYC4PsWdmD.itemAndLore(Items.PAPER, "размер: 25x25")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Аирдроп", AuctionCategory.FUNTIME, 50000, Items.CHEST),
         U8JKqPYC4PsWdmD.itemAndLore(Items.CHEST, "аирдропа")
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Ключ от кейса с Привилегиями",
            AuctionCategory.FUNTIME,
            40000,
            Items.TRIAL_KEY
         ),
         U8JKqPYC4PsWdmD.itemAndLore(Items.TRIAL_KEY, "кейса с привилегиями")
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Ключ от кейса с Токенами", AuctionCategory.FUNTIME, 40000, Items.TRIAL_KEY
         ),
         U8JKqPYC4PsWdmD.itemAndLore(Items.TRIAL_KEY, "кейса с токенами")
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Вайт",
            AuctionCategory.FUNTIME,
            25000,
            Items.TNT,
            "TNT - TIER WHITE",
            "TNT WHITE"
         ),
         nj1mEGVkshQmM3pQ::check41
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Блек",
            AuctionCategory.FUNTIME,
            40000,
            Items.TNT,
            "TNT - TIER BLACK",
            "TNT BLACK",
            "Блэк"
         ),
         nj1mEGVkshQmM3pQ::check42
      );
      XFhN13y9aetm(
         ylvTiQ02H("Элитры", AuctionCategory.FUNTIME, 50000, Items.ELYTRA),
         U8JKqPYC4PsWdmD.item(Items.ELYTRA)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Золотое яблоко", AuctionCategory.FUNTIME, 1000, Items.GOLDEN_APPLE),
         U8JKqPYC4PsWdmD.item(Items.GOLDEN_APPLE)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Спавнер", AuctionCategory.FUNTIME, 100000, Items.SPAWNER),
         U8JKqPYC4PsWdmD.item(Items.SPAWNER)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Кровавая стрела", AuctionCategory.FUNTIME, 8000, Items.TIPPED_ARROW),
         U8JKqPYC4PsWdmD.itemAndLore(Items.TIPPED_ARROW, "кровавая")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Стрела обледенения", AuctionCategory.FUNTIME, 8000, Items.TIPPED_ARROW),
         U8JKqPYC4PsWdmD.itemAndLore(Items.TIPPED_ARROW, "обледенен")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Мучительная стрела", AuctionCategory.FUNTIME, 8000, Items.TIPPED_ARROW),
         U8JKqPYC4PsWdmD.itemAndLore(Items.TIPPED_ARROW, "мучительн")
      );
      XFhN13y9aetm(
         ylvTiQ02H("Изумрудная руда", AuctionCategory.FUNTIME, 2000, Items.EMERALD_ORE),
         U8JKqPYC4PsWdmD.item(Items.EMERALD_ORE)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Голова дракона", AuctionCategory.FUNTIME, 15000, Items.DRAGON_HEAD),
         U8JKqPYC4PsWdmD.item(Items.DRAGON_HEAD)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Яйцо дракона", AuctionCategory.FUNTIME, 80000, Items.DRAGON_EGG),
         U8JKqPYC4PsWdmD.item(Items.DRAGON_EGG)
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Яйцо призыва крестьянина", AuctionCategory.FUNTIME, 20000, Items.VILLAGER_SPAWN_EGG
         ),
         U8JKqPYC4PsWdmD.item(Items.VILLAGER_SPAWN_EGG)
      );
      XFhN13y9aetm(
         ylvTiQ02H(
            "Яйцо призыва эндермена", AuctionCategory.FUNTIME, 15000, Items.ENDERMAN_SPAWN_EGG
         ),
         U8JKqPYC4PsWdmD.item(Items.ENDERMAN_SPAWN_EGG)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Отделка незеритовая", AuctionCategory.FUNTIME, 8000, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
         U8JKqPYC4PsWdmD.item(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Алмаз", AuctionCategory.FUNTIME, 500, Items.DIAMOND),
         U8JKqPYC4PsWdmD.item(Items.DIAMOND)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Звезда Незера", AuctionCategory.FUNTIME, 8000, Items.NETHER_STAR),
         U8JKqPYC4PsWdmD.item(Items.NETHER_STAR)
      );
      XFhN13y9aetm(
         ylvTiQ02H("Древние обломки", AuctionCategory.FUNTIME, 4000, Items.ANCIENT_DEBRIS),
         U8JKqPYC4PsWdmD.item(Items.ANCIENT_DEBRIS)
      );
   }

   public static void aNTiQtbta8OU() {
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Хаоса", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check8(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Сатира", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check15(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Бестии", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check11(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Ареса", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check10(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Гидры", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check12(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Икара", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check13(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Титана", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check9(var0)
      );
      XFhN13y9aetm(
         fGDWPGxVls("Сфера Эрида", 80000),
         var0 -> var0.isOf(Items.PLAYER_HEAD) && nj1mEGVkshQmM3pQ.check14(var0)
      );
   }

   public static void twih9mJVtx0() {
      XFhN13y9aetm(XsKLIykTCa("Талисман Крушителя", 150000), nj1mEGVkshQmM3pQ::check22);
      XFhN13y9aetm(XsKLIykTCa("Талисман Раздора", 100000), nj1mEGVkshQmM3pQ::check23);
      XFhN13y9aetm(XsKLIykTCa("Талисман Тирана", 100000), nj1mEGVkshQmM3pQ::check21);
      XFhN13y9aetm(XsKLIykTCa("Талисман Ярости", 100000), nj1mEGVkshQmM3pQ::check20);
      XFhN13y9aetm(XsKLIykTCa("Талисман Вихря", 100000), nj1mEGVkshQmM3pQ::checkWhirlwind);
      XFhN13y9aetm(XsKLIykTCa("Талисман Мрака", 100000), nj1mEGVkshQmM3pQ::check19);
      XFhN13y9aetm(XsKLIykTCa("Талисман Демона", 100000), nj1mEGVkshQmM3pQ::check17);
      XFhN13y9aetm(XsKLIykTCa("Талисман Карателя", 100000), nj1mEGVkshQmM3pQ::check18);
   }

   public static List<AuctionItem> forServer(String var0) {
      return all();
   }

   public static AuctionItem OrbhcdbPS1(String var0, int var1, Item var2, String... var3) {
      return JaPCEJhqmqE(var0, AuctionCategory.FUNTIME, var1, g14lZnGW(var2, var0), var3);
   }

   public static AuctionItem ubIiEe2c(String var0, AuctionCategory var1, int var2, Item var3, String... var4) {
      return new AuctionItem(var0, var1, var2, var3, var4);
   }

   public static synchronized void ZUKiM5swDYa() {
      if (!built) {
         built = true;
         SEEN_IDS.clear();
         ITEMS.clear();
         GKk2FpfY();
         aNTiQtbta8OU();
         twih9mJVtx0();
         t5Aae0Jlqha();
         REPNafTA();
      }
   }

   public static AuctionItem fGDWPGxVls(String var0, int var1) {
      return ubIiEe2c(var0, AuctionCategory.FUNTIME, var1, Items.PLAYER_HEAD, "[★] " + var0);
   }

   public static List<AuctionItem> all() {
      ZUKiM5swDYa();
      return Collections.unmodifiableList(ITEMS);
   }
}
