package polaris.mixin.accessor;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={MinecraftClient.class})
public interface MinecraftAccessor {
    @Invoker(value="doAttack")
    public boolean cataclysm$startAttack();

    @Invoker(value="doItemUse")
    public void cataclysm$startUseItem();

    @Invoker(value="getBackgroundSprite6")
    public void cataclysm$updateLevelInEngines(ClientWorld var1);

    @Accessor(value="itemUseCooldown")
    public void cataclysm$setRightClickDelay(int var1);
}

