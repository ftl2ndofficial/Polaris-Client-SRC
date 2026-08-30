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
import java.util.UUID;

@nGBvL
public final class fUENcloUyBCZ {
   public final String name;
   public final UUID uuid;
   public final boolean pinned;
   public final long createdAt;
   public final long lastUsed;

   public fUENcloUyBCZ(String var1, UUID var2, boolean var3, long var4, long var6) {
      this.name = Objects.requireNonNull(var1, "name");
      this.uuid = Objects.requireNonNull(var2, "uuid");
      this.pinned = var3;
      this.createdAt = var4;
      this.lastUsed = var6;
   }

   public UUID getUuid() {
      return this.uuid;
   }

   public long getCreatedAt() {
      return this.createdAt;
   }

   public long getLastUsed() {
      return this.lastUsed;
   }

   public String getName() {
      return this.name;
   }

   public boolean isPinned() {
      return this.pinned;
   }
}
