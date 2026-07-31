package polaris.mixin.accessor;

import java.util.List;
import net.minecraft.network.handler.PacketCodecDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={PacketCodecDispatcher.class})
public interface IdDispatchCodecAccessor {
    @Accessor(value="packetTypes")
    public List<?> cataclysm$getById();
}

