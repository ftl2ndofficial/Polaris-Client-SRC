package polaris.screens.clickgui.impl.options;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;

public class MultiOption
extends ClickGuiOption {
    private final String[] values;
    private final SmoothAnimation openAnimation = new SmoothAnimation();
    private final MultiModeSetting setting;
    private boolean open;
    private float controlX;
    private float controlY;
    private float controlWidth;
    private float controlHeight;

    public MultiOption(MultiModeSetting setting) {
        super(setting.getName());
        this.setting = setting;
        this.values = (String[])setting.getModes().toArray(String[]::new);
        this.openAnimation.set(0.0);
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.controlWidth = 58.0f * scale;
        this.controlHeight = 13.0f * scale;
        this.controlX = x + width - this.controlWidth - 5.0f * scale;
        this.controlY = y + 5.5f * scale;
        this.renderGlassControl(this.controlX, this.controlY, this.controlWidth, this.controlHeight, 3.5f * scale, alpha);
        this.renderScrollingText(graphics, "multi:value", this.selectedLabel(), this.controlX + 4.0f * scale, this.controlY + 2.5f * scale, 6.5f, this.color(255, 255, 255, 245, alpha), this.controlX + 4.0f * scale, this.controlY, this.controlWidth - 8.0f * scale, this.controlHeight, this.controlX, this.controlY, this.controlWidth, this.controlHeight);
        float iconSize = 9.0f;
        this.renderGuiIcon("I", x + 3.0f * scale, this.controlY + 2.5f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "multi", x + 15.5f * scale, this.controlY + 2.0f * scale, 7.2f, this.controlX - 4.0f * scale, y, height);
    }

    @Override
    public void renderOverlay(DrawContext graphics) {
        this.openAnimation.update();
        float progress = this.openAnimation.get();
        if (progress <= 0.01f) {
            return;
        }
        float itemHeight = 15.0f * this.scale;
        float popupY = this.controlY + this.controlHeight + 2.0f * this.scale;
        float visibleHeight = (float)this.values.length * itemHeight;
        float popupAlpha = this.alpha * progress;
        float radius = 5.0f * this.scale;
        Render2D.blur(this.controlX, popupY, this.controlWidth, visibleHeight, radius, 1.0f, 1.0f, this.color(255, 255, 255, 255, popupAlpha));
        Render2D.glass(this.controlX, popupY, this.controlWidth, visibleHeight, radius, this.color(255, 255, 255, 68, popupAlpha), 0.58f * popupAlpha, 42.0f, this.color(255, 255, 255, 142, popupAlpha), 0.12f * popupAlpha, true, 0.22f, 0.003f, 1.0f, 0.0f);
        Render2D.rect(this.controlX, popupY, this.controlWidth, visibleHeight, radius, this.color(45, 45, 45, 72, popupAlpha), this.color(18, 18, 18, 28, popupAlpha), this.color(45, 45, 45, 72, popupAlpha), this.color(18, 18, 18, 28, popupAlpha));
        Render2D.glassOutline(this.controlX, popupY, this.controlWidth, visibleHeight, radius, 0.9f * this.scale, this.color(255, 255, 255, 160, popupAlpha), 1.0f, 35.0f, this.color(168, 168, 174, 118, popupAlpha), 0.42f * popupAlpha, false, 0.45f, 0.0015f, 1.0f, 0.0f);
        Render2D.pushScissor(graphics, this.controlX, popupY, this.controlWidth, visibleHeight);
        for (int i = 0; i < this.values.length; ++i) {
            float itemY = popupY + (float)i * itemHeight;
            boolean selected = this.setting.isSelected(this.values[i]);
            this.renderScrollingText(graphics, "multi:popup:" + i, this.values[i], this.controlX + 5.0f * this.scale, itemY + 4.0f * this.scale, 6.4f, selected ? this.color(255, 255, 255, 255, popupAlpha) : this.color(205, 205, 210, 205, popupAlpha), this.controlX + 5.0f * this.scale, itemY, this.controlWidth - 10.0f * this.scale, itemHeight, this.controlX, itemY, this.controlWidth, itemHeight);
        }
        Render2D.popScissor(graphics);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        float itemHeight;
        float popupY;
        if (event.button() != 0) {
            return false;
        }
        double mouseX = event.comp_4798();
        double mouseY = event.comp_4799();
        if (this.isPopupVisible() && this.hovered(mouseX, mouseY, this.controlX, popupY = this.controlY + this.controlHeight + 2.0f * this.scale, this.controlWidth, (float)this.values.length * (itemHeight = 15.0f * this.scale))) {
            int index = Math.max(0, Math.min(this.values.length - 1, (int)((mouseY - (double)popupY) / (double)itemHeight)));
            this.setting.setSelected(this.values[index], !this.setting.isSelected(this.values[index]));
            return true;
        }
        if (this.hovered(mouseX, mouseY, this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
            this.setOpen(!this.open);
            return true;
        }
        if (this.open) {
            this.setOpen(false);
        }
        return false;
    }

    @Override
    public boolean wantsMousePriority(Click event) {
        if (!this.isPopupVisible()) {
            return false;
        }
        float itemHeight = 15.0f * this.scale;
        float popupY = this.controlY + this.controlHeight + 2.0f * this.scale;
        return this.hovered(event.comp_4798(), event.comp_4799(), this.controlX, popupY, this.controlWidth, (float)this.values.length * itemHeight);
    }

    @Override
    public boolean hasOpenPopup() {
        return this.isPopupVisible();
    }

    @Override
    public void closePopup() {
        if (this.open) {
            this.setOpen(false);
        }
    }

    private String selectedLabel() {
        int count = this.setting.selectedCount();
        return count == 1 ? "1 selected" : count + " selected";
    }

    private boolean isPopupVisible() {
        return this.open || this.openAnimation.get() > 0.01f || this.openAnimation.isAlive();
    }

    private void setOpen(boolean open) {
        if (this.open == open) {
            return;
        }
        this.open = open;
        this.openAnimation.run(open ? 1.0 : 0.0, 0.16, Easings.CUBIC_OUT);
    }
}

