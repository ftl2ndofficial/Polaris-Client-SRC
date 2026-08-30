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


import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceReloader.Store;

@Ml5nP
@dtp3NYrM8Z
@SRt3sbY
@VaQXV
public final class hZGBvzNjAA4 {
   public static boolean reloadListenerRegistered;

   public hZGBvzNjAA4() {
   }

   public static void item(ItemStack var0, float var1, float var2, float var3) {
      item(var0, var1, var2, var3, cpvUlEyKyAsTTX.defaults());
   }

   public static void beginFrame(DrawContext var0) {
      ELBnmmy().beginFrame(var0);
   }

   public static void item(ItemStack var0, float var1, float var2, float var3, cpvUlEyKyAsTTX var4) {
      juVToqnB3l3FffU var5 = new juVToqnB3l3FffU(var0, var1, var2, var3, var4, 0);
      ELBnmmy().enqueue(var5);
      nmFAIUzMDX(var5);
   }

   public static void dBp4JCv7LM(int var0, float var1, float var2, float var3, float var4) {
      String var5 = Integer.toString(var0);
      float var6 = Math.max(4.0F, Math.min(6.0F, var3 * 0.5F));
      float var7 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var5, var6);
      float var8 = var1 + var3 - var7 + var3 * 0.08F;
      float var9 = var2 + var3 - var6 + var3 * 0.04F;
      float var10 = Math.max(0.35F, Math.min(0.75F, var3 * 0.07F));
      int var11 = Math.round(170.0F * var4);
      int var12 = Math.round(255.0F * var4);
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8 + var10, var9 + var10, var6, ColorUtil.rgba(0, 0, 0, var11));
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, var8, var9, var6, ColorUtil.rgba(255, 255, 255, var12));
   }

   public static void close() {
      FnFGCqqCfUb1j.closeInstance();
   }

   public static void clearCaches() {
      ELBnmmy().clearCaches();
   }

   public static void prepareBuffers() {
      ELBnmmy().prepareBuffers();
   }

   public static void item(String var0, float var1, float var2, float var3, cpvUlEyKyAsTTX var4) {
      item(sIKKMsuvDT(var0), var1, var2, var3, var4);
   }

   public static void beginGuiFrame() {
      ELBnmmy().beginGuiFrame();
   }

   public static void nmFAIUzMDX(juVToqnB3l3FffU var0) {
      if (var0 != null && var0.visible()) {
         ItemStack var1 = var0.stack();
         cpvUlEyKyAsTTX var2 = var0.options();
         if (var2.showDurability() && var1.isItemBarVisible()) {
            vlBBkQqw(var1, var0.x, var0.y, var0.size(), var2.alpha());
         }

         if (var2.showCount() && var1.getCount() > 1) {
            dBp4JCv7LM(var1.getCount(), var0.x, var0.y, var0.size(), var2.alpha());
         }
      }
   }

   public static FnFGCqqCfUb1j ELBnmmy() {
      return FnFGCqqCfUb1j.getInstance();
   }

   public static void vlBBkQqw(ItemStack var0, float var1, float var2, float var3, float var4) {
      float var5 = Math.max(8.0F, var3 * 0.78F);
      float var6 = Math.max(1.5F, var3 * 0.07F);
      float var7 = var1 + (var3 - var5) * 0.5F;
      float var8 = var2 + var3 - var6 - Math.max(1.0F, var3 * 0.08F);
      float var9 = Math.max(0.0F, Math.min(1.0F, var0.getItemBarStep() / 13.0F));
      int var10 = var0.getItemBarColor();
      GuiRenderUtil.rect(var7, var8, var5, var6, var6 * 0.5F, ColorUtil.rgba(0, 0, 0, Math.round(150.0F * var4)));
      GuiRenderUtil.rect(
         var7,
         var8,
         Math.max(1.0F, var5 * var9),
         var6,
         var6 * 0.5F,
         ColorUtil.rgba(var10 >>> 16 & 0xFF, var10 >>> 8 & 0xFF, var10 & 0xFF, Math.round(240.0F * var4))
      );
   }

   public static void item(String var0, float var1, float var2, float var3) {
      item(sIKKMsuvDT(var0), var1, var2, var3, cpvUlEyKyAsTTX.defaults());
   }

   public static void item(ItemStack var0, float var1, float var2, float var3, float var4) {
      item(var0, var1, var2, var3, cpvUlEyKyAsTTX.decorated(var4));
   }

   public static void bindParams(RenderPass var0) {
      ELBnmmy().bindParams(var0);
   }

   public static ItemStack sIKKMsuvDT(String var0) {
      if (var0 != null && !var0.isBlank()) {
         Identifier var1 = var0.indexOf(58) >= 0 ? Identifier.tryParse(var0.trim()) : Identifier.ofVanilla(var0.trim());
         if (var1 == null) {
            return ItemStack.EMPTY;
         }

         Item var2 = (Item)Registries.ITEM.getOptionalValue(var1).orElse(null);
         return var2 == null ? ItemStack.EMPTY : var2.getDefaultStack();
      } else {
         return ItemStack.EMPTY;
      }
   }

   public static void init() {
      PIgiUDrSX();
   }

   public static void PIgiUDrSX() {
      if (!reloadListenerRegistered) {
         Identifier var0 = Identifier.of("cataclysm", "render_item_cache");
         ResourceLoader.get(ResourceType.CLIENT_RESOURCES).registerReloader(var0, new SimpleResourceReloader<Void>() {
            public Void prepare(Store var1) {
               return null;
            }

            public void apply(Void var1, Store var2) {
               hZGBvzNjAA4.clearCaches();
            }
         });
         reloadListenerRegistered = true;
      }
   }

   public static void flush() {
      ELBnmmy().flush();
   }

   public static boolean isItemPipeline(RenderPipeline var0) {
      return ELBnmmy().isItemPipeline(var0);
   }
}
