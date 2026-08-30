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
import java.util.List;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
@SRt3sbY
public final class wAdrxfkoxPi {
   public final rK2XvWfbQ75g settings = new rK2XvWfbQ75g();

   public boolean mouseDragged(Click var1, double var2, double var4) {
      return this.settings.mouseDragged(var1, var2, var4);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return this.settings.mouseClicked(var1, var2);
   }

   public void hGEvpBa3(float var1, float var2, float var3, float var4) {
      GuiRenderUtil.blur(
         var1,
         var2 - 0.5F,
         var3,
         var4,
         11.0F,
         50.0F,
         1.5F,
         new Color(255, 255, 255, 255).getRGB(),
         new Color(255, 255, 255, 255).getRGB(),
         new Color(255, 255, 255, 255).getRGB(),
         new Color(255, 255, 255, 255).getRGB()
      );
      GuiRenderUtil.liquidGlass(var1, var2 - 0.5F, var3, var4, 2.0F, 0.075F, 11.0F, new Color(255, 255, 255, 255).getRGB());
      GuiRenderUtil.rect(var1, var2 - 0.5F, var3, var4, 11.0F, new Color(0, 0, 0, 75).getRGB());
      float var5 = Math.max(40.0F, var3 * 0.1F);
      var5 = Math.min(var5, 55.0F);
      GuiRenderUtil.rect(
         var1 + 7.5F,
         var2 + 7.5F,
         var5,
         var4 - 15.0F,
         8.0F,
         new Color(255, 255, 255, 50).getRGB(),
         new Color(255, 255, 255, 50).getRGB(),
         new Color(85, 85, 85, 50).getRGB(),
         new Color(85, 85, 85, 50).getRGB()
      );
      GuiRenderUtil.outline(
         var1 + 7.5F,
         var2 + 7.5F,
         var5,
         var4 - 15.0F,
         8.0F,
         0.25F,
         new Color(255, 255, 255, 100).getRGB(),
         new Color(255, 255, 255, 100).getRGB(),
         new Color(85, 85, 85, 150).getRGB(),
         new Color(85, 85, 85, 150).getRGB()
      );
      GuiRenderUtil.rect(var1 + 15.0F, var2 + 15.0F, 25.0F, 25.0F, 5.0F, new Color(128, 128, 128, 64).getRGB());
      GuiRenderUtil.outline(
         var1 + 15.0F,
         var2 + 15.0F,
         25.0F,
         25.0F,
         5.0F,
         0.15F,
         new Color(255, 255, 255, 255).getRGB(),
         new Color(255, 255, 255, 5).getRGB(),
         new Color(255, 255, 255, 255).getRGB(),
         new Color(255, 255, 255, 5).getRGB()
      );
      float var6 = 18.0F;
      float var7 = GuiRenderUtil.textWidth(FontFamily.MAINMENUSCREEN, "f", var6);
      GuiRenderUtil.text(
         FontFamily.MAINMENUSCREEN,
         "f",
         var1 + 15.0F + (25.0F - var7) * 0.5F,
         var2 + 16.0F + (25.0F - var6) * 0.5F,
         var6,
         new Color(255, 255, 255, 255).getRGB()
      );
      float var8 = var1 + var5 + 5.5F;
      float var9 = var3 - var5 - 13.0F;
      GuiRenderUtil.rect(
         var8,
         var2 + 41.5F,
         var9,
         var4 - 49.0F,
         6.0F,
         new Color(185, 185, 185, 50).getRGB(),
         new Color(185, 185, 185, 50).getRGB(),
         new Color(85, 85, 85, 50).getRGB(),
         new Color(85, 85, 85, 50).getRGB()
      );
      GuiRenderUtil.outline(
         var8,
         var2 + 41.5F,
         var9,
         var4 - 49.0F,
         6.0F,
         0.25F,
         new Color(255, 255, 255, 100).getRGB(),
         new Color(255, 255, 255, 100).getRGB(),
         new Color(85, 85, 85, 150).getRGB(),
         new Color(85, 85, 85, 150).getRGB()
      );
      GuiRenderUtil.rect(
         var8,
         var2 + 7.5F,
         var9,
         30.0F,
         6.0F,
         new Color(185, 185, 185, 50).getRGB(),
         new Color(185, 185, 185, 50).getRGB(),
         new Color(185, 185, 185, 50).getRGB(),
         new Color(185, 185, 185, 50).getRGB()
      );
      GuiRenderUtil.outline(
         var8,
         var2 + 7.5F,
         var9,
         30.0F,
         6.0F,
         0.25F,
         new Color(255, 255, 255, 100).getRGB(),
         new Color(255, 255, 255, 100).getRGB(),
         new Color(255, 255, 255, 100).getRGB(),
         new Color(255, 255, 255, 100).getRGB()
      );
   }

   public void render(
      DrawContext var1, float var2, float var3, float var4, float var5, Category var6, boolean var7, List<Module> var8, int var9, int var10
   ) {
      this.hGEvpBa3(var2, var3, var4, var5);
      this.settings.render(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public boolean mouseReleased(Click var1) {
      return this.settings.mouseReleased(var1);
   }

   public boolean keyPressed(KeyInput var1) {
      return this.settings.keyPressed(var1);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.settings.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean charTyped(CharInput var1) {
      return this.settings.charTyped(var1);
   }
}
