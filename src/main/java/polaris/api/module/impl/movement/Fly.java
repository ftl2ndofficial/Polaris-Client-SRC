package polaris.api.module.impl.movement;

import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.move.MoveUtil;

public final class Fly
extends Module {
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Flight mode.", "Vanilla", "Vanilla", "Dragon"));
    private final NumberSetting horizontal = this.register(new NumberSetting("Horizontal", "Horizontal speed.", 1.0, 0.1, 5.0, 0.1));
    private final NumberSetting vertical = this.register(new NumberSetting("Vertical", "Vertical speed.", 0.6, 0.1, 3.0, 0.1));

    public Fly() {
        super("Fly", "Flight movement module.", ModuleCategory.MOVEMENT);
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        if (!(!this.mode.is("Dragon") || client.player.getAbilities().allowFlying && client.player.getAbilities().flying)) {
            return;
        }
        double[] dir = MoveUtil.calculateDirection((Double)this.horizontal.getValue());
        double y = 0.0;
        if (client.options.jumpKey.isPressed()) {
            y += ((Double)this.vertical.getValue()).doubleValue();
        }
        if (client.options.sneakKey.isPressed()) {
            y -= ((Double)this.vertical.getValue()).doubleValue();
        }
        if (!MoveUtil.hasPlayerMovement()) {
            dir[0] = 0.0;
            dir[1] = 0.0;
        }
        client.player.setVelocity(new Vec3d(dir[0], y, dir[1]));
    }
}

