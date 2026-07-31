package polaris.mixin.accessor;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={LivingEntity.class})
public interface LivingEntityAccessor {
    @Accessor(value="jumping")
    public boolean cataclysm$isJumping();

    @Accessor(value="jumpingCooldown")
    public int cataclysm$getJumpingCooldown();

    @Accessor(value="jumpingCooldown")
    public void cataclysm$setJumpingCooldown(int var1);
}

