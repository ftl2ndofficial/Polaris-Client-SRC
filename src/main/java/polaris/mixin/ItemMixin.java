package polaris.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import polaris.api.module.impl.combat.aura.AngleConnection;

@Mixin(value={Item.class})
public abstract class ItemMixin {
    @Redirect(method={"raycast(Lnet/minecraft/World;Lnet/minecraft/PlayerEntity;Lnet/minecraft/RaycastContext$FluidHandling;)Lnet/minecraft/BlockHitResult;"}, at=@At(value="INVOKE", target="Lnet/minecraft/PlayerEntity;getPitch()F"), require=0)
    private static float cataclysm$itemPitch(PlayerEntity player) {
        AngleConnection controller = AngleConnection.INSTANCE;
        return controller.shouldApplyPacketRotation() ? controller.getPacketPitch() : player.getPitch();
    }

    @Redirect(method={"raycast(Lnet/minecraft/World;Lnet/minecraft/PlayerEntity;Lnet/minecraft/RaycastContext$FluidHandling;)Lnet/minecraft/BlockHitResult;"}, at=@At(value="INVOKE", target="Lnet/minecraft/PlayerEntity;getYaw()F"), require=0)
    private static float cataclysm$itemYaw(PlayerEntity player) {
        AngleConnection controller = AngleConnection.INSTANCE;
        return controller.shouldApplyPacketRotation() ? controller.getPacketYaw() : player.getYaw();
    }
}

