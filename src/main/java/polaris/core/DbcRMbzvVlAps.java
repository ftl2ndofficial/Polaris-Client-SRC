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


import java.awt.Font;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

@nGBvL
public final class DbcRMbzvVlAps implements AutoCloseable {
   public final List<Font> unicodeFallbacks;
   public final Map<String, XZkFBwSgxfWXewqP> families = new LinkedHashMap<>();
   public final List<eHzhmzCQ5qiZAhhAdQ> pendingClose;
   public final Map<String, Font> lazyFonts;
   public final Map<cVaZUFwWYJka, eHzhmzCQ5qiZAhhAdQ> strikes;
   public static final String DEFAULT_NAME = "default";
   public static final String FONT_ROOT = "/assets/cataclysm/ui/fonts/";
   public Font bundledSansFallback;
   public static final int MAX_STRIKES = 96;

   public DbcRMbzvVlAps() {
      this.unicodeFallbacks = new ArrayList<>();
      this.lazyFonts = new HashMap<>();
      this.pendingClose = new ArrayList<>();
      this.strikes = new LinkedHashMap<cVaZUFwWYJka, eHzhmzCQ5qiZAhhAdQ>(64, 0.75F, true) {
         @Override
         public boolean removeEldestEntry(Entry<cVaZUFwWYJka, eHzhmzCQ5qiZAhhAdQ> var1) {
            if (this.size() <= 96) {
               return false;
            }

            DbcRMbzvVlAps.this.pendingClose.add((eHzhmzCQ5qiZAhhAdQ)var1.getValue());
            return true;
         }
      };
      this.UzRJjTdBLTK();
   }

   public Font OwHLfcNZmG(String var1, Font var2) {
      try (InputStream var3 = DbcRMbzvVlAps.class.getResourceAsStream("/assets/cataclysm/ui/fonts/" + var1)) {
         return var3 == null ? var2 : Font.createFont(0, var3).deriveFont(0, 1.0F);
      } catch (Exception var8) {
         return var2;
      }
   }

   public void nEvF5si(Font var1) {
      if (var1 != null) {
         String var2 = XZkFBwSgxfWXewqP.fontKey(var1);

         for (Font var4 : this.unicodeFallbacks) {
            if (XZkFBwSgxfWXewqP.fontKey(var4).equals(var2)) {
               return;
            }
         }

         this.unicodeFallbacks.add(var1);
      }
   }

   public static boolean jsUqHTCZVCA(int var0) {
      return var0 >= 12352 && var0 <= 12543 || var0 >= 12784 && var0 <= 12799;
   }

   public static boolean mLiGSHd(int var0) {
      return var0 >= 1024 && var0 <= 1279 || var0 >= 1280 && var0 <= 1327 || var0 >= 11744 && var0 <= 11775 || var0 >= 42560 && var0 <= 42655;
   }

   public static boolean m27PXd(int var0) {
      return var0 >= 13312 && var0 <= 19903 || var0 >= 19968 && var0 <= 40959 || var0 >= 63744 && var0 <= 64255 || var0 >= 131072 && var0 <= 195103;
   }

   public eHzhmzCQ5qiZAhhAdQ strike(String var1, float var2) {
      String var3 = GSv4VP(var1);
      XZkFBwSgxfWXewqP var4 = this.family(var3);
      float var5 = HnWkh9XreQez(var2);
      cVaZUFwWYJka var6 = new cVaZUFwWYJka(var4.name(), var5);
      return this.strikes.computeIfAbsent(var6, var2x -> new eHzhmzCQ5qiZAhhAdQ(var4, var5));
   }

   public void LlfeIBV(FontFamily var1, Font var2) {
      this.lOUsz29(var1.fontName(), var2);
      if (!var1.path().equals(var1.fontName())) {
         this.lOUsz29(var1.path(), var2);
      }
   }

   public static float HnWkh9XreQez(float var0) {
      return Math.max(1.0F, Math.min(512.0F, Math.round(var0 * 4.0F) / 4.0F));
   }

   public XZkFBwSgxfWXewqP family(String var1) {
      XZkFBwSgxfWXewqP var2 = this.families.get(GSv4VP(var1));
      return var2 != null ? var2 : this.families.get("default");
   }

   public static boolean ZPVEw4RHb(int var0) {
      return var0 >= 4352 && var0 <= 4607 || var0 >= 12592 && var0 <= 12687 || var0 >= 43360 && var0 <= 43391 || var0 >= 44032 && var0 <= 55215;
   }

   public void lOUsz29(String var1, Font var2) {
      this.families.put(GSv4VP(var1), new XZkFBwSgxfWXewqP(GSv4VP(var1), var2, this.unicodeFallbacks, this::ntjXrVQ));
   }

   public void jmqyH6cSd1(Font... var1) {
      this.unicodeFallbacks.clear();

      for (Font var5 : var1) {
         this.nEvF5si(var5);
      }

      this.nEvF5si(new Font("SansSerif", 0, 1));
   }

   public Font wzXJfZjA(String var1) {
      return this.lazyFonts
         .computeIfAbsent(
            var1,
            var1x -> this.OwHLfcNZmG(
               var1x, this.bundledSansFallback != null ? this.bundledSansFallback : new Font("SansSerif", 0, 1)
            )
         );
   }

   @Override
   public void close() {
      this.closeEvicted();

      for (eHzhmzCQ5qiZAhhAdQ var2 : this.strikes.values()) {
         var2.close();
      }

      this.strikes.clear();
      this.families.clear();
      this.unicodeFallbacks.clear();
      this.lazyFonts.clear();
   }

   public List<Font> ntjXrVQ(int var1) {
      if (ZPVEw4RHb(var1)) {
         return Collections.singletonList(this.wzXJfZjA("NotoSansCJKkr-Regular.otf"));
      } else if (jsUqHTCZVCA(var1)) {
         return Collections.singletonList(this.wzXJfZjA("NotoSansCJKjp-Regular.otf"));
      } else if (m27PXd(var1)) {
         return Collections.singletonList(this.wzXJfZjA("NotoSansCJKsc-Regular.otf"));
      } else {
         return mLiGSHd(var1) ? Collections.singletonList(this.bundledSansFallback) : List.of();
      }
   }

   public static String GSv4VP(String var0) {
      return var0 != null && !var0.isBlank() ? var0.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_') : "default";
   }

   public void UzRJjTdBLTK() {
      Font var1 = this.OwHLfcNZmG(
         "SegoeProDisplay-Semibold.ttf",
         new Font("Segoe UI Semibold", 0, 1)
      );
      Font var2 = this.OwHLfcNZmG("semi_bold.otf", var1);
      Font var3 = this.OwHLfcNZmG(
         "open-sans.bold.ttf", new Font("SansSerif", 1, 1)
      );
      Font var4 = this.OwHLfcNZmG("open-sans.semibold.ttf", var3);
      Font var5 = this.OwHLfcNZmG("bold.otf", var3.deriveFont(1, 1.0F));
      Font var6 = this.OwHLfcNZmG("medium.otf", var2);
      Font var7 = this.OwHLfcNZmG("ZenterSPDemo-Black.otf", var1);
      Font var8 = this.OwHLfcNZmG("icons.ttf", var1);
      Font var9 = this.OwHLfcNZmG("NotoSans-Regular.ttf", var1);
      Font var10 = this.OwHLfcNZmG("NotoSansSymbols-Regular.ttf", var1);
      Font var11 = this.OwHLfcNZmG("NotoSansSymbols2-Regular.ttf", var1);
      Font var12 = this.OwHLfcNZmG("NotoNaskhArabic-Regular.ttf", var1);
      this.bundledSansFallback = var9;
      this.jmqyH6cSd1(var8, var10, var11, var12, var1, var9);
      this.lOUsz29("default", var1);
      this.lOUsz29("segoe", var1);
      this.lOUsz29("segoe_semibold", var1);
      this.lOUsz29("semi_bold", var2);
      this.lOUsz29("semibold", var2);
      this.lOUsz29("open_sans_bold", var3);
      this.lOUsz29("opensans_bold", var3);
      this.lOUsz29("open_sans_semibold", var4);
      this.lOUsz29("opensans_semibold", var4);
      this.lOUsz29("open_sans", var4);
      this.lOUsz29("opensans", var4);
      this.lOUsz29("bold", var5);
      this.lOUsz29("bold_otf", var5);
      this.lOUsz29("medium", var6);
      this.lOUsz29("medium_otf", var6);
      this.lOUsz29("zenter", var7);
      this.lOUsz29("zenter_black", var7);
      this.lOUsz29("noto", var9);
      this.lOUsz29("noto_sans", var9);
      this.lOUsz29("noto_symbols", var10);
      this.lOUsz29("noto_symbols_1", var10);
      this.lOUsz29("noto_symbols_2", var11);
      this.lOUsz29("noto_symbols2", var11);
      this.lOUsz29("noto_arabic", var12);
      this.lOUsz29("arabic", var12);
      this.lOUsz29("noto_cjk_sc", var9);
      this.lOUsz29("noto_chinese", var9);
      this.lOUsz29("chinese", var9);
      this.lOUsz29("noto_cjk_kr", var9);
      this.lOUsz29("noto_korean", var9);
      this.lOUsz29("korean", var9);
      this.lOUsz29("noto_cjk_jp", var9);
      this.lOUsz29("noto_japanese", var9);
      this.lOUsz29("japanese", var9);
      this.lOUsz29("icons", var8);
      this.lOUsz29("icon", var8);
      this.LlfeIBV(FontFamily.SEMIBOLD, var2);
      this.LlfeIBV(FontFamily.SEMI_BOLD, var2);
      this.LlfeIBV(FontFamily.BOLD, var5);
      this.LlfeIBV(FontFamily.ICONS, var8);
      this.LlfeIBV(FontFamily.ICONSTYPETHO, var8);
      this.LlfeIBV(FontFamily.GUI_ICONS, var8);
      this.LlfeIBV(FontFamily.HUD_ICONS, var8);
      this.LlfeIBV(FontFamily.CATEGORY_ICONS, var8);
      this.LlfeIBV(FontFamily.DEFAULT, var1);
      this.LlfeIBV(FontFamily.REGULAR, var9);
      this.LlfeIBV(FontFamily.TEST, var9);
      this.LlfeIBV(FontFamily.REGULARNEW, var9);
      this.LlfeIBV(FontFamily.MAINMENUSCREEN, var8);
      this.LlfeIBV(FontFamily.MEDIA_PLAYER_ICONS, var8);
   }

   public void closeEvicted() {
      if (!this.pendingClose.isEmpty()) {
         for (eHzhmzCQ5qiZAhhAdQ var2 : this.pendingClose) {
            var2.close();
         }

         this.pendingClose.clear();
      }
   }
}
