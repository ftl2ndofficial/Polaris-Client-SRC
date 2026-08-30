package polaris.core;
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


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

@nGBvL
@Ml5nP
public class mrvEVcoJhv extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
   public final ktgg5yd8qombKny cosmeticRenderer = ktgg5yd8qombKny.getInstance();
   public static volatile Sw4DPrJGq22pEVn4y previewOverride;
   public static volatile boolean previewSolo;
   private static final String[] COSMETIC_TYPES = new String[]{"hat", "wings", "cape", "pet", "bodywear"};

   public mrvEVcoJhv(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> var1) {
      super(var1);
   }

   public static boolean isPreviewSolo(PlayerEntityRenderState var0) {
      return var0 instanceof ouiwqjRDQmwv18jFJ var1 && var1.polaris$isPreviewSolo();
   }

   public static void setPreviewOverride(Sw4DPrJGq22pEVn4y var0) {
      setPreviewOverride(var0, false);
   }

   public static Sw4DPrJGq22pEVn4y peekPreviewModel() {
      return previewOverride;
   }

   public void render(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, PlayerEntityRenderState var4, float var5, float var6) {
      AbstractClientPlayerEntity var7 = this.QPFTkdhyd(var4);
      if (var7 != null) {
         List var8 = this.R1hAyL6iKq(var4, var7);
         if (!var8.isEmpty()) {
            Immediate var9 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
            PlayerEntityModel var10 = (PlayerEntityModel)this.getContextModel();
            boolean var11 = var4 instanceof ouiwqjRDQmwv18jFJ var12 && var12.polaris$isPreviewSolo();

            for (Sw4DPrJGq22pEVn4y var13 : (List<Sw4DPrJGq22pEVn4y>)(List<?>)var8) {
               this.cosmeticRenderer.renderCosmetic(var13, var7, var1, var9, var3, var10, var5, var11, var4);
            }
         }
      }
   }

   public static void applyPreviewIsolation(PlayerEntityRenderState var0) {
      if (previewSolo && var0 != null) {
         if (var0 instanceof ouiwqjRDQmwv18jFJ var1) {
            if (!var1.polaris$isLocalPlayer()) {
               return;
            }

            var1.polaris$setPreview(previewOverride, true);
         }

         var0.hatVisible = false;
         var0.jacketVisible = false;
         var0.leftPantsLegVisible = false;
         var0.rightPantsLegVisible = false;
         var0.leftSleeveVisible = false;
         var0.rightSleeveVisible = false;
         var0.capeVisible = false;
         var0.extraEars = false;
         var0.stuckArrowCount = 0;
         var0.stingerCount = 0;
         var0.leftShoulderParrotVariant = null;
         var0.rightShoulderParrotVariant = null;
         var0.equippedHeadStack = ItemStack.EMPTY;
         var0.equippedChestStack = ItemStack.EMPTY;
         var0.equippedLegsStack = ItemStack.EMPTY;
         var0.equippedFeetStack = ItemStack.EMPTY;
         var0.rightHandItem = ItemStack.EMPTY;
         var0.leftHandItem = ItemStack.EMPTY;
         var0.rightHandItemState.clear();
         var0.leftHandItemState.clear();
         var0.spyglassState.clear();
         var0.headItemRenderState.clear();
         var0.displayName = null;
         var0.playerName = null;
         var0.onFire = false;
         var0.shadowRadius = 0.0F;
         var0.shadowPieces.clear();
      }
   }

   public static boolean shouldHideVanillaCape(PlayerEntityRenderState var0) {
      if (var0 == null) {
         return false;
      }

      boolean var1 = var0 instanceof ouiwqjRDQmwv18jFJ var2 && var2.polaris$isLocalPlayer();
      if (var1) {
         if (var0 instanceof ouiwqjRDQmwv18jFJ var9 && var9.polaris$isPreviewSolo() && var9.polaris$getPreviewModel() != null) {
            return var9.polaris$getPreviewModel().isCape();
         } else if (previewSolo && previewOverride != null) {
            return previewOverride.isCape();
         } else if (previewOverride != null && previewOverride.isCape()) {
            return true;
         } else if (var0 instanceof ouiwqjRDQmwv18jFJ var10 && var10.polaris$getPreviewModel() != null && var10.polaris$getPreviewModel().isCape()) {
            return true;
         } else {
            for (Sw4DPrJGq22pEVn4y var13 : vvriqliQmVYCivLw.getInstance().getAllCosmetics().values()) {
               if (var13.isEquipped() && var13.isCape()) {
                  return true;
               }
            }

            return false;
         }
      } else {
         UUID var8 = var0 instanceof ouiwqjRDQmwv18jFJ var3 ? var3.polaris$getPlayerId() : null;
         Set var12 = var8 != null ? QeipTjZrSyZkVF.getInstance().getRemoteCosmetics(var8) : Set.of();
         if (var12.isEmpty() && MinecraftClient.getInstance().world != null && var8 != null) {
            for (AbstractClientPlayerEntity var5 : MinecraftClient.getInstance().world.getPlayers()) {
               if (var5.getUuid().equals(var8)) {
                  var12 = QeipTjZrSyZkVF.getInstance().getRemoteCosmeticsByName(var5.getGameProfile().name());
                  break;
               }
            }
         }

         vvriqliQmVYCivLw var14 = vvriqliQmVYCivLw.getInstance();

         for (Integer var6 : (List<Integer>)(List<?>)var12) {
            Sw4DPrJGq22pEVn4y var7 = var14.getCosmetic(var6);
            if (var7 != null && var7.isCape()) {
               return true;
            }
         }

         return false;
      }
   }

   public List<Sw4DPrJGq22pEVn4y> R1hAyL6iKq(PlayerEntityRenderState var1, AbstractClientPlayerEntity var2) {
      boolean var3 = var1 instanceof ouiwqjRDQmwv18jFJ var4 && var4.polaris$isLocalPlayer();
      if (var3) {
         if (var1 instanceof ouiwqjRDQmwv18jFJ var9 && var9.polaris$isPreviewSolo() && var9.polaris$getPreviewModel() != null) {
            return List.of(var9.polaris$getPreviewModel());
         } else {
            Sw4DPrJGq22pEVn4y var10 = previewOverride;
            if (previewSolo && var10 != null) {
               return List.of(var10);
            }

            List var12 = this.O3TvbXvRqO();
            if (var10 != null && !var12.contains(var10)) {
               var12 = new ArrayList(var12);
               var12.add(var10);
            }

            if (var1 instanceof ouiwqjRDQmwv18jFJ var6) {
               Sw4DPrJGq22pEVn4y var7 = var6.polaris$getPreviewModel();
               if (var7 != null && !var12.contains(var7)) {
                  var12 = new ArrayList(var12);
                  var12.add(var7);
               }
            }

            return var12;
         }
      } else {
         UUID var8 = var1 instanceof ouiwqjRDQmwv18jFJ var5 ? var5.polaris$getPlayerId() : var2.getUuid();
         if (var8 == null) {
            var8 = var2.getUuid();
         }

         Set var11 = QeipTjZrSyZkVF.getInstance().getRemoteCosmetics(var8);
         if (var11.isEmpty()) {
            var11 = QeipTjZrSyZkVF.getInstance().getRemoteCosmeticsByName(var2.getGameProfile().name());
         }

         return this.GfxgukaIyBiD(var11);
      }
   }

   public List<Sw4DPrJGq22pEVn4y> GfxgukaIyBiD(Set<Integer> var1) {
      if (var1 != null && !var1.isEmpty()) {
         a6PEQWgORg var2 = a6PEQWgORg.getInstance();
         if (!var2.isLoaded()) {
            var2.loadAll();
         }

         vvriqliQmVYCivLw var3 = vvriqliQmVYCivLw.getInstance();
         ArrayList var4 = new ArrayList();

         for (Integer var6 : var1) {
            Sw4DPrJGq22pEVn4y var7 = var3.getCosmetic(var6);
            if (var7 != null && var7.isWearable()) {
               var4.add(var7);
            }
         }

         return var4;
      } else {
         return List.of();
      }
   }

   public AbstractClientPlayerEntity QPFTkdhyd(PlayerEntityRenderState var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1 instanceof ouiwqjRDQmwv18jFJ var3) {
         if (var3.polaris$isLocalPlayer()) {
            return var2.player;
         }

         UUID var4 = var3.polaris$getPlayerId();
         if (var4 != null && var2.world != null) {
            for (AbstractClientPlayerEntity var6 : var2.world.getPlayers()) {
               if (var6.getUuid().equals(var4)) {
                  return var6;
               }
            }
         }
      }

      return null;
   }

   public List<Sw4DPrJGq22pEVn4y> O3TvbXvRqO() {
      a6PEQWgORg var1 = a6PEQWgORg.getInstance();
      if (!var1.isLoaded()) {
         var1.loadAll();
      }

      vvriqliQmVYCivLw var2 = vvriqliQmVYCivLw.getInstance();
      ArrayList var3 = new ArrayList();

      for (Sw4DPrJGq22pEVn4y var5 : var2.getAllCosmetics().values()) {
         if (var5.isEquipped() && var5.isWearable()) {
            var3.add(var5);
         }
      }

      if (var3.isEmpty()) {
         for (String var7 : COSMETIC_TYPES) {
            Map var8 = var1.getTexturesByType(var7);

            for (Integer var10 : ((Set<Integer>) (Object) var8.keySet())) {
               Sw4DPrJGq22pEVn4y var11 = var2.getCosmetic(var10);
               if (var11 != null && var11.isWearable()) {
                  var3.add(var11);
               }
            }
         }
      }

      return var3;
   }

   public static boolean isPreviewSolo() {
      return previewSolo;
   }

   public static void setPreviewOverride(Sw4DPrJGq22pEVn4y var0, boolean var1) {
      previewOverride = var0;
      previewSolo = var1 && var0 != null;
   }
}
