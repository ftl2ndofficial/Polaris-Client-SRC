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

@VaQXV
@Ml5nP
@nGBvL
public final class HygqDUnF34VNfwhK {
   public static final float WIDTH = 118.0F;
   public float x;
   public static final float ROUND = 7.0F;
   public static final float PAD = 8.0F;
   public float y;
   public vCSHtlC24eI7J target;
   public static final float TEXT_SIZE = 7.0F;
   public static final float SWITCH_W = 15.0F;
   public final List<kocU3yvxLdhRj1tApm> rows = new ArrayList<>();
   public static final float SWITCH_H = 8.0F;
   public static final float HEADER_TEXT_SIZE = 7.5F;
   public static final float HEADER_H = 20.0F;
   public static final HygqDUnF34VNfwhK INSTANCE = new HygqDUnF34VNfwhK();
   public static final float MARK_W = 2.0F;
   public static final float ROW_H = 17.0F;

   public HygqDUnF34VNfwhK() {
   }

   public float fADU8gbQBX3b() {
      return 20.0F + this.rows.size() * 17.0F + 8.0F;
   }

   public boolean isOpen() {
      return this.target != null;
   }

   public static void vkIwo7HjI(Runnable var0) {
      if (var0 != null) {
         var0.run();
      }
   }

   public static String ow7t9I(String var0, float var1) {
      if (var0 == null) {
         return "";
      }

      if (GuiRenderUtil.textWidth(FontFamily.BOLD, var0, 7.0F) <= var1) {
         return var0;
      }

      String var2 = var0;

      while (var2.length() > 1 && GuiRenderUtil.textWidth(FontFamily.BOLD, var2 + "..", 7.0F) > var1) {
         var2 = var2.substring(0, var2.length() - 1);
      }

      return var2 + "..";
   }

   public static boolean TbKz6m(String var0) {
      HudModule var1 = HudModule.getInstance();
      return var1 == null || var1.isElementEnabled(var0);
   }

   public static void VNADHmRozXD(String var0, boolean var1) {
      HudModule var2 = HudModule.getInstance();
      if (var2 != null) {
         var2.setElementEnabled(var0, var1);
      }
   }

   public vCSHtlC24eI7J target() {
      return this.target;
   }

   public void open(vCSHtlC24eI7J var1, float var2, float var3, q2y9iFDJBK8G0EVxSF var4, Runnable var5) {
      if (var1 == null) {
         this.close();
      } else {
         this.target = var1;
         this.JLbTISAY(var1, var5);
         float var6 = this.fADU8gbQBX3b();
         float var7 = var4 != null && var4.valid() ? var4.width() - 118.0F - 2.0F : var2;
         float var8 = var4 != null && var4.valid() ? var4.height() - var6 - 2.0F : var3;
         this.x = Math.max(2.0F, Math.min(var2, Math.max(2.0F, var7)));
         this.y = Math.max(2.0F, Math.min(var3, Math.max(2.0F, var8)));
      }
   }

   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!this.isOpen()) {
         return false;
      }

      float var4 = this.fADU8gbQBX3b();
      boolean var5 = var1 >= this.x && var1 <= this.x + 118.0F && var2 >= this.y && var2 <= this.y + var4;
      if (!var5) {
         this.close();
         return false;
      }

      if (var3 != 0) {
         return true;
      }

      float var6 = this.y + 20.0F;

      for (kocU3yvxLdhRj1tApm var8 : this.rows) {
         if (var2 >= var6 && var2 < var6 + 17.0F) {
            var8.action.run();
            return true;
         }

         var6 += 17.0F;
      }

      return true;
   }

   public static HygqDUnF34VNfwhK getInstance() {
      return INSTANCE;
   }

   public void render(float var1, float var2) {
      if (this.isOpen()) {
         float var3 = this.fADU8gbQBX3b();
         int var4 = HQYMOA2zFW.current().accentColor;
         GuiRenderUtil.rect(this.x - 1.5F, this.y - 1.0F, 121.0F, var3 + 3.5F, 8.5F, ColorUtil.rgba(0, 0, 0, 70));
         GuiRenderUtil.rect(this.x, this.y, 118.0F, var3, 7.0F, ColorUtil.rgba(11, 11, 14, 247));
         GuiRenderUtil.outline(this.x, this.y, 118.0F, var3, 7.0F, 0.8F, ColorUtil.rgba(58, 58, 66, 240));
         GuiRenderUtil.rect(this.x + 1.0F, this.y + 1.0F, 116.0F, 19.0F, 6.0F, 6.0F, 0.0F, 0.0F, ColorUtil.rgba(255, 255, 255, 10));
         GuiRenderUtil.rect(this.x + 8.0F, this.y + 6.0F, 2.0F, 8.0F, 1.0F, var4);
         String var5 = ow7t9I(this.target.title(), 95.0F);
         GuiRenderUtil.text(FontFamily.BOLD, var5, this.x + 8.0F + 2.0F + 5.0F, this.y + 6.25F + 0.5F, 7.5F, ColorUtil.rgba(240, 242, 248, 255));
         GuiRenderUtil.rect(this.x + 8.0F, this.y + 20.0F - 0.6F, 102.0F, 0.6F, ColorUtil.rgba(58, 58, 66, 220));
         float var6 = this.y + 20.0F;

         for (kocU3yvxLdhRj1tApm var8 : this.rows) {
            boolean var9 = var1 >= this.x && var1 <= this.x + 118.0F && var2 >= var6 && var2 < var6 + 17.0F;
            if (var9) {
               GuiRenderUtil.rect(this.x + 2.0F, var6 + 1.0F, 114.0F, 15.0F, 4.0F, ColorUtil.rgba(255, 255, 255, 20));
               GuiRenderUtil.rect(this.x + 2.0F, var6 + 3.5F, 2.0F, 10.0F, 1.0F, var4);
            }

            boolean var10 = var8.state != null;
            boolean var11 = var10 && var8.state.getAsBoolean();
            int var12 = var9 ? ColorUtil.rgba(242, 244, 250, 255) : ColorUtil.rgba(176, 179, 189, 255);
            GuiRenderUtil.text(FontFamily.BOLD, var8.label, this.x + 8.0F + 2.0F + 5.0F, var6 + 5.0F + 0.5F, 7.0F, var12);
            if (var10) {
               float var13 = this.x + 118.0F - 8.0F - 15.0F;
               float var14 = var6 + 4.5F;
               GuiRenderUtil.rect(var13, var14, 15.0F, 8.0F, 4.0F, var11 ? ColorUtil.withAlpha(var4, 225) : ColorUtil.rgba(255, 255, 255, 22));
               float var15 = 5.0F;
               float var16 = var11 ? var13 + 15.0F - var15 - 1.5F : var13 + 1.5F;
               GuiRenderUtil.rect(
                  var16, var14 + 1.5F, var15, var15, var15 * 0.5F, var11 ? ColorUtil.rgba(250, 251, 255, 255) : ColorUtil.rgba(150, 152, 162, 255)
               );
            }

            var6 += 17.0F;
         }
      }
   }

   public void JLbTISAY(vCSHtlC24eI7J var1, Runnable var2) {
      this.rows.clear();
      String var3 = var1.title();
      this.rows.add(new kocU3yvxLdhRj1tApm("Visible", () -> TbKz6m(var3), () -> {
         VNADHmRozXD(var3, !TbKz6m(var3));
         vkIwo7HjI(var2);
      }));
      this.rows.add(new kocU3yvxLdhRj1tApm("Locked", var1::locked, () -> {
         var1.locked(!var1.locked());
         vkIwo7HjI(var2);
      }));
      this.rows.add(new kocU3yvxLdhRj1tApm("Bring to front", null, () -> {
         NWjyHf4OjQs.getInstance().bringToFront(var1);
         vkIwo7HjI(var2);
      }));
      this.rows.add(new kocU3yvxLdhRj1tApm("Reset position", null, () -> {
         var1.resetPosition();
         vkIwo7HjI(var2);
         this.close();
      }));
      this.rows.add(new kocU3yvxLdhRj1tApm("Reset all", null, () -> {
         NWjyHf4OjQs.getInstance().resetAllPositions();
         vkIwo7HjI(var2);
         this.close();
      }));
   }

   public void close() {
      this.target = null;
      this.rows.clear();
   }
}
