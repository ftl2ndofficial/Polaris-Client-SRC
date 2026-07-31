package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.HandledScreenEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;

public final class ItemHighlighter
extends Module {
    private static final long PULSE_MS = 900L;
    private final BooleanSetting pulse = this.register(new BooleanSetting("Pulse", "Pulse highlight effect.", true));
    private final NumberSetting baseAlpha = this.register(new NumberSetting("Alpha", "Base highlight alpha.", 170.0, 0.0, 255.0, 5.0));
    private final BooleanSetting eyeOfEnder = this.register(new BooleanSetting("Eye of Ender", "Highlight Eye of Ender.", true));
    private final ColorSetting eyeColor = this.register(new ColorSetting("Eye Color", "Eye of Ender highlight color.", new Color(80, 220, 255, 200)));
    private final BooleanSetting fireball = this.register(new BooleanSetting("Fire Charge", "Highlight Fire Charge.", true));
    private final ColorSetting fireColor = this.register(new ColorSetting("Fire Color", "Fire Charge highlight color.", new Color(255, 100, 30, 200)));
    private final BooleanSetting sugar = this.register(new BooleanSetting("Sugar", "Highlight Sugar.", true));
    private final ColorSetting sugarColor = this.register(new ColorSetting("Sugar Color", "Sugar highlight color.", new Color(255, 255, 255, 200)));
    private final BooleanSetting totem = this.register(new BooleanSetting("Totem", "Highlight Totem of Undying.", true));
    private final ColorSetting totemColor = this.register(new ColorSetting("Totem Color", "Totem highlight color.", new Color(200, 80, 255, 200)));
    private final BooleanSetting exp = this.register(new BooleanSetting("Exp Bottle", "Highlight Experience Bottle.", true));
    private final ColorSetting expColor = this.register(new ColorSetting("Exp Color", "Exp Bottle highlight color.", new Color(120, 220, 80, 200)));
    private final BooleanSetting trapNetherite = this.register(new BooleanSetting("Trap Netherite", "Highlight Netherite Ingot.", true));
    private final ColorSetting trapNethColor = this.register(new ColorSetting("Netherite Color", "Netherite Ingot highlight color.", new Color(80, 80, 80, 200)));
    private final BooleanSetting gapple = this.register(new BooleanSetting("Golden Apple", "Highlight Golden Apple.", true));
    private final ColorSetting gappleColor = this.register(new ColorSetting("Gapple Color", "Golden Apple highlight color.", new Color(255, 200, 50, 200)));
    private final BooleanSetting enchantedGapple = this.register(new BooleanSetting("Enchanted Gapple", "Highlight Enchanted Golden Apple.", true));
    private final ColorSetting charkaColor = this.register(new ColorSetting("Ench. Gapple Color", "Enchanted Golden Apple highlight color.", new Color(255, 100, 150, 200)));
    private final BooleanSetting chorus = this.register(new BooleanSetting("Chorus Fruit", "Highlight Chorus Fruit.", true));
    private final ColorSetting chorusColor = this.register(new ColorSetting("Chorus Color", "Chorus Fruit highlight color.", new Color(200, 130, 255, 200)));
    private final BooleanSetting pearl = this.register(new BooleanSetting("Ender Pearl", "Highlight Ender Pearl.", true));
    private final ColorSetting pearlColor = this.register(new ColorSetting("Pearl Color", "Ender Pearl highlight color.", new Color(100, 180, 255, 200)));
    private final BooleanSetting snowball = this.register(new BooleanSetting("Snowball", "Highlight Snowball.", true));
    private final ColorSetting snowColor = this.register(new ColorSetting("Snow Color", "Snowball highlight color.", new Color(200, 230, 255, 200)));
    private final BooleanSetting trapChorus = this.register(new BooleanSetting("Popped Chorus", "Highlight Popped Chorus Fruit.", true));
    private final ColorSetting trapChorusColor = this.register(new ColorSetting("Popped Chorus Color", "Popped Chorus Fruit highlight color.", new Color(180, 100, 240, 200)));
    private final BooleanSetting netherStar = this.register(new BooleanSetting("Nether Star", "Highlight Nether Star.", true));
    private final ColorSetting starColor = this.register(new ColorSetting("Star Color", "Nether Star highlight color.", new Color(255, 255, 150, 200)));
    private final BooleanSetting jack = this.register(new BooleanSetting("Jack o'Lantern", "Highlight Jack o'Lantern.", true));
    private final ColorSetting jackColor = this.register(new ColorSetting("Jack Color", "Jack o'Lantern highlight color.", new Color(255, 160, 30, 200)));
    private final BooleanSetting trapPrismarine = this.register(new BooleanSetting("Prismarine Crystals", "Highlight Prismarine Crystals.", true));
    private final ColorSetting prismColor = this.register(new ColorSetting("Prismarine Color", "Prismarine Crystals highlight color.", new Color(80, 220, 200, 200)));

    public ItemHighlighter() {
        super("Item Highlighter", "Highlights important items in inventory and hotbar.", ModuleCategory.VISUAL);
        this.eyeColor.visible(() -> (Boolean)this.eyeOfEnder.getValue());
        this.fireColor.visible(() -> (Boolean)this.fireball.getValue());
        this.sugarColor.visible(() -> (Boolean)this.sugar.getValue());
        this.totemColor.visible(() -> (Boolean)this.totem.getValue());
        this.expColor.visible(() -> (Boolean)this.exp.getValue());
        this.trapNethColor.visible(() -> (Boolean)this.trapNetherite.getValue());
        this.gappleColor.visible(() -> (Boolean)this.gapple.getValue());
        this.charkaColor.visible(() -> (Boolean)this.enchantedGapple.getValue());
        this.chorusColor.visible(() -> (Boolean)this.chorus.getValue());
        this.pearlColor.visible(() -> (Boolean)this.pearl.getValue());
        this.snowColor.visible(() -> (Boolean)this.snowball.getValue());
        this.trapChorusColor.visible(() -> (Boolean)this.trapChorus.getValue());
        this.starColor.visible(() -> (Boolean)this.netherStar.getValue());
        this.jackColor.visible(() -> (Boolean)this.jack.getValue());
        this.prismColor.visible(() -> (Boolean)this.trapPrismarine.getValue());
    }

    @SubscribeEvent
    private void onHandledScreen(HandledScreenEvent event) {
        if (ItemHighlighter.mc.player == null || ItemHighlighter.mc.currentScreen == null || event.getGraphics() == null) {
            return;
        }
        Screen screen2 = ItemHighlighter.mc.currentScreen;
        if (!(screen2 instanceof HandledScreen)) {
            return;
        }
        HandledScreen screen = (HandledScreen)screen2;
        if (!event.isSlotsBackground()) {
            return;
        }
        this.drawContainerHighlightsLocal(screen, event.getGraphics());
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (ItemHighlighter.mc.player == null || event.getGraphics() == null) {
            return;
        }
        if (ItemHighlighter.mc.currentScreen != null) {
            return;
        }
        if (event.getLayer() != DrawEvent.Layer.GAME) {
            return;
        }
        this.drawHotbar(event.getGraphics());
    }

    private void drawContainerHighlightsLocal(HandledScreen<?> screen, DrawContext graphics) {
        for (Slot slot : screen.getScreenHandler().slots) {
            ItemStack stack;
            Color color;
            if (slot == null || !slot.isEnabled() || (color = this.getHighlightColor(stack = slot.getStack())) == null) continue;
            this.drawSlotHighlight(graphics, slot.x, slot.y, color);
        }
    }

    private void drawHotbar(DrawContext graphics) {
        MinecraftClient client = mc;
        int hotbarX = client.getWindow().getScaledWidth() / 2 - 91;
        int hotbarY = client.getWindow().getScaledHeight() - 22;
        for (int i = 0; i < 9; ++i) {
            ItemStack stack = ItemHighlighter.mc.player.getInventory().getStack(i);
            Color color = this.getHighlightColor(stack);
            if (color == null) continue;
            this.drawSlotHighlight(graphics, hotbarX + i * 20 + 3, hotbarY + 3, color);
        }
    }

    private void drawSlotHighlight(DrawContext graphics, int x, int y, Color baseColor) {
        int alpha = ((Double)this.baseAlpha.getValue()).intValue();
        if (((Boolean)this.pulse.getValue()).booleanValue()) {
            long now = System.currentTimeMillis();
            float phase = (float)(now % 900L) / 900.0f;
            float wave = 0.5f - 0.5f * MathHelper.cos((double)(phase * ((float)Math.PI * 2)));
            alpha = MathHelper.clamp((int)((int)((float)alpha * (0.55f + 0.45f * wave))), (int)0, (int)255);
        }
        int fillA = Math.max(0, Math.min(255, alpha / 3));
        int borderA = Math.max(0, Math.min(255, alpha));
        int r = baseColor.getRed();
        int g = baseColor.getGreen();
        int b = baseColor.getBlue();
        int fillColor = fillA << 24 | r << 16 | g << 8 | b;
        int borderColor = borderA << 24 | r << 16 | g << 8 | b;
        graphics.fill(x, y, x + 16, y + 16, fillColor);
        graphics.fill(x, y, x + 16, y + 1, borderColor);
        graphics.fill(x, y + 15, x + 16, y + 16, borderColor);
        graphics.fill(x, y, x + 1, y + 16, borderColor);
        graphics.fill(x + 15, y, x + 16, y + 16, borderColor);
    }

    private Color getHighlightColor(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        Item item = stack.getItem();
        if (((Boolean)this.eyeOfEnder.getValue()).booleanValue() && item == Items.ENDER_EYE) {
            return this.eyeColor.getValue();
        }
        if (((Boolean)this.fireball.getValue()).booleanValue() && item == Items.FIRE_CHARGE) {
            return this.fireColor.getValue();
        }
        if (((Boolean)this.sugar.getValue()).booleanValue() && item == Items.SUGAR) {
            return this.sugarColor.getValue();
        }
        if (((Boolean)this.totem.getValue()).booleanValue() && item == Items.TOTEM_OF_UNDYING) {
            return this.totemColor.getValue();
        }
        if (((Boolean)this.exp.getValue()).booleanValue() && item == Items.EXPERIENCE_BOTTLE) {
            return this.expColor.getValue();
        }
        if (((Boolean)this.trapNetherite.getValue()).booleanValue() && item == Items.NETHERITE_INGOT) {
            return this.trapNethColor.getValue();
        }
        if (((Boolean)this.gapple.getValue()).booleanValue() && item == Items.GOLDEN_APPLE) {
            return this.gappleColor.getValue();
        }
        if (((Boolean)this.enchantedGapple.getValue()).booleanValue() && item == Items.ENCHANTED_GOLDEN_APPLE) {
            return this.charkaColor.getValue();
        }
        if (((Boolean)this.chorus.getValue()).booleanValue() && item == Items.CHORUS_FRUIT) {
            return this.chorusColor.getValue();
        }
        if (((Boolean)this.pearl.getValue()).booleanValue() && item == Items.ENDER_PEARL) {
            return this.pearlColor.getValue();
        }
        if (((Boolean)this.snowball.getValue()).booleanValue() && item == Items.SNOWBALL) {
            return this.snowColor.getValue();
        }
        if (((Boolean)this.trapChorus.getValue()).booleanValue() && item == Items.POPPED_CHORUS_FRUIT) {
            return this.trapChorusColor.getValue();
        }
        if (((Boolean)this.netherStar.getValue()).booleanValue() && item == Items.NETHER_STAR) {
            return this.starColor.getValue();
        }
        if (((Boolean)this.jack.getValue()).booleanValue() && item == Items.JACK_O_LANTERN) {
            return this.jackColor.getValue();
        }
        if (((Boolean)this.trapPrismarine.getValue()).booleanValue() && item == Items.PRISMARINE_CRYSTALS) {
            return this.prismColor.getValue();
        }
        return null;
    }
}

