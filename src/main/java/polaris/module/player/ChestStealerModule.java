package polaris.module.player;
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
import java.util.Map;
import java.util.Set;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;

@VaQXV
@Ml5nP
@nGBvL
public final class ChestStealerModule extends Module {
   public int stopTicksRemaining;
   public boolean chestSessionActive;
   public final KeybindSetting mode;
   public final BooleanSetting defaultWhitelist;
   public final BooleanSetting ftWardenWhitelist;
   public final ModeSetting whitelistEnabled;
   private final HoHb6zipGTKw lootWatch = new HoHb6zipGTKw();
   private static final String[] LOOT_ITEMS = new String[]{
      "Totem",
      "Netherite Helmet",
      "Netherite Chestplate",
      "Netherite Leggings",
      "Netherite Boots",
      "Netherite Sword",
      "Netherite Pickaxe",
      "Enchanted Golden Apple",
      "Player Head",
      "Shulker Box",
      "Netherite Ingot",
      "Dragon Head",
      "Elytra",
      "Snowball",
      "Splash Potion",
      "Tripwire Hook",
      "Netherite Scrap",
      "Beacon",
      "Villager Spawn Egg"
   };
   private final Map<Item, String> itemNames = new HashMap<>();
   public static final int STOP_BEFORE_LOOT_TICKS = 2;
   public final StringSetting delay;

   public ChestStealerModule() {
      super(
         "Chest Stealer", "Automatically loots chests.", Category.PLAYER
      );
      this.mode = this.register(
         new KeybindSetting(
            "Mode",
            "Chest looting mode.",
            "Default",
            "Default",
            "FT Warden"
         )
      );
      this.delay = this.register(
         new StringSetting("Delay", "Delay between slots.", 100.0, 0.0, 1000.0, 10.0)
      );
      this.whitelistEnabled = this.register(
         new ModeSetting("Whitelist", "Loot only selected items.", false)
      );
      this.defaultWhitelist = this.register(
         new BooleanSetting("Default Loot", "Selected Default loot.", LOOT_ITEMS)
      );
      this.ftWardenWhitelist = this.register(
         new BooleanSetting("FT Warden Loot", "Selected FT Warden loot.", LOOT_ITEMS)
      );
      this.delay.visibleWhen(() -> this.mode.is("Default"));
      this.defaultWhitelist.visibleWhen(() -> this.whitelistEnabled.getValue() && this.mode.is("Default"));
      this.ftWardenWhitelist.visibleWhen(() -> this.whitelistEnabled.getValue() && this.mode.is("FT Warden"));
      this.c0E9XT();
   }

   public void dB8QNgZpdI(GenericContainerScreenHandler var1) {
      int var2 = var1.getRows() * 9;

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         if (var4.hasStack() && this.Kxi7LhkhDd(var4.getStack())) {
            xAMMaal5bV.clickSlot(var3, 0, SlotActionType.QUICK_MOVE, true);
            break;
         }
      }

      this.jMGfhv(var1);
   }

   public boolean Kxi7LhkhDd(ItemStack var1) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (!this.whitelistEnabled.getValue()) {
         return true;
      } else {
         Set var2 = this.vjhnnIH().getValue();
         if (var2 != null && !var2.isEmpty()) {
            String var3 = this.xuLGJnl2yoG(var1);
            return var3 != null && var2.contains(var3);
         } else {
            return true;
         }
      }
   }

   @F2Bz9ynN4nZas
   public void R2lDcWnWEbD(x5k0diISQJim5igAr var1) {
      MinecraftClient var2 = var1.getClient();
      if (var2.player != null && var2.world != null && var2.interactionManager != null) {
         if (var2.player.currentScreenHandler instanceof GenericContainerScreenHandler var3) {
            if (this.mode.is("FT Warden")) {
               if (!this.chestSessionActive) {
                  this.chestSessionActive = true;
                  this.stopTicksRemaining = 2;
                  this.lootWatch.reset();
               }

               var2.player.setSprinting(false);
               if (this.stopTicksRemaining > 0) {
                  this.stopTicksRemaining--;
               } else {
                  this.YDXneVE6VZSR(var3);
               }
            } else {
               this.chestSessionActive = false;
               this.stopTicksRemaining = 0;
               if (this.delay.getValue() <= 0.0) {
                  this.YDXneVE6VZSR(var3);
               } else if (this.lootWatch.every(this.delay.getValue())) {
                  this.dB8QNgZpdI(var3);
               }
            }
         } else {
            this.FWEI2wYa();
         }
      } else {
         this.FWEI2wYa();
      }
   }

   public BooleanSetting vjhnnIH() {
      return this.mode.is("FT Warden") ? this.ftWardenWhitelist : this.defaultWhitelist;
   }

   @F2Bz9ynN4nZas
   public void rC7tIvTIh(DgEtuYpTZlq var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.mode.is("FT Warden")
         && this.chestSessionActive
         && var2.player != null
         && var2.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
         var1.inputNone();
         var2.player.setSprinting(false);
      }
   }

   public void FWEI2wYa() {
      this.lootWatch.reset();
      this.chestSessionActive = false;
      this.stopTicksRemaining = 0;
   }

   public String xuLGJnl2yoG(ItemStack var1) {
      Item var2 = var1.getItem();
      String var3 = this.itemNames.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         return var2 instanceof BlockItem var4 && var4.getBlock() instanceof ShulkerBoxBlock ? "Shulker Box" : null;
      }
   }

   public void c0E9XT() {
      this.itemNames.put(Items.TOTEM_OF_UNDYING, "Totem");
      this.itemNames.put(Items.NETHERITE_HELMET, "Netherite Helmet");
      this.itemNames.put(Items.NETHERITE_CHESTPLATE, "Netherite Chestplate");
      this.itemNames.put(Items.NETHERITE_LEGGINGS, "Netherite Leggings");
      this.itemNames.put(Items.NETHERITE_BOOTS, "Netherite Boots");
      this.itemNames.put(Items.NETHERITE_SWORD, "Netherite Sword");
      this.itemNames.put(Items.NETHERITE_PICKAXE, "Netherite Pickaxe");
      this.itemNames.put(Items.ENCHANTED_GOLDEN_APPLE, "Enchanted Golden Apple");
      this.itemNames.put(Items.PLAYER_HEAD, "Player Head");
      this.itemNames.put(Items.NETHERITE_INGOT, "Netherite Ingot");
      this.itemNames.put(Items.DRAGON_HEAD, "Dragon Head");
      this.itemNames.put(Items.ELYTRA, "Elytra");
      this.itemNames.put(Items.SNOWBALL, "Snowball");
      this.itemNames.put(Items.SPLASH_POTION, "Splash Potion");
      this.itemNames.put(Items.TRIPWIRE_HOOK, "Tripwire Hook");
      this.itemNames.put(Items.NETHERITE_SCRAP, "Netherite Scrap");
      this.itemNames.put(Items.BEACON, "Beacon");
      this.itemNames.put(Items.VILLAGER_SPAWN_EGG, "Villager Spawn Egg");
   }

   @Override
   public void onEnable() {
      this.FWEI2wYa();
   }

   public void YDXneVE6VZSR(GenericContainerScreenHandler var1) {
      int var2 = var1.getRows() * 9;

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         if (var4.hasStack() && this.Kxi7LhkhDd(var4.getStack())) {
            xAMMaal5bV.clickSlot(var3, 0, SlotActionType.QUICK_MOVE, true);
         }
      }

      this.jMGfhv(var1);
   }

   public void jMGfhv(GenericContainerScreenHandler var1) {
      int var2 = var1.getRows() * 9;

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = (Slot)var1.slots.get(var3);
         if (var4.hasStack() && this.Kxi7LhkhDd(var4.getStack())) {
            return;
         }
      }

      xAMMaal5bV.closeScreen(false);
   }

   @Override
   public void onDisable() {
      this.FWEI2wYa();
   }
}
