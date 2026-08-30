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


import java.util.List;
import net.minecraft.client.gui.DrawContext;

@VaQXV
@dtp3NYrM8Z
@Ml5nP
@nGBvL
public final class fBBTKgWGjpDqswgR extends sH62HiRJr2OZjQ4loE {
   public boolean open;
   public final mTLiVBFDiqoL<?> setting;
   public final boolean multi;
   public static final float ITEM_HEIGHT = 20.0F;

   public fBBTKgWGjpDqswgR(mTLiVBFDiqoL<?> var1, boolean var2) {
      this.setting = var1;
      this.multi = var2;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0 && this.inside(var1, var3)) {
         this.open = !this.open;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void renderPopup(DrawContext var1, int var2, int var3, float var4) {
      if (this.open) {
         float var5 = this.MnoAC7();
         GuiRenderUtil.rect(this.x, var5, this.width, this.pka5FZVUxDX(), 6.0F, PrA69dBpdf.alpha(PrA69dBpdf.CARD, var4));
         GuiRenderUtil.outline(this.x, var5, this.width, this.pka5FZVUxDX(), 6.0F, 0.7F, PrA69dBpdf.alpha(PrA69dBpdf.OUTLINE, var4));
         List var6 = this.setting.options();

         for (int var7 = 0; var7 < var6.size(); var7++) {
            String var8 = (String)var6.get(var7);
            float var9 = var5 + 4.0F + var7 * 20.0F;
            boolean var10 = this.multi ? this.setting.selections().contains(var8) : var8.equals(this.setting.value());
            if (var10 || gXNOLU8QYAReq.inside(var2, var3, this.x + 3.0F, var9, this.width - 6.0F, 20.0F)) {
               GuiRenderUtil.rect(
                  this.x + 3.0F, var9, this.width - 6.0F, 20.0F, 4.0F, PrA69dBpdf.alpha(var10 ? PrA69dBpdf.ACCENT_SOFT : PrA69dBpdf.CONTROL, var4)
               );
            }

            GuiRenderUtil.text(
               FontFamily.SEMIBOLD,
               (this.multi ? (var10 ? "[x] " : "[ ] ") : "") + var8,
               this.x + 8.0F,
               var9 + 7.0F,
               6.5F,
               PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4)
            );
         }
      }
   }

   public float pka5FZVUxDX() {
      return this.setting.options().size() * 20.0F + 8.0F;
   }

   public void K3hLO9B(String var1) {
      ((mTLiVBFDiqoL<String>)this.setting).value(var1);
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.panel(5.0F, PrA69dBpdf.CONTROL, var4);
      String var5 = this.multi ? this.setting.selections().size() + " selected" : String.valueOf(this.setting.value());
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var5, this.x + 7.0F, this.y + 6.0F, 6.5F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4));
      GuiRenderUtil.text(
         FontFamily.SEMIBOLD, this.open ? "^" : "v", this.x + this.width - 11.0F, this.y + 5.0F, 7.0F, PrA69dBpdf.alpha(PrA69dBpdf.MUTED, var4)
      );
   }

   @Override
   public boolean popupMouseClicked(double var1, double var3, int var5) {
      if (!this.open) {
         return false;
      }

      float var6 = this.MnoAC7();
      if (var5 == 0 && gXNOLU8QYAReq.inside(var1, var3, this.x, var6, this.width, this.pka5FZVUxDX())) {
         int var7 = (int)((var3 - var6 - 4.0) / 20.0);
         List var8 = this.setting.options();
         if (var7 >= 0 && var7 < var8.size()) {
            String var9 = (String)var8.get(var7);
            if (this.multi) {
               this.setting.selected(var9, !this.setting.selections().contains(var9));
            } else {
               this.K3hLO9B(var9);
            }

            if (!this.multi) {
               this.open = false;
            }
         }

         return true;
      } else {
         if (!this.inside(var1, var3)) {
            this.open = false;
         }

         return false;
      }
   }

   @Override
   public void closeTransient() {
      this.open = false;
   }

   public float MnoAC7() {
      float var1 = this.y + this.height + 4.0F;
      return var1 + this.pka5FZVUxDX() <= this.host.popupViewportMaxY() ? var1 : this.y - this.pka5FZVUxDX() - 4.0F;
   }

   @Override
   public boolean hasOpenPopup() {
      return this.open;
   }
}
