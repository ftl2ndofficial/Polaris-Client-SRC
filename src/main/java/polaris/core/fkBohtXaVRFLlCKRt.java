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


import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

@Ml5nP
public final class fkBohtXaVRFLlCKRt extends Screen implements bgMsCViEcAFH {
   public boolean closing;
   public static final float MAX_PANEL_WIDTH = 900.0F;
   public static final float MAX_PANEL_HEIGHT = 650.0F;
   public final Wlos4BXumtNcMkF searchHandler;
   public final X1Hb2qBCEkUVisFW0 categoryPanel;
   public static final float OPEN_SCALE_START = 0.96F;
   public static final int OPEN_ANIMATION_MS = 250;
   public static final float MIN_PANEL_WIDTH = 520.0F;
   public static final float BACKGROUND_DIM_MAX_ALPHA = 100.0F;
   public static final float MIN_PANEL_HEIGHT = 380.0F;
   public final sKLQwTagTtoIZm openAnimation;
   public final WXlSDLkYiVCQWiT header;
   public final wAdrxfkoxPi background = new wAdrxfkoxPi();

   public fkBohtXaVRFLlCKRt() {
      super(Text.literal("ClickGui"));
      this.header = new WXlSDLkYiVCQWiT();
      this.categoryPanel = new X1Hb2qBCEkUVisFW0();
      this.searchHandler = new Wlos4BXumtNcMkF();
      this.openAnimation = lg2iJxzWMkOQ8.createAnimation(250, lRPvEPWyeCfKmH.FORWARDS);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      float var5 = this.buzQuTAj();
      GuiRenderUtil.beginFrame(var1);
      this.wphlospCZS(var5, this.width, this.height);
      GuiRenderUtil.flush();
      var1.createNewRootLayer();
      GuiRenderUtil.beginFrame(var1);
      float var6 = 0.96F + 0.04000002F * var5;
      float var7 = this.width * 0.5F;
      float var8 = this.height * 0.5F;
      var1.getMatrices().pushMatrix();
      var1.getMatrices().translate(var7, var8);
      var1.getMatrices().scale(var6, var6);
      var1.getMatrices().translate(-var7, -var8);
      this.HeWjSpg(var1, var2, var3);
      GuiRenderUtil.flush();
      var1.getMatrices().popMatrix();
   }

   public boolean mouseReleased(Click var1) {
      if (this.closing) {
         return false;
      } else {
         return this.background.mouseReleased(var1) ? true : super.mouseReleased(var1);
      }
   }

   public void close() {
      if (!this.closing) {
         this.closing = true;
         float var1 = this.buzQuTAj();
         CGVRFZQvwbk.start(this, var1, var1);
         this.client.setScreen(null);
      }
   }

   public boolean charTyped(CharInput var1) {
      if (this.closing) {
         return false;
      } else if (this.searchHandler.isSearchActive() && this.searchHandler.handleSearchChar(var1)) {
         return true;
      } else {
         return this.background.charTyped(var1) ? true : super.charTyped(var1);
      }
   }

   @Override
   public void renderDetachedBackground(DrawContext var1, float var2, float var3, float var4) {
      GuiRenderUtil.beginFrame(var1);
      this.wphlospCZS(var2, var3, var4);
      GuiRenderUtil.flush();
   }

   public void init() {
      super.init();
      this.closing = false;
      CGVRFZQvwbk.stop();
      this.openAnimation.setDirection(lRPvEPWyeCfKmH.FORWARDS);
      this.openAnimation.reset();
   }

   public boolean shouldPause() {
      return false;
   }

   @Override
   public void renderDetached(DrawContext var1, float var2) {
      var1.createNewRootLayer();
      GuiRenderUtil.beginFrame(var1);
      this.HeWjSpg(var1, Integer.MIN_VALUE, Integer.MIN_VALUE);
      GuiRenderUtil.flush();
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      if (this.closing) {
         return false;
      } else {
         return this.background.mouseDragged(var1, var2, var4) ? true : super.mouseDragged(var1, var2, var4);
      }
   }

   public void HeWjSpg(DrawContext var1, int var2, int var3) {
      float var4 = Math.max(520.0F, this.width * 0.65F);
      float var5 = Math.max(380.0F, this.height * 0.7F);
      var4 = Math.min(var4, 900.0F);
      var5 = Math.min(var5, 650.0F);
      float var6 = (this.width - var4) * 0.5F;
      float var7 = (this.height - var5) * 0.5F;
      this.searchHandler.updateAnimations();
      this.background
         .render(
            var1,
            var6,
            var7,
            var4,
            var5,
            this.categoryPanel.selectedCategory(),
            !this.bjiKZLS(this.searchHandler.getSearchText()).isEmpty(),
            this.s6S0ZQOT(),
            var2,
            var3
         );
      GuiRenderUtil.beginFrame(var1);
      this.header
         .render(
            var1,
            var6,
            var7,
            var4,
            this.categoryPanel.previousCategory(),
            this.categoryPanel.selectedCategory(),
            this.categoryPanel.headerProgress(),
            this.searchHandler
         );
      this.categoryPanel.render(var6, var7);
   }

   public List<Module> X4jJrK1GRAf(Category var1) {
      uwxDcxudgh var2 = SEM94wVxyfftRmvERT.getModules();
      if (var2 != null && var1 != null) {
         ArrayList var3 = new ArrayList();

         for (Module var5 : var2.getByCategory(var1)) {
            if (!var5.isHidden()) {
               var3.add(var5);
            }
         }

         return var3;
      } else {
         return List.of();
      }
   }

   public void wphlospCZS(float var1, float var2, float var3) {
      float var4 = 100.0F * this.muRuSSRZDC(var1, 0.0F, 1.0F);
      if (!(var4 <= 0.5F)) {
         GuiRenderUtil.rect(-5.0F, -5.0F, var2 + 10.0F, var3 + 10.0F, 0.0F, new Color(0, 0, 0, Math.round(var4)).getRGB());
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.closing) {
         return false;
      }

      float var3 = Math.max(520.0F, this.width * 0.65F);
      float var4 = Math.max(380.0F, this.height * 0.7F);
      var3 = Math.min(var3, 900.0F);
      var4 = Math.min(var4, 650.0F);
      float var5 = (this.width - var3) * 0.5F;
      float var6 = (this.height - var4) * 0.5F;
      boolean var7 = this.header.isSearchBoxHovered(var1.x(), var1.y(), var5, var6);
      if (var1.button() == 0 && var7) {
         this.searchHandler.setSearchActive(true);
         return true;
      }

      if (this.searchHandler.isSearchActive() && !var7) {
         this.searchHandler.setSearchActive(false);
      }

      if (this.background.mouseClicked(var1, var2)) {
         return true;
      } else {
         return this.categoryPanel.mouseClicked(var1, var5, var6) ? true : super.mouseClicked(var1, var2);
      }
   }

   public float muRuSSRZDC(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public String bjiKZLS(String var1) {
      return var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
   }

   public float buzQuTAj() {
      return this.muRuSSRZDC(this.openAnimation.getOutput().floatValue(), 0.0F, 1.0F);
   }

   public List<Module> s6S0ZQOT() {
      String var1 = this.bjiKZLS(this.searchHandler.getSearchText());
      if (var1.isEmpty()) {
         return this.X4jJrK1GRAf(this.categoryPanel.selectedCategory());
      }

      uwxDcxudgh var2 = SEM94wVxyfftRmvERT.getModules();
      if (var2 == null) {
         return List.of();
      }

      ArrayList var3 = new ArrayList();

      for (Module var5 : var2.getModules()) {
         if (!var5.isHidden() && this.bjiKZLS(var5.getName()).contains(var1)) {
            var3.add(var5);
         }
      }

      return var3;
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.closing) {
         return false;
      }

      if (this.searchHandler.isSearchActive() && this.searchHandler.handleSearchKey(var1)) {
         return true;
      }

      if (this.background.keyPressed(var1)) {
         return true;
      }

      if (var1.key() != 345 && var1.key() != 256) {
         return super.keyPressed(var1);
      }

      this.close();
      return true;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.closing) {
         return false;
      } else {
         return this.background.mouseScrolled(var1, var3, var5, var7) ? true : super.mouseScrolled(var1, var3, var5, var7);
      }
   }
}
