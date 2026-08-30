package polaris.module.visual;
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
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
public class HudModule extends Module {
   public final ModeSetting themeShine;
   private static final String[] ELEMENTS = new String[]{
      "DynamicIsland",
      "Hotbar",
      "Armor",
      "HotKeys",
      "Binds",
      "Potions",
      "Cooldowns",
      "TargetHud",
      "Staff",
      "Info",
      "AI Status"
   };
   public final StringSetting themeRounding;
   public final List<sYwjxOjZLwaMMcz9> elementsList;
   public final StringSetting themeGlassStrength;
   public final StringSetting themeGlassDistortion;
   public static final String STYLE_BLUR = "Blur";
   public static boolean hotbarDrawnThisFrame;
   public final StringSetting themeOpacity;
   public final StringSetting themeBlur;
   public static final float NO_BLUR_RECT_ALPHA_SCALE = 0.78431374F;
   public final KeybindSetting themeStyle;
   public static final String STYLE_GLASS = "Liquid Glass";
   public final ModeSetting blur;
   public final ListSetting themeAccent;
   public static HudModule instance;
   public final GroupSetting themeCustomColors;
   private final BooleanSetting elements = this.register(
      new BooleanSetting("Elements", "HUD elements to render.", ELEMENTS, ELEMENTS)
   );
   public final StringSetting themeShineIntensity;
   public final ListSetting themeBackground;

   public HudModule() {
      super("HUD", "Renders draggable HUD elements.", Category.VISUAL);
      this.blur = this.register(
         new ModeSetting("Blur", "Use blurred HUD backgrounds.", true)
      );
      this.themeStyle = this.register(
         new KeybindSetting(
            "Style",
            "Interface background style.",
            "Blur",
            "Blur",
            "Liquid Glass"
         )
      );
      this.themeAccent = this.register(
         new ListSetting(
            "Accent", "Client theme accent color.", new Color(120, 180, 255)
         )
      );
      this.themeBackground = this.register(
         new ListSetting(
            "Background", "HUD background color.", new Color(7, 7, 9)
         )
      );
      this.themeBlur = this.register(
         new StringSetting(
            "Blur Strength", "HUD background blur radius.", 26.0, 0.0, 60.0, 1.0
         )
      );
      this.themeOpacity = this.register(
         new StringSetting(
            "Opacity", "HUD background opacity (%).", 94.0, 20.0, 100.0, 1.0
         )
      );
      this.themeRounding = this.register(
         new StringSetting("Rounding", "HUD corner rounding.", 7.0, 0.0, 16.0, 0.5)
      );
      this.themeGlassStrength = this.register(
         new StringSetting("Glass Strength", "Liquid glass corner smoothness / strength.", 25.0, 1.0, 100.0, 1.0)
      );
      this.themeGlassDistortion = this.register(
         new StringSetting(
            "Glass Distortion",
            "Liquid glass refraction distortion.",
            0.08,
            -0.2,
            0.2,
            0.01
         )
      );
      this.themeShine = this.register(
         new ModeSetting(
            "Shine", "Animated light streak across HUD elements.", true
         )
      );
      this.themeShineIntensity = this.register(
         new StringSetting(
            "Shine Intensity",
            "Strength of the shine streak (%).",
            32.0,
            0.0,
            100.0,
            1.0
         )
      );
      this.themeCustomColors = this.register(
         new GroupSetting(
            "Custom Colors",
            "User-defined accent presets (CSV of hex).",
            "",
            4096
         )
      );
      this.elementsList = List.of(
         new KONRIsT2NnpPYhyL(),
         new zlivPcsTXioBM(),
         new hooQpYfXHHh(),
         new YpoA6NYI086RKZ(),
         new F2OmuGCjfepnHdHD0(),
         new veSQvPEXbw(),
         new tk8Iq7EyPPYQd(),
         new oFU0AIBfuUOh0(),
         new YbDly944aEXfz1(),
         new awHRyXDtgN(),
         new tyr1Kp4jIwwRZKJ()
      );
      instance = this;
      this.setEnabled(true);
      this.themeStyle.setVisible(true);
      this.themeAccent.setVisible(true);
      this.themeBackground.setVisible(true);
      this.themeBlur.setVisible(true);
      this.themeOpacity.setVisible(true);
      this.themeRounding.setVisible(true);
      this.themeGlassStrength.setVisible(true);
      this.themeGlassDistortion.setVisible(true);
      this.themeShine.setVisible(true);
      this.themeShineIntensity.setVisible(true);
      this.themeCustomColors.setVisible(false);
      u8APyNZAA8wJt var1 = (var1x, var2, var3x) -> {
         try {
            mxTJbLZB2KW.get().loadFromHud(this);
         } catch (Throwable var5) {
         }
      };
      this.themeStyle.addListener(var1);
      this.themeAccent.addListener(var1);
      this.themeBackground.addListener(var1);
      this.themeBlur.addListener(var1);
      this.themeOpacity.addListener(var1);
      this.themeRounding.addListener(var1);
      this.themeGlassStrength.addListener(var1);
      this.themeGlassDistortion.addListener(var1);
      this.themeShine.addListener(var1);
      this.themeShineIntensity.addListener(var1);

      try {
         mxTJbLZB2KW.get().loadFromHud(this);
      } catch (Throwable var3) {
      }
   }

   public boolean isElementEnabled(String var1) {
      return var1 != null && !var1.isEmpty() ? this.elements.isSelected(var1) : false;
   }

   public static float themeGlassStrength() {
      HudModule var0 = instance;
      return var0 == null ? 25.0F : var0.themeGlassStrength.getFloat();
   }

   public static HudModule getInstance() {
      return instance;
   }

   public StringSetting blurStrengthSetting() {
      return this.themeBlur;
   }

   public KeybindSetting styleSetting() {
      return this.themeStyle;
   }

   public static float themeBlurStrength() {
      HudModule var0 = instance;
      return var0 == null ? 26.0F : var0.themeBlur.getFloat();
   }

   public static void renderHudBackground(float var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      if (isGlassMode()) {
         FVmM6e(var0, var1, var2, var3, var4, var7);
      } else if (isBlurEnabled()) {
         GuiRenderUtil.blur(var0, var1, var2, var3, var4, var5, var6, var7);
      } else {
         GuiRenderUtil.rect(var0, var1, var2, var3, var4, AhZifGcew(var7));
      }
   }

   public GroupSetting customColorsSetting() {
      return this.themeCustomColors;
   }

   public void setElementEnabled(String var1, boolean var2) {
      if (var1 != null && !var1.isEmpty()) {
         this.elements.setSelected(var1, var2);
      }
   }

   public static float themeOpacity() {
      HudModule var0 = instance;
      return var0 == null ? 0.94F : (float)(var0.themeOpacity.getValue() / 100.0);
   }

   public StringSetting glassDistortionSetting() {
      return this.themeGlassDistortion;
   }

   public static float themeGlassDistortion() {
      HudModule var0 = instance;
      return var0 == null ? 0.08F : var0.themeGlassDistortion.getFloat();
   }

   public static int AhZifGcew(int var0) {
      int var1 = var0 >>> 24 & 0xFF;
      int var2 = Math.round(var1 * 0.78431374F);
      return var0 & 16777215 | var2 << 24;
   }

   public void FXuAccg(sYwjxOjZLwaMMcz9 var1, boolean var2) {
      if (var1 instanceof qy08BEOirmQ var3) {
         var3.setHudVisible(var2);
      }
   }

   public static boolean isBlurEnabled() {
      HudModule var0 = instance;
      return var0 == null || var0.blur.getValue();
   }

   public ModeSetting shineSetting() {
      return this.themeShine;
   }

   public static void renderHudBackground(GKtZViVewNPta6 var0) {
      if (var0 != null) {
         if (isGlassMode()) {
            FVmM6e(var0.x, var0.y, var0.width(), var0.height(), var0.radiusTopLeft(), var0.color());
         } else if (isBlurEnabled()) {
            GuiRenderUtil.blur(var0);
         } else {
            GuiRenderUtil.rect(
               var0.x,
               var0.y,
               var0.width(),
               var0.height(),
               var0.radiusTopLeft(),
               var0.radiusTopRight(),
               var0.radiusBottomRight(),
               var0.radiusBottomLeft(),
               AhZifGcew(var0.color())
            );
         }
      }
   }

   public static boolean isGlassMode() {
      HudModule var0 = instance;
      return var0 != null && var0.themeStyle.is("Liquid Glass");
   }

   public static void renderCustomHotbarNow(DrawContext var0, float var1) {
      HudModule var2 = instance;
      if (var2 != null && var2.isEnabled() && var2.isElementEnabled("Hotbar")) {
         if (var0 != null && !sWLsyZCdr9smWDd.shouldSuppressHud(mc)) {
            try {
               GuiRenderUtil.beginFrame(var0);
               hZGBvzNjAA4.beginFrame(var0);

               for (sYwjxOjZLwaMMcz9 var4 : var2.elementsList) {
                  if (var4 instanceof zlivPcsTXioBM var5) {
                     var5.render();
                     hotbarDrawnThisFrame = true;
                     break;
                  }
               }
            } catch (Throwable var18) {
            } finally {
               try {
                  hZGBvzNjAA4.flush();
               } catch (Throwable var17) {
               }

               try {
                  GuiRenderUtil.flush();
               } catch (Throwable var16) {
               }
            }
         }
      }
   }

   public ListSetting accentSetting() {
      return this.themeAccent;
   }

   public static Color themeAccent() {
      HudModule var0 = instance;
      return var0 == null ? new Color(120, 180, 255) : var0.themeAccent.getRawValue();
   }

   public boolean handleMouseClicked(Click var1, boolean var2) {
      if (this.isEnabled() && var1 != null && var1.button() == 0) {
         for (int var3 = this.elementsList.size() - 1; var3 >= 0; var3--) {
            sYwjxOjZLwaMMcz9 var4 = this.elementsList.get(var3);
            if (this.elements.isSelected(this.Z5e7MTNyS9(var4)) && var4.mouseClicked(var1, var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public String Z5e7MTNyS9(sYwjxOjZLwaMMcz9 var1) {
      return var1 instanceof qy08BEOirmQ var2 ? var2.elementName() : var1.getClass().getSimpleName();
   }

   public static float themeRounding() {
      HudModule var0 = instance;
      return var0 == null ? 7.0F : var0.themeRounding.getFloat();
   }

   public ListSetting backgroundSetting() {
      return this.themeBackground;
   }

   public static boolean shouldRenderCustomHotbar() {
      HudModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.isElementEnabled("Hotbar");
   }

   public static boolean isShineEnabled() {
      HudModule var0 = instance;
      return var0 == null || var0.themeShine.getValue();
   }

   public StringSetting glassStrengthSetting() {
      return this.themeGlassStrength;
   }

   public static Color themeBackground() {
      HudModule var0 = instance;
      return var0 == null ? new Color(7, 7, 9) : var0.themeBackground.getRawValue();
   }

   public static float themeShineIntensity() {
      HudModule var0 = instance;
      return var0 == null ? 0.32F : (float)(var0.themeShineIntensity.getValue() / 100.0);
   }

   public void renderHudLayer(Render3DEvent var1) {
      if (mc.player != null && mc.world != null && mc.getWindow() != null && !sWLsyZCdr9smWDd.shouldSuppressHud(mc)) {
         q2y9iFDJBK8G0EVxSF var2 = q2y9iFDJBK8G0EVxSF.current();
         NWjyHf4OjQs var3 = NWjyHf4OjQs.getInstance();
         var3.frame(var2);
         if (var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY) {
            var3.updateActiveElementFromMouse();
         }

         hZGBvzNjAA4.beginFrame(var1.getGraphics());

         try {
            boolean var4 = hotbarDrawnThisFrame && var1.getLayer() == PaO3kDfKOoHekHFY.GAME;

            for (sYwjxOjZLwaMMcz9 var6 : this.elementsList) {
               String var7 = this.Z5e7MTNyS9(var6);
               boolean var8 = this.isElementEnabled(var7);
               this.FXuAccg(var6, var8);
               if (var8 && (!var4 || !(var6 instanceof zlivPcsTXioBM))) {
                  var6.render();
               }
            }
         } finally {
            hZGBvzNjAA4.flush();
            if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME || var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY) {
               hotbarDrawnThisFrame = false;
            }
         }

         boolean var12 = var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY && var3.canEditCurrentScreen();
         if (var12) {
            var3.renderEditorOverlay(var1.getGraphics(), var2);
         }
      }
   }

   public StringSetting shineIntensitySetting() {
      return this.themeShineIntensity;
   }

   public StringSetting opacitySetting() {
      return this.themeOpacity;
   }

   public StringSetting roundingSetting() {
      return this.themeRounding;
   }

   public static void FVmM6e(float var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = Math.max(themeGlassStrength() * 2.0F, 1.0F);
      float var7 = themeGlassDistortion();
      float var8 = (var5 >>> 24 & 0xFF) / 255.0F;
      GuiRenderUtil.glass(var0, var1, var2, var3, var4, var5, var8, var6, var5 | 0xFF000000, 1.0F, true, 0.0F, var7, 2.0F, 0.0F);
   }
}
