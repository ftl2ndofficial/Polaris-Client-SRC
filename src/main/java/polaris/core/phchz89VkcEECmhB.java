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
import net.minecraft.client.gui.DrawContext;

@SRt3sbY
@Ml5nP
@VaQXV
public class phchz89VkcEECmhB extends wTtMjzFDowzSrcf {
   public final BindSetting setting;
   public boolean listening;
   public float boxWidth;
   public float boxHeight;
   public String key;
   public float boxX;
   public float boxY;

   public phchz89VkcEECmhB(BindSetting var1) {
      super(var1.getName());
      this.setting = var1;
      this.key = var1.getValue().getDisplayName();
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (!this.listening) {
         return false;
      }

      if (var1.key() != 256 && var1.key() != 259) {
         this.setting.setValue(BGQxgKlDWAZ9mTia.keyboard(var1.key()));
      } else {
         this.setting.setValue(BGQxgKlDWAZ9mTia.NONE);
      }

      this.key = this.setting.getValue().getDisplayName();
      this.listening = false;
      return true;
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.listening) {
         BGQxgKlDWAZ9mTia var3 = BGQxgKlDWAZ9mTia.mouse(var1.button());
         this.key = var3.getDisplayName();
         this.setting.setValue(var3);
         this.listening = false;
         return true;
      } else if (var1.button() == 0 && this.hovered(var1.x(), var1.y(), this.boxX, this.boxY, this.boxWidth, this.boxHeight)) {
         this.listening = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!this.listening) {
         this.key = this.setting.getValue().getDisplayName();
      }

      String var8 = this.listening ? "..." : this.key;
      float var9 = 6.0F;
      float var10 = this.textWidth(var8, var9);
      this.boxWidth = Math.max(15.0F * var6, Math.min(39.0F * var6, var10 + 10.0F * var6));
      this.boxHeight = 13.0F * var6;
      this.boxX = var2 + var4 - this.boxWidth - 6.0F * var6;
      this.boxY = var3 + 5.5F * var6;
      this.renderGlassControl(this.boxX + 1.0F, this.boxY + 1.0F, this.boxWidth, this.boxHeight, 4.0F * var6, var7);
      float var11 = this.boxX + 4.0F * var6;
      float var12 = this.boxWidth - 8.0F * var6;
      float var13 = var11 + Math.max(0.0F, (var12 - var10) / 2.0F);
      this.renderScrollingText(
         var1,
         "bind:value",
         var8,
         var13,
         this.boxY + 3.5F * var6,
         var9,
         this.color(255, 255, 255, 235, var7),
         var11,
         this.boxY,
         var12,
         this.boxHeight,
         this.boxX,
         this.boxY,
         this.boxWidth,
         this.boxHeight
      );
      float var14 = 8.0F;
      this.renderGuiIcon("L", var2 + 3.5F * var6, this.boxY + 3.5F * var6, var14, var6);
      this.renderOptionLabel(var1, "bind", var2 + 15.5F * var6, this.boxY + 2.0F * var6, 7.2F, this.boxX - 4.0F * var6, var3, var5);
   }
}
