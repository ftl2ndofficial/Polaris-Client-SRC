package polaris.screens.clickgui.impl.module;

import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.Module;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public class ModuleOption {
    private static final float OPTION_GAP = 1.0f;
    private static final float AFTER_OPTIONS_GAP = -2.0f;
    private final Module module;
    private final List<ClickGuiOption> settings;
    private final SmoothAnimation settingsAnimation = new SmoothAnimation();
    private final SmoothAnimation bindAnimation = new SmoothAnimation();
    private final SmoothAnimation enabledAnimation = new SmoothAnimation();
    private final BindSetting bindSetting;
    private boolean settingsExpanded;
    private boolean binding;
    private float settingsProgress;
    private float bindProgress;
    private float rowX;
    private float rowY;
    private float rowWidth;
    private float rowHeight;
    private float rowClickX;
    private float rowClickY;
    private float rowClickWidth;
    private float rowClickHeight;
    private boolean rowInteractive;

    public ModuleOption(Module module, List<ClickGuiOption> settings) {
        this.module = module;
        this.settings = settings == null ? List.of() : settings;
        this.bindSetting = module.getBindSetting();
        this.settingsAnimation.set(0.0);
        this.bindAnimation.set(0.0);
        this.enabledAnimation.set(module.isEnabled() ? 1.0 : 0.0);
    }

    public void updateAnimation() {
        this.settingsAnimation.run(this.settingsExpanded ? 1.0 : 0.0, 0.24, Easings.CUBIC_OUT, true);
        this.settingsAnimation.update();
        this.settingsProgress = this.settingsAnimation.get();
        this.bindAnimation.run(this.binding ? 1.0 : 0.0, 0.18, Easings.CUBIC_OUT, true);
        this.bindAnimation.update();
        this.bindProgress = this.bindAnimation.get();
        this.enabledAnimation.run(this.module.isEnabled() ? 1.0 : 0.0, 0.22, Easings.CUBIC_OUT, true);
        this.enabledAnimation.update();
        for (ClickGuiOption option : this.settings) {
            option.updateVisibility();
        }
    }

    public void renderRow(float panelX, float rowY, float panelWidth, float rowHeight, float scale, float alpha) {
        this.rowX = panelX;
        this.rowY = rowY;
        this.rowWidth = panelWidth;
        this.rowHeight = rowHeight * scale;
        this.rowInteractive = alpha > 0.01f && panelWidth > 0.0f && this.rowHeight > 0.0f;
        float enabledProgress = this.enabledAnimation.get();
        int moduleColor = Math.round(185.0f + 70.0f * enabledProgress);
        int textColor = this.color(moduleColor, moduleColor, moduleColor, (int)(255.0f * (1.0f - this.bindProgress)), alpha);
        float moduleTextX = panelX + 11.0f * scale;
        float moduleTextY = rowY + 5.3f * scale;
        float moduleTextWidth = Render2D.textWidth(FontType.SEMIBOLD, this.module.getName(), 8.0f);
        float clickPaddingY = 3.0f * scale;
        this.rowClickX = moduleTextX;
        this.rowClickY = moduleTextY - clickPaddingY;
        this.rowClickWidth = moduleTextWidth;
        this.rowClickHeight = 8.0f + clickPaddingY * 2.0f;
        Render2D.rect(panelX + 7.5f * scale, rowY + 6.5f * scale, 1.0f * scale, 8.0f * scale, 0.0f, this.color(moduleColor, moduleColor, moduleColor, (int)(50.0f * (1.0f - this.bindProgress)), alpha));
        Render2D.text(FontType.SEMIBOLD, this.module.getName(), moduleTextX, moduleTextY, 8.0f, textColor);
        if (this.hasSettings()) {
            String dots = "...";
            float dotsSize = 9.0f;
            float dotsWidth = Render2D.textWidth(FontType.SEMIBOLD, dots, dotsSize);
            Render2D.text(FontType.SEMIBOLD, dots, panelX + panelWidth - dotsWidth - 14.0f * scale, rowY + 2.5f * scale, dotsSize, this.color(255, 255, 255, 210, alpha));
        }
        if (this.bindProgress > 0.01f) {
            String bindText = this.bindText();
            float bindSize = 8.0f;
            Render2D.text(FontType.SEMIBOLD, bindText, moduleTextX, moduleTextY, bindSize, this.color(255, 255, 255, (int)(255.0f * this.bindProgress), alpha));
        }
    }

    public float renderSettings(DrawContext graphics, float panelX, float settingsTop, float width, float scale, float alpha, float clipBottom) {
        float animatedHeight = this.renderSettingsBackground(panelX, settingsTop, width, scale, alpha, clipBottom);
        this.renderSettingsContent(graphics, panelX, settingsTop, width, scale, alpha, clipBottom);
        return animatedHeight;
    }

    public float renderSettingsBackground(float panelX, float settingsTop, float width, float scale, float alpha, float clipBottom) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return 0.0f;
        }
        float settingsX = panelX + 5.0f * scale;
        float settingsY = settingsTop + 2.0f * scale;
        float settingsWidth = width - 10.0f * scale;
        float settingsHeight = this.computeSettingsHeight();
        if (settingsHeight <= 0.01f) {
            return 0.0f;
        }
        float settingsFullHeight = settingsHeight * scale;
        float settingsVisibleHeight = settingsFullHeight * this.settingsProgress;
        float settingsAlpha = alpha * this.settingsProgress;
        float clippedHeight = Math.max(0.0f, Math.min(settingsVisibleHeight, clipBottom - settingsY));
        float animatedHeight = (settingsHeight + -2.0f + 2.0f) * scale * this.settingsProgress;
        if (clippedHeight <= 0.0f) {
            return animatedHeight;
        }
        Render2D.rect(settingsX, settingsY, settingsWidth, clippedHeight, 4.0f, this.color(128, 128, 128, (int)(25.0f * (1.0f - this.bindProgress)), alpha));
        return animatedHeight;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void renderSettingsContent(DrawContext graphics, float panelX, float settingsTop, float width, float scale, float alpha, float clipBottom) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return;
        }
        float settingsX = panelX + 5.0f * scale;
        float settingsY = settingsTop + 2.0f * scale;
        float settingsWidth = width - 10.0f * scale;
        float settingsHeight = this.computeSettingsHeight();
        if (settingsHeight <= 0.01f) {
            return;
        }
        float settingsFullHeight = settingsHeight * scale;
        float settingsVisibleHeight = settingsFullHeight * this.settingsProgress;
        float clippedHeight = Math.max(0.0f, Math.min(settingsVisibleHeight, clipBottom - settingsY));
        if (clippedHeight <= 0.0f) {
            return;
        }
        Render2D.pushScissor(graphics, settingsX, settingsY, settingsWidth, clippedHeight);
        try {
            float optionY = settingsY;
            for (ClickGuiOption option : this.settings) {
                float visibility = option.visibilityProgress();
                float slotHeight = (option.getHeight() + 1.0f) * scale;
                if (visibility > 0.01f) {
                    option.setFadeMultiplier(this.settingsProgress * visibility);
                    float renderY = optionY - (1.0f - visibility) * 5.0f * scale;
                    option.render(graphics, panelX + 6.0f * scale, renderY, width / scale - 12.0f, scale, alpha);
                }
                optionY += slotHeight * visibility;
            }
        }
        finally {
            Render2D.popScissor(graphics);
        }
    }

    public void renderOverlay(DrawContext graphics) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return;
        }
        for (ClickGuiOption option : this.settings) {
            float visibility = option.visibilityProgress();
            if (visibility <= 0.01f) continue;
            option.setFadeMultiplier(this.settingsProgress * visibility);
            option.renderOverlay(graphics);
        }
    }

    public void beginInteractionFrame() {
        this.rowInteractive = false;
        this.rowClickX = 0.0f;
        this.rowClickY = 0.0f;
        this.rowClickWidth = 0.0f;
        this.rowClickHeight = 0.0f;
        for (ClickGuiOption option : this.settings) {
            option.resetInteractionFrame();
        }
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        if (this.mouseClickedSettings(event, doubled)) {
            return true;
        }
        return this.mouseClickedRow(event, doubled);
    }

    public boolean mouseClickedRow(Click event, boolean doubled) {
        if (event.button() == 2 && this.isRowHovered(event.comp_4798(), event.comp_4799())) {
            this.startBinding();
            return true;
        }
        if (this.binding) {
            if (event.button() != 2) {
                this.setBind(KeyBind.mouse(event.button()));
            }
            return true;
        }
        if (event.button() == 0 && this.isRowHovered(event.comp_4798(), event.comp_4799())) {
            this.module.toggle();
            return true;
        }
        if (event.button() == 1 && this.isRowHovered(event.comp_4798(), event.comp_4799()) && this.hasSettings()) {
            this.settingsExpanded = !this.settingsExpanded;
            this.settingsAnimation.run(this.settingsExpanded ? 1.0 : 0.0, 0.24, Easings.CUBIC_OUT);
            this.closePopupsExcept(null);
            return true;
        }
        return false;
    }

    public boolean mouseClickedSettings(Click event, boolean doubled) {
        if (!this.hasSettings() || this.settingsProgress <= 0.85f) {
            return false;
        }
        ClickGuiOption handled = null;
        for (ClickGuiOption option : this.settings) {
            if (!option.isVisibleForInteraction() || !option.wantsMousePriority(event) || !option.mouseClicked(event, doubled)) continue;
            handled = option;
            break;
        }
        if (handled == null) {
            for (int i = this.settings.size() - 1; i >= 0; --i) {
                ClickGuiOption option;
                option = this.settings.get(i);
                if (!option.isVisibleForInteraction() || !option.mouseClicked(event, doubled)) continue;
                handled = option;
                break;
            }
        }
        if (handled != null) {
            this.closePopupsExcept(handled);
            return true;
        }
        this.closePopupsExcept(null);
        return false;
    }

    public boolean mouseClickedPopup(Click event, boolean doubled) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return false;
        }
        boolean hasOpenPopup = false;
        ClickGuiOption handled = null;
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            ClickGuiOption option = this.settings.get(i);
            if (!option.isVisibleForRender() || !option.hasOpenPopup()) continue;
            hasOpenPopup = true;
            if (!option.wantsMousePriority(event) || !option.mouseClicked(event, doubled)) continue;
            handled = option;
            break;
        }
        if (handled != null) {
            this.closePopupsExcept(handled);
            return true;
        }
        if (hasOpenPopup) {
            this.closePopupsExcept(null);
            return true;
        }
        return false;
    }

    public boolean mouseReleased(Click event) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return false;
        }
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            ClickGuiOption option = this.settings.get(i);
            if (!option.isVisibleForInteraction() || !option.mouseReleased(event)) continue;
            return true;
        }
        return false;
    }

    public boolean mouseDragged(Click event, double dragX, double dragY) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return false;
        }
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            ClickGuiOption option = this.settings.get(i);
            if (!option.isVisibleForInteraction() || !option.mouseDragged(event, dragX, dragY)) continue;
            return true;
        }
        return false;
    }

    public boolean keyPressed(KeyInput event) {
        if (this.binding) {
            if (event.comp_4795() == 261 || event.comp_4795() == 259 || event.comp_4795() == 256) {
                this.setBind(KeyBind.NONE);
            } else {
                this.setBind(KeyBind.keyboard(event.comp_4795()));
            }
            return true;
        }
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return false;
        }
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            ClickGuiOption option = this.settings.get(i);
            if (!option.isVisibleForInteraction() || !option.keyPressed(event)) continue;
            return true;
        }
        return false;
    }

    public boolean charTyped(CharInput event) {
        if (!this.hasSettings() || this.settingsProgress <= 0.01f) {
            return false;
        }
        for (int i = this.settings.size() - 1; i >= 0; --i) {
            ClickGuiOption option = this.settings.get(i);
            if (!option.isVisibleForInteraction() || !option.charTyped(event)) continue;
            return true;
        }
        return false;
    }

    public float getAnimatedExtraHeight() {
        if (!this.hasSettings()) {
            return 0.0f;
        }
        float settingsHeight = this.computeSettingsHeight();
        if (settingsHeight <= 0.01f) {
            return 0.0f;
        }
        return (settingsHeight + -2.0f + 2.0f) * this.settingsProgress;
    }

    public boolean hasSettings() {
        return !this.settings.isEmpty();
    }

    public void revealSettings() {
        if (!this.hasSettings()) {
            return;
        }
        this.settingsExpanded = true;
        this.settingsAnimation.run(1.0, 0.18, Easings.CUBIC_OUT);
    }

    private float computeSettingsHeight() {
        float height = 0.0f;
        for (ClickGuiOption option : this.settings) {
            float visibility = option.visibilityProgress();
            if (visibility <= 0.01f) continue;
            height += (option.getHeight() + 1.0f) * visibility;
        }
        return height <= 0.01f ? 0.0f : height + 1.0f;
    }

    private boolean isRowHovered(double mouseX, double mouseY) {
        return this.rowInteractive && mouseX >= (double)this.rowClickX && mouseX <= (double)(this.rowClickX + this.rowClickWidth) && mouseY >= (double)this.rowClickY && mouseY <= (double)(this.rowClickY + this.rowClickHeight);
    }

    private void startBinding() {
        this.binding = true;
        this.bindAnimation.run(1.0, 0.18, Easings.CUBIC_OUT);
        this.closePopupsExcept(null);
    }

    private void setBind(KeyBind bind) {
        this.bindSetting.setValue(bind);
        this.binding = false;
        this.bindAnimation.run(0.0, 0.18, Easings.CUBIC_OUT);
    }

    private String bindText() {
        if (!((KeyBind)this.bindSetting.getValue()).isBound()) {
            return "...";
        }
        return ((KeyBind)this.bindSetting.getValue()).getDisplayName() + "...";
    }

    private void closePopupsExcept(ClickGuiOption keepOpen) {
        for (ClickGuiOption option : this.settings) {
            if (option == keepOpen) continue;
            option.closePopup();
        }
    }

    private int color(int red, int green, int blue, int alpha, float alphaMultiplier) {
        return ColorUtil.rgba(red, green, blue, (int)((float)alpha * alphaMultiplier));
    }
}

