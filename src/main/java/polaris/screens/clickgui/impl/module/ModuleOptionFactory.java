package polaris.screens.clickgui.impl.module;

import java.util.ArrayList;
import java.util.List;
import polaris.api.module.Module;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.clickgui.impl.module.ModuleOption;
import polaris.screens.clickgui.impl.options.BindOption;
import polaris.screens.clickgui.impl.options.BooleanOption;
import polaris.screens.clickgui.impl.options.ButtonOption;
import polaris.screens.clickgui.impl.options.ClickGuiOption;
import polaris.screens.clickgui.impl.options.ColorOption;
import polaris.screens.clickgui.impl.options.MultiOption;
import polaris.screens.clickgui.impl.options.SingleOption;
import polaris.screens.clickgui.impl.options.SliderOption;
import polaris.screens.clickgui.impl.options.TextOption;

public final class ModuleOptionFactory {
    private ModuleOptionFactory() {
    }

    public static ModuleOption create(Module module) {
        return new ModuleOption(module, ModuleOptionFactory.createSettings(module));
    }

    private static List<ClickGuiOption> createSettings(Module module) {
        ArrayList<ClickGuiOption> options = new ArrayList<ClickGuiOption>();
        ArrayList<ClickGuiOption> buttonOptions = new ArrayList<ClickGuiOption>();
        for (Setting<?> setting : module.getSettings()) {
            ClickGuiOption option = ModuleOptionFactory.createSettingOption(setting);
            if (option == null) continue;
            option.setSetting(setting);
            if (setting instanceof ButtonSetting) {
                buttonOptions.add(option);
                continue;
            }
            options.add(option);
        }
        options.addAll(buttonOptions);
        return List.copyOf(options);
    }

    private static ClickGuiOption createSettingOption(Setting<?> setting) {
        if (setting instanceof ModeSetting) {
            ModeSetting modeSetting = (ModeSetting)setting;
            return new SingleOption(modeSetting);
        }
        if (setting instanceof MultiModeSetting) {
            MultiModeSetting multiModeSetting = (MultiModeSetting)setting;
            return new MultiOption(multiModeSetting);
        }
        if (setting instanceof NumberSetting) {
            NumberSetting numberSetting = (NumberSetting)setting;
            return new SliderOption(numberSetting, "");
        }
        if (setting instanceof BooleanSetting) {
            BooleanSetting booleanSetting = (BooleanSetting)setting;
            return new BooleanOption(booleanSetting);
        }
        if (setting instanceof StringSetting) {
            StringSetting stringSetting = (StringSetting)setting;
            return new TextOption(stringSetting);
        }
        if (setting instanceof ColorSetting) {
            ColorSetting colorSetting = (ColorSetting)setting;
            return new ColorOption(colorSetting);
        }
        if (setting instanceof BindSetting) {
            BindSetting bindSetting = (BindSetting)setting;
            return new BindOption(bindSetting);
        }
        if (setting instanceof ButtonSetting) {
            ButtonSetting buttonSetting = (ButtonSetting)setting;
            return new ButtonOption(buttonSetting, "\u041e\u0442\u043a\u0440\u044b\u0442\u044c");
        }
        return null;
    }
}

