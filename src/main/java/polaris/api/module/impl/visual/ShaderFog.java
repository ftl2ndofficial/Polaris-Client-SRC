package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.client.gl.Framebuffer;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.post.shaderfog.ShaderFogRenderer;

public final class ShaderFog
extends Module {
    private static ShaderFog instance;
    private static final String[] MODES;
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Sky shader style.", "Gradient", MODES));
    private final ColorSetting firstColor = this.register(new ColorSetting("First Color", "Gradient first sky color.", new Color(86, 162, 255, 255)));
    private final ColorSetting secondColor = this.register(new ColorSetting("Second Color", "Gradient second sky color.", new Color(190, 112, 255, 255)));
    private final ColorSetting purpleColor = this.register(new ColorSetting("Purple Color", "Purple sky tint.", new Color(185, 56, 195, 255)));
    private final NumberSetting intensity = this.register(new NumberSetting("Intensity", "How strongly sky is replaced (0\u20131).", 1.0, 0.0, 1.5, 0.05));
    private final NumberSetting timeSpeed = this.register(new NumberSetting("Time Speed", "Animation speed.", 0.1, 0.0, 5.0, 0.05));
    private final BooleanSetting lightning = this.register(new BooleanSetting("Lightning", "Lightning bolts and flashes in the storm sky.", true));
    private final NumberSetting lightningPower = this.register(new NumberSetting("Bolt Power", "Brightness of the bolt and its flash %.", 100.0, 10.0, 200.0, 5.0));
    private final NumberSetting lightningRate = this.register(new NumberSetting("Strike Interval", "Seconds between strike attempts. Roughly half of them fire.", 9.0, 2.0, 45.0, 0.5));
    private final NumberSetting worldFlash = this.register(new NumberSetting("World Flash", "How much a strike lights up the terrain %. 0 keeps the world completely untouched.", 35.0, 0.0, 100.0, 5.0));

    public ShaderFog() {
        super("ShaderFog", "Replaces the sky with Gradient / Galaxy / Aqua / Purple / Overcast (not world fog).", ModuleCategory.VISUAL);
        instance = this;
        this.firstColor.visibleWhen(() -> this.mode.is("Gradient"));
        this.secondColor.visibleWhen(() -> this.mode.is("Gradient"));
        this.purpleColor.visibleWhen(() -> this.mode.is("Purple"));
        this.timeSpeed.visibleWhen(() -> !this.mode.is("Gradient"));
        this.lightning.visibleWhen(() -> this.mode.is("Overcast"));
        this.lightningPower.visibleWhen(() -> this.mode.is("Overcast") && (Boolean)this.lightning.getValue() != false);
        this.lightningRate.visibleWhen(() -> this.mode.is("Overcast") && (Boolean)this.lightning.getValue() != false);
        this.worldFlash.visibleWhen(() -> this.mode.is("Overcast") && (Boolean)this.lightning.getValue() != false);
    }

    public static ShaderFog getInstance() {
        return instance;
    }

    @Override
    protected void onDisable() {
        ShaderFogRenderer.clear();
    }

    public void onAfterTranslucent(Framebuffer target) {
        if (ShaderFog.mc.player == null || ShaderFog.mc.world == null || ShaderFog.mc.gameRenderer == null) {
            return;
        }
        if (ShaderFogRenderer.isDisabledAfterError()) {
            return;
        }
        int modeId = 0;
        for (int i = 0; i < MODES.length; ++i) {
            if (!this.mode.is(MODES[i])) continue;
            modeId = i;
            break;
        }
        ShaderFogRenderer.apply(target, modeId, this.intensity.getFloat(), this.timeSpeed.getFloat(), this.firstColor.getValue().getRGB(), this.secondColor.getValue().getRGB(), this.purpleColor.getValue().getRGB(), (Boolean)this.lightning.getValue() != false ? this.lightningPower.getFloat() / 100.0f : 0.0f, this.lightningRate.getFloat(), this.worldFlash.getFloat() / 100.0f);
    }

    static {
        MODES = new String[]{"Gradient", "Galaxy", "Aqua", "Purple", "Overcast"};
    }
}

