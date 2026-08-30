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


import polaris.module.visual.HudModule;
import polaris.core.NWjyHf4OjQs;
import polaris.core.kGFfU7tSDUVk;
import polaris.core.mSzKA0jZtZ;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
   @Unique
   private boolean cataclysm$chatAnimated;

   @Inject(method = "mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$dragMouseClicked(Click event, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
      Click dragEvent = this.cataclysm$toDragEvent(event);
      HudModule hud = HudModule.getInstance();
      if (hud != null && hud.handleMouseClicked(dragEvent, doubled)) {
         cir.setReturnValue(true);
      } else {
         if (NWjyHf4OjQs.getInstance().handleMouseClicked(dragEvent)) {
            cir.setReturnValue(true);
         }
      }
   }

   @Inject(method = "removed()V", at = @At("HEAD"), require = 0)
   private void cataclysm$cancelDragOnRemoved(CallbackInfo ci) {
      mSzKA0jZtZ.resetChatState();
      NWjyHf4OjQs.getInstance().cancelActiveElement();
   }

   @Inject(method = "close()V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$cancelDragOnClose(CallbackInfo ci) {
      if (mSzKA0jZtZ.deferChatClose()) {
         ci.cancel();
      } else {
         NWjyHf4OjQs.getInstance().cancelActiveElement();
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), require = 0)
   private void cataclysm$animateChatStart(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      this.cataclysm$chatAnimated = false;
      if (mSzKA0jZtZ.chatEnabled()) {
         graphics.getMatrices().pushMatrix();
         graphics.getMatrices().translate(0.0F, mSzKA0jZtZ.chatOffset());
         this.cataclysm$chatAnimated = true;
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"), require = 0)
   private void cataclysm$animateChatEnd(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      if (this.cataclysm$chatAnimated) {
         graphics.getMatrices().popMatrix();
         this.cataclysm$chatAnimated = false;
      }
   }

   @Unique
   private Click cataclysm$toDragEvent(Click event) {
      float scale = kGFfU7tSDUVk.guiIndependentScale();
      if (Math.abs(scale - 1.0F) <= 1.0E-4F) {
         return event;
      }

      MouseInput info = new MouseInput(event.button(), event.modifiers());
      return new Click(event.x() / scale, event.y() / scale, info);
   }
}
