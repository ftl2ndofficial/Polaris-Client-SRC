package polaris.mixin.accessor;

import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.Fluid;
import net.minecraft.registry.tag.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={Entity.class})
public interface EntityAccessor {
    @Accessor(value="horizontalCollision")
    public boolean cataclysm$isHorizontalCollision();

    @Accessor(value="verticalCollision")
    public boolean cataclysm$isVerticalCollision();

    @Accessor(value="fluidHeight")
    public Object2DoubleMap<TagKey<Fluid>> cataclysm$getFluidHeight();

    @Accessor(value="submergedFluidTag")
    public Set<TagKey<Fluid>> cataclysm$getSubmergedFluidTag();
}

