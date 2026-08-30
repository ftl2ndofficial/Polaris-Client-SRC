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


import net.minecraft.client.network.PlayerListEntry;

@dtp3NYrM8Z
@VaQXV
public final class awHRyXDtgN extends qy08BEOirmQ {
   public static final double BPS_SMOOTHING = 0.05;
   public double displayBps;
   public final ModeSetting showPing;
   public float cachedFpsValueWidth;
   public float cachedBpsValueWidth;
   public float wyText;
   public float cachedZValueWidth;
   public long lastBpsTime;
   public static final float ICON_SIZE = 9.0F;
   public float cachedYValueWidth;
   public String cachedYValue;
   public String cachedXValue;
   public double currentBps;
   public static final long CACHE_UPDATE_INTERVAL = 100L;
   public static final float HEIGHT = 16.0F;
   public double lastZ;
   public String cachedBpsValue;
   public String cachedPingValue;
   public float cachedPingValueWidth;
   public static final float PADDING = 6.0F;
   public float wxText;
   public String cachedFpsValue;
   public float cachedXValueWidth;
   public double targetBps;
   public static final float FONT_SMALL = 4.5F;
   public final zxqxHGXdTV panelAnimation;
   public final ModeSetting showCoords;
   public long lastCacheUpdate;
   public String cachedZValue;
   public double lastX = 0.0;
   public float wbpsText;
   public static final double DISPLAY_SMOOTHING = 0.03;
   public static final float FONT_SIZE = 6.0F;
   public final ModeSetting showBps;
   public final ModeSetting showFps;
   public float wzText;

   public awHRyXDtgN() {
      super("info", "Info", 5.0F, 5.0F, 240.0F, 18.0F);
      this.lastZ = 0.0;
      this.currentBps = 0.0;
      this.displayBps = 0.0;
      this.targetBps = 0.0;
      this.lastBpsTime = 0L;
      this.cachedXValue = "0";
      this.cachedYValue = "0";
      this.cachedZValue = "0";
      this.cachedBpsValue = "0.00";
      this.lastCacheUpdate = 0L;
      this.cachedXValueWidth = 0.0F;
      this.cachedYValueWidth = 0.0F;
      this.cachedZValueWidth = 0.0F;
      this.cachedBpsValueWidth = 0.0F;
      this.wxText = -1.0F;
      this.wyText = -1.0F;
      this.wzText = -1.0F;
      this.wbpsText = -1.0F;
      this.cachedFpsValue = "60";
      this.cachedPingValue = "0";
      this.cachedFpsValueWidth = 0.0F;
      this.cachedPingValueWidth = 0.0F;
      this.panelAnimation = new zxqxHGXdTV();
      this.showCoords = new ModeSetting("Показывать координаты", "show_coords", true);
      this.showBps = new ModeSetting("Показывать BPS", "show_bps", true);
      this.showFps = new ModeSetting("Показывать FPS", "show_fps", true);
      this.showPing = new ModeSetting("Показывать Ping", "show_ping", true);
   }

   public String Xj3S46E0Z() {
      if (this.mc.player != null && this.mc.getNetworkHandler() != null) {
         PlayerListEntry var1 = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
         if (var1 != null) {
            return Integer.toString(Math.max(0, var1.getLatency()));
         }
      }

      return "0";
   }

   public float WrO6zWFx0(String var1, String var2, float var3, float var4, int var5, int var6) {
      if (!var1.isEmpty()) {
         GuiRenderUtil.text(TEXT_FONT, var1, var3, var4, 6.0F, var5);
         float var7 = GuiRenderUtil.textWidth(TEXT_FONT, var1, 6.0F);
         var3 += var7 + 2.0F;
      }

      GuiRenderUtil.text(TEXT_FONT, var2, var3, var4, 6.0F, var6);
      float var8 = GuiRenderUtil.textWidth(TEXT_FONT, var2, 6.0F);
      return var3 + var8;
   }

   public double a2j1Xhws(double var1, double var3) {
      return Math.round(var1 / var3) * var3;
   }

   public static String ASSk2XQxE(double var0) {
      boolean var2 = var0 < 0.0;
      if (var2) {
         var0 = -var0;
      }

      long var3 = (long)var0;
      long var5 = (long)((var0 - var3) * 100.0 + 0.5);
      if (var5 >= 100L) {
         var3++;
         var5 -= 100L;
      }

      StringBuilder var7 = new StringBuilder(8);
      if (var2) {
         var7.append('-');
      }

      var7.append(var3).append('.');
      if (var5 < 10L) {
         var7.append('0');
      }

      var7.append(var5);
      return var7.toString();
   }

   @Override
   public void render() {
      if (this.mc.player != null) {
         this.rPeTY2pW36P();
         long var1 = System.currentTimeMillis();
         boolean var3 = true;
         this.panelAnimation.update();
         this.panelAnimation.run(var3 ? 1.0 : 0.0, 0.24F, var3 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
         float var4 = this.panelAnimation.get();
         this.contentVisible(var4 > 0.01F);
         if (!(var4 <= 0.01F)) {
            if (var1 - this.lastCacheUpdate > 100L) {
               int var5 = (int)this.mc.player.getX();
               int var6 = (int)this.mc.player.getY();
               int var7 = (int)this.mc.player.getZ();
               String var8 = Integer.toString(var5);
               String var9 = Integer.toString(var6);
               String var10 = Integer.toString(var7);
               if (!var8.equals(this.cachedXValue)) {
                  this.cachedXValue = var8;
                  this.cachedXValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var8, 6.0F);
               }

               if (!var9.equals(this.cachedYValue)) {
                  this.cachedYValue = var9;
                  this.cachedYValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var9, 6.0F);
               }

               if (!var10.equals(this.cachedZValue)) {
                  this.cachedZValue = var10;
                  this.cachedZValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var10, 6.0F);
               }

               String var11 = ASSk2XQxE(this.a2j1Xhws(this.displayBps, 0.5));
               if (!var11.equals(this.cachedBpsValue)) {
                  this.cachedBpsValue = var11;
                  this.cachedBpsValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var11, 6.0F);
               }

               String var12 = Integer.toString(this.mc.getCurrentFps());
               if (!var12.equals(this.cachedFpsValue)) {
                  this.cachedFpsValue = var12;
                  this.cachedFpsValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var12, 6.0F);
               }

               String var13 = this.Xj3S46E0Z();
               if (!var13.equals(this.cachedPingValue)) {
                  this.cachedPingValue = var13;
                  this.cachedPingValueWidth = GuiRenderUtil.textWidth(TEXT_FONT, var13, 6.0F);
               }

               this.lastCacheUpdate = var1;
            }

            boolean var24 = this.showCoords.getValue();
            boolean var25 = this.showBps.getValue();
            boolean var26 = this.showFps.getValue();
            boolean var27 = this.showPing.getValue();
            float var28 = 6.0F;
            float var29 = var28;
            float var31 = 0.0F;
            if (var24) {
               var31 = 13.0F + this.cachedXValueWidth + 8.0F + this.cachedYValueWidth + 8.0F + this.cachedZValueWidth + 4.0F;
               var29 += var31 + 8.0F;
            }

            float var33 = 0.0F;
            if (var25) {
               var33 = 13.0F + this.cachedBpsValueWidth + 2.0F + GuiRenderUtil.textWidth(TEXT_FONT, "bps", 4.5F) + 4.0F;
               var29 += var33 + 8.0F;
            }

            float var35 = 0.0F;
            if (var26) {
               var35 = 13.0F + this.cachedFpsValueWidth + 2.0F + GuiRenderUtil.textWidth(TEXT_FONT, "fps", 4.5F) + 4.0F;
               var29 += var35 + 8.0F;
            }

            float var14 = 0.0F;
            if (var27) {
               var14 = 13.0F + this.cachedPingValueWidth + 2.0F + GuiRenderUtil.textWidth(TEXT_FONT, "ms", 4.5F) + 4.0F;
               var29 += var14 + 8.0F;
            }

            var29 = Math.max(40.0F, var29 + 6.0F);
            float var15 = this.drag.x;
            float var16 = this.drag.y;
            this.size(var29, 16.0F);
            int var17 = (int)(235.0F * var4);
            drawPanel(var15, var16, var29, 16.0F, var17, 5.0F);
            float var18 = var16 + 5.0F - 0.5F;
            float var19 = var16 + 3.5F;
            float var20 = var15 + var28;
            int var21 = withAlpha(accentColor(), (int)(255.0F * var4));
            int var22 = withAlpha(TEXT_COLOR, (int)(255.0F * var4));
            int var23 = withAlpha(TEXT_SECONDARY, (int)(200.0F * var4));
            if (var24) {
               GuiRenderUtil.image("icons/menu/new/earth.png", var20, var19, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F, var21);
               var20 += 13.0F;
               var20 = this.WrO6zWFx0("X", this.cachedXValue, var20, var18, var23, var22);
               var20 += 4.0F;
               var20 = this.WrO6zWFx0("Y", this.cachedYValue, var20, var18, var23, var22);
               var20 += 4.0F;
               var20 = this.WrO6zWFx0("Z", this.cachedZValue, var20, var18, var23, var22);
               var20 += 6.0F;
               if (var25 || var26 || var27) {
                  GuiRenderUtil.rect(var20, var16 + 4.0F, 1.0F, 8.0F, 0.5F, withAlpha(BORDER_COLOR, (int)(180.0F * var4)));
                  var20 += 6.0F;
               }
            }

            if (var25) {
               GuiRenderUtil.image("icons/menu/new/bolt.png", var20, var19, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F, var21);
               var20 += 13.0F;
               GuiRenderUtil.text(TEXT_FONT, this.cachedBpsValue, var20, var18, 6.0F, var22);
               var20 += this.cachedBpsValueWidth + 2.0F;
               GuiRenderUtil.text(TEXT_FONT, "bps", var20, var18 + 0.7F, 4.5F, var23);
               var20 += GuiRenderUtil.textWidth(TEXT_FONT, "bps", 4.5F) + 4.0F;
               var20 += 2.0F;
               if (var26 || var27) {
                  GuiRenderUtil.rect(var20, var16 + 4.0F, 1.0F, 8.0F, 0.5F, withAlpha(BORDER_COLOR, (int)(180.0F * var4)));
                  var20 += 6.0F;
               }
            }

            if (var26) {
               GuiRenderUtil.image("icons/menu/new/computer.png", var20, var19, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F, var21);
               var20 += 13.0F;
               GuiRenderUtil.text(TEXT_FONT, this.cachedFpsValue, var20, var18, 6.0F, var22);
               var20 += this.cachedFpsValueWidth + 2.0F;
               GuiRenderUtil.text(TEXT_FONT, "fps", var20, var18 + 0.7F, 4.5F, var23);
               var20 += GuiRenderUtil.textWidth(TEXT_FONT, "fps", 4.5F) + 4.0F;
               var20 += 2.0F;
               if (var27) {
                  GuiRenderUtil.rect(var20, var16 + 4.0F, 1.0F, 8.0F, 0.5F, withAlpha(BORDER_COLOR, (int)(180.0F * var4)));
                  var20 += 6.0F;
               }
            }

            if (var27) {
               GuiRenderUtil.image("icons/menu/new/cloud.png", var20, var19, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F, var21);
               var20 += 13.0F;
               GuiRenderUtil.text(TEXT_FONT, this.cachedPingValue, var20, var18, 6.0F, var22);
               var20 += this.cachedPingValueWidth + 2.0F;
               GuiRenderUtil.text(TEXT_FONT, "ms", var20, var18 + 0.7F, 4.5F, var23);
            }
         }
      }
   }

   public float Mdn0yb6gRrj(float var1, float var2, float var3) {
      float var4 = var2 + 8.0F - 3.0F;
      GuiRenderUtil.rect(var1 + 4.0F, var4, 1.0F, 6.0F, 1.0F, withAlpha(BORDER_COLOR, (int)(180.0F * var3)));
      return var1 + 12.0F;
   }

   public void rPeTY2pW36P() {
      long var1 = System.currentTimeMillis();
      long var3 = var1 - this.lastBpsTime;
      if (this.lastBpsTime > 0L && var3 > 0L && var3 < 1000L) {
         double var5 = this.mc.player.getX() - this.lastX;
         double var7 = this.mc.player.getZ() - this.lastZ;
         double var9 = Math.sqrt(var5 * var5 + var7 * var7);
         double var11 = var9 / (var3 / 1000.0);
         this.currentBps = this.currentBps + (var11 - this.currentBps) * 0.05;
         this.targetBps = this.a2j1Xhws(this.currentBps, 0.5);
      }

      this.displayBps = this.displayBps + (this.targetBps - this.displayBps) * 0.03;
      this.lastX = this.mc.player.getX();
      this.lastZ = this.mc.player.getZ();
      this.lastBpsTime = var1;
   }
}
