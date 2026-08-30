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
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntFunction;

@Ml5nP
@SRt3sbY
@nGBvL
public final class XZkFBwSgxfWXewqP {
   public final IntFunction<List<Font>> lazyFallbacks;
   public static final FontRenderContext CHECK_CONTEXT = new FontRenderContext(
      new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON, RenderingHints.VALUE_FRACTIONALMETRICS_ON
   );
   public final List<Font> fonts;
   public final String name;
   public final Map<Integer, Font> resolvedFonts = new HashMap<>();
   public final Font primary;

   public XZkFBwSgxfWXewqP(String var1, Font var2, List<Font> var3, IntFunction<List<Font>> var4) {
      this.name = var1;
      this.primary = var2;
      this.fonts = new ArrayList<>(1 + var3.size());
      this.fonts.add(var2);
      this.fonts.addAll(var3);
      this.lazyFallbacks = var4;
   }

   public static boolean wx7DSKDU(int var0) {
      return var0 >= 13312 && var0 <= 19903 || var0 >= 19968 && var0 <= 40959 || var0 >= 63744 && var0 <= 64255 || var0 >= 131072 && var0 <= 195103;
   }

   public Font HTuyyr(int var1) {
      if (kyTTDiIte(var1)) {
         return this.fkkTvdWip23(var1, "icon");
      } else if (LfOv2UnhFb2(var1)) {
         return this.fkkTvdWip23(var1, "cjkkr", "cjk kr", "korean", "malgun");
      } else if (DsUHFTXU(var1)) {
         return this.fkkTvdWip23(var1, "cjkjp", "cjk jp", "japanese", "meiryo");
      } else if (wx7DSKDU(var1)) {
         return this.fkkTvdWip23(var1, "cjksc", "cjk sc", "chinese", "yahei", "simsun");
      } else if (El63hWpiNtxP(var1)) {
         return this.fkkTvdWip23(var1, "naskh", "arabic");
      } else if (PgJpeV(var1)) {
         return this.fkkTvdWip23(var1, "noto", "segoe", "cyrillic");
      } else {
         return ZGoxrABdgdx(var1) ? this.fkkTvdWip23(var1, "symbols2", "symbols 2", "symbol") : null;
      }
   }

   public static boolean yocUYI(Font var0, int var1) {
      try {
         if (var0 != null && var0.canDisplay(var1)) {
            GlyphVector var2 = var0.createGlyphVector(CHECK_CONTEXT, new String(Character.toChars(var1)));
            return var2.getNumGlyphs() > 0 && var2.getGlyphCode(0) != var0.getMissingGlyphCode();
         } else {
            return false;
         }
      } catch (IllegalArgumentException var3) {
         return false;
      }
   }

   public static boolean ZGoxrABdgdx(int var0) {
      return var0 >= 8192 && var0 <= 11263 || var0 >= 126976 && var0 <= 129791;
   }

   public String name() {
      return this.name;
   }

   public Font CmEYpKFp80w(int var1) {
      if (!Character.isValidCodePoint(var1)) {
         return this.primary;
      }

      Font var2 = this.HTuyyr(var1);
      if (var2 != null) {
         return var2;
      }

      for (Font var4 : this.fonts) {
         if (yocUYI(var4, var1)) {
            return var4;
         }
      }

      if (this.lazyFallbacks != null) {
         for (Font var6 : this.lazyFallbacks.apply(var1)) {
            if (yocUYI(var6, var1)) {
               return var6;
            }
         }
      }

      return this.primary;
   }

   public Font fkkTvdWip23(int var1, String... var2) {
      for (String var6 : var2) {
         for (Font var8 : this.fonts) {
            String var9 = fontKey(var8).toLowerCase(Locale.ROOT);
            if (var9.contains(var6) && yocUYI(var8, var1)) {
               return var8;
            }
         }
      }

      return null;
   }

   public static boolean PgJpeV(int var0) {
      return var0 >= 1024 && var0 <= 1279 || var0 >= 1280 && var0 <= 1327 || var0 >= 11744 && var0 <= 11775 || var0 >= 42560 && var0 <= 42655;
   }

   public static boolean El63hWpiNtxP(int var0) {
      return var0 >= 1536 && var0 <= 1791
         || var0 >= 1872 && var0 <= 1919
         || var0 >= 2208 && var0 <= 2303
         || var0 >= 64336 && var0 <= 65023
         || var0 >= 65136 && var0 <= 65279;
   }

   public Font primary() {
      return this.primary;
   }

   public static boolean LfOv2UnhFb2(int var0) {
      return var0 >= 4352 && var0 <= 4607 || var0 >= 12592 && var0 <= 12687 || var0 >= 43360 && var0 <= 43391 || var0 >= 44032 && var0 <= 55215;
   }

   public static boolean DsUHFTXU(int var0) {
      return var0 >= 12352 && var0 <= 12543 || var0 >= 12784 && var0 <= 12799;
   }

   public static String fontKey(Font var0) {
      return var0 == null ? "missing" : var0.getPSName() + "/" + var0.getFontName(Locale.ROOT);
   }

   public Font resolve(int var1) {
      return this.resolvedFonts.computeIfAbsent(var1, this::CmEYpKFp80w);
   }

   public static boolean kyTTDiIte(int var0) {
      return var0 >= 57344 && var0 <= 63743 || var0 >= 983040 && var0 <= 1048573 || var0 >= 1048576 && var0 <= 1114109;
   }
}
