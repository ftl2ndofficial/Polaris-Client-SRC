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

@esYAbDw
@nGBvL
@VaQXV
@SRt3sbY
public final class SRwBbtOd8gQLmb8t {
   public String selectedName;
   public Q0EW3GvvPhtch sort;
   public List<yernlwfLkwNChu> accounts = new ArrayList<>();

   public SRwBbtOd8gQLmb8t() {
      this.sort = Q0EW3GvvPhtch.MANUAL;
   }

   public SRwBbtOd8gQLmb8t(List<yernlwfLkwNChu> var1, String var2, Q0EW3GvvPhtch var3) {
      this.sort = Q0EW3GvvPhtch.MANUAL;
      this.accounts = new ArrayList<>(var1);
      this.selectedName = var2;
      this.sort = var3;
   }
}
