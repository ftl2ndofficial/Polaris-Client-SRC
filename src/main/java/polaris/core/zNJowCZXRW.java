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


@Ml5nP
@dtp3NYrM8Z
@nGBvL
@esYAbDw
public final class zNJowCZXRW {
   public final String page;
   public final String search;
   public final float scale;
   public final String category;
   public static final String DEFAULT_PAGE = "modules";

   public zNJowCZXRW() {
      this("modules", "", "", 1.0F);
   }

   public zNJowCZXRW(String var1, String var2, String var3, float var4) {
      this.page = GX9BDXCJt(var1, "modules");
      this.category = GX9BDXCJt(var2, "");
      this.search = var3 == null ? "" : var3.trim();
      this.scale = Float.isFinite(var4) && var4 > 0.0F ? var4 : 1.0F;
   }

   public String getCategory() {
      return this.category;
   }

   public String getSearch() {
      return this.search;
   }

   public static String GX9BDXCJt(String var0, String var1) {
      return var0 != null && !var0.isBlank() ? var0.trim() : var1;
   }

   public float getScale() {
      return this.scale;
   }

   public String getPage() {
      return this.page;
   }
}
