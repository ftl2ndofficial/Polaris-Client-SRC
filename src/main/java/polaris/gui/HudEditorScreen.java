package polaris.gui;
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


import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;

@nGBvL
@esYAbDw
@dtp3NYrM8Z
public class HudEditorScreen extends Screen implements MinecraftInstance {
   public static final float PANEL_WIDTH = 80.0F;
   public float openPitch;
   public float lastDelta;
   public long animStartMs;
   public float openCamX;
   public static final float SEARCH_BAR_WIDTH = 110.0F;
   public final List<y5jjnpeFHlR> panels = new ArrayList<>();
   public float searchAnim;
   public boolean wasClosing;
   public static final float PANEL_SPACING = 5.0F;
   public final StringBuilder searchBuffer;
   public boolean closing;
   public static final long ANIM_DURATION_MS = 280L;
   public boolean searchFocused;
   public float autoScale;
   public float contentScale;
   public static final float SEARCH_BAR_HEIGHT = 16.0F;
   public static final HudEditorScreen INSTANCE = new HudEditorScreen();
   public float openYaw;
   public int lastMouseX;
   public float openCamY;
   public int lastMouseY;
   public static final float PANEL_HEIGHT = 200.0F;

   public HudEditorScreen() {
      super(Text.literal("DropDown"));
      this.animStartMs = 0L;
      this.wasClosing = false;
      this.searchBuffer = new StringBuilder();
      this.searchFocused = true;
      this.searchAnim = 0.0F;
      this.autoScale = 1.0F;
      this.contentScale = 1.0F;
   }

   public void ETcQsMQu() {
      List var1 = this.DQbV9r();
      int var2 = GuiRenderUtil.getFixedScaledWidth();
      int var3 = GuiRenderUtil.getFixedScaledHeight();
      float var4 = var1.size() * 80.0F + Math.max(0, var1.size() - 1) * 5.0F;
      float var5 = var2 * 0.95F / Math.max(var4, 1.0F);
      float var6 = var3 * 0.92F / Math.max(200.0F, 1.0F);
      this.autoScale = Math.min(1.0F, Math.min(var5, var6));
      this.autoScale = Math.max(0.5F, this.autoScale);
      float var7 = (var2 - var4) / 2.0F;
      float var8 = (var3 - 200.0F) / 2.0F;
      if (this.panels.size() == var1.size()) {
         for (int var9 = 0; var9 < var1.size(); var9++) {
            y5jjnpeFHlR var10 = this.panels.get(var9);
            if (var10.getCategory() != var1.get(var9)) {
               this.pKgIQJxkC5q(var1, var7, var8);
               return;
            }

            float var11 = var7 + var9 * 85.0F;
            var10.updateLayout(var11, var8);
         }
      } else {
         this.pKgIQJxkC5q(var1, var7, var8);
      }
   }

   public double aGYOzAqN(double var1) {
      int var3 = GuiRenderUtil.getFixedScaledWidth();
      return WXd8WYDVZT8aKHy6OO.unprojectX(var1, this.openCamX, var3 / 2.0F, this.contentScale);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      double var9 = this.aGYOzAqN(var1);
      double var11 = this.HEEu4cuYEwzf(var3);

      for (y5jjnpeFHlR var14 : this.panels) {
         if (var14.mouseScrolled(var9, var11, var7)) {
            return true;
         }
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   public void close() {
      if (!this.closing) {
         this.closing = true;
         this.animStartMs = System.currentTimeMillis();
         WXd8WYDVZT8aKHy6OO.onGuiClosing();
         vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SLIDER, 0.7F, 0.7F);

         for (y5jjnpeFHlR var2 : this.panels) {
            var2.persistState();
         }
      }
   }

   public boolean lRtvNkkF(double var1, double var3) {
      int var5 = GuiRenderUtil.getFixedScaledWidth();
      int var6 = GuiRenderUtil.getFixedScaledHeight();
      float var7 = (var5 - 110.0F) / 2.0F;
      float var8 = var6 - 16.0F - 20.0F;
      return var1 >= var7 && var1 <= var7 + 110.0F && var3 >= var8 && var3 <= var8 + 16.0F;
   }

   public void openGui() {
      this.closing = false;
      this.wasClosing = false;
      this.animStartMs = System.currentTimeMillis();
      float[] var1 = WXd8WYDVZT8aKHy6OO.captureLook();
      this.openYaw = var1[0];
      this.openPitch = var1[1];
      WXd8WYDVZT8aKHy6OO.onGuiOpening();

      for (y5jjnpeFHlR var3 : this.panels) {
         var3.resetForOpen();
      }

      this.searchBuffer.setLength(0);
      this.searchFocused = false;
      this.searchAnim = 0.0F;
      if (mc != null) {
         mc.setScreen(this);
      }

      vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SLIDER, 1.0F, 1.0F);
   }

   public void qGTzhwK() {
      float var1 = 0.92F + (float)Math.random() * 0.16F;
      vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SEARCH_TYPING, 0.6F, var1);
   }

   public boolean mouseReleased(Click var1) {
      double var2 = this.aGYOzAqN(var1.x());
      double var4 = this.HEEu4cuYEwzf(var1.y());

      for (y5jjnpeFHlR var7 : this.panels) {
         var7.mouseReleased(var2, var4, var1.button());
      }

      return super.mouseReleased(var1);
   }

   public String getCategoryLabel(Category var1) {
      return var1.getDisplayName();
   }

   public boolean charTyped(CharInput var1) {
      for (y5jjnpeFHlR var3 : this.panels) {
         if (var3.charTyped((char)var1.codepoint())) {
            return true;
         }
      }

      if (this.searchFocused) {
         char var4 = (char)var1.codepoint();
         if (var4 >= ' ' && var4 < 127 || var4 >= 1024 && var4 <= 1279) {
            if (this.searchBuffer.length() < 32) {
               this.searchBuffer.append(var4);
               this.qGTzhwK();
            }

            return true;
         }
      }

      return super.charTyped(var1);
   }

   public boolean shouldPause() {
      return false;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.closing) {
         return false;
      }

      if (var1.button() == 0) {
         if (this.ky3kEJhFP0tb(var1.x(), var1.y())) {
            this.searchBuffer.setLength(0);
            this.searchFocused = true;
            return true;
         }

         if (this.lRtvNkkF(var1.x(), var1.y())) {
            this.searchFocused = true;
            return true;
         }

         this.searchFocused = false;
      }

      double var3 = this.aGYOzAqN(var1.x());
      double var5 = this.HEEu4cuYEwzf(var1.y());

      for (y5jjnpeFHlR var8 : this.panels) {
         if (var8.mouseClicked(var3, var5, var1.button())) {
            return true;
         }
      }

      return super.mouseClicked(var1, var2);
   }

   public String getCategoryIcon(Category var1) {
      return var1.icon();
   }

   public List<Module> getModulesForCategory(Category var1) {
      uwxDcxudgh var2 = SEM94wVxyfftRmvERT.getModules();
      if (var2 == null) {
         return List.of();
      }

      ArrayList var3 = new ArrayList();

      for (Module var5 : var2.getByCategory(var1)) {
         if (!var5.isHidden()) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public double HEEu4cuYEwzf(double var1) {
      int var3 = GuiRenderUtil.getFixedScaledHeight();
      return WXd8WYDVZT8aKHy6OO.unprojectY(var1, this.openCamY, var3 / 2.0F, this.contentScale);
   }

   public void pKgIQJxkC5q(List<Category> var1, float var2, float var3) {
      this.panels.clear();

      for (int var4 = 0; var4 < var1.size(); var4++) {
         float var5 = var2 + var4 * 85.0F;
         y5jjnpeFHlR var6 = new y5jjnpeFHlR(this, (Category)var1.get(var4), var4, var5, var3, 80.0F, 200.0F);
         this.panels.add(var6);
      }
   }

   public boolean ky3kEJhFP0tb(double var1, double var3) {
      if (this.searchBuffer.isEmpty()) {
         return false;
      }

      int var5 = GuiRenderUtil.getFixedScaledWidth();
      int var6 = GuiRenderUtil.getFixedScaledHeight();
      float var7 = (var5 - 110.0F) / 2.0F;
      float var8 = var6 - 16.0F - 20.0F;
      float var9 = 10.0F;
      float var10 = var7 + 110.0F - var9 - 4.0F;
      float var11 = var8 + (16.0F - var9) / 2.0F;
      return var1 >= var10 && var1 <= var10 + var9 && var3 >= var11 && var3 <= var11 + var9;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.lastMouseX = var2;
      this.lastMouseY = var3;
      this.lastDelta = var4;
      long var5 = System.currentTimeMillis();
      if (this.closing != this.wasClosing) {
         this.animStartMs = var5;
         this.wasClosing = this.closing;
      }

      long var7 = var5 - this.animStartMs;
      float var9 = MathHelper.clamp((float)var7 / 280.0F, 0.0F, 1.0F);
      float var10 = 1.0F - (1.0F - var9) * (1.0F - var9);
      float var11;
      if (this.closing) {
         var11 = 1.0F - var10;
         if (var9 >= 1.0F) {
            this.closing = false;
            if (mc.currentScreen == this) {
               mc.setScreen(null);
            }

            return;
         }
      } else {
         var11 = var10;
      }

      int var12 = GuiRenderUtil.getFixedScaledWidth();
      int var13 = GuiRenderUtil.getFixedScaledHeight();
      float var14 = WXd8WYDVZT8aKHy6OO.openScale(var11);
      this.contentScale = this.autoScale * var14;
      this.openCamX = WXd8WYDVZT8aKHy6OO.cameraOffsetX(this.openYaw);
      this.openCamY = WXd8WYDVZT8aKHy6OO.cameraOffsetY(this.openPitch);
      GuiRenderUtil.beginFrame(var1);
      this.OFU2UhnMxLd(var1, var12, var13, var11);
      GuiRenderUtil.flush();
      float var15 = var12 / 2.0F;
      float var16 = var13 / 2.0F;
      var1.getMatrices().pushMatrix();
      var1.getMatrices().translate(this.openCamX, this.openCamY);
      var1.getMatrices().translate(var15, var16);
      var1.getMatrices().scale(this.contentScale, this.contentScale);
      var1.getMatrices().translate(-var15, -var16);
      GuiRenderUtil.beginFrame(var1);
      float var17 = (float)WXd8WYDVZT8aKHy6OO.unprojectX(var2, this.openCamX, var15, this.contentScale);
      float var18 = (float)WXd8WYDVZT8aKHy6OO.unprojectY(var3, this.openCamY, var16, this.contentScale);
      String var19 = this.searchBuffer.toString();

      for (y5jjnpeFHlR var21 : this.panels) {
         var21.setSearchQuery(var19);
         var21.render(var1, (int)var17, (int)var18, this.lastDelta, var11);
      }

      GuiRenderUtil.flush();
      var1.getMatrices().popMatrix();
      GuiRenderUtil.beginFrame(var1);
      this.neFzoIBaliXB(var1, var2, var3, var11);
      GuiRenderUtil.flush();
   }

   public boolean keyPressed(KeyInput var1) {
      boolean var2 = false;

      for (y5jjnpeFHlR var4 : this.panels) {
         if (var4.isBinding()) {
            var2 = true;
            break;
         }
      }

      if (var2) {
         for (y5jjnpeFHlR var8 : this.panels) {
            if (var8.keyPressed(var1.key(), var1.scancode(), var1.modifiers())) {
               return true;
            }
         }

         return true;
      } else if (var1.key() == 256) {
         if (this.searchFocused && !this.searchBuffer.isEmpty()) {
            this.searchBuffer.setLength(0);
            return true;
         }

         if (this.closing) {
            if (mc != null) {
               mc.setScreen(null);
            }

            return true;
         } else {
            this.close();
            return true;
         }
      } else if (this.searchFocused && var1.key() == 259) {
         if (this.searchBuffer.length() > 0) {
            this.searchBuffer.deleteCharAt(this.searchBuffer.length() - 1);
            this.qGTzhwK();
         }

         return true;
      } else {
         for (y5jjnpeFHlR var7 : this.panels) {
            if (var7.keyPressed(var1.key(), var1.scancode(), var1.modifiers())) {
               return true;
            }
         }

         return super.keyPressed(var1);
      }
   }

   public void OFU2UhnMxLd(DrawContext var1, int var2, int var3, float var4) {
      if (WXd8WYDVZT8aKHy6OO.openDarknessEnabled()) {
         WXd8WYDVZT8aKHy6OO.renderDarkness(var4, var2, var3);
         GuiRenderUtil.blur(0.0F, 0.0F, var2, var3, 0.0F, 18.0F, 1.0F, new Color(255, 255, 255, Math.round(35.0F * var4)).getRGB());
      } else {
         float var5 = 0.35F * var4;
         if (var5 > 0.01F) {
            GuiRenderUtil.blur(0.0F, 0.0F, var2, var3, 0.0F, 12.0F, 1.0F, new Color(255, 255, 255, Math.round(22.0F * var5)).getRGB());
         }
      }
   }

   public boolean isClosing() {
      return this.closing;
   }

   public void init() {
      super.init();
      this.ETcQsMQu();
   }

   /* duplicate close removed */public void close_dup() {
      if (!this.closing) {
         this.close();
      }
   }

   public void neFzoIBaliXB(DrawContext var1, float var2, float var3, float var4) {
      this.searchAnim = MathHelper.lerp(0.18F, this.searchAnim, var4);
      int var5 = GuiRenderUtil.getFixedScaledWidth();
      int var6 = GuiRenderUtil.getFixedScaledHeight();
      float var7 = (var5 - 110.0F) / 2.0F;
      float var8 = var6 - 16.0F - 20.0F;
      float var9 = (1.0F - this.searchAnim) * 12.0F;
      float var10 = var7;
      float var11 = var8 + var9;
      int var12 = (int)(220.0F * this.searchAnim);
      GuiRenderUtil.blur(var10, var11, 110.0F, 16.0F, 5.0F, 22.0F, 1.2F, new Color(15, 15, 18, var12).getRGB());
      GuiRenderUtil.outline(var10, var11, 110.0F, 16.0F, 5.0F, 0.5F, new Color(60, 70, 90, (int)(180.0F * this.searchAnim)).getRGB());
      float var13 = 7.0F;
      float var14 = var10 + 6.0F;
      float var15 = var11 + (16.0F - var13) / 2.0F;
      GuiRenderUtil.text(FontFamily.GUI_ICONS, "Q", var14, var15, var13, new Color(170, 170, 180, (int)(255.0F * this.searchAnim)).getRGB());
      String var16 = this.searchBuffer.toString();
      boolean var17 = var16.isEmpty();
      if (var17) {
         var16 = "Поиск...";
      }

      if (this.searchFocused && !var17 && System.currentTimeMillis() % 1000L < 500L) {
         var16 = this.searchBuffer.toString() + "|";
      }

      int var18 = var17
         ? new Color(140, 140, 150, (int)(255.0F * this.searchAnim)).getRGB()
         : new Color(225, 225, 230, (int)(255.0F * this.searchAnim)).getRGB();
      float var19 = 6.0F;
      float var20 = var11 + (16.0F - var19) / 2.0F - 0.5F;
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var16, var14 + var13 + 4.0F, var20, var19, var18);
      if (!this.searchBuffer.isEmpty()) {
         float var21 = 10.0F;
         float var22 = var10 + 110.0F - var21 - 4.0F;
         float var23 = var11 + (16.0F - var21) / 2.0F;
         GuiRenderUtil.text(FontFamily.SEMIBOLD, "x", var22 + 3.0F, var23 + 1.0F, 7.0F, new Color(170, 170, 180, (int)(255.0F * this.searchAnim)).getRGB());
      }
   }

   public List<Category> DQbV9r() {
      ArrayList var1 = new ArrayList();

      for (Category var5 : Category.values()) {
         var1.add(var5);
      }

      return var1;
   }
}
