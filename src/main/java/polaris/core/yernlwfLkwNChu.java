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
@Ml5nP
public final class yernlwfLkwNChu {
   public final long lastUsedAt;
   public final boolean pinned;
   public final long createdAt;
   public final String name;

   public yernlwfLkwNChu(String var1, boolean var2, long var3, long var5) {
      this.name = Objects.requireNonNull(var1, "name");
      this.pinned = var2;
      this.createdAt = var3;
      this.lastUsedAt = var5;
   }

   public boolean isPinned() {
      return this.pinned;
   }

   public long getLastUsedAt() {
      return this.lastUsedAt;
   }

   public long getCreatedAt() {
      return this.createdAt;
   }

   public String getName() {
      return this.name;
   }
}
