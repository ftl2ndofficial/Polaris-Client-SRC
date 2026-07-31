package polaris.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.ItemStack;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.events.impl.HandAnimationEvent;
import polaris.api.events.impl.HandOffsetEvent;
import polaris.api.events.impl.HeldItemUpdateEvent;
import polaris.api.events.impl.ItemRendererEvent;
import polaris.manager.Manager;

@Mixin(value={HeldItemRenderer.class})
public abstract class HeldItemRendererMixin {
    @Shadow
    private ItemStack mainHand;
    @Shadow
    private ItemStack offHand;
    @Unique
    private MatrixStack cataclysm$customSwingMatrices;
    @Unique
    private Hand cataclysm$customSwingHand;
    @Unique
    private float cataclysm$customSwingProgress;

    @Inject(method={"updateHeldItems()V"}, at={@At(value="TAIL")})
    private void cataclysm$updateHeldItems(CallbackInfo ci) {
        HeldItemUpdateEvent event = Manager.postEvent(new HeldItemUpdateEvent(this.mainHand, this.offHand));
        if (event.getMainHand() != this.mainHand) {
            this.mainHand = event.getMainHand();
        }
        if (event.getOffHand() != this.offHand) {
            this.offHand = event.getOffHand();
        }
    }

    @WrapOperation(method={"renderItem(FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;Lnet/minecraft/ClientPlayerEntity;I)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/AbstractClientPlayerEntity;FFLnet/minecraft/Hand;FLnet/minecraft/ItemStack;FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;I)V")}, require=0)
    private void cataclysm$itemRenderHook(HeldItemRenderer instance, AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue nodeCollector, int light, Operation<Void> original) {
        ItemRendererEvent event = Manager.postEvent(new ItemRendererEvent(player, item, hand));
        original.call(new Object[]{instance, event.getPlayer(), Float.valueOf(tickDelta), Float.valueOf(pitch), event.getHand(), Float.valueOf(swingProgress), event.getStack(), Float.valueOf(equipProgress), matrices, nodeCollector, light});
    }

    @Inject(method={"renderFirstPersonItem(Lnet/minecraft/AbstractClientPlayerEntity;FFLnet/minecraft/Hand;FLnet/minecraft/ItemStack;FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;I)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/MatrixStack;push()V", shift=At.Shift.AFTER)}, require=0)
    private void cataclysm$handOffset(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack stack, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue nodeCollector, int light, CallbackInfo ci) {
        HandOffsetEvent event = Manager.postEvent(new HandOffsetEvent(matrices, stack, hand));
        float scale = event.getScale();
        if (scale != 1.0f) {
            matrices.scale(scale, scale, scale);
        }
    }

    @WrapOperation(method={"renderFirstPersonItem(Lnet/minecraft/AbstractClientPlayerEntity;FFLnet/minecraft/Hand;FLnet/minecraft/ItemStack;FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;I)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/HeldItemRenderer;applyEquipOffset(Lnet/minecraft/MatrixStack;Lnet/minecraft/Arm;F)V")}, require=0)
    private void cataclysm$baseSwingAnimation(HeldItemRenderer instance, MatrixStack matrices, Arm arm, float equipProgress, Operation<Void> original, @Local(argsOnly=true) AbstractClientPlayerEntity player, @Local(argsOnly=true) Hand hand, @Local(argsOnly=true, ordinal=2) float swingProgress) {
        if (player.isUsingItem() && player.getActiveHand() == hand) {
            original.call(new Object[]{instance, matrices, arm, Float.valueOf(equipProgress)});
            return;
        }
        HandAnimationEvent event = Manager.postEvent(new HandAnimationEvent(matrices, hand, swingProgress));
        if (event.isCancelled()) {
            this.cataclysm$markCustomSwing(matrices, hand, swingProgress);
            return;
        }
        original.call(new Object[]{instance, matrices, arm, Float.valueOf(equipProgress)});
    }

    @WrapOperation(method={"renderFirstPersonItem(Lnet/minecraft/AbstractClientPlayerEntity;FFLnet/minecraft/Hand;FLnet/minecraft/ItemStack;FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;I)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/HeldItemRenderer;swingArm(FLnet/minecraft/MatrixStack;ILnet/minecraft/Arm;)V")}, require=0)
    private void cataclysm$swingAnimation(HeldItemRenderer instance, float swingProgress, MatrixStack matrices, int armX, Arm arm, Operation<Void> original, @Local(argsOnly=true) AbstractClientPlayerEntity player, @Local(argsOnly=true) Hand hand) {
        if (player.isUsingItem() && player.getActiveHand() == hand) {
            original.call(new Object[]{instance, Float.valueOf(swingProgress), matrices, armX, arm});
            return;
        }
        if (this.cataclysm$consumeCustomSwing(matrices, hand, swingProgress)) {
            return;
        }
        HandAnimationEvent event = Manager.postEvent(new HandAnimationEvent(matrices, hand, swingProgress));
        if (!event.isCancelled()) {
            original.call(new Object[]{instance, Float.valueOf(swingProgress), matrices, armX, arm});
        }
    }

    @Inject(method={"renderFirstPersonItem(Lnet/minecraft/AbstractClientPlayerEntity;FFLnet/minecraft/Hand;FLnet/minecraft/ItemStack;FLnet/minecraft/MatrixStack;Lnet/minecraft/OrderedRenderCommandQueue;I)V"}, at={@At(value="TAIL")}, require=0)
    private void cataclysm$clearSwingAnimation(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack stack, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue nodeCollector, int light, CallbackInfo ci) {
        this.cataclysm$clearCustomSwing();
    }

    @Unique
    private void cataclysm$markCustomSwing(MatrixStack matrices, Hand hand, float swingProgress) {
        this.cataclysm$customSwingMatrices = matrices;
        this.cataclysm$customSwingHand = hand;
        this.cataclysm$customSwingProgress = swingProgress;
    }

    @Unique
    private boolean cataclysm$consumeCustomSwing(MatrixStack matrices, Hand hand, float swingProgress) {
        boolean matches;
        boolean bl = matches = this.cataclysm$customSwingMatrices == matrices && this.cataclysm$customSwingHand == hand && Float.compare(this.cataclysm$customSwingProgress, swingProgress) == 0;
        if (matches) {
            this.cataclysm$clearCustomSwing();
        }
        return matches;
    }

    @Unique
    private void cataclysm$clearCustomSwing() {
        this.cataclysm$customSwingMatrices = null;
        this.cataclysm$customSwingHand = null;
        this.cataclysm$customSwingProgress = 0.0f;
    }
}

