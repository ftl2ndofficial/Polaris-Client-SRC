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

@SRt3sbY
@nGBvL
@esYAbDw
public final class pKiIHGfrG7 extends sH62HiRJr2OZjQ4loE {
   public static final float POPUP_H = 92.0F;
   public static final float PALETTE = 72.0F;
   public float popupX;
   public float brightness;
   public boolean open;
   public float hue;
   public float saturation;
   public final mTLiVBFDiqoL<Color> setting;
   public float popupY;
   public static final float POPUP_W = 116.0F;
   public int draggingPart;

   public pKiIHGfrG7(mTLiVBFDiqoL<Color> var1) {
      this.setting = var1;
      this.cUGrkAcbv();
   }

   public void fs47yQRZ() {
      this.popupX = this.x + this.width - 116.0F;
      float var1 = this.y + this.height + 4.0F;
      this.popupY = var1 + 92.0F <= this.host.popupViewportMaxY() ? var1 : this.y - 92.0F - 4.0F;
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.panel(5.0F, PrA69dBpdf.CONTROL, var4);
      GuiRenderUtil.rect(this.x + 4.0F, this.y + 4.0F, this.width - 8.0F, this.height - 8.0F, 3.0F, PrA69dBpdf.alpha(this.setting.color().getRGB(), var4));
   }

   @Override
   public void closeTransient() {
      this.open = false;
      this.draggingPart = 0;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.open = !this.open;
         if (this.open) {
            this.cUGrkAcbv();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      boolean var6 = this.draggingPart != 0;
      this.draggingPart = 0;
      return var6;
   }

   public void cUGrkAcbv() {
      Color var1 = this.setting.color();
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.hue = var2[0];
      this.saturation = var2[1];
      this.brightness = var2[2];
   }

   @Override
   public boolean hasOpenPopup() {
      return this.open;
   }

   @Override
   public boolean popupMouseClicked(double var1, double var3, int var5) {
      if (!this.open) {
         return false;
      }

      this.fs47yQRZ();
      if (var5 == 0) {
         float var6 = this.popupX + 7.0F;
         float var7 = this.popupY + 7.0F;
         if (gXNOLU8QYAReq.inside(var1, var3, var6, var7, 72.0F, 72.0F)) {
            this.draggingPart = 1;
         } else if (gXNOLU8QYAReq.inside(var1, var3, var6 + 79.0F, var7, 8.0F, 72.0F)) {
            this.draggingPart = 2;
         } else if (gXNOLU8QYAReq.inside(var1, var3, var6 + 94.0F, var7, 8.0F, 72.0F)) {
            this.draggingPart = 3;
         }

         if (this.draggingPart != 0) {
            this.WHmXQeDbKM(var1, var3);
            return true;
         }
      }

      if (!gXNOLU8QYAReq.inside(var1, var3, this.popupX, this.popupY, 116.0F, 92.0F) && !this.inside(var1, var3)) {
         this.open = false;
      }

      return false;
   }

   public void WHmXQeDbKM(double var1, double var3) {
      float var5 = this.popupX + 7.0F;
      float var6 = this.popupY + 7.0F;
      if (this.draggingPart == 1) {
         this.saturation = KUdOVStHS3.dQq8RxZkDz((float)((var1 - var5) / 72.0));
         this.brightness = 1.0F - KUdOVStHS3.dQq8RxZkDz((float)((var3 - var6) / 72.0));
      } else if (this.draggingPart == 2) {
         this.hue = KUdOVStHS3.dQq8RxZkDz((float)((var3 - var6) / 72.0));
      }

      int var7 = this.draggingPart == 3 ? Math.round((1.0F - KUdOVStHS3.dQq8RxZkDz((float)((var3 - var6) / 72.0))) * 255.0F) : this.setting.color().getAlpha();
      int var8 = Color.HSBtoRGB(this.hue, this.saturation, this.brightness);
      this.setting.color(new Color(var8 >>> 16 & 0xFF, var8 >>> 8 & 0xFF, var8 & 0xFF, var7));
   }

   @Override
   public void renderPopup(DrawContext var1, int var2, int var3, float var4) {
      if (this.open) {
         this.fs47yQRZ();
         GuiRenderUtil.rect(this.popupX, this.popupY, 116.0F, 92.0F, 6.0F, PrA69dBpdf.alpha(PrA69dBpdf.CARD, var4));
         GuiRenderUtil.outline(this.popupX, this.popupY, 116.0F, 92.0F, 6.0F, 0.7F, PrA69dBpdf.alpha(PrA69dBpdf.OUTLINE, var4));
         int var5 = Color.HSBtoRGB(this.hue, 1.0F, 1.0F);
         float var6 = this.popupX + 7.0F;
         float var7 = this.popupY + 7.0F;
         GuiRenderUtil.rect(
            var6,
            var7,
            72.0F,
            72.0F,
            3.0F,
            PrA69dBpdf.alpha(Color.WHITE.getRGB(), var4),
            PrA69dBpdf.alpha(var5, var4),
            PrA69dBpdf.alpha(Color.BLACK.getRGB(), var4),
            PrA69dBpdf.alpha(Color.BLACK.getRGB(), var4)
         );
         GuiRenderUtil.outline(
            var6 + this.saturation * 72.0F - 2.0F,
            var7 + (1.0F - this.brightness) * 72.0F - 2.0F,
            4.0F,
            4.0F,
            2.0F,
            1.0F,
            PrA69dBpdf.alpha(Color.WHITE.getRGB(), var4)
         );

         for (int var8 = 0; var8 < 6; var8++) {
            int var9 = Color.HSBtoRGB(var8 / 6.0F, 1.0F, 1.0F);
            int var10 = Color.HSBtoRGB((var8 + 1) / 6.0F, 1.0F, 1.0F);
            GuiRenderUtil.rect(
               var6 + 79.0F,
               var7 + var8 * 12.0F,
               8.0F,
               12.5F,
               0.0F,
               PrA69dBpdf.alpha(var9, var4),
               PrA69dBpdf.alpha(var9, var4),
               PrA69dBpdf.alpha(var10, var4),
               PrA69dBpdf.alpha(var10, var4)
            );
         }

         GuiRenderUtil.rect(
            var6 + 94.0F,
            var7,
            8.0F,
            72.0F,
            2.0F,
            PrA69dBpdf.alpha(new Color(255, 255, 255, 255).getRGB(), var4),
            PrA69dBpdf.alpha(new Color(255, 255, 255, 255).getRGB(), var4),
            PrA69dBpdf.alpha(new Color(255, 255, 255, 0).getRGB(), var4),
            PrA69dBpdf.alpha(new Color(255, 255, 255, 0).getRGB(), var4)
         );
      }
   }

   @Override
   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      if (this.open && this.draggingPart != 0) {
         this.WHmXQeDbKM(var1, var3);
         return true;
      } else {
         return false;
      }
   }
}
