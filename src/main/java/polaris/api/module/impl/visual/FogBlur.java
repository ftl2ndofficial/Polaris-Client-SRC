package polaris.api.module.impl.visual;

import net.minecraft.client.gl.Framebuffer;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.post.fogblur.FogBlurRenderer;

public class FogBlur
extends Module {
    private static FogBlur instance;
    private final NumberSetting strength = this.register(new NumberSetting("Strength", "Strength of the distance blur.", 15.0, 5.0, 20.0, 1.0));
    private final NumberSetting distance = new NumberSetting("Distance", "Distance in blocks where the fog blur becomes visible.", 250.0, 100.0, 250.0, 1.0);
    private final ModeSetting quality = this.register(new ModeSetting("Quality", "Render scale and pass limit.", "Balanced", "Balanced", "Quality"));

    public FogBlur() {
        super("Fog Blur", "Blurs distant world pixels using depth, like Schizoid fog blur.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static FogBlur getInstance() {
        return instance;
    }

    @Override
    protected void onDisable() {
        FogBlurRenderer.clear();
    }

    public void onAfterTranslucent(Framebuffer renderTarget) {
        if (FogBlur.mc.player == null || FogBlur.mc.world == null || FogBlur.mc.gameRenderer == null) {
            return;
        }
        if (FogBlurRenderer.isDisabledAfterError()) {
            return;
        }
        FogBlurRenderer.apply(renderTarget, this.strength.getFloat(), this.distance.getFloat(), 100.0f, this.renderScale(), this.maxPasses());
    }

    private float renderScale() {
        if (this.quality.is("Quality")) {
            return 0.68f;
        }
        return 0.52f;
    }

    private int maxPasses() {
        if (this.quality.is("Quality")) {
            return 3;
        }
        return 2;
    }
}

