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
import polaris.module.visual.NoRenderModule;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class GuiNoRenderMixin {
   @Inject(method = "renderNauseaOverlay(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$confusion(DrawContext graphics, float nauseaStrength, CallbackInfo ci) {
      if (NoRenderModule.isActive("Nausea")) {
         ci.cancel();
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$scoreboard(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
      if (NoRenderModule.isActive("Scoreboard")) {
         ci.cancel();
      }
   }

   @Inject(method = "renderBossBarHud(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$bossOverlay(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
      if (NoRenderModule.isActive("Bossbar")) {
         ci.cancel();
      }
   }

   @Inject(method = "renderHotbar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$hotbar(DrawContext graphics, RenderTickCounter deltaTracker, CallbackInfo ci) {
      if (HudModule.shouldRenderCustomHotbar()) {
         ci.cancel();
         float pt = 0.0F;

         try {
            pt = deltaTracker.getTickProgress(false);
         } catch (Throwable var6) {
         }

         HudModule.renderCustomHotbarNow(graphics, pt);
      }
   }
}
