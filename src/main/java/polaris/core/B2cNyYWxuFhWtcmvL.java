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
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;

@SRt3sbY
@esYAbDw
@dtp3NYrM8Z
@nGBvL
public final class B2cNyYWxuFhWtcmvL {
   public static final float PANEL_WIDTH = 130.0F;
   public static final float PANEL_HEIGHT = 280.0F;
   public static boolean textWarmed;
   public static float openCamX;
   public static final float MARGIN = 22.0F;
   public static float openCamY;
   public static final List<ETbXXtzcc9US1pA> PANELS = new ArrayList<>(
      List.of(
         new ETbXXtzcc9US1pA(Category.COMBAT),
         new ETbXXtzcc9US1pA(Category.MOVEMENT),
         new ETbXXtzcc9US1pA(Category.VISUAL),
         new ETbXXtzcc9US1pA(Category.PLAYER),
         new ETbXXtzcc9US1pA(Category.MISC),
         new ETbXXtzcc9US1pA(Category.COSMETIC)
      )
   );
   public static float designCenterX;
   public static float openEffectScale = 1.0F;
   public static boolean sprintStateCaptured;
   public static final lvvYgA3tXcAs SEARCH_BAR = new lvvYgA3tXcAs();
   public static boolean playerWasSprinting;
   public static float openYaw;
   public static double mouseX;
   public static boolean closing;
   public static boolean overlayActive;
   public static float openPitch;
   public static final List<srjcRnGZpE> PANEL_SLOT_POOL = new ArrayList<>(5);
   public static float designCenterY;
   public static double mouseY;
   public static final float GAP = 7.0F;
   public static boolean sprintKeyWasDown;
   public static final zxqxHGXdTV OPEN_ANIMATION = new zxqxHGXdTV();
   public static boolean pendingOpenAnimation;
   public static final float OPEN_OFFSET = 18.0F;
   public static final List<srjcRnGZpE> PANEL_SLOTS = new ArrayList<>(5);

   public B2cNyYWxuFhWtcmvL() {
   }

   public static boolean HHbbDszip8(KeyInput var0) {
      for (int var1 = PANELS.size() - 1; var1 >= 0; var1--) {
         if (PANELS.get(var1).keyPressed(var0)) {
            return true;
         }
      }

      return false;
   }

   public static double mouseY() {
      return mouseY;
   }

   public static boolean JJNCpKvHtuLa(Click var0, boolean var1) {
      for (int var2 = PANELS.size() - 1; var2 >= 0; var2--) {
         if (PANELS.get(var2).mouseClickedPopup(var0, var1)) {
            return true;
         }
      }

      for (int var3 = PANELS.size() - 1; var3 >= 0; var3--) {
         if (PANELS.get(var3).mouseClickedControls(var0, var1)) {
            return true;
         }
      }

      return false;
   }

   public static void pC6YSj() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.mouse != null && var0.getWindow() != null) {
         float var1 = b6dqLc0();
         mouseX = var0.mouse.getScaledX(var0.getWindow()) / var1;
         mouseY = var0.mouse.getScaledY(var0.getWindow()) / var1;
      }
   }

   public static boolean mouseScrolled(double var0, double var2, double var4, double var6) {
      if (closing) {
         return true;
      }

      var0 /= b6dqLc0();
      var2 /= b6dqLc0();
      mouseX = var0;
      mouseY = var2;
      return WKE6ziY(var0, var2, var6);
   }

   public static void resetOverlayState() {
      LAMZre();
      closing = false;
      overlayActive = false;
      pendingOpenAnimation = false;
      OPEN_ANIMATION.set(0.0);
   }

   public static void NX8iRYnSttMH(MinecraftClient var0) {
      QswV5h5(var0);
      SakLE3(var0, false);
   }

   public static boolean mouseReleased(Click var0) {
      var0 = WupAU2(var0);
      mouseX = var0.x();
      mouseY = var0.y();
      return srMLIajKtLk(var0) ? true : true;
   }

   public static void renderPanels(DrawContext var0, int var1, int var2) {
      pC6YSj();
      float var3 = b6dqLc0();
      int var4 = Math.max(1, Math.round(var1 / var3));
      int var5 = Math.max(1, Math.round(var2 / var3));
      designCenterX = var4 * 0.5F;
      designCenterY = var5 * 0.5F;
      if (pendingOpenAnimation) {
         pendingOpenAnimation = false;
         OPEN_ANIMATION.set(0.0);
         OPEN_ANIMATION.run(1.0, 0.28, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
      }

      OPEN_ANIMATION.update();
      float var6 = BbHCKk(OPEN_ANIMATION.get(), 0.0F, 1.0F);
      if (closing && !OPEN_ANIMATION.isAlive() && var6 <= 0.01F) {
         closing = false;
         overlayActive = false;
      } else if (!(var6 <= 0.01F) || closing) {
         float var7 = WXd8WYDVZT8aKHy6OO.openScale(var6);
         float var8 = WXd8WYDVZT8aKHy6OO.openScaleEnabled() ? var7 : 1.08F - 0.08F * var6;
         openEffectScale = var8;
         openCamX = WXd8WYDVZT8aKHy6OO.cameraOffsetX(openYaw);
         openCamY = WXd8WYDVZT8aKHy6OO.cameraOffsetY(openPitch);
         float var9 = 130.0F;
         float var10 = var8;
         float var11 = var9 * var10;
         float var12 = 280.0F * var10;
         float var13 = var11 * PANELS.size() + 7.0F * (PANELS.size() - 1);
         float var14 = (var4 - var13) / 2.0F + openCamX;
         float var15 = (var5 - var12) / 2.0F;
         float var16 = Math.max(22.0F, var15) - (1.0F - var6) * 18.0F + openCamY;
         List var17 = p4BQUd(var5, var14, var16, var9, var11, var10, var6);
         GuiRenderUtil.beginFrame(var0);
         if (WXd8WYDVZT8aKHy6OO.openDarknessEnabled()) {
            WXd8WYDVZT8aKHy6OO.renderDarkness(var6, var4, var5);
            u8gcefw(var4, var5, var6);
         }

         var0.createNewRootLayer();

         for (srjcRnGZpE var19 : (List<srjcRnGZpE>) (Object) var17) {
            var19.panel().renderShell(var0, var19.x, var19.y, var19.width(), var19.height(), var19.scale(), var19.alpha());
            var0.createNewRootLayer();
            var19.panel().renderContent(var0, var19.x, var19.y, var19.width(), var19.height(), var19.scale(), var19.alpha());
            var0.createNewRootLayer();
         }

         for (srjcRnGZpE var21 : (List<srjcRnGZpE>) (Object) var17) {
            var21.panel().renderOverlays(var0);
            var0.createNewRootLayer();
         }

         SEARCH_BAR.render(var0, var4, var6, openCamX, openCamY);
         GuiRenderUtil.flush();
      }
   }

   public static void u8gcefw(int var0, int var1, float var2) {
      float var3 = 5.0F;
      float var4 = 92.0F;
      float var5 = 122.0F;
      float var6 = var2 * var2 * (3.0F - 2.0F * var2);
      GuiRenderUtil.rect(
         -var3,
         -var3,
         var0 + var3 * 2.0F,
         var4 + var3,
         0.0F,
         iwYfVt(0, 0, 0, 112, var6),
         iwYfVt(0, 0, 0, 112, var6),
         iwYfVt(0, 0, 0, 0, var6),
         iwYfVt(0, 0, 0, 0, var6)
      );
      GuiRenderUtil.rect(
         -var3,
         -var3,
         var5 + var3,
         var1 + var3 * 2.0F,
         0.0F,
         iwYfVt(0, 0, 0, 96, var6),
         iwYfVt(0, 0, 0, 0, var6),
         iwYfVt(0, 0, 0, 0, var6),
         iwYfVt(0, 0, 0, 96, var6)
      );
   }

   public static boolean mouseClicked(Click var0, boolean var1) {
      var0 = WupAU2(var0);
      mouseX = var0.x();
      mouseY = var0.y();
      if (!closing && SEARCH_BAR.mouseClicked(var0, var1, B2cNyYWxuFhWtcmvL::GjeDflq5s1C)) {
         return true;
      } else {
         return !closing && JJNCpKvHtuLa(var0, var1) ? true : true;
      }
   }

   public static int iwYfVt(int var0, int var1, int var2, int var3, float var4) {
      return ColorUtil.rgba(var0, var1, var2, Math.round(var3 * var4));
   }

   public static boolean keyPressed(KeyInput var0) {
      if (SEARCH_BAR.keyPressed(var0, B2cNyYWxuFhWtcmvL::GjeDflq5s1C)) {
         return true;
      }

      if (var0.key() != 256 && var0.key() != 344) {
         return !closing && HHbbDszip8(var0);
      }

      startClosing();
      return true;
   }

   public static boolean AGFiJs7h(CharInput var0) {
      for (int var1 = PANELS.size() - 1; var1 >= 0; var1--) {
         if (PANELS.get(var1).charTyped(var0)) {
            return true;
         }
      }

      return false;
   }

   public static void startClosing() {
      if (!closing) {
         closing = true;
         overlayActive = true;
         OPEN_ANIMATION.run(0.0, 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
         WXd8WYDVZT8aKHy6OO.onGuiClosing();
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0.currentScreen instanceof rmQUkw6BvfSi) {
            var0.setScreen(null);
         }

         LAMZre();
      }
   }

   public static srjcRnGZpE AaVyVu(int var0) {
      while (PANEL_SLOT_POOL.size() <= var0) {
         PANEL_SLOT_POOL.add(new srjcRnGZpE());
      }

      return PANEL_SLOT_POOL.get(var0);
   }

   public static void x1xywRO() {
      if (!sprintStateCaptured) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         sprintStateCaptured = true;
         sprintKeyWasDown = var0.options != null && var0.options.sprintKey.isPressed();
         playerWasSprinting = var0.player != null && var0.player.isSprinting();
      }
   }

   public static void warmupText() {
      if (!textWarmed) {
         textWarmed = true;

         for (ETbXXtzcc9US1pA var1 : PANELS) {
            var1.warmupText();
         }
      }
   }

   public static List<srjcRnGZpE> p4BQUd(int var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      List var7 = PANEL_SLOTS;
      var7.clear();
      int var8 = 0;

      for (int var9 = 0; var9 < PANELS.size(); var9++) {
         ETbXXtzcc9US1pA var10 = PANELS.get(var9);
         var10.updateAnimations();
         float var11 = var1 + var9 * (var4 + 7.0F);
         var10.snapX(var11);
         float var12 = var11;
         var7.add(AaVyVu(var8++).set(var10, var12, var2, var3, 280.0F, var5, var6));
      }

      return var7;
   }

   public static boolean mouseDragged(Click var0, double var1, double var3) {
      var0 = WupAU2(var0);
      var1 /= b6dqLc0();
      var3 /= b6dqLc0();
      mouseX = var0.x();
      mouseY = var0.y();
      return FyUawHh(var0, var1, var3) ? true : true;
   }

   public static boolean shouldRenderOverlay() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.currentScreen != null && !(var0.currentScreen instanceof rmQUkw6BvfSi)) {
         resetOverlayState();
         return false;
      } else {
         return overlayActive || var0.currentScreen instanceof rmQUkw6BvfSi;
      }
   }

   public static void tickMovementKeys() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (!(var0.currentScreen instanceof rmQUkw6BvfSi)) {
         LAMZre();
      } else if (var0.player != null && var0.getWindow() != null) {
         long var1 = var0.getWindow().getHandle();
         if (SEARCH_BAR.isFocused()) {
            NX8iRYnSttMH(var0);
         } else {
            boolean var3 = pJcCKUPIY(var0.options.forwardKey, var1);
            boolean var4 = pJcCKUPIY(var0.options.leftKey, var1);
            boolean var5 = pJcCKUPIY(var0.options.backKey, var1);
            boolean var6 = pJcCKUPIY(var0.options.rightKey, var1);
            pJcCKUPIY(var0.options.jumpKey, var1);
            pJcCKUPIY(var0.options.sneakKey, var1);
            SakLE3(var0, var3 || var4 || var5 || var6);
         }
      }
   }

   public static boolean srMLIajKtLk(Click var0) {
      for (int var1 = PANELS.size() - 1; var1 >= 0; var1--) {
         if (PANELS.get(var1).mouseReleased(var0)) {
            return true;
         }
      }

      return false;
   }

   public static void SakLE3(MinecraftClient var0, boolean var1) {
      if (var0.options != null) {
         var0.options.sprintKey.setPressed(var1);
      }

      if (var0.player != null) {
         var0.player.setSprinting(var1);
      }
   }

   public static float b6dqLc0() {
      return kGFfU7tSDUVk.guiIndependentScale();
   }

   public static void init() {
      closing = false;
      overlayActive = true;
      pendingOpenAnimation = true;
      OPEN_ANIMATION.set(0.0);
      float[] var0 = WXd8WYDVZT8aKHy6OO.captureLook();
      openYaw = var0[0];
      openPitch = var0[1];
      WXd8WYDVZT8aKHy6OO.onGuiOpening();
      x1xywRO();
      NX8iRYnSttMH(MinecraftClient.getInstance());
   }

   public static Click WupAU2(Click var0) {
      float var1 = b6dqLc0();
      if (Math.abs(var1 - 1.0F) <= 1.0E-4F) {
         return var0;
      }

      MouseInput var2 = new MouseInput(var0.button(), var0.modifiers());
      return new Click(var0.x() / var1, var0.y() / var1, var2);
   }

   public static boolean pJcCKUPIY(KeyBinding var0, long var1) {
      Key var3 = InputUtil.fromTranslationKey(var0.getBoundKeyTranslationKey());
      if (var3.getCategory() != Type.KEYSYM) {
         return false;
      }

      boolean var4 = GLFW.glfwGetKey(var1, var3.getCode()) == 1;
      KeyBinding.setKeyPressed(var3, var4);
      return var4;
   }

   public static float BbHCKk(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static void QswV5h5(MinecraftClient var0) {
      AElln4Z(var0.options.forwardKey);
      AElln4Z(var0.options.leftKey);
      AElln4Z(var0.options.backKey);
      AElln4Z(var0.options.rightKey);
      AElln4Z(var0.options.jumpKey);
      AElln4Z(var0.options.sneakKey);
      AElln4Z(var0.options.sprintKey);
   }

   public static boolean WKE6ziY(double var0, double var2, double var4) {
      for (int var6 = PANELS.size() - 1; var6 >= 0; var6--) {
         if (PANELS.get(var6).mouseScrolled(var0, var2, var4)) {
            return true;
         }
      }

      return true;
   }

   public static void AElln4Z(KeyBinding var0) {
      Key var1 = InputUtil.fromTranslationKey(var0.getBoundKeyTranslationKey());
      if (var1.getCategory() == Type.KEYSYM) {
         KeyBinding.setKeyPressed(var1, false);
      }
   }

   public static void GjeDflq5s1C(qEhHjfNubvJwVzWHek var0) {
      if (var0 != null) {
         Module var1 = var0.module();

         for (ETbXXtzcc9US1pA var3 : PANELS) {
            if (var3.category() == var1.getCategory()) {
               var3.reveal(var1);
               return;
            }
         }
      }
   }

   public static double mouseX() {
      return mouseX;
   }

   public static boolean FyUawHh(Click var0, double var1, double var3) {
      for (int var5 = PANELS.size() - 1; var5 >= 0; var5--) {
         if (PANELS.get(var5).mouseDragged(var0, var1, var3)) {
            return true;
         }
      }

      return false;
   }

   public static boolean charTyped(CharInput var0) {
      return SEARCH_BAR.charTyped(var0) ? true : !closing && AGFiJs7h(var0);
   }

   public static void LAMZre() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (sprintStateCaptured) {
         if (var0.options != null) {
            var0.options.sprintKey.setPressed(false);
         }

         if (var0.player != null) {
            var0.player.setSprinting(false);
         }

         sprintStateCaptured = false;
      }
   }
}
