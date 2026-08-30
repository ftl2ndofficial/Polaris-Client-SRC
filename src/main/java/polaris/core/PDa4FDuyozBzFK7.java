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


import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@VaQXV
@nGBvL
@Ml5nP
@dtp3NYrM8Z
@esYAbDw
public final class PDa4FDuyozBzFK7 extends RangeSetting<GroupSetting> {
   public PDa4FDuyozBzFK7(GroupSetting var1) {
      super(var1);
   }

   @Override
   public boolean charTyped(CharInput var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var2.focusedText == this.setting && var1.isValidChar()) {
         this.IXnfOGaOGWY(var1.asString());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2, XUkVOzMB6JtuxT7pO5 var3) {
      if (var1.button() == 0
         && var3.inside(var1.x(), var1.y(), this.state.boxX, this.state.boxY, this.state.boxWidth, this.state.boxHeight)) {
         var3.focusedText = this.setting;
         this.state.text = this.setting.getValue();
         this.state.cursor = this.state.text.length();
         this.state.selectedAll = var2;
         var3.activeColor = null;
         return true;
      } else {
         return false;
      }
   }

   public void IXnfOGaOGWY(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         if (this.state.text == null) {
            this.state.text = this.setting.getValue();
         }

         String var2 = var1.replace("\r", "").replace("\n", " ");
         if (this.state.selectedAll) {
            this.state.text = var2;
            this.state.selectedAll = false;
         } else {
            this.state.text = this.state.text.substring(0, this.state.cursor) + var2 + this.state.text.substring(this.state.cursor);
         }

         this.state.cursor = Math.min(this.state.text.length(), this.state.cursor + var2.length());
         this.setting.setValue(this.state.text);
         this.state.text = this.setting.getValue();
         this.state.cursor = Math.min(this.state.cursor, this.state.text.length());
      }
   }

   @Override
   public float height(XUkVOzMB6JtuxT7pO5 var1) {
      return 18.0F + this.descriptionOffset(var1, 92.0F);
   }

   @Override
   public boolean keyPressed(KeyInput var1, XUkVOzMB6JtuxT7pO5 var2) {
      if (var2.focusedText != this.setting) {
         return false;
      }

      if (this.state.text == null) {
         this.state.text = this.setting.getValue();
      }

      boolean var3 = (var1.modifiers() & 2) != 0;
      if (var3 && var1.key() == 65) {
         this.state.selectedAll = true;
         this.state.cursor = this.state.text.length();
         return true;
      }

      if (var3 && var1.key() == 67) {
         var2.setClipboard(this.state.text);
         return true;
      }

      if (var3 && var1.key() == 86) {
         this.IXnfOGaOGWY(var2.getClipboard());
         return true;
      }

      if (var1.key() == 259) {
         if (this.state.selectedAll) {
            this.state.text = "";
            this.state.cursor = 0;
            this.state.selectedAll = false;
         } else if (this.state.cursor > 0) {
            this.state.text = this.state.text.substring(0, this.state.cursor - 1) + this.state.text.substring(this.state.cursor);
            this.state.cursor--;
         }

         this.setting.setValue(this.state.text);
         return true;
      } else if (var1.key() == 261) {
         if (this.state.selectedAll) {
            this.state.text = "";
            this.state.cursor = 0;
            this.state.selectedAll = false;
         } else if (this.state.cursor < this.state.text.length()) {
            this.state.text = this.state.text.substring(0, this.state.cursor) + this.state.text.substring(this.state.cursor + 1);
         }

         this.setting.setValue(this.state.text);
         return true;
      } else {
         if (var1.key() == 263) {
            this.state.cursor = Math.max(0, this.state.cursor - 1);
            this.state.selectedAll = false;
            return true;
         }

         if (var1.key() == 262) {
            this.state.cursor = Math.min(this.state.text.length(), this.state.cursor + 1);
            this.state.selectedAll = false;
            return true;
         }

         if (var1.key() != 257 && var1.key() != 335 && var1.key() != 256) {
            return true;
         }

         var2.focusedText = null;
         this.state.selectedAll = false;
         return true;
      }
   }

   @Override
   public void render(DrawContext var1, XUkVOzMB6JtuxT7pO5 var2, float var3, float var4, int var5, int var6) {
      this.markRow(var3, var4, this.height(var2));
      float var7 = this.descriptionOffset(var2, 92.0F);
      float var8 = var3 + 117.0F;
      float var9 = var4 - 2.0F + var7;
      float var10 = 52.5F;
      float var11 = 12.5F;
      this.state.box(var8, var9, var10, var11);
      if (var2.focusedText != this.setting) {
         this.state.text = this.setting.getValue();
         this.state.cursor = Math.min(this.state.cursor, this.state.text.length());
      }

      this.renderNameAndDescription(var1, var2, var3 + 10.0F, var4 + 4.0F, 92.0F, 92.0F);
      GuiRenderUtil.rect(
         var8,
         var9,
         var10,
         var11,
         2.0F,
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50),
         var2.color(185, 185, 185, 50)
      );
      GuiRenderUtil.outline(
         var8,
         var9,
         var10,
         var11,
         2.0F,
         0.15F,
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50),
         var2.color(255, 255, 255, 255),
         var2.color(255, 255, 255, 50)
      );
      GuiRenderUtil.text(FontFamily.MAINMENUSCREEN, "D", var8 - 10.0F, var9 + 3.0F, 8.0F, var2.color(128, 128, 128, 255));
      GuiRenderUtil.pushScissor(var1, var8 + 4.0F, var9, var10 - 8.0F, var11);
      String var12 = this.state.text != null && !this.state.text.isEmpty() ? this.state.text : "Text...";
      int var13 = this.state.text != null && !this.state.text.isEmpty() ? 225 : 165;
      GuiRenderUtil.text(FontFamily.SEMIBOLD, var12, var8 + 4.0F, var9 + 3.5F, 5.0F, var2.color(225, 225, 225, var13));
      if (var2.focusedText == this.setting && !this.state.selectedAll && System.currentTimeMillis() / 420L % 2L == 0L) {
         float var14 = var8
            + 4.0F
            + GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, this.state.text.substring(0, Math.min(this.state.cursor, this.state.text.length())), 5.0F)
            + 1.0F;
         GuiRenderUtil.rect(var14 - 1.0F, var9 + 2.5F, 0.65F, 7.0F, 0.0F, var2.color(230, 230, 230, 220));
      }

      GuiRenderUtil.popScissor(var1);
   }

   @Override
   public int order() {
      return 6;
   }
}
