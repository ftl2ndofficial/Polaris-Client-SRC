package polaris.mixin.accessor;

import java.util.Map;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={ItemCooldownManager.class})
public interface ItemCooldownsAccessor {
    @Accessor(value="entries")
    public Map<Identifier, ?> cataclysm$getCooldowns();

    @Accessor(value="tick")
    public int cataclysm$getTickCount();
}

