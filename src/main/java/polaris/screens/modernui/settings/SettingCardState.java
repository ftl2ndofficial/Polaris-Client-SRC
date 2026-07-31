package polaris.screens.modernui.settings;

import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.utils.math.MathUtils;
import polaris.utils.render.animation.modernfx.Decelerate;
import polaris.utils.render.animation.modernfx.Direction;

final class SettingCardState {
    final Setting<?> setting;
    final Decelerate visibilityAnimation;
    final Decelerate expandAnimation = MathUtils.createAnimation(180, Direction.BACKWARDS);
    final Decelerate booleanAnimation = MathUtils.createAnimation(180, Direction.BACKWARDS);
    final Decelerate colorPickerAnimation = MathUtils.createAnimation(180, Direction.BACKWARDS);
    boolean visible;
    boolean expanded;
    boolean selectedAll;
    boolean colorSynced;
    String text = "";
    int cursor;
    float rowX;
    float rowY;
    float rowWidth;
    float rowHeight;
    float boxX;
    float boxY;
    float boxWidth;
    float boxHeight;
    float optionX;
    float optionY;
    float optionWidth;
    float optionHeight;
    int optionCount;
    float sliderX;
    float sliderY;
    float sliderWidth;
    float sliderHeight;
    float sliderProgress;
    float colorX;
    float colorY;
    float colorWidth;
    float colorHeight;
    float popupX;
    float popupY;
    float popupWidth;
    float popupHeight;
    float paletteX;
    float paletteY;
    float paletteSize;
    float hueX;
    float hueY;
    float hueWidth;
    float hueHeight;
    float hue;
    float saturation = 1.0f;
    float brightness = 1.0f;
    float visibilityProgress;

    SettingCardState(Setting<?> setting) {
        BooleanSetting booleanSetting;
        this.setting = setting;
        this.visibilityAnimation = MathUtils.createAnimation(190, setting.isVisible() ? Direction.FORWARDS : Direction.BACKWARDS);
        float f = this.visibilityProgress = setting.isVisible() ? 1.0f : 0.0f;
        if (setting instanceof StringSetting) {
            StringSetting stringSetting = (StringSetting)setting;
            this.text = (String)stringSetting.getValue();
            this.cursor = this.text.length();
        }
        if (setting instanceof NumberSetting) {
            NumberSetting numberSetting = (NumberSetting)setting;
            double min = numberSetting.getMin();
            double max = numberSetting.getMax();
            float f2 = this.sliderProgress = max == min ? 0.0f : (float)(((Double)numberSetting.getValue() - min) / (max - min));
        }
        if (setting instanceof BooleanSetting && ((Boolean)(booleanSetting = (BooleanSetting)setting).getValue()).booleanValue()) {
            this.booleanAnimation.setDirection(Direction.FORWARDS);
            this.booleanAnimation.reset();
        }
    }

    void row(float x, float y, float width, float height) {
        this.rowX = x;
        this.rowY = y;
        this.rowWidth = width;
        this.rowHeight = height;
        this.visible = true;
    }

    void box(float x, float y, float width, float height) {
        this.boxX = x;
        this.boxY = y;
        this.boxWidth = width;
        this.boxHeight = height;
    }

    void slider(float x, float y, float width, float height) {
        this.sliderX = x;
        this.sliderY = y;
        this.sliderWidth = width;
        this.sliderHeight = height;
    }

    void options(float x, float y, float width, float height, int count) {
        this.optionX = x;
        this.optionY = y;
        this.optionWidth = width;
        this.optionHeight = height;
        this.optionCount = count;
    }
}

