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
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

@dtp3NYrM8Z
public final class Wlos4BXumtNcMkF {
   public final sKLQwTagTtoIZm focusAnimation = lg2iJxzWMkOQ8.createAnimation(180, lRPvEPWyeCfKmH.BACKWARDS);
   public static final float TEXT_SIZE = 7.0F;
   public long lastUpdateMs;
   public float cursorBlink;
   public float targetTextScroll;
   public String text = "";
   public int cursor;
   public float textScroll;
   public float focus;
   public boolean active;

   public Wlos4BXumtNcMkF() {
      this.lastUpdateMs = System.currentTimeMillis();
   }

   public void pKovro() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.getWindow() != null) {
         this.ETClWISktD(GLFW.glfwGetClipboardString(var1.getWindow().getHandle()));
      }
   }

   public float getSearchFocusAnimation() {
      return this.focus;
   }

   public void setSearchActive(boolean var1) {
      this.active = var1;
      this.cursor = Math.max(0, Math.min(this.cursor, this.text.length()));
   }

   public void updateAnimations() {
      long var1 = System.currentTimeMillis();
      float var3 = Math.min((float)(var1 - this.lastUpdateMs) / 1000.0F, 0.1F);
      this.lastUpdateMs = var1;
      this.focusAnimation.setDirection(this.active ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      this.focus = lg2iJxzWMkOQ8.clamp(this.focusAnimation.getOutput().floatValue(), 0.0F, 1.0F);
      if (this.active) {
         this.cursorBlink += var3 * 2.0F;
         if (this.cursorBlink > 1.0F) {
            this.cursorBlink--;
         }
      } else {
         this.targetTextScroll = 0.0F;
      }

      this.textScroll = this.textScroll + (this.targetTextScroll - this.textScroll) * lg2iJxzWMkOQ8.clamp(var3 * 12.0F, 0.0F, 1.0F);
   }

   public boolean handleSearchChar(CharInput var1) {
      if (this.active && var1.isValidChar()) {
         this.ETClWISktD(var1.asString());
         return true;
      } else {
         return false;
      }
   }

   public int getSearchCursorPosition() {
      return this.cursor;
   }

   public boolean isSearchActive() {
      return this.active;
   }

   public float getSearchCursorBlink() {
      return this.cursorBlink;
   }

   public boolean handleSearchKey(KeyInput var1) {
      if (!this.active) {
         return false;
      }

      boolean var2 = (var1.modifiers() & 2) != 0;
      if (var2 && var1.key() == 86) {
         this.pKovro();
         return true;
      }

      if (var2 && var1.key() == 88) {
         this.basSJIRKskBe();
         return true;
      }

      switch (var1.key()) {
         case 256:
            this.setSearchActive(false);
            return true;
         case 257:
         case 335:
            return true;
         case 259:
            if (this.cursor > 0) {
               this.text = this.text.substring(0, this.cursor - 1) + this.text.substring(this.cursor);
               this.cursor--;
               this.ELN7zS();
            }

            return true;
         case 261:
            if (this.cursor < this.text.length()) {
               this.text = this.text.substring(0, this.cursor) + this.text.substring(this.cursor + 1);
               this.ELN7zS();
            }

            return true;
         case 262:
            this.cursor = Math.min(this.text.length(), this.cursor + 1);
            return true;
         case 263:
            this.cursor = Math.max(0, this.cursor - 1);
            return true;
         case 268:
            this.cursor = 0;
            return true;
         case 269:
            this.cursor = this.text.length();
            return true;
         default:
            return false;
      }
   }

   public void ELN7zS() {
      if (ClientSoundsModule.allowSearchTypingSound()) {
         vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.SEARCH_TYPING, 1.0F, 1.0F);
      }
   }

   public String getSearchText() {
      return this.text;
   }

   public void basSJIRKskBe() {
      if (!this.text.isEmpty()) {
         this.text = "";
         this.cursor = 0;
         this.textScroll = 0.0F;
         this.targetTextScroll = 0.0F;
         this.ELN7zS();
      }
   }

   public void updateSearchTextScroll(float var1, float var2) {
      if (this.active && !(var2 <= var1)) {
         String var3 = this.text.substring(0, Math.max(0, Math.min(this.cursor, this.text.length())));
         float var4 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var3, 7.0F);
         if (var4 - this.targetTextScroll > var1 - 2.0F) {
            this.targetTextScroll = var4 - var1 + 2.0F;
         } else if (var4 - this.targetTextScroll < 0.0F) {
            this.targetTextScroll = var4;
         }

         this.targetTextScroll = Math.max(0.0F, Math.min(this.targetTextScroll, Math.max(0.0F, var2 - var1)));
      } else {
         this.targetTextScroll = 0.0F;
      }
   }

   public float getSearchTextScrollOffset() {
      return this.textScroll;
   }

   public void ETClWISktD(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.replace("\n", "").replace("\r", "").replace("\t", "");
         if (!var2.isEmpty()) {
            this.text = this.text.substring(0, this.cursor) + var2 + this.text.substring(this.cursor);
            this.cursor = this.cursor + var2.length();
            this.ELN7zS();
         }
      }
   }
}
