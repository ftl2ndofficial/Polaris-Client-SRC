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

@esYAbDw
@SRt3sbY
public final class WXlSDLkYiVCQWiT {
   public void gwDxUSELDJ(Category var1, float var2, float var3, float var4) {
      if (var1 != null) {
         int var5 = Math.round(255.0F * lg2iJxzWMkOQ8.clamp(var4, 0.0F, 1.0F));
         if (var5 > 0) {
            int var6 = new Color(255, 255, 255, var5).getRGB();
            float var7 = 8.5F;
            float var8 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, var1.icon(), var7);
            float var9 = -37.0F;
            float var10 = 4.5F;
            GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, var1.icon(), var2 + var9, var3 + 7.5F - var10, var7, var6);
            GuiRenderUtil.rect(var2 + var8 + 2.5F + var9, var3 + 10.0F - var10, 4.0F, 4.0F, 1.5F, var6);
            GuiRenderUtil.text(FontFamily.BOLD, var1.getDisplayName(), var2 + var8 + 10.0F + var9, var3 + 7.5F - var10, 7.0F, var6);
         }
      }
   }

   public void c7veI7ZmmeT(float var1, float var2, Category var3, Category var4, float var5) {
      float var6 = 8.0F;
      float var7 = 1.0F;
      if (var3 != null && var5 < 1.0F && var7 > 0.01F) {
         float var8 = (1.0F - var5) * var7;
         float var9 = var5 * var6;
         this.gwDxUSELDJ(var3, var1 + 100.0F, var2 + 16.0F + var9, var8);
      }

      if (var7 > 0.01F) {
         float var10 = (var3 == null ? 1.0F : var5) * var7;
         float var11 = var3 == null ? 0.0F : (1.0F - var5) * -var6;
         this.gwDxUSELDJ(var4, var1 + 100.0F, var2 + 16.0F + var11, var10);
      }
   }

   public void DRYhERkbR9(DrawContext var1, float var2, float var3, float var4, float var5, Wlos4BXumtNcMkF var6) {
      float var7 = var2;
      float var8 = var3 + 3.0F;
      float var9 = 7.0F;
      String var10 = var6.getSearchText();
      float var11 = lg2iJxzWMkOQ8.clamp(var6.getSearchFocusAnimation(), 0.0F, 1.0F);
      if (var10.isEmpty()) {
         if (var6.isSearchActive()) {
            this.MHQzIu(var7, var3, var5, var6);
         } else {
            int var13 = Math.round(255.0F * (1.0F - var11));
            if (var13 > 0) {
               GuiRenderUtil.text(FontFamily.SEMIBOLD, "Search", var7, var8, var9, new Color(128, 128, 128, var13).getRGB());
            }
         }
      } else {
         float var12 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var10, var9);
         var6.updateSearchTextScroll(var4, var12);
         GuiRenderUtil.pushScissor(var1, var2, var3, var4, var5);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var10, var7 - var6.getSearchTextScrollOffset(), var8, var9, new Color(255, 255, 255, 255).getRGB());
         if (var6.isSearchActive()) {
            this.MHQzIu(var7 - var6.getSearchTextScrollOffset() + this.aYZBuIW1Fnuz(var6, var9), var3, var5, var6);
         }

         GuiRenderUtil.popScissor(var1);
      }
   }

   public void MHQzIu(float var1, float var2, float var3, Wlos4BXumtNcMkF var4) {
      float var5 = (float)(Math.sin(var4.getSearchCursorBlink() * Math.PI * 2.0) * 0.5 + 0.5);
      if (!(var5 <= 0.3F)) {
         GuiRenderUtil.rect(var1, var2 + 2.0F, 0.5F, var3 - 8.0F, 0.0F, new Color(255, 255, 255, Math.round(255.0F * var5)).getRGB());
      }
   }

   public boolean isSearchBoxHovered(double var1, double var3, float var5, float var6) {
      return var1 >= var5 + 287.0F && var1 <= var5 + 357.0F && var3 >= var6 + 16.0F && var3 <= var6 + 34.0F;
   }

   public float aYZBuIW1Fnuz(Wlos4BXumtNcMkF var1, float var2) {
      String var3 = var1.getSearchText();
      int var4 = Math.max(0, Math.min(var1.getSearchCursorPosition(), var3.length()));
      return GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var3.substring(0, var4), var2) + 1.0F;
   }

   public void SQtKpAMj5hK(DrawContext var1, float var2, float var3, float var4, Wlos4BXumtNcMkF var5) {
      GuiRenderUtil.rect(var2 + 287.0F, var3 + 29.0F, 70.0F, 0.5F, 3.0F, new Color(159, 159, 159, 75).getRGB());
      GuiRenderUtil.text(FontFamily.ICONS, "U", var2 + 344.0F, var3 + 14.0F, 15.0F, new Color(255, 255, 255, 255).getRGB());
      this.DRYhERkbR9(var1, var2 + 289.0F, var3 + 16.0F, 52.0F, 18.0F, var5);
   }

   public void render(DrawContext var1, float var2, float var3, float var4, Category var5, Category var6, float var7, Wlos4BXumtNcMkF var8) {
      this.SQtKpAMj5hK(var1, var2, var3, var4, var8);
      this.c7veI7ZmmeT(var2, var3, var5, var6, var7);
   }
}
