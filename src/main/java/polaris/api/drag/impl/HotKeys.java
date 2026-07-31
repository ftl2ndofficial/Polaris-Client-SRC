package polaris.api.drag.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import polaris.api.drag.impl.HudPanel;
import polaris.api.drag.impl.HudRenderCompat;
import polaris.api.drag.impl.HudTheme;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.visual.Hud;
import polaris.manager.Manager;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.font.FontType;

public final class HotKeys
extends HudPanel {
    private static final float ROW_STEP = 14.0f;
    private static final float PANEL_ANIM = 0.3f;
    private static final float HEADER_HEIGHT = 20.0f;
    private static final Comparator<Module> MODULE_NAME_COMPARATOR = Comparator.comparing(Module::getName);
    private static final Comparator<RowState> ROW_STATE_COMPARATOR = Comparator.comparingDouble(RowState::offset);
    private final List<RowEntry> rowEntries = new ArrayList<RowEntry>();
    private final List<Module> activeModules = new ArrayList<Module>();
    private final List<RowState> rowStates = new ArrayList<RowState>();
    private final SmoothAnimation panelAnimation = new SmoothAnimation();
    private final SmoothAnimation iconAlphaAnimation = new SmoothAnimation();
    private boolean iconAlphaForward = true;

    public HotKeys() {
        super("hotkeys", "HotKeys", 300.0f, 40.0f, 80.0f, 23.0f);
    }

    @Override
    public void render() {
        HotKeysState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderPanel(state);
    }

    private HotKeysState logics() {
        this.activeModules.clear();
        ModuleManager manager = Manager.getModules();
        if (manager != null) {
            for (Module module : manager.getModules()) {
                if (!module.isEnabled() || module.isHidden() || module.getBind() == null || !module.getBind().isBound()) continue;
                this.activeModules.add(module);
            }
        }
        if (this.activeModules.size() > 1) {
            this.activeModules.sort(MODULE_NAME_COMPARATOR);
        }
        boolean preview = this.activeModules.isEmpty() && this.editPreview();
        boolean targetVisible = !this.activeModules.isEmpty() || preview;
        this.drag.hitExpansion(0.0f, 17.0f, 0.0f, 0.0f);
        this.panelAnimation.update();
        this.panelAnimation.run(targetVisible ? 1.0 : 0.0, 0.3f, targetVisible ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        this.iconAlphaAnimation.update();
        if (!this.iconAlphaAnimation.isAlive()) {
            this.iconAlphaAnimation.run(this.iconAlphaForward ? 1.0 : 0.0, 1.55, Easings.EXPO_IN_OUT);
            this.iconAlphaForward = !this.iconAlphaForward;
        }
        for (RowEntry rowEntry : this.rowEntries) {
            rowEntry.active = false;
            rowEntry.alpha.update();
            rowEntry.y.update();
            rowEntry.slide.update();
        }
        int targetRows = 0;
        if (preview) {
            RowEntry rowEntry = this.row("__preview", "\u041f\u0440\u0438\u043c\u0435\u0440 \u041c\u043e\u0434\u0443\u043b\u044f", "R", ModuleCategory.COMBAT.icon(), 6.0f, 0.0f);
            this.markRowActive(rowEntry, 0.0f);
            targetRows = 1;
        } else {
            for (Module module : this.activeModules) {
                String bind = this.shortBind(module.getBind());
                String icon = module.getCategory() != null ? module.getCategory().icon() : ModuleCategory.MISC.icon();
                float targetY = (float)targetRows * 14.0f;
                RowEntry entry3 = this.row(module.getName(), module.getName(), bind, icon, 6.0f, targetY);
                this.markRowActive(entry3, targetY);
                ++targetRows;
            }
        }
        for (RowEntry entry4 : this.rowEntries) {
            if (entry4.active) continue;
            entry4.alpha.run(0.0, 0.28f, Easings.EXPO_IN, true);
            entry4.slide.run(10.0, 0.28f, Easings.EXPO_IN, true);
        }
        this.rowEntries.removeIf(entry -> !entry.active && entry.alpha.get() <= 0.01f && !entry.alpha.isAlive());
        float f = this.panelAnimation.get();
        boolean visible = targetVisible || f > 0.01f || !this.rowEntries.isEmpty();
        this.contentVisible(visible);
        if (!visible) {
            return null;
        }
        float width = 80.0f;
        float contentRows = 0.0f;
        for (RowEntry entry2 : this.rowEntries) {
            float a = entry2.alpha.get();
            if (!(a > 0.01f) && !entry2.active) continue;
            contentRows += a;
            width = Math.max(width, Render2D.textWidth(TEXT_FONT, entry2.name, 6.0f) + Render2D.textWidth(TEXT_FONT, entry2.bind, 6.0f) + 64.0f);
        }
        float totalHeight = 20.0f + Math.max(contentRows, 0.15f) * 14.0f + 4.0f;
        this.size(width, totalHeight);
        this.rowStates.clear();
        for (RowEntry entry5 : this.rowEntries) {
            float alpha = entry5.alpha.get();
            if (!(alpha > 0.01f) && !entry5.active) continue;
            this.rowStates.add(new RowState(entry5.name, entry5.bind, entry5.icon, entry5.bindSize, entry5.y.get(), entry5.slide.get(), alpha));
        }
        if (this.rowStates.size() > 1) {
            this.rowStates.sort(ROW_STATE_COMPARATOR);
        }
        return new HotKeysState(this.rowStates, this.iconAlphaAnimation.get(), f, this.drag.x(), this.drag.y(), this.drag.width(), this.drag.height());
    }

    private void markRowActive(RowEntry entry, float targetY) {
        entry.active = true;
        entry.alpha.run(1.0, 0.36f, Easings.EXPO_OUT, true);
        entry.y.run(targetY, 0.32f, Easings.EXPO_OUT, true);
        entry.slide.run(0.0, 0.36f, Easings.EXPO_OUT, true);
    }

    private void renderPanel(HotKeysState state) {
        float x = state.x;
        float y = state.y;
        float w = state.width;
        float h = state.height;
        int bgAlpha = (int)(255.0f * state.alpha);
        HotKeys.drawPanel(x, y, w, h, bgAlpha, 5.0f);
        HotKeys.drawIosIndicator(x, y, w, h, bgAlpha);
        ScissorUtil.push(Render2DCoordinateSpace.toGuiInt(x), Render2DCoordinateSpace.toGuiInt(y), Render2DCoordinateSpace.toGuiInt(x + w), Render2DCoordinateSpace.toGuiInt(y + h));
        HotKeys.drawPanelHeader(x, y, w, "\u0411\u0438\u043d\u0434\u044b", "C", bgAlpha);
        float rowY = y + 20.0f;
        for (RowState row : state.rows) {
            float rowAlpha = state.alpha * row.alpha;
            int rowAlphaInt = (int)(255.0f * rowAlpha);
            float currentY = rowY + row.offset + HotKeys.rowAppearLift(row.alpha);
            float currentX = x + row.slide;
            int textColor = HotKeys.withAlpha(TEXT_COLOR, rowAlphaInt);
            int accentText = HotKeys.withAlpha(TEXT_TERTIARY, rowAlphaInt);
            int iconColor = HotKeys.withAlpha(HotKeys.accentColor(), rowAlphaInt);
            float iconSize = 7.0f;
            float iconWidth = Render2D.textWidth(FontType.MAINMENUSCREEN, row.icon, iconSize);
            float iconX = currentX + 8.0f;
            float iconY = currentY + (14.0f - iconSize) / 2.0f;
            Render2D.text(FontType.MAINMENUSCREEN, row.icon, iconX, iconY, iconSize, iconColor);
            float nameSize = 6.0f;
            float nameX = iconX + iconWidth + 5.0f;
            Render2D.text(TEXT_FONT, row.name, nameX, currentY + (14.0f - nameSize) / 2.0f - 0.5f, nameSize, textColor);
            float bindTextSize = 6.0f;
            float bindWidth = Render2D.textWidth(TEXT_FONT, row.bind, bindTextSize);
            float boxW = Math.max(13.0f, bindWidth + 9.0f);
            float boxH = 9.0f;
            float boxRadius = 2.5f;
            float boxX = currentX + w - boxW - 6.0f;
            float boxY = currentY + (14.0f - boxH) / 2.0f;
            int boxAlpha = (int)((float)rowAlphaInt * 0.85f);
            HudTheme theme = HudTheme.current();
            int boxColor = theme.backgroundWithAlpha(Math.round((float)boxAlpha * theme.hudOpacity));
            HudRenderCompat.background(boxX, boxY, boxW, boxH, boxRadius, HudTheme.BLUR_RADIUS, 1.2f, boxColor);
            if (!Hud.isGlassMode()) {
                Render2D.outline(boxX, boxY, boxW, boxH, boxRadius, 0.5f, theme.outlineWithAlpha((int)((float)boxAlpha * 0.55f)));
            }
            Render2D.text(TEXT_FONT, row.bind, boxX + (boxW - bindWidth) / 2.0f, boxY + (boxH - bindTextSize) / 2.0f - 0.5f, bindTextSize, accentText);
        }
        ScissorUtil.pop();
    }

    private RowEntry row(String key, String name, String bind, String icon, float bindSize, float targetY) {
        for (RowEntry entry : this.rowEntries) {
            if (!entry.key.equals(key)) continue;
            entry.name = name;
            entry.bind = bind;
            entry.icon = icon;
            entry.bindSize = bindSize;
            return entry;
        }
        RowEntry entry = new RowEntry(key, name, bind, icon, bindSize);
        entry.alpha.set(0.0);
        entry.y.set(targetY + 12.0f);
        entry.slide.set(-16.0);
        this.rowEntries.add(entry);
        return entry;
    }

    private record HotKeysState(List<RowState> rows, float iconAlpha, float alpha, float x, float y, float width, float height) {
    }

    private static final class RowEntry {
        private final String key;
        private final SmoothAnimation alpha = new SmoothAnimation();
        private final SmoothAnimation y = new SmoothAnimation();
        private final SmoothAnimation slide = new SmoothAnimation();
        private String name;
        private String bind;
        private String icon;
        private float bindSize;
        private boolean active;

        private RowEntry(String key, String name, String bind, String icon, float bindSize) {
            this.key = key;
            this.name = name;
            this.bind = bind;
            this.icon = icon;
            this.bindSize = bindSize;
        }
    }

    private record RowState(String name, String bind, String icon, float bindSize, float offset, float slide, float alpha) {
    }
}

