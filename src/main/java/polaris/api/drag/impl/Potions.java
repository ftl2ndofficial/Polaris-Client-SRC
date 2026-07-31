package polaris.api.drag.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import polaris.api.drag.impl.HudPanel;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.animation.TimerTextAnimator;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;

public final class Potions
extends HudPanel {
    private static final float ROW_STEP = 14.0f;
    private static final float HEADER_HEIGHT = 20.0f;
    private static final float SUBHEADER_HEIGHT = 11.0f;
    private static final float ICON_SIZE = 9.0f;
    private static final float PANEL_ANIM = 0.3f;
    private static final int LOW_DURATION_TICKS = 300;
    private static final List<RegistryEntry<StatusEffect>> PREVIEW_EFFECTS = List.of(StatusEffects.SPEED);
    private static final Comparator<StatusEffectInstance> EFFECT_NAME_COMPARATOR = Comparator.comparing(effect -> ((StatusEffect)effect.getEffectType().comp_349()).getName().getString());
    private static final Comparator<RowState> ROW_STATE_COMPARATOR = Comparator.comparingDouble(RowState::offset);
    private final List<RowEntry> rowEntries = new ArrayList<RowEntry>();
    private final List<StatusEffectInstance> effects = new ArrayList<StatusEffectInstance>();
    private final Map<String, Integer> maxDurations = new HashMap<String, Integer>();
    private final Set<String> activeEffectIds = new HashSet<String>();
    private final List<RowState> rowStates = new ArrayList<RowState>();
    private final SmoothAnimation panelAnimation = new SmoothAnimation();
    private final SmoothAnimation iconAlphaAnimation = new SmoothAnimation();
    private boolean iconAlphaForward = true;
    private long previewIconSecond = -1L;
    private RegistryEntry<StatusEffect> previewEffect = StatusEffects.SPEED;
    private final Map<String, RowEntry> entryMap = new LinkedHashMap<String, RowEntry>();

    public Potions() {
        super("potions", "Potions", 300.0f, 100.0f, 110.0f, 23.0f);
    }

    @Override
    public void render() {
        if (!this.selected()) {
            this.contentVisible(false);
            return;
        }
        PotionsState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderPotions(state);
    }

    /*
     * WARNING - void declaration
     */
    private PotionsState logics() {
        int groupCount;
        String groupLabel;
        void var10_34;
        this.effects.clear();
        this.activeEffectIds.clear();
        if (this.mc.player != null) {
            for (StatusEffectInstance effect : this.mc.player.getStatusEffects()) {
                if (!effect.shouldShowIcon()) continue;
                this.effects.add(effect);
            }
        }
        if (this.effects.size() > 1) {
            this.effects.sort(EFFECT_NAME_COMPARATOR);
        }
        for (StatusEffectInstance effect : this.effects) {
            String id = this.getEffectId(effect);
            this.activeEffectIds.add(id);
            int currentDuration = effect.getDuration();
            if (this.maxDurations.containsKey(id) && currentDuration <= this.maxDurations.get(id)) continue;
            this.maxDurations.put(id, currentDuration);
        }
        boolean preview = this.effects.isEmpty() && this.editPreview();
        boolean targetVisible = !this.effects.isEmpty() || preview;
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
            this.updatePreviewEffects();
            Iterator<RowEntry> entry3 = this.row("__preview", "\u041f\u0440\u0438\u043c\u0435\u0440 \u044d\u0444\u0444\u0435\u043a\u0442\u0430 10", "0:00", (RegistryEntry<StatusEffect>)StatusEffects.SPEED, 0.5f, 0.0f);
            this.markRowActive((RowEntry)((Object)entry3), 0.0f);
            targetRows = 1;
        } else {
            for (StatusEffectInstance statusEffectInstance2 : this.effects) {
                int n;
                String string = this.getEffectId(statusEffectInstance2);
                float targetY = (float)targetRows * 14.0f;
                int duration = statusEffectInstance2.getDuration();
                float progress = 1.0f;
                if (duration != -1 && this.maxDurations.containsKey(string) && (n = this.maxDurations.get(string).intValue()) > 0) {
                    progress = (float)duration / (float)n;
                }
                RowEntry rowEntry = this.row(string, this.getDisplayName(statusEffectInstance2), this.formatDuration(duration), (RegistryEntry<StatusEffect>)statusEffectInstance2.getEffectType(), progress, targetY);
                this.markRowActive(rowEntry, targetY);
                ++targetRows;
            }
        }
        for (RowEntry rowEntry : this.rowEntries) {
            if (rowEntry.active) continue;
            rowEntry.alpha.run(0.0, 0.28f, Easings.EXPO_IN, true);
            rowEntry.slide.run(10.0, 0.28f, Easings.EXPO_IN, true);
        }
        this.rowEntries.removeIf(entry -> !entry.active && entry.alpha.get() <= 0.01f && !entry.alpha.isAlive());
        ArrayList<String> toRemove = new ArrayList<String>();
        for (Map.Entry<String, RowEntry> entry2 : this.entryMap.entrySet()) {
            if (this.activeEffectIds.contains(entry2.getKey()) || !(entry2.getValue().alpha.get() <= 0.01f)) continue;
            toRemove.add(entry2.getKey());
            this.maxDurations.remove(entry2.getKey());
        }
        for (String string : toRemove) {
            this.entryMap.remove(string);
        }
        float f = this.panelAnimation.get();
        boolean bl = targetVisible || f > 0.01f || !this.rowEntries.isEmpty();
        this.contentVisible(bl);
        if (!bl) {
            return null;
        }
        float width = 110.0f;
        float contentRows = 0.0f;
        for (RowEntry rowEntry : this.rowEntries) {
            if (!(rowEntry.alpha.get() > 0.01f) && !rowEntry.active) continue;
            contentRows += rowEntry.alpha.get();
            float nameWidth = Render2D.textWidth(TEXT_FONT, rowEntry.name, 6.0f);
            float timerWidth = Render2D.textWidth(TEXT_FONT, rowEntry.time, 6.0f);
            width = Math.max(width, nameWidth + timerWidth + 40.0f);
        }
        float targetHeight = 20.0f + contentRows * 14.0f + 4.0f;
        this.size(width, targetHeight);
        this.rowStates.clear();
        for (RowEntry entry6 : this.rowEntries) {
            float alpha = entry6.alpha.get();
            if (!(alpha > 0.01f) && !entry6.active) continue;
            this.rowStates.add(new RowState(entry6.key, entry6.name, entry6.time, entry6.effect, entry6.progress, entry6.y.get(), entry6.slide.get(), alpha));
        }
        if (this.rowStates.size() > 1) {
            this.rowStates.sort(ROW_STATE_COMPARATOR);
        }
        boolean bl2 = false;
        int positive = 0;
        for (StatusEffectInstance effect : this.effects) {
            if (((StatusEffect)effect.getEffectType().comp_349()).getCategory() == StatusEffectCategory.HARMFUL) {
                ++var10_34;
                continue;
            }
            ++positive;
        }
        if (preview) {
            groupLabel = "\u041f\u043e\u043b\u043e\u0436\u0438\u0442\u0435\u043b\u044c\u043d\u044b\u0435";
            groupCount = 1;
        } else if (var10_34 > positive) {
            groupLabel = "\u041e\u0442\u0440\u0438\u0446\u0430\u0442\u0435\u043b\u044c\u043d\u044b\u0435";
            groupCount = this.effects.size();
        } else {
            groupLabel = "\u041f\u043e\u043b\u043e\u0436\u0438\u0442\u0435\u043b\u044c\u043d\u044b\u0435";
            groupCount = this.effects.size();
        }
        return new PotionsState(this.rowStates, this.iconAlphaAnimation.get(), f, this.drag.x(), this.drag.y(), this.drag.width(), this.drag.height(), groupLabel, groupCount);
    }

    private void renderPotions(PotionsState state) {
        float x = state.x;
        float y = state.y;
        float w = state.width;
        float h = state.height;
        int bgAlpha = (int)(255.0f * state.alpha);
        Potions.drawPanel(x, y, w, h, bgAlpha, 5.0f);
        Potions.drawIosIndicator(x, y, w, h, bgAlpha);
        ScissorUtil.push(Render2DCoordinateSpace.toGuiInt(x), Render2DCoordinateSpace.toGuiInt(y), Render2DCoordinateSpace.toGuiInt(x + w), Render2DCoordinateSpace.toGuiInt(y + h));
        Potions.drawPanelHeader(x, y, w, "\u042d\u0444\u0444\u0435\u043a\u0442\u044b", "q", bgAlpha);
        float rowY = y + 20.0f;
        for (RowState row : state.rows) {
            float rowAlpha = state.alpha * row.alpha;
            int rowAlphaInt = (int)(255.0f * rowAlpha);
            float currentY = rowY + row.offset + Potions.rowAppearLift(row.alpha);
            float currentX = x + row.slide;
            float timerTextWidth = Render2D.textWidth(TEXT_FONT, row.time, 6.0f);
            float arcSize = 5.0f;
            float spacing = 2.5f;
            float boxWidth = arcSize + spacing + timerTextWidth + 8.0f;
            float boxHeight = 11.0f;
            float boxX = currentX + w - boxWidth - 6.0f;
            float boxY = currentY + (14.0f - boxHeight) / 2.0f;
            int boxAlpha = (int)((float)rowAlphaInt * 0.85f);
            Potions.drawBackground(boxX, boxY, boxWidth, boxHeight, boxAlpha, 3.0f);
            Potions.drawOutline(boxX, boxY, boxWidth, boxHeight, 0.5f, boxAlpha, 3.0f);
            int trackColor = Potions.withAlpha(BORDER_COLOR, rowAlphaInt);
            int timerColor = this.getTimerColor(row.effect, row.progress, rowAlphaInt);
            float textHeight = 5.0f;
            TimerTextAnimator.draw(TEXT_FONT, "potion_" + row.key, row.time, boxX + 4.0f, boxY + (boxHeight - textHeight) / 2.0f - 1.0f, 6.0f, timerColor);
            float arcX = boxX + boxWidth - arcSize - 4.0f;
            float arcY = boxY + (boxHeight - arcSize) / 2.0f;
            float degree = row.progress * 360.0f;
            float rotation = -90.0f + degree / 2.0f;
            Render2D.arc(arcX, arcY, arcSize, 1.2f, 360.0f, 0.0f, trackColor);
            Render2D.arc(arcX, arcY, arcSize, 1.2f, degree, rotation, timerColor);
            float iconX = currentX + 8.0f;
            float iconY = currentY + 2.5f;
            Render2D.effectIcon(row.effect, iconX, iconY, 9.0f, Potions.withAlpha(ColorUtil.rgba(255, 255, 255, 255), rowAlphaInt));
            Render2D.text(TEXT_FONT, row.name, currentX + 20.0f, currentY + 4.0f - 0.5f, 6.0f, Potions.withAlpha(TEXT_COLOR, rowAlphaInt));
        }
        ScissorUtil.pop();
    }

    private int getTimerColor(RegistryEntry<StatusEffect> effect, float progress, int rowAlpha) {
        boolean isNegative;
        boolean bl = isNegative = ((StatusEffect)effect.comp_349()).getCategory() == StatusEffectCategory.HARMFUL;
        if (isNegative) {
            return Potions.withAlpha(ColorUtil.rgba(255, 75, 75, 255), rowAlpha);
        }
        if (progress < 0.2f) {
            return Potions.withAlpha(ColorUtil.rgba(255, 170, 0, 255), rowAlpha);
        }
        return Potions.withAlpha(Potions.accentColor(), rowAlpha);
    }

    private void markRowActive(RowEntry entry, float targetY) {
        entry.active = true;
        entry.alpha.run(1.0, 0.36f, Easings.EXPO_OUT, true);
        entry.y.run(targetY, 0.32f, Easings.EXPO_OUT, true);
        entry.slide.run(0.0, 0.36f, Easings.EXPO_OUT, true);
    }

    private RowEntry row(String key, String name, String time, RegistryEntry<StatusEffect> effect, float progress, float targetY) {
        for (RowEntry entry : this.rowEntries) {
            if (!entry.key.equals(key)) continue;
            entry.name = name;
            entry.time = time;
            entry.effect = effect;
            entry.progress = progress;
            return entry;
        }
        RowEntry entry = new RowEntry(key, name, time, effect, progress);
        entry.alpha.set(0.0);
        entry.y.set(targetY + 12.0f);
        entry.slide.set(-16.0);
        this.rowEntries.add(entry);
        this.entryMap.put(key, entry);
        return entry;
    }

    private String getEffectId(StatusEffectInstance effect) {
        try {
            Optional key = effect.getEffectType().getKey();
            if (key.isPresent()) {
                return ((RegistryKey)key.get()).toString();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "unknown_" + effect.hashCode();
    }

    private String getDisplayName(StatusEffectInstance effect) {
        String name = ((StatusEffect)effect.getEffectType().comp_349()).getName().getString();
        int amplifier = effect.getAmplifier();
        if (amplifier > 0) {
            return name + " " + (amplifier + 1);
        }
        return name;
    }

    private String formatDuration(int ticks) {
        if (ticks == -1) {
            return "\u0432\u20ac\u045b";
        }
        int totalSeconds = ticks / 20;
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return minutes + ":" + String.format("%02d", seconds);
    }

    private void updatePreviewEffects() {
        long second = System.currentTimeMillis() / 1000L;
        if (second != this.previewIconSecond) {
            this.previewIconSecond = second;
            this.previewEffect = PREVIEW_EFFECTS.get(ThreadLocalRandom.current().nextInt(PREVIEW_EFFECTS.size()));
        }
    }

    private record PotionsState(List<RowState> rows, float iconAlpha, float alpha, float x, float y, float width, float height, String groupLabel, int groupCount) {
    }

    private static final class RowEntry {
        private final String key;
        private final SmoothAnimation alpha = new SmoothAnimation();
        private final SmoothAnimation y = new SmoothAnimation();
        private final SmoothAnimation slide = new SmoothAnimation();
        private String name;
        private String time;
        private RegistryEntry<StatusEffect> effect;
        private float progress;
        private boolean active;

        private RowEntry(String key, String name, String time, RegistryEntry<StatusEffect> effect, float progress) {
            this.key = key;
            this.name = name;
            this.time = time;
            this.effect = effect;
            this.progress = progress;
        }
    }

    private record RowState(String key, String name, String time, RegistryEntry<StatusEffect> effect, float progress, float offset, float slide, float alpha) {
    }
}

