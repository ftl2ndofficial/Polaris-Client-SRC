package polaris.mixin;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.module.misc.CustomSwordModule;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public abstract class MixinItemModelResolver {
   @ModifyVariable(
      method = "updateForLivingEntity(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/entity/LivingEntity;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack cataclysm$hookUpdateForLiving(ItemStack stack) {
      CustomSwordModule replacer = CustomSwordModule.getInstance();
      return replacer == null ? stack : replacer.getRenderStack(stack);
   }

   @ModifyVariable(
      method = "updateForNonLivingEntity(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/entity/Entity;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack cataclysm$hookUpdateForNonLiving(ItemStack stack) {
      CustomSwordModule replacer = CustomSwordModule.getInstance();
      return replacer == null ? stack : replacer.getRenderStack(stack);
   }

   @ModifyVariable(
      method = "clearAndUpdate(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/world/World;Lnet/minecraft/util/HeldItemContext;I)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack cataclysm$hookUpdateForTopItem(ItemStack stack) {
      CustomSwordModule replacer = CustomSwordModule.getInstance();
      return replacer == null ? stack : replacer.getRenderStack(stack);
   }

   @ModifyVariable(
      method = "update(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/world/World;Lnet/minecraft/util/HeldItemContext;I)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack cataclysm$hookAppendItemLayers(ItemStack stack) {
      CustomSwordModule replacer = CustomSwordModule.getInstance();
      return replacer == null ? stack : replacer.getRenderStack(stack);
   }
}
