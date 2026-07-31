package polaris.api.module.impl.visual;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.font.FontType;

public final class CustomHotbar
extends Module {
    private static CustomHotbar instance;
    private static final MinecraftClient mc;
    private static float animatedSelectedX;
    private static float lastHotbarX;
    private static float lastHotbarY;
    private static long lastAnimationMs;
    private static float offhandProgress;
    private static long lastOffhandAnimationMs;
    private static ItemStack lastOffhandStack;
    private static final EquipmentSlot[] ARMOR_SLOTS;

    public CustomHotbar() {
        super("CustomHotbar", "Renders a custom hotbar.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static boolean isActive() {
        return instance != null && instance.isEnabled();
    }

    public static void render(DrawContext graphics) {
        ItemStack stack;
        float sx;
        int i;
        if (CustomHotbar.mc.player == null || mc.getWindow() == null) {
            return;
        }
        Render2D.beginFrame(graphics);
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();
        float slot = 17.5f;
        float gap = 2.5f;
        float width = slot * 9.0f + gap * 8.0f;
        float x = (float)sw / 2.0f - width / 2.0f;
        float y = sh - 21;
        float offhandGap = gap;
        float offhandX = x - offhandGap - slot;
        int armorCount = CustomHotbar.armorCount();
        float armorSlot = 14.0f;
        float armorGap = 1.8f;
        float armorIcon = 11.5f;
        float armorGroupGap = armorCount > 0 ? gap : 0.0f;
        float armorWidth = armorCount > 0 ? (float)armorCount * armorSlot + (float)(armorCount - 1) * armorGap : 0.0f;
        float armorX = x + width + armorGroupGap;
        ItemStack offhandStack = CustomHotbar.mc.player.getOffHandStack();
        CustomHotbar.updateLastOffhandStack(offhandStack);
        float offhandAlpha = CustomHotbar.animatedOffhandProgress(!offhandStack.isEmpty());
        float offhandArea = (slot + offhandGap) * offhandAlpha;
        float armorArea = armorGroupGap + armorWidth;
        float fullX = x - offhandArea;
        float fullWidth = width + offhandArea + armorArea;
        float paddingX = 4.0f;
        float paddingY = 3.0f;
        int blurMask = -1;
        int background = 1429222458;
        int tint = 0x22000000;
        int selectedColor = -1;
        Render2D.blur(fullX - paddingX, y - paddingY, fullWidth + paddingX * 2.0f, slot + paddingY * 2.0f, 6.0f, 18.0f, 11.0f, blurMask);
        Render2D.rect(fullX - paddingX, y - paddingY, fullWidth + paddingX * 2.0f, slot + paddingY * 2.0f, 6.0f, background);
        Render2D.rect(fullX - paddingX, y - paddingY, fullWidth + paddingX * 2.0f, slot + paddingY * 2.0f, 6.0f, tint);
        if (offhandAlpha > 0.01f) {
            Render2D.rect(x - offhandGap * 0.5f - 0.5f, y + 3.0f, 1.0f, slot - 6.0f, 0.0f, ColorUtil.multAlpha(0x22FFFFFF, offhandAlpha));
        }
        if (armorCount > 0) {
            Render2D.rect(x + width + armorGroupGap * 0.5f - 0.5f, y + 3.0f, 1.0f, slot - 6.0f, 0.0f, 0x22FFFFFF);
        }
        for (i = 0; i < 9; ++i) {
            sx = x + (float)i * (slot + gap);
            if (i <= 0) continue;
            Render2D.rect(sx - gap * 0.5f - 0.5f, y + 3.0f, 1.0f, slot - 6.0f, 0.0f, 0x22FFFFFF);
        }
        for (i = 1; i < armorCount; ++i) {
            sx = armorX + (float)i * (armorSlot + armorGap);
            Render2D.rect(sx - armorGap * 0.5f - 0.5f, y + 4.0f, 1.0f, slot - 8.0f, 0.0f, 0x18FFFFFF);
        }
        Render2D.rect(CustomHotbar.animatedSelectedX(x, y, slot, gap), y, slot, slot, 5.0f, selectedColor);
        Render2D.flush();
        for (i = 0; i < 9; ++i) {
            sx = x + (float)i * (slot + gap);
            stack = CustomHotbar.mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) continue;
            CustomHotbar.renderVanillaItem(graphics, stack, sx + 1.5f, y + 1.5f, 14.0f);
        }
        if (offhandAlpha > 0.01f && !lastOffhandStack.isEmpty()) {
            CustomHotbar.renderVanillaItem(graphics, lastOffhandStack, offhandX + 1.5f, y + 1.5f, 14.0f);
        }
        CustomHotbar.renderArmorItems(graphics, armorX, y, slot, armorSlot, armorGap, armorIcon);
        graphics.createNewRootLayer();
        Render2D.beginFrame(graphics);
        for (i = 0; i < 9; ++i) {
            sx = x + (float)i * (slot + gap);
            stack = CustomHotbar.mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) {
                CustomHotbar.drawSlotNumber(i, sx, y, slot);
                continue;
            }
            CustomHotbar.drawItemDecorations(stack, sx + 1.5f, y + 1.5f, 14.0f, 1.0f);
            CustomHotbar.drawStackCount(stack, sx, y, slot);
        }
        if (!lastOffhandStack.isEmpty()) {
            CustomHotbar.drawItemDecorations(lastOffhandStack, offhandX + 1.5f, y + 1.5f, 14.0f, offhandAlpha);
        }
        CustomHotbar.drawStackCount(lastOffhandStack, offhandX, y, slot, offhandAlpha);
        CustomHotbar.drawArmorDecorations(armorX, y, slot, armorSlot, armorGap, armorIcon);
        if (offhandAlpha <= 0.01f && offhandStack.isEmpty()) {
            lastOffhandStack = ItemStack.EMPTY;
        }
        Render2D.flush();
        graphics.createNewRootLayer();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void renderVanillaItem(DrawContext graphics, ItemStack stack, float x, float y, float size) {
        if (graphics == null || stack.isEmpty() || size <= 0.0f) {
            return;
        }
        float scale = size / 16.0f;
        graphics.getMatrices().pushMatrix();
        try {
            Render2DCoordinateSpace.applyGuiScaleIndependence((Matrix3x2f)graphics.getMatrices());
            graphics.getMatrices().translate(x, y);
            graphics.getMatrices().scale(scale);
            graphics.drawItem(stack, 0, 0);
        }
        finally {
            graphics.getMatrices().popMatrix();
        }
    }

    private static int armorCount() {
        int count = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = CustomHotbar.mc.player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            ++count;
        }
        return count;
    }

    private static void renderArmorItems(DrawContext graphics, float x, float y, float slotSize, float armorSlot, float gap, float iconSize) {
        int index = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = CustomHotbar.mc.player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            float sx = x + (float)index * (armorSlot + gap);
            CustomHotbar.renderVanillaItem(graphics, stack, sx + (armorSlot - iconSize) * 0.5f, y + (slotSize - iconSize) * 0.5f, iconSize);
            ++index;
        }
    }

    private static void drawArmorDecorations(float x, float y, float slotSize, float armorSlot, float gap, float iconSize) {
        int index = 0;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = CustomHotbar.mc.player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            float sx = x + (float)index * (armorSlot + gap);
            CustomHotbar.drawItemDecorations(stack, sx + (armorSlot - iconSize) * 0.5f, y + (slotSize - iconSize) * 0.5f, iconSize, 1.0f);
            ++index;
        }
    }

    private static void updateLastOffhandStack(ItemStack offhandStack) {
        if (offhandStack.isEmpty()) {
            return;
        }
        if (CustomHotbar.shouldRefreshCachedStack(lastOffhandStack, offhandStack)) {
            lastOffhandStack = offhandStack.copy();
        }
    }

    private static boolean shouldRefreshCachedStack(ItemStack cached, ItemStack current) {
        return cached.isEmpty() || cached.getItem() != current.getItem() || cached.getCount() != current.getCount() || cached.getDamage() != current.getDamage() || cached.isItemBarVisible() != current.isItemBarVisible() || cached.getItemBarStep() != current.getItemBarStep() || cached.getItemBarColor() != current.getItemBarColor();
    }

    private static void drawItemDecorations(ItemStack stack, float x, float y, float size, float alpha) {
        if (stack.isEmpty() || alpha <= 0.01f) {
            return;
        }
        CustomHotbar.drawCooldownOverlay(stack, x, y, size, alpha);
        CustomHotbar.drawDurabilityBar(stack, x, y, size, alpha);
    }

    private static void drawDurabilityBar(ItemStack stack, float x, float y, float size, float alpha) {
        if (!stack.isItemBarVisible()) {
            return;
        }
        float barWidth = Math.max(7.0f, size * 0.78f);
        float barHeight = Math.max(1.2f, size * 0.08f);
        float barX = x + (size - barWidth) * 0.5f;
        float barY = y + size - barHeight - Math.max(0.8f, size * 0.08f);
        float fill = Math.max(0.0f, Math.min(1.0f, (float)stack.getItemBarStep() / 13.0f));
        int barColor = stack.getItemBarColor();
        Render2D.rect(barX, barY, barWidth, barHeight, barHeight * 0.5f, ColorUtil.rgba(0, 0, 0, Math.round(150.0f * alpha)));
        Render2D.rect(barX, barY, Math.max(1.0f, barWidth * fill), barHeight, barHeight * 0.5f, ColorUtil.rgba(barColor >>> 16 & 0xFF, barColor >>> 8 & 0xFF, barColor & 0xFF, Math.round(240.0f * alpha)));
    }

    private static void drawCooldownOverlay(ItemStack stack, float x, float y, float size, float alpha) {
        float cooldown = CustomHotbar.mc.player.getItemCooldownManager().getCooldownProgress(stack, 0.0f);
        if (cooldown <= 0.0f) {
            return;
        }
        float overlayHeight = size * Math.max(0.0f, Math.min(1.0f, cooldown));
        Render2D.rect(x, y + size - overlayHeight, size, overlayHeight, 1.0f, ColorUtil.rgba(0, 0, 0, Math.round(145.0f * alpha)));
    }

    private static float animatedSelectedX(float x, float y, float slot, float gap) {
        boolean layoutChanged;
        int selectedSlot = CustomHotbar.mc.player.getInventory().getSelectedSlot();
        float targetX = x + (float)selectedSlot * (slot + gap);
        long now = System.currentTimeMillis();
        boolean bl = layoutChanged = Float.isNaN(lastHotbarX) || Math.abs(lastHotbarX - x) > 1.0f || Math.abs(lastHotbarY - y) > 1.0f;
        if (layoutChanged || lastAnimationMs == 0L) {
            animatedSelectedX = targetX;
            lastAnimationMs = now;
            lastHotbarX = x;
            lastHotbarY = y;
            return animatedSelectedX;
        }
        float delta = Math.min((float)(now - lastAnimationMs) / 1000.0f, 0.05f);
        lastAnimationMs = now;
        lastHotbarX = x;
        lastHotbarY = y;
        float speed = 20.0f;
        float factor = 1.0f - (float)Math.exp(-speed * delta);
        if (Math.abs(targetX - (animatedSelectedX += (targetX - animatedSelectedX) * factor)) < 0.05f) {
            animatedSelectedX = targetX;
        }
        return animatedSelectedX;
    }

    private static float animatedOffhandProgress(boolean visible) {
        float target = visible ? 1.0f : 0.0f;
        long now = System.currentTimeMillis();
        if (lastOffhandAnimationMs == 0L) {
            lastOffhandAnimationMs = now;
        }
        float delta = Math.min((float)(now - lastOffhandAnimationMs) / 1000.0f, 0.05f);
        lastOffhandAnimationMs = now;
        float speed = 14.0f;
        float factor = 1.0f - (float)Math.exp(-speed * delta);
        if (Math.abs(target - (offhandProgress += (target - offhandProgress) * factor)) < 0.01f) {
            offhandProgress = target;
        }
        return offhandProgress;
    }

    private static void drawSlotNumber(int index, float sx, float y, float slot) {
        String number = String.valueOf(index + 1);
        float textSize = 7.0f;
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, number, textSize);
        Render2D.text(FontType.SEMIBOLD, number, sx + (slot - textWidth) * 0.5f, y + (slot - textSize) * 0.4f, textSize, -6908266);
    }

    private static void drawStackCount(ItemStack stack, float sx, float y, float slot) {
        CustomHotbar.drawStackCount(stack, sx, y, slot, 1.0f);
    }

    private static void drawStackCount(ItemStack stack, float sx, float y, float slot, float alpha) {
        if (stack.isEmpty() || stack.getCount() <= 1) {
            return;
        }
        String count = stack.getCount() > 99 ? "99+" : String.valueOf(stack.getCount());
        float textSize = 5.5f;
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, count, textSize);
        float textX = sx + slot - textWidth - 0.5f;
        float textY = y + slot - textSize - 0.5f;
        Render2D.text(FontType.SEMIBOLD, count, textX + 0.7f, textY + 0.7f, textSize, ColorUtil.multAlpha(-1442840576, alpha));
        Render2D.text(FontType.SEMIBOLD, count, textX, textY, textSize, ColorUtil.multAlpha(-1, alpha));
    }

    static {
        mc = MinecraftClient.getInstance();
        lastHotbarX = Float.NaN;
        lastHotbarY = Float.NaN;
        lastOffhandStack = ItemStack.EMPTY;
        ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    }
}

