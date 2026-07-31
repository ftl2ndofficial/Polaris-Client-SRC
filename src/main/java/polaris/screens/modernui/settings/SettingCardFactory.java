package polaris.screens.modernui.settings;

import polaris.api.settings.Setting;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.modernui.settings.BindSettingCard;
import polaris.screens.modernui.settings.BooleanSettingCard;
import polaris.screens.modernui.settings.ButtonSettingCard;
import polaris.screens.modernui.settings.ColorSettingCard;
import polaris.screens.modernui.settings.ModeSettingCard;
import polaris.screens.modernui.settings.MultiSettingCard;
import polaris.screens.modernui.settings.SettingCardComponent;
import polaris.screens.modernui.settings.SliderSettingCard;
import polaris.screens.modernui.settings.TextSettingCard;

final class SettingCardFactory {
    private SettingCardFactory() {
    }

    static SettingCardComponent<?> create(Setting<?> setting) {
        if (setting instanceof ModeSetting) {
            ModeSetting modeSetting = (ModeSetting)setting;
            return new ModeSettingCard(modeSetting);
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting multiModeSetting = (MultiModeSetting)setting;
            return new MultiSettingCard(multiModeSetting);
        }
        if (setting instanceof NumberSetting) {
            NumberSetting numberSetting = (NumberSetting)setting;
            return new SliderSettingCard(numberSetting);
        }
        if (setting instanceof BooleanSetting) {
            BooleanSetting booleanSetting = (BooleanSetting)setting;
            return new BooleanSettingCard(booleanSetting);
        }
        if (setting instanceof ColorSetting) {
            ColorSetting colorSetting = (ColorSetting)setting;
            return new ColorSettingCard(colorSetting);
        }
        if (setting instanceof BindSetting) {
            BindSetting bindSetting = (BindSetting)setting;
            return new BindSettingCard(bindSetting);
        }
        if (setting instanceof StringSetting) {
            StringSetting stringSetting = (StringSetting)setting;
            return new TextSettingCard(stringSetting);
        }
        if (setting instanceof ButtonSetting) {
            ButtonSetting buttonSetting = (ButtonSetting)setting;
            return new ButtonSettingCard(buttonSetting);
        }
        return null;
    }
}

