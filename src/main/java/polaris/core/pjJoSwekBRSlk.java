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


import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@VaQXV
@Ml5nP
@SRt3sbY
public final class pjJoSwekBRSlk extends Screen {
   public QWPhFct6TE layout;
   public final oDPBJrLzlTnpTJ renderer;
   public final bFutm7QPJaeThOWev state = new bFutm7QPJaeThOWev();
   public final Screen previous;

   public pjJoSwekBRSlk(Screen var1) {
      super(Text.literal("Polairis ClickGui New"));
      this.renderer = new oDPBJrLzlTnpTJ();
      this.previous = var1;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (this.state.isClosing()) {
         return true;
      }

      this.renderer.drag(Math.round(ax3Ne1EhvQ(var1.x())), Math.round(UplViGgeYAq9(var1.y())));
      return super.mouseDragged(var1, var2, var4);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.layout = this.state.resolveLayout(vT1TdrfZ3(), FmmFZN());
      WXd8WYDVZT8aKHy6OO.reportBackdrop(this.state.getTransitionProgress());
      this.renderer.layout(this.state, this.layout, Math.round(ax3Ne1EhvQ(var2)), Math.round(UplViGgeYAq9(var3)));
      this.renderer.render(var1);
      super.render(var1, var2, var3, var4);
      if (this.state.closeFinished()) {
         MinecraftClient.getInstance().setScreen(this.previous);
      }
   }

   public boolean mouseReleased(Click var1) {
      this.renderer.releasePointer();
      if (var1.button() == 0 && this.state.isDragging()) {
         this.state.stopDrag();
         return true;
      } else {
         return this.state.isClosing() || super.mouseReleased(var1);
      }
   }

   public static float ax3Ne1EhvQ(double var0) {
      return (float)GuiRenderUtil.guiToFixed(var0);
   }

   public static float UplViGgeYAq9(double var0) {
      return (float)GuiRenderUtil.guiToFixed(var0);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.state.isClosing()) {
         return true;
      }

      if (var1.button() == 0) {
         if (this.renderer.handleMouseButton(Math.round(ax3Ne1EhvQ(var1.x())), Math.round(UplViGgeYAq9(var1.y())), var1.button())) {
            return true;
         } else if (this.renderer.isCloseButton(ax3Ne1EhvQ(var1.x()), UplViGgeYAq9(var1.y()))) {
            this.closeAnimated();
            return true;
         } else {
            return super.mouseClicked(var1, var2);
         }
      } else {
         return this.renderer.handleMouseButton(Math.round(ax3Ne1EhvQ(var1.x())), Math.round(UplViGgeYAq9(var1.y())), var1.button())
            || super.mouseClicked(var1, var2);
      }
   }

   public boolean charTyped(CharInput var1) {
      if (this.state.isClosing()) {
         return true;
      } else if (this.renderer.isSearchOpen() && this.renderer.isSearchFocused()) {
         this.renderer.appendSearchCodePoint(var1.codepoint());
         return true;
      } else {
         return this.renderer.handleCharacter(var1.codepoint()) ? true : super.charTyped(var1);
      }
   }

   public static int FmmFZN() {
      return GuiRenderUtil.getFixedScaledHeight();
   }

   public void removed() {
      this.state.stopDrag();
      if (SEM94wVxyfftRmvERT.getInstance() != null && SEM94wVxyfftRmvERT.getInstance().getConfigManager() != null) {
         SEM94wVxyfftRmvERT.getInstance().getConfigManager().saveAll();
      }

      NWjyHf4OjQs.getInstance().save();
      super.removed();
   }

   public void openPage(VQqTBtrwqhLuwJ7nGK var1) {
      this.state.openPage(var1);
   }

   public static int vT1TdrfZ3() {
      return GuiRenderUtil.getFixedScaledWidth();
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.state.isClosing()) {
         return true;
      } else if (this.renderer.handleKey(var1.key())) {
         return true;
      } else if (var1.key() == 256) {
         this.closeAnimated();
         return true;
      } else if (var1.key() == 263 && this.state.canGoBack()) {
         this.state.goBack();
         return true;
      } else if (var1.key() == 262 && this.state.canGoForward()) {
         this.state.goForward();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public void init() {
      this.layout = this.state.resolveLayout(vT1TdrfZ3(), FmmFZN());
      WXd8WYDVZT8aKHy6OO.captureBackdropCenter();
      WXd8WYDVZT8aKHy6OO.onGuiOpening();
      this.state.open();
   }

   public void close() {
      this.closeAnimated();
   }

   public boolean shouldPause() {
      return false;
   }

   public void closeAnimated() {
      this.state.beginClose();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.state.isClosing()) {
         return true;
      }

      this.renderer.handleScroll(Math.round(ax3Ne1EhvQ(var1)), Math.round(UplViGgeYAq9(var3)), var7);
      return true;
   }
}
