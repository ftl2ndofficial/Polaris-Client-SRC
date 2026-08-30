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


import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;

@Ml5nP
@dtp3NYrM8Z
@esYAbDw
public class Md81ZRLWHP9kDaA8 extends Screen {
   public static final float OUTER_RADIUS_FACTOR = 0.23F;
   public final ItemStack[] lastStacks;
   public static final float OUTLINE_THICKNESS = 0.9F;
   public final AutoswapModule autoSwap;
   public static final float SECTOR_DEGREE = 118.0F;
   public static final String CHANGE_ITEM_HINT = "ПКМ - изменить предмет";
   private final yUTjCxmQAgd[] iconRects = new yUTjCxmQAgd[3];
   public static final float SECTOR_GAP = 2.0F;
   public static final float HOVER_PUSH = 8.0F;
   public static final float SECTOR_SIZE = 120.0F;
   public static final int ICON_SIZE = 16;
   public static final float INNER_RADIUS_FACTOR = 0.6F;
   public static final float HOVER_EXPAND = 4.0F;
   public int hoveredSector;

   public Md81ZRLWHP9kDaA8(AutoswapModule var1) {
      super(Text.empty());
      this.lastStacks = new ItemStack[3];
      this.hoveredSector = -1;
      this.autoSwap = var1;
   }

   public boolean FERLFG(float var1, float var2, float var3) {
      return var2 <= var3 ? var1 >= var2 && var1 <= var3 : var1 >= var2 || var1 <= var3;
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(null);
      }
   }

   public boolean shouldCloseOnEsc() {
      return true;
   }

   public boolean shouldPause() {
      return false;
   }

   public int nMuTB0yA(double var1, double var3, float var5, float var6, float var7, float var8) {
      float var9 = (float)var1 - var5;
      float var10 = (float)var3 - var6;
      float var11 = var9 * var9 + var10 * var10;
      float var12 = Math.max(0.0F, var7 - 8.0F);
      float var13 = var8 + 8.0F + 4.0F + 8.0F;
      if (!(var11 < var12 * var12) && !(var11 > var13 * var13)) {
         float var14 = this.SYVavpm((float)Math.toDegrees(Math.atan2(var10, var9)));

         for (int var15 = 0; var15 < 3; var15++) {
            float var16 = this.SYVavpm(this.StWXqZh(var15));
            float var17 = this.SYVavpm(var16 - 59.0F);
            float var18 = this.SYVavpm(var16 + 59.0F);
            if (this.FERLFG(var14, var17, var18)) {
               return var15;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public void applyBlur(DrawContext var1) {
   }

   public int sLEbWf9(int var1, int var2, float var3) {
      int var4 = MathHelper.lerp(var3, var1 >>> 24 & 0xFF, var2 >>> 24 & 0xFF);
      int var5 = MathHelper.lerp(var3, var1 >>> 16 & 0xFF, var2 >>> 16 & 0xFF);
      int var6 = MathHelper.lerp(var3, var1 >>> 8 & 0xFF, var2 >>> 8 & 0xFF);
      int var7 = MathHelper.lerp(var3, var1 & 0xFF, var2 & 0xFF);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   public float SYVavpm(float var1) {
      float var2 = var1 % 360.0F;
      return var2 < 0.0F ? var2 + 360.0F : var2;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 256) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      int var3 = this.ezmRMVCmwQ(var1.x(), var1.y());
      if (var3 == -1) {
         return super.mouseClicked(var1, var2);
      }

      if (var1.button() == 1) {
         this.close();
         this.autoSwap.startSelectingItem(var3);
         return true;
      }

      if (var1.button() == 0) {
         ItemStack var4 = this.lastStacks[var3] == null ? ItemStack.EMPTY : this.lastStacks[var3];
         this.close();
         if (!var4.isEmpty()) {
            this.autoSwap.startSwapToItemStack(var4);
         }

         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public int ezmRMVCmwQ(double var1, double var3) {
      for (int var5 = 0; var5 < this.iconRects.length; var5++) {
         yUTjCxmQAgd var6 = this.iconRects[var5];
         if (var6 != null && var6.fT5oLXrnWB(var1, var3)) {
            return var5;
         }
      }

      return this.hoveredSector;
   }

   public float StWXqZh(int var1) {
      return -90.0F + var1 * 120.0F;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      GuiRenderUtil.beginFrame(var1);
      hZGBvzNjAA4.beginFrame(var1);
      var1.fill(0, 0, this.width, this.height, 336070664);
      float var5 = this.width / 2.0F;
      float var6 = this.height / 2.0F;
      float var7 = Math.min(this.width, this.height) * 0.23F;
      float var8 = var7 * 0.6F;
      float var9 = (var7 + var8) * 0.5F;
      this.hoveredSector = this.nMuTB0yA(var2, var3, var5, var6, var8, var7);

      for (int var10 = 0; var10 < 3; var10++) {
         this.lastStacks[var10] = ItemStack.EMPTY;
         this.iconRects[var10] = null;
         ItemStack var11 = this.autoSwap.getWheelSlotStack(var10);
         this.lastStacks[var10] = var11;
         float var12 = this.StWXqZh(var10);
         double var13 = Math.toRadians(var12);
         float var15 = var10 == this.hoveredSector ? 1.0F : 0.0F;
         float var16 = 8.0F * var15;
         float var17 = 4.0F * var15;
         float var18 = var5 + (float)Math.cos(var13) * var16;
         float var19 = var6 + (float)Math.sin(var13) * var16;
         float var20 = var7 + var17;
         float var21 = var8;
         float var22 = var20 - var21;
         float var23 = GuiRenderUtil.guiToFixed(var18 - var20);
         float var24 = GuiRenderUtil.guiToFixed(var19 - var20);
         float var25 = GuiRenderUtil.guiToFixed(var20 * 2.0F);
         float var26 = GuiRenderUtil.guiToFixed(var22);
         int var27 = this.sLEbWf9(1871613582, -1428563495, var15);
         int var28 = this.sLEbWf9(-1866942280, -722144012, var15);
         GuiRenderUtil.arc(var23, var24, var25, var26, 118.0F, var12, var27);
         GuiRenderUtil.arcOutline(var23, var24, var25, var26, 118.0F, var12, GuiRenderUtil.guiToFixed(0.9F), 0, var28);
         float var29 = var18 + (float)Math.cos(var13) * var9;
         float var30 = var19 + (float)Math.sin(var13) * var9;
         yUTjCxmQAgd var31 = new yUTjCxmQAgd(MathHelper.floor(var29 - 8.0F), MathHelper.floor(var30 - 8.0F), 16, 16);
         this.iconRects[var10] = var31;
         if (!var11.isEmpty()) {
            hZGBvzNjAA4.item(
               var11,
               GuiRenderUtil.guiToFixed(var29 - 8.0F),
               GuiRenderUtil.guiToFixed(var30 - 8.0F),
               GuiRenderUtil.guiToFixed(16.0F),
               cpvUlEyKyAsTTX.noDecorations(1.0F)
            );
         } else {
            int var32 = this.sLEbWf9(-1076505131, -1, var15);
            var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("+"), var31.x + var31.w / 2, var31.y + 4, var32);
         }
      }

      var1.drawCenteredTextWithShadow(
         this.textRenderer,
         Text.literal("ПКМ - изменить предмет"),
         this.width / 2,
         MathHelper.floor(var6 + var7 + 20.0F),
         -687865857
      );
      hZGBvzNjAA4.flush();
      GuiRenderUtil.flush();
   }
}
