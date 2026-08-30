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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;

@dtp3NYrM8Z
@SRt3sbY
@Ml5nP
public final class eGsgai5qLnMkTdJjy {
   public final zxqxHGXdTV bobAnimation;
   public long frameTimeMillis;
   public boolean bobDown;
   public float frameBobOffset;
   public final Map<eiyYPWDMgOTjQly, tcBibe7ToZ3Cpf> distanceStates;
   public final gKfXvnWjwq style = new gKfXvnWjwq();
   public final List<wPYeuABMtrs> entries;
   public boolean bobStarted;

   public eGsgai5qLnMkTdJjy() {
      this.bobAnimation = new zxqxHGXdTV();
      this.entries = new ArrayList<>();
      this.distanceStates = new HashMap<>();
   }

   public void beginFrame() {
      this.entries.clear();
      this.frameTimeMillis = System.currentTimeMillis();
      this.rvrqAfvBE6q();
      this.frameBobOffset = this.QZBpsP();
   }

   public boolean pCP3DJo1eWIy(float var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = var2;
      float var8 = var2 + var4 + this.style.accentOffsetY + this.style.accentSize + Math.abs(this.style.bobAmplitude);
      float var9 = this.style.offscreenMargin;
      return var1 + var3 < -var9 || var1 > var5 + var9 || var8 < -var9 || var7 > var6 + var9;
   }

   public float osBKkrYoEr1N(float var1, float var2, float var3) {
      return MathHelper.clamp(var3, 0.0F, Math.max(0.0F, Math.min(var1, var2) * 0.5F));
   }

   public void renderQueued(DrawContext var1) {
      if (var1 != null && !this.entries.isEmpty()) {
         for (wPYeuABMtrs var3 : this.entries) {
            this.PpJ8CpXfwWAr(var3);
         }

         var1.createNewRootLayer();
         GuiRenderUtil.beginFrame(var1);

         for (wPYeuABMtrs var5 : this.entries) {
            this.oGR9i6UuFJ(var5);
         }

         var1.createNewRootLayer();
         GuiRenderUtil.beginFrame(var1);
      }
   }

   public String sMgppb(int var1) {
      return String.format(Locale.ROOT, "%dm", Math.max(0, var1));
   }

   public void queue(MinecraftClient var1, dA6MGdHTJSPY var2, j3vDeeXg4AL8wrx var3, double var4) {
      if (var1 != null && var1.getWindow() != null && var2 != null && var3 != null) {
         if (Double.isFinite(var3.x) && Double.isFinite(var3.y) && Double.isFinite(var3.z) && !(var3.z < 0.0)) {
            tcBibe7ToZ3Cpf var6 = this.distanceStates.computeIfAbsent(eiyYPWDMgOTjQly.HRYPPLEKh2(var2), var0 -> new tcBibe7ToZ3Cpf());
            int var7 = var6.MDcpppTUM(var4, this.frameTimeMillis, this.style);
            String var8 = var2.name();
            String var9 = " - ";
            String var10 = this.sMgppb(var7);
            float var11 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var8, this.style.textSize);
            float var12 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var9, this.style.textSize);
            float var13 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var10, this.style.textSize);
            float var14 = var6.EtwJJxYx0(Math.max(var13, this.PbB9akkgWws()));
            float var15 = var11 + var12 + var14 + this.style.paddingX * 2.0F;
            float var16 = this.style.height;
            int var17 = var1.getWindow().getScaledWidth();
            int var18 = var1.getWindow().getScaledHeight();
            float var19 = (float)var3.x;
            float var20 = (float)var3.y;
            float var21 = var19 - var15 * 0.5F;
            float var22 = var20 - var16 * 0.5F;
            if (!this.pCP3DJo1eWIy(var21, var22, var15, var16, var17, var18)) {
               Wzxsu34DH5oSJ var23 = var6.s4FcztWuwuYA(var19, var20, this.frameTimeMillis, this.style);
               float var24 = var23.x;
               float var25 = var23.y;
               float var26 = var24 - var15 * 0.5F;
               float var27 = var25 - var16 * 0.5F;
               if (this.style.snapLabelToPixel) {
                  var26 = Math.round(var26);
                  var27 = Math.round(var27);
                  var24 = var26 + var15 * 0.5F;
               }

               float var28 = this.osBKkrYoEr1N(var15, var16, this.style.radius);
               float var29 = this.osBKkrYoEr1N(this.style.accentSize, this.style.accentSize, this.style.accentRadius);
               float var30 = var27 + var16 + this.style.accentOffsetY + this.frameBobOffset;
               this.entries.add(new wPYeuABMtrs(var8, var9, var10, var26, var27, var24, var15, var16, var28, var29, var30, var11, var12, var13, var14));
            }
         }
      }
   }

   public void oGR9i6UuFJ(wPYeuABMtrs var1) {
      float var2 = var1.x + this.style.paddingX;
      float var3 = var1.y + this.style.textOffsetY;
      if (this.style.snapTextToPixel) {
         var2 = Math.round(var2);
         var3 = Math.round(var3);
      }

      float var4 = var2 + var1.nameWidth();
      float var5 = var2 + var1.nameWidth() + var1.separatorWidth();
      if (this.style.snapTextToPixel) {
         var4 = Math.round(var4);
         var5 = Math.round(var5);
      }

      int var6 = Math.max(1, this.style.textStrengthPasses);

      for (int var7 = 0; var7 < var6; var7++) {
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.nameText(), var2, var3, this.style.textSize, this.style.textColor);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.separatorText(), var4, var3, this.style.textSize, this.style.textColor);
         GuiRenderUtil.text(FontFamily.SEMIBOLD, var1.distanceText(), var5, var3, this.style.textSize, this.style.textColor);
      }
   }

   public float PbB9akkgWws() {
      int var1 = Math.max(1, this.style.minDistanceIntegerDigits);
      return GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, "8".repeat(var1) + "m", this.style.textSize);
   }

   public gKfXvnWjwq style() {
      return this.style;
   }

   public void PpJ8CpXfwWAr(wPYeuABMtrs var1) {
      float var2 = var1.x;
      float var3 = var1.y;
      float var4 = var1.width();
      float var5 = var1.height();
      float var6 = var1.radius();
      GuiRenderUtil.blur(var2, var3, var4, var5, var6, this.style.blurRadius, 1.0F, this.style.blurColor);
      GuiRenderUtil.rect(var2, var3, var4, var5, var6, this.style.backgroundColor);
      GuiRenderUtil.outline(var2, var3, var4, var5, var6, this.style.outlineWidth, this.style.outlineColor);
      GuiRenderUtil.rect(
         var1.centerX() + this.style.accentOffsetX, var1.accentY(), this.style.accentSize, this.style.accentSize, var1.accentRadius(), this.style.accentColor
      );
   }

   public float QZBpsP() {
      if (this.style.bobEnabled && !(this.style.bobAmplitude <= 0.0F)) {
         if (!this.bobStarted) {
            this.bobStarted = true;
            this.bobDown = true;
            this.bobAnimation.set(-1.0);
            this.bobAnimation.run(1.0, this.style.bobDuration, iWqUxwe7xRJ2JQOd.EXPO_IN_OUT);
         } else if (!this.bobAnimation.isAlive()) {
            this.bobDown = !this.bobDown;
            this.bobAnimation.run(this.bobDown ? 1.0 : -1.0, this.style.bobDuration, iWqUxwe7xRJ2JQOd.EXPO_IN_OUT);
         }

         this.bobAnimation.update();
         return this.bobAnimation.get() * this.style.bobAmplitude;
      } else {
         this.bobStarted = false;
         this.bobAnimation.set(0.0);
         return 0.0F;
      }
   }

   public void rvrqAfvBE6q() {
      Iterator var1 = this.distanceStates.values().iterator();

      while (var1.hasNext()) {
         tcBibe7ToZ3Cpf var2 = (tcBibe7ToZ3Cpf)var1.next();
         if (var2.lastSeenMillis > 0L && this.frameTimeMillis - var2.lastSeenMillis > this.style.distanceStateLifetimeMillis) {
            var1.remove();
         }
      }
   }
}
