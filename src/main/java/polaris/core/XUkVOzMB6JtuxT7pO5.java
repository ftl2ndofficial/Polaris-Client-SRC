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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

@Ml5nP
@esYAbDw
public final class XUkVOzMB6JtuxT7pO5 {
   public float moduleClipHeight;
   public BindSetting listeningBind;
   public float visualAlpha = 1.0F;
   public ListSetting activeColor;
   public float moduleClipWidth;
   public StringSetting draggingSlider;
   public float moduleClipY;
   public float moduleClipX;
   public ListSetting draggingColor;
   public GroupSetting focusedText;
   public int draggingColorPart;

   public float lerp(float var1, float var2, float var3) {
      return Math.abs(var2 - var1) < 0.001F ? var2 : var1 + (var2 - var1) * this.clamp(var3, 0.0F, 1.0F);
   }

   public String getClipboard() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.getWindow() != null) {
         String var2 = GLFW.glfwGetClipboardString(var1.getWindow().getHandle());
         return var2 == null ? "" : var2;
      } else {
         return "";
      }
   }

   public int multiplyAlpha(int var1, float var2) {
      return new Color(red(var1), green(var1), blue(var1), this.clampInt(Math.round((var1 >>> 24 & 0xFF) * this.clamp(var2, 0.0F, 1.0F)))).getRGB();
   }

   public boolean inside(double var1, double var3, float var5, float var6, float var7, float var8) {
      return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
   }

   public static int red(int var0) {
      return var0 >>> 16 & 0xFF;
   }

   public void setVisualAlpha(float var1) {
      this.visualAlpha = this.clamp(var1, 0.0F, 1.0F);
   }

   public int withAlpha(Color var1, float var2) {
      return new Color(
            var1.getRed(), var1.getGreen(), var1.getBlue(), this.clampInt(Math.round(var1.getAlpha() * this.clamp(var2, 0.0F, 1.0F) * this.visualAlpha))
         )
         .getRGB();
   }

   public void renderClippedText(DrawContext var1, FontFamily var2, String var3, float var4, float var5, float var6, float var7, int var8) {
      GuiRenderUtil.pushScissor(var1, var4, var5 - 2.0F, var6, var7 + 6.0F);
      GuiRenderUtil.text(var2, var3 == null ? "" : var3, var4, var5, var7, this.multiplyAlpha(var8, this.visualAlpha));
      GuiRenderUtil.popScissor(var1);
   }

   public void renderWrappedText(DrawContext var1, FontFamily var2, List<String> var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      for (int var10 = 0; var10 < var3.size(); var10++) {
         this.renderClippedText(var1, var2, (String)var3.get(var10), var4, var5 + var8 * var10, var6, var7, var9);
      }
   }

   public void setClipboard(String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.getWindow() != null) {
         GLFW.glfwSetClipboardString(var2.getWindow().getHandle(), var1 == null ? "" : var1);
      }
   }

   public float visualAlpha() {
      return this.visualAlpha;
   }

   public int color(int var1, int var2, int var3, int var4) {
      return new Color(var1, var2, var3, this.clampInt(Math.round(var4 * this.visualAlpha))).getRGB();
   }

   public float clamp(float var1, float var2, float var3) {
      return Math.max(var2, Math.min(var3, var1));
   }

   public static int blue(int var0) {
      return var0 & 0xFF;
   }

   public String FjkBILFZUC(FontFamily var1, String var2, float var3, float var4) {
      if (var2 != null && !var2.isEmpty()) {
         StringBuilder var5 = new StringBuilder();

         for (int var6 = 0; var6 < var2.length(); var6++) {
            String var7 = "" + var5 + var2.charAt(var6);
            if (GuiRenderUtil.textWidth(var1, var7, var3) > var4 && !var5.isEmpty()) {
               break;
            }

            var5.append(var2.charAt(var6));
         }

         return var5.toString();
      } else {
         return "";
      }
   }

   public List<String> wrapText(FontFamily var1, String var2, float var3, float var4, int var5) {
      ArrayList var6 = new ArrayList();
      if (var2 != null && !var2.isBlank() && !(var4 <= 0.0F) && var5 > 0) {
         String[] var7 = var2.trim().split("\\s+");
         StringBuilder var8 = new StringBuilder();
         int var9 = 0;

         while (var9 < var7.length && var6.size() < var5) {
            String var10 = var7[var9++];
            String var11 = var8.isEmpty() ? var10 : var8 + " " + var10;
            if (GuiRenderUtil.textWidth(var1, var11, var3) <= var4) {
               var8.setLength(0);
               var8.append(var11);
            } else if (!var8.isEmpty()) {
               var6.add(var8.toString());
               var8.setLength(0);
               var9--;
            } else {
               var6.add(this.FjkBILFZUC(var1, var10, var3, var4));
            }
         }

         if (!var8.isEmpty() && var6.size() < var5) {
            var6.add(var8.toString());
         }

         return var6;
      } else {
         return var6;
      }
   }

   public static int green(int var0) {
      return var0 >>> 8 & 0xFF;
   }

   public int clampInt(int var1) {
      return Math.max(0, Math.min(255, var1));
   }
}
