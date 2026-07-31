package polaris.utils.render.world.targetesp;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public record TargetEspRenderContext(LivingEntity target, Vec3d origin, float alpha, float partialTicks, long frameTimeMs, int primaryColor, int secondaryColor, float hurtProgress, float chainImpactProgress) {
}

