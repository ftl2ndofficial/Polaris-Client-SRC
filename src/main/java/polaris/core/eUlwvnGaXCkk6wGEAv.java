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


import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@esYAbDw
@Ml5nP
@SRt3sbY
public class eUlwvnGaXCkk6wGEAv extends wTtMjzFDowzSrcf {
   public final zxqxHGXdTV scaleAnimation = new zxqxHGXdTV();
   public float controlX;
   public final String action;
   public float controlY;
   public float controlHeight;
   public float controlWidth;
   public final ColorSetting setting;

   public eUlwvnGaXCkk6wGEAv(ColorSetting var1, String var2) {
      super(var1.getName());
      this.setting = var1;
      this.action = var2;
      this.scaleAnimation.set(1.0);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      } else if (this.hovered(var1.x(), var1.y(), this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
         this.scaleAnimation.set(0.88);
         this.scaleAnimation.run(1.0, 0.22, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
         this.setting.press();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.controlWidth = 39.0F * var6;
      this.controlHeight = 13.0F * var6;
      this.controlX = var2 + var4 - this.controlWidth - 6.0F * var6;
      this.controlY = var3 + 5.5F * var6;
      this.scaleAnimation.update();
      float var8 = this.scaleAnimation.get();
      float var9 = this.controlWidth * var8;
      float var10 = this.controlHeight * var8;
      float var11 = this.controlX + (this.controlWidth - var9) / 2.0F;
      float var12 = this.controlY + (this.controlHeight - var10) / 2.0F;
      float var13 = 6.2F * var8;
      float var14 = this.textWidth(this.action, var13);
      float var15 = var11 + 4.0F * var6 * var8;
      float var16 = var9 - 8.0F * var6 * var8;
      float var17 = var15 + Math.max(0.0F, (var16 - var14) / 2.0F);
      this.renderGlassControl(var11, var12, var9, var10, 4.0F * var6 * var8, var7);
      this.renderScrollingText(
         var1,
         "button:value",
         this.action,
         var17,
         var12 + 2.5F * var6 * var8,
         var13,
         this.color(255, 255, 255, 245, var7),
         var15,
         var12,
         var16,
         var10,
         this.controlX,
         this.controlY,
         this.controlWidth,
         this.controlHeight
      );
      float var18 = 14.5F;
      this.renderGuiIcon("U", var2 + 3.5F * var6, this.controlY - 3.0F * var6, var18, var6);
      this.renderOptionLabel(var1, "button", var2 + 15.5F * var6, this.controlY + 1.5F * var6, 7.2F, this.controlX - 4.0F * var6, var3, var5);
   }
}
