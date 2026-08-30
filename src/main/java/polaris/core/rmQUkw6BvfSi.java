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
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@dtp3NYrM8Z
public final class rmQUkw6BvfSi extends Screen {
   public rmQUkw6BvfSi() {
      super(Text.literal("Polaris ClickGui"));
   }

   public static void startClosing() {
      B2cNyYWxuFhWtcmvL.startClosing();
   }

   public static void resetOverlayState() {
      B2cNyYWxuFhWtcmvL.resetOverlayState();
   }

   public boolean mouseReleased(Click var1) {
      return B2cNyYWxuFhWtcmvL.mouseReleased(var1);
   }

   public boolean shouldPause() {
      return false;
   }

   public void init() {
      B2cNyYWxuFhWtcmvL.init();
   }

   public boolean keyPressed(KeyInput var1) {
      return B2cNyYWxuFhWtcmvL.keyPressed(var1) ? true : super.keyPressed(var1);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return B2cNyYWxuFhWtcmvL.mouseClicked(var1, var2);
   }

   public static boolean shouldRenderOverlay() {
      return B2cNyYWxuFhWtcmvL.shouldRenderOverlay();
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
   }

   public void close() {
      B2cNyYWxuFhWtcmvL.startClosing();
   }

   public static void tickMovementKeys() {
      B2cNyYWxuFhWtcmvL.tickMovementKeys();
   }

   public boolean charTyped(CharInput var1) {
      return B2cNyYWxuFhWtcmvL.charTyped(var1) ? true : super.charTyped(var1);
   }

   public static void warmupText() {
      B2cNyYWxuFhWtcmvL.warmupText();
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      return B2cNyYWxuFhWtcmvL.mouseDragged(var1, var2, var4);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return B2cNyYWxuFhWtcmvL.mouseScrolled(var1, var3, var5, var7) ? true : super.mouseScrolled(var1, var3, var5, var7);
   }

   public static void renderPanels(DrawContext var0, int var1, int var2) {
      B2cNyYWxuFhWtcmvL.renderPanels(var0, var1, var2);
   }
}
