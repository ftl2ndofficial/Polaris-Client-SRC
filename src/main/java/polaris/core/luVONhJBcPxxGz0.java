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

@esYAbDw
@dtp3NYrM8Z
public final class luVONhJBcPxxGz0 {
   public final long addedAt;
   public final long lastSeenAt;
   public final String name;
   public final boolean pinned;

   public luVONhJBcPxxGz0(String var1, boolean var2, long var3, long var5) {
      this.name = Objects.requireNonNull(var1, "name");
      this.pinned = var2;
      this.addedAt = var3;
      this.lastSeenAt = var5;
   }

   public boolean isPinned() {
      return this.pinned;
   }

   public long getAddedAt() {
      return this.addedAt;
   }

   public String getName() {
      return this.name;
   }

   public long getLastSeenAt() {
      return this.lastSeenAt;
   }
}
