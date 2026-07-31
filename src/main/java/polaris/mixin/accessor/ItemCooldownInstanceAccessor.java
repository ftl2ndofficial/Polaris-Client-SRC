package polaris.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets={"net/minecraft/ItemCooldownManager$Entry"})
public interface ItemCooldownInstanceAccessor {
    @Accessor(value="comp_3084")
    public int cataclysm$getEndTime();
}

