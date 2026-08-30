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


import polaris.core.AAaBk6iFwK6UeF;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.VnloTr8LOXRrrBt;
import polaris.core.mSzKA0jZtZ;
import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
   @Shadow
   @Final
   protected int backgroundWidth;
   @Shadow
   @Final
   protected int backgroundHeight;
   @Shadow
   @Nullable
   protected Slot focusedSlot;
   @Unique
   private boolean cataclysm$screenScaled;

   @Inject(
      method = "renderMain(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawSlots(Lnet/minecraft/client/gui/DrawContext;II)V"),
      require = 0
   )
   private void cataclysm$beforeSlots(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      SEM94wVxyfftRmvERT.postEvent(new AAaBk6iFwK6UeF(VnloTr8LOXRrrBt.SLOTS_BACKGROUND, graphics, this.focusedSlot, this.backgroundWidth, this.backgroundHeight));
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("RETURN"), require = 0)
   private void cataclysm$handledScreenRender(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      SEM94wVxyfftRmvERT.postEvent(new AAaBk6iFwK6UeF(VnloTr8LOXRrrBt.POST, graphics, this.focusedSlot, this.backgroundWidth, this.backgroundHeight));
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), require = 0)
   private void cataclysm$animateScreenStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      this.cataclysm$screenScaled = false;
      Screen self = (Screen)(Object)this;
      if (mSzKA0jZtZ.screenEnabled(self)) {
         float scale = mSzKA0jZtZ.screenScale(self);
         float centerX = graphics.getScaledWindowWidth() / 2.0F;
         float centerY = graphics.getScaledWindowHeight() / 2.0F;
         graphics.getMatrices().pushMatrix();
         graphics.getMatrices().translate(centerX, centerY);
         graphics.getMatrices().scale(scale, scale);
         graphics.getMatrices().translate(-centerX, -centerY);
         this.cataclysm$screenScaled = true;
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"), require = 0)
   private void cataclysm$animateScreenEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (this.cataclysm$screenScaled) {
         graphics.getMatrices().popMatrix();
         this.cataclysm$screenScaled = false;
      }
   }

   @Inject(method = "close()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$animateScreenClose(CallbackInfo ci) {
      if (mSzKA0jZtZ.deferScreenClose((Screen)(Object)this)) {
         ci.cancel();
      }
   }

   @Inject(method = "removed()V", at = @At("HEAD"), require = 0)
   private void cataclysm$animateScreenRemoved(CallbackInfo ci) {
      mSzKA0jZtZ.resetScreenState();
   }
}
