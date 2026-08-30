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


import polaris.core.Bx5oUDqG2rGzyxUO1A;
import polaris.core.FIjANUPmEI58Tm57;
import polaris.core.gsYavNXgwNHYvVnD;
import polaris.module.misc.auction.AutoAuctionBot;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HopperScreen;
import net.minecraft.client.gui.Selectable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.mixin.accessor.ScreenInvoker;

@Mixin(HandledScreen.class)
public abstract class AuctionContainerMixin {
   @Shadow
   protected int x;
   @Shadow
   protected int y;
   @Shadow
   protected int backgroundWidth;
   @Shadow
   protected int backgroundHeight;
   @Unique
   private ButtonWidget polaris$foldBtn;
   @Unique
   private ButtonWidget polaris$takeBtn;
   @Unique
   private ButtonWidget polaris$dropBtn;
   @Unique
   private ButtonWidget polaris$autoBuyBtn;
   @Unique
   private ButtonWidget polaris$parseBtn;
   @Unique
   private Bx5oUDqG2rGzyxUO1A polaris$parseSlider;
   @Unique
   private ButtonWidget polaris$autoSellBtn;
   @Unique
   private gsYavNXgwNHYvVnD polaris$markupSlider;
   @Unique
   private int polaris$chestSize;

   @Inject(method = "init()V", at = @At("TAIL"))
   private void polaris$initAuctionButtons(CallbackInfo ci) {
      Object self = this;
      if (self instanceof GenericContainerScreen || self instanceof HopperScreen) {
         HandledScreen<?> screen = (HandledScreen<?>)self;
         ScreenHandler menu = screen.getScreenHandler();
         Screen host = (Screen)self;
         this.polaris$chestSize = this.polaris$chestSize(menu);
         boolean auction = AutoAuctionBot.isAuctionGuiTitle(host.getTitle().getString());
         int sideX = this.x + this.backgroundWidth + 4;
         int sideY = this.y;
         if (!auction) {
            this.polaris$foldBtn = this.polaris$add(
               host,
               ButtonWidget.builder(Text.literal("Сложить"), b -> this.polaris$fold(menu)).dimensions(sideX, sideY, 100, 20).build()
            );
            this.polaris$takeBtn = this.polaris$add(
               host,
               ButtonWidget.builder(Text.literal("Забрать"), b -> this.polaris$take(menu))
                  .dimensions(sideX, sideY + 24, 100, 20)
                  .build()
            );
            this.polaris$dropBtn = this.polaris$add(
               host,
               ButtonWidget.builder(Text.literal("Выкинуть"), b -> this.polaris$drop(menu))
                  .dimensions(sideX, sideY + 48, 100, 20)
                  .build()
            );
         }

         AutoAuctionBot autoBuy = AutoAuctionBot.getInstance();
         if (auction && autoBuy != null) {
            if (autoBuy.isEnabled()) {
               this.polaris$autoBuyBtn = this.polaris$add(host, ButtonWidget.builder(AutoAuctionBot.statusLabel(autoBuy.isBuying()), b -> {
                  autoBuy.setBuying(!autoBuy.isBuying());
                  b.setMessage(AutoAuctionBot.statusLabel(autoBuy.isBuying()));
               }).dimensions(host.width / 2 - 50, this.y + this.backgroundHeight + 4, 100, 20).build());
            }

            this.polaris$parseBtn = this.polaris$add(host, ButtonWidget.builder(AutoAuctionBot.parseStatusLabel(autoBuy.isParsing()), b -> {
               autoBuy.toggleParse();
               b.setMessage(AutoAuctionBot.parseStatusLabel(autoBuy.isParsing()));
               if (this.polaris$parseSlider != null) {
                  this.polaris$parseSlider.syncFromSetting();
               }
            }).dimensions(sideX, sideY, 110, 20).build());
            this.polaris$parseSlider = this.polaris$add(host, new Bx5oUDqG2rGzyxUO1A(autoBuy, sideX, sideY + 24, 110, 20));
            this.polaris$autoSellBtn = this.polaris$add(host, ButtonWidget.builder(AutoAuctionBot.autoSellStatusLabel(autoBuy.isAutoSellEnabled()), b -> {
               autoBuy.toggleAutoSell();
               b.setMessage(AutoAuctionBot.autoSellStatusLabel(autoBuy.isAutoSellEnabled()));
               if (this.polaris$markupSlider != null) {
                  this.polaris$markupSlider.syncFromSetting();
               }
            }).dimensions(sideX, sideY + 48, 110, 20).build());
            this.polaris$markupSlider = this.polaris$add(host, new gsYavNXgwNHYvVnD(autoBuy, sideX, sideY + 72, 110, 20));
         }
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
   private void polaris$renderAuctionOverlay(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
      Object self = this;
      if (self instanceof GenericContainerScreen || self instanceof HopperScreen) {
         HandledScreen<?> screen = (HandledScreen<?>)self;
         ScreenHandler menu = screen.getScreenHandler();
         if (this.polaris$foldBtn != null) {
            this.polaris$foldBtn.active = this.polaris$anyFilled(menu, this.polaris$chestSize, menu.slots.size());
         }

         if (this.polaris$takeBtn != null && this.polaris$dropBtn != null) {
            boolean chestHas = this.polaris$anyFilled(menu, 0, this.polaris$chestSize);
            this.polaris$takeBtn.active = chestHas;
            this.polaris$dropBtn.active = chestHas;
         }

         AutoAuctionBot autoBuy = AutoAuctionBot.getInstance();
         if (this.polaris$autoBuyBtn != null && autoBuy != null) {
            this.polaris$autoBuyBtn.visible = autoBuy.isEnabled();
            this.polaris$autoBuyBtn.active = autoBuy.isEnabled();
            this.polaris$autoBuyBtn.setMessage(AutoAuctionBot.statusLabel(autoBuy.isBuying()));
         }

         if (this.polaris$parseBtn != null && autoBuy != null) {
            this.polaris$parseBtn.setMessage(AutoAuctionBot.parseStatusLabel(autoBuy.isParsing()));
         }

         if (this.polaris$parseSlider != null) {
            this.polaris$parseSlider.syncFromSetting();
         }

         if (this.polaris$autoSellBtn != null && autoBuy != null) {
            this.polaris$autoSellBtn.setMessage(AutoAuctionBot.autoSellStatusLabel(autoBuy.isAutoSellEnabled()));
         }

         if (this.polaris$markupSlider != null) {
            this.polaris$markupSlider.syncFromSetting();
         }

         if (autoBuy != null && autoBuy.isEnabled() && AutoAuctionBot.isHistoryTitle(screen.getTitle().getString())) {
            autoBuy.renderHistory(graphics, this.x, this.y, this.backgroundHeight, mouseX, mouseY);
         }

         if (FIjANUPmEI58Tm57.active()) {
            FIjANUPmEI58Tm57.renderOverlay(graphics);
         }
      }
   }

   @Unique
   private <T extends Element & Drawable & Selectable> T polaris$add(Screen screen, T widget) {
      return ((ScreenInvoker)screen).polaris$addRenderableWidget(widget);
   }

   @Unique
   private int polaris$chestSize(ScreenHandler menu) {
      if (menu instanceof GenericContainerScreenHandler chest) {
         return chest.getRows() * 9;
      } else {
         return menu instanceof HopperScreenHandler ? 5 : Math.max(0, menu.slots.size() - 36);
      }
   }

   @Unique
   private boolean polaris$anyFilled(ScreenHandler menu, int from, int to) {
      int end = Math.min(to, menu.slots.size());

      for (int i = Math.max(0, from); i < end; i++) {
         if (this.polaris$hasStack((Slot)menu.slots.get(i))) {
            return true;
         }
      }

      return false;
   }

   @Unique
   private boolean polaris$hasStack(Slot slot) {
      return slot.hasStack() && !slot.getStack().isEmpty();
   }

   @Unique
   private void polaris$fold(ScreenHandler menu) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.interactionManager != null && mc.player != null) {
         for (int i = this.polaris$chestSize; i < menu.slots.size(); i++) {
            Slot slot = (Slot)menu.slots.get(i);
            if (this.polaris$hasStack(slot)) {
               mc.interactionManager.clickSlot(menu.syncId, slot.id, 0, SlotActionType.PICKUP, mc.player);
            }
         }
      }
   }

   @Unique
   private void polaris$take(ScreenHandler menu) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.interactionManager != null && mc.player != null) {
         for (int i = 0; i < this.polaris$chestSize; i++) {
            Slot slot = (Slot)menu.slots.get(i);
            if (this.polaris$hasStack(slot)) {
               mc.interactionManager.clickSlot(menu.syncId, slot.id, 0, SlotActionType.PICKUP, mc.player);
            }
         }
      }
   }

   @Unique
   private void polaris$drop(ScreenHandler menu) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.interactionManager != null && mc.player != null) {
         for (int i = 0; i < this.polaris$chestSize; i++) {
            Slot slot = (Slot)menu.slots.get(i);
            if (this.polaris$hasStack(slot)) {
               mc.interactionManager.clickSlot(menu.syncId, slot.id, 1, SlotActionType.THROW, mc.player);
            }
         }
      }
   }
}
