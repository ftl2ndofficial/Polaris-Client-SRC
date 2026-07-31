package polaris.utils.player;

import net.minecraft.util.math.Vec3d;

public interface Simulation {
    public Vec3d pos();

    public void tick();
}

