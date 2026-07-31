package polaris.api.module.impl.misc;

import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.ModuleToggleEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.sounds.SoundManager;

public final class ClientSounds
extends Module {
    private static ClientSounds instance;
    private final ModeSetting soundType = this.register(new ModeSetting("Sound Type", "Client sound type.", "New", "New", "Old", "Alternative"));
    private final NumberSetting volume = this.register(new NumberSetting("Volume", "Client sound volume.", 1.0, 0.0, 1.0, 0.05));
    private final NumberSetting pitch = this.register(new NumberSetting("Pitch", "Client sound pitch.", 1.0, 0.5, 2.0, 0.05));
    private final BooleanSetting searchTypingSound = this.register(new BooleanSetting("Search Typing", "Search typing sound.", true));
    private final BooleanSetting sliderSound = this.register(new BooleanSetting("Slider", "Slider move sound.", true));
    private final BooleanSetting switchCategorySound = this.register(new BooleanSetting("Switch Category", "Category switch sound.", true));
    private final BooleanSetting noSettingsSound = this.register(new BooleanSetting("No Settings", "No settings sound.", true));
    private final BooleanSetting buttonClickSound = this.register(new BooleanSetting("Button", "Button click sound.", true));
    private final BooleanSetting unknownCommandSound = this.register(new BooleanSetting("Unknown Command", "Unknown command sound.", true));

    public ClientSounds() {
        super("Client Sounds", "Client sounds for module and GUI actions.", ModuleCategory.MISC);
        instance = this;
    }

    public static ClientSounds getInstance() {
        return instance;
    }

    @SubscribeEvent
    private void onModuleToggle(ModuleToggleEvent event) {
        if (ClientSounds.mc.player == null || ClientSounds.mc.world == null || event.getModule() == this) {
            return;
        }
        this.playToggleSound(event.isEnabled());
    }

    private void playToggleSound(boolean enabled) {
        float vol = this.volume.getFloat();
        float tone = this.pitch.getFloat();
        if (this.soundType.is("Old")) {
            SoundManager.playSoundDirect(enabled ? SoundManager.ON : SoundManager.OFF, vol, tone);
        } else if (this.soundType.is("Alternative")) {
            SoundManager.playSoundDirect(enabled ? SoundManager.MODULE_ENABLE_TYPE2 : SoundManager.MODULE_DISABLE_TYPE2, vol, tone);
        } else {
            SoundManager.playSoundDirect(enabled ? SoundManager.MODULE_ENABLE : SoundManager.MODULE_DISABLE, vol, tone);
        }
    }

    public float getVolume() {
        return this.volume.getFloat();
    }

    public float getPitch() {
        return this.pitch.getFloat();
    }

    public static boolean allowSearchTypingSound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.searchTypingSound.getValue() != false;
    }

    public static boolean allowSliderSound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.sliderSound.getValue() != false;
    }

    public static boolean allowSwitchCategorySound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.switchCategorySound.getValue() != false;
    }

    public static boolean allowNoSettingsSound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.noSettingsSound.getValue() != false;
    }

    public static boolean allowButtonClickSound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.buttonClickSound.getValue() != false;
    }

    public static boolean allowUnknownCommandSound() {
        ClientSounds sounds = instance;
        return sounds != null && sounds.isEnabled() && (Boolean)sounds.unknownCommandSound.getValue() != false;
    }
}

