package polaris.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import polaris.api.module.impl.visual.NoRender;

@Mixin(targets={"net/minecraft/InGameHud$HeartType"})
public abstract class GuiHeartTypeMixin {
    @WrapOperation(method={"fromPlayerState(Lnet/minecraft/PlayerEntity;)Lnet/minecraft/InGameHud$HeartType;"}, at={@At(value="INVOKE", target="Lnet/minecraft/PlayerEntity;hasStatusEffect(Lnet/minecraft/RegistryEntry;)Z")}, require=0)
    private static boolean cataclysm$witherHearts(PlayerEntity player, RegistryEntry<StatusEffect> effect, Operation<Boolean> original) {
        if (effect == StatusEffects.WITHER && NoRender.isActive("Wither Hearts")) {
            return false;
        }
        return (Boolean)original.call(new Object[]{player, effect});
    }
}

