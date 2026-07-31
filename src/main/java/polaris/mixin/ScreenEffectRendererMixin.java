package polaris.mixin;

import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={InGameOverlayRenderer.class})
public abstract class ScreenEffectRendererMixin {
    @Inject(method={"renderFireOverlay(Lnet/minecraft/MatrixStack;Lnet/minecraft/VertexConsumerProvider;Lnet/minecraft/Sprite;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private static void cataclysm$renderFire(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci) {
        if (NoRender.isActive("Fire")) {
            ci.cancel();
        }
    }

    @Inject(method={"renderInWallOverlay(Lnet/minecraft/Sprite;Lnet/minecraft/MatrixStack;Lnet/minecraft/VertexConsumerProvider;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private static void cataclysm$renderBlockOverlay(Sprite sprite, MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        if (NoRender.isActive("Block Overlay") || NoRender.isActive("Lava")) {
            ci.cancel();
        }
    }

    @Inject(method={"setFloatingItem(Lnet/minecraft/ItemStack;Lnet/minecraft/Random;)V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$displayItemActivation(ItemStack floatingItem, Random random, CallbackInfo ci) {
        if (floatingItem != null && floatingItem.isOf(Items.TOTEM_OF_UNDYING) && NoRender.isActive("Totem Animation")) {
            ci.cancel();
        }
    }
}

