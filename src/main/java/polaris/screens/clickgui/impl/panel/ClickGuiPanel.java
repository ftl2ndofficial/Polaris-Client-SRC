package polaris.screens.clickgui.impl.panel;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.manager.Manager;
import polaris.screens.clickgui.impl.module.ModuleOption;
import polaris.screens.clickgui.impl.module.ModuleOptionFactory;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class ClickGuiPanel {
    private static final float HEADER_HEIGHT = 34.0f;
    private static final float ROW_HEIGHT = 18.0f;
    private static final float BOTTOM_PADDING = 7.0f;
    private static final float FIXED_HEIGHT = 280.0f;
    private static final float SCROLL_STEP = 24.0f;
    private final ModuleCategory category;
    private final Map<Module, ModuleOption> options = new IdentityHashMap<Module, ModuleOption>();
    private final SmoothAnimation xAnimation = new SmoothAnimation();
    private final SmoothAnimation scrollAnimation = new SmoothAnimation();
    private float scrollTarget;
    private float scrollLimit;
    private float lastX;
    private float lastY;
    private float lastWidth;
    private float lastHeight;
    private float lastScale = 1.0f;

    public ClickGuiPanel(ModuleCategory category) {
        this.category = category;
    }

    public ModuleCategory category() {
        return this.category;
    }

    public void snapX(float x) {
        this.xAnimation.set(x);
    }

    public float animatedX(float targetX) {
        this.xAnimation.run(targetX, 0.18, Easings.CUBIC_OUT, true);
        this.xAnimation.update();
        return this.xAnimation.get();
    }

    public float currentX() {
        return this.xAnimation.get();
    }

    public void updateAnimations() {
        List<Module> modules = this.modules();
        for (Module module : modules) {
            this.optionFor(module).updateAnimation();
        }
        this.updateScroll();
    }

    public float height() {
        return 280.0f;
    }

    public float contentHeight() {
        float rowsHeight = 0.0f;
        List<Module> modules = this.modules();
        for (Module module : modules) {
            ModuleOption option = this.optionFor(module);
            rowsHeight += 18.0f + option.getAnimatedExtraHeight();
        }
        return rowsHeight;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderShell(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.rememberBounds(x, y, width, height, scale);
        Render2D.blur(x, y, width *= scale, height *= scale, 12.0f * scale, 1.0f, 1.0f, ClickGuiPanel.color(0, 0, 0, 255, alpha));
        float contentTop = y + 34.0f * scale;
        float bottom = y + height - 7.0f * scale;
        float rowY = contentTop - this.scrollAnimation.get() * scale;
        float rowHeight = 18.0f * scale;
        List<Module> modules = this.modules();
        Render2D.pushScissor(graphics, x, contentTop, width, Math.max(0.0f, bottom - contentTop));
        try {
            for (Module module : modules) {
                ModuleOption option = this.optionFor(module);
                float extraHeight = option.getAnimatedExtraHeight() * scale;
                float blockBottom = rowY + rowHeight + extraHeight;
                if (blockBottom > contentTop && rowY < bottom) {
                    option.renderSettingsBackground(x, rowY + rowHeight, width, scale, ClickGuiPanel.textAlpha(alpha), bottom);
                }
                rowY = blockBottom;
            }
        }
        finally {
            Render2D.popScissor(graphics);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderContent(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.rememberBounds(x, y, width, height, scale);
        width *= scale;
        height *= scale;
        List<Module> modules = this.modules();
        for (Module module : modules) {
            this.optionFor(module).beginInteractionFrame();
        }
        float textAlpha = ClickGuiPanel.textAlpha(alpha);
        if (textAlpha <= 0.0f) {
            return;
        }
        Render2D.text(FontType.SEMIBOLD, this.category.getDisplayName(), x + 11.0f * scale, y + 10.0f * scale, 9.0f, ClickGuiPanel.color(255, 255, 255, 255, textAlpha));
        String categoryIcon = this.categoryIcon();
        if (!categoryIcon.isEmpty()) {
            float iconSize = 12.0f;
            float iconWidth = Render2D.textWidth(FontType.MAINMENUSCREEN, categoryIcon, iconSize);
            Render2D.text(FontType.MAINMENUSCREEN, categoryIcon, x + width - iconWidth - 11.0f * scale, y + 8.0f * scale, iconSize, ClickGuiPanel.color(255, 255, 255, 230, textAlpha));
        }
        float contentTop = y + 34.0f * scale;
        float bottom = y + height - 7.0f * scale;
        Render2D.pushScissor(graphics, x, contentTop, width, Math.max(0.0f, bottom - contentTop));
        try {
            float rowY = contentTop - this.scrollAnimation.get() * scale;
            float rowHeight = 18.0f * scale;
            for (Module module : modules) {
                ModuleOption option = this.optionFor(module);
                float extraHeight = option.getAnimatedExtraHeight() * scale;
                if (rowY + rowHeight > contentTop && rowY < bottom) {
                    option.renderRow(x, rowY, width, 18.0f, scale, textAlpha);
                }
                if (rowY + rowHeight + extraHeight > contentTop && rowY + rowHeight < bottom) {
                    option.renderSettingsContent(graphics, x, rowY + rowHeight, width, scale, textAlpha, bottom);
                }
                rowY += rowHeight + extraHeight;
            }
        }
        finally {
            Render2D.popScissor(graphics);
        }
    }

    public void renderOverlays(DrawContext graphics) {
        List<Module> modules = this.modules();
        for (Module module : modules) {
            this.optionFor(module).renderOverlay(graphics);
        }
    }

    public boolean reveal(Module target) {
        if (target == null || target.getCategory() != this.category) {
            return false;
        }
        this.optionFor(target).revealSettings();
        return true;
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.mouseClickedPopup(event, doubled)) {
            return true;
        }
        return this.mouseClickedControls(event, doubled);
    }

    public boolean mouseClickedPopup(Click event, boolean doubled) {
        List<Module> modules = this.modules();
        for (int i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).mouseClickedPopup(event, doubled)) continue;
            return true;
        }
        return false;
    }

    public boolean mouseClickedControls(Click event, boolean doubled) {
        int i;
        if (!this.containsContent(event.comp_4798(), event.comp_4799())) {
            return false;
        }
        List<Module> modules = this.modules();
        for (i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).mouseClickedSettings(event, doubled)) continue;
            return true;
        }
        for (i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).mouseClickedRow(event, doubled)) continue;
            return true;
        }
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollY) {
        if (!this.containsPanel(mouseX, mouseY)) {
            return false;
        }
        this.scrollTarget = ClickGuiPanel.clamp(this.scrollTarget - (float)scrollY * 24.0f, 0.0f, this.scrollLimit);
        this.scrollAnimation.run(this.scrollTarget, 0.22, Easings.CUBIC_OUT, true);
        return true;
    }

    public boolean mouseReleased(Click event) {
        List<Module> modules = this.modules();
        for (int i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).mouseReleased(event)) continue;
            return true;
        }
        return false;
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        List<Module> modules = this.modules();
        for (int i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).mouseDragged(event, dragX, dragY)) continue;
            return true;
        }
        return false;
    }

    public boolean keyPressed(KeyInput event) {
        List<Module> modules = this.modules();
        for (int i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).keyPressed(event)) continue;
            return true;
        }
        return false;
    }

    public boolean charTyped(CharInput event) {
        List<Module> modules = this.modules();
        for (int i = modules.size() - 1; i >= 0; --i) {
            if (!this.optionFor(modules.get(i)).charTyped(event)) continue;
            return true;
        }
        return false;
    }

    public void warmupText() {
        Render2D.warmupText(FontType.SEMIBOLD, this.category.getDisplayName(), 9.0f);
        String categoryIcon = this.categoryIcon();
        if (!categoryIcon.isEmpty()) {
            Render2D.warmupText(FontType.MAINMENUSCREEN, categoryIcon, 12.0f);
        }
        for (Module module : this.modules()) {
            Render2D.warmupText(FontType.SEMIBOLD, module.getName(), 8.0f);
            for (Setting<?> setting : module.getSettings()) {
                Render2D.warmupText(FontType.SEMIBOLD, setting.getName(), 7.2f);
                ClickGuiPanel.warmupSettingValue(setting);
            }
        }
    }

    private List<Module> modules() {
        ModuleManager moduleManager = Manager.getModules();
        return moduleManager == null ? List.of() : moduleManager.getByCategory(this.category);
    }

    private ModuleOption optionFor(Module module) {
        return this.options.computeIfAbsent(module, ModuleOptionFactory::create);
    }

    private void updateScroll() {
        this.scrollLimit = Math.max(0.0f, this.contentHeight() - this.contentViewportHeight());
        this.scrollTarget = ClickGuiPanel.clamp(this.scrollTarget, 0.0f, this.scrollLimit);
        this.scrollAnimation.run(this.scrollTarget, 0.22, Easings.CUBIC_OUT, true);
        this.scrollAnimation.update();
    }

    private float contentViewportHeight() {
        return Math.max(1.0f, 239.0f);
    }

    private void rememberBounds(float x, float y, float width, float height, float scale) {
        this.lastX = x;
        this.lastY = y;
        this.lastWidth = width * scale;
        this.lastHeight = height * scale;
        this.lastScale = scale;
    }

    private boolean containsPanel(double mouseX, double mouseY) {
        return mouseX >= (double)this.lastX && mouseX <= (double)(this.lastX + this.lastWidth) && mouseY >= (double)this.lastY && mouseY <= (double)(this.lastY + this.lastHeight);
    }

    private boolean containsContent(double mouseX, double mouseY) {
        float top = this.lastY + 34.0f * this.lastScale;
        float bottom = this.lastY + this.lastHeight - 7.0f * this.lastScale;
        return mouseX >= (double)this.lastX && mouseX <= (double)(this.lastX + this.lastWidth) && mouseY >= (double)top && mouseY <= (double)bottom;
    }

    private String categoryIcon() {
        return switch (this.category) {
            case ModuleCategory.COMBAT -> "r";
            case ModuleCategory.MOVEMENT -> "j";
            case ModuleCategory.VISUAL -> "a";
            case ModuleCategory.PLAYER -> "t";
            case ModuleCategory.MISC -> "d";
            default -> "";
        };
    }

    private static void warmupSettingValue(Setting<?> setting) {
        if (setting instanceof ModeSetting) {
            ModeSetting modeSetting = (ModeSetting)setting;
            Render2D.warmupText(FontType.SEMIBOLD, (String)modeSetting.getValue(), 6.5f);
            for (String mode : modeSetting.getModes()) {
                Render2D.warmupText(FontType.SEMIBOLD, mode, 6.4f);
            }
            return;
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting multiModeSetting = (MultiModeSetting)setting;
            Render2D.warmupText(FontType.SEMIBOLD, multiModeSetting.selectedCount() + " selected", 6.5f);
            for (String mode : multiModeSetting.getModes()) {
                Render2D.warmupText(FontType.SEMIBOLD, mode, 6.4f);
            }
            return;
        }
        Object value = setting.getValue();
        if (value != null) {
            Render2D.warmupText(FontType.SEMIBOLD, String.valueOf(value), 6.5f);
        }
    }

    private float outlineShinePhase() {
        int index = this.category.ordinal();
        long cycle = 2900L + (long)index * 240L;
        float basePhase = (float)(System.currentTimeMillis() % cycle) / (float)cycle;
        float stagger = (float)index * 0.173f % 1.0f;
        float phase = (basePhase + stagger) % 1.0f;
        return phase * 0.998f;
    }

    private static float textAlpha(float alpha) {
        if (alpha <= 0.001f) {
            return 0.0f;
        }
        return alpha * alpha * (3.0f - 2.0f * alpha);
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int color(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, (int)((float)alpha * alphaMultiplier));
    }
}

