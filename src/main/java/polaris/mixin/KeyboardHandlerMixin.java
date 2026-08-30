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


import polaris.event.KeyEvent;
import polaris.core.SEM94wVxyfftRmvERT;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil.Type;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardHandlerMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Inject(method = "onKey(JILnet/minecraft/client/input/KeyInput;)V", at = @At("HEAD"), cancellable = true)
   private void cataclysm$toggleClickGui(long window, int action, KeyInput event, CallbackInfo ci) {
      boolean allowGuiBind = action == 1 && (event.key() == 344 || event.key() == 345);
      if (event.key() != -1 && window == this.client.getWindow().getHandle() && (this.client.currentScreen == null || allowGuiBind)) {
         SEM94wVxyfftRmvERT.postEvent(new KeyEvent(this.client.currentScreen, Type.KEYSYM, event.key(), action));
      }

      if (action == 1 && SEM94wVxyfftRmvERT.handleClickGuiKeyPressed(this.client, event.key())) {
         ci.cancel();
      }
   }
}
