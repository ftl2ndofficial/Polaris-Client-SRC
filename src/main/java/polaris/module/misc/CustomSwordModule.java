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


import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.DataComponentTypes;

@dtp3NYrM8Z
@nGBvL
@Ml5nP
@VaQXV
@esYAbDw
public final class CustomSwordModule extends Module {
   private final ModeSetting perSword = this.register(
      new ModeSetting(
         "Для каждого меча",
         "Выбирать модель отдельно для каждого типа меча",
         false
      )
   );
   public final KeybindSetting modelGolden;
   public static final String NONE = "Нет";
   public final KeybindSetting modelWooden;
   public final KeybindSetting modelStone;
   private static final String[] MODELS = new String[]{
      "Abominable Blade",
      "Abominable Great Saber",
      "Abominable Scythe",
      "Acidic Cleaver",
      "Amethyst Shuriken",
      "Ancient Royal Great Sword",
      "Aquatic Sacred Blade",
      "Arcanethyst",
      "Ashura's Blade",
      "Awakened Lichblade",
      "Blood Edge",
      "Bloody Death",
      "Bramblethorn",
      "Brimstone Claymore",
      "Carian Knight's Sword",
      "Chrono Blade",
      "Corrupted Mythic Blade",
      "Creation Splitter",
      "Crescent Rose",
      "Cyber Katana",
      "Cyber Mantis Blade",
      "Cyber Sword",
      "Cybernetic Chainsaw Blade",
      "Cybernetic Katana",
      "Cybernetic Knife",
      "Dainsleif",
      "Dark Blade",
      "Dark Cleaver",
      "Death Knight's Dagger",
      "Death Knight's Sword",
      "Demigod's Unholy Blade",
      "Demigod's Unholy Halberd",
      "Demon Lord's Great Axe",
      "Demon Lord's Sword",
      "Demonic Blade",
      "Demonic Cleaver",
      "Divine Axe Rhitta",
      "Divine Justice",
      "Divine Punisher",
      "Divine Reaper",
      "Dragon Slaying blade",
      "Edge Of The Astral Plane",
      "Emberblade",
      "Enigma",
      "Epic Sword",
      "Estoc",
      "Fallen God's Spear",
      "Fallen God's Sword",
      "Floral Longsword",
      "Floral Sabre",
      "Forest Guardian's Glaive",
      "Frost Axe",
      "Frost Blade",
      "Frost Scythe",
      "Hearthflame",
      "Hero Sword",
      "Holy Moonlight Sword",
      "Hornet's Needle",
      "Icewhisper",
      "Jade Halberd",
      "Katana",
      "Legendary Sword",
      "Longsword",
      "Magi Scythe",
      "Masamune",
      "Mjolnir",
      "Molten Blade",
      "Molten Sword",
      "Muramasa",
      "Mystical Spellblade",
      "Mythic Blade",
      "Ocean's Rage",
      "Partisan",
      "Pharaoh's Treasure",
      "Pheonix Grace",
      "Plague Longsword",
      "Power Fuse Hammer",
      "Power Fuse Sword",
      "Requiem of the Ninth Abyss",
      "Ribbon Cleaver",
      "Righteous Relic",
      "Rivers Of Blood",
      "Royal Chakram",
      "Royal Rapier",
      "Sabre",
      "Scissor Blade",
      "Sculk Cleaver",
      "Sculk Scythe",
      "Sculk Sword",
      "Sentinel's Will",
      "Silverine Blade",
      "Soul Claws",
      "Soul Collector",
      "Soul Devourer",
      "Soul Edge",
      "Soul Harvester",
      "Soul Stealer",
      "Soulrender",
      "Star's Edge",
      "Steel Sword",
      "Stop Sign",
      "Storm Bringer",
      "Storm's Edge",
      "Sunbreak",
      "Tengen's Blade",
      "Terra Blade",
      "Thousand Demon Daggers",
      "Thunder Bringer",
      "Thunderbrand",
      "True Excalibur",
      "Vampiric Needle",
      "Wakizashi",
      "Watcher Claymore",
      "Watching Warglaive",
      "Waxweaver",
      "Whisperwind",
      "Wickpiercer",
      "Wraith Scythe",
      "Yoru"
   };
   public static CustomSwordModule instance;
   private final KeybindSetting modelAll = this.register(
      new KeybindSetting(
         "Модель (общая)",
         "Модель для всех мечей",
         "Katana",
         MODELS
      )
   );
   public final KeybindSetting modelIron;
   public final KeybindSetting modelDiamond;
   public final KeybindSetting modelNetherite;

   public CustomSwordModule() {
      super(
         "Custom Sword",
         "Заменяет визуальную модель меча в руках",
         Category.MISC
      );
      this.modelWooden = this.register(
         new KeybindSetting(
            "Деревянный меч",
            "Модель для деревянного меча",
            "Нет",
            IB9USlOvdHFL()
         )
      );
      this.modelStone = this.register(
         new KeybindSetting(
            "Каменный меч",
            "Модель для каменного меча",
            "Нет",
            IB9USlOvdHFL()
         )
      );
      this.modelIron = this.register(
         new KeybindSetting(
            "Железный меч",
            "Модель для железного меча",
            "Нет",
            IB9USlOvdHFL()
         )
      );
      this.modelGolden = this.register(
         new KeybindSetting(
            "Золотой меч",
            "Модель для золотого меча",
            "Нет",
            IB9USlOvdHFL()
         )
      );
      this.modelDiamond = this.register(
         new KeybindSetting(
            "Алмазный меч",
            "Модель для алмазного меча",
            "Katana",
            IB9USlOvdHFL()
         )
      );
      this.modelNetherite = this.register(
         new KeybindSetting(
            "Незеритовый меч",
            "Модель для незеритового меча",
            "Katana",
            IB9USlOvdHFL()
         )
      );
      this.modelAll.visibleWhen(() -> !this.perSword.getValue());
      this.modelWooden.visibleWhen(this.perSword::getValue);
      this.modelStone.visibleWhen(this.perSword::getValue);
      this.modelIron.visibleWhen(this.perSword::getValue);
      this.modelGolden.visibleWhen(this.perSword::getValue);
      this.modelDiamond.visibleWhen(this.perSword::getValue);
      this.modelNetherite.visibleWhen(this.perSword::getValue);
      instance = this;
   }

   public String NwAUZ8jh4hw(ItemStack var1) {
      if (!this.perSword.getValue()) {
         return this.modelAll.getValue();
      } else if (var1.isOf(Items.WOODEN_SWORD)) {
         return this.modelWooden.getValue();
      } else if (var1.isOf(Items.STONE_SWORD)) {
         return this.modelStone.getValue();
      } else if (var1.isOf(Items.IRON_SWORD)) {
         return this.modelIron.getValue();
      } else if (var1.isOf(Items.GOLDEN_SWORD)) {
         return this.modelGolden.getValue();
      } else if (var1.isOf(Items.DIAMOND_SWORD)) {
         return this.modelDiamond.getValue();
      } else {
         return var1.isOf(Items.NETHERITE_SWORD) ? this.modelNetherite.getValue() : this.modelAll.getValue();
      }
   }

   public ItemStack previewStack(String var1) {
      ItemStack var2 = new ItemStack(Items.NETHERITE_SWORD);
      if (var1 != null && !var1.equals("Нет")) {
         var2.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(List.of(), List.of(), List.of(var1), List.of()));
      }

      return var2;
   }

   private static String[] IB9USlOvdHFL() {
      String[] var0 = new String[MODELS.length + 1];
      var0[0] = "Нет";
      System.arraycopy(MODELS, 0, var0, 1, MODELS.length);
      return var0;
   }

   public String selectedModel() {
      return this.perSword.getValue() ? this.modelNetherite.getValue() : this.modelAll.getValue();
   }

   public static String[] models() {
      return MODELS;
   }

   @Override
   public boolean showsInModuleList() {
      return false;
   }

   public ItemStack getRenderStack(ItemStack var1) {
      if (this.isEnabled() && var1 != null && !var1.isEmpty() && var1.isIn(ItemTags.SWORDS)) {
         CustomModelDataComponent var2 = (CustomModelDataComponent)var1.get(DataComponentTypes.CUSTOM_MODEL_DATA);
         if (var2 != null && var2.strings() != null && !var2.strings().isEmpty()) {
            return var1;
         } else {
            String var3 = this.NwAUZ8jh4hw(var1);
            if (var3 != null && !var3.equals("Нет")) {
               ItemStack var4 = var1.copy();
               var4.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(List.of(), List.of(), List.of(var3), List.of()));
               return var4;
            } else {
               return var1;
            }
         }
      } else {
         return var1;
      }
   }

   public static CustomSwordModule getInstance() {
      return instance;
   }

   public void selectModel(String var1) {
      if (var1 != null && !var1.equals("Нет")) {
         this.perSword.setValue(false);
         this.modelAll.setValue(var1);
         if (!this.isEnabled()) {
            this.setEnabled(true);
         }
      }
   }

   public boolean isSelected(String var1) {
      if (var1 == null) {
         return false;
      } else {
         return !this.perSword.getValue()
            ? var1.equals(this.modelAll.getValue())
            : var1.equals(this.modelWooden.getValue())
               || var1.equals(this.modelStone.getValue())
               || var1.equals(this.modelIron.getValue())
               || var1.equals(this.modelGolden.getValue())
               || var1.equals(this.modelDiamond.getValue())
               || var1.equals(this.modelNetherite.getValue());
      }
   }
}
