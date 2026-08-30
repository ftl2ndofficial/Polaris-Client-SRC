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


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

@esYAbDw
public class TSsavaRlojz {
   public static final float CURSOR_WIDTH = 1.5F;
   public float scrollX;
   public float radius;
   public static final float LINE_HEIGHT_MULT = 1.4F;
   public boolean focused;
   public IntConsumer enterCallback;
   public float height;
   public int cursorPos;
   public Consumer<String> changeCallback;
   public float scrollY;
   public long lastBlinkTime;
   public static final FontFamily FONT = FontFamily.INTER_MEDIUM;
   public int selectionColor;
   public int placeholderColor;
   public boolean cursorVisible;
   public static TSsavaRlojz focusedField;
   public float y;
   public float width;
   public int bgColor;
   public boolean suppressNextChar;
   public final Deque<String> undoStack;
   public float preferredCursorX;
   public final Deque<String> redoStack;
   public int cursorColor;
   public float x;
   public int textColor;
   public static final int MAX_UNDO = 100;
   public boolean editable;
   public static final float BASELINE_OFFSET_MULT = 0.36F;
   public boolean multiline;
   public static final float PADDING = 4.0F;
   public boolean selecting;
   public String placeholder;
   public float textSize;
   public int selectionAnchor;
   public Predicate<Character> charFilter;
   public final StringBuilder text;
   public static final long BLINK_INTERVAL = 500L;

   public TSsavaRlojz(float var1, float var2, float var3, float var4, float var5) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      this.radius = var5;
      this.textSize = 12.0F;
      this.text = new StringBuilder();
      this.cursorPos = 0;
      this.selectionAnchor = -1;
      this.editable = true;
      this.multiline = false;
      this.textColor = ColorUtil.WHITE;
      this.cursorColor = ColorUtil.WHITE;
      this.selectionColor = ColorUtil.rgba(60, 120, 255, 80);
      this.bgColor = ColorUtil.rgba(30, 30, 30, 200);
      this.placeholderColor = ColorUtil.rgba(128, 128, 128, 200);
      this.undoStack = new ArrayDeque<>();
      this.redoStack = new ArrayDeque<>();
      this.placeholder = "";
      this.lastBlinkTime = System.currentTimeMillis();
      this.cursorVisible = true;
      this.preferredCursorX = -1.0F;
   }

   public TSsavaRlojz(float var1, float var2, float var3, float var4) {
      this(var1, var2, var3, var4, 0.0F);
   }

   public String RvHPKU3(int var1) {
      int var2 = this.ncV2UtvFt(var1);
      int var3 = this.eRwhpxmscMe(var1);
      return var2 >= var3 ? "" : this.text.substring(var2, var3);
   }

   public void eB8QaVqZs(boolean var1) {
      if (var1) {
         if (!this.selecting) {
            this.selectionAnchor = this.cursorPos;
            this.selecting = true;
         }
      } else {
         this.selecting = false;
         this.selectionAnchor = -1;
      }

      int var2 = this.rzelrRHPl();
      this.cursorPos = this.eRwhpxmscMe(var2);
      String var3 = this.RvHPKU3(var2);
      this.preferredCursorX = GuiRenderUtil.textWidth(FONT, var3, this.textSize);
      this.YN2sfWEIYIoq();
   }

   public int rzelrRHPl() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.cursorPos && var2 < this.text.length(); var2++) {
         if (this.text.charAt(var2) == '\n') {
            var1++;
         }
      }

      return var1;
   }

   public boolean NjsvvYOqjBp() {
      return this.selectionAnchor >= 0 && this.selectionAnchor != this.cursorPos;
   }

   public boolean mouseDragged(double var1, double var3, int var5) {
      if (this.focused && var5 == 0) {
         if (!this.selecting) {
            this.selectionAnchor = this.cursorPos;
            this.selecting = true;
         }

         float var6 = (float)Math.max(this.x + 4.0F, Math.min(this.x + this.width - 4.0F, var1));
         float var7 = this.multiline ? (float)Math.max(this.y + 4.0F, Math.min(this.y + this.height - 4.0F, var3)) : (float)var3;
         this.cursorPos = this.szzxbM8QMHLA(var6, var7);
         this.YN2sfWEIYIoq();
         this.NQZ8iodjJU();
         return true;
      } else {
         return false;
      }
   }

   public void setPlaceholderColor(int var1) {
      this.placeholderColor = var1;
   }

   public float getX() {
      return this.x;
   }

   public void Hg8DAZqcZCbm(char var1) {
      if (this.NjsvvYOqjBp()) {
         this.cfeDmWBumKO();
         this.XnKAWghcOlN();
      } else {
         this.cfeDmWBumKO();
      }

      this.text.insert(this.cursorPos, var1);
      this.cursorPos++;
      this.preferredCursorX = -1.0F;
      this.YN2sfWEIYIoq();
      this.zYv0KeFOzSP();
   }

   public void zYv0KeFOzSP() {
      if (this.changeCallback != null) {
         this.changeCallback.accept(this.text.toString());
      }
   }

   public float getWidth() {
      return this.width;
   }

   public void setMultiline(boolean var1) {
      this.multiline = var1;
   }

   public void j3tUFtABQA(int var1, boolean var2) {
      if (var2) {
         if (!this.selecting) {
            this.selectionAnchor = this.cursorPos;
            this.selecting = true;
         }
      } else {
         this.selecting = false;
         this.selectionAnchor = -1;
      }

      int var3 = this.x6ZCHxaE9tT(this.cursorPos + var1);
      if (var3 != this.cursorPos) {
         this.cursorPos = var3;
         this.preferredCursorX = -1.0F;
      }

      this.YN2sfWEIYIoq();
   }

   public boolean isFocused() {
      return this.focused;
   }

   public void Co4HCTkQaJ() {
      if (this.NjsvvYOqjBp()) {
         this.yKAIOaivvx();
         this.cfeDmWBumKO();
         this.XnKAWghcOlN();
         this.preferredCursorX = -1.0F;
         this.zYv0KeFOzSP();
      }
   }

   public void YN2sfWEIYIoq() {
      this.cursorVisible = true;
      this.lastBlinkTime = System.currentTimeMillis();
   }

   public int qPJoU7B2cm9() {
      if (this.text.length() == 0) {
         return 1;
      }

      int var1 = 1;

      for (int var2 = 0; var2 < this.text.length(); var2++) {
         if (this.text.charAt(var2) == '\n') {
            var1++;
         }
      }

      return var1;
   }

   public boolean isEditable() {
      return this.editable;
   }

   public void setSize(float var1, float var2) {
      this.width = var1;
      this.height = var2;
   }

   public void yKAIOaivvx() {
      if (this.NjsvvYOqjBp()) {
         String var1 = this.text.substring(Math.min(this.cursorPos, this.selectionAnchor), Math.max(this.cursorPos, this.selectionAnchor));
         MinecraftClient.getInstance().keyboard.setClipboard(var1);
      }
   }

   public void setBackgroundColor(int var1) {
      this.bgColor = var1;
   }

   public void FwSLouWVTDj() {
      if (!this.redoStack.isEmpty()) {
         this.undoStack.addLast(this.text.toString());
         if (this.undoStack.size() > 100) {
            this.undoStack.removeFirst();
         }

         String var1 = this.redoStack.removeLast();
         this.text.setLength(0);
         this.text.append(var1);
         this.cursorPos = this.x6ZCHxaE9tT(this.cursorPos);
         this.selectionAnchor = -1;
         this.preferredCursorX = -1.0F;
         this.zYv0KeFOzSP();
      }
   }

   public int szzxbM8QMHLA(float var1, float var2) {
      float var3 = this.UGCAGp();
      float var4 = this.x + 4.0F - this.scrollX;
      float var5 = this.y + 4.0F - this.scrollY;
      int var6 = this.qPJoU7B2cm9();
      int var7 = (int)((var2 - var5) / var3);
      var7 = Math.max(0, Math.min(var6 - 1, var7));
      int var8 = this.ncV2UtvFt(var7);
      int var9 = this.eRwhpxmscMe(var7);
      if (var8 >= var9) {
         return var8;
      }

      String var10 = this.text.substring(var8, var9);
      float var11 = var1 - var4;
      if (var11 <= 0.0F) {
         return var8;
      }

      float var12 = GuiRenderUtil.textWidth(FONT, var10, this.textSize);
      if (var11 >= var12) {
         return var9;
      }

      int var13 = 0;
      int var14 = var10.length();

      while (var13 < var14) {
         int var15 = var13 + var14 >>> 1;
         float var16 = GuiRenderUtil.textWidth(FONT, var10.substring(0, var15), this.textSize);
         if (var16 < var11) {
            var13 = var15 + 1;
         } else {
            var14 = var15;
         }
      }

      return var8 + var13;
   }

   public void setText(String var1) {
      this.text.setLength(0);
      this.text.append(var1);
      this.cursorPos = this.x6ZCHxaE9tT(this.text.length());
      this.selectionAnchor = -1;
      this.scrollX = 0.0F;
      this.scrollY = 0.0F;
      this.undoStack.clear();
      this.redoStack.clear();
      this.preferredCursorX = -1.0F;
      this.zYv0KeFOzSP();
   }

   public void OJswsD2rKaV() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      if (var1 != null && !var1.isEmpty()) {
         String var2;
         if (!this.multiline) {
            var2 = var1.replace("\r\n", "").replace('\r', ' ').replace('\n', ' ');
         } else {
            var2 = var1.replace("\r\n", "\n").replace('\r', '\n');
         }

         if (!var2.isEmpty()) {
            if (this.NjsvvYOqjBp()) {
               this.cfeDmWBumKO();
               this.XnKAWghcOlN();
            } else {
               this.cfeDmWBumKO();
            }

            this.text.insert(this.cursorPos, var2);
            this.cursorPos = this.cursorPos + var2.length();
            this.preferredCursorX = -1.0F;
            this.YN2sfWEIYIoq();
            this.zYv0KeFOzSP();
         }
      }
   }

   public void CWh1ZfFC(int var1, boolean var2) {
      if (this.multiline) {
         if (var2) {
            if (!this.selecting) {
               this.selectionAnchor = this.cursorPos;
               this.selecting = true;
            }
         } else {
            this.selecting = false;
            this.selectionAnchor = -1;
         }

         int var3 = this.rzelrRHPl();
         int var4 = Math.max(0, Math.min(this.qPJoU7B2cm9() - 1, var3 + var1));
         if (var4 != var3) {
            if (this.preferredCursorX < 0.0F) {
               String var5 = this.RvHPKU3(var3);
               int var6 = Math.max(0, Math.min(this.cursorPos - this.ncV2UtvFt(var3), var5.length()));
               this.preferredCursorX = GuiRenderUtil.textWidth(FONT, var5.substring(0, var6), this.textSize);
            }

            int var9 = this.ncV2UtvFt(var4);
            int var10 = this.eRwhpxmscMe(var4);
            String var7 = this.text.substring(var9, var10);
            int var8 = this.oeBPQ5GIGr(var7, this.preferredCursorX);
            this.cursorPos = var9 + var8;
            this.YN2sfWEIYIoq();
         }
      }
   }

   public String getPlaceholder() {
      return this.placeholder;
   }

   public void setSelectionColor(int var1) {
      this.selectionColor = var1;
   }

   public int x6ZCHxaE9tT(int var1) {
      return Math.max(0, Math.min(this.text.length(), var1));
   }

   public void setPosition(float var1, float var2) {
      this.x = var1;
      this.y = var2;
   }

   public void clear() {
      this.setText("");
   }

   public void BjELVdkeWewi() {
      this.selectionAnchor = 0;
      this.cursorPos = this.text.length();
      this.selecting = true;
      this.YN2sfWEIYIoq();
   }

   public void setEnterCallback(IntConsumer var1) {
      this.enterCallback = var1;
   }

   public void HOy1uzyg() {
      if (this.NjsvvYOqjBp()) {
         this.cfeDmWBumKO();
         this.XnKAWghcOlN();
      } else if (this.cursorPos > 0) {
         this.cfeDmWBumKO();
         this.text.deleteCharAt(this.cursorPos - 1);
         this.cursorPos--;
         this.preferredCursorX = -1.0F;
         this.YN2sfWEIYIoq();
         this.zYv0KeFOzSP();
      }
   }

   public void mEzmOUqABtJ() {
      if (this.NjsvvYOqjBp()) {
         this.cfeDmWBumKO();
         this.XnKAWghcOlN();
      } else if (this.cursorPos < this.text.length()) {
         this.cfeDmWBumKO();
         this.text.deleteCharAt(this.cursorPos);
         this.YN2sfWEIYIoq();
         this.zYv0KeFOzSP();
      }
   }

   public int ncV2UtvFt(int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= this.text.length(); var3++) {
         if (var2 == var1) {
            return var3;
         }

         if (var3 < this.text.length() && this.text.charAt(var3) == '\n') {
            var2++;
         }
      }

      return this.text.length();
   }

   public void render(DrawContext var1) {
      int var2 = this.bgColor >>> 24 & 0xFF;
      if (var2 > 8) {
         GuiRenderUtil.rect(this.x, this.y, this.width, this.height, this.radius, this.bgColor);
      }

      float var3 = Math.max(4.0F, 6.0F);
      float var4 = Math.max(2.0F, Math.min(4.0F, (this.height - this.textSize) * 0.5F));
      float var5 = this.x + var3;
      float var6 = this.y + var4;
      float var7 = Math.max(4.0F, this.width - var3 * 2.0F);
      float var8 = Math.max(4.0F, this.height - var4 * 2.0F);
      GuiRenderUtil.pushScissor(var1, var5 - 1.0F, this.y + 1.0F, var7 + 2.0F, this.height - 2.0F);
      float var9 = this.multiline ? this.UGCAGp() : Math.min(this.UGCAGp(), var8);
      int var10 = this.qPJoU7B2cm9();
      this.NQZ8iodjJU();
      float var11 = this.multiline ? var6 - this.scrollY + this.textSize * 0.05F : this.y + (this.height - this.textSize) * 0.5F;
      if (this.text.length() == 0 && !this.focused && this.placeholder != null && !this.placeholder.isEmpty()) {
         GuiRenderUtil.text(FONT, this.placeholder, var5 - this.scrollX, var11, this.textSize, this.placeholderColor);
      }

      if (this.NjsvvYOqjBp()) {
         int var12 = Math.min(this.cursorPos, this.selectionAnchor);
         int var13 = Math.max(this.cursorPos, this.selectionAnchor);

         for (int var14 = 0; var14 < var10; var14++) {
            int var15 = this.ncV2UtvFt(var14);
            int var16 = this.eRwhpxmscMe(var14);
            if (var12 < var16 && var13 > var15) {
               float var17 = this.multiline ? var6 + var14 * var9 - this.scrollY : this.y + (this.height - var9) * 0.5F;
               String var18 = this.RvHPKU3(var14);
               int var19 = Math.max(0, var12 - var15);
               int var20 = Math.min(var18.length(), var13 - var15);
               float var21 = var5 - this.scrollX + GuiRenderUtil.textWidth(FONT, var18.substring(0, var19), this.textSize);
               float var22 = var5 - this.scrollX + GuiRenderUtil.textWidth(FONT, var18.substring(0, var20), this.textSize);
               float var23 = Math.min(var21, var22);
               float var24 = Math.abs(var22 - var21);
               if (var24 > 0.5F) {
                  GuiRenderUtil.rect(var23, var17, var24, var9, 0.0F, this.selectionColor);
               }
            }
         }
      }

      for (int var25 = 0; var25 < var10; var25++) {
         String var27 = this.RvHPKU3(var25);
         if (!var27.isEmpty()) {
            float var28 = var5 - this.scrollX;
            float var30 = this.multiline ? var6 + var25 * var9 - this.scrollY + this.textSize * 0.05F : var11;
            GuiRenderUtil.text(FONT, var27, var28, var30, this.textSize, this.textColor);
         }
      }

      if (this.focused) {
         long var26 = System.currentTimeMillis();
         if (var26 - this.lastBlinkTime > 500L) {
            this.cursorVisible = !this.cursorVisible;
            this.lastBlinkTime = var26;
         }

         if (this.cursorVisible) {
            int var29 = this.rzelrRHPl();
            String var31 = this.RvHPKU3(var29);
            int var32 = Math.max(0, Math.min(this.cursorPos - this.ncV2UtvFt(var29), var31.length()));
            String var33 = var31.substring(0, var32);
            float var34 = var5 - this.scrollX + GuiRenderUtil.textWidth(FONT, var33, this.textSize);
            float var35 = this.multiline ? var6 + var29 * var9 - this.scrollY : this.y + (this.height - Math.min(var9, this.height - 4.0F)) * 0.5F;
            float var36 = this.multiline ? var9 : Math.min(var9, this.height - 4.0F);
            GuiRenderUtil.rect(var34, var35, 1.5F, var36, 0.0F, this.cursorColor);
         }
      }

      GuiRenderUtil.popScissor(var1);
   }

   public void setCharFilter(Predicate<Character> var1) {
      this.charFilter = var1;
   }

   public boolean charTyped(char var1, int var2) {
      if (!this.focused || !this.editable) {
         return false;
      }

      if (this.suppressNextChar) {
         this.suppressNextChar = false;
         return true;
      }

      if (var1 != '\r' && var1 != '\n') {
         if (this.charFilter != null && !this.charFilter.test(var1)) {
            return false;
         }

         this.Hg8DAZqcZCbm(var1);
         return true;
      } else {
         return true;
      }
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      if (var5 == 0 && this.selecting) {
         if (this.cursorPos == this.selectionAnchor) {
            this.selectionAnchor = -1;
         }

         this.selecting = false;
         return this.focused;
      } else {
         return false;
      }
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (!this.isMouseOver(var1, var3)) {
         return false;
      }

      this.setFocused(true);
      if (var5 == 0) {
         this.cursorPos = this.szzxbM8QMHLA((float)var1, (float)var3);
         this.selectionAnchor = -1;
         this.YN2sfWEIYIoq();
         this.preferredCursorX = -1.0F;
      }

      return true;
   }

   public void cfeDmWBumKO() {
      if (this.undoStack.isEmpty() || !this.undoStack.peekLast().equals(this.text.toString())) {
         this.undoStack.addLast(this.text.toString());
         if (this.undoStack.size() > 100) {
            this.undoStack.removeFirst();
         }
      }

      this.redoStack.clear();
   }

   public void setTextColor(int var1) {
      this.textColor = var1;
   }

   public void aVEHfoYjEx4(boolean var1) {
      if (var1) {
         if (!this.selecting) {
            this.selectionAnchor = this.cursorPos;
            this.selecting = true;
         }
      } else {
         this.selecting = false;
         this.selectionAnchor = -1;
      }

      this.cursorPos = this.ncV2UtvFt(this.rzelrRHPl());
      this.preferredCursorX = 0.0F;
      this.YN2sfWEIYIoq();
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.focused && this.editable) {
         long var4 = GLFW.glfwGetCurrentContext();
         boolean var6 = GLFW.glfwGetKey(var4, 341) == 1 || GLFW.glfwGetKey(var4, 345) == 1;
         boolean var7 = GLFW.glfwGetKey(var4, 340) == 1 || GLFW.glfwGetKey(var4, 344) == 1;
         boolean var8 = true;
         if (var6) {
            switch (var1) {
               case 65:
                  this.BjELVdkeWewi();
                  break;
               case 67:
                  this.yKAIOaivvx();
                  break;
               case 86:
                  this.OJswsD2rKaV();
                  break;
               case 88:
                  this.Co4HCTkQaJ();
                  break;
               case 89:
                  this.FwSLouWVTDj();
                  break;
               case 90:
                  this.AJOqQFct();
                  break;
               default:
                  var8 = false;
            }
         } else {
            switch (var1) {
               case 256:
                  this.setFocused(false);
                  break;
               case 257:
               case 335:
                  if (this.multiline) {
                     this.Hg8DAZqcZCbm('\n');
                  } else if (this.enterCallback != null) {
                     this.enterCallback.accept(this.qPJoU7B2cm9());
                  }

                  this.suppressNextChar = true;
                  break;
               case 259:
                  this.HOy1uzyg();
                  break;
               case 261:
                  this.mEzmOUqABtJ();
                  break;
               case 262:
                  this.j3tUFtABQA(1, var7);
                  break;
               case 263:
                  this.j3tUFtABQA(-1, var7);
                  break;
               case 264:
                  if (this.multiline) {
                     this.CWh1ZfFC(1, var7);
                  } else {
                     var8 = false;
                  }
                  break;
               case 265:
                  if (this.multiline) {
                     this.CWh1ZfFC(-1, var7);
                  } else {
                     var8 = false;
                  }
                  break;
               case 268:
                  this.aVEHfoYjEx4(var7);
                  break;
               case 269:
                  this.eB8QaVqZs(var7);
                  break;
               default:
                  var8 = false;
            }
         }

         if (var6 && (var1 == 86 || var1 == 67 || var1 == 88 || var1 == 90 || var1 == 89)) {
            this.suppressNextChar = true;
         }

         return var8;
      } else {
         return false;
      }
   }

   public float getY() {
      return this.y;
   }

   public void setChangeCallback(Consumer<String> var1) {
      this.changeCallback = var1;
   }

   public void setTextSize(float var1) {
      this.textSize = var1;
   }

   public void setFocused(boolean var1) {
      if (this.focused != var1) {
         this.focused = var1;
         if (var1) {
            focusedField = this;
            this.cursorVisible = true;
            this.lastBlinkTime = System.currentTimeMillis();
            this.preferredCursorX = -1.0F;
         } else if (focusedField == this) {
            focusedField = null;
         }
      }
   }

   public void AJOqQFct() {
      if (!this.undoStack.isEmpty()) {
         if (!this.NjsvvYOqjBp()) {
            this.selectionAnchor = -1;
         }

         this.redoStack.addLast(this.text.toString());
         if (this.redoStack.size() > 100) {
            this.redoStack.removeFirst();
         }

         String var1 = this.undoStack.removeLast();
         this.text.setLength(0);
         this.text.append(var1);
         this.cursorPos = this.x6ZCHxaE9tT(this.cursorPos);
         this.selectionAnchor = -1;
         this.preferredCursorX = -1.0F;
         this.zYv0KeFOzSP();
      }
   }

   public int eRwhpxmscMe(int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.text.length(); var3++) {
         if (this.text.charAt(var3) == '\n') {
            if (var2 == var1) {
               return var3;
            }

            var2++;
         }
      }

      return var2 == var1 ? this.text.length() : this.text.length();
   }

   public void setEditable(boolean var1) {
      this.editable = var1;
   }

   public float getTextSize() {
      return this.textSize;
   }

   public boolean isMouseOver(double var1, double var3) {
      return var1 >= this.x && var1 <= this.x + this.width && var3 >= this.y && var3 <= this.y + this.height;
   }

   public void setPlaceholder(String var1) {
      this.placeholder = var1;
   }

   public void XnKAWghcOlN() {
      int var1 = Math.min(this.cursorPos, this.selectionAnchor);
      int var2 = Math.max(this.cursorPos, this.selectionAnchor);
      this.text.delete(var1, var2);
      this.cursorPos = var1;
      this.selectionAnchor = -1;
      this.preferredCursorX = -1.0F;
   }

   public boolean isMultiline() {
      return this.multiline;
   }

   public float UGCAGp() {
      return this.textSize * 1.4F;
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (this.focused && this.multiline && this.isMouseOver(var1, var3)) {
         float var7 = this.qPJoU7B2cm9() * this.UGCAGp();
         float var8 = this.height - 8.0F;
         float var9 = Math.max(0.0F, var7 - var8);
         this.scrollY = (float)Math.max(0.0, Math.min(var9, this.scrollY - var5 * this.UGCAGp() * 3.0));
         return true;
      } else {
         return false;
      }
   }

   public void setCursorColor(int var1) {
      this.cursorColor = var1;
   }

   public int oeBPQ5GIGr(String var1, float var2) {
      if (var1 != null && !var1.isEmpty()) {
         if (var2 <= 0.0F) {
            return 0;
         }

         float var3 = GuiRenderUtil.textWidth(FONT, var1, this.textSize);
         if (var2 >= var3) {
            return var1.length();
         }

         int var4 = 0;
         int var5 = var1.length();

         while (var4 < var5) {
            int var6 = var4 + var5 >>> 1;
            float var7 = GuiRenderUtil.textWidth(FONT, var1.substring(0, var6), this.textSize);
            if (var7 < var2) {
               var4 = var6 + 1;
            } else {
               var5 = var6;
            }
         }

         return var4;
      } else {
         return 0;
      }
   }

   public float getHeight() {
      return this.height;
   }

   public String getText() {
      return this.text.toString();
   }

   public void NQZ8iodjJU() {
      float var1 = this.UGCAGp();
      float var2 = this.x + 4.0F;
      float var3 = this.y + 4.0F;
      float var4 = this.width - 8.0F;
      float var5 = this.height - 8.0F;
      int var6 = this.rzelrRHPl();
      int var7 = this.ncV2UtvFt(var6);
      String var8 = this.RvHPKU3(var6);
      int var9 = Math.max(0, Math.min(this.cursorPos - var7, var8.length()));
      String var10 = var8.substring(0, var9);
      float var11 = GuiRenderUtil.textWidth(FONT, var10, this.textSize);
      float var12 = var6 * var1;
      float var13 = var2 - this.scrollX + var11;
      if (var13 < var2) {
         this.scrollX += var2 - var13;
      } else if (var13 + 1.5F > var2 + var4) {
         this.scrollX -= var13 + 1.5F - (var2 + var4);
      }

      if (this.multiline) {
         float var14 = var3 - this.scrollY + var12;
         if (var14 < var3) {
            this.scrollY += var3 - var14;
         } else if (var14 + var1 > var3 + var5) {
            this.scrollY -= var14 + var1 - (var3 + var5);
         }

         float var15 = this.qPJoU7B2cm9() * var1;
         float var16 = Math.max(0.0F, var15 - var5);
         this.scrollY = Math.max(0.0F, Math.min(var16, this.scrollY));
      }

      this.scrollX = Math.max(0.0F, this.scrollX);
   }
}
