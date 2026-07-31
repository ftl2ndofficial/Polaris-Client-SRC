package polaris.api.drag.impl;

import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import polaris.api.drag.core.HudElement;
import polaris.api.drag.impl.HudPanel;
import polaris.api.drag.impl.HudRenderCompat;
import polaris.api.drag.impl.HudTheme;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class Hotbar
implements HudElement {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static final RenderItemOptions ITEM_OPTIONS = RenderItemOptions.noDecorations(1.0f);
    private static float animatedSelectedX;
    private static float lastHotbarX;
    private static float lastHotbarY;
    private static long lastAnimationMs;
    private static float offhandProgress;
    private static long lastOffhandAnimationMs;
    private static ItemStack lastOffhandStack;

    @Override
    public void render() {
        HotbarState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderHotbar(state);
    }

    private HotbarState logics() {
        if (Hotbar.mc.player == null || mc.getWindow() == null) {
            return null;
        }
        float sw = Render2D.getFixedScaledWidth();
        float sh = Render2D.getFixedScaledHeight();
        float slot = 17.5f;
        float gap = 2.5f;
        float width = slot * 9.0f + gap * 8.0f;
        float x = sw / 2.0f - width / 2.0f;
        float y = sh - 21.0f;
        float offhandGap = gap;
        float offhandX = x - offhandGap - slot;
        ItemStack offhandStack = Hotbar.mc.player.getOffHandStack();
        if (!offhandStack.isEmpty()) {
            lastOffhandStack = offhandStack.copy();
        }
        float offhandAlpha = Hotbar.animatedOffhandProgress(!offhandStack.isEmpty());
        float offhandArea = (slot + offhandGap) * offhandAlpha;
        float fullX = x - offhandArea;
        float fullWidth = width + offhandArea;
        float paddingX = 4.0f;
        float paddingY = 3.0f;
        float selectedX = Hotbar.animatedSelectedX(x, y, slot, gap);
        ItemStack renderedOffhand = lastOffhandStack.copy();
        if (offhandAlpha <= 0.01f && offhandStack.isEmpty()) {
            lastOffhandStack = ItemStack.EMPTY;
        }
        return new HotbarState(x, y, slot, gap, fullX, fullWidth, paddingX, paddingY, selectedX, offhandX, offhandAlpha, renderedOffhand);
    }

    private void renderHotbar(HotbarState state) {
        ItemStack stack;
        float sx;
        int i;
        HudTheme theme = HudTheme.current();
        int background = theme.backgroundWithAlpha(Math.round(255.0f * theme.hudOpacity));
        int selected = ColorUtil.rgba(128, 128, 128, 55);
        HudPanel.drawGlow(state.fullX - state.paddingX, state.y - state.paddingY, state.fullWidth + state.paddingX * 2.0f, state.slot + state.paddingY * 2.0f, 255, 6.0f);
        HudRenderCompat.background(state.fullX - state.paddingX, state.y - state.paddingY, state.fullWidth + state.paddingX * 2.0f, state.slot + state.paddingY * 2.0f, 6.0f, HudTheme.BLUR_RADIUS, 1.2f, background);
        HudPanel.drawShine(state.fullX - state.paddingX, state.y - state.paddingY, state.fullWidth + state.paddingX * 2.0f, state.slot + state.paddingY * 2.0f, 6.0f, 1.0f);
        Render2D.rect(state.selectedX, state.y, state.slot, state.slot, 4.0f, selected);
        for (i = 0; i < 9; ++i) {
            sx = state.x + (float)i * (state.slot + state.gap);
            stack = Hotbar.mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) {
                Hotbar.renderSlotNumber(i, sx, state.y, state.slot);
                continue;
            }
            RenderItem.item(stack, sx + 0.75f, state.y + 0.75f, 16.0f, ITEM_OPTIONS);
        }
        if (state.offhandAlpha > 0.01f && !state.offhandStack.isEmpty()) {
            RenderItem.item(state.offhandStack, state.offhandX + 0.75f, state.y + 0.75f, 16.0f, ITEM_OPTIONS.alpha(state.offhandAlpha));
        }
        for (i = 0; i < 9; ++i) {
            sx = state.x + (float)i * (state.slot + state.gap);
            stack = Hotbar.mc.player.getInventory().getStack(i);
            if (stack.isEmpty()) continue;
            Hotbar.renderItemDecorations(stack, sx + 0.75f, state.y + 0.75f, 16.0f, 1.0f);
        }
        if (state.offhandAlpha > 0.01f && !state.offhandStack.isEmpty()) {
            Hotbar.renderItemDecorations(state.offhandStack, state.offhandX + 0.75f, state.y + 0.75f, 16.0f, state.offhandAlpha);
        }
    }

    private static void renderItemDecorations(ItemStack stack, float x, float y, float size, float alpha) {
        if (stack.isEmpty() || alpha <= 0.01f) {
            return;
        }
        Hotbar.renderCooldownOverlay(stack, x, y, size, alpha);
        Hotbar.renderDurabilityBar(stack, x, y, size, alpha);
        Hotbar.renderStackCount(stack, x, y, size, alpha);
    }

    private static void renderCooldownOverlay(ItemStack stack, float x, float y, float size, float alpha) {
        if (Hotbar.mc.player == null) {
            return;
        }
        float cooldown = Hotbar.mc.player.getItemCooldownManager().getCooldownProgress(stack, 0.0f);
        if (cooldown <= 0.0f) {
            return;
        }
        float overlayHeight = size * Math.max(0.0f, Math.min(1.0f, cooldown));
        Render2D.rect(x, y + size - overlayHeight, size, overlayHeight, 1.0f, ColorUtil.rgba(0, 0, 0, Math.round(145.0f * alpha)));
    }

    private static void renderDurabilityBar(ItemStack stack, float x, float y, float size, float alpha) {
        if (!stack.isItemBarVisible()) {
            return;
        }
        float barWidth = Math.max(8.0f, size * 0.78f);
        float barHeight = Math.max(1.5f, size * 0.07f);
        float barX = x + (size - barWidth) * 0.5f;
        float barY = y + size - barHeight - Math.max(1.0f, size * 0.08f);
        float fill = Math.max(0.0f, Math.min(1.0f, (float)stack.getItemBarStep() / 13.0f));
        int barColor = stack.getItemBarColor();
        Render2D.rect(barX, barY, barWidth, barHeight, barHeight * 0.5f, ColorUtil.rgba(0, 0, 0, Math.round(150.0f * alpha)));
        Render2D.rect(barX, barY, Math.max(1.0f, barWidth * fill), barHeight, barHeight * 0.5f, ColorUtil.rgba(barColor >>> 16 & 0xFF, barColor >>> 8 & 0xFF, barColor & 0xFF, Math.round(240.0f * alpha)));
    }

    private static void renderStackCount(ItemStack stack, float x, float y, float size, float alpha) {
        if (stack.getCount() <= 1) {
            return;
        }
        String text = Integer.toString(stack.getCount());
        float textSize = Math.max(4.0f, Math.min(6.0f, size * 0.5f));
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, text, textSize);
        float textX = x + size - textWidth + size * 0.08f;
        float textY = y + size - textSize + size * 0.04f;
        float shadowOffset = Math.max(0.35f, Math.min(0.75f, size * 0.07f));
        Render2D.text(FontType.SEMIBOLD, text, textX + shadowOffset, textY + shadowOffset, textSize, ColorUtil.rgba(0, 0, 0, Math.round(170.0f * alpha)));
        Render2D.text(FontType.SEMIBOLD, text, textX, textY, textSize, ColorUtil.rgba(255, 255, 255, Math.round(255.0f * alpha)));
    }

    private static float animatedSelectedX(float x, float y, float slot, float gap) {
        boolean layoutChanged;
        int selectedSlot = Hotbar.mc.player.getInventory().getSelectedSlot();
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
        float speed = 50.0f;
        float factor = 1.0f - (float)Math.exp(-speed * delta);
        if (Math.abs(target - (offhandProgress += (target - offhandProgress) * factor)) < 0.01f) {
            offhandProgress = target;
        }
        return offhandProgress;
    }

    private static void renderSlotNumber(int index, float sx, float y, float slot) {
        String number = String.valueOf(index + 1);
        float textSize = 6.0f;
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, number, textSize);
        Render2D.text(FontType.SEMIBOLD, number, sx + (slot - textWidth) * 0.5f + 0.5f, y + (slot - textSize) * 0.4f, textSize, -6908266);
    }

    static {
        lastHotbarX = Float.NaN;
        lastHotbarY = Float.NaN;
        lastOffhandStack = ItemStack.EMPTY;
    }

    private record HotbarState(float x, float y, float slot, float gap, float fullX, float fullWidth, float paddingX, float paddingY, float selectedX, float offhandX, float offhandAlpha, ItemStack offhandStack) {
    }
}

