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
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
@VaQXV
public final class lvvYgA3tXcAs {
   public static final float HEIGHT = 21.0F;
   public static final float OPEN_OFFSET = 18.0F;
   public float height;
   public static final float TOP = 12.0F;
   public boolean selectedAll;
   public final zxqxHGXdTV focusAnimation = new zxqxHGXdTV();
   public float y;
   public static final Comparator<oi6gEBr8EuS> RESULT_COMPARATOR = Comparator.comparingInt(oi6gEBr8EuS::score)
      .reversed()
      .thenComparing(var0 -> var0.result().module().getName(), String.CASE_INSENSITIVE_ORDER)
      .thenComparing(var0 -> var0.result().settingName() == null ? "" : var0.result().settingName(), String.CASE_INSENSITIVE_ORDER);
   public float scale;
   public final List<qEhHjfNubvJwVzWHek> visibleResults = new ArrayList<>(7);
   public static final int MAX_RESULTS = 7;
   public String lastNormalizedQuery;
   public float x;
   public float width;
   public final List<oi6gEBr8EuS> scoredResults = new ArrayList<>(64);
   public String query = "";
   public static final float RESULT_HEIGHT = 21.0F;
   public boolean focused;
   public static final float WIDTH = 200.0F;

   public lvvYgA3tXcAs() {
      this.scale = 1.0F;
      this.focusAnimation.set(0.0);
   }

   public boolean keyPressed(KeyInput var1, Consumer<qEhHjfNubvJwVzWHek> var2) {
      if (!this.focused) {
         return false;
      }

      int var3 = var1.key();
      boolean var4 = (var1.modifiers() & 2) != 0;
      if (var4 && var3 == 65) {
         this.selectedAll = !this.query.isEmpty();
         return true;
      }

      if (var3 == 256) {
         this.focused = false;
         this.selectedAll = false;
         return true;
      }

      if (var3 == 259) {
         if (this.selectedAll) {
            this.query = "";
            this.selectedAll = false;
         } else if (!this.query.isEmpty()) {
            this.query = this.query.substring(0, this.query.length() - 1);
         }

         return true;
      } else {
         if (var3 == 261) {
            this.query = "";
            this.selectedAll = false;
            return true;
         }

         if (var3 != 257 && var3 != 335) {
            return true;
         }

         this.wyfRJpf3BtP();
         if (!this.visibleResults.isEmpty() && var2 != null) {
            var2.accept(this.visibleResults.getFirst());
         }

         return true;
      }
   }

   public boolean isFocused() {
      return this.focused;
   }

   public void Phtitcudi(String var1, float var2) {
      float var3 = this.focusAnimation.get();
      if (!(var3 <= 0.01F) && !this.selectedAll) {
         long var4 = System.currentTimeMillis();
         float var6 = (float)(0.35 + 0.65 * Math.abs(Math.sin(var4 / 240.0)));
         float var7 = this.query.isEmpty() ? 0.0F : GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var1, 8.0F * this.scale);
         float var8 = this.x + this.width - 25.0F * this.scale;
         float var9 = Math.min(this.x + 7.0F * this.scale + var7 + 1.5F * this.scale, var8);
         GuiRenderUtil.rect(
            var9, this.y + 5.5F * this.scale, 1.0F * this.scale, 11.0F * this.scale, 0.5F * this.scale, this.Vk44fI(255, 255, 255, 235, var2 * var3 * var6)
         );
      }
   }

   public String KqhMGqhN(String var1) {
      return var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "").replace("-", "");
   }

   public boolean maexu01mCM(double var1, double var3, float var5, float var6, float var7, float var8) {
      return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
   }

   public void GoLJpWF(DrawContext var1, float var2) {
      if (this.NjLTtAGiorbY()) {
         float var3 = 21.0F * this.scale;
         float var4 = this.y + this.height + 5.0F * this.scale;
         float var5 = this.visibleResults.size() * var3;
         float var6 = 6.0F * this.scale;
         float var7 = var2;
         GuiRenderUtil.blur(this.x, var4, this.width, var5, var6, 1.0F, 1.0F, this.Vk44fI(255, 255, 255, 255, var7));
         GuiRenderUtil.glass(
            this.x,
            var4,
            this.width,
            var5,
            var6,
            this.Vk44fI(0, 0, 0, 118, var7),
            var7,
            0.1F,
            this.Vk44fI(0, 0, 0, 168, var7),
            0.98F * var7,
            false,
            0.74F * var7,
            0.002F * var7,
            1.0F,
            0.0F
         );
         GuiRenderUtil.glassOutline(
            this.x,
            var4,
            this.width,
            var5,
            var6,
            0.25F * this.scale,
            this.Vk44fI(255, 255, 255, 135, var7),
            0.75F,
            35.0F,
            this.Vk44fI(255, 255, 255, 170, var7),
            0.85F * var7,
            false,
            0.75F,
            0.0015F,
            1.0F,
            0.0F
         );
         GuiRenderUtil.pushScissor(var1, this.x, var4, this.width, var5);

         try {
            for (int var8 = 0; var8 < this.visibleResults.size(); var8++) {
               qEhHjfNubvJwVzWHek var9 = this.visibleResults.get(var8);
               float var10 = var4 + var8 * var3 + 2.5F * this.scale;
               int var11 = this.Vk44fI(255, 255, 255, 238, var7);
               int var12 = this.Vk44fI(165, 165, 172, 205, var7);
               if (var9.settingName() == null) {
                  String var13 = var9.module().getCategory().getDisplayName();
                  float var14 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var13, 5.8F * this.scale);
                  GuiRenderUtil.text(
                     FontFamily.SEMIBOLD, var9.module().getName(), this.x + 9.0F * this.scale, var10 + 4.0F * this.scale, 6.8F * this.scale, var11
                  );
                  GuiRenderUtil.text(
                     FontFamily.SEMIBOLD, var13, this.x + this.width - var14 - 9.0F * this.scale, var10 + 4.7F * this.scale, 5.8F * this.scale, var12
                  );
               } else {
                  String var18 = var9.settingName();
                  String var19 = var9.module().getName() + " setting";
                  GuiRenderUtil.text(FontFamily.SEMIBOLD, var18, this.x + 9.0F * this.scale, var10 + 3.0F * this.scale, 6.7F * this.scale, var11);
                  GuiRenderUtil.text(FontFamily.SEMIBOLD, var19, this.x + 9.0F * this.scale, var10 + 11.0F * this.scale, 5.2F * this.scale, var12);
               }
            }
         } finally {
            GuiRenderUtil.popScissor(var1);
         }
      }
   }

   public int Bj5XNdUMB(String var1, String var2) {
      if (!var1.isEmpty() && !var2.isEmpty()) {
         if (var2.equals(var1)) {
            return 1000;
         }

         if (var2.startsWith(var1)) {
            return 850 - var2.length();
         }

         int var3 = var2.indexOf(var1);
         if (var3 >= 0) {
            return 650 - var3 * 8 - var2.length();
         }

         int var4 = 0;
         int var5 = -1;
         int var6 = 0;

         for (int var7 = 0; var7 < var1.length(); var7++) {
            int var8 = var2.indexOf(var1.charAt(var7), var5 + 1);
            if (var8 < 0) {
               return 0;
            }

            var4++;
            var6 += Math.max(0, var8 - var5 - 1);
            var5 = var8;
         }

         return 420 + var4 * 18 - var6 * 6 - var2.length();
      } else {
         return 0;
      }
   }

   public void render(DrawContext var1, int var2, float var3) {
      this.render(var1, var2, var3, 0.0F, 0.0F);
   }

   public boolean mouseClicked(Click var1, boolean var2, Consumer<qEhHjfNubvJwVzWHek> var3) {
      double var4 = var1.x();
      double var6 = var1.y();
      if (this.maexu01mCM(var4, var6, this.x, this.y, this.width, this.height)) {
         if (var1.button() == 0) {
            this.focused = true;
         }

         return true;
      } else {
         if (this.NjLTtAGiorbY()) {
            float var8 = 21.0F * this.scale;
            float var9 = this.y + this.height + 4.0F * this.scale;

            for (int var10 = 0; var10 < this.visibleResults.size(); var10++) {
               float var11 = var9 + var10 * var8;
               if (this.maexu01mCM(var4, var6, this.x, var11, this.width, var8)) {
                  if (var1.button() == 0) {
                     this.focused = false;
                     qEhHjfNubvJwVzWHek var12 = this.visibleResults.get(var10);
                     if (var3 != null) {
                        var3.accept(var12);
                     }
                  }

                  return true;
               }
            }
         }

         if (var1.button() != 0) {
            return false;
         }

         this.focused = false;
         this.selectedAll = false;
         return false;
      }
   }

   public void FcxrEz(List<oi6gEBr8EuS> var1, Module var2, String var3, String var4, String var5) {
      int var6 = this.Bj5XNdUMB(var4, this.KqhMGqhN(var5));
      if (var6 > 0) {
         var1.add(new oi6gEBr8EuS(new qEhHjfNubvJwVzWHek(var2, var3), var6 + (var3 == null ? 15 : 0)));
      }
   }

   public boolean charTyped(CharInput var1) {
      if (this.focused && var1.isValidChar()) {
         String var2 = var1.asString();
         if (var2 != null && !var2.isBlank() && this.query.length() < 32) {
            if (this.selectedAll) {
               this.query = "";
               this.selectedAll = false;
            }

            if (this.query.length() + var2.length() <= 32) {
               this.query = this.query + var2;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean NjLTtAGiorbY() {
      return this.focused && !this.query.isBlank() && !this.visibleResults.isEmpty();
   }

   public float ElaqCb(float var1) {
      return Math.max(0.0F, Math.min(1.0F, var1));
   }

   public int Vk44fI(int var1, int var2, int var3, int var4, float var5) {
      return ColorUtil.rgba(var1, var2, var3, (int)(var4 * var5));
   }

   public void render(DrawContext var1, int var2, float var3, float var4, float var5) {
      this.focusAnimation.run(this.focused ? 1.0 : 0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.focusAnimation.update();
      this.wyfRJpf3BtP();
      float var6 = this.ElaqCb(var3);
      if (!(var6 <= 0.01F)) {
         this.scale = 1.08F - 0.08F * var6;
         this.width = 200.0F * this.scale;
         this.height = 21.0F * this.scale;
         this.x = (var2 - this.width) / 2.0F + var4;
         this.y = 12.0F - (1.0F - var6) * 18.0F + var5;
         float var7 = var6;
         float var8 = 5.5F * this.scale;
         GuiRenderUtil.blur(this.x, this.y, this.width, this.height, var8, 1.0F, 1.0F, this.Vk44fI(255, 255, 255, 255, var7));
         GuiRenderUtil.blur(this.x, this.y, this.width, this.height, var8, 1.0F, 1.0F, this.Vk44fI(0, 0, 0, 255, var6));
         float var9 = var6;
         boolean var10 = this.query.isEmpty() && !this.focused;
         String var11 = var10 ? "Search..." : this.query;
         int var12 = var10 ? this.Vk44fI(255, 255, 255, 255, var9) : this.Vk44fI(255, 255, 255, 245, var9);
         GuiRenderUtil.pushScissor(var1, this.x + 5.0F * this.scale, this.y, this.width - 25.0F * this.scale, this.height);

         try {
            if (this.selectedAll && this.focused && !this.query.isEmpty()) {
               float var13 = this.x + 8.0F * this.scale;
               float var14 = this.x + 10.0F * this.scale;
               float var15 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, this.query, 8.0F * this.scale);
               float var16 = Math.min(var14 + var15 + 4.0F * this.scale, this.x + this.width - 25.0F * this.scale);
               GuiRenderUtil.rect(
                  var13,
                  this.y + 53.0F * this.scale,
                  Math.max(0.0F, var16 - var13),
                  13.0F * this.scale,
                  2.0F * this.scale,
                  this.Vk44fI(155, 162, 176, 80, var9)
               );
            }

            GuiRenderUtil.text(FontFamily.SEMIBOLD, var11, this.x + 10.0F * this.scale, this.y + 6.0F * this.scale, 8.0F * this.scale, var12);
            this.Phtitcudi(var11, var6);
         } finally {
            GuiRenderUtil.popScissor(var1);
         }

         GuiRenderUtil.text(
            FontFamily.ICONS,
            "U",
            this.x + this.width - 20.0F * this.scale,
            this.y + 1.5F * this.scale,
            16.0F * this.scale,
            this.Vk44fI(255, 255, 255, 255, var6)
         );
         this.GoLJpWF(var1, var6);
      }
   }

   public void wyfRJpf3BtP() {
      String var1 = this.KqhMGqhN(this.query);
      if (!var1.equals(this.lastNormalizedQuery)) {
         this.lastNormalizedQuery = var1;
         this.visibleResults.clear();
         this.scoredResults.clear();
         if (!var1.isBlank()) {
            uwxDcxudgh var2 = SEM94wVxyfftRmvERT.getModules();
            if (var2 != null) {
               for (Module var4 : var2.getModules()) {
                  this.FcxrEz(this.scoredResults, var4, null, var1, var4.getName());

                  for (Setting var6 : var4.getSettings()) {
                     if (var6.isVisible()) {
                        this.FcxrEz(this.scoredResults, var4, var6.getName(), var1, var6.getName());
                     }
                  }
               }

               this.scoredResults.sort(RESULT_COMPARATOR);

               for (oi6gEBr8EuS var8 : this.scoredResults) {
                  if (this.visibleResults.size() == 7) {
                     break;
                  }

                  this.visibleResults.add(var8.result());
               }
            }
         }
      }
   }
}
