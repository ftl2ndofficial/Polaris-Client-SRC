package polaris.screens.clickgui.impl.options;

import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.NumberSetting;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.ui.Render2D;

public class SliderOption
extends ClickGuiOption {
    private final SmoothAnimation progressAnimation = new SmoothAnimation();
    private final NumberSetting setting;
    private final String suffix;
    private float value;
    private float min;
    private float max;
    private boolean dragging;
    private float sliderX;
    private float sliderY;
    private float sliderWidth;
    private float sliderHeight;

    public SliderOption(NumberSetting setting, String suffix) {
        super(setting.getName());
        this.setting = setting;
        this.value = setting.getFloat();
        this.min = (float)setting.getMin();
        this.max = (float)setting.getMax();
        this.suffix = suffix == null ? "" : suffix;
        this.progressAnimation.set(this.progress());
    }

    @Override
    protected void renderControl(DrawContext graphics, float x, float y, float width, float height, float scale, float alpha) {
        this.value = this.setting.getFloat();
        this.min = (float)this.setting.getMin();
        this.max = (float)this.setting.getMax();
        this.sliderWidth = 40.0f * scale;
        this.sliderX = x + width - this.sliderWidth - 7.0f * scale;
        this.sliderY = y + 14.0f * scale;
        this.sliderHeight = 3.0f * scale;
        this.progressAnimation.run(this.progress(), this.dragging ? 0.1 : 0.18, Easings.CUBIC_OUT, true);
        this.progressAnimation.update();
        float progress = this.progressAnimation.get();
        float displayValue = this.min + (this.max - this.min) * progress;
        float step = (float)this.setting.getStep();
        if (step > 0.0f) {
            displayValue = (float)Math.round(displayValue / step) * step;
        }
        String valueText = this.formatValue(displayValue);
        float valueSize = 6.2f;
        float valueClipX = this.sliderX;
        float valueClipWidth = this.sliderWidth;
        float valueX = valueClipX + 2.0f * scale;
        float knobSize = 7.0f * scale;
        float knobX = this.clamp(this.sliderX + this.sliderWidth * progress - knobSize / 2.0f, this.sliderX, this.sliderX + this.sliderWidth - knobSize);
        this.renderScrollingText(graphics, "slider:value", valueText, valueX, y + 5.0f * scale, valueSize, this.color(255, 255, 255, 245, alpha), valueClipX, y + 3.0f * scale, valueClipWidth, 9.0f * scale, this.sliderX, y, this.sliderWidth, height);
        this.renderSliderGlass(this.sliderX, this.sliderY - 0.5f * scale, this.sliderWidth, this.sliderHeight + 1.0f * scale, 0.5f * scale, alpha);
        Render2D.rect(this.sliderX, this.sliderY, this.sliderWidth * progress, this.sliderHeight, 0.5f * scale, this.color(255, 255, 255, 230, alpha));
        Render2D.rect(knobX, this.sliderY - 2.0f * scale, knobSize, knobSize, 2.5f * scale, this.color(215, 215, 215, 245, alpha));
        float iconSize = 9.0f;
        this.renderGuiIcon("H", x + 3.5f * scale, y + 6.5f * scale, iconSize, scale);
        this.renderOptionLabel(graphics, "slider", x + 15.5f * scale, y + 6.0f * scale, 7.2f, this.sliderX - 5.0f * scale, y, height);
    }

    @Override
    public boolean mouseClicked(Click event, boolean doubled) {
        if (event.button() != 0) {
            return false;
        }
        if (this.hovered(event.comp_4798(), event.comp_4799(), this.sliderX - 3.0f * this.scale, this.sliderY - 6.0f * this.scale, this.sliderWidth + 6.0f * this.scale, 15.0f * this.scale)) {
            this.dragging = true;
            this.updateValue(event.comp_4798());
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(Click event) {
        if (!this.dragging) {
            return false;
        }
        this.dragging = false;
        return true;
    }

    @Override
    public boolean mouseDragged(Click event, double dragX, double dragY) {
        if (!this.dragging) {
            return false;
        }
        this.updateValue(event.comp_4798());
        return true;
    }

    private void updateValue(double mouseX) {
        float nextProgress = this.clamp((float)((mouseX - (double)this.sliderX) / (double)this.sliderWidth), 0.0f, 1.0f);
        float raw = this.min + (this.max - this.min) * nextProgress;
        float step = (float)this.setting.getStep();
        if (step <= 0.0f) {
            step = 0.1f;
        }
        this.value = (float)Math.round(raw / step) * step;
        this.value = this.clamp(this.value, this.min, this.max);
        this.setting.setValue(Double.valueOf(this.value));
    }

    private float progress() {
        if (this.max == this.min) {
            return 0.0f;
        }
        return this.clamp((this.value - this.min) / (this.max - this.min), 0.0f, 1.0f);
    }

    private void renderSliderGlass(float x, float y, float width, float height, float radius, float alpha) {
        Render2D.blur(x, y, width, height, radius, 1.0f, 1.0f, this.color(255, 255, 255, 255, alpha));
        Render2D.rect(x, y, width, height, radius, this.color(75, 75, 75, 140, alpha), this.color(75, 75, 75, 136, alpha), this.color(75, 75, 75, 132, alpha), this.color(75, 75, 75, 140, alpha));
        Render2D.glass(x, y, width, height, radius, this.color(255, 255, 255, 62, alpha), 0.64f * alpha, 42.0f, this.color(255, 255, 255, 126, alpha), 0.16f * alpha, true, 0.22f, 0.003f, 1.0f, 0.0f);
    }

    private String formatValue(float displayValue) {
        float step = (float)this.setting.getStep();
        int decimals = 1;
        if (step > 0.0f && step < 1.0f) {
            decimals = Math.min(4, Math.max(0, (int)Math.ceil(-Math.log10(step))));
        } else if (step >= 1.0f) {
            decimals = 0;
        }
        return String.format(Locale.US, "%." + decimals + "f", Float.valueOf(displayValue)) + this.suffix;
    }
}

