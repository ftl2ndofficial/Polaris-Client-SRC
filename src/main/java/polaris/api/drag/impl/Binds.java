package polaris.api.drag.impl;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import polaris.api.drag.core.ElementScreen;
import polaris.api.drag.impl.HudPanel;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.misc.ServerHelper;
import polaris.api.settings.bind.KeyBind;
import polaris.manager.Manager;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;

public final class Binds
extends HudPanel {
    private static final int PER_ROW = 5;
    private static final float CARD_WIDTH = 20.0f;
    private static final float CARD_HEIGHT = 16.0f;
    private static final float CARD_GAP = 3.0f;
    private static final float ITEM_SIZE = 8.0f;
    private static final ItemStack[] PREVIEW_STACKS = new ItemStack[]{Items.ENDER_EYE.getDefaultStack(), Items.SUGAR.getDefaultStack(), Items.DRIED_KELP.getDefaultStack()};
    private static final String[] PREVIEW_KEYS = new String[]{"A", "B", "C"};
    private final SmoothAnimation panelAnimation = new SmoothAnimation();
    private final List<BindEntry> bindEntries = new ArrayList<BindEntry>();
    private final List<BindEntry> lastBinds = new ArrayList<BindEntry>();
    private boolean lastPreview;
    private int lastCount;
    private int lastRows = 1;
    private float lastWidth = 22.0f;
    private float lastHeight = 19.0f;

    public Binds() {
        super("binds", "Binds", 10.0f, 180.0f, 48.0f, 18.0f);
    }

    @Override
    public void render() {
        BindsState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderBinds(state);
    }

    private BindsState logics() {
        boolean renderPreview;
        boolean targetVisible;
        List<BindEntry> binds = this.hudBinds();
        boolean preview = binds.isEmpty() && this.editPreview();
        boolean bl = targetVisible = !binds.isEmpty() || preview;
        if (targetVisible) {
            this.rememberLayout(binds, preview);
        }
        this.panelAnimation.update();
        this.panelAnimation.run(targetVisible ? 1.0 : 0.0, 0.24f, targetVisible ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        float alpha = this.panelAnimation.get();
        boolean fading = !targetVisible && this.lastCount > 0 && (alpha > 0.01f || this.panelAnimation.isAlive());
        boolean renderVisible = targetVisible || fading;
        this.contentVisible(renderVisible);
        if (!renderVisible) {
            return null;
        }
        List<BindEntry> renderBinds = targetVisible ? binds : this.lastBinds;
        boolean bl2 = renderPreview = targetVisible ? preview : this.lastPreview;
        int count = targetVisible ? (preview ? PREVIEW_STACKS.length : binds.size()) : this.lastCount;
        int rows = targetVisible ? Math.max(1, (int)Math.ceil((double)count / 5.0)) : this.lastRows;
        float width = targetVisible ? this.layoutWidth(binds, preview, count, rows) : this.lastWidth;
        float height = targetVisible ? (float)rows * 19.0f : this.lastHeight;
        this.size(width, height);
        return new BindsState(renderBinds, renderPreview, count, rows, alpha, this.drag.x(), this.drag.y(), this.drag.width());
    }

    private void rememberLayout(List<BindEntry> binds, boolean preview) {
        int count = preview ? PREVIEW_STACKS.length : binds.size();
        int rows = Math.max(1, (int)Math.ceil((double)count / 5.0));
        float width = this.layoutWidth(binds, preview, count, rows);
        this.lastBinds.clear();
        if (!preview) {
            this.lastBinds.addAll(binds);
        }
        this.lastPreview = preview;
        this.lastCount = count;
        this.lastRows = rows;
        this.lastWidth = width;
        this.lastHeight = (float)rows * 19.0f;
    }

    private float layoutWidth(List<BindEntry> binds, boolean preview, int count, int rows) {
        float width = 0.0f;
        for (int row = 0; row < rows; ++row) {
            int start = row * 5;
            int end = Math.min(count, start + 5);
            float rowWidth = 0.0f;
            for (int i = start; i < end; ++i) {
                rowWidth += this.cardWidth();
                if (i + 1 >= end) continue;
                rowWidth += 3.0f;
            }
            width = Math.max(width, rowWidth);
        }
        return Math.max(22.0f, width + 6.0f);
    }

    private void sizeInstant(float width, float height) {
        this.drag.size((float)Math.ceil(width), (float)Math.ceil(height));
        this.drag.clamp(ElementScreen.current());
    }

    private void renderBinds(BindsState state) {
        int index = 0;
        for (int row = 0; row < state.rows; ++row) {
            int start = row * 5;
            int end = Math.min(state.count, start + 5);
            float rowWidth = 0.0f;
            for (int i = start; i < end; ++i) {
                rowWidth += this.cardWidth();
                if (i + 1 >= end) continue;
                rowWidth += 3.0f;
            }
            float cardX = state.x + (state.width - rowWidth) * 0.5f;
            float cardY = state.y + (float)row * 19.0f + 1.5f;
            for (int i = start; i < end && index < state.count; ++index, ++i) {
                float cooldownProgress;
                int itemCount;
                String key;
                ItemStack stack;
                if (state.preview) {
                    stack = PREVIEW_STACKS[index];
                    key = PREVIEW_KEYS[index];
                    itemCount = 64;
                    cooldownProgress = 0.0f;
                } else {
                    BindEntry bind = state.binds.get(index);
                    stack = bind.stack();
                    key = this.shortBind(bind.bind());
                    itemCount = bind.inventoryCount();
                    cooldownProgress = bind.cooldownProgress();
                }
                float cw = this.cardWidth();
                boolean hasStack = stack != null && !stack.isEmpty();
                String countText = itemCount > 99 ? "99+" : Integer.toString(Math.max(0, itemCount));
                float countWidth = Render2D.textWidth(TEXT_FONT, countText, 5.0f);
                float overlayHeight = 16.0f * Binds.clamp(cooldownProgress, 0.0f, 1.0f);
                float itemX = cardX + (cw - 8.0f) * 0.5f;
                float itemY = cardY + 4.0f;
                String visibleKey = this.trimToWidth(key, TEXT_FONT, 4.8f, cw - 4.0f);
                Binds.drawBackground(cardX, cardY, cw, 16.0f, Math.round(255.0f * state.alpha), 4.0f);
                Binds.drawShine(cardX, cardY, cw, 16.0f, 4.0f, state.alpha);
                if (hasStack) {
                    RenderItem.item(stack, itemX, itemY, 8.0f, RenderItemOptions.noDecorations(state.alpha));
                }
                Render2D.text(TEXT_FONT, countText, cardX + cw - countWidth - 2.0f, cardY + 8.0f, 5.0f, ColorUtil.multAlpha(TEXT_COLOR, state.alpha));
                Render2D.text(TEXT_FONT, visibleKey, cardX + 2.0f, cardY + 2.0f, 5.0f, ColorUtil.multAlpha(MUTED_COLOR, state.alpha));
                if (cooldownProgress > 0.0f) {
                    Render2D.rect(cardX, cardY + 16.0f - overlayHeight, cw, overlayHeight, 4.0f, ColorUtil.rgba(0, 0, 0, Math.round(80.0f * state.alpha)));
                }
                cardX += cw + 3.0f;
            }
        }
    }

    private List<BindEntry> hudBinds() {
        ModuleManager manager = Manager.getModules();
        if (manager == null) {
            this.bindEntries.clear();
            return List.of();
        }
        return manager.getByType(ServerHelper.class).map(this::readHudBinds).orElse(List.of());
    }

    private List<BindEntry> readHudBinds(ServerHelper helper) {
        List<ServerHelper.HudBind> hudBinds = helper.getHudBinds(0.0f);
        this.bindEntries.clear();
        if (hudBinds == null || hudBinds.isEmpty()) {
            return this.bindEntries;
        }
        for (ServerHelper.HudBind hudBind : hudBinds) {
            if (hudBind == null) continue;
            ItemStack stack = hudBind.stack() == null ? ItemStack.EMPTY : hudBind.stack().copy();
            KeyBind bind = hudBind.setting() == null ? KeyBind.NONE : (KeyBind)hudBind.setting().getValue();
            this.bindEntries.add(new BindEntry(stack, bind == null ? KeyBind.NONE : bind, hudBind.inventoryCount(), hudBind.cooldownProgress()));
        }
        return this.bindEntries;
    }

    private float cardWidth() {
        return 20.0f;
    }

    private record BindsState(List<BindEntry> binds, boolean preview, int count, int rows, float alpha, float x, float y, float width) {
    }

    private record BindEntry(ItemStack stack, KeyBind bind, int inventoryCount, float cooldownProgress) {
    }
}

