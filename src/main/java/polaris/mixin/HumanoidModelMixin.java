package polaris.mixin;

import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value={BipedEntityModel.class})
public abstract class HumanoidModelMixin {
}

