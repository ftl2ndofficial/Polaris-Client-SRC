package polaris.api.drag.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.component.ComponentMap;
import polaris.api.drag.impl.HudPanel;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.animation.TimerTextAnimator;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;

public final class Cooldowns
extends HudPanel {
    private static final float ROW_STEP = 14.0f;
    private static final float HEADER_HEIGHT = 20.0f;
    private static final float ICON_SIZE = 9.0f;
    private static final float PANEL_ANIM = 0.3f;
    private static final Comparator<RowState> ROW_STATE_COMPARATOR = Comparator.comparingDouble(RowState::offset);
    private static final Comparator<CooldownInfo> ACTIVE_COMPARATOR = Comparator.comparingDouble(info -> info.progress).thenComparing(info -> info.key.rowKey());
    private final Map<CooldownKey, CooldownInfo> infoByItem = new LinkedHashMap<CooldownKey, CooldownInfo>();
    private final List<RowEntry> rowEntries = new ArrayList<RowEntry>();
    private final List<CooldownInfo> activeCooldowns = new ArrayList<CooldownInfo>();
    private final List<RowState> rowStates = new ArrayList<RowState>();
    private final SmoothAnimation panelAnimation = new SmoothAnimation();
    private final SmoothAnimation iconAlphaAnimation = new SmoothAnimation();
    private boolean iconAlphaForward = true;
    private static final ItemStack[] PREVIEW_STACKS = new ItemStack[]{Items.ENDER_EYE.getDefaultStack(), Items.SUGAR.getDefaultStack(), Items.GOLDEN_APPLE.getDefaultStack()};
    private int currentItemIndex = 0;
    private long lastItemChange = 0L;

    public Cooldowns() {
        super("cooldowns", "Cooldowns", 10.0f, 40.0f, 110.0f, 23.0f);
    }

    @Override
    public void render() {
        CooldownsState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderCooldowns(state);
    }

    private CooldownsState logics() {
        List<CooldownInfo> active = this.collectActive();
        boolean preview = active.isEmpty() && this.editPreview();
        boolean targetVisible = !active.isEmpty() || preview;
        this.panelAnimation.update();
        this.panelAnimation.run(targetVisible ? 1.0 : 0.0, 0.3f, targetVisible ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        this.iconAlphaAnimation.update();
        if (!this.iconAlphaAnimation.isAlive()) {
            this.iconAlphaAnimation.run(this.iconAlphaForward ? 1.0 : 0.0, 1.55, Easings.EXPO_IN_OUT);
            this.iconAlphaForward = !this.iconAlphaForward;
        }
        for (RowEntry entry2 : this.rowEntries) {
            entry2.active = false;
            entry2.alpha.update();
            entry2.y.update();
            entry2.slide.update();
        }
        int targetRows = 0;
        if (preview) {
            long now = System.currentTimeMillis();
            if (now - this.lastItemChange >= 1000L) {
                this.currentItemIndex = (this.currentItemIndex + 1) % PREVIEW_STACKS.length;
                this.lastItemChange = now;
            }
            RowEntry entry3 = this.row("__preview", PREVIEW_STACKS[this.currentItemIndex], "\u041f\u0440\u0438\u043c\u0435\u0440 \u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0438", "0:00", 0.0f, 0.5f);
            this.markRowActive(entry3, 0.0f);
            targetRows = 1;
        } else {
            for (CooldownInfo info : active) {
                float targetY = (float)targetRows * 14.0f;
                RowEntry entry4 = this.row(info.key.rowKey(), info.stack, this.displayName(info.stack), this.formatDuration(info.remainingSeconds), targetY, info.progress);
                this.markRowActive(entry4, targetY);
                ++targetRows;
            }
        }
        for (RowEntry entry5 : this.rowEntries) {
            if (entry5.active) continue;
            entry5.alpha.run(0.0, 0.28f, Easings.EXPO_IN, true);
            entry5.slide.run(10.0, 0.28f, Easings.EXPO_IN, true);
        }
        this.rowEntries.removeIf(entry -> !entry.active && entry.alpha.get() <= 0.01f && !entry.alpha.isAlive());
        float panelAlpha = this.panelAnimation.get();
        boolean visible = targetVisible || panelAlpha > 0.01f || !this.rowEntries.isEmpty();
        this.contentVisible(visible);
        if (!visible) {
            return null;
        }
        float width = 110.0f;
        float contentRows = 0.0f;
        float lowestRowBottom = 0.0f;
        for (RowEntry entry6 : this.rowEntries) {
            if (!(entry6.alpha.get() > 0.01f) && !entry6.active) continue;
            contentRows += entry6.alpha.get();
            lowestRowBottom = Math.max(lowestRowBottom, entry6.y.get() + 14.0f);
            float nameWidth = Render2D.textWidth(TEXT_FONT, entry6.name, 6.0f);
            float timerWidth = Render2D.textWidth(TEXT_FONT, entry6.time, 6.0f);
            width = Math.max(width, nameWidth + timerWidth + 40.0f);
        }
        float targetHeight = 20.0f + Math.max(contentRows * 14.0f, lowestRowBottom) + 4.0f;
        this.size(width, targetHeight);
        this.rowStates.clear();
        for (RowEntry entry7 : this.rowEntries) {
            float alpha = entry7.alpha.get();
            if (!(alpha > 0.01f) && !entry7.active) continue;
            this.rowStates.add(new RowState(entry7.key, entry7.stack, entry7.name, entry7.time, entry7.progress, entry7.y.get(), entry7.slide.get(), alpha));
        }
        if (this.rowStates.size() > 1) {
            this.rowStates.sort(ROW_STATE_COMPARATOR);
        }
        return new CooldownsState(this.rowStates, this.iconAlphaAnimation.get(), panelAlpha, this.drag.x(), this.drag.y(), this.drag.width(), this.drag.height());
    }

    private void markRowActive(RowEntry entry, float targetY) {
        entry.active = true;
        entry.alpha.run(1.0, 0.36f, Easings.EXPO_OUT, true);
        entry.y.run(targetY, 0.32f, Easings.EXPO_OUT, true);
        entry.slide.run(0.0, 0.36f, Easings.EXPO_OUT, true);
    }

    private void renderCooldowns(CooldownsState state) {
        float x = state.x;
        float y = state.y;
        float w = state.width;
        float h = state.height;
        int bgAlpha = (int)(255.0f * state.alpha);
        Cooldowns.drawPanel(x, y, w, h, bgAlpha, 5.0f);
        Cooldowns.drawIosIndicator(x, y, w, h, bgAlpha);
        ScissorUtil.push(Render2DCoordinateSpace.toGuiInt(x), Render2DCoordinateSpace.toGuiInt(y), Render2DCoordinateSpace.toGuiInt(x + w), Render2DCoordinateSpace.toGuiInt(y + h));
        Cooldowns.drawPanelHeader(x, y, w, "\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0438", "l", bgAlpha);
        float rowY = y + 20.0f;
        for (RowState row : state.rows) {
            float rowAlpha = state.alpha * row.alpha;
            int rowAlphaInt = (int)(255.0f * rowAlpha);
            float currentY = rowY + row.offset + Cooldowns.rowAppearLift(row.alpha);
            float currentX = x + row.slide;
            if (currentY + 14.0f > y + h + 0.5f || currentY < y + 20.0f - 14.0f) continue;
            float timerTextWidth = Render2D.textWidth(TEXT_FONT, row.time, 6.0f);
            float arcSize = 5.0f;
            float spacing = 2.5f;
            float boxWidth = arcSize + spacing + timerTextWidth + 8.0f;
            float boxHeight = 11.0f;
            float boxX = currentX + w - boxWidth - 6.0f;
            float boxY = currentY + (14.0f - boxHeight) / 2.0f;
            int boxAlpha = (int)((float)rowAlphaInt * 0.85f);
            Cooldowns.drawBackground(boxX, boxY, boxWidth, boxHeight, boxAlpha, 3.0f);
            Cooldowns.drawOutline(boxX, boxY, boxWidth, boxHeight, 0.5f, boxAlpha, 3.0f);
            float arcX = boxX + 4.0f;
            float arcY = boxY + (boxHeight - arcSize) / 2.0f;
            float degree = row.progress * 360.0f;
            float rotation = -90.0f + degree / 2.0f;
            int trackColor = Cooldowns.withAlpha(BORDER_COLOR, rowAlphaInt);
            int timerColor = this.getTimerColor(row.progress, rowAlphaInt);
            Render2D.arc(arcX, arcY, arcSize, 1.2f, 360.0f, 0.0f, trackColor);
            Render2D.arc(arcX, arcY, arcSize, 1.2f, degree, rotation, timerColor);
            float textHeight = 5.0f;
            TimerTextAnimator.draw(TEXT_FONT, "cooldown_" + row.key, row.time, arcX + arcSize + spacing, boxY + (boxHeight - textHeight) / 2.0f - 1.0f, 6.0f, timerColor);
            Render2D.text(TEXT_FONT, row.name, currentX + 20.0f, currentY + 4.0f - 0.5f, 6.0f, Cooldowns.withAlpha(TEXT_COLOR, rowAlphaInt));
            float iconX = currentX + 8.0f;
            float iconY = currentY + 2.5f;
            RenderItem.item(row.stack, iconX, iconY, 9.0f, RenderItemOptions.noDecorations(rowAlpha));
        }
        ScissorUtil.pop();
    }

    private int getTimerColor(float progress, int rowAlpha) {
        return Cooldowns.withAlpha(Cooldowns.accentColor(), rowAlpha);
    }

    private RowEntry row(String key, ItemStack stack, String name, String time, float targetY, float progress) {
        for (RowEntry entry : this.rowEntries) {
            if (!entry.key.equals(key)) continue;
            entry.stack = stack == null ? ItemStack.EMPTY : stack.copy();
            entry.name = name;
            entry.time = time;
            entry.progress = progress;
            return entry;
        }
        RowEntry entry = new RowEntry(key, stack, name, time, progress);
        entry.alpha.set(0.0);
        entry.y.set(targetY + 12.0f);
        entry.slide.set(-16.0);
        this.rowEntries.add(entry);
        return entry;
    }

    private List<CooldownInfo> collectActive() {
        this.activeCooldowns.clear();
        if (this.mc.player == null) {
            this.infoByItem.clear();
            return this.activeCooldowns;
        }
        for (int i = 0; i < this.mc.player.getInventory().size(); ++i) {
            ItemStack stack = this.mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || !this.mc.player.getItemCooldownManager().isCoolingDown(stack)) continue;
            CooldownKey key = CooldownKey.of(stack);
            float progress = this.mc.player.getItemCooldownManager().getCooldownProgress(stack, 0.0f);
            CooldownInfo info = this.infoByItem.computeIfAbsent(key, ignored -> new CooldownInfo(this));
            if (this.containsActiveKey(key)) continue;
            info.key = key;
            info.stack = stack.copy();
            info.update(progress, this.mc.player.age);
            this.activeCooldowns.add(info);
        }
        this.activeCooldowns.sort(ACTIVE_COMPARATOR);
        this.infoByItem.entrySet().removeIf(entry -> !this.containsActiveKey((CooldownKey)entry.getKey()));
        return this.activeCooldowns;
    }

    private boolean containsActiveKey(CooldownKey key) {
        for (CooldownInfo info : this.activeCooldowns) {
            if (!info.key.equals(key)) continue;
            return true;
        }
        return false;
    }

    private String displayName(ItemStack stack) {
        String id;
        return switch (id = Registries.ITEM.getId((Object)stack.getItem()).toString()) {
            case "minecraft:ender_eye" -> "Disorientation";
            case "minecraft:sugar" -> "Sugar";
            case "minecraft:netherite_scrap" -> "Trap";
            case "minecraft:dried_kelp" -> "Plast";
            case "minecraft:trident" -> "Trident";
            case "minecraft:mace" -> "Mace";
            case "minecraft:wind_charge" -> "Wind Charge";
            case "minecraft:enchanted_golden_apple" -> "Ench. Gap";
            case "minecraft:golden_apple" -> "Golden Apple";
            default -> stack.getName().getString();
        };
    }

    private String formatDuration(int seconds) {
        if (seconds < 0) {
            return "...";
        }
        if (seconds == 0) {
            return "0:00";
        }
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return minutes + ":" + String.format("%02d", secs);
    }

    private record CooldownsState(List<RowState> rows, float iconAlpha, float alpha, float x, float y, float width, float height) {
    }

    private static final class RowEntry {
        private final String key;
        private final SmoothAnimation alpha = new SmoothAnimation();
        private final SmoothAnimation y = new SmoothAnimation();
        private final SmoothAnimation slide = new SmoothAnimation();
        private ItemStack stack;
        private String name;
        private String time;
        private float progress;
        private boolean active;

        private RowEntry(String key, ItemStack stack, String name, String time, float progress) {
            this.key = key;
            this.stack = stack == null ? ItemStack.EMPTY : stack.copy();
            this.name = name;
            this.time = time;
            this.progress = progress;
        }
    }

    private final class CooldownInfo {
        private CooldownKey key;
        private ItemStack stack = ItemStack.EMPTY;
        private float progress;
        private float lastProgress = -1.0f;
        private long lastTick = -1L;
        private int totalTicks = -1;
        private int remainingTicks;
        private int remainingSeconds;

        private CooldownInfo(Cooldowns cooldowns) {
        }

        private void update(float nextProgress, long tick) {
            int estimate;
            float diff;
            this.progress = HudPanel.clamp(nextProgress, 0.0f, 1.0f);
            if (this.lastTick >= 0L && tick > this.lastTick && this.lastProgress > this.progress && (diff = this.lastProgress - this.progress) > 1.0E-5f && (estimate = Math.round((float)(tick - this.lastTick) / diff)) > 0 && estimate < 12000) {
                this.totalTicks = this.totalTicks <= 0 ? estimate : Math.round((float)this.totalTicks * 0.75f + (float)estimate * 0.25f);
            }
            this.lastProgress = this.progress;
            this.lastTick = tick;
            this.remainingTicks = this.totalTicks <= 0 ? Math.max(1, Math.round(this.progress * 20.0f)) : Math.max(1, Math.round(this.progress * (float)this.totalTicks));
            this.remainingSeconds = Math.max(0, this.remainingTicks / 20);
        }
    }

    private record CooldownKey(Item item, ComponentMap components, String name) {
        private static CooldownKey of(ItemStack stack) {
            return new CooldownKey(stack.getItem(), stack.getImmutableComponents(), stack.getName().getString());
        }

        private String rowKey() {
            return String.valueOf(Registries.ITEM.getId((Object)this.item)) + "|" + this.name + "|" + this.components.hashCode();
        }
    }

    private record RowState(String key, ItemStack stack, String name, String time, float progress, float offset, float slide, float alpha) {
    }
}

