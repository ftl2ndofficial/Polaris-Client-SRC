package polaris.mixin;

import java.util.HashMap;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.ItemPhysics;

@Mixin(value={ItemEntityRenderer.class})
public abstract class MixinItemEntityRenderer {
    @Unique
    private static final WeakHashMap<ItemEntityRenderState, Boolean> cataclysm$groundStateMap = new WeakHashMap();
    @Unique
    private static final HashMap<Integer, Integer> cataclysm$groundHoldMap = new HashMap();
    @Unique
    private ItemEntityRenderState cataclysm$currentState;

    @Inject(method={"updateRenderState(Lnet/minecraft/ItemEntity;Lnet/minecraft/ItemEntityRenderState;F)V"}, at={@At(value="HEAD")}, require=0)
    private void cataclysm$captureGroundState(ItemEntity entity, ItemEntityRenderState state, float tickDelta, CallbackInfo ci) {
        cataclysm$groundStateMap.put(state, MixinItemEntityRenderer.cataclysm$resolveGroundState(entity, entity.isOnGround()));
    }

    @Redirect(method={"render(Lnet/minecraft/ItemEntityRenderState;Lnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;Lnet/minecraft/CameraRenderState;)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/MatrixStack;translate(FFF)V", ordinal=0), require=0)
    private void cataclysm$translate(MatrixStack matrices, float x, float y, float z, ItemEntityRenderState state, MatrixStack matricesArg, OrderedRenderCommandQueue submitNodeCollector, CameraRenderState cameraRenderState) {
        this.cataclysm$currentState = state;
        boolean enabled = MixinItemEntityRenderer.cataclysm$isItemPhysicsEnabled();
        boolean stableGround = cataclysm$groundStateMap.getOrDefault(state, false);
        if (enabled || stableGround) {
            Box box = state.itemRenderState.getModelBoundingBox();
            matrices.translate(x, -((float)box.minY) + 0.0625f, z);
        } else {
            matrices.translate(x, y, z);
        }
    }

    @Redirect(method={"render(Lnet/minecraft/ItemEntityRenderState;Lnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;Lnet/minecraft/CameraRenderState;)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/ItemEntityRenderer;render(Lnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;ILnet/minecraft/ItemStackEntityRenderState;Lnet/minecraft/Random;Lnet/minecraft/Box;)V"), require=0)
    private void cataclysm$renderPhysics(MatrixStack matrices, OrderedRenderCommandQueue submitNodeCollector, int light, ItemStackEntityRenderState stackState, Random random, Box box) {
        if (MixinItemEntityRenderer.cataclysm$isItemPhysicsEnabled() && this.cataclysm$currentState != null) {
            float age = this.cataclysm$currentState.age;
            float offset = this.cataclysm$currentState.uniqueOffset;
            boolean onGround = cataclysm$groundStateMap.getOrDefault(this.cataclysm$currentState, false);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotation(-ItemEntity.getRotation((float)age, (float)offset)));
            if (onGround) {
                matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
                matrices.translate(0.0f, -((float)box.getLengthY() / 2.0f) + 0.0625f, 0.0f);
            } else {
                matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees((age * 15.0f + offset * 360.0f) % 360.0f));
            }
        }
        ItemEntityRenderer.render((MatrixStack)matrices, (OrderedRenderCommandQueue)submitNodeCollector, (int)light, (ItemStackEntityRenderState)stackState, (Random)random, (Box)box);
    }

    @Unique
    private static boolean cataclysm$isItemPhysicsEnabled() {
        ItemPhysics itemPhysics = ItemPhysics.getInstance();
        return itemPhysics != null && itemPhysics.isEnabled();
    }

    @Unique
    private static boolean cataclysm$resolveGroundState(ItemEntity entity, boolean onGround) {
        boolean lowMotion;
        int entityId = entity.getId();
        if (onGround) {
            cataclysm$groundHoldMap.put(entityId, 8);
            MixinItemEntityRenderer.cataclysm$trimGroundMap();
            return true;
        }
        Integer holdTicks = cataclysm$groundHoldMap.get(entityId);
        if (holdTicks == null || holdTicks <= 0) {
            return false;
        }
        Vec3d velocity = entity.getVelocity();
        boolean bl = lowMotion = Math.abs(velocity.x) <= 0.08 && Math.abs(velocity.y) <= 0.08 && Math.abs(velocity.z) <= 0.08;
        if (!lowMotion) {
            cataclysm$groundHoldMap.remove(entityId);
            return false;
        }
        if (holdTicks == 1) {
            cataclysm$groundHoldMap.remove(entityId);
        } else {
            cataclysm$groundHoldMap.put(entityId, holdTicks - 1);
        }
        return true;
    }

    @Unique
    private static void cataclysm$trimGroundMap() {
        if (cataclysm$groundHoldMap.size() > 4096) {
            cataclysm$groundHoldMap.clear();
        }
    }
}

