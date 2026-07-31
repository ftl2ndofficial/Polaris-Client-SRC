package polaris.api.module.impl.visual;

import net.minecraft.util.Arm;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.hands.ShaderHandMode;
import polaris.utils.render.hands.ShaderHandRenderer;

public final class ShaderHand
extends Module {
    private static final String[] MODES = ShaderHandMode.displayNames();
    private static final float HAND_MOTION_RIGHT_X = 0.72f;
    private static final float HAND_MOTION_LEFT_X = 0.28f;
    private static final float HAND_MOTION_Y = 0.22f;
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Sirius shader painted over the hands.", ShaderHandMode.AQUA.displayName(), MODES));
    private final BooleanSetting animation = this.register(new BooleanSetting("Animation", "Advance the shader clock. Off freezes the pattern in place.", true));
    private final NumberSetting timeSpeed = this.register(new NumberSetting("Time Speed", "How fast the shader clock runs.", 1.0, 0.0, 5.0, 0.05));
    private final NumberSetting effectAlpha = this.register(new NumberSetting("Effect Alpha", "Opacity of the effect over the hands.", 100.0, 0.0, 100.0, 1.0));
    private final NumberSetting patternSpeed = this.register(new NumberSetting("Pattern Speed", "Pattern movement speed.", 1.0, 0.0, 5.0, 0.05));
    private final NumberSetting shift = this.register(new NumberSetting("Shift", "Pattern shift.", 1.6, 0.0, 24.0, 0.1));

    public ShaderHand() {
        super("ShaderHand", "Zenith Sirius shader material on the first-person hands.", ModuleCategory.VISUAL);
        this.timeSpeed.visibleWhen(this.animation::getValue);
        this.patternSpeed.visibleWhen(this::isPatterned);
        this.shift.visibleWhen(this::isPatterned);
    }

    @Override
    protected void onEnable() {
        ShaderHandRenderer.setEnabled(true);
        this.sync();
    }

    @Override
    protected void onDisable() {
        ShaderHandRenderer.setEnabled(false);
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.sync();
    }

    private void sync() {
        float motionX = 0.72f;
        if (mc != null && ShaderHand.mc.player != null && ShaderHand.mc.player.getMainArm() == Arm.LEFT) {
            motionX = 0.28f;
        }
        ShaderHandRenderer.configure(this.selectedMode().ordinal(), (Boolean)this.animation.getValue(), this.timeSpeed.getFloat(), this.effectAlpha.getFloat(), this.patternSpeed.getFloat(), this.shift.getFloat(), motionX, 0.22f);
    }

    private ShaderHandMode selectedMode() {
        return ShaderHandMode.byDisplayName((String)this.mode.getValue());
    }

    private boolean isPatterned() {
        return this.selectedMode().isPatterned();
    }
}

