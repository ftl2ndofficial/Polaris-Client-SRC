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


import polaris.core.Sw4DPrJGq22pEVn4y;
import polaris.core.ouiwqjRDQmwv18jFJ;
import java.util.UUID;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntityRenderState.class)
public abstract class AvatarRenderStateMixin implements ouiwqjRDQmwv18jFJ {
   @Unique
   private boolean polaris$localPlayer;
   @Unique
   private UUID polaris$playerId;
   @Unique
   private Sw4DPrJGq22pEVn4y polaris$previewModel;
   @Unique
   private boolean polaris$previewSolo;

   @Override
   public void polaris$setLocalPlayer(boolean localPlayer) {
      this.polaris$localPlayer = localPlayer;
   }

   @Override
   public boolean polaris$isLocalPlayer() {
      return this.polaris$localPlayer;
   }

   @Override
   public void polaris$setPlayerId(UUID playerId) {
      this.polaris$playerId = playerId;
   }

   @Override
   public UUID polaris$getPlayerId() {
      return this.polaris$playerId;
   }

   @Override
   public void polaris$setPreview(Sw4DPrJGq22pEVn4y model, boolean solo) {
      this.polaris$previewModel = model;
      this.polaris$previewSolo = solo && model != null;
   }

   @Override
   public Sw4DPrJGq22pEVn4y polaris$getPreviewModel() {
      return this.polaris$previewModel;
   }

   @Override
   public boolean polaris$isPreviewSolo() {
      return this.polaris$previewSolo;
   }
}
