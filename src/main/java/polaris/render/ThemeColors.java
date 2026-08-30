package polaris.render;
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


@nGBvL
@dtp3NYrM8Z
@VaQXV
public final class ThemeColors {
   public static final int CONTROL = KuooAzIlKca(40, 40, 42);
   public static final int MODULE_CARD_HOVER = KuooAzIlKca(32, 32, 35);
   public static final int OUTLINES_SMALL = RURaYJiU(255, 255, 255, 8);
   public static final int DIVIDER_HEADER = RURaYJiU(255, 255, 255, 8);
   public static final int TEXT = KuooAzIlKca(240, 240, 240);
   public static final int ICON_MUTED = KuooAzIlKca(184, 184, 188);
   public static final int CONTROL_SHADOW = RURaYJiU(0, 0, 0, 26);
   public static final int PANEL = KuooAzIlKca(21, 21, 22);
   public static final int SURFACE_ACTIVE = RURaYJiU(255, 255, 255, 24);
   public static final int TEXT_GHOST = ThemeColors.ICON_GHOST;
   public static final int PANEL_SHADOW_STRONG = RURaYJiU(0, 0, 0, 89);
   public static final int SEPARATOR = RURaYJiU(255, 255, 255, 20);
   public static final int TRAFFIC_MAXIMIZE = KuooAzIlKca(97, 197, 84);
   public static final int MODULE_CARD = KuooAzIlKca(27, 27, 29);
   public static final int PANEL_SHADOW = RURaYJiU(0, 0, 0, 38);
   public static final int CARD = KuooAzIlKca(29, 29, 30);
   public static final int DIVIDER_SUBTLE = RURaYJiU(255, 255, 255, 15);
   public static final int OUTLINES_LARGE = RURaYJiU(255, 255, 255, 20);
   public static final int[] ACCENTS = new int[]{
      KuooAzIlKca(21, 154, 242),
      KuooAzIlKca(103, 71, 232),
      KuooAzIlKca(155, 67, 228),
      KuooAzIlKca(213, 68, 199),
      KuooAzIlKca(242, 77, 114),
      KuooAzIlKca(255, 108, 87),
      KuooAzIlKca(255, 141, 80),
      KuooAzIlKca(255, 189, 80),
      KuooAzIlKca(255, 219, 101),
      KuooAzIlKca(143, 208, 93)
   };
   public static final int ICON = KuooAzIlKca(134, 134, 139);
   public static final int DOCK = RURaYJiU(29, 29, 31, 194);
   public static final int OVERLAY = KuooAzIlKca(17, 17, 18);
   public static final int SYSTEM_RED = KuooAzIlKca(237, 106, 95);
   public static final int BACKGROUND_PRIMARY_50 = RURaYJiU(21, 21, 22, 128);
   public static final int BACKGROUND_SURFACE_M = KuooAzIlKca(34, 34, 36);
   public static final int CONTROL_ALT = KuooAzIlKca(40, 40, 43);
   public static final int BACKGROUND_SURFACE_S = KuooAzIlKca(27, 27, 28);
   public static final int CONTROL_IDLE = KuooAzIlKca(39, 39, 42);
   public static final int TRAFFIC_MINIMIZE = KuooAzIlKca(245, 191, 79);
   public static final int POPUP_SHADOW = RURaYJiU(0, 0, 0, 102);
   public static final int SURFACE_HOVER = RURaYJiU(255, 255, 255, 12);
   public static final int PANEL_BORDER = RURaYJiU(255, 255, 255, 8);
   public static final int TEXT_TITLE = ColorUtil.WHITE;
   public static final int PRIMARY = KuooAzIlKca(243, 243, 244);
   public static final int EXTRA_RISK = ThemeColors.TRAFFIC_CLOSE;
   public static final int FOCUS = RURaYJiU(255, 255, 255, 128);
   public static final int SYSTEM_INFORMATION = KuooAzIlKca(0, 145, 255);
   public static final int SECONDARY = KuooAzIlKca(162, 162, 168);
   public static final int CONTROL_STRONG = KuooAzIlKca(41, 41, 44);
   public static final int CONTROL_HOVER = KuooAzIlKca(48, 48, 52);
   public static final int DIVIDER = RURaYJiU(255, 255, 255, 18);
   public static final int SECONDARY_DARK = KuooAzIlKca(143, 143, 150);
   public static final int CARD_HOVER = KuooAzIlKca(36, 36, 38);
   public static final int DOCK_BORDER = RURaYJiU(255, 255, 255, 36);
   public static final int SECTION = KuooAzIlKca(133, 133, 139);
   public static final int OUTLINES_MEDIUM = RURaYJiU(255, 255, 255, 13);
   public static final int TEXT_TEXT = KuooAzIlKca(224, 224, 233);
   public static final int DOCK_SHADOW = RURaYJiU(0, 0, 0, 56);
   public static final int ICON_GHOST = KuooAzIlKca(80, 80, 83);
   public static final int RISK = TRAFFIC_MINIMIZE;
   public static final int TRAFFIC_CLOSE = KuooAzIlKca(237, 106, 95);
   public static final int PRIMARY_BRIGHT = KuooAzIlKca(244, 244, 244);

   public ThemeColors() {
   }

   public static int KuooAzIlKca(int var0, int var1, int var2) {
      return ColorUtil.rgba(var0, var1, var2, 255);
   }

   public static int RURaYJiU(int var0, int var1, int var2, int var3) {
      return ColorUtil.rgba(var0, var1, var2, var3);
   }
}
