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

@nGBvL
@esYAbDw
public final class gXNOLU8QYAReq implements rveXhEhOrcZvgy2pcQ {
   public final mTLiVBFDiqoL<?> setting;
   public float width;
   public float y;
   public static final float PADDING = 10.0F;
   public float height;
   public final rveXhEhOrcZvgy2pcQ control;
   public float x;
   public DND1FTOdUMF host;
   public static final float HEIGHT = 34.0F;

   public gXNOLU8QYAReq(mTLiVBFDiqoL<?> var1, rveXhEhOrcZvgy2pcQ var2) {
      this.setting = var1;
      this.control = var2;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      return this.visible() && this.control.mouseScrolled(var1, var3, var5, var7);
   }

   public mTLiVBFDiqoL<?> setting() {
      return this.setting;
   }

   @Override
   public void layout(DND1FTOdUMF var1, float var2, float var3, float var4, float var5) {
      this.host = var1;
      this.x = var2;
      this.y = var3;
      this.width = var4;
      this.height = var5 <= 0.0F ? 34.0F : var5;
      float var6 = Math.min(this.kPXcCADk(), Math.max(60.0F, var4 * 0.48F));
      this.control.layout(var1, var2 + var4 - 10.0F - var6, var3 + (this.height - 20.0F) * 0.5F, var6, 20.0F);
   }

   public static boolean inside(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7;
   }

   @Override
   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      return this.visible() && this.control.mouseDragged(var1, var3, var5, var6, var8);
   }

   @Override
   public boolean popupMouseClicked(double var1, double var3, int var5) {
      return this.visible() && this.control.popupMouseClicked(var1, var3, var5);
   }

   @Override
   public void renderPopup(DrawContext var1, int var2, int var3, float var4) {
      if (this.visible()) {
         this.control.renderPopup(var1, var2, var3, var4);
      }
   }

   @Override
   public boolean charTyped(int var1, int var2) {
      return this.visible() && this.control.charTyped(var1, var2);
   }

   @Override
   public void closeTransient() {
      this.control.closeTransient();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.visible() && inside(var1, var3, this.x, this.y, this.width, this.height)) {
         this.host.closeOtherRows(this);
         return this.control.mouseClicked(var1, var3, var5);
      } else {
         return false;
      }
   }

   public float kPXcCADk() {
      return switch (this.setting.type()) {
         case BOOLEAN -> 34.0F;
         case COLOR -> 42.0F;
         case BIND -> 72.0F;
         case NUMBER -> 112.0F;
         default -> 126.0F;
      };
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      return this.visible() && this.control.keyPressed(var1, var2, var3);
   }

   public boolean visible() {
      return this.setting.visible();
   }

   @Override
   public boolean hasOpenPopup() {
      return this.visible() && this.control.hasOpenPopup();
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      return this.visible() && this.control.mouseReleased(var1, var3, var5);
   }

   @Override
   public boolean capturesMouse() {
      return this.visible() && this.control.capturesMouse();
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (this.visible()) {
         GuiRenderUtil.text(
            FontFamily.SEMIBOLD, this.setting.name(), this.x + 10.0F, this.y + (this.height - 7.0F) * 0.5F, 7.0F, PrA69dBpdf.alpha(PrA69dBpdf.TEXT, var4)
         );
         this.control.render(var1, var2, var3, var4);
      }
   }
}
