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


import polaris.core.SMCD3SUYxlPMfQX;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderState.class)
public abstract class GuiRenderStateMixin implements SMCD3SUYxlPMfQX {
   @Unique
   private int cataclysm$layerSerial;

   @Override
   public int cataclysm$getLayerSerial() {
      return this.cataclysm$layerSerial;
   }

   @Inject(method = "createNewRootLayer()V", at = @At("RETURN"))
   private void cataclysm$trackNextStratum(CallbackInfo ci) {
      this.cataclysm$layerSerial++;
   }

   @Inject(method = "goUpLayer()V", at = @At("RETURN"))
   private void cataclysm$trackUpLayer(CallbackInfo ci) {
      this.cataclysm$layerSerial++;
   }

   @Inject(method = "clear()V", at = @At("HEAD"))
   private void cataclysm$resetLayerSerial(CallbackInfo ci) {
      this.cataclysm$layerSerial = 0;
   }
}
