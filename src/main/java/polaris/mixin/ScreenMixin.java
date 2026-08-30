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


import polaris.core.PSLKbkgElrVvTGa;
import polaris.core.vgyNmWZgGeCBq;
import net.minecraft.text.ClickEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.ClickEvent.CopyToClipboard;
import net.minecraft.text.ClickEvent.RunCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {
   @Inject(
      method = "handleBasicClickEvent(Lnet/minecraft/text/ClickEvent;Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/gui/screen/Screen;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void cataclysm$handleClientClickEvent(ClickEvent clickEvent, MinecraftClient client, Screen screen, CallbackInfo ci) {
      if (clickEvent instanceof CopyToClipboard copyToClipboard) {
         String value = copyToClipboard.value();
         if (client != null && client.keyboard != null && value != null && !value.isEmpty()) {
            client.keyboard.setClipboard(value);
            vgyNmWZgGeCBq.brandmessage("Copied to clipboard.");
            ci.cancel();
            return;
         }
      }

      if (clickEvent instanceof RunCommand runCommand) {
         String command = runCommand.command();
         PSLKbkgElrVvTGa manager = PSLKbkgElrVvTGa.getInstance();
         if (manager != null && command != null && command.startsWith(manager.getPrefix())) {
            manager.execute(command.substring(manager.getPrefix().length()));
            ci.cancel();
         }
      }
   }
}
