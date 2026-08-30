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


import java.util.List;
import java.util.Locale;
import net.minecraft.item.Item;

@VaQXV
@nGBvL
@SRt3sbY
public final class lDAAlQ1wHC {
   public final boolean funTimeOnly;
   public final Item item;
   public final String nameFallback;
   public final List<String> loreKeywords;
   public final List<ZylLCAGpZohWsrn> effectRequirements;
   public final String displayName;

   public lDAAlQ1wHC(Item var1, String var2, String var3, boolean var4, List<String> var5, List<ZylLCAGpZohWsrn> var6) {
      this.item = var1;
      this.displayName = var2;
      this.nameFallback = var3 == null ? "" : var3.toLowerCase(Locale.ROOT);
      this.funTimeOnly = var4;
      this.loreKeywords = var5;
      this.effectRequirements = var6;
   }
}
