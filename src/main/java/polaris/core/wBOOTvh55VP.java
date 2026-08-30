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


import net.minecraft.client.gui.DrawContext;

@VaQXV
@SRt3sbY
public final class wBOOTvh55VP extends sH62HiRJr2OZjQ4loE {
   public boolean focused;
   public final mTLiVBFDiqoL<String> setting;
   public int cursor;

   public wBOOTvh55VP(mTLiVBFDiqoL<String> var1) {
      this.setting = var1;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.focused) {
         return false;
      }

      String var4 = this.setting.value();
      if ((var3 & 2) != 0 && var1 == 86) {
         this.qNOabZg(this.host.clipboard());
         return true;
      }

      if ((var3 & 2) != 0 && var1 == 67) {
         this.host.clipboard(var4);
         return true;
      }

      if ((var3 & 2) != 0 && var1 == 65) {
         this.cursor = var4.length();
         return true;
      }

      if (var1 == 259 && this.cursor > 0) {
         this.setting.value(var4.substring(0, this.cursor - 1) + var4.substring(this.cursor));
         this.cursor--;
         return true;
      }

      if (var1 == 261 && this.cursor < var4.length()) {
         this.setting.value(var4.substring(0, this.cursor) + var4.substring(this.cursor + 1));
         return true;
      }

      if (var1 == 263) {
         this.cursor = Math.max(0, this.cursor - 1);
         return true;
      }

      if (var1 == 262) {
         this.cursor = Math.min(var4.length(), this.cursor + 1);
         return true;
      }

      if (var1 == 268) {
         this.cursor = 0;
         return true;
      }

      if (var1 == 269) {
         this.cursor = var4.length();
         return true;
      }

      if (var1 != 257 && var1 != 335 && var1 != 256) {
         return true;
      }

      this.focused = false;
      return true;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.panel(5.0F, PrA69dBpdf.CONTROL, var4);
      String var5 = this.setting.value();
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, this.x + 6.0F, this.y + 6.0F, 6.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4));
      if (this.focused && (System.currentTimeMillis() / 500L & 1L) == 0L) {
         String var6 = var5.substring(0, Math.min(this.cursor, var5.length()));
         float var7 = this.x + 6.0F + GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var6, 6.5F);
         GuiRenderUtil.rect(var7, this.y + 4.0F, 1.0F, this.height - 8.0F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4));
      }
   }

   public void qNOabZg(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.replace('\n', ' ').replace("\r", "");
         String var3 = this.setting.value();
         this.setting.value(var3.substring(0, this.cursor) + var2 + var3.substring(this.cursor));
         this.cursor = Math.min(this.setting.value().length(), this.cursor + var2.length());
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.focused = true;
         this.cursor = this.setting.value().length();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean charTyped(int var1, int var2) {
      if (this.focused && !Character.isISOControl(var1)) {
         this.qNOabZg(new String(Character.toChars(var1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void closeTransient() {
      this.focused = false;
   }
}
