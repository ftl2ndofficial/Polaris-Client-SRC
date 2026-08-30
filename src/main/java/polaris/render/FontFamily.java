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


import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

@VaQXV
@dtp3NYrM8Z
public enum FontFamily {
   SF_PRO_MEDIUM("sf_pro_medium", "sf_pro_medium"),
   BOLD("bold", "bold"),
   HUD_ICONS("hudicons", "hudicons"),
   GUI_ICONS("guiicons", "guiicons"),
   MAINMENUSCREEN("mainmenuicons", "mainmenuicons"),
   SF_PRO_BOLD("sf_pro_bold", "sf_pro_bold"),
   INTER_SEMI("inter_semi", "inter-semi"),
   ICONS("icons", "icons"),
   WATERMARK_ICONS("watermarkicons", "watermarkicons"),
   SF_PRO_REGULAR("sf_pro_regular", "sf_pro_regular"),
   REGULAR("regular", "regular"),
   MEDIA_PLAYER_ICONS("mediaplayericons", "icons3"),
   DEFAULT("default", "default"),
   CATEGORY_ICONS("categoryicons", "categoryicons"),
   SF_PRO_SEMIBOLD("sf_pro_semibold", "sf_pro_semibold"),
   SEMIBOLD("semibold", "semibold"),
   SEMI_BOLD("semi-bold", "semi-bold"),
   INTER_BOLD("inter_bold", "inter-bold"),
   ICONSTYPETHO("iconstypetho", "iconstypetho"),
   INTER_MEDIUM("inter_medium", "inter-medium"),
   TEST("test", "test"),
   REGULARNEW("regularnew", "regularnew"),
   INTER_EXTRA_BOLD("inter_extrabold", "inter-extrabold");

   public final String name;
   public static final Map<String, String> REGISTRY = new LinkedHashMap<>();
   public final String path;

   static {
      for (FontFamily var3 : values()) {
         REGISTRY.put(var3.name, var3.path);
      }
   }

   FontFamily(String var3, String var4) {
      this.name = var3;
      this.path = var4;
   }

   public String path() {
      return this.path;
   }

   public static String normalizeName(String var0) {
      return var0 != null && !var0.isBlank() ? var0.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_') : DEFAULT.fontName();
   }

   public boolean msdf() {
      return switch (this) {
         case SF_PRO_MEDIUM, BOLD, HUD_ICONS, GUI_ICONS, MAINMENUSCREEN, SF_PRO_BOLD, INTER_SEMI, ICONS, WATERMARK_ICONS, SF_PRO_REGULAR, REGULAR, MEDIA_PLAYER_ICONS, DEFAULT, CATEGORY_ICONS, SF_PRO_SEMIBOLD, SEMIBOLD, SEMI_BOLD, INTER_BOLD, ICONSTYPETHO, INTER_MEDIUM, TEST, REGULARNEW, INTER_EXTRA_BOLD -> true;
         default -> false;
      };
   }

   public static Map<String, String> registry() {
      return REGISTRY;
   }

   public String fontName() {
      return this.name;
   }
}
