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
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

@esYAbDw
public class J75WZea8wdfS extends wTtMjzFDowzSrcf {
   public float controlHeight;
   public float controlWidth;
   public boolean editing;
   public float controlX;
   public String cachedCursorValue;
   public float controlY;
   public int cachedCursor;
   public boolean selectedAll;
   public final GroupSetting setting;
   public int cursor;
   public String value;
   public final zxqxHGXdTV outlineAnimation;
   public final zxqxHGXdTV scrollAnimation = new zxqxHGXdTV();
   public float cachedCursorWidth;

   public J75WZea8wdfS(GroupSetting var1) {
      super(var1.getName());
      this.outlineAnimation = new zxqxHGXdTV();
      this.cachedCursor = -1;
      this.setting = var1;
      this.value = var1.getValue();
      this.cursor = this.value.length();
      this.scrollAnimation.set(0.0);
      this.outlineAnimation.set(0.0);
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!this.editing) {
         this.value = this.setting.getValue();
         this.cursor = Math.min(this.cursor, this.value.length());
      }

      this.controlWidth = 50.0F * var6;
      this.controlHeight = 13.0F * var6;
      this.controlX = var2 + var4 - this.controlWidth - 5.0F * var6;
      this.controlY = var3 + 5.5F * var6;
      float var8 = 6.2F;
      float var9 = this.controlX + 5.0F * var6;
      float var10 = this.controlY + 3.0F * var6;
      float var11 = this.controlWidth - 10.0F * var6;
      float var12 = this.textWidth(this.value, var8);
      float var13 = var12 > var11 ? var11 - var12 - 1.0F * var6 : 0.0F;
      this.scrollAnimation.run(var13, 0.2, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.scrollAnimation.update();
      this.outlineAnimation.run(this.editing ? 1.0 : 0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.outlineAnimation.update();
      this.renderGlassControl(this.controlX, this.controlY, this.controlWidth, this.controlHeight, 4.0F * var6, var7);
      if (this.outlineAnimation.get() > 0.01F) {
         GuiRenderUtil.outline(
            this.controlX,
            this.controlY,
            this.controlWidth,
            this.controlHeight,
            4.0F * var6,
            1.0F * var6,
            this.color(155, 162, 176, Math.round(165.0F * this.outlineAnimation.get()), var7)
         );
      }

      if (this.editing) {
         GuiRenderUtil.pushScissor(var1, this.controlX + 4.0F * var6, this.controlY, var11 + 2.0F * var6, this.controlHeight);
         if (this.selectedAll && !this.value.isEmpty()) {
            GuiRenderUtil.rect(
               var9 + this.scrollAnimation.get() - 1.0F * var6,
               this.controlY + 3.0F * var6,
               var12 + 5.0F * var6,
               8.0F * var6,
               1.0F * var6,
               this.color(155, 162, 176, 85, var7)
            );
         }

         GuiRenderUtil.text(FontFamily.SEMIBOLD, this.value, var9 + this.scrollAnimation.get(), var10, var8, this.color(255, 255, 255, 235, var7));
         if (!this.selectedAll && System.currentTimeMillis() / 420L % 2L == 0L) {
            float var14 = var9 + this.scrollAnimation.get() + this.FvtSE7wGuI(var8);
            GuiRenderUtil.rect(var14 + 2.0F, this.controlY + 3.5F * var6, 1.0F * var6, 7.0F * var6, 0.0F * var6, this.color(24, 24, 27, 235, var7));
         }

         GuiRenderUtil.popScissor(var1);
      } else {
         this.renderScrollingText(
            var1,
            "text:value",
            this.value,
            var9,
            var10,
            var8,
            this.color(255, 255, 255, 235, var7),
            this.controlX + 4.0F * var6,
            this.controlY,
            var11 + 2.0F * var6,
            this.controlHeight,
            this.controlX,
            this.controlY,
            this.controlWidth,
            this.controlHeight
         );
      }

      float var15 = 12.5F;
      this.renderGuiIcon("S", var2 + 3.5F * var6, this.controlY - 0.5F * var6, var15, var6);
      this.renderOptionLabel(var1, "text", var2 + 15.5F * var6, this.controlY + 1.5F * var6, 7.2F, this.controlX - 4.0F * var6, var3, var5);
   }

   public String jT6lIx97l() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      String var2 = GLFW.glfwGetClipboardString(var1.getWindow().getHandle());
      return var2 == null ? "" : var2;
   }

   public void KiBt2znLpoU() {
      this.setting.setValue(this.value);
      this.value = this.setting.getValue();
      this.cursor = Math.min(this.cursor, this.value.length());
      this.JmaXbY5hB1();
   }

   public void JmaXbY5hB1() {
      this.cachedCursorValue = null;
      this.cachedCursor = -1;
      this.cachedCursorWidth = 0.0F;
   }

   public void YqCmMTuE(String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      GLFW.glfwSetClipboardString(var2.getWindow().getHandle(), var1);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (!this.editing) {
         return false;
      }

      int var2 = var1.key();
      boolean var3 = (var1.modifiers() & 2) != 0;
      if (var3 && var2 == 65) {
         this.selectedAll = true;
         this.cursor = this.value.length();
         return true;
      }

      if (var3 && var2 == 67) {
         this.YqCmMTuE(this.value);
         return true;
      }

      if (var3 && var2 == 86) {
         this.ueaJZoF(this.jT6lIx97l());
         return true;
      }

      if (var2 == 259) {
         if (this.selectedAll) {
            this.value = "";
            this.cursor = 0;
            this.selectedAll = false;
         } else if (this.cursor > 0) {
            this.value = this.value.substring(0, this.cursor - 1) + this.value.substring(this.cursor);
            this.cursor--;
         }

         this.KiBt2znLpoU();
         return true;
      } else if (var2 == 261) {
         if (this.selectedAll) {
            this.value = "";
            this.cursor = 0;
            this.selectedAll = false;
         } else if (this.cursor < this.value.length()) {
            this.value = this.value.substring(0, this.cursor) + this.value.substring(this.cursor + 1);
         }

         this.KiBt2znLpoU();
         return true;
      } else {
         if (var2 == 263) {
            this.cursor = Math.max(0, this.cursor - 1);
            this.selectedAll = false;
            return true;
         }

         if (var2 == 262) {
            this.cursor = Math.min(this.value.length(), this.cursor + 1);
            this.selectedAll = false;
            return true;
         }

         if (var2 == 268) {
            this.cursor = 0;
            this.selectedAll = false;
            return true;
         }

         if (var2 == 269) {
            this.cursor = this.value.length();
            this.selectedAll = false;
            return true;
         }

         if (var2 != 257 && var2 != 335 && var2 != 256) {
            return true;
         }

         this.editing = false;
         this.selectedAll = false;
         return true;
      }
   }

   public float FvtSE7wGuI(float var1) {
      int var2 = Math.min(this.cursor, this.value.length());
      if (this.cachedCursorValue != this.value || this.cachedCursor != var2) {
         this.cachedCursorValue = this.value;
         this.cachedCursor = var2;
         this.cachedCursorWidth = this.textWidth(this.value.substring(0, var2), var1);
      }

      return this.cachedCursorWidth;
   }

   public void ueaJZoF(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.replace("\r", "").replace("\n", " ");
         if (this.selectedAll) {
            this.value = var2;
            this.cursor = this.value.length();
            this.selectedAll = false;
            this.KiBt2znLpoU();
         } else {
            this.value = this.value.substring(0, this.cursor) + var2 + this.value.substring(this.cursor);
            this.cursor = this.cursor + var2.length();
            this.KiBt2znLpoU();
         }
      }
   }

   @Override
   public boolean charTyped(CharInput var1) {
      if (this.editing && var1.isValidChar()) {
         this.ueaJZoF(var1.asString());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      } else if (this.hovered(var1.x(), var1.y(), this.controlX, this.controlY, this.controlWidth, this.controlHeight)) {
         this.editing = true;
         this.selectedAll = false;
         this.cursor = this.value.length();
         return true;
      } else {
         this.editing = false;
         this.selectedAll = false;
         return false;
      }
   }
}
