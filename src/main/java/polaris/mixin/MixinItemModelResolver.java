package polaris.mixin;

import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import polaris.api.module.impl.misc.CustomSword;

@Mixin(value={ItemModelManager.class})
public abstract class MixinItemModelResolver {
    @ModifyVariable(method={"updateForLivingEntity(Lnet/minecraft/ItemRenderState;Lnet/minecraft/ItemStack;Lnet/minecraft/ItemDisplayContext;Lnet/minecraft/LivingEntity;)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private ItemStack cataclysm$hookUpdateForLiving(ItemStack stack) {
        CustomSword replacer = CustomSword.getInstance();
        if (replacer == null) {
            return stack;
        }
        return replacer.getRenderStack(stack);
    }

    @ModifyVariable(method={"updateForNonLivingEntity(Lnet/minecraft/ItemRenderState;Lnet/minecraft/ItemStack;Lnet/minecraft/ItemDisplayContext;Lnet/minecraft/Entity;)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private ItemStack cataclysm$hookUpdateForNonLiving(ItemStack stack) {
        CustomSword replacer = CustomSword.getInstance();
        if (replacer == null) {
            return stack;
        }
        return replacer.getRenderStack(stack);
    }

    @ModifyVariable(method={"clearAndUpdate(Lnet/minecraft/ItemRenderState;Lnet/minecraft/ItemStack;Lnet/minecraft/ItemDisplayContext;Lnet/minecraft/World;Lnet/minecraft/HeldItemContext;I)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private ItemStack cataclysm$hookUpdateForTopItem(ItemStack stack) {
        CustomSword replacer = CustomSword.getInstance();
        if (replacer == null) {
            return stack;
        }
        return replacer.getRenderStack(stack);
    }

    @ModifyVariable(method={"update(Lnet/minecraft/ItemRenderState;Lnet/minecraft/ItemStack;Lnet/minecraft/ItemDisplayContext;Lnet/minecraft/World;Lnet/minecraft/HeldItemContext;I)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0)
    private ItemStack cataclysm$hookAppendItemLayers(ItemStack stack) {
        CustomSword replacer = CustomSword.getInstance();
        if (replacer == null) {
            return stack;
        }
        return replacer.getRenderStack(stack);
    }
}

