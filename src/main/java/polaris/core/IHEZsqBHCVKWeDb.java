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


import java.util.Objects;

@nGBvL
public final class IHEZsqBHCVKWeDb {
   public final long lastSeen;
   public final long createdAt;
   public final boolean pinned;
   public final String name;

   public IHEZsqBHCVKWeDb(String var1, boolean var2, long var3, long var5) {
      this.name = Objects.requireNonNull(var1, "name");
      this.pinned = var2;
      this.createdAt = var3;
      this.lastSeen = var5;
   }

   public long getCreatedAt() {
      return this.createdAt;
   }

   public boolean isPinned() {
      return this.pinned;
   }

   public String getName() {
      return this.name;
   }

   public long getLastSeen() {
      return this.lastSeen;
   }
}
