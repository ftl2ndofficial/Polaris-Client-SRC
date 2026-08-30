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


@dtp3NYrM8Z
public abstract class skTSTDftJWMCJR extends r7DHQIEpDxNakpKZ {
   public int designY;
   public static final int HEIGHT = 57;
   public int mouseY;
   public static final int ACTION_ICON = 16;
   public static final int ACTION_BOX = 24;
   public static final int PADDING_X = 16;
   public int mouseX;
   public int designX;
   public static final int RADIUS = 8;
   public float alpha = 1.0F;
   public static final int AVATAR_SIZE = 32;
   public static final float AVATAR_Y = 12.5F;
   public static final int WIDTH = 320;
   public static final int ACTION_GAP = 4;

   public final float actionRowY() {
      return this.designY + 16.5F;
   }

   public final void placeBounds(r7DHQIEpDxNakpKZ var1, int var2, int var3, int var4, int var5, float var6) {
      this.designX = var2;
      this.designY = var3;
      this.mouseX = var4;
      this.mouseY = var5;
      this.alpha = var6;
      this.attach(var1, var2, var3, 320.0F, 57.0F);
   }

   public final int actionSlotX(int var1) {
      return 280 - var1 * 28;
   }

   public final boolean cardHovered() {
      return this.contains(this.mouseX, this.mouseY);
   }
}
