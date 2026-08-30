package polaris.module.misc;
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


import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import polaris.mixin.accessor.ItemCooldownInstanceAccessor;
import polaris.mixin.accessor.ItemCooldownsAccessor;

@VaQXV
@nGBvL
@esYAbDw
public final class ServerHelperModule extends Module {
   public boolean wasRightPressed;
   public boolean wasJumpPressed;
   public final ModeSetting autoShulkerSetting;
   public final ModeSetting autoRepairSetting;
   public final Aw5r9MIfAN movement;
   public static final int TRAP_MAX_UPDATES = 600;
   public boolean wasBackPressed;
   public final HoHb6zipGTKw repairWatch;
   private final Map<Item, Integer> pendingLootItems;
   public boolean keysOverridden;
   private final Map<String, lDAAlQ1wHC> itemConfig;
   public int originalSourceSlot;
   public final ModeSetting showRadiusOnHold;
   public final ListSetting boxLineColor;
   public final HoHb6zipGTKw ahSearchTimer;
   public int pendingHotbarSlot;
   public final ModeSetting autoPointSetting;
   public static final int FRIEND_COLOR = ColorUtil.rgba(85, 255, 85, 255);
   public final HoHb6zipGTKw itemTimer;
   public final BindSetting funtimeAhSearchBind;
   public final HoHb6zipGTKw shulkerWatch;
   public final ListSetting boxFillColor;
   public final List<aTx6dKWgm6HPUqoxn> keyBindings;
   public static final int FRIEND_FILL_COLOR = ColorUtil.rgba(85, 255, 85, 55);
   public ZpOTVJAWCA7SZhg actionState;
   public final HoHb6zipGTKw itemsWatch;
   public long actionTimer;
   public boolean ahSearchBindWasPressed;
   public final KeybindSetting swapMode;
   public final ModeSetting consumablesSetting;
   public boolean wasLeftPressed;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Тип сервера",
         "Позволяет выбрать тип сервера.",
         "FunTime",
         "ReallyWorld",
         "HolyWorld",
         "FunTime"
      )
   );
   public long stopMovementUntil;
   public UUID entityUUID;
   public final List<zNFFGbfCc44VxiAr> serverEvents;
   public static final long PRE_USE_STOP_DELAY_MS = 0L;
   public final List<EXR9VzbUMAzRwMCG> structures;
   public final eiWpOwQC0R5ish4 shulkerScript;
   public final ArrayDeque<String> itemQueue;
   public final eiWpOwQC0R5ish4 script;
   public boolean wasForwardPressed;
   public final ModeSetting autoLootSetting;
   public Slot pendingInventorySlot;
   public int originalSlot;
   private final Map<String, Boolean> lastKeyStates;
   public static final int TRAP_MIN_UPDATES = 50;

   public ServerHelperModule() {
      super(
         "Server Helper",
         "Помощник для серверов.",
         Category.MISC
      );
      this.swapMode = this.register(
         new KeybindSetting(
            "Режим свапа",
            "Способ свапа предметов.",
            "Legit",
            "Instant",
            "Legit"
         )
      );
      this.autoLootSetting = this.register(
         new ModeSetting(
            "Авто лут",
            "Кража лута с ботов на ивенте.",
            true
         )
      );
      this.autoShulkerSetting = this.register(
         new ModeSetting(
            "Авто шалкер",
            "Автоматически кладет лут в шалкер.",
            true
         )
      );
      this.autoRepairSetting = this.register(
         new ModeSetting(
            "Авто ремонт",
            "Авто ремонтирует броню пузырем опыта.",
            true
         )
      );
      this.consumablesSetting = this.register(
         new ModeSetting("Таймер расходников", "Таймеры трапок / стана / взрывных штук в мире.", true)
      );
      this.showRadiusOnHold = this.register(
         new ModeSetting(
            "Радиус в руке", "Показывать радиус/куб предмета, если он в руке (не по бинду).", true
         )
      );
      this.funtimeAhSearchBind = this.register(
         new BindSetting(
            "Поиск на аукционе", "Клавиша для /ah search по предмету в руке.", BGQxgKlDWAZ9mTia.NONE
         )
      );
      this.autoPointSetting = this.register(
         new ModeSetting(
            "Авто поинт",
            "Отображает информацию об ивенте.",
            true
         )
      );
      this.boxFillColor = this.register(
         new ListSetting(
            "Цвет заливки",
            "Цвет заливки бокса.",
            new Color(130, 32, 16, 40)
         )
      );
      this.boxLineColor = this.register(
         new ListSetting(
            "Цвет линий",
            "Цвет линий бокса.",
            new Color(130, 32, 16, 255)
         )
      );
      this.keyBindings = new ArrayList<>();
      this.itemConfig = new HashMap<>();
      this.lastKeyStates = new HashMap<>();
      this.itemQueue = new ArrayDeque<>();
      this.pendingLootItems = new HashMap<>();
      this.structures = new CopyOnWriteArrayList<>();
      this.serverEvents = new ArrayList<>();
      this.itemTimer = new HoHb6zipGTKw();
      this.ahSearchTimer = new HoHb6zipGTKw();
      this.itemsWatch = new HoHb6zipGTKw();
      this.shulkerWatch = new HoHb6zipGTKw();
      this.repairWatch = new HoHb6zipGTKw();
      this.script = new eiWpOwQC0R5ish4();
      this.shulkerScript = new eiWpOwQC0R5ish4();
      this.movement = new Aw5r9MIfAN();
      this.actionState = ZpOTVJAWCA7SZhg.IDLE;
      this.originalSlot = -1;
      this.originalSourceSlot = -1;
      this.pendingHotbarSlot = -1;
      this.autoLootSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
      this.autoShulkerSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
      this.autoRepairSetting.visibleWhen(() -> this.mode.is("HolyWorld"));
      this.consumablesSetting
         .visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
      this.showRadiusOnHold
         .visibleWhen(
            () -> this.mode.is("FunTime")
               || this.mode.is("HolyWorld")
               || this.mode.is("ReallyWorld")
         );
      this.funtimeAhSearchBind.visibleWhen(() -> this.mode.is("FunTime"));
      this.autoPointSetting.visibleWhen(() -> this.mode.is("FunTime"));
      this.boxFillColor
         .visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
      this.boxLineColor
         .visibleWhen(() -> this.mode.is("FunTime") || this.mode.is("HolyWorld"));
      this.hvzPtvakPh9(
         "antiflight",
         Items.FIREWORK_STAR,
         "Анти полет",
         "Клавиша анти полета.",
         () -> this.mode.is("ReallyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "expscroll",
         Items.FLOWER_BANNER_PATTERN,
         "Свиток опыта",
         "Клавиша свитка опыта.",
         () -> this.mode.is("ReallyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "dtrap",
         Items.PRISMARINE_SHARD,
         "Взрывная трапка",
         "Клавиша взрывной трапки.",
         () -> this.mode.is("HolyWorld"),
         5.0F
      );
      this.hvzPtvakPh9(
         "trap_holy",
         Items.POPPED_CHORUS_FRUIT,
         "Обычная трапка",
         "Клавиша обычной трапки.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "stan",
         Items.NETHER_STAR,
         "Стан",
         "Клавиша стана.",
         () -> this.mode.is("HolyWorld"),
         30.0F
      );
      this.hvzPtvakPh9(
         "ditem",
         Items.FIRE_CHARGE,
         "Взрывная штучка",
         "Клавиша взрывной штучки.",
         () -> this.mode.is("HolyWorld"),
         5.0F
      );
      this.hvzPtvakPh9(
         "snow",
         Items.SNOWBALL,
         "Снежок заморозка",
         "Клавиша снежка.",
         () -> this.mode.is("HolyWorld") || this.mode.is("FunTime"),
         7.0F
      );
      this.hvzPtvakPh9(
         "bojaura",
         Items.PHANTOM_MEMBRANE,
         "Божья аура",
         "Клавиша божьей ауры.",
         () -> this.mode.is("FunTime"),
         2.0F
      );
      this.hvzPtvakPh9(
         "trap",
         Items.NETHERITE_SCRAP,
         "Трапка",
         "Клавиша трапки.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "plast",
         Items.DRIED_KELP,
         "Пласт",
         "Клавиша пласта.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "sugar",
         Items.SUGAR,
         "Явная пыль",
         "Клавиша явной пыли.",
         () -> this.mode.is("FunTime"),
         10.0F
      );
      this.hvzPtvakPh9(
         "fireSwirl",
         Items.FIRE_CHARGE,
         "Огненный смерч",
         "Клавиша огненного смерча.",
         () -> this.mode.is("FunTime"),
         10.0F
      );
      this.hvzPtvakPh9(
         "disorientation",
         Items.ENDER_EYE,
         "Дезориентация",
         "Клавиша дезориентации.",
         () -> this.mode.is("FunTime"),
         10.0F
      );
      this.hvzPtvakPh9(
         "windcharge",
         Items.WIND_CHARGE,
         "Заряд ветра",
         "Клавиша заряда ветра.",
         () -> this.mode.is("FunTime"),
         10.0F
      );
      this.hvzPtvakPh9(
         "tikva",
         Items.JACK_O_LANTERN,
         "Светильник Джека",
         "Клавиша светильника Джека.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "exp",
         Items.EXPERIENCE_BOTTLE,
         "Пузырь опыта",
         "Клавиша пузыря опыта.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "shulker1",
         Items.PINK_SHULKER_BOX,
         "Рюкзак 1 уровня",
         "Клавиша рюкзака 1 уровня.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "shulker2",
         Items.BLUE_SHULKER_BOX,
         "Рюкзак 2 уровня",
         "Клавиша рюкзака 2 уровня.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "shulker3",
         Items.RED_SHULKER_BOX,
         "Рюкзак 3 уровня",
         "Клавиша рюкзака 3 уровня.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "shulker4",
         Items.PINK_SHULKER_BOX,
         "Рюкзак 4 уровня",
         "Клавиша рюкзака 4 уровня.",
         () -> this.mode.is("HolyWorld"),
         0.0F
      );
      this.hvzPtvakPh9(
         "hlopushka",
         Items.SPLASH_POTION,
         "Хлопушка",
         "Клавиша хлопушки.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "holywater",
         Items.SPLASH_POTION,
         "Святая вода",
         "Клавиша святой воды.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "gnev",
         Items.SPLASH_POTION,
         "Зелье Гнева",
         "Клавиша зелья гнева.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "paladin",
         Items.SPLASH_POTION,
         "Зелье Палладина",
         "Клавиша зелья палладина.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "assassin",
         Items.SPLASH_POTION,
         "Зелье Ассасина",
         "Клавиша зелья ассасина.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "radiation",
         Items.SPLASH_POTION,
         "Зелье Радиации",
         "Клавиша зелья радиации.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.hvzPtvakPh9(
         "snotvornoe",
         Items.SPLASH_POTION,
         "Снотворное",
         "Клавиша снотворного.",
         () -> this.mode.is("FunTime"),
         0.0F
      );
      this.RxAcQbut(
         "sugar",
         Items.SUGAR,
         "Явная пыль",
         "явная пыль",
         List.of(
            "световая вспышка",
            "радиус: 10 блоков",
            "свечение",
            "слепота"
         )
      );
      this.RxAcQbut(
         "disorientation",
         Items.ENDER_EYE,
         "Дезориентация",
         "дезориентация",
         List.of(
            "чем ближе цель, тем дольше длительность эффектов"
         )
      );
      this.RxAcQbut(
         "trap",
         Items.NETHERITE_SCRAP,
         "Трапка",
         "трапка",
         List.of(
            "нерушимая клетка",
            "длительность: 15 секунд"
         )
      );
      this.RxAcQbut(
         "plast",
         Items.DRIED_KELP,
         "Пласт",
         "пласт",
         List.of(
            "нерушимая стена",
            "вертикальный:",
            "горизонтальный:"
         )
      );
      this.RxAcQbut(
         "fireSwirl",
         Items.FIRE_CHARGE,
         "Огненный смерч",
         "огненный смерч",
         List.of(
            "огненная волна",
            "радиус: 10 блоков",
            "поджог"
         )
      );
      this.dXIfXcWA(
         "windcharge",
         Items.WIND_CHARGE,
         "Заряд ветра",
         "заряд ветра"
      );
      this.RxAcQbut(
         "snow",
         Items.SNOWBALL,
         "Снежок заморозка",
         "снежок заморозка",
         List.of(
            "ледяная сфера",
            "радиус: 7 блоков",
            "заморозка",
            "слабость"
         )
      );
      this.RxAcQbut(
         "bojaura",
         Items.PHANTOM_MEMBRANE,
         "Божья аура",
         "божья аура",
         List.of(
            "божественная аура",
            "радиус: 2 блока",
            "снятие всех эффектов",
            "невидимость"
         )
      );
      this.rF0z7SfdBtI(
         "hlopushka",
         "Хлопушка",
         "хлопушка",
         new ZylLCAGpZohWsrn(StatusEffects.SLOWNESS, 9),
         new ZylLCAGpZohWsrn(StatusEffects.SPEED, 4),
         new ZylLCAGpZohWsrn(StatusEffects.BLINDNESS, 9),
         new ZylLCAGpZohWsrn(StatusEffects.GLOWING, 0)
      );
      this.rF0z7SfdBtI(
         "holywater",
         "Святая вода",
         "святая вода",
         new ZylLCAGpZohWsrn(StatusEffects.REGENERATION, 2),
         new ZylLCAGpZohWsrn(StatusEffects.INVISIBILITY, 1),
         new ZylLCAGpZohWsrn(StatusEffects.INSTANT_HEALTH, 1)
      );
      this.rF0z7SfdBtI(
         "gnev",
         "Зелье Гнева",
         "зелье гнева",
         new ZylLCAGpZohWsrn(StatusEffects.STRENGTH, 4),
         new ZylLCAGpZohWsrn(StatusEffects.SLOWNESS, 3)
      );
      this.rF0z7SfdBtI(
         "paladin",
         "Зелье Палладина",
         "зелье палладина",
         new ZylLCAGpZohWsrn(StatusEffects.RESISTANCE, 0),
         new ZylLCAGpZohWsrn(StatusEffects.FIRE_RESISTANCE, 0),
         new ZylLCAGpZohWsrn(StatusEffects.INVISIBILITY, 0),
         new ZylLCAGpZohWsrn(StatusEffects.HEALTH_BOOST, 2)
      );
      this.rF0z7SfdBtI(
         "assassin",
         "Зелье Ассасина",
         "зелье ассасина",
         new ZylLCAGpZohWsrn(StatusEffects.STRENGTH, 3),
         new ZylLCAGpZohWsrn(StatusEffects.SPEED, 2),
         new ZylLCAGpZohWsrn(StatusEffects.HASTE, 0),
         new ZylLCAGpZohWsrn(StatusEffects.INSTANT_DAMAGE, 1)
      );
      this.rF0z7SfdBtI(
         "radiation",
         "Зелье Радиации",
         "зелье радиации",
         new ZylLCAGpZohWsrn(StatusEffects.POISON, 1),
         new ZylLCAGpZohWsrn(StatusEffects.WITHER, 1),
         new ZylLCAGpZohWsrn(StatusEffects.SLOWNESS, 2),
         new ZylLCAGpZohWsrn(StatusEffects.HUNGER, 4),
         new ZylLCAGpZohWsrn(StatusEffects.GLOWING, 0)
      );
      this.rF0z7SfdBtI(
         "snotvornoe",
         "Снотворное",
         "снотворное",
         new ZylLCAGpZohWsrn(StatusEffects.WEAKNESS, 1),
         new ZylLCAGpZohWsrn(StatusEffects.MINING_FATIGUE, 1),
         new ZylLCAGpZohWsrn(StatusEffects.WITHER, 2),
         new ZylLCAGpZohWsrn(StatusEffects.BLINDNESS, 0)
      );
      this.dXIfXcWA(
         "antiflight",
         Items.FIREWORK_STAR,
         "Анти полет",
         "анти полет"
      );
      this.dXIfXcWA(
         "expscroll",
         Items.FLOWER_BANNER_PATTERN,
         "Свиток опыта",
         "свиток опыта"
      );
      this.dXIfXcWA(
         "dtrap",
         Items.PRISMARINE_SHARD,
         "Взрывная трапка",
         "взрывная трапка"
      );
      this.dXIfXcWA(
         "trap_holy",
         Items.POPPED_CHORUS_FRUIT,
         "Обычная трапка",
         "трапка"
      );
      this.dXIfXcWA("stan", Items.NETHER_STAR, "Стан", "стан");
      this.dXIfXcWA(
         "ditem",
         Items.FIRE_CHARGE,
         "Взрывная штучка",
         "взрывная"
      );
      this.dXIfXcWA(
         "tikva",
         Items.JACK_O_LANTERN,
         "Светильник Джека",
         "светильник джека"
      );
      this.dXIfXcWA(
         "exp",
         Items.EXPERIENCE_BOTTLE,
         "Пузырь опыта",
         "пузырь опыта"
      );
      this.dXIfXcWA(
         "shulker1",
         Items.PINK_SHULKER_BOX,
         "Рюкзак 1 уровня",
         "рюкзак (i уровень)"
      );
      this.dXIfXcWA(
         "shulker2",
         Items.BLUE_SHULKER_BOX,
         "Рюкзак 2 уровня",
         "рюкзак (ii уровень)"
      );
      this.dXIfXcWA(
         "shulker3",
         Items.RED_SHULKER_BOX,
         "Рюкзак 3 уровня",
         "рюкзак (iii уровень)"
      );
      this.dXIfXcWA(
         "shulker4",
         Items.PINK_SHULKER_BOX,
         "Рюкзак 4 уровня",
         "рюкзак (iv уровень)"
      );
   }

   public void hvzPtvakPh9(String var1, Item var2, String var3, String var4, BooleanSupplier var5, float var6) {
      BindSetting var7 = this.register(new BindSetting(var3, var4, BGQxgKlDWAZ9mTia.NONE));
      var7.visibleWhen(var5);
      this.keyBindings.add(new aTx6dKWgm6HPUqoxn(var1, var2, var7, var6));
      this.lastKeyStates.put(var1, false);
   }

   public boolean oFV5OVVxV4MK(Map<BlockPos, BlockState> var1, BlockPos var2) {
      int var3 = 0;

      for (BlockPos var5 : sMogy9Rf9lD8m.getCube(var2, 2.0F)) {
         if (Vec3d.ofCenter(var5).distanceTo(Vec3d.ofCenter(var2)) < 2.0) {
            BlockState var6 = (BlockState)var1.get(var5);
            if (var6 != null && !var6.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var2.up(2).north().east())
            && !var5.equals(var2.up(2).north().west())
            && !var5.equals(var2.up(2).south().east())
            && !var5.equals(var2.up(2).south().west())) {
            BlockState var7 = (BlockState)var1.get(var5);
            if (var7 == null || var7.isAir()) {
               var3++;
            }
         }

         if (var3 > 1) {
            return false;
         }
      }

      return true;
   }

   public String dPLdesWwMjvS(double var1) {
      return this.SWetJzt8L(Math.max(0.0, var1)) + "с";
   }

   public void TH0bB9pobC() {
      this.lastKeyStates.replaceAll((var0, var1) -> false);
      this.itemQueue.clear();
      this.ahSearchBindWasPressed = false;
   }

   public String tlC6YgcXTC(Text var1) {
      return var1 == null ? "" : this.HbOReWjQLY(var1.getString());
   }

   public void jCCqjtkU4IOc(Slot var1) {
      int var2 = mc.player.getInventory().getSelectedSlot();
      int var3 = xAMMaal5bV.getMenuSlotId(var1);
      boolean var4 = var3 >= 36 && var3 < 45;
      if (var4) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(var3 - 36);
      } else {
         KZapcWnjSNNlJ.click(var3, var2, SlotActionType.SWAP);
      }

      sMogy9Rf9lD8m.interactItem(Hand.MAIN_HAND);
      this.shulkerScript
         .cleanup()
         .addTickStep(0, () -> this.o4QDMf32Q(var3, var2, var4), () -> mc.player.currentScreenHandler instanceof GenericContainerScreenHandler && mc.currentScreen != null);
   }

   public void Cac0ZudLSp(String var1) {
      KONRIsT2NnpPYhyL.addNotification(var1, Dzg3oSMhlqpSx3MlZy.INFO);
   }

   public void hcdIur3bQxmQ() {
      if (this.actionState == ZpOTVJAWCA7SZhg.IDLE && !this.itemQueue.isEmpty() && this.itemTimer.finished(0.0)) {
         String var1 = this.itemQueue.poll();
         lDAAlQ1wHC var2 = this.itemConfig.get(var1);
         if (var2 != null) {
            Slot var3 = this.A1DxjH(var2);
            if (var3 == null) {
               this.bfISbDN(var2);
               this.itemTimer.reset();
            } else if (mc.player.getItemCooldownManager().isCoolingDown(var3.getStack())) {
               this.uIIXQO(var2, var3.getStack());
               this.itemTimer.reset();
            } else {
               this.RsxAhZ9n(var2);
               this.fUVQqDChIxY(var3);
               this.itemTimer.reset();
            }
         }
      }
   }

   public void tTIB0N20(DrawContext var1, List<String> var2, Vec3d var3) {
      int var4 = (int)var3.y;

      for (String var6 : var2) {
         var1.drawText(mc.textRenderer, var6, (int)var3.x - mc.textRenderer.getWidth(var6) / 2, var4, -1, true);
         var4 += 10;
      }
   }

   public Slot mxnWVRx(aTx6dKWgm6HPUqoxn var1) {
      lDAAlQ1wHC var2 = this.itemConfig.get(var1.key);
      Slot var3 = var2 == null ? null : this.A1DxjH(var2);
      return var3 != null ? var3 : KZapcWnjSNNlJ.findSlot(var1x -> var1x.hasStack() && var1x.getStack().getItem() == var1.item);
   }

   public boolean irEfjqNvv2q(Map<BlockPos, BlockState> var1, BlockPos var2) {
      int var3 = 0;

      for (BlockPos var5 : sMogy9Rf9lD8m.getCube(var2, 3.0F)) {
         if (Math.abs(var5.getX() - var2.getX()) <= 2
            && Math.abs(var5.getY() - var2.getY()) <= 2
            && Math.abs(var5.getZ() - var2.getZ()) <= 2) {
            BlockState var7 = (BlockState)var1.get(var5);
            if (var7 != null && !var7.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var2.up(3))) {
            BlockState var6 = (BlockState)var1.get(var5);
            if (var6 == null || var6.isAir()) {
               var3++;
            }
         }

         if (var3 > 1) {
            return false;
         }
      }

      return true;
   }

   public boolean lWStCqkgas8(ItemStack var1, aTx6dKWgm6HPUqoxn var2, lDAAlQ1wHC var3) {
      if (var1 == null || var1.isEmpty() || var2 == null) {
         return false;
      }

      if (this.IcvvmwDHTCZ(var1, var2, var3)) {
         return true;
      }

      Item var4 = var3 != null ? var3.item : var2.item;
      return var1.getItem() != var4 ? false : var3 == null || var3.effectRequirements == null || var3.effectRequirements.isEmpty();
   }

   public void rF0z7SfdBtI(String var1, String var2, String var3, ZylLCAGpZohWsrn... var4) {
      this.itemConfig.put(var1, new lDAAlQ1wHC(Items.SPLASH_POTION, var2, var3, true, null, List.of(var4)));
   }

   public boolean nvDLNpDx7wD(ItemStack var1, String var2) {
      if (var2 != null && !var2.isEmpty()) {
         String var3 = this.tlC6YgcXTC(var1.getName());
         if (var3.contains(var2.toLowerCase(Locale.ROOT))) {
            return true;
         }

         List var4 = this.xQLBjaQLbZI(var1);
         return var4.isEmpty() ? false : String.join(" ", var4).contains(var2.toLowerCase(Locale.ROOT));
      } else {
         return false;
      }
   }

   public Slot cnV9ZbXhFi(int var1) {
      return var1 >= 0 && mc.player != null && mc.player.currentScreenHandler != null && var1 < mc.player.currentScreenHandler.slots.size()
         ? mc.player.currentScreenHandler.getSlot(var1)
         : null;
   }

   public void TpCl3RuNd(Text var1) {
      String var2 = var1.toString();
      String var3 = var1.getString();
      String var4 = this.DBYEdtdc(var3, "||| [", "] ");
      if (var4 != null) {
         String var5 = this.DBYEdtdc(var2, "value='/gps ", "'");
         String var6 = this.DBYEdtdc(var3, "Уровень лута: ", "\\n ║");
         String var7 = this.DBYEdtdc(var3, "Призван игроком: ", "\\n ║");
         if (var5 != null) {
            String[] var8 = var5.split(" ");
            if (var8.length >= 3) {
               try {
                  Vec3d var9 = Vec3d.ofCenter(new BlockPos(Integer.parseInt(var8[0]), Integer.parseInt(var8[1]), Integer.parseInt(var8[2])));
                  switch (var4) {
                     case "Мистический сундук":
                        this.v8m2AKa(var4, var6, var7, var9, "overworld", 300, 0);
                        break;
                     case "Вулкан":
                        this.v8m2AKa(var4, var6, var7, var9, "overworld", 300, 120);
                        break;
                     case "Метеоритный дождь":
                     case "Маяк убийца":
                     case "Мистический Алтарь":
                        this.v8m2AKa(var4, var6, var7, var9, "overworld", 360, 0);
                        break;
                     case "Загадочный маяк":
                        this.v8m2AKa(var4, var6, var7, var9, "overworld", 60, 180);
                  }
               } catch (NumberFormatException var12) {
               }
            }
         } else {
            switch (var4) {
               case "Сундук смерти":
                  this.v8m2AKa(var4, var6, var7, Vec3d.ofCenter(new BlockPos(-155, 64, 205)), "lobby", 300, 0);
                  break;
               case "Адская резня":
                  this.v8m2AKa(var4, var6, var7, Vec3d.ofCenter(new BlockPos(48, 87, 73)), "lobby", 180, 120);
            }
         }
      }
   }

   public String npxaeETkqb() {
      return mc.world == null ? "unknown" : mc.world.getRegistryKey().getValue().getPath();
   }

   @F2Bz9ynN4nZas
   public void qkSunFtd(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null && mc.getWindow() != null && mc.currentScreen == null) {
         int var2 = !this.mode.is("FunTime") && !this.mode.is("HolyWorld")
            ? -8249328
            : this.boxLineColor.getValue().getRGB();
         int var3 = !this.mode.is("FunTime") && !this.mode.is("HolyWorld")
            ? 679616528
            : this.boxFillColor.getValue().getRGB();
         BlockPos var4 = mc.player.getBlockPos();
         Vec3d var5 = lg2iJxzWMkOQ8.interpolate(
               new Vec3d(mc.player.lastX, mc.player.lastY, mc.player.lastZ), mc.player.getEntityPos()
            )
            .subtract(Vec3d.of(var4));

         for (aTx6dKWgm6HPUqoxn var7 : this.keyBindings) {
            if (var7.setting.isVisible() && this.WKtVBp3AskF(var7)) {
               switch (var7.setting.getName()) {
                  case "Трапка":
                  case "Обычная трапка":
                     this.L7QnkCKmhTKB(var4, var5, 1.99F, var2, var3);
                     break;
                  case "Дезориентация":
                  case "Огненный смерч":
                  case "Явная пыль":
                     U40czXlVcs.drawRadiusCircle(lg2iJxzWMkOQ8.interpolate(mc.player), var7.distance, this.FPbEpv(var7.distance) ? FRIEND_COLOR : var2);
                     break;
                  case "Взрывная штучка":
                     U40czXlVcs.drawRadiusCircle(lg2iJxzWMkOQ8.interpolate(mc.player), 5.0F, this.FPbEpv(5.0F) ? FRIEND_COLOR : var2);
                     break;
                  case "Пласт":
                     U40czXlVcs.drawPlastShape(var4, var5, var2, var3);
                     break;
                  case "Взрывная трапка":
                     this.L7QnkCKmhTKB(var4, var5, 3.99F, var2, var3);
                     break;
                  case "Стан":
                     this.L7QnkCKmhTKB(var4, var5, 15.01F, var2, var3);
                     break;
                  case "Снежок заморозка":
                     U40czXlVcs.drawRadiusCircle(
                        lg2iJxzWMkOQ8.interpolate(mc.player),
                        var7.distance > 0.0F ? var7.distance : 7.0F,
                        this.FPbEpv(var7.distance > 0.0F ? var7.distance : 7.0F) ? FRIEND_COLOR : var2
                     );
                     break;
                  case "Божья аура":
                     U40czXlVcs.drawRadiusCircle(lg2iJxzWMkOQ8.interpolate(mc.player), 2.0F, this.FPbEpv(2.0F) ? FRIEND_COLOR : var2);
                     break;
                  default:
                     if (var7.distance > 0.0F) {
                        U40czXlVcs.drawRadiusCircle(lg2iJxzWMkOQ8.interpolate(mc.player), var7.distance, this.FPbEpv(var7.distance) ? FRIEND_COLOR : var2);
                     }
               }
            }
         }
      }
   }

   public boolean IcvvmwDHTCZ(ItemStack var1, aTx6dKWgm6HPUqoxn var2, lDAAlQ1wHC var3) {
      if (var1 == null || var1.isEmpty() || var2 == null) {
         return false;
      }

      if (var3 == null) {
         return var1.getItem() == var2.item;
      }

      if (var1.getItem() != var3.item) {
         return false;
      }

      if (this.mode.is("FunTime") && var3.funTimeOnly) {
         if (var3.effectRequirements != null && !var3.effectRequirements.isEmpty() && this.CNeyYm(var1, var3.effectRequirements)) {
            return true;
         }

         if (var3.loreKeywords != null && !var3.loreKeywords.isEmpty() && this.ySevVjo(var1, var3.loreKeywords)) {
            return true;
         }
      }

      return this.nvDLNpDx7wD(var1, var3.nameFallback);
   }

   public void uIIXQO(lDAAlQ1wHC var1, ItemStack var2) {
      this.MCCK0seAz(this.Q2nAhUPEw(var1) + " будет доступен через " + this.LJB9Nif9kmh(this.q8jFoC(var2)));
   }

   public void riHKd2pqBO(String var1, lDAAlQ1wHC var2, Slot var3) {
      if (var2 != null && mc.player != null) {
         if (var3 == null) {
            this.bfISbDN(var2);
         } else {
            ItemStack var4 = var3.getStack();
            if (mc.player.getItemCooldownManager().isCoolingDown(var4)) {
               this.uIIXQO(var2, var4);
            } else {
               if (!this.itemQueue.contains(var1)) {
                  this.itemQueue.add(var1);
               }
            }
         }
      }
   }

   public void L7QnkCKmhTKB(BlockPos var1, Vec3d var2, float var3, int var4, int var5) {
      Box var6 = new Box(var1.up()).offset(var2).expand(var3);
      boolean var7 = mc.world
         .getPlayers()
         .stream()
         .anyMatch(var1x -> var1x != mc.player && !XLOymh3OITXWHWZBBe.isFriend(var1x) && var6.intersects(var1x.getBoundingBox()));
      if (var7) {
         U40czXlVcs.drawBoxWithCrossFull(var6, FRIEND_COLOR, FRIEND_FILL_COLOR, 2.0F);
      } else {
         U40czXlVcs.drawBoxWithCrossFull(var6, var4, var5, 2.0F);
      }
   }

   public void o4QDMf32Q(int var1, int var2, boolean var3) {
      if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler var4) {
         HashMap var12 = new HashMap();
         int var6 = var4.getRows() * 9;

         for (int var7 = var6; var7 < var4.slots.size(); var7++) {
            Slot var8 = (Slot)var4.slots.get(var7);
            if (var8.hasStack()) {
               Item var9 = var8.getStack().getItem();
               int var10 = ((int)this.pendingLootItems.getOrDefault(var9, 0)) - ((int)var12.getOrDefault(var9, 0));
               if (var10 > 0) {
                  int var11 = Math.min(var8.getStack().getCount(), var10);
                  KZapcWnjSNNlJ.click(var7, 0, SlotActionType.QUICK_MOVE);
                  var12.merge(var9, var11, (a, b) -> (int)a + (int)b);
               }
            }
         }

         for (Map.Entry var14 : ((Map<?,?>)var12).entrySet()) {
            int var15 = this.pendingLootItems.getOrDefault(var14.getKey(), 0) - (Integer)var14.getValue();
            if (var15 <= 0) {
               this.pendingLootItems.remove(var14.getKey());
            } else {
               this.pendingLootItems.put((Item)var14.getKey(), var15);
            }
         }

         KZapcWnjSNNlJ.closeScreen();
         if (!var3) {
            KZapcWnjSNNlJ.click(var1, var2, SlotActionType.SWAP);
         }

         KZapcWnjSNNlJ.syncSelectedHotbarSlot(var2);
         this.shulkerWatch.reset();
      }
   }

   public String Q2nAhUPEw(lDAAlQ1wHC var1) {
      return var1 != null && var1.displayName != null && !var1.displayName.isBlank() ? var1.displayName : "Item";
   }

   public String HbOReWjQLY(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var2 = new StringBuilder(var1.length());
         boolean var3 = false;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            if (var3) {
               var3 = false;
            } else if (var5 == 167) {
               var3 = true;
            } else if (var5 != 194) {
               var2.append(var5 == 160 ? ' ' : Character.toLowerCase(var5));
            }
         }

         return var2.toString().trim();
      } else {
         return "";
      }
   }

   public void MCCK0seAz(String var1) {
      KONRIsT2NnpPYhyL.addNotification(var1, Dzg3oSMhlqpSx3MlZy.INFO);
   }

   public int nACo7jHPQH(int var1) {
      return var1 >= 36 ? var1 - 36 : var1;
   }

   @F2Bz9ynN4nZas
   public void QLG9galf(Render3DEvent var1) {
      if (mc.player != null && mc.world != null) {
         if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME) {
            if (this.consumablesSetting.isVisible() && !this.consumablesSetting.getValue()) {
            }

            DrawContext var2 = var1.getGraphics();
            if (this.consumablesSetting.isVisible() && this.consumablesSetting.getValue()) {
               for (EXR9VzbUMAzRwMCG var4 : this.structures) {
                  if (var4.anarchy == buxJI5KPIcLGo.getAnarchyMode() && this.UHvBh5vis9(var4.world)) {
                     Vec3d var5 = this.PIVKiJZ8(var4.vec);
                     if (var5 != null) {
                        double var6 = (var4.time - System.currentTimeMillis()) / 1000.0;
                        if (!(var6 <= 0.0)) {
                           double var8 = Math.max(1.0, (var4.time - var4.start) / 1000.0);
                           this.QV8dvur(var2, var4.item, (float)var5.x, (float)var5.y, var6, var6 / var8);
                        }
                     }
                  }
               }
            }

            for (zNFFGbfCc44VxiAr var12 : this.serverEvents) {
               if (var12.anarchy == buxJI5KPIcLGo.getAnarchyMode() && this.UHvBh5vis9(var12.world)) {
                  Vec3d var13 = this.PIVKiJZ8(var12.vec);
                  if (var13 != null) {
                     double var14 = (var12.timeOpen - System.currentTimeMillis()) / 1000.0;
                     double var15 = (var12.timeEnd - System.currentTimeMillis()) / 1000.0;
                     ArrayList var10 = new ArrayList();
                     var10.add(
                        var12.name
                           + " ["
                           + this.SWetJzt8L(
                              mc.player.squaredDistanceTo(var12.vec.x, var12.vec.y, var12.vec.z) <= 0.0
                                 ? 0.0
                                 : Math.sqrt(mc.player.squaredDistanceTo(var12.vec.x, var12.vec.y, var12.vec.z))
                           )
                           + "m]"
                     );
                     if (var12.owner != null) {
                        var10.add("Призван: " + var12.owner);
                     }

                     var10.add(
                        var14 > 0.0
                           ? "До начала: " + this.dPLdesWwMjvS(var14)
                           : (var15 > 0.0 ? "До конца: " + this.dPLdesWwMjvS(var15) : "Конец ивента")
                     );
                     if (var12.lvl != null) {
                        var10.add(var12.lvl);
                     }

                     this.tTIB0N20(var2, var10, var13);
                  }
               }
            }

            if (this.entityUUID != null) {
               sMogy9Rf9lD8m.streamEntities()
                  .filter(var1x -> var1x.getUuid().equals(this.entityUUID))
                  .findFirst()
                  .ifPresent(
                     var2x -> {
                        Vec3d var3 = this.PIVKiJZ8(Vec3d.ofCenter(var2x.getBlockPos().down()));
                        if (var3 != null) {
                           String var4x = !this.itemsWatch.finished(200.0)
                              ? "Можно забрать"
                              : (
                                 !this.itemsWatch.finished(20000.0)
                                    ? this.dPLdesWwMjvS(20.0 - this.itemsWatch.elapsedTime() / 1000.0)
                                    : "Скоро"
                              );
                           int var5x = mc.player.distanceTo(var2x) < 5.0F ? FRIEND_COLOR : -43691;
                           var2.drawText(
                              mc.textRenderer, var4x, (int)var3.x - mc.textRenderer.getWidth(var4x) / 2, (int)var3.y, var5x, true
                           );
                        }
                     }
                  );
            }
         }
      }
   }

   public void QV8dvur(DrawContext var1, Item var2, float var3, float var4, double var5, double var7) {
      String var9 = this.dPLdesWwMjvS(var5);
      boolean var10 = var5 < 3.0;
      boolean var11 = var5 < 1.5;
      GuiRenderUtil.beginFrame(var1);
      float var12 = 18.0F;
      float var13 = 8.0F;
      float var14 = 4.0F;
      float var15 = 6.0F;
      float var16 = 11.0F;
      float var17 = GuiRenderUtil.textWidth(FontFamily.INTER_BOLD, var9, var16);
      float var18 = 22.0F;
      float var19 = var18 * 0.5F;
      float var20 = 2.4F;
      float var21 = var13 + var18 + var15 + var17 + var13 + 2.0F;
      float var22 = Math.max(var18 + var14 * 2.0F, 30.0F);
      float var23 = var3 - var21 * 0.5F;
      float var24 = var4 - var22 * 0.5F;
      float var25 = var22 * 0.5F;
      int var26 = ColorUtil.rgba(255, 80, 80, 255);
      int var27 = ColorUtil.rgba(255, 190, 80, 255);
      int var28 = ColorUtil.rgba(100, 220, 160, 255);
      int var29;
      if (var11) {
         var29 = var26;
      } else if (var10) {
         var29 = var27;
      } else {
         var29 = var7 > 0.5 ? var28 : var27;
      }

      if (var10) {
         float var30 = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / (var11 ? 80.0 : 140.0));

         for (int var31 = 4; var31 >= 1; var31--) {
            float var32 = var31 * 2.5F;
            int var33 = Math.round(30.0F * var30 / var31);
            GuiRenderUtil.rect(var23 - var32, var24 - var32, var21 + var32 * 2.0F, var22 + var32 * 2.0F, var25 + var32, ColorUtil.withAlpha(var29, var33));
         }
      }

      GuiRenderUtil.rect(
         var23,
         var24,
         var21,
         var22,
         var25,
         ColorUtil.rgba(18, 18, 24, 240),
         ColorUtil.rgba(18, 18, 24, 240),
         ColorUtil.rgba(8, 8, 14, 248),
         ColorUtil.rgba(8, 8, 14, 248)
      );
      GuiRenderUtil.outline(var23, var24, var21, var22, var25, 1.0F, ColorUtil.withAlpha(var29, 140));
      float var39 = var25 * 0.7F;
      GuiRenderUtil.rect(var23 + var39, var24 + 0.5F, var21 - var39 * 2.0F, 0.8F, 0.4F, ColorUtil.rgba(255, 255, 255, 40));
      float var40 = var23 + var13 + var19;
      float var41 = var24 + var22 * 0.5F;
      float var42 = (float)Math.max(0.0, Math.min(1.0, var7));
      this.ODJhTzOuK(var40, var41, var19, var20, 0.0F, 360.0F, ColorUtil.rgba(255, 255, 255, 30));
      if (var42 > 0.005F) {
         this.ODJhTzOuK(var40, var41, var19, var20, 90.0F, 90.0F - var42 * 360.0F, ColorUtil.withAlpha(var29, 230));
      }

      float var34 = var25 * 0.5F;
      float var35 = Math.max(0.0F, var21 - var34 * 2.0F);
      float var36 = var35 * var42;
      GuiRenderUtil.rect(var23 + var34, var24 + var22 - 3.2F, var35, 2.2F, 1.1F, ColorUtil.rgba(255, 255, 255, 18));
      if (var36 > 0.5F) {
         GuiRenderUtil.rect(
            var23 + var34,
            var24 + var22 - 3.2F,
            var36,
            2.2F,
            1.1F,
            ColorUtil.withAlpha(var29, 220),
            ColorUtil.withAlpha(var29, 140),
            ColorUtil.withAlpha(var29, 140),
            ColorUtil.withAlpha(var29, 220)
         );
      }

      int var37;
      if (var11) {
         float var38 = (float)Math.sin(System.currentTimeMillis() / 100.0);
         var37 = var38 > 0.0F ? var26 : ColorUtil.rgba(255, 255, 255, 255);
      } else if (var10) {
         var37 = var26;
      } else {
         var37 = ColorUtil.rgba(240, 242, 250, 255);
      }

      GuiRenderUtil.text(FontFamily.INTER_BOLD, var9, var23 + var13 + var18 + var15, var24 + (var22 - var16) * 0.5F - 0.5F, var16, var37);
      GuiRenderUtil.flush();
      var1.drawItem(var2.getDefaultStack(), Math.round(var40 - 8.0F), Math.round(var41 - 8.0F));
   }

   public String LJB9Nif9kmh(int var1) {
      if (var1 < 0) {
         return "?";
      }

      int var2 = Math.max(1, (int)Math.ceil(var1 / 20.0));
      int var3 = var2 / 60;
      int var4 = var2 % 60;
      return var3 > 0 ? var3 + ":" + String.format(Locale.US, "%02d", var4) : var2 + "s";
   }

   public void bfISbDN(lDAAlQ1wHC var1) {
      this.MCCK0seAz(this.Q2nAhUPEw(var1) + " не найден");
   }

   public void dXIfXcWA(String var1, Item var2, String var3, String var4) {
      this.itemConfig.put(var1, new lDAAlQ1wHC(var2, var3, var4, false, null, null));
   }

   public String SWetJzt8L(double var1) {
      return String.format(Locale.US, "%.1f", var1).replace(".0", "");
   }

   public boolean ySevVjo(ItemStack var1, List<String> var2) {
      if (var2 != null && !var2.isEmpty()) {
         String var3 = String.join(" ", this.xQLBjaQLbZI(var1));
         if (var3.isEmpty()) {
            return false;
         }

         int var4 = 0;

         for (String var6 : var2) {
            if (var3.contains(var6.toLowerCase(Locale.ROOT))) {
               var4++;
            }
         }

         return var4 >= Math.min(2, var2.size());
      } else {
         return false;
      }
   }

   public void fakwb6b1() {
      int var1 = 0;

      while (this.actionState != ZpOTVJAWCA7SZhg.IDLE && var1++ < 4) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.actionTimer < 0L) {
            return;
         }

         switch (this.actionState) {
            case WAIT_BEFORE_SWAP:
               if (this.nNTKs1(this.originalSourceSlot)) {
                  this.pendingHotbarSlot = this.nACo7jHPQH(this.originalSourceSlot);
                  KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.pendingHotbarSlot);
               } else {
                  this.pendingInventorySlot = this.cnV9ZbXhFi(this.originalSourceSlot);
                  this.LxlfSrx(this.pendingInventorySlot);
               }

               this.actionState = ZpOTVJAWCA7SZhg.WAIT_BEFORE_USE;
               this.actionTimer = var2;
               this.stopMovementUntil = this.actionTimer + 0L;
               break;
            case WAIT_BEFORE_RESTORE:
               if (this.nNTKs1(this.originalSourceSlot)) {
                  this.pendingHotbarSlot = this.nACo7jHPQH(this.originalSourceSlot);
                  KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.pendingHotbarSlot);
               } else {
                  this.pendingInventorySlot = this.cnV9ZbXhFi(this.originalSourceSlot);
                  if (this.pendingInventorySlot == null) {
                     this.rnURTNMyH();
                     this.pYGGfsmHy();
                     return;
                  }

                  this.LxlfSrx(this.pendingInventorySlot);
               }

               this.PTmoFdHEP();
               this.actionState = ZpOTVJAWCA7SZhg.WAIT_BEFORE_RESTORE;
               this.actionTimer = var2;
               this.stopMovementUntil = this.actionTimer + 0L;
               break;
            case IDLE:
               if (this.pendingInventorySlot != null) {
                  this.PxWiZyS5n(this.pendingInventorySlot);
               } else if (this.pendingHotbarSlot != -1) {
                  this.xwvNgRG3orx(this.pendingHotbarSlot);
               }

               this.rnURTNMyH();
               this.pYGGfsmHy();
               break;
            default:
               return;
         }

         if (!this.swapMode.is("Instant")) {
            return;
         }
      }
   }

   public void RxAcQbut(String var1, Item var2, String var3, String var4, List<String> var5) {
      this.itemConfig.put(var1, new lDAAlQ1wHC(var2, var3, var4, true, var5, null));
   }

   public void rE2RxnR2io95() {
      this.itemQueue.clear();
      this.pendingLootItems.clear();
      this.lastKeyStates.replaceAll((var0, var1) -> false);
      this.structures.clear();
      this.serverEvents.clear();
      this.script.cleanup();
      this.shulkerScript.cleanup();
      this.itemTimer.reset();
      this.ahSearchTimer.reset();
      this.itemsWatch.reset();
      this.shulkerWatch.reset();
      this.repairWatch.reset();
      this.pYGGfsmHy();
      this.ahSearchBindWasPressed = false;
      this.entityUUID = null;
      this.movement.reset();
   }

   public void rnURTNMyH() {
      if (this.keysOverridden) {
         mc.options.forwardKey.setPressed(this.wasForwardPressed);
         mc.options.backKey.setPressed(this.wasBackPressed);
         mc.options.leftKey.setPressed(this.wasLeftPressed);
         mc.options.rightKey.setPressed(this.wasRightPressed);
         mc.options.jumpKey.setPressed(this.wasJumpPressed);
         this.keysOverridden = false;
         this.movement.reset();
      }
   }

   public void L7hgg2cR(String var1) {
      if (var1 != null
         && var1.contains("Повторно активировать")
         && var1.contains("Пузырь опыта")) {
         String var2 = this.DBYEdtdc(var1, "через ", " секунд");
         if (var2 != null && !var2.isEmpty()) {
            try {
               int var3 = Integer.parseInt(var2) * 20;
               mc.player.getItemCooldownManager().set(Items.EXPERIENCE_BOTTLE.getDefaultStack(), var3);
            } catch (NumberFormatException var4) {
            }
         }
      }
   }

   public void gMvB9d3QzATx(Item var1, Vec3d var2, double var3) {
      for (EXR9VzbUMAzRwMCG var6 : this.structures) {
         if (var6.item == var1 && var6.vec.squaredDistanceTo(var2) < 1.0 && var6.time > System.currentTimeMillis()) {
            return;
         }

         if (var6.vec.equals(var2)) {
            return;
         }
      }

      if (this.structures.size() > 64) {
         this.structures.remove(0);
      }

      this.structures.add(new EXR9VzbUMAzRwMCG(var1, var2, this.npxaeETkqb(), buxJI5KPIcLGo.getAnarchyMode(), var3, System.currentTimeMillis()));
   }

   @Override
   public void onDisable() {
      if (this.keysOverridden) {
         mc.options.forwardKey.setPressed(false);
         mc.options.backKey.setPressed(false);
         mc.options.leftKey.setPressed(false);
         mc.options.rightKey.setPressed(false);
         mc.options.jumpKey.setPressed(false);
      }

      this.rE2RxnR2io95();
   }

   public void axaHSj() {
      if (mc.player != null && mc.currentScreen == null && this.mode.is("FunTime")) {
         BGQxgKlDWAZ9mTia var1 = this.funtimeAhSearchBind.getValue();
         boolean var2 = var1 != null && mc.getWindow() != null && var1.isDown(mc.getWindow().getHandle());
         if (!var2) {
            this.ahSearchBindWasPressed = false;
         } else if (!this.ahSearchBindWasPressed && this.ahSearchTimer.finished(700.0)) {
            ItemStack var3 = mc.player.getMainHandStack();
            if (!var3.isEmpty() && mc.player.networkHandler != null) {
               String var4 = this.tlC6YgcXTC(var3.getName())
                  .replaceAll("[^\\p{L}\\p{N}\\s]", " ")
                  .replaceAll("\\s+", " ")
                  .trim();
               if (!var4.isEmpty()) {
                  mc.player.networkHandler.sendChatCommand("ah search " + var4);
               }
            }

            this.ahSearchBindWasPressed = true;
            this.ahSearchTimer.reset();
         }
      }
   }

   public int q8jFoC(ItemStack var1) {
      if (mc.player != null && var1 != null && !var1.isEmpty()) {
         ItemCooldownManager var2 = mc.player.getItemCooldownManager();

         try {
            Identifier var3 = var2.getGroup(var1);
            Map var4 = ((ItemCooldownsAccessor)var2).cataclysm$getCooldowns();
            if (var4.get(var3) instanceof ItemCooldownInstanceAccessor var6) {
               return Math.max(0, var6.cataclysm$getEndTime() - ((ItemCooldownsAccessor)var2).cataclysm$getTickCount());
            }
         } catch (RuntimeException var7) {
         }

         float var8 = var2.getCooldownProgress(var1, 0.0F);
         return var8 <= 0.0F ? -1 : Math.max(1, Math.round(var8 * 20.0F));
      } else {
         return -1;
      }
   }

   public boolean WKtVBp3AskF(aTx6dKWgm6HPUqoxn var1) {
      if (this.showRadiusOnHold.getValue() && this.bo48vWS(var1)) {
         return true;
      }

      long var2 = mc.getWindow() != null ? mc.getWindow().getHandle() : 0L;
      return var1.setting.getValue().isBound() && var1.setting.getValue().isDown(var2) && this.mxnWVRx(var1) != null;
   }

   public void PTmoFdHEP() {
      if (mc.player != null && mc.interactionManager != null) {
         mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
         mc.player.swingHand(Hand.MAIN_HAND);
      }
   }

   public String DBYEdtdc(String var1, String var2, String var3) {
      if (var1 != null && var2 != null && var3 != null) {
         int var4 = var1.indexOf(var2);
         if (var4 == -1) {
            return null;
         }

         var4 += var2.length();
         int var5 = var1.indexOf(var3, var4);
         return var5 == -1 ? null : var1.substring(var4, var5);
      } else {
         return null;
      }
   }

   public boolean bo48vWS(aTx6dKWgm6HPUqoxn var1) {
      if (mc.player == null) {
         return false;
      }

      lDAAlQ1wHC var2 = this.itemConfig.get(var1.key);
      return this.lWStCqkgas8(mc.player.getMainHandStack(), var1, var2) || this.lWStCqkgas8(mc.player.getOffHandStack(), var1, var2);
   }

   public List<zRmdZYzp54Liiv> getHudBinds(float var1) {
      if (mc.player != null && mc.world != null) {
         ArrayList var2 = new ArrayList();

         for (aTx6dKWgm6HPUqoxn var4 : this.keyBindings) {
            if (var4.setting.isVisible() && var4.setting.getValue().isBound()) {
               lDAAlQ1wHC var5 = this.itemConfig.get(var4.key);
               Slot var6 = this.mxnWVRx(var4);
               ItemStack var7 = var6 == null ? var4.item.getDefaultStack() : var6.getStack().copy();
               int var8 = this.SZqz7Pe(var4, var5);
               float var9 = !var7.isEmpty() && mc.player.getItemCooldownManager().isCoolingDown(var7) ? mc.player.getItemCooldownManager().getCooldownProgress(var7, var1) : 0.0F;
               String var10 = var5 == null ? var7.getName().getString() : var5.displayName;
               var2.add(new zRmdZYzp54Liiv(var4.key, var4.item, var4.setting, var7, var8, var9, var10));
            }
         }

         return var2;
      } else {
         return List.of();
      }
   }

   public void EPOfsXlr3() {
      if (mc.getWindow() != null) {
         long var1 = mc.getWindow().getHandle();

         for (aTx6dKWgm6HPUqoxn var4 : this.keyBindings) {
            if (var4.setting.isVisible()) {
               boolean var5 = var4.setting.getValue().isDown(var1);
               boolean var6 = this.lastKeyStates.getOrDefault(var4.key, false);
               if (var5 && !var6) {
                  lDAAlQ1wHC var7 = this.itemConfig.get(var4.key);
                  Slot var8 = var7 == null ? null : this.A1DxjH(var7);
                  this.riHKd2pqBO(var4.key, var7, var8);
               }

               this.lastKeyStates.put(var4.key, var5);
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void icLApjMnvi(YTg1JxEMt7 var1) {
      if (var1.isReceive() && mc.player != null && mc.world != null) {
         if (var1.getPacket() instanceof ItemPickupAnimationS2CPacket var2
            && this.autoShulkerSetting.isVisible()
            && this.autoShulkerSetting.getValue()
            && var2.getCollectorEntityId() == mc.player.getId()
            && mc.world.getEntityById(var2.getEntityId()) instanceof ItemEntity var4) {
            ItemStack var5 = var4.getStack();
            if (var5.get(DataComponentTypes.CONTAINER) == null) {
               this.pendingLootItems.merge(var5.getItem(), Math.max(1, var5.getCount()), Integer::sum);
               this.shulkerWatch.reset();
            }
         }

         if (var1.getPacket() instanceof ChunkDeltaUpdateS2CPacket var8 && this.consumablesSetting.isVisible() && this.consumablesSetting.getValue()) {
            HashMap var15 = new HashMap();
            var8.visitUpdates((var1x, var2x) -> var15.put(var1x.toImmutable(), var2x));
            int var22 = var15.size();
            if (var22 >= 50 && var22 <= 600) {
               var8.visitUpdates((var2x, var3) -> {
                  Vec3d var4x = Vec3d.ofCenter(var2x);
                  if (this.oFV5OVVxV4MK(var15, var2x.up(2))) {
                     this.gMvB9d3QzATx(Items.NETHERITE_SCRAP, var4x, System.currentTimeMillis() + 15000L);
                  } else if (this.irEfjqNvv2q(var15, var2x.up(3))) {
                     this.gMvB9d3QzATx(Items.NETHERITE_SCRAP, var4x, System.currentTimeMillis() + 30000L);
                  }
               });
            }
         }

         if (this.consumablesSetting.isVisible()
            && this.consumablesSetting.getValue()
            && (this.mode.is("HolyWorld") || this.mode.is("FunTime"))
            && var1.getPacket() instanceof PlaySoundS2CPacket var9) {
            try {
               String var17 = ((SoundEvent)var9.getSound().value()).id().getPath();
               if ("block.beacon.deactivate".equals(var17) || var9.getSound().value() == SoundEvents.BLOCK_BEACON_DEACTIVATE) {
                  this.gMvB9d3QzATx(
                     Items.NETHER_STAR, new Vec3d(var9.getX(), var9.getY(), var9.getZ()), System.currentTimeMillis() + 15000L
                  );
               }

               if ("entity.generic.explode".equals(var17) || "entity.tnt.primed".equals(var17)) {
                  this.gMvB9d3QzATx(
                     Items.FIRE_CHARGE, new Vec3d(var9.getX(), var9.getY(), var9.getZ()), System.currentTimeMillis() + 8000L
                  );
               }
            } catch (Throwable var7) {
            }
         }

         if (this.consumablesSetting.isVisible()
            && this.consumablesSetting.getValue()
            && (this.mode.is("HolyWorld") || this.mode.is("FunTime"))
            && var1.getPacket() instanceof ParticleS2CPacket var10) {
            try {
               ParticleType var19 = var10.getParameters().getType();
               Vec3d var23 = new Vec3d(
                  Math.floor(var10.getX()) + 0.5, Math.floor(var10.getY()) + 0.5, Math.floor(var10.getZ()) + 0.5
               );
               if (var19 == ParticleTypes.SOUL_FIRE_FLAME || var19 == ParticleTypes.FLAME || var19 == ParticleTypes.SMOKE) {
                  this.gMvB9d3QzATx(Items.PRISMARINE_SHARD, var23, System.currentTimeMillis() + 11000L);
               }

               if (var19 == ParticleTypes.EXPLOSION || var19 == ParticleTypes.EXPLOSION_EMITTER) {
                  this.gMvB9d3QzATx(Items.FIRE_CHARGE, var23, System.currentTimeMillis() + 8000L);
               }

               if (var19 == ParticleTypes.SNOWFLAKE || var19 == ParticleTypes.ITEM_SNOWBALL) {
                  this.gMvB9d3QzATx(Items.SNOWBALL, var23, System.currentTimeMillis() + 10000L);
               }

               if (var19 == ParticleTypes.SONIC_BOOM || var19 == ParticleTypes.FLASH) {
                  this.gMvB9d3QzATx(Items.NETHER_STAR, var23, System.currentTimeMillis() + 15000L);
               }
            } catch (Throwable var6) {
            }
         }

         if (var1.getPacket() instanceof GameMessageS2CPacket var11) {
            if (this.autoPointSetting.isVisible() && this.autoPointSetting.getValue()) {
               this.TpCl3RuNd(var11.content());
            }

            this.L7hgg2cR(var11.content().getString());
         }

         if (var1.getPacket() instanceof OpenScreenS2CPacket var12 && var12.getName().getString().contains("Рюкзак")) {
            this.shulkerWatch.reset();
         }
      }
   }

   public boolean nNTKs1(int var1) {
      return var1 >= 0 && var1 < 9 || var1 >= 36 && var1 < 45;
   }

   public void PxWiZyS5n(Slot var1) {
      if (var1 != null && this.originalSlot != -1) {
         KZapcWnjSNNlJ.click(xAMMaal5bV.getMenuSlotId(var1), this.originalSlot, SlotActionType.SWAP);
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.originalSlot);
      }
   }

   public List<nImT2ugdNVjv8s> getHudEvents() {
      if (mc.player != null && mc.world != null) {
         ArrayList var1 = new ArrayList();

         for (zNFFGbfCc44VxiAr var3 : this.serverEvents) {
            if (var3.anarchy == buxJI5KPIcLGo.getAnarchyMode() && this.UHvBh5vis9(var3.world)) {
               double var4 = (var3.timeOpen - System.currentTimeMillis()) / 1000.0;
               double var6 = (var3.timeEnd - System.currentTimeMillis()) / 1000.0;
               String var8 = var4 > 0.0
                  ? "Start " + this.dPLdesWwMjvS(var4)
                  : (var6 > 0.0 ? "End " + this.dPLdesWwMjvS(var6) : "Done");
               double var9 = Math.sqrt(mc.player.squaredDistanceTo(var3.vec.x, var3.vec.y, var3.vec.z));
               var1.add(new nImT2ugdNVjv8s(var3.name, var3.lvl, var3.owner, var8, var9));
            }
         }

         return var1;
      } else {
         return List.of();
      }
   }

   public void pYGGfsmHy() {
      this.actionState = ZpOTVJAWCA7SZhg.IDLE;
      this.originalSlot = -1;
      this.originalSourceSlot = -1;
      this.pendingInventorySlot = null;
      this.pendingHotbarSlot = -1;
      this.actionTimer = 0L;
      this.stopMovementUntil = 0L;
      this.keysOverridden = false;
   }

   @F2Bz9ynN4nZas
   public void yNQlCkbH3r5W(Gx3VqTGaVlt var1) {
      if (var1.isPre() && mc.player != null && mc.world != null) {
         if (mc.currentScreen != null) {
            this.TH0bB9pobC();
         } else {
            long var2 = System.currentTimeMillis();
            if (var2 < this.stopMovementUntil || this.keysOverridden && this.actionState != ZpOTVJAWCA7SZhg.IDLE) {
               this.Jr3xS4();
            }

            this.EPOfsXlr3();
            this.axaHSj();
            if (this.actionState != ZpOTVJAWCA7SZhg.IDLE) {
               this.fakwb6b1();
            }

            this.hcdIur3bQxmQ();
            this.gDizpcZCpk();
         }
      }
   }

   public boolean CNeyYm(ItemStack var1, List<ZylLCAGpZohWsrn> var2) {
      if (var2 != null && !var2.isEmpty()) {
         if (var1.getItem() != Items.SPLASH_POTION && var1.getItem() != Items.LINGERING_POTION) {
            return false;
         }

         PotionContentsComponent var3 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
         if (var3 == null) {
            return false;
         }

         int var4 = 0;

         for (ZylLCAGpZohWsrn var6 : var2) {
            for (StatusEffectInstance var8 : var3.customEffects()) {
               if (var8.getEffectType().equals(var6.effect) && var8.getAmplifier() >= var6.minAmplifier) {
                  var4++;
                  break;
               }
            }

            if (var4 < var2.size()) {
               for (StatusEffectInstance var10 : var3.getEffects()) {
                  if (var10.getEffectType().equals(var6.effect) && var10.getAmplifier() >= var6.minAmplifier) {
                     var4++;
                     break;
                  }
               }
            }
         }

         return var4 >= Math.min(2, var2.size());
      } else {
         return false;
      }
   }

   public void xwvNgRG3orx(int var1) {
      if (var1 != this.originalSlot) {
         KZapcWnjSNNlJ.syncSelectedHotbarSlot(this.originalSlot);
      }
   }

   public void RsxAhZ9n(lDAAlQ1wHC var1) {
      this.Cac0ZudLSp(this.Q2nAhUPEw(var1) + " использована");
   }

   public void ODJhTzOuK(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      byte var8 = 48;
      float var9;
      if (var5 <= var6) {
         var9 = (var6 - var5) / var8;
      } else {
         var9 = -(var5 - var6) / var8;
      }

      float var10 = var4 * 0.5F;

      for (int var11 = 0; var11 < var8; var11++) {
         float var12 = (float)Math.toRadians(var5 + var9 * var11);
         float var13 = (float)Math.toRadians(var5 + var9 * (var11 + 1));
         float var14 = var1 + (float)Math.cos(var12) * var3;
         float var15 = var2 - (float)Math.sin(var12) * var3;
         float var16 = var1 + (float)Math.cos(var13) * var3;
         float var17 = var2 - (float)Math.sin(var13) * var3;
         float var18 = var16 - var14;
         float var19 = var17 - var15;
         float var20 = (float)Math.sqrt(var18 * var18 + var19 * var19);
         if (!(var20 < 0.001F)) {
            float var21 = -var19 / var20 * var10;
            float var22 = var18 / var20 * var10;
            GuiRenderUtil.rect(
               Math.min(var14 + var21, var16 + var21) - 0.5F,
               Math.min(var15 + var22, var17 + var22) - 0.5F,
               Math.abs(var18) + var4,
               Math.abs(var19) + var4,
               0.0F,
               var7
            );
         }
      }
   }

   public void gDizpcZCpk() {
      if (this.autoRepairSetting.isVisible()
         && this.autoRepairSetting.getValue()
         && this.actionState == ZpOTVJAWCA7SZhg.IDLE
         && this.repairWatch.every(5000.0)
         && List.of(
               mc.player.getEquippedStack(EquipmentSlot.FEET),
               mc.player.getEquippedStack(EquipmentSlot.LEGS),
               mc.player.getEquippedStack(EquipmentSlot.CHEST),
               mc.player.getEquippedStack(EquipmentSlot.HEAD)
            )
            .stream()
            .anyMatch(this::wzPjfkjzHqjo)) {
         lDAAlQ1wHC var1 = this.itemConfig.get("exp");
         Slot var2 = var1 == null ? null : this.A1DxjH(var1);
         if (var2 != null && !mc.player.getItemCooldownManager().isCoolingDown(var2.getStack())) {
            this.fUVQqDChIxY(var2);
         }
      }

      if (this.autoShulkerSetting.isVisible()
         && this.autoShulkerSetting.getValue()
         && mc.currentScreen == null
         && !this.pendingLootItems.isEmpty()
         && this.shulkerScript.isFinished()
         && this.shulkerWatch.finished(300.0)) {
         Slot var3 = KZapcWnjSNNlJ.findSlot(var0 -> var0.hasStack() && var0.getStack().get(DataComponentTypes.CONTAINER) != null);
         if (var3 != null) {
            this.jCCqjtkU4IOc(var3);
         }
      }

      if (this.autoLootSetting.isVisible() && this.autoLootSetting.getValue()) {
         sMogy9Rf9lD8m.streamEntities()
            .filter(MerchantEntity.class::isInstance)
            .map(MerchantEntity.class::cast)
            .filter(var0 -> !var0.getMainHandStack().isEmpty() || !var0.getOffHandStack().isEmpty())
            .filter(var0 -> mc.player.distanceTo(var0) <= 6.0F)
            .findFirst()
            .ifPresent(var1x -> {
               this.itemsWatch.reset();
               this.entityUUID = var1x.getUuid();
               sMogy9Rf9lD8m.interactEntity(var1x);
            });
      }

      this.script.cleanupIfFinished().update();
      this.shulkerScript.cleanupIfFinished().update();
      this.structures.removeIf(var0 -> var0.time <= System.currentTimeMillis());
      this.serverEvents.removeIf(var0 -> var0.timeEnd + 90000.0 <= System.currentTimeMillis());
   }

   public void LxlfSrx(Slot var1) {
      if (var1 != null && this.originalSlot != -1) {
         KZapcWnjSNNlJ.click(xAMMaal5bV.getMenuSlotId(var1), this.originalSlot, SlotActionType.SWAP);
      }
   }

   @Override
   public void onEnable() {
      this.rE2RxnR2io95();
   }

   public void Jr3xS4() {
      mc.options.forwardKey.setPressed(false);
      mc.options.backKey.setPressed(false);
      mc.options.leftKey.setPressed(false);
      mc.options.rightKey.setPressed(false);
      mc.options.jumpKey.setPressed(false);
      if (mc.player.isSprinting()) {
         mc.player.setSprinting(false);
      }

      mc.options.sprintKey.setPressed(false);
   }

   public boolean UHvBh5vis9(String var1) {
      String var2 = this.npxaeETkqb();
      return var1.equals(var2) || "lobby".equals(var1) && "overworld".equals(var2);
   }

   public Vec3d PIVKiJZ8(Vec3d var1) {
      if (mc.getWindow() == null) {
         return null;
      }

      Matrix4f var2 = new Matrix4f(U40czXlVcs.lastProjMat).mul(U40czXlVcs.lastModMat);
      Vec3d var3 = U40czXlVcs.lastCameraPos;
      Vector4f var4 = var2.transform(
         new Vector4f((float)(var1.x - var3.x), (float)(var1.y - var3.y), (float)(var1.z - var3.z), 1.0F)
      );
      if (Float.isFinite(var4.w) && !(var4.w <= 0.01F)) {
         float var5 = var4.x / var4.w;
         float var6 = var4.y / var4.w;
         float var7 = var4.z / var4.w;
         if (!Float.isFinite(var5) || !Float.isFinite(var6) || !Float.isFinite(var7)) {
            return null;
         } else if (!(var7 < -1.0F) && !(var7 > 1.0F)) {
            int var8 = mc.getWindow().getScaledWidth();
            int var9 = mc.getWindow().getScaledHeight();
            double var10 = (var5 * 0.5 + 0.5) * var8;
            double var12 = (1.0 - (var6 * 0.5 + 0.5)) * var9;
            return !(var10 < -32.0) && !(var10 > var8 + 32.0) && !(var12 < -32.0) && !(var12 > var9 + 32.0) ? new Vec3d(var10, var12, var7) : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public int SZqz7Pe(aTx6dKWgm6HPUqoxn var1, lDAAlQ1wHC var2) {
      if (var1 != null && mc.player != null) {
         int var3 = 0;

         for (int var4 = 0; var4 < mc.player.getInventory().size(); var4++) {
            ItemStack var5 = mc.player.getInventory().getStack(var4);
            if (!var5.isEmpty() && this.IcvvmwDHTCZ(var5, var1, var2)) {
               var3 += var5.getCount();
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   public boolean wzPjfkjzHqjo(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.isDamageable()) {
         if ((double)var1.getDamage() / var1.getMaxDamage() < 0.94) {
            return false;
         }

         try {
            Reference var2 = mc.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.MENDING);
            return EnchantmentHelper.getLevel(var2, var1) > 0;
         } catch (Throwable var3) {
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean FPbEpv(float var1) {
      if (var1 == 0.0F) {
         return true;
      }

      for (PlayerEntity var3 : mc.world.getPlayers()) {
         if (var3 != mc.player && !XLOymh3OITXWHWZBBe.isFriend(var3) && mc.player.distanceTo(var3) <= var1) {
            return true;
         }
      }

      return false;
   }

   public Slot A1DxjH(lDAAlQ1wHC var1) {
      if (var1 == null) {
         return null;
      }

      if (this.mode.is("FunTime") && var1.funTimeOnly) {
         if (var1.effectRequirements != null && !var1.effectRequirements.isEmpty()) {
            Slot var2 = KZapcWnjSNNlJ.findSlot(
               var2x -> var2x.hasStack() && var2x.getStack().getItem() == var1.item && this.CNeyYm(var2x.getStack(), var1.effectRequirements)
            );
            if (var2 != null) {
               return var2;
            }
         }

         if (var1.loreKeywords != null && !var1.loreKeywords.isEmpty()) {
            Slot var3 = KZapcWnjSNNlJ.findSlot(
               var2x -> var2x.hasStack() && var2x.getStack().getItem() == var1.item && this.ySevVjo(var2x.getStack(), var1.loreKeywords)
            );
            if (var3 != null) {
               return var3;
            }
         }
      }

      return KZapcWnjSNNlJ.findSlot(
         var2x -> var2x.hasStack() && var2x.getStack().getItem() == var1.item && this.nvDLNpDx7wD(var2x.getStack(), var1.nameFallback)
      );
   }

   public List<String> xQLBjaQLbZI(ItemStack var1) {
      ArrayList var2 = new ArrayList();
      if (var1 != null && !var1.isEmpty()) {
         try {
            LoreComponent var3 = (LoreComponent)var1.get(DataComponentTypes.LORE);
            if (var3 != null) {
               for (Text var5 : var3.lines()) {
                  String var6 = this.tlC6YgcXTC(var5);
                  if (!var6.isEmpty()) {
                     var2.add(var6);
                  }
               }
            }
         } catch (Throwable var7) {
         }

         return var2;
      } else {
         return var2;
      }
   }

   public void v8m2AKa(String var1, String var2, String var3, Vec3d var4, String var5, int var6, int var7) {
      for (zNFFGbfCc44VxiAr var9 : this.serverEvents) {
         if (var9.vec.equals(var4)) {
            return;
         }
      }

      long var12 = System.currentTimeMillis() + var6 * 1000L;
      long var10 = var12 + var7 * 1000L;
      this.serverEvents.add(new zNFFGbfCc44VxiAr(var1, var2, var3, var4, var5, buxJI5KPIcLGo.getAnarchyMode(), var12, var10));
   }

   public void fUVQqDChIxY(Slot var1) {
      if (var1 != null) {
         this.originalSlot = mc.player.getInventory().getSelectedSlot();
         this.originalSourceSlot = xAMMaal5bV.getMenuSlotId(var1);
         this.wasForwardPressed = mc.options.forwardKey.isPressed();
         this.wasBackPressed = mc.options.backKey.isPressed();
         this.wasLeftPressed = mc.options.leftKey.isPressed();
         this.wasRightPressed = mc.options.rightKey.isPressed();
         this.wasJumpPressed = mc.options.jumpKey.isPressed();
         this.keysOverridden = true;
         this.movement.saveState();
         this.movement.block();
         this.Jr3xS4();
         this.actionState = ZpOTVJAWCA7SZhg.WAIT_BEFORE_USE;
         this.actionTimer = System.currentTimeMillis();
         this.stopMovementUntil = this.actionTimer + 0L;
      }
   }
}
