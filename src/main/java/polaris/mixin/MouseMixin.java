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


import polaris.core.B2cNyYWxuFhWtcmvL;
import polaris.event.KeyEvent;
import polaris.core.NWjyHf4OjQs;
import polaris.core.SEM94wVxyfftRmvERT;
import polaris.core.UrHI40hxoTZhRF7K;
import polaris.core.bMJaKQqgfVGKKVKQK;
import polaris.core.fssYvRCOloU;
import polaris.core.kGFfU7tSDUVk;
import polaris.core.rmQUkw6BvfSi;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil.Type;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Inject(method = "onMouseButton(JLnet/minecraft/client/input/MouseInput;I)V", at = @At("HEAD"))
   private void cataclysm$onMouseButton(long window, MouseInput buttonInfo, int action, CallbackInfo ci) {
      int button = buttonInfo.button();
      if (button != -1 && window == this.client.getWindow().getHandle()) {
         if (this.client.currentScreen == null) {
            SEM94wVxyfftRmvERT.postEvent(new KeyEvent(this.client.currentScreen, Type.MOUSE, button, action));
         }

         if (action == 0 && this.client.currentScreen instanceof ChatScreen) {
            Click event = new Click(
               this.client.mouse.getScaledX(this.client.getWindow()),
               this.client.mouse.getScaledY(this.client.getWindow()),
               buttonInfo
            );
            NWjyHf4OjQs.getInstance().handleMouseReleased(cataclysm$toDragEvent(event));
         }
      }
   }

   @Inject(method = "onMouseScroll(JDD)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$onMouseScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (window == this.client.getWindow().getHandle() && this.client.currentScreen instanceof rmQUkw6BvfSi) {
         double mouseX = this.client.mouse.getScaledX(this.client.getWindow());
         double mouseY = this.client.mouse.getScaledY(this.client.getWindow());
         B2cNyYWxuFhWtcmvL.mouseScrolled(mouseX, mouseY, horizontal, vertical);
         ci.cancel();
      } else if (window != this.client.getWindow().getHandle() || this.client.currentScreen == null) {
         UrHI40hxoTZhRF7K event = SEM94wVxyfftRmvERT.postEvent(new UrHI40hxoTZhRF7K(horizontal, vertical));
         if (event.isCancelled()) {
            ci.cancel();
         }
      }
   }

   @WrapOperation(method = "updateMouse(D)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"), require = 0)
   private void cataclysm$modifyMouseRotationInput(ClientPlayerEntity player, double cursorDeltaX, double cursorDeltaY, Operation<Void> original) {
      bMJaKQqgfVGKKVKQK event = SEM94wVxyfftRmvERT.postEvent(new bMJaKQqgfVGKKVKQK((float)cursorDeltaX, (float)cursorDeltaY));
      if (!event.isCancelled()) {
         double dx = event.getCursorDeltaX();
         double dy = event.getCursorDeltaY();
         if (fssYvRCOloU.redirectsMouse()) {
            fssYvRCOloU.applyMouseDelta(dx, dy);
         } else {
            if (fssYvRCOloU.captureMouse) {
               fssYvRCOloU.applyMouseDelta(dx, dy);
            }

            original.call(new Object[]{player, dx, dy});
         }
      }
   }

   @Unique
   private static Click cataclysm$toDragEvent(Click event) {
      float scale = kGFfU7tSDUVk.guiIndependentScale();
      if (Math.abs(scale - 1.0F) <= 1.0E-4F) {
         return event;
      }

      MouseInput info = new MouseInput(event.button(), event.modifiers());
      return new Click(event.x() / scale, event.y() / scale, info);
   }
}
