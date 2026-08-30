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


import polaris.core.mSzKA0jZtZ;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerListHud.class)
public class PlayerTabOverlayMixin {
   @Unique
   private boolean cataclysm$tabScaled;

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"), require = 0)
   private void cataclysm$scaleTabStart(DrawContext graphics, int width, Scoreboard scoreboard, ScoreboardObjective objective, CallbackInfo ci) {
      this.cataclysm$tabScaled = false;
      if (mSzKA0jZtZ.tabEnabled()) {
         float scale = mSzKA0jZtZ.tabScale();
         float centerX = width / 2.0F;
         graphics.getMatrices().pushMatrix();
         graphics.getMatrices().translate(centerX, 0.0F);
         graphics.getMatrices().scale(scale, scale);
         graphics.getMatrices().translate(-centerX, 0.0F);
         this.cataclysm$tabScaled = true;
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("TAIL"), require = 0)
   private void cataclysm$scaleTabEnd(DrawContext graphics, int width, Scoreboard scoreboard, ScoreboardObjective objective, CallbackInfo ci) {
      if (this.cataclysm$tabScaled) {
         graphics.getMatrices().popMatrix();
         this.cataclysm$tabScaled = false;
      }
   }
}
