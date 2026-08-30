package polaris.module.visual;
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
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ingame.HandledScreen;

@VaQXV
@SRt3sbY
@nGBvL
public final class ItemHighlighterModule extends Module {
   public final ListSetting prismColor;
   public final ModeSetting netherStar;
   public final ModeSetting sugar;
   public final ListSetting sugarColor;
   public final ModeSetting trapNetherite;
   public final ListSetting fireColor;
   public final ModeSetting exp;
   public static final long PULSE_MS = 900L;
   public final ModeSetting eyeOfEnder;
   public final ListSetting starColor;
   public final ListSetting totemColor;
   public final ListSetting charkaColor;
   public final ModeSetting snowball;
   public final ModeSetting enchantedGapple;
   public final ListSetting trapNethColor;
   public final ModeSetting gapple;
   public final ModeSetting trapPrismarine;
   public final ListSetting gappleColor;
   public final ListSetting jackColor;
   public final ModeSetting trapChorus;
   public final ModeSetting totem;
   public final ListSetting expColor;
   public final ModeSetting fireball;
   public final ModeSetting chorus;
   public final ListSetting snowColor;
   private final ModeSetting pulse = this.register(
      new ModeSetting("Pulse", "Pulse highlight effect.", true)
   );
   private final StringSetting baseAlpha = this.register(
      new StringSetting("Alpha", "Base highlight alpha.", 170.0, 0.0, 255.0, 5.0)
   );
   public final ModeSetting pearl;
   public final ListSetting trapChorusColor;
   public final ListSetting pearlColor;
   public final ListSetting chorusColor;
   public final ListSetting eyeColor;
   public final ModeSetting jack;

   public ItemHighlighterModule() {
      super(
         "Item Highlighter",
         "Highlights important items in inventory and hotbar.",
         Category.VISUAL
      );
      this.eyeOfEnder = this.register(
         new ModeSetting("Eye of Ender", "Highlight Eye of Ender.", true)
      );
      this.eyeColor = this.register(
         new ListSetting(
            "Eye Color", "Eye of Ender highlight color.", new Color(80, 220, 255, 200)
         )
      );
      this.fireball = this.register(
         new ModeSetting("Fire Charge", "Highlight Fire Charge.", true)
      );
      this.fireColor = this.register(
         new ListSetting(
            "Fire Color", "Fire Charge highlight color.", new Color(255, 100, 30, 200)
         )
      );
      this.sugar = this.register(new ModeSetting("Sugar", "Highlight Sugar.", true));
      this.sugarColor = this.register(
         new ListSetting(
            "Sugar Color", "Sugar highlight color.", new Color(255, 255, 255, 200)
         )
      );
      this.totem = this.register(
         new ModeSetting("Totem", "Highlight Totem of Undying.", true)
      );
      this.totemColor = this.register(
         new ListSetting(
            "Totem Color", "Totem highlight color.", new Color(200, 80, 255, 200)
         )
      );
      this.exp = this.register(
         new ModeSetting("Exp Bottle", "Highlight Experience Bottle.", true)
      );
      this.expColor = this.register(
         new ListSetting(
            "Exp Color",
            "Exp Bottle highlight color.",
            new Color(120, 220, 80, 200)
         )
      );
      this.trapNetherite = this.register(
         new ModeSetting("Trap Netherite", "Highlight Netherite Ingot.", true)
      );
      this.trapNethColor = this.register(
         new ListSetting(
            "Netherite Color",
            "Netherite Ingot highlight color.",
            new Color(80, 80, 80, 200)
         )
      );
      this.gapple = this.register(
         new ModeSetting("Golden Apple", "Highlight Golden Apple.", true)
      );
      this.gappleColor = this.register(
         new ListSetting(
            "Gapple Color",
            "Golden Apple highlight color.",
            new Color(255, 200, 50, 200)
         )
      );
      this.enchantedGapple = this.register(
         new ModeSetting(
            "Enchanted Gapple", "Highlight Enchanted Golden Apple.", true
         )
      );
      this.charkaColor = this.register(
         new ListSetting(
            "Ench. Gapple Color",
            "Enchanted Golden Apple highlight color.",
            new Color(255, 100, 150, 200)
         )
      );
      this.chorus = this.register(
         new ModeSetting("Chorus Fruit", "Highlight Chorus Fruit.", true)
      );
      this.chorusColor = this.register(
         new ListSetting(
            "Chorus Color",
            "Chorus Fruit highlight color.",
            new Color(200, 130, 255, 200)
         )
      );
      this.pearl = this.register(
         new ModeSetting("Ender Pearl", "Highlight Ender Pearl.", true)
      );
      this.pearlColor = this.register(
         new ListSetting(
            "Pearl Color",
            "Ender Pearl highlight color.",
            new Color(100, 180, 255, 200)
         )
      );
      this.snowball = this.register(new ModeSetting("Snowball", "Highlight Snowball.", true));
      this.snowColor = this.register(
         new ListSetting(
            "Snow Color", "Snowball highlight color.", new Color(200, 230, 255, 200)
         )
      );
      this.trapChorus = this.register(
         new ModeSetting("Popped Chorus", "Highlight Popped Chorus Fruit.", true)
      );
      this.trapChorusColor = this.register(
         new ListSetting(
            "Popped Chorus Color",
            "Popped Chorus Fruit highlight color.",
            new Color(180, 100, 240, 200)
         )
      );
      this.netherStar = this.register(
         new ModeSetting("Nether Star", "Highlight Nether Star.", true)
      );
      this.starColor = this.register(
         new ListSetting(
            "Star Color", "Nether Star highlight color.", new Color(255, 255, 150, 200)
         )
      );
      this.jack = this.register(
         new ModeSetting("Jack o'Lantern", "Highlight Jack o'Lantern.", true)
      );
      this.jackColor = this.register(
         new ListSetting(
            "Jack Color",
            "Jack o'Lantern highlight color.",
            new Color(255, 160, 30, 200)
         )
      );
      this.trapPrismarine = this.register(
         new ModeSetting(
            "Prismarine Crystals", "Highlight Prismarine Crystals.", true
         )
      );
      this.prismColor = this.register(
         new ListSetting(
            "Prismarine Color",
            "Prismarine Crystals highlight color.",
            new Color(80, 220, 200, 200)
         )
      );
      this.eyeColor.visible(() -> this.eyeOfEnder.getValue());
      this.fireColor.visible(() -> this.fireball.getValue());
      this.sugarColor.visible(() -> this.sugar.getValue());
      this.totemColor.visible(() -> this.totem.getValue());
      this.expColor.visible(() -> this.exp.getValue());
      this.trapNethColor.visible(() -> this.trapNetherite.getValue());
      this.gappleColor.visible(() -> this.gapple.getValue());
      this.charkaColor.visible(() -> this.enchantedGapple.getValue());
      this.chorusColor.visible(() -> this.chorus.getValue());
      this.pearlColor.visible(() -> this.pearl.getValue());
      this.snowColor.visible(() -> this.snowball.getValue());
      this.trapChorusColor.visible(() -> this.trapChorus.getValue());
      this.starColor.visible(() -> this.netherStar.getValue());
      this.jackColor.visible(() -> this.jack.getValue());
      this.prismColor.visible(() -> this.trapPrismarine.getValue());
   }

   public void zBpRF1(DrawContext var1) {
      MinecraftClient var2 = mc;
      int var3 = var2.getWindow().getScaledWidth() / 2 - 91;
      int var4 = var2.getWindow().getScaledHeight() - 22;

      for (int var5 = 0; var5 < 9; var5++) {
         ItemStack var6 = mc.player.getInventory().getStack(var5);
         Color var7 = this.vWp6PI(var6);
         if (var7 != null) {
            this.fMn6xRA(var1, var3 + var5 * 20 + 3, var4 + 3, var7);
         }
      }
   }

   public void fMn6xRA(DrawContext var1, int var2, int var3, Color var4) {
      int var5 = this.baseAlpha.getValue().intValue();
      if (this.pulse.getValue()) {
         long var6 = System.currentTimeMillis();
         float var8 = (float)(var6 % 900L) / 900.0F;
         float var9 = 0.5F - 0.5F * MathHelper.cos(var8 * (float) (Math.PI * 2));
         var5 = MathHelper.clamp((int)(var5 * (0.55F + 0.45F * var9)), 0, 255);
      }

      int var13 = Math.max(0, Math.min(255, var5 / 3));
      int var7 = Math.max(0, Math.min(255, var5));
      int var14 = var4.getRed();
      int var15 = var4.getGreen();
      int var10 = var4.getBlue();
      int var11 = var13 << 24 | var14 << 16 | var15 << 8 | var10;
      int var12 = var7 << 24 | var14 << 16 | var15 << 8 | var10;
      var1.fill(var2, var3, var2 + 16, var3 + 16, var11);
      var1.fill(var2, var3, var2 + 16, var3 + 1, var12);
      var1.fill(var2, var3 + 15, var2 + 16, var3 + 16, var12);
      var1.fill(var2, var3, var2 + 1, var3 + 16, var12);
      var1.fill(var2 + 15, var3, var2 + 16, var3 + 16, var12);
   }

   @F2Bz9ynN4nZas
   public void jvpuNsROy(Render3DEvent var1) {
      if (mc.player != null && var1.getGraphics() != null) {
         if (mc.currentScreen == null) {
            if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME) {
               this.zBpRF1(var1.getGraphics());
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void Oa5Vaie6q(AAaBk6iFwK6UeF var1) {
      if (mc.player != null && mc.currentScreen != null && var1.getGraphics() != null) {
         if (mc.currentScreen instanceof HandledScreen var2) {
            if (var1.isSlotsBackground()) {
               this.HCHIxARiiO1(var2, var1.getGraphics());
            }
         }
      }
   }

   public void HCHIxARiiO1(HandledScreen<?> var1, DrawContext var2) {
      for (Slot var4 : var1.getScreenHandler().slots) {
         if (var4 != null && var4.isEnabled()) {
            ItemStack var5 = var4.getStack();
            Color var6 = this.vWp6PI(var5);
            if (var6 != null) {
               this.fMn6xRA(var2, var4.x, var4.y, var6);
            }
         }
      }
   }

   public Color vWp6PI(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Item var2 = var1.getItem();
         if (this.eyeOfEnder.getValue() && var2 == Items.ENDER_EYE) {
            return this.eyeColor.getValue();
         } else if (this.fireball.getValue() && var2 == Items.FIRE_CHARGE) {
            return this.fireColor.getValue();
         } else if (this.sugar.getValue() && var2 == Items.SUGAR) {
            return this.sugarColor.getValue();
         } else if (this.totem.getValue() && var2 == Items.TOTEM_OF_UNDYING) {
            return this.totemColor.getValue();
         } else if (this.exp.getValue() && var2 == Items.EXPERIENCE_BOTTLE) {
            return this.expColor.getValue();
         } else if (this.trapNetherite.getValue() && var2 == Items.NETHERITE_INGOT) {
            return this.trapNethColor.getValue();
         } else if (this.gapple.getValue() && var2 == Items.GOLDEN_APPLE) {
            return this.gappleColor.getValue();
         } else if (this.enchantedGapple.getValue() && var2 == Items.ENCHANTED_GOLDEN_APPLE) {
            return this.charkaColor.getValue();
         } else if (this.chorus.getValue() && var2 == Items.CHORUS_FRUIT) {
            return this.chorusColor.getValue();
         } else if (this.pearl.getValue() && var2 == Items.ENDER_PEARL) {
            return this.pearlColor.getValue();
         } else if (this.snowball.getValue() && var2 == Items.SNOWBALL) {
            return this.snowColor.getValue();
         } else if (this.trapChorus.getValue() && var2 == Items.POPPED_CHORUS_FRUIT) {
            return this.trapChorusColor.getValue();
         } else if (this.netherStar.getValue() && var2 == Items.NETHER_STAR) {
            return this.starColor.getValue();
         } else if (this.jack.getValue() && var2 == Items.JACK_O_LANTERN) {
            return this.jackColor.getValue();
         } else {
            return this.trapPrismarine.getValue() && var2 == Items.PRISMARINE_CRYSTALS ? this.prismColor.getValue() : null;
         }
      } else {
         return null;
      }
   }
}
