package polaris.screens.clickgui.impl.options;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.ButtonSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;

public class ButtonOption
extends ClickGuiOption {
    private final String action;
    private final SmoothAnimation scaleAnimation = new SmoothAnimation();
    private final ButtonSetting setting;
    private float controlX;
    private float controlY;
    private float controlWidth;
    private float controlHeight;

    public ButtonOption(ButtonSetting setting, String action) {
        super(setting.getName());
        this.setting = setting;
        this.action = action;
        this.scaleAnimation.set(1.0);
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.controlWidth = 39.0f * scale;
        this.controlHeight = 13.0f * scale;
        this.controlX = x + width - this.controlWidth - 6.0f * scale;
        this.controlY = y + 5.5f * scale;
        this.scaleAnimation.update();
        float visualScale = this.scaleAnimation.get();
        float renderWidth = this.controlWidth * visualScale;
        float renderHeight = this.controlHeight * visualScale;
        float renderX = this.controlX + (this.controlWidth - renderWidth) / 2.0f;
        float renderY = this.controlY + (this.controlHeight - renderHeight) / 2.0f;
        float textSize = 6.2f * visualScale;
        float actionWidth = this.textWidth(this.action, textSize);
        float actionClipX = renderX + 4.0f * scale * visualScale;
        float actionClipWidth = renderWidth - 8.0f * scale * visualScale;
        float actionX = actionClipX + Math.max(0.0f, (actionClipWidth - actionWidth) / 2.0f);
        this.renderGlassControl(renderX, renderY, renderWidth, renderHeight, 4.0f * scale * visualScale, alpha);
        this.renderScrollingText(graphics, "button:value", this.action, actionX, renderY + 2.5f * scale * visualScale, textSize, this.color(255, 255, 255, 245, alpha), actionClipX, renderY, actionClipWidth, renderHeight, this.controlX, this.controlY, this.controlWidth, this.controlHeight);
        float iconSize = 14.5f;
        this.renderGuiIcon("U", x + 3.5f * scale, this.controlY - 3.0f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "button", x + 15.5f * scale, this.controlY + 1.5f * scale, 7.2f, this.controlX - 4.0f * scale, y, height);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return false;
        }
        if (this.hovered(event.comp_4798(), event.comp_4799(), this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
            this.scaleAnimation.set(0.88);
            this.scaleAnimation.run(1.0, 0.22, Easings.CUBIC_OUT);
            this.setting.press();
            return true;
        }
        return false;
    }
}

