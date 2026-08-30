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


import polaris.core.LJxSQlCZbhXeRqHNVT;
import polaris.gui.CustomMainMenuScreen;
import polaris.core.YGhNxxBCJBIUg;
import polaris.gui.ThemeEditorScreen;
import net.minecraft.entity.Entity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftMixin {
   @Inject(method = "hasOutline(Lnet/minecraft/entity/Entity;)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$shaderChamsGlow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
      if (LJxSQlCZbhXeRqHNVT.shouldForceGlow(entity)) {
         cir.setReturnValue(true);
      }
   }

   @Inject(method = "onResolutionChanged()V", at = @At("TAIL"))
   private void applyDarkMode(CallbackInfo ci) {
      applyWindowTitle();
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.getWindow() != null) {
         YGhNxxBCJBIUg.setDarkMode(client.getWindow().getHandle(), true);
      }
   }

   @Inject(method = "updateWindowTitle()V", at = @At("TAIL"))
   private void applyCustomTitle(CallbackInfo ci) {
      applyWindowTitle();
   }

   @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true)
   private void polaris$replaceTitleScreen(Screen screen, CallbackInfo ci) {
      MinecraftClient self = (MinecraftClient)(Object)this;
      if (screen instanceof TitleScreen && !(screen instanceof CustomMainMenuScreen) && !(screen instanceof ThemeEditorScreen)) {
         if (!ThemeEditorScreen.COMPLETED) {
            self.setScreen(new ThemeEditorScreen());
         } else {
            self.setScreen(new CustomMainMenuScreen());
         }

         ci.cancel();
      }
   }

   public static void applyWindowTitle() {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.getWindow() != null) {
         String user = client.getSession() == null ? "User" : client.getSession().getUsername();
         if (user == null || user.isBlank()) {
            user = "User";
         }

         client.getWindow().setTitle("Polaris Client - (" + user + ")");
      }
   }
}
