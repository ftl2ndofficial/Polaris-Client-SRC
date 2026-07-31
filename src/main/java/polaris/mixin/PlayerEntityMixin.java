package polaris.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.PlayerTravelEvent;
import polaris.api.events.impl.SwimmingEvent;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.manager.Manager;

@Mixin(value={PlayerEntity.class})
public abstract class PlayerEntityMixin {
    @Unique
    private boolean cataclysm$restoreAttackYaw;
    @Unique
    private float cataclysm$attackYawBefore;

    @Inject(method={"attack(Lnet/minecraft/Entity;)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$attackYawHead(Entity target, CallbackInfo ci) {
        this.cataclysm$restoreAttackYaw = false;
        if (this != MinecraftClient.getInstance().player) {
            return;
        }
        Angle angle = AngleConnection.INSTANCE.getMoveRotation();
        if (angle != null) {
            PlayerEntity player = (PlayerEntity)this;
            this.cataclysm$attackYawBefore = player.getYaw();
            this.cataclysm$restoreAttackYaw = true;
            player.setYaw(angle.getYaw());
        }
    }

    @Inject(method={"attack(Lnet/minecraft/Entity;)V"}, at={@At(value="RETURN")}, require=0)
    private void cataclysm$attackYawReturn(Entity target, CallbackInfo ci) {
        if (this.cataclysm$restoreAttackYaw) {
            ((PlayerEntity)this).setYaw(this.cataclysm$attackYawBefore);
            this.cataclysm$restoreAttackYaw = false;
        }
    }

    @Inject(method={"travel(Lnet/minecraft/Vec3d;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$onTravelPre(Vec3d movementInput, CallbackInfo ci) {
        if (this != MinecraftClient.getInstance().player) {
            return;
        }
        PlayerTravelEvent event = Manager.postEvent(new PlayerTravelEvent(movementInput, true));
        if (event.isCancelled()) {
            ci.cancel();
        }
    }

    @ModifyExpressionValue(method={"travel(Lnet/minecraft/Vec3d;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/PlayerEntity;getRotationVector()Lnet/minecraft/Vec3d;")}, require=0)
    private Vec3d cataclysm$travelLookAngle(Vec3d original) {
        if (this != MinecraftClient.getInstance().player) {
            return original;
        }
        SwimmingEvent event = Manager.postEvent(new SwimmingEvent(original));
        return event.getVector();
    }

    @Inject(method={"travel(Lnet/minecraft/Vec3d;)V"}, at={@At(value="RETURN")}, require=0)
    private void cataclysm$onTravelPost(Vec3d movementInput, CallbackInfo ci) {
        if (this == MinecraftClient.getInstance().player) {
            Manager.postEvent(new PlayerTravelEvent(movementInput, false));
        }
    }
}

