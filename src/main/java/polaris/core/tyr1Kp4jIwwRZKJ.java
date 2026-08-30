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


import java.util.Locale;

@SRt3sbY
@Ml5nP
@esYAbDw
public final class tyr1Kp4jIwwRZKJ extends qy08BEOirmQ {
   public final zxqxHGXdTV showAnim = new zxqxHGXdTV();
   public final zxqxHGXdTV pulseAnim = new zxqxHGXdTV();

   public tyr1Kp4jIwwRZKJ() {
      super("aistatus", "AI Status", 140.0F, 52.0F, 220.0F, 48.0F);
   }

   @Override
   public void render() {
      if (this.mc.player != null && this.mc.world != null) {
         tWkTHKkNyjDY var1 = AaIaeWV9fwmjabWI.resolve11();
         AuraModule var2 = AuraModule.getInstance();
         boolean var3 = var2 != null && var2.isEnabled() && var2.mode.is("AI")
            || AaIaeWV9fwmjabWI.isFlag()
            || var1.training()
            || System.currentTimeMillis() - var1.updatedAtMs() < 2000L;
         float var4 = this.contentAlpha(var3);
         if (!(var4 <= 0.01F)) {
            String var5 = "AI Aura";
            String var6 = var1.text();
            String var7 = "Frames " + var1.queuedRecords() + "  Saved " + var1.writtenRecords();
            float var8 = Math.max(
               160.0F,
               Math.max(
                  GuiRenderUtil.textWidth(FontFamily.BOLD, var5, 11.0F) + GuiRenderUtil.textWidth(FontFamily.BOLD, var6, 9.0F) + 56.0F,
                  GuiRenderUtil.textWidth(FontFamily.BOLD, var7, 8.0F) + 48.0F
               )
            );
            this.size(var8, 48.0F);
            float var9 = this.drag.x;
            float var10 = this.drag.y;
            int var11 = this.MF2HAPOEZ(var1, var4);
            drawPanel(var9, var10, var8, 48.0F, (int)(230.0F * var4), 8.0F);
            boolean var12 = var1.training() || var6.toLowerCase(Locale.ROOT).contains("recording") || var6.toLowerCase(Locale.ROOT).contains("replay");
            this.pulseAnim.update();
            this.pulseAnim.run(var12 ? 1.0 : 0.0, 0.2F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
            float var13 = this.pulseAnim.get() * (0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 180.0));
            float var14 = var9 + 18.0F;
            float var15 = var10 + 24.0F;
            int var16 = var11 >> 16 & 0xFF;
            int var17 = var11 >> 8 & 0xFF;
            int var18 = var11 & 0xFF;
            GuiRenderUtil.rect(
               var14 - 6.0F - var13 * 3.0F,
               var15 - 6.0F - var13 * 3.0F,
               12.0F + var13 * 6.0F,
               12.0F + var13 * 6.0F,
               6.0F + var13 * 3.0F,
               ColorUtil.rgba(var16, var17, var18, (int)(42.0F * var4 * (1.0F - var13 * 0.5F)))
            );
            GuiRenderUtil.rect(var14 - 3.0F, var15 - 3.0F, 6.0F, 6.0F, 3.0F, var11);
            GuiRenderUtil.text(FontFamily.BOLD, var5, var9 + 32.0F, var10 + 12.0F, 11.0F, ColorUtil.rgba(245, 248, 255, (int)(246.0F * var4)));
            float var19 = GuiRenderUtil.textWidth(FontFamily.BOLD, var6, 9.0F);
            GuiRenderUtil.text(FontFamily.BOLD, var6, var9 + var8 - 12.0F - var19, var10 + 13.0F, 9.0F, ColorUtil.rgba(200, 208, 220, (int)(220.0F * var4)));
            GuiRenderUtil.text(FontFamily.BOLD, var7, var9 + 32.0F, var10 + 30.0F, 8.0F, ColorUtil.rgba(155, 165, 180, (int)(165.0F * var4)));
         }
      } else {
         this.contentVisible(false);
      }
   }

   public int MF2HAPOEZ(tWkTHKkNyjDY var1, float var2) {
      String var3 = var1.text().toLowerCase(Locale.ROOT);
      int var4 = (int)(255.0F * var2);
      if (var3.contains("failed") || var3.contains("error") || var3.contains("missing")) {
         return ColorUtil.rgba(255, 96, 112, var4);
      } else if (var1.training()) {
         return ColorUtil.rgba(255, 198, 92, var4);
      } else if (var1.loadingModel()) {
         return ColorUtil.rgba(120, 176, 255, var4);
      } else if (var3.contains("recording")) {
         return ColorUtil.rgba(92, 235, 182, var4);
      } else {
         return !var3.contains("replay") && !var3.contains("ready") && !var3.contains("brain")
            ? ColorUtil.rgba(120, 180, 255, var4)
            : ColorUtil.rgba(128, 226, 255, var4);
      }
   }
}
