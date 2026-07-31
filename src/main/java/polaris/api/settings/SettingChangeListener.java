package polaris.api.settings;

import polaris.api.settings.Setting;

@FunctionalInterface
public interface SettingChangeListener<T> {
    public void onChanged(Setting<T> var1, T var2, T var3);
}

