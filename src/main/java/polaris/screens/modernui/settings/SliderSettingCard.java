package polaris.screens.modernui.settings;

import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import polaris.api.settings.impl.NumberSetting;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SettingCardContext;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

final class SliderSettingCard
extends SettingCardComponent<NumberSetting> {
    SliderSettingCard(NumberSetting setting) {
        super(setting);
    }

    @Override
    int order() {
        return 2;
    }

    @Override
    float height(SettingCardContext context) {
        return 21.0f + this.descriptionOffset(context, 122.0f);
    }

    @Override
    void render(DrawContext graphics, SettingCardContext context, float cardX, float y, int mouseX, int mouseY) {
        this.markRow(cardX, y, this.height(context));
        float descriptionOffset = this.descriptionOffset(context, 122.0f);
        float sliderX = cardX + 8.0f;
        float sliderY = y + 10.0f + descriptionOffset;
        float sliderWidth = 162.0f;
        float progress = this.progress(context);
        this.state.sliderProgress = context.lerp(this.state.sliderProgress, progress, context.draggingSlider == this.setting ? 0.42f : 0.18f);
        this.state.slider(sliderX, sliderY - 6.0f, sliderWidth, 15.0f);
        this.renderNameAndDescription(graphics, context, cardX + 10.0f, y, 122.0f, 122.0f);
        String value = this.formatValue((Double)((NumberSetting)this.setting).getValue(), ((NumberSetting)this.setting).getStep());
        float valueWidth = Render2D.textWidth(FontType.SEMIBOLD, value, 6.0f);
        Render2D.text(FontType.SEMIBOLD, value, cardX + 160.0f - valueWidth, y + 4.5f, 6.0f, context.color(225, 225, 225, 255));
        Render2D.text(FontType.GUI_ICONS, "H", cardX + 162.0f, y + 4.0f, 9.0f, context.color(128, 128, 128, 255));
        Render2D.rect(sliderX, sliderY, sliderWidth, 3.0f, 0.5f, context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50), context.color(185, 185, 185, 50));
        Render2D.rect(sliderX, sliderY, sliderWidth * this.state.sliderProgress, 3.0f, 0.5f, context.color(145, 115, 185, 250), context.color(195, 135, 195, 250), context.color(145, 115, 185, 250), context.color(125, 105, 145, 250));
        Render2D.rect(sliderX + sliderWidth * this.state.sliderProgress - 2.0f, sliderY - 1.5f, 6.0f, 6.0f, 2.0f, context.color(255, 255, 255, 255));
    }

    @Override
    boolean mouseClicked(Click event, boolean doubled, SettingCardContext context) {
        if (event.button() != 0 || !context.inside(event.comp_4798(), event.comp_4799(), this.state.sliderX, this.state.sliderY, this.state.sliderWidth, this.state.sliderHeight)) {
            return false;
        }
        context.draggingSlider = (NumberSetting)this.setting;
        this.updateValue(context, event.comp_4798());
        context.activeColor = null;
        return true;
    }

    @Override
    boolean mouseReleased(Click event, SettingCardContext context) {
        if (context.draggingSlider != this.setting) {
            return false;
        }
        context.draggingSlider = null;
        return true;
    }

    @Override
    boolean mouseDragged(Click event, double dragX, double dragY, SettingCardContext context) {
        if (context.draggingSlider != this.setting) {
            return false;
        }
        this.updateValue(context, event.comp_4798());
        return true;
    }

    private void updateValue(SettingCardContext context, double mouseX) {
        if (this.state.sliderWidth <= 0.0f) {
            return;
        }
        double min = ((NumberSetting)this.setting).getMin();
        double max = ((NumberSetting)this.setting).getMax();
        double nextProgress = context.clamp((float)((mouseX - (double)this.state.sliderX) / (double)this.state.sliderWidth), 0.0f, 1.0f);
        ((NumberSetting)this.setting).setValue(min + (max - min) * nextProgress);
    }

    private float progress(SettingCardContext context) {
        double min = ((NumberSetting)this.setting).getMin();
        double max = ((NumberSetting)this.setting).getMax();
        if (max == min) {
            return 0.0f;
        }
        return context.clamp((float)(((Double)((NumberSetting)this.setting).getValue() - min) / (max - min)), 0.0f, 1.0f);
    }

    private String formatValue(double value, double step) {
        if (step >= 1.0) {
            return String.valueOf(Math.round(value));
        }
        String text = String.format(Locale.ROOT, "%.2f", value);
        while (text.contains(".") && text.endsWith("0")) {
            text = text.substring(0, text.length() - 1);
        }
        return text.endsWith(".") ? text.substring(0, text.length() - 1) : text;
    }
}

