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


import java.util.List;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.lwjgl.glfw.GLFW;

@dtp3NYrM8Z
@VaQXV
public final class ConfigManagerScreen extends Screen {
   public static final FontFamily FONT = FontFamily.SF_PRO_SEMIBOLD;
   public final long openTime;
   public float pickerScroll;
   public static final FontFamily FONT_REG = FontFamily.SF_PRO_REGULAR;
   public boolean pickerOpen;
   public static final float OUTER_R = 128.0F;
   public static final int SLOT_COUNT = 8;
   public final BGQxgKlDWAZ9mTia bind;
   public static final float INNER_R = 42.0F;
   public int targetSlotForPicker;
   public final boolean wasHeldOnOpen;
   public int hoveredSlot = -1;
   public static final float ICON_SIZE = 36.0F;

   public ConfigManagerScreen(BGQxgKlDWAZ9mTia var1) {
      super(Text.literal("Emote Wheel"));
      this.pickerOpen = false;
      this.targetSlotForPicker = 0;
      this.pickerScroll = 0.0F;
      this.bind = var1;
      this.openTime = System.currentTimeMillis();
      MinecraftClient var2 = MinecraftClient.getInstance();
      this.wasHeldOnOpen = var2 != null && var2.getWindow() != null && HveOv4(var2.getWindow().getHandle(), var1);
      a6PEQWgORg.getInstance().loadAll();
      xj337zvDgI.getInstance().init();
      xl5NvoWTDXoeaeC.ensureDefaults();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.pickerOpen) {
         this.pickerScroll = Math.max(0.0F, this.pickerScroll - (float)var7 * 24.0F);
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   public boolean mjyfgKtHH(float var1, float var2, int var3) {
      float var4 = 360.0F;
      float var5 = 280.0F;
      float var6 = (this.width - var4) * 0.5F;
      float var7 = (this.height - var5) * 0.5F;
      if (!(var1 < var6) && !(var1 > var6 + var4) && !(var2 < var7) && !(var2 > var7 + var5)) {
         List var8 = xj337zvDgI.getInstance().listSorted();
         float var9 = var7 + 36.0F;
         float var10 = var5 - 48.0F;
         float var11 = 104.0F;
         float var12 = 48.0F;
         float var13 = 8.0F;
         byte var14 = 3;

         for (int var15 = 0; var15 < var8.size(); var15++) {
            float var16 = var6 + 14.0F + var15 % var14 * (var11 + var13);
            float var17 = var9 + var15 / var14 * (var12 + var13) - this.pickerScroll;
            if (var2 >= var9 && var2 <= var9 + var10 && var1 >= var16 && var1 <= var16 + var11 && var2 >= var17 && var2 <= var17 + var12) {
               xl5NvoWTDXoeaeC.setEmoteId(this.targetSlotForPicker, ((uETVm9trR2qX1)var8.get(var15)).id());
               this.pickerOpen = false;
               return true;
            }
         }

         return true;
      } else {
         this.pickerOpen = false;
         return true;
      }
   }

   public String DvkmMRf(int var1) {
      int var2 = xl5NvoWTDXoeaeC.getEmoteId(var1);
      uETVm9trR2qX1 var3 = xj337zvDgI.getInstance().getEmote(var2);
      return var3 != null ? bezcsTsUApC(var3.name()) : "Пустой слот — кликните";
   }

   public String vdHlPSAwizf(String var1, float var2, float var3) {
      var1 = bezcsTsUApC(var1);
      if (GuiRenderUtil.textWidth(FONT_REG, var1, var3) <= var2) {
         return var1;
      }

      String var4 = var1;

      while (var4.length() > 1 && GuiRenderUtil.textWidth(FONT_REG, var4 + "…", var3) > var2) {
         var4 = var4.substring(0, var4.length() - 1);
      }

      return var4 + "…";
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      GuiRenderUtil.beginFrame(var1);

      try {
         this.ZJREu2(var1, var2, var3);
      } finally {
         GuiRenderUtil.flush();
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (this.pickerOpen) {
         return this.mjyfgKtHH((float)var3, (float)var5, var7);
      }

      if (var7 == 0 && this.hoveredSlot >= 0) {
         int var8 = xl5NvoWTDXoeaeC.getEmoteId(this.hoveredSlot);
         if (var8 > 0 && xj337zvDgI.getInstance().getEmote(var8) != null) {
            this.Jyo87v1r(this.hoveredSlot);
            return true;
         } else {
            this.targetSlotForPicker = this.hoveredSlot;
            this.pickerOpen = true;
            this.pickerScroll = 0.0F;
            return true;
         }
      } else if (var7 == 1 && this.hoveredSlot >= 0) {
         this.targetSlotForPicker = this.hoveredSlot;
         this.pickerOpen = true;
         this.pickerScroll = 0.0F;
         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public boolean shouldPause() {
      return false;
   }

   public String fuEzHu(String var1) {
      var1 = bezcsTsUApC(var1);
      return var1.length() > 8 ? var1.substring(0, 7) + "…" : var1;
   }

   public static boolean HveOv4(long var0, BGQxgKlDWAZ9mTia var2) {
      if (var0 != 0L && var2 != null && var2.isBound()) {
         return switch (var2.getType()) {
            case KEYBOARD -> GLFW.glfwGetKey(var0, var2.getCode()) == 1;
            case MOUSE -> GLFW.glfwGetMouseButton(var0, var2.getCode()) == 1;
            case NONE -> false;
         };
      } else {
         return false;
      }
   }

   public static String bezcsTsUApC(String var0) {
      if (var0 == null) {
         return "";
      } else if (var0.startsWith("Эмоция - ")) {
         return var0.substring(9);
      } else {
         return var0.startsWith("Эмоция — ") ? var0.substring(9) : var0;
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 256) {
         if (this.pickerOpen) {
            this.pickerOpen = false;
            return true;
         } else {
            this.close();
            return true;
         }
      } else {
         return super.keyPressed(var1);
      }
   }

   public void tXsmkDo(int var1, int var2, float var3, int var4) {
      float var5 = 360.0F;
      float var6 = 280.0F;
      float var7 = (this.width - var5) * 0.5F;
      float var8 = (this.height - var6) * 0.5F;
      GuiRenderUtil.rect(var7, var8, var5, var6, 12.0F, ColorUtil.rgba(16, 17, 22, Math.round(245.0F * var3)));
      GuiRenderUtil.outline(var7, var8, var5, var6, 12.0F, 1.1F, ColorUtil.rgba(255, 255, 255, Math.round(28.0F * var3)));
      String var9 = "Слот #" + (this.targetSlotForPicker + 1) + " — выберите эмоцию";
      GuiRenderUtil.text(FONT, var9, var7 + 14.0F, var8 + 12.0F, 11.0F, ColorUtil.rgba(236, 238, 244, var4));
      String var10 = "ESC — назад";
      float var11 = GuiRenderUtil.textWidth(FONT_REG, var10, 8.0F);
      GuiRenderUtil.text(FONT_REG, var10, var7 + var5 - var11 - 14.0F, var8 + 14.0F, 8.0F, ColorUtil.rgba(130, 134, 146, var4));
      List var12 = xj337zvDgI.getInstance().listSorted();
      if (var12.isEmpty()) {
         String var27 = "Эмоции не загружены из assets/cataclysm/cosmetics/emote";
         float var28 = GuiRenderUtil.textWidth(FONT_REG, var27, 9.0F);
         GuiRenderUtil.text(FONT_REG, var27, var7 + (var5 - var28) * 0.5F, var8 + var6 * 0.5F, 9.0F, ColorUtil.rgba(140, 144, 156, var4));
      } else {
         float var13 = var8 + 36.0F;
         float var14 = var6 - 48.0F;
         float var15 = 104.0F;
         float var16 = 48.0F;
         float var17 = 8.0F;
         byte var18 = 3;
         int var19 = (var12.size() + var18 - 1) / var18;
         float var20 = Math.max(0.0F, var19 * var16 + Math.max(0, var19 - 1) * var17 - var14);
         this.pickerScroll = Math.min(this.pickerScroll, var20);
         GuiRenderUtil.pushScissor(null, var7 + 10.0F, var13, var5 - 20.0F, var14);

         for (int var21 = 0; var21 < var12.size(); var21++) {
            uETVm9trR2qX1 var22 = (uETVm9trR2qX1)var12.get(var21);
            float var23 = var7 + 14.0F + var21 % var18 * (var15 + var17);
            float var24 = var13 + var21 / var18 * (var16 + var17) - this.pickerScroll;
            if (!(var24 + var16 < var13) && !(var24 > var13 + var14)) {
               boolean var25 = var1 >= var23 && var1 <= var23 + var15 && var2 >= var24 && var2 <= var24 + var16;
               GuiRenderUtil.rect(
                  var23,
                  var24,
                  var15,
                  var16,
                  8.0F,
                  var25 ? ColorUtil.rgba(42, 48, 64, Math.round(235.0F * var3)) : ColorUtil.rgba(26, 28, 36, Math.round(220.0F * var3))
               );
               GuiRenderUtil.outline(
                  var23,
                  var24,
                  var15,
                  var16,
                  8.0F,
                  0.9F,
                  var25 ? ColorUtil.rgba(110, 150, 255, var4) : ColorUtil.rgba(255, 255, 255, Math.round(16.0F * var3))
               );
               if (var22.icon() != null) {
                  GuiRenderUtil.image(var22.icon().toString(), var23 + 6.0F, var24 + 6.0F, 36.0F, 36.0F, 6.0F, ColorUtil.rgba(255, 255, 255, var4));
               }

               String var26 = this.vdHlPSAwizf(var22.name(), var15 - 50.0F, 7.5F);
               GuiRenderUtil.text(FONT_REG, var26, var23 + 48.0F, var24 + 18.0F, 7.5F, ColorUtil.rgba(220, 224, 232, var4));
            }
         }

         GuiRenderUtil.popScissor(null);
      }
   }

   public void ZJREu2(DrawContext var1, int var2, int var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      float var5 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.openTime) / 140.0F);
      float var6 = var5;
      int var7 = Math.round(255.0F * var6);
      GuiRenderUtil.rect(0.0F, 0.0F, this.width, this.height, 0.0F, ColorUtil.rgba(6, 7, 10, Math.round(150.0F * var6)));
      if (this.pickerOpen) {
         this.tXsmkDo(var2, var3, var6, var7);
      } else {
         float var8 = this.width * 0.5F;
         float var9 = this.height * 0.5F;
         float var10 = 0.86F + 0.14F * var5;
         float var11 = var2 - var8;
         float var12 = var3 - var9;
         float var13 = (float)Math.hypot(var11, var12);
         if (var13 >= 23.1F && var13 <= 146.0F) {
            double var14 = Math.toDegrees(Math.atan2(var12, var11)) + 90.0;
            if (var14 < 0.0) {
               var14 += 360.0;
            }

            this.hoveredSlot = (int)Math.floor(var14 / 45.0) % 8;
            if (this.hoveredSlot < 0) {
               this.hoveredSlot += 8;
            }
         } else {
            this.hoveredSlot = -1;
         }

         if (this.wasHeldOnOpen && this.bind != null && this.bind.isBound() && var4.getWindow() != null) {
            boolean var39 = HveOv4(var4.getWindow().getHandle(), this.bind);
            if (!var39 && var5 >= 0.15F) {
               this.Jyo87v1r(this.hoveredSlot);
               return;
            }
         }

         float var40 = 128.0F * var10 + 10.0F;
         GuiRenderUtil.rect(var8 - var40, var9 - var40, var40 * 2.0F, var40 * 2.0F, var40, ColorUtil.rgba(18, 20, 26, Math.round(210.0F * var6)));
         GuiRenderUtil.outline(var8 - var40, var9 - var40, var40 * 2.0F, var40 * 2.0F, var40, 1.2F, ColorUtil.rgba(255, 255, 255, Math.round(22.0F * var6)));
         float var15 = 42.0F * var10;
         GuiRenderUtil.rect(var8 - var15, var9 - var15, var15 * 2.0F, var15 * 2.0F, var15, ColorUtil.rgba(12, 13, 18, Math.round(230.0F * var6)));
         GuiRenderUtil.outline(var8 - var15, var9 - var15, var15 * 2.0F, var15 * 2.0F, var15, 1.0F, ColorUtil.rgba(255, 255, 255, Math.round(28.0F * var6)));
         int var16 = ColorUtil.rgba(236, 238, 244, var7);
         int var17 = ColorUtil.rgba(140, 144, 156, var7);
         int var18 = ColorUtil.rgba(110, 150, 255, var7);
         String var19 = "Эмоции";
         float var20 = GuiRenderUtil.textWidth(FONT, var19, 11.0F);
         GuiRenderUtil.text(FONT, var19, var8 - var20 * 0.5F, var9 - 10.0F, 11.0F, var16);
         String var21 = this.hoveredSlot >= 0
            ? this.DvkmMRf(this.hoveredSlot)
            : (
               this.wasHeldOnOpen
                  ? "Отпустите для запуска"
                  : "Выберите слот"
            );
         float var22 = 8.0F;
         float var23 = GuiRenderUtil.textWidth(FONT_REG, var21, var22);
         GuiRenderUtil.text(FONT_REG, var21, var8 - var23 * 0.5F, var9 + 6.0F, var22, this.hoveredSlot >= 0 ? var18 : var17);
         float var24 = 85.0F * var10;

         for (int var25 = 0; var25 < 8; var25++) {
            double var26 = Math.toRadians((var25 + 0.5) * 45.0 - 90.0);
            float var28 = var8 + (float)Math.cos(var26) * var24 - 18.0F;
            float var29 = var9 + (float)Math.sin(var26) * var24 - 18.0F;
            boolean var30 = var25 == this.hoveredSlot;
            int var31 = xl5NvoWTDXoeaeC.getEmoteId(var25);
            uETVm9trR2qX1 var32 = xj337zvDgI.getInstance().getEmote(var31);
            float var33 = 36.0F + (var30 ? 8.0F : 0.0F);
            float var34 = var28 - (var33 - 36.0F) * 0.5F;
            float var35 = var29 - (var33 - 36.0F) * 0.5F;
            int var36 = var30 ? ColorUtil.rgba(42, 48, 64, Math.round(240.0F * var6)) : ColorUtil.rgba(24, 26, 34, Math.round(220.0F * var6));
            GuiRenderUtil.rect(var34, var35, var33, var33, 12.0F, var36);
            GuiRenderUtil.outline(
               var34, var35, var33, var33, 12.0F, var30 ? 1.4F : 0.9F, var30 ? var18 : ColorUtil.rgba(255, 255, 255, Math.round(18.0F * var6))
            );
            if (var32 != null && var32.icon() != null) {
               float var44 = var30 ? 8.0F : 6.0F;
               GuiRenderUtil.image(
                  var32.icon().toString(),
                  var34 + var44,
                  var35 + var44,
                  var33 - var44 * 2.0F,
                  var33 - var44 * 2.0F,
                  8.0F,
                  ColorUtil.rgba(255, 255, 255, var7)
               );
            } else if (var32 != null) {
               String var37 = this.fuEzHu(var32.name());
               float var38 = GuiRenderUtil.textWidth(FONT_REG, var37, 7.5F);
               GuiRenderUtil.text(FONT_REG, var37, var34 + (var33 - var38) * 0.5F, var35 + var33 * 0.5F - 4.0F, 7.5F, var16);
            } else {
               String var43 = "+";
               float var45 = GuiRenderUtil.textWidth(FONT, var43, 16.0F);
               GuiRenderUtil.text(FONT, var43, var34 + (var33 - var45) * 0.5F, var35 + var33 * 0.5F - 9.0F, 16.0F, var30 ? var18 : var17);
            }
         }

         String var41 = "ПКМ — назначить   ·   ЛКМ — играть / выбрать";
         float var42 = GuiRenderUtil.textWidth(FONT_REG, var41, 8.0F);
         GuiRenderUtil.text(FONT_REG, var41, var8 - var42 * 0.5F, var9 + 128.0F * var10 + 22.0F, 8.0F, var17);
      }
   }

   public void Jyo87v1r(int var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var1 >= 0 && var2.player != null) {
         int var3 = xl5NvoWTDXoeaeC.getEmoteId(var1);
         if (var3 > 0) {
            xj337zvDgI.getInstance().playEmote(var2.player, var3);
         }
      }

      this.close();
   }
}
