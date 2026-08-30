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
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@esYAbDw
@SRt3sbY
public final class F2OmuGCjfepnHdHD0 extends qy08BEOirmQ {
   public float lastHeight;
   public boolean lastPreview;
   public final List<qOmxUfxEyC> bindEntries;
   public final zxqxHGXdTV panelAnimation = new zxqxHGXdTV();
   public static final float CARD_GAP = 3.0F;
   public final List<qOmxUfxEyC> lastBinds;
   private static final String[] PREVIEW_KEYS = new String[]{"A", "B", "C"};
   public static final int PER_ROW = 5;
   public static final float CARD_HEIGHT = 16.0F;
   private static final ItemStack[] PREVIEW_STACKS = new ItemStack[]{
      Items.ENDER_EYE.getDefaultStack(), Items.SUGAR.getDefaultStack(), Items.DRIED_KELP.getDefaultStack()
   };
   public float lastWidth;
   public int lastRows;
   public static final float ITEM_SIZE = 8.0F;
   public int lastCount;
   public static final float CARD_WIDTH = 20.0F;

   public F2OmuGCjfepnHdHD0() {
      super("binds", "Binds", 10.0F, 180.0F, 48.0F, 18.0F);
      this.bindEntries = new ArrayList<>();
      this.lastBinds = new ArrayList<>();
      this.lastRows = 1;
      this.lastWidth = 22.0F;
      this.lastHeight = 19.0F;
   }

   public leWXPW6jhxwbc85M SKdIKzTT() {
      List var1 = this.AFoWphi8a();
      boolean var2 = var1.isEmpty() && this.editPreview();
      boolean var3 = !var1.isEmpty() || var2;
      if (var3) {
         this.cLDVzNheav(var1, var2);
      }

      this.panelAnimation.update();
      this.panelAnimation.run(var3 ? 1.0 : 0.0, 0.24F, var3 ? iWqUxwe7xRJ2JQOd.EXPO_OUT : iWqUxwe7xRJ2JQOd.EXPO_IN, true);
      float var4 = this.panelAnimation.get();
      boolean var5 = !var3 && this.lastCount > 0 && (var4 > 0.01F || this.panelAnimation.isAlive());
      boolean var6 = var3 || var5;
      this.contentVisible(var6);
      if (!var6) {
         return null;
      }

      List var7 = var3 ? var1 : this.lastBinds;
      boolean var8 = var3 ? var2 : this.lastPreview;
      int var9 = var3 ? (var2 ? PREVIEW_STACKS.length : var1.size()) : this.lastCount;
      int var10 = var3 ? Math.max(1, (int)Math.ceil(var9 / 5.0)) : this.lastRows;
      float var11 = var3 ? this.NPhzoRcOD(var1, var2, var9, var10) : this.lastWidth;
      float var12 = var3 ? var10 * 19.0F : this.lastHeight;
      this.size(var11, var12);
      return new leWXPW6jhxwbc85M(var7, var8, var9, var10, var4, this.drag.x, this.drag.y, this.drag.width());
   }

   @Override
   public void render() {
      leWXPW6jhxwbc85M var1 = this.SKdIKzTT();
      if (var1 != null) {
         this.KoNyxEj3e(var1);
      }
   }

   public void KoNyxEj3e(leWXPW6jhxwbc85M var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var1.rows; var3++) {
         int var4 = var3 * 5;
         int var5 = Math.min(var1.count, var4 + 5);
         float var6 = 0.0F;

         for (int var7 = var4; var7 < var5; var7++) {
            var6 += this.do4VuyhFu();
            if (var7 + 1 < var5) {
               var6 += 3.0F;
            }
         }

         float var22 = var1.x + (var1.width - var6) * 0.5F;
         float var8 = var1.y + var3 * 19.0F + 1.5F;

         for (int var9 = var4; var9 < var5 && var2 < var1.count; var9++) {
            ItemStack var10;
            String var11;
            int var12;
            float var13;
            if (var1.preview) {
               var10 = PREVIEW_STACKS[var2];
               var11 = PREVIEW_KEYS[var2];
               var12 = 64;
               var13 = 0.0F;
            } else {
               qOmxUfxEyC var14 = var1.binds.get(var2);
               var10 = var14.stack();
               var11 = this.shortBind(var14.bind());
               var12 = var14.inventoryCount();
               var13 = var14.cooldownProgress();
            }

            float var23 = this.do4VuyhFu();
            boolean var15 = var10 != null && !var10.isEmpty();
            String var16 = var12 > 99 ? "99+" : Integer.toString(Math.max(0, var12));
            float var17 = GuiRenderUtil.textWidth(TEXT_FONT, var16, 5.0F);
            float var18 = 16.0F * clamp(var13, 0.0F, 1.0F);
            float var19 = var22 + (var23 - 8.0F) * 0.5F;
            float var20 = var8 + 4.0F;
            String var21 = this.trimToWidth(var11, TEXT_FONT, 4.8F, var23 - 4.0F);
            drawBackground(var22, var8, var23, 16.0F, Math.round(255.0F * var1.alpha), 4.0F);
            drawShine(var22, var8, var23, 16.0F, 4.0F, var1.alpha);
            if (var15) {
               hZGBvzNjAA4.item(var10, var19, var20, 8.0F, cpvUlEyKyAsTTX.noDecorations(var1.alpha));
            }

            GuiRenderUtil.text(TEXT_FONT, var16, var22 + var23 - var17 - 2.0F, var8 + 8.0F, 5.0F, ColorUtil.multAlpha(TEXT_COLOR, var1.alpha));
            GuiRenderUtil.text(TEXT_FONT, var21, var22 + 2.0F, var8 + 2.0F, 5.0F, ColorUtil.multAlpha(MUTED_COLOR, var1.alpha));
            if (var13 > 0.0F) {
               GuiRenderUtil.rect(var22, var8 + 16.0F - var18, var23, var18, 4.0F, ColorUtil.rgba(0, 0, 0, Math.round(80.0F * var1.alpha)));
            }

            var22 += var23 + 3.0F;
            var2++;
         }
      }
   }

   public List<qOmxUfxEyC> AFoWphi8a() {
      uwxDcxudgh var1 = SEM94wVxyfftRmvERT.getModules();
      if (var1 == null) {
         this.bindEntries.clear();
         return List.of();
      } else {
         return var1.getByType(ServerHelperModule.class).map(this::szlArc).orElse(List.of());
      }
   }

   public float NPhzoRcOD(List<qOmxUfxEyC> var1, boolean var2, int var3, int var4) {
      float var5 = 0.0F;

      for (int var6 = 0; var6 < var4; var6++) {
         int var7 = var6 * 5;
         int var8 = Math.min(var3, var7 + 5);
         float var9 = 0.0F;

         for (int var10 = var7; var10 < var8; var10++) {
            var9 += this.do4VuyhFu();
            if (var10 + 1 < var8) {
               var9 += 3.0F;
            }
         }

         var5 = Math.max(var5, var9);
      }

      return Math.max(22.0F, var5 + 6.0F);
   }

   public void cLDVzNheav(List<qOmxUfxEyC> var1, boolean var2) {
      int var3 = var2 ? PREVIEW_STACKS.length : var1.size();
      int var4 = Math.max(1, (int)Math.ceil(var3 / 5.0));
      float var5 = this.NPhzoRcOD(var1, var2, var3, var4);
      this.lastBinds.clear();
      if (!var2) {
         this.lastBinds.addAll(var1);
      }

      this.lastPreview = var2;
      this.lastCount = var3;
      this.lastRows = var4;
      this.lastWidth = var5;
      this.lastHeight = var4 * 19.0F;
   }

   public void WyEyKSCVqp4(float var1, float var2) {
      this.drag.size((float)Math.ceil(var1), (float)Math.ceil(var2));
      this.drag.clamp(q2y9iFDJBK8G0EVxSF.current());
   }

   public List<qOmxUfxEyC> szlArc(ServerHelperModule var1) {
      List var2 = var1.getHudBinds(0.0F);
      this.bindEntries.clear();
      if (var2 != null && !var2.isEmpty()) {
         for (Object var4Obj : (List<?>)var2) { zRmdZYzp54Liiv var4 = (zRmdZYzp54Liiv) var4Obj;
            if (var4 != null) {
               ItemStack var5 = var4.stack() == null ? ItemStack.EMPTY : var4.stack().copy();
               BGQxgKlDWAZ9mTia var6 = var4.setting() == null ? BGQxgKlDWAZ9mTia.NONE : var4.setting().getValue();
               this.bindEntries.add(new qOmxUfxEyC(var5, var6 == null ? BGQxgKlDWAZ9mTia.NONE : var6, var4.inventoryCount(), var4.cooldownProgress()));
            }
         }

         return this.bindEntries;
      } else {
         return this.bindEntries;
      }
   }

   public float do4VuyhFu() {
      return 20.0F;
   }
}
