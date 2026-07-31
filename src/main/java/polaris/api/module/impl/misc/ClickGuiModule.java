package polaris.api.module.impl.misc;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.api.settings.impl.StringSetting;
import polaris.screens.clickgui.dropdown.DropDownScreen;
import polaris.screens.csgui.CsGui;

public class ClickGuiModule
extends Module {
    public static final String STANDARD = "Standard";
    public static final String CS_GUI = "CsGui";
    private final ModeSetting interfaceSetting = this.register(new ModeSetting("Interface", "Choose the click GUI interface.", "CsGui", "Standard", "CsGui"));
    private final ModeSetting languageSetting = this.register(new ModeSetting("Language", "Language used by CsGui.", "\u0420\u0443\u0441\u0441\u043a\u0438\u0439", "\u0420\u0443\u0441\u0441\u043a\u0438\u0439", "English"));
    private final NumberSetting scaleSetting = this.register(new NumberSetting("CsGui Scale", "CsGui interface scale (%).", 100.0, 75.0, 130.0, 1.0));
    private final BooleanSetting descriptionsSetting = this.register(new BooleanSetting("Module Descriptions", "Show descriptions below module names.", true));
    private final StringSetting altProfilesSetting = this.register(new StringSetting("Alt Profiles", "Saved offline profile names for CsGui.", "", 4096));
    private final StringSetting selectedAltSetting = this.register(new StringSetting("Selected Alt", "The profile selected in CsGui.", "", 64));
    private final BooleanSetting openScaleSetting = this.register(new BooleanSetting("Open Scale", "Scale ClickGUI from half size to full while opening.", true));
    private final BooleanSetting openDarknessSetting = this.register(new BooleanSetting("Open Darkness", "Darken the world behind ClickGUI while opening.", true));
    private final BooleanSetting openCameraSetting = this.register(new BooleanSetting("Open Camera", "Offset ClickGUI with camera look while open.", true));
    public static final String BG_STANDARD = "Standard";
    public static final String BG_HOLOGRAM = "Hologram";
    private final ModeSetting backgroundSetting = this.register(new ModeSetting("Background", "Backdrop behind the menu.", "Hologram", "Standard", "Hologram"));
    private final NumberSetting holoBlurMax = this.register(new NumberSetting("Holo Blur", "Maximum blur radius of the holographic islands.", 32.0, 8.0, 64.0, 1.0));
    private final NumberSetting holoTint = this.register(new NumberSetting("Holo Tint", "Iridescent sheen.", 0.6, 0.0, 1.0, 0.01));
    private final NumberSetting holoMousePull = this.register(new NumberSetting("Holo Cursor Pull", "How much the islands are pulled toward the cursor.", 0.18, 0.0, 0.4, 0.01));
    private final NumberSetting holoClarity = this.register(new NumberSetting("Holo Clarity", "Radius of the clear area around the cursor.", 0.28, 0.05, 0.6, 0.01));
    private final NumberSetting holoIslandSize = this.register(new NumberSetting("Holo Island Size", "Size of the blurred islands.", 1.8, 0.8, 3.5, 0.05));
    private final NumberSetting holoFlow = this.register(new NumberSetting("Holo Flow", "How fast the islands drift.", 0.55, 0.0, 1.5, 0.01));
    private final NumberSetting holoContrast = this.register(new NumberSetting("Holo Contrast", "Island edge contrast.", 0.55, 0.0, 1.0, 0.01));
    private final NumberSetting holoVignette = this.register(new NumberSetting("Holo Vignette", "Corner darkening.", 0.35, 0.0, 1.0, 0.01));
    private final NumberSetting holoBrightness = this.register(new NumberSetting("Holo Brightness", "Island brightness.", 0.55, 0.0, 1.0, 0.01));
    private final NumberSetting holoSaturation = this.register(new NumberSetting("Holo Saturation", "Backdrop saturation boost.", 0.45, 0.0, 1.0, 0.01));
    private final BooleanSetting moduleAppearSetting = this.register(new BooleanSetting("Module Appear", "Cards fade and slide in one after another on category switch.", true));
    private final BooleanSetting openScanSetting = this.register(new BooleanSetting("Open Scan", "World scan wave from your position when opening ClickGUI.", true));

    public ClickGuiModule() {
        super("ClickGUI", "Opens the client click GUI", ModuleCategory.MISC);
        this.setHidden(false);
        this.setBind(KeyBind.keyboard(344));
        this.languageSetting.setVisible(false);
        this.scaleSetting.setVisible(true);
        this.descriptionsSetting.setVisible(false);
        this.altProfilesSetting.setVisible(false);
        this.selectedAltSetting.setVisible(false);
        this.openScaleSetting.setVisible(true);
        this.openDarknessSetting.setVisible(true);
        this.openCameraSetting.setVisible(true);
        this.openScanSetting.setVisible(true);
        this.moduleAppearSetting.setVisible(true);
        for (NumberSetting holo : this.holoParams()) {
            holo.visibleWhen(() -> this.backgroundSetting.is(BG_HOLOGRAM));
        }
    }

    public ModeSetting backgroundSetting() {
        return this.backgroundSetting;
    }

    public boolean isHologramBackground() {
        return this.backgroundSetting.is(BG_HOLOGRAM);
    }

    private NumberSetting[] holoParams() {
        return new NumberSetting[]{this.holoBlurMax, this.holoTint, this.holoMousePull, this.holoClarity, this.holoIslandSize, this.holoFlow, this.holoContrast, this.holoVignette, this.holoBrightness, this.holoSaturation};
    }

    public float[] holoShaderParams(float intensity) {
        return new float[]{intensity, this.holoBlurMax.getFloat(), this.holoTint.getFloat(), this.holoMousePull.getFloat(), this.holoIslandSize.getFloat(), this.holoFlow.getFloat(), this.holoClarity.getFloat(), this.holoContrast.getFloat(), this.holoVignette.getFloat(), this.holoBrightness.getFloat(), this.holoSaturation.getFloat()};
    }

    public void openGui(MinecraftClient client) {
        if (client == null) {
            return;
        }
        if (this.interfaceSetting.is(CS_GUI)) {
            if (client.currentScreen instanceof CsGui) {
                client.setScreen(null);
                return;
            }
            client.setScreen((Screen)new CsGui(client.currentScreen));
            return;
        }
        if (client.currentScreen instanceof DropDownScreen) {
            client.setScreen(null);
        } else {
            DropDownScreen.INSTANCE.openGui();
        }
    }

    public BindSetting menuBindSetting() {
        return this.getBindSetting();
    }

    public ModeSetting interfaceSetting() {
        return this.interfaceSetting;
    }

    public ModeSetting languageSetting() {
        return this.languageSetting;
    }

    public NumberSetting scaleSetting() {
        return this.scaleSetting;
    }

    public BooleanSetting descriptionsSetting() {
        return this.descriptionsSetting;
    }

    public StringSetting altProfilesSetting() {
        return this.altProfilesSetting;
    }

    public StringSetting selectedAltSetting() {
        return this.selectedAltSetting;
    }

    public BooleanSetting openScaleSetting() {
        return this.openScaleSetting;
    }

    public BooleanSetting openDarknessSetting() {
        return this.openDarknessSetting;
    }

    public BooleanSetting openCameraSetting() {
        return this.openCameraSetting;
    }

    public BooleanSetting moduleAppearSetting() {
        return this.moduleAppearSetting;
    }

    public BooleanSetting openScanSetting() {
        return this.openScanSetting;
    }

    public boolean isCsGuiSelected() {
        return this.interfaceSetting.is(CS_GUI);
    }
}

