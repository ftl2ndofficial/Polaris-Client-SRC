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


import java.awt.Color;

@Ml5nP
@nGBvL
public final class PrA69dBpdf {
   public static final int CONTROL = rgb(36, 38, 48, 255);
   public static final int CLOSE = rgb(255, 95, 86, 255);
   public static final int MINIMIZE = rgb(255, 189, 46, 255);
   public static final int TEXT = rgb(239, 240, 246, 255);
   public static final int PANEL = rgb(13, 14, 18, 248);
   public static final int CARD = rgb(24, 25, 32, 244);
   public static final int HEADER = rgb(17, 18, 23, 255);
   public static final int MUTED = rgb(145, 148, 162, 255);
   public static final int FAINT = rgb(91, 94, 108, 255);
   public static final long PAGE_MS = 180L;
   public static final int MAXIMIZE = rgb(39, 201, 63, 255);
   public static final long HOVER_MS = 150L;
   public static final long OPEN_MS = 320L;
   public static final int ACCENT = rgb(119, 92, 255, 255);
   public static final long CLOSE_MS = 240L;
   public static final int OUTLINE = rgb(53, 55, 67, 210);
   public static final int SUCCESS = rgb(63, 202, 126, 255);
   public static final int CARD_HOVER = rgb(30, 32, 40, 250);
   public static final int ACCENT_SOFT = rgb(119, 92, 255, 72);

   public PrA69dBpdf() {
   }

   public static int alpha(int var0, float var1) {
      int var2 = Math.max(0, Math.min(255, Math.round((var0 >>> 24 & 0xFF) * var1)));
      return var0 & 16777215 | var2 << 24;
   }

   public static int rgb(int var0, int var1, int var2, int var3) {
      return new Color(var0, var1, var2, var3).getRGB();
   }
}
