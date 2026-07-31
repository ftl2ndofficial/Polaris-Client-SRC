package polaris.screens.clickgui.impl.options;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.BooleanSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;

public class BooleanOption
extends ClickGuiOption {
    private final SmoothAnimation toggleAnimation = new SmoothAnimation();
    private final BooleanSetting setting;
    private boolean enabled;
    private float switchX;
    private float switchY;
    private float switchWidth;
    private float switchHeight;

    public BooleanOption(BooleanSetting setting) {
        super(setting.getName());
        this.setting = setting;
        this.enabled = (Boolean)setting.getValue();
        this.toggleAnimation.set(this.enabled ? 1.0 : 0.0);
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.enabled = (Boolean)this.setting.getValue();
        this.switchWidth = 22.0f * scale;
        this.switchHeight = 12.0f * scale;
        this.switchX = x + width - this.switchWidth - 6.0f * scale;
        this.switchY = y + 6.0f * scale;
        this.toggleAnimation.run(this.enabled ? 1.0 : 0.0, 0.18, Easings.CUBIC_OUT, true);
        this.toggleAnimation.update();
        float progress = this.toggleAnimation.get();
        float knobX = this.switchX + (2.0f + 10.0f * progress) * scale;
        this.renderBooleanGlass(this.switchX, this.switchY, this.switchWidth, this.switchHeight, 5.0f * scale, alpha, progress);
        Render2D.rect(knobX, this.switchY + 2.0f * scale, 8.0f * scale, 8.0f * scale, 3.0f * scale, this.color(255, 255, 255, 245, alpha));
        float iconSize = 15.0f;
        this.renderGuiIcon("T", x + 3.5f * scale, this.switchY - 4.0f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "boolean", x + 15.5f * scale, this.switchY + 1.0f * scale, 7.2f, this.switchX - 4.0f * scale, y, height);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return false;
        }
        if (this.hovered(event.comp_4798(), event.comp_4799(), this.switchX - 2.0f * this.scale, this.switchY - 2.0f * this.scale, this.switchWidth + 4.0f * this.scale, this.switchHeight + 4.0f * this.scale)) {
            this.enabled = !this.enabled;
            this.setting.setValue(this.enabled);
            this.toggleAnimation.run(this.enabled ? 1.0 : 0.0, 0.18, Easings.CUBIC_OUT);
            return true;
        }
        return false;
    }

    private void renderBooleanGlass(float x, float y, float width, float height, float radius, float alpha, float progress) {
        Render2D.glass(x, y, width, height, radius, this.color(255, 255, 255, 72, alpha), 0.64f * alpha, 42.0f, this.color(255, 255, 255, 150, alpha), 0.16f * alpha, true, 0.22f, 0.003f, 1.0f, 0.0f);
        Render2D.glassOutline(x, y, width, height, radius, 0.9f, this.color(255, 255, 255, 176, alpha), 1.0f, 35.0f, this.color(168, 168, 174, 118, alpha), 0.42f * alpha, false, 0.45f, 0.0015f, 1.0f, 0.0f);
    }
}

