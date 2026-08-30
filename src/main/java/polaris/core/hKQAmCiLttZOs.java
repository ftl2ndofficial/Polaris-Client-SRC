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
public final class hKQAmCiLttZOs {
   public boolean includedLastFrame;
   public float toggleX;
   public float starX;
   public float cardX;
   public float starHeight;
   public final sKLQwTagTtoIZm starAnimation;
   public float cardY;
   public final sKLQwTagTtoIZm entryAnimation;
   public float starY;
   public boolean positionReady;
   public float cardHeight;
   public boolean includedThisFrame;
   public float starWidth;
   public float cardWidth;
   public final Module module;
   public int column = -1;
   public boolean visible;
   public float toggleWidth;
   public final sKLQwTagTtoIZm bindAnimation;
   public float toggleHeight;
   public float toggleY;
   public final sKLQwTagTtoIZm toggleAnimation;

   public hKQAmCiLttZOs(Module var1) {
      this.module = var1;
      this.toggleAnimation = lg2iJxzWMkOQ8.createAnimation(180, var1.isEnabled() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
      this.entryAnimation = lg2iJxzWMkOQ8.createAnimation(220, lRPvEPWyeCfKmH.BACKWARDS);
      this.bindAnimation = lg2iJxzWMkOQ8.createAnimation(
         180, var1.getBind() != null && var1.getBind().isBound() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS
      );
      this.starAnimation = lg2iJxzWMkOQ8.createAnimation(220, var1.isStarred() ? lRPvEPWyeCfKmH.FORWARDS : lRPvEPWyeCfKmH.BACKWARDS);
   }
}
