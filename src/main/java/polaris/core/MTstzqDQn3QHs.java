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
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

@VaQXV
public final class MTstzqDQn3QHs {
   public float alphaW;
   public static final MTstzqDQn3QHs INSTANCE = new MTstzqDQn3QHs();
   private static final int[] HUE_COLORS = oTeQ4Fyj();
   public float svSize;
   public final jodMFxaV2CR animation;
   public float alphaValue;
   public ListSetting currentSetting;
   public boolean open;
   public float dragOffX;
   public float hueX;
   public float previewH;
   public float dragOffY;
   public float alphaY;
   public float svY;
   public float hexH;
   public boolean draggingWindow;
   public float hexW;
   public boolean hasClamp;
   public float clampMaxX;
   public float previewW;
   public float hue;
   public float saturation = 1.0F;
   public float alphaH;
   public float y;
   public float x;
   public boolean editingHex;
   public float hexX;
   public float previewX;
   public float hueH;
   public float hueY;
   public static final float HEIGHT = 142.0F;
   public float alphaX;
   public float clampMaxY;
   public float clampMinX;
   public int dragTarget;
   public float clampMinY;
   public float previewY;
   public float svX;
   public float brightness = 1.0F;
   public float hexY;
   public float hueW;
   public static final float WIDTH = 132.0F;
   public String hexText;

   public MTstzqDQn3QHs() {
      this.alphaValue = 1.0F;
      this.hexText = "";
      this.animation = new jodMFxaV2CR(180L);
   }

   public void zjuicoPNLs4X(float var1) {
      int var2 = this.RZT4Vu6eQ();
      int var3 = ColorUtil.getRed(var2);
      int var4 = ColorUtil.getGreen(var2);
      int var5 = ColorUtil.getBlue(var2);
      GuiRenderUtil.rect(
         this.alphaX,
         this.alphaY,
         this.alphaW,
         this.alphaH,
         2.0F,
         ColorUtil.rgba(var3, var4, var5, 0),
         ColorUtil.rgba(var3, var4, var5, Math.round(255.0F * var1)),
         ColorUtil.rgba(var3, var4, var5, Math.round(255.0F * var1)),
         ColorUtil.rgba(var3, var4, var5, 0)
      );
      float var6 = this.alphaY + (1.0F - this.alphaValue) * this.alphaH;
      GuiRenderUtil.rect(this.alphaX - 1.5F, var6 - 1.2F, this.alphaW + 3.0F, 2.4F, 1.0F, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var1)));
   }

   public boolean isOpen() {
      return this.open || this.animation.getProgress() > 0.01F;
   }

   public void WdKUFGXhYZ() {
      if (this.currentSetting != null) {
         int var1 = this.RZT4Vu6eQ();
         this.currentSetting.setSyncTheme(false);
         Color var2 = new Color(ColorUtil.getRed(var1), ColorUtil.getGreen(var1), ColorUtil.getBlue(var1), Math.round(this.alphaValue * 255.0F));
         this.currentSetting.setValue(var2);
         ntMAruAUkOyTmO.pushRecent(var2.getRGB());
      }
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.isOpen() && var5 == 0) {
         float var6 = (float)var1;
         float var7 = (float)var3;
         this.ScBPAEN5b();
         if (var6 >= this.x + 132.0F - 18.0F && var6 <= this.x + 132.0F && var7 >= this.y && var7 <= this.y + 20.0F) {
            this.close();
            return true;
         }

         if (var6 >= this.svX && var6 <= this.svX + this.svSize && var7 >= this.svY && var7 <= this.svY + this.svSize) {
            this.dragTarget = 1;
            this.D2SpwnHUxpvs(var6, var7);
            return true;
         }

         if (var6 >= this.hueX && var6 <= this.hueX + this.hueW && var7 >= this.hueY && var7 <= this.hueY + this.hueH) {
            this.dragTarget = 2;
            this.dL3QyrTT(var7);
            return true;
         }

         if (var6 >= this.alphaX && var6 <= this.alphaX + this.alphaW && var7 >= this.alphaY && var7 <= this.alphaY + this.alphaH) {
            this.dragTarget = 3;
            this.dJnEIWW4W5h(var7);
            return true;
         }

         if (var6 >= this.hexX && var6 <= this.hexX + this.hexW && var7 >= this.hexY && var7 <= this.hexY + this.hexH) {
            this.editingHex = true;
            this.hexText = String.format("%06X", this.RZT4Vu6eQ() & 16777215);
            return true;
         }

         if (this.editingHex) {
            this.HBqUCuhnK();
            this.editingHex = false;
         }

         if (var6 >= this.x && var6 <= this.x + 132.0F && var7 >= this.y && var7 <= this.y + 142.0F) {
            if (var7 <= this.y + 20.0F) {
               this.draggingWindow = true;
               this.dragOffX = var6 - this.x;
               this.dragOffY = var7 - this.y;
            }

            return true;
         } else {
            this.close();
            return false;
         }
      } else {
         return false;
      }
   }

   public void dL3QyrTT(float var1) {
      this.hue = GtgaZP((var1 - this.hueY) / this.hueH, 0.0F, 1.0F);
      this.WdKUFGXhYZ();
   }

   public void YAKvXSda(float var1) {
      int var2 = this.RZT4Vu6eQ();
      int var3 = ColorUtil.rgba(ColorUtil.getRed(var2), ColorUtil.getGreen(var2), ColorUtil.getBlue(var2), Math.round(this.alphaValue * 255.0F * var1));
      GuiRenderUtil.rect(this.previewX, this.previewY, this.previewW, this.previewH, 4.0F, var3);
      GuiRenderUtil.outline(this.previewX, this.previewY, this.previewW, this.previewH, 4.0F, 0.6F, ColorUtil.rgba(255, 255, 255, Math.round(40.0F * var1)));
   }

   public void setClampBounds(float var1, float var2, float var3, float var4) {
      this.clampMinX = var1;
      this.clampMinY = var2;
      this.clampMaxX = var3;
      this.clampMaxY = var4;
      this.hasClamp = true;
      this.kYfSvR();
   }

   public void clearClamp() {
      this.hasClamp = false;
   }

   public void render(DrawContext var1, int var2, int var3) {
      float var4 = this.animation.getProgress();
      if (!(var4 <= 0.005F)) {
         if (this.open) {
            this.animation.show();
         }

         if (this.dragTarget != 0 || this.draggingWindow) {
            long var5 = GLFW.glfwGetCurrentContext();
            if (var5 == 0L || GLFW.glfwGetMouseButton(var5, 0) != 1) {
               this.dragTarget = 0;
               this.draggingWindow = false;
            } else if (this.draggingWindow) {
               this.x = var2 - this.dragOffX;
               this.y = var3 - this.dragOffY;
               this.kYfSvR();
            } else if (this.dragTarget == 1) {
               this.D2SpwnHUxpvs(var2, var3);
            } else if (this.dragTarget == 2) {
               this.dL3QyrTT(var3);
            } else if (this.dragTarget == 3) {
               this.dJnEIWW4W5h(var3);
            }
         }

         this.ScBPAEN5b();
         int var8 = Math.round(255.0F * var4);
         int var6 = ColorUtil.rgba(12, 13, 18, Math.round(240.0F * var4));
         int var7 = NumberSetting.themeAccent;
         GuiRenderUtil.rect(this.x, this.y, 132.0F, 142.0F, 7.0F, var6);
         GuiRenderUtil.outline(this.x, this.y, 132.0F, 142.0F, 7.0F, 0.65F, ColorUtil.rgba(255, 255, 255, Math.round(24.0F * var4)));
         GuiRenderUtil.rect(this.x, this.y, 132.0F, 17.0F, 7.0F, 7.0F, 0.0F, 0.0F, ColorUtil.rgba(255, 255, 255, Math.round(7.0F * var4)));
         GuiRenderUtil.text(
            FontFamily.INTER_SEMI, "Color", this.x + 7.0F, this.y + 4.5F, 8.0F, ColorUtil.rgba(220, 222, 230, var8)
         );
         GuiRenderUtil.text(FontFamily.INTER_MEDIUM, "x", this.x + 132.0F - 12.0F, this.y + 4.0F, 8.0F, ColorUtil.rgba(200, 90, 90, var8));
         this.F4wxIGttG(var4);
         this.HRSdbA(var4);
         this.zjuicoPNLs4X(var4);
         this.LmEMIe4q(var8);
         this.YAKvXSda(var4);
         GuiRenderUtil.rect(this.x + 7.0F, this.y + 16.0F, 22.0F, 1.1F, 0.5F, ColorUtil.withAlpha(var7, Math.round(200.0F * var4)));
      }
   }

   public boolean charTyped(char var1, int var2) {
      if (this.editingHex && this.hexText.length() < 6) {
         String var3 = String.valueOf(var1).toUpperCase();
         if (var3.matches("[0-9A-F]")) {
            this.hexText = this.hexText + var3;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public int RZT4Vu6eQ() {
      return Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
   }

   public void LmEMIe4q(int var1) {
      GuiRenderUtil.rect(this.hexX, this.hexY, this.hexW, this.hexH, 4.0F, ColorUtil.rgba(255, 255, 255, Math.round(10.0F * (var1 / 255.0F))));
      GuiRenderUtil.outline(
         this.hexX,
         this.hexY,
         this.hexW,
         this.hexH,
         4.0F,
         0.6F,
         this.editingHex ? ColorUtil.withAlpha(NumberSetting.themeAccent, var1) : ColorUtil.rgba(255, 255, 255, Math.round(40.0F * (var1 / 255.0F)))
      );
      String var2 = this.editingHex ? "#" + this.hexText : String.format("#%06X", this.RZT4Vu6eQ() & 16777215);
      GuiRenderUtil.text(FontFamily.INTER_MEDIUM, var2, this.hexX + 5.0F, this.hexY + (this.hexH - 8.5F) * 0.5F, 8.5F, ColorUtil.rgba(210, 212, 220, var1));
   }

   public void ScBPAEN5b() {
      float var1 = 7.0F;
      float var2 = 18.0F;
      this.svSize = 84.0F;
      this.svX = this.x + var1;
      this.svY = this.y + var2 + 3.0F;
      float var3 = 7.0F;
      float var4 = 4.0F;
      this.hueX = this.svX + this.svSize + var4;
      this.hueY = this.svY;
      this.hueW = var3;
      this.hueH = this.svSize;
      this.alphaX = this.hueX + this.hueW + var4;
      this.alphaY = this.svY;
      this.alphaW = var3;
      this.alphaH = this.svSize;
      float var5 = this.svY + this.svSize + 6.0F;
      this.hexX = this.svX;
      this.hexY = var5;
      this.hexW = 62.0F;
      this.hexH = 16.0F;
      this.previewX = this.hexX + this.hexW + 5.0F;
      this.previewY = var5;
      this.previewW = 132.0F - var1 * 2.0F - this.hexW - 5.0F;
      this.previewH = 16.0F;
   }

   public void F4wxIGttG(float var1) {
      int var2 = Color.HSBtoRGB(this.hue, 1.0F, 1.0F);
      int var3 = Math.round(255.0F * var1);
      int var4 = ColorUtil.getRed(var2);
      int var5 = ColorUtil.getGreen(var2);
      int var6 = ColorUtil.getBlue(var2);
      GuiRenderUtil.rect(
         this.svX,
         this.svY,
         this.svSize,
         this.svSize,
         5.0F,
         ColorUtil.rgba(255, 255, 255, var3),
         ColorUtil.rgba(var4, var5, var6, var3),
         ColorUtil.rgba(var4, var5, var6, var3),
         ColorUtil.rgba(255, 255, 255, var3)
      );
      GuiRenderUtil.rect(this.svX, this.svY, this.svSize, this.svSize, 5.0F, 0, 0, ColorUtil.rgba(0, 0, 0, var3), ColorUtil.rgba(0, 0, 0, var3));
      float var7 = this.svX + this.saturation * this.svSize;
      float var8 = this.svY + (1.0F - this.brightness) * this.svSize;
      GuiRenderUtil.outline(var7 - 3.0F, var8 - 3.0F, 6.0F, 6.0F, 3.0F, 1.0F, ColorUtil.rgba(255, 255, 255, Math.round(240.0F * var1)));
      GuiRenderUtil.rect(var7 - 1.5F, var8 - 1.5F, 3.0F, 3.0F, 1.5F, ColorUtil.rgba(20, 22, 28, Math.round(200.0F * var1)));
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.editingHex) {
         if (var1 == 256 && this.isOpen()) {
            this.close();
            return true;
         } else {
            return false;
         }
      } else if (var1 == 257 || var1 == 256) {
         this.HBqUCuhnK();
         this.editingHex = false;
         return true;
      } else if (var1 == 259 && !this.hexText.isEmpty()) {
         this.hexText = this.hexText.substring(0, this.hexText.length() - 1);
         return true;
      } else {
         return false;
      }
   }

   public void YoiD8D(Color var1) {
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.hue = var2[0];
      this.saturation = var2[1];
      this.brightness = var2[2];
      this.alphaValue = var1.getAlpha() / 255.0F;
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      if (var5 != 0) {
         return false;
      } else {
         this.draggingWindow = false;
         if (this.dragTarget != 0) {
            this.dragTarget = 0;
            return true;
         } else {
            return false;
         }
      }
   }

   public void open(ListSetting var1, float var2, float var3) {
      this.currentSetting = var1;
      this.x = var2;
      this.y = var3;
      this.YoiD8D(var1.getRawValue());
      this.open = true;
      this.animation.show();
      this.editingHex = false;
      this.kYfSvR();
   }

   public void HRSdbA(float var1) {
      float var2 = this.hueH / (HUE_COLORS.length - 1);
      int var3 = Math.round(255.0F * var1);

      for (int var4 = 0; var4 < HUE_COLORS.length - 1; var4++) {
         int var5 = HUE_COLORS[var4];
         int var6 = HUE_COLORS[var4 + 1];
         float var7 = this.hueY + var4 * var2;
         GuiRenderUtil.rect(
            this.hueX,
            var7,
            this.hueW,
            var2 + 0.6F,
            0.0F,
            ColorUtil.rgba(ColorUtil.getRed(var5), ColorUtil.getGreen(var5), ColorUtil.getBlue(var5), var3),
            ColorUtil.rgba(ColorUtil.getRed(var5), ColorUtil.getGreen(var5), ColorUtil.getBlue(var5), var3),
            ColorUtil.rgba(ColorUtil.getRed(var6), ColorUtil.getGreen(var6), ColorUtil.getBlue(var6), var3),
            ColorUtil.rgba(ColorUtil.getRed(var6), ColorUtil.getGreen(var6), ColorUtil.getBlue(var6), var3)
         );
      }

      float var8 = this.hueY + this.hue * this.hueH;
      GuiRenderUtil.rect(this.hueX - 1.5F, var8 - 1.2F, this.hueW + 3.0F, 2.4F, 1.0F, ColorUtil.rgba(255, 255, 255, Math.round(255.0F * var1)));
   }

   public static MTstzqDQn3QHs get() {
      return INSTANCE;
   }

   public void dJnEIWW4W5h(float var1) {
      this.alphaValue = 1.0F - GtgaZP((var1 - this.alphaY) / this.alphaH, 0.0F, 1.0F);
      this.WdKUFGXhYZ();
   }

   public static float GtgaZP(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static int[] oTeQ4Fyj() {
      return new int[]{
         Color.HSBtoRGB(0.0F, 1.0F, 1.0F),
         Color.HSBtoRGB(0.16666667F, 1.0F, 1.0F),
         Color.HSBtoRGB(0.33333334F, 1.0F, 1.0F),
         Color.HSBtoRGB(0.5F, 1.0F, 1.0F),
         Color.HSBtoRGB(0.6666667F, 1.0F, 1.0F),
         Color.HSBtoRGB(0.8333333F, 1.0F, 1.0F),
         Color.HSBtoRGB(1.0F, 1.0F, 1.0F)
      };
   }

   public void close() {
      if (this.open) {
         this.open = false;
         this.animation.hide();
      }

      this.draggingWindow = false;
      this.dragTarget = 0;
      this.editingHex = false;
   }

   public void D2SpwnHUxpvs(float var1, float var2) {
      this.saturation = GtgaZP((var1 - this.svX) / this.svSize, 0.0F, 1.0F);
      this.brightness = 1.0F - GtgaZP((var2 - this.svY) / this.svSize, 0.0F, 1.0F);
      this.WdKUFGXhYZ();
   }

   public void HBqUCuhnK() {
      try {
         String var1 = this.hexText.replace("#", "");
         if (var1.isEmpty()) {
            return;
         }

         int var2 = Integer.parseInt(var1, 16);
         Color var3 = new Color(var2);
         float[] var4 = Color.RGBtoHSB(var3.getRed(), var3.getGreen(), var3.getBlue(), null);
         this.hue = var4[0];
         this.saturation = var4[1];
         this.brightness = var4[2];
         this.WdKUFGXhYZ();
      } catch (NumberFormatException var5) {
      }

      this.hexText = "";
   }

   public void kYfSvR() {
      if (this.hasClamp) {
         if (this.x + 132.0F > this.clampMaxX) {
            this.x = this.clampMaxX - 132.0F;
         }

         if (this.y + 142.0F > this.clampMaxY) {
            this.y = this.clampMaxY - 142.0F;
         }

         if (this.x < this.clampMinX) {
            this.x = this.clampMinX;
         }

         if (this.y < this.clampMinY) {
            this.y = this.clampMinY;
         }
      }
   }
}
