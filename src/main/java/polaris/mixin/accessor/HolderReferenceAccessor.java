package polaris.mixin.accessor;

import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={RegistryEntry.Reference.class})
public interface HolderReferenceAccessor<T> {
    @Invoker(value="setValue")
    public void cataclysm$bindValue(T var1);
}

