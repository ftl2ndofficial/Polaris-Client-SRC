package polaris.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import polaris.api.events.impl.FireworkEvent;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.movement.SuperFireWork;
import polaris.manager.Manager;

@Mixin(value={FireworkRocketEntity.class})
public abstract class FireworkRocketEntityMixin
extends Entity {
    @Shadow
    @Nullable
    private LivingEntity shooter;

    private FireworkRocketEntityMixin(World level) {
        super(EntityType.FIREWORK_ROCKET, level);
    }

    @WrapOperation(method={"tick()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/LivingEntity;getRotationVector()Lnet/minecraft/Vec3d;")}, require=0)
    private Vec3d cataclysm$getRotationVectorHook(LivingEntity instance, Operation<Vec3d> original) {
        if (this.cataclysm$shouldModifyFireworkBoost() && this.shooter == MinecraftClient.getInstance().player && this.shooter.isGliding()) {
            return AngleConnection.INSTANCE.getMoveRotation().toVector();
        }
        return (Vec3d)original.call(new Object[]{instance});
    }

    @WrapOperation(method={"tick()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/LivingEntity;setVelocity(Lnet/minecraft/Vec3d;)V")}, require=0)
    private void cataclysm$setVelocityHook(LivingEntity instance, Vec3d velocity, Operation<Void> original) {
        if (this.cataclysm$shouldModifyFireworkBoost() && this.shooter == MinecraftClient.getInstance().player && this.shooter.isGliding()) {
            FireworkEvent event = Manager.postEvent(new FireworkEvent(velocity));
            original.call(new Object[]{instance, event.getVector()});
            return;
        }
        original.call(new Object[]{instance, velocity});
    }

    @Unique
    private boolean cataclysm$shouldModifyFireworkBoost() {
        ModuleManager modules = Manager.getModules();
        return modules != null && modules.isEnabled(SuperFireWork.class);
    }
}

