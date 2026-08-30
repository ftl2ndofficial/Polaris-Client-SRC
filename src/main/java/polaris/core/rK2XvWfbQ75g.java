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
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@Ml5nP
@nGBvL
@esYAbDw
public final class rK2XvWfbQ75g {
   public boolean pendingSearchMode;
   public static final int CATEGORY_TRANSITION_MS = 150;
   public Category pendingCategory;
   public List<Module> displayedModules;
   public static final Map<Category, kVM7mGdjDeIvEa36i3> CATEGORY_SCROLLS = new EnumMap<>(Category.class);
   public boolean activeSearchMode;
   public boolean moduleClipReady;
   public static final int MODULE_LIST_ANIMATION_MS = 220;
   public static final float CATEGORY_RENDER_THRESHOLD = 0.04F;
   public List<Module> pendingModules;
   public Category activeCategory;
   public float moduleScrollTarget;
   public static final float CATEGORY_SWITCH_THRESHOLD = 0.08F;
   public final Map<Setting<?>, RangeSetting<?>> settingComponents;
   public float moduleContentHeight;
   public final XUkVOzMB6JtuxT7pO5 context;
   public float moduleScroll;
   public List<Module> lastRenderModules;
   public final Map<Module, hKQAmCiLttZOs> moduleStates = new HashMap<>();
   public static final kVM7mGdjDeIvEa36i3 SEARCH_SCROLL = new kVM7mGdjDeIvEa36i3();
   public boolean moduleListInitialized;
   public final sKLQwTagTtoIZm categoryTransition;
   public Module listeningModuleBind;

   public rK2XvWfbQ75g() {
      this.settingComponents = new HashMap<>();
      this.context = new XUkVOzMB6JtuxT7pO5();
      this.categoryTransition = lg2iJxzWMkOQ8.createAnimation(150, lRPvEPWyeCfKmH.FORWARDS);
      this.displayedModules = List.of();
      this.pendingModules = List.of();
      this.lastRenderModules = List.of();
   }

   public void xrfIImz(DrawContext var1, float var2, float var3, float var4, float var5, List<Module> var6, float var7, int var8, int var9) {
      boolean var10 = !this.moduleListInitialized;
      if (this.OzYHeKWyPCG(var6)) {
         this.lastRenderModules = new ArrayList<>(var6);
      }

      for (hKQAmCiLttZOs var12 : this.moduleStates.values()) {
         var12.visible = false;
         var12.includedThisFrame = false;
      }

      for (RangeSetting var34 : this.settingComponents.values()) {
         var34.hide();
      }

      for (Module var35 : (List<Module>) (Object) var6) {
         for (Setting var14 : var35.getSettings()) {
            RangeSetting var15 = this.R49YmwL(var14);
            if (var15 != null) {
               var15.updateVisibility();
            }
         }
      }

      this.context.moduleClipX = var2 + Math.min(55.0F, Math.max(40.0F, var4 * 0.1F)) + 5.5F;
      this.context.moduleClipY = var3 + 41.5F;
      this.context.moduleClipWidth = var4 - Math.min(55.0F, Math.max(40.0F, var4 * 0.1F)) - 13.0F;
      this.context.moduleClipHeight = var5 - 49.0F;
      this.moduleClipReady = true;
      float var33 = 6.0F;
      List var36 = this.WUKkSMVW(var6);
      this.moduleContentHeight = this.DFiPtyxvRxo(var36, var33) + 15.0F;
      this.moduleScrollTarget = this.context.clamp(this.moduleScrollTarget, 0.0F, Math.max(0.0F, this.moduleContentHeight - this.context.moduleClipHeight));
      this.moduleScroll = this.moduleScroll + (this.moduleScrollTarget - this.moduleScroll) * 0.22F;
      this.R9v7ggn();
      GuiRenderUtil.pushScissor(var1, this.context.moduleClipX, this.context.moduleClipY, this.context.moduleClipWidth, this.context.moduleClipHeight);
      float var37 = Math.max(40.0F, var2 - (this.context.moduleClipX - 5.5F) + 40.0F);
      var37 = Math.min(var37, 55.0F);
      float var39 = Math.max(170.0F, Math.min(200.0F, (this.context.moduleClipWidth - 21.0F) / 2.0F));
      float var40 = this.context.moduleClipX + 7.0F;
      float var16 = this.context.moduleClipX + 7.0F + var39 + 6.0F;
      float var17 = var3 + 48.0F + (1.0F - var7) * 15.0F - this.moduleScroll;
      float var18 = 0.0F;
      float var19 = 0.0F;
      float var20 = 0.0F;
      float var21 = 0.0F;

      for (KpA4lriNJqa5thYZQ var23 : (List<KpA4lriNJqa5thYZQ>)(List<?>)var36) {
         hKQAmCiLttZOs var24 = this.TCgNRYWNoMp(var23.module);
         boolean var25 = var24.column == 0 || var24.column < 0 && var20 <= var21;
         var24.column = var25 ? 0 : 1;
         float var26 = var25 ? var40 : var16;
         float var27 = var17 + (var25 ? var18 : var19);
         var24.includedThisFrame = true;
         if (var10 && !var24.includedLastFrame) {
            this.svrVyU(var24.entryAnimation, lRPvEPWyeCfKmH.FORWARDS);
         } else {
            var24.entryAnimation.setDirection(lRPvEPWyeCfKmH.FORWARDS);
         }

         float var28 = this.context.clamp(var24.entryAnimation.getOutput().floatValue(), 0.0F, 1.0F);
         float var29 = var26;
         float var30 = var27;
         if (!var24.positionReady) {
            var24.cardX = var29;
            var24.cardY = var30;
            var24.positionReady = true;
         } else {
            var24.cardX = this.context.lerp(var24.cardX, var29, 0.24F);
            var24.cardY = this.context.lerp(var24.cardY, var30, 0.24F);
         }

         var24.cardWidth = var39;
         var24.cardHeight = var23.height;
         var24.visible = var24.cardY + var23.height >= this.context.moduleClipY && var24.cardY <= this.context.moduleClipY + this.context.moduleClipHeight;
         if (var24.visible) {
            this.X3BKGIiv(var1, var23.module, var23.settings, var24, var28 * var7, var8, var9);
         }

         if (var25) {
            var18 += var23.height + var33;
            var20 += var23.layoutHeight + var33;
         } else {
            var19 += var23.height + var33;
            var21 += var23.layoutHeight + var33;
         }
      }

      this.zfpPiqBd(var1, var7, var8, var9);

      for (hKQAmCiLttZOs var42 : this.moduleStates.values()) {
         float var43 = this.context.clamp(var42.entryAnimation.getOutput().floatValue(), 0.0F, 1.0F);
         var42.includedLastFrame = var42.includedThisFrame || var43 > 0.01F;
         if (!var42.includedLastFrame) {
            var42.column = -1;
         }
      }

      this.moduleListInitialized = true;
      GuiRenderUtil.popScissor(var1);
      GuiRenderUtil.flush();
      GuiRenderUtil.beginFrame(var1);
      this.ne581g7o(var1, var7);
      GuiRenderUtil.flush();
      GuiRenderUtil.beginFrame(var1);
   }

   public void X3BKGIiv(DrawContext var1, Module var2, List<RangeSetting<?>> var3, hKQAmCiLttZOs var4, float var5, int var6, int var7) {
      float var8 = var4.cardX;
      float var9 = var4.cardY;
      float var10 = this.context.visualAlpha();
      this.context.setVisualAlpha(var10 * var5);
      this.DwaoeG(var8, var9, var4.cardWidth, var4.cardHeight);
      this.gMkST8(var1, var2, var4);
      float var11 = var9 + 24.0F;

      for (RangeSetting var13 : var3) {
         float var14 = var13.animatedHeight(this.context);
         if (var11 + var14 >= this.context.moduleClipY - 5.0F && var11 <= this.context.moduleClipY + this.context.moduleClipHeight + 5.0F) {
            var13.renderAnimated(var1, this.context, var8, var11, var6, var7);
         }

         var11 += var14;
      }

      for (RangeSetting var16 : var3) {
         var16.renderOverlay(var1, this.context);
      }

      this.context.setVisualAlpha(var10);
   }

   public boolean ZL9HEZxlUeT(Click var1) {
      for (hKQAmCiLttZOs var3 : this.moduleStates.values()) {
         if (var3.visible && this.context.inside(var1.x(), var1.y(), var3.cardX, var3.cardY, var3.cardWidth, Math.min(22.0F, var3.cardHeight))) {
            this.listeningModuleBind = var3.module;
            var3.bindAnimation.setDirection(lRPvEPWyeCfKmH.FORWARDS);
            this.context.listeningBind = null;
            this.context.focusedText = null;
            return true;
         }
      }

      return false;
   }

   public void lpjP6CqdltC(Module var1, hKQAmCiLttZOs var2, float var3, float var4, float var5) {
      BGQxgKlDWAZ9mTia var6 = var1.getBind();
      boolean var7 = this.listeningModuleBind == var1;
      boolean var8 = var6 != null && var6.isBound();
      boolean var9 = var7 || var8;
      var2.bindAnimation.setDirection(var9 ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      float var10 = this.context.clamp(var2.bindAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      if (!(var10 <= 0.01F)) {
         float var11 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var1.getName(), var5);
         float var12 = (1.0F - var10) * -4.0F;
         float var13 = var3 + var11 + 3.0F + var12;
         float var14 = var4 + (var5 - 1.5F) * 0.5F;
         int var15 = Math.round(255.0F * var10);
         int var16 = this.context.color(255, 255, 255, var15);
         GuiRenderUtil.rect(var13, var14, 3.0F, 3.0F, 1.5F, var16);
         String var17 = var8 && !var7 ? lg2iJxzWMkOQ8.shortBind(var6) : "...";
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var17, var13 + 6.0F, var4, var5, var16);
      }
   }

   public void svrVyU(sKLQwTagTtoIZm var1, lRPvEPWyeCfKmH var2) {
      this.naQrdDDi(var1, var2, 220);
   }

   public List<KpA4lriNJqa5thYZQ> WUKkSMVW(List<Module> var1) {
      ArrayList var2 = new ArrayList();

      for (Module var4 : (List<Module>) (Object) var1) {
         List var5 = this.avHX5bDQcI(var4);
         var2.add(new KpA4lriNJqa5thYZQ(var4, var5, this.gfqwch(var5), this.CSwygGVEj(var5)));
      }

      var2.sort(
         Comparator.<KpA4lriNJqa5thYZQ>comparingInt(var0 -> var0.module.isStarred() ? 0 : 1)
            .thenComparing(var0 -> var0.module.getName(), String.CASE_INSENSITIVE_ORDER)
      );
      return var2;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      for (RangeSetting var7 : this.settingComponents.values()) {
         if (var7.mouseDragged(var1, var2, var4, this.context)) {
            return true;
         }
      }

      return false;
   }

   public void naQrdDDi(sKLQwTagTtoIZm var1, lRPvEPWyeCfKmH var2, int var3) {
      var1.setDirection(var2);
      var1.counter.setTime(System.currentTimeMillis() - var3 - 1L);
   }

   public boolean OzYHeKWyPCG(List<Module> var1) {
      if (var1.size() != this.lastRenderModules.size()) {
         return true;
      }

      for (int var2 = 0; var2 < var1.size(); var2++) {
         if (var1.get(var2) != this.lastRenderModules.get(var2)) {
            return true;
         }
      }

      return false;
   }

   public hKQAmCiLttZOs TCgNRYWNoMp(Module var1) {
      return this.moduleStates.computeIfAbsent(var1, hKQAmCiLttZOs::new);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.moduleClipReady
         && this.context.inside(var1, var3, this.context.moduleClipX, this.context.moduleClipY, this.context.moduleClipWidth, this.context.moduleClipHeight)) {
         this.moduleScrollTarget = this.context
            .clamp(this.moduleScrollTarget - (float)var7 * 20.0F, 0.0F, Math.max(0.0F, this.moduleContentHeight - this.context.moduleClipHeight));
         this.R9v7ggn();
         return true;
      } else {
         return false;
      }
   }

   public List<RangeSetting<?>> avHX5bDQcI(Module var1) {
      ArrayList var2 = new ArrayList();

      for (Setting var4 : var1.getSettings()) {
         RangeSetting var5 = this.R49YmwL(var4);
         if (var5 != null && var5.alive()) {
            var2.add(var5);
         }
      }

      var2.sort(Comparator.comparingInt((RangeSetting var0x) -> var0x.order()));
      return var2;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.listeningModuleBind != null) {
         this.pvvdXjzQ(BGQxgKlDWAZ9mTia.mouse(var1.button()));
         return true;
      }

      if (this.context.listeningBind != null) {
         this.context.listeningBind.setValue(BGQxgKlDWAZ9mTia.mouse(var1.button()));
         this.context.listeningBind = null;
         return true;
      }

      if (var1.button() == 2 && this.ZL9HEZxlUeT(var1)) {
         return true;
      }

      if (var1.button() != 0 && var1.button() != 1) {
         return false;
      }

      if (this.Nuh3PKvdGXn(var1)) {
         return true;
      }

      if (this.rCIdNFwrVAH(var1, var2)) {
         return true;
      }

      if (this.T3HKWtPdPofi(var1)) {
         return true;
      }

      if (this.UbrUaM(var1)) {
         return true;
      }

      if (this.context.focusedText != null) {
         this.context.focusedText = null;
      }

      return false;
   }

   public float DFiPtyxvRxo(List<KpA4lriNJqa5thYZQ> var1, float var2) {
      float var3 = 0.0F;
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;

      for (KpA4lriNJqa5thYZQ var8 : var1) {
         if (var5 <= var6) {
            var3 += var8.height + var2;
            var5 += var8.layoutHeight + var2;
         } else {
            var4 += var8.height + var2;
            var6 += var8.layoutHeight + var2;
         }
      }

      float var9 = Math.max(var3, var4);
      return var9 <= 0.0F ? 0.0F : var9 - var2;
   }

   public void render(
      DrawContext var1, float var2, float var3, float var4, float var5, Category var6, boolean var7, List<Module> var8, int var9, int var10
   ) {
      this.FBVeMwkPI(var6, var7, var8 == null ? List.of() : var8);
      float var11 = this.context.clamp(this.categoryTransition.getOutput().floatValue(), 0.0F, 1.0F);
      if (var11 < 0.04F) {
         var11 = 0.0F;
      }

      this.xrfIImz(var1, var2, var3, var4, var5, this.displayedModules, var11, var9, var10);
   }

   public boolean charTyped(CharInput var1) {
      if (this.context.focusedText == null) {
         return false;
      }

      RangeSetting var2 = this.settingComponents.get(this.context.focusedText);
      return var2 != null && var2.charTyped(var1, this.context);
   }

   public float hqoXHi(List<RangeSetting<?>> var1) {
      float var2 = 0.0F;

      for (RangeSetting var4 : var1) {
         var2 += var4.animatedHeight(this.context);
      }

      return var2;
   }

   public boolean mouseReleased(Click var1) {
      boolean var2 = false;

      for (RangeSetting var4 : this.settingComponents.values()) {
         var2 |= var4.mouseReleased(var1, this.context);
      }

      return var2;
   }

   public float gfqwch(List<RangeSetting<?>> var1) {
      return var1.isEmpty() ? 21.0F : Math.max(34.0F, 24.0F + this.hqoXHi(var1) + 4.0F);
   }

   public boolean UbrUaM(Click var1) {
      if (var1.button() != 0) {
         return false;
      }

      for (hKQAmCiLttZOs var3 : this.moduleStates.values()) {
         if (var3.visible && this.context.inside(var1.x(), var1.y(), var3.toggleX, var3.toggleY, var3.toggleWidth, var3.toggleHeight)) {
            var3.module.toggle();
            return true;
         }
      }

      return false;
   }

   public void FBVeMwkPI(Category var1, boolean var2, List<Module> var3) {
      if (!this.moduleListInitialized && this.activeCategory == null) {
         this.activeCategory = var1;
         this.activeSearchMode = var2;
         this.displayedModules = new ArrayList<>(var3);
         this.SBhmg8rn(var1, var2);
         this.naQrdDDi(this.categoryTransition, lRPvEPWyeCfKmH.FORWARDS, 150);
      } else {
         boolean var4 = this.activeSearchMode != var2 || !var2 && this.activeCategory != var1;
         if (var4) {
            this.pendingCategory = var1;
            this.pendingSearchMode = var2;
            this.pendingModules = new ArrayList<>(var3);
            this.categoryTransition.setDirection(lRPvEPWyeCfKmH.BACKWARDS);
            if (this.context.clamp(this.categoryTransition.getOutput().floatValue(), 0.0F, 1.0F) <= 0.08F) {
               this.vPDDRT();
            }
         } else {
            this.displayedModules = new ArrayList<>(var3);
            this.categoryTransition.setDirection(lRPvEPWyeCfKmH.FORWARDS);
         }
      }
   }

   public void INaVXpFo5jY(Module var1, hKQAmCiLttZOs var2, float var3, float var4) {
      var2.starX = var3 - 2.0F;
      var2.starY = var4 - 2.0F;
      var2.starWidth = 14.0F;
      var2.starHeight = 14.0F;
      var2.starAnimation.setDirection(var1.isStarred() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      float var5 = this.context.clamp(var2.starAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      int var6 = this.context.color(128, 128, 128, 255);
      int var7 = ColorUtil.lerpColor(var6, this.context.color(170, 118, 22, 255), var5);
      int var8 = ColorUtil.lerpColor(var6, this.context.color(255, 224, 92, 255), var5);
      int var9 = ColorUtil.lerpColor(var6, this.context.color(255, 181, 35, 255), var5);
      int var10 = ColorUtil.lerpColor(var6, this.context.color(190, 132, 18, 255), var5);
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "Y", var3, var4, 10.0F, var7, var8, var9, var10);
   }

   public void vPDDRT() {
      this.R9v7ggn();
      this.context.activeColor = null;
      this.context.draggingColor = null;
      this.context.draggingColorPart = 0;
      this.context.draggingSlider = null;
      this.context.focusedText = null;
      this.context.listeningBind = null;
      this.listeningModuleBind = null;
      this.activeCategory = this.pendingCategory;
      this.activeSearchMode = this.pendingSearchMode;
      this.displayedModules = new ArrayList<>(this.pendingModules);
      this.pendingModules = List.of();
      this.lastRenderModules = List.of();
      this.SBhmg8rn(this.activeCategory, this.activeSearchMode);

      for (Module var2 : this.displayedModules) {
         hKQAmCiLttZOs var3 = this.TCgNRYWNoMp(var2);
         this.naQrdDDi(var3.entryAnimation, lRPvEPWyeCfKmH.FORWARDS, 220);
         var3.includedLastFrame = false;
         var3.includedThisFrame = false;
         var3.column = -1;
      }

      for (hKQAmCiLttZOs var5 : this.moduleStates.values()) {
         if (!this.displayedModules.contains(var5.module)) {
            var5.includedLastFrame = false;
            var5.includedThisFrame = false;
            var5.visible = false;
            var5.column = -1;
         }
      }

      this.categoryTransition.setDirection(lRPvEPWyeCfKmH.FORWARDS);
   }

   public boolean T3HKWtPdPofi(Click var1) {
      if (var1.button() != 0) {
         return false;
      }

      for (hKQAmCiLttZOs var3 : this.moduleStates.values()) {
         if (var3.visible && this.context.inside(var1.x(), var1.y(), var3.starX, var3.starY, var3.starWidth, var3.starHeight)) {
            var3.module.setStarred(!var3.module.isStarred());
            var3.starAnimation.setDirection(var3.module.isStarred() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
            return true;
         }
      }

      return false;
   }

   public float CSwygGVEj(List<RangeSetting<?>> var1) {
      return var1.isEmpty() ? 20.0F : Math.max(34.0F, 24.0F + this.HAW0Mbt(var1) + 4.0F);
   }

   public boolean rCIdNFwrVAH(Click var1, boolean var2) {
      for (RangeSetting var4 : this.settingComponents.values()) {
         if (var4.state().visible && var4.mouseClicked(var1, var2, this.context)) {
            return true;
         }
      }

      return false;
   }

   public void DwaoeG(float var1, float var2, float var3, float var4) {
      GuiRenderUtil.rect(
         var1,
         var2,
         var3,
         var4,
         6.0F,
         this.context.color(125, 125, 125, 50),
         this.context.color(125, 125, 125, 50),
         this.context.color(125, 125, 125, 50),
         this.context.color(125, 125, 125, 50)
      );
      GuiRenderUtil.outline(
         var1,
         var2,
         var3,
         var4,
         6.0F,
         0.25F,
         this.context.color(255, 255, 255, 50),
         this.context.color(255, 255, 255, 50),
         this.context.color(255, 255, 255, 50),
         this.context.color(255, 255, 255, 50)
      );
   }

   public void ne581g7o(DrawContext var1, float var2) {
      if (!(var2 <= 0.04F)) {
         float var3 = this.context.visualAlpha();
         this.context.setVisualAlpha(var3 * var2);

         for (RangeSetting var5 : this.settingComponents.values()) {
            var5.renderFloatingOverlay(var1, this.context);
         }

         this.context.setVisualAlpha(var3);
      }
   }

   public void gMkST8(DrawContext var1, Module var2, hKQAmCiLttZOs var3) {
      float var4 = var3.cardX;
      float var5 = var3.cardY;
      var3.toggleAnimation.setDirection(var2.isEnabled() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      float var6 = this.context.clamp(var3.toggleAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      GuiRenderUtil.pushScissor(var1, var4 + 5.0F, var5 + 4.0F, 91.0F, 15.0F);
      GuiRenderUtil.text(FontFamily.HUD_ICONS, "o", var4 + 6.0F, var5 + 5.5F, 10.0F, this.context.color(128, 128, 128, 250));
      float var7 = var4 + 18.0F;
      float var8 = var5 + 7.0F;
      float var9 = 6.0F;
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var2.getName(), var7, var8, var9, this.context.color(255, 255, 255, 255));
      this.lpjP6CqdltC(var2, var3, var7, var8, var9);
      GuiRenderUtil.popScissor(var1);
      var3.toggleX = var4 + 127.0F;
      var3.toggleY = var5 + 5.0F;
      var3.toggleWidth = 17.0F;
      var3.toggleHeight = 11.0F;
      if (var6 > 0.01F) {
         GuiRenderUtil.rect(
            var3.toggleX,
            var3.toggleY,
            var3.toggleWidth,
            var3.toggleHeight,
            4.0F,
            this.context.withAlpha(new Color(145, 115, 185, 250), var6),
            this.context.withAlpha(new Color(195, 135, 195, 250), var6),
            this.context.withAlpha(new Color(145, 115, 185, 250), var6),
            this.context.withAlpha(new Color(125, 105, 145, 250), var6)
         );
      } else {
         GuiRenderUtil.rect(
            var3.toggleX,
            var3.toggleY,
            var3.toggleWidth,
            var3.toggleHeight,
            4.0F,
            this.context.color(185, 185, 185, 50),
            this.context.color(185, 185, 185, 50),
            this.context.color(185, 185, 185, 50),
            this.context.color(185, 185, 185, 50)
         );
      }

      GuiRenderUtil.outline(
         var3.toggleX,
         var3.toggleY,
         var3.toggleWidth,
         var3.toggleHeight,
         4.0F,
         0.25F,
         this.context.color(255, 255, 255, 100),
         this.context.color(255, 255, 255, 100),
         this.context.color(255, 255, 255, 100),
         this.context.color(255, 255, 255, 100)
      );
      GuiRenderUtil.rect(var4 + 128.0F + 6.0F * var6, var5 + 6.0F, 9.0F, 9.0F, 3.5F, this.context.color(255, 255, 255, 255));
      this.INaVXpFo5jY(var2, var3, var4 + 112.0F, var5 + 6.0F);
   }

   public float HAW0Mbt(List<RangeSetting<?>> var1) {
      float var2 = 0.0F;

      for (RangeSetting var4 : var1) {
         var2 += var4.animatedLayoutHeight(this.context);
      }

      return var2;
   }

   public void pvvdXjzQ(BGQxgKlDWAZ9mTia var1) {
      Module var2 = this.listeningModuleBind;
      if (var2 != null) {
         hKQAmCiLttZOs var3 = this.TCgNRYWNoMp(var2);
         var2.setBind(var1);
         var3.bindAnimation.setDirection(var1 != null && var1.isBound() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
         this.listeningModuleBind = null;
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.listeningModuleBind != null) {
         if (var1.key() != 256 && var1.key() != 259 && var1.key() != 261) {
            this.pvvdXjzQ(BGQxgKlDWAZ9mTia.keyboard(var1.key()));
         } else {
            this.pvvdXjzQ(BGQxgKlDWAZ9mTia.NONE);
         }

         return true;
      } else if (this.context.listeningBind != null) {
         if (var1.key() != 256 && var1.key() != 259 && var1.key() != 261) {
            this.context.listeningBind.setValue(BGQxgKlDWAZ9mTia.keyboard(var1.key()));
         } else {
            this.context.listeningBind.setValue(BGQxgKlDWAZ9mTia.NONE);
         }

         this.context.listeningBind = null;
         return true;
      } else {
         if (this.context.focusedText == null) {
            return false;
         }

         RangeSetting var2 = this.settingComponents.get(this.context.focusedText);
         return var2 != null && var2.keyPressed(var1, this.context);
      }
   }

   public void R9v7ggn() {
      kVM7mGdjDeIvEa36i3 var1 = this.activeSearchMode
         ? SEARCH_SCROLL
         : (this.activeCategory == null ? null : CATEGORY_SCROLLS.computeIfAbsent(this.activeCategory, var0 -> new kVM7mGdjDeIvEa36i3()));
      if (var1 != null) {
         var1.current = this.moduleScroll;
         var1.target = this.moduleScrollTarget;
      }
   }

   public void SBhmg8rn(Category var1, boolean var2) {
      kVM7mGdjDeIvEa36i3 var3 = var2 ? SEARCH_SCROLL : CATEGORY_SCROLLS.computeIfAbsent(var1, var0 -> new kVM7mGdjDeIvEa36i3());
      this.moduleScroll = var3.current;
      this.moduleScrollTarget = var3.target;
   }

   public void zfpPiqBd(DrawContext var1, float var2, int var3, int var4) {
      for (hKQAmCiLttZOs var6 : this.moduleStates.values()) {
         if (!var6.includedThisFrame && var6.includedLastFrame) {
            var6.entryAnimation.setDirection(lRPvEPWyeCfKmH.BACKWARDS);
            float var7 = this.context.clamp(var6.entryAnimation.getOutput().floatValue(), 0.0F, 1.0F);
            if (!(var7 <= 0.01F)) {
               var6.visible = var6.cardY + var6.cardHeight >= this.context.moduleClipY
                  && var6.cardY <= this.context.moduleClipY + this.context.moduleClipHeight;
               if (var6.visible) {
                  this.X3BKGIiv(var1, var6.module, this.avHX5bDQcI(var6.module), var6, var7 * var2, var3, var4);
               }
            }
         }
      }
   }

   public boolean Nuh3PKvdGXn(Click var1) {
      for (RangeSetting var3 : this.settingComponents.values()) {
         if (var3.mouseClickedOverlay(var1, this.context)) {
            return true;
         }
      }

      return false;
   }

   public RangeSetting<?> R49YmwL(Setting<?> var1) {
      RangeSetting var2 = this.settingComponents.get(var1);
      if (var2 != null) {
         return var2;
      }

      var2 = jzaIgllYDzMZ.create(var1);
      if (var2 != null) {
         this.settingComponents.put(var1, var2);
      }

      return var2;
   }
}
