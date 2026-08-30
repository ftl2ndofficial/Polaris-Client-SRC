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


@SRt3sbY
@dtp3NYrM8Z
@Ml5nP
public final class g0g3x4IPNwdRi {
   public final boolean background;
   public final float uiScale;
   public static final float DEFAULT_UI_SCALE = 1.0F;
   public static final boolean DEFAULT_SOUND = true;
   public final boolean dim;
   public final boolean rounded;
   public static final boolean DEFAULT_BLUR = true;
   public final boolean sound;
   public static final boolean DEFAULT_DIM = true;
   public final boolean blur;
   public static final boolean DEFAULT_BACKGROUND = true;
   public static final boolean DEFAULT_ROUNDED = true;

   public g0g3x4IPNwdRi() {
      this(1.0F, true, true, true, true, true);
   }

   public g0g3x4IPNwdRi(float var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      this.uiScale = Float.isFinite(var1) && var1 > 0.0F ? var1 : 1.0F;
      this.blur = var2;
      this.background = var3;
      this.dim = var4;
      this.rounded = var5;
      this.sound = var6;
   }

   public boolean isBackground() {
      return this.background;
   }

   public boolean isSound() {
      return this.sound;
   }

   public float getUiScale() {
      return this.uiScale;
   }

   public boolean isRounded() {
      return this.rounded;
   }

   public boolean isBlur() {
      return this.blur;
   }

   public boolean isDim() {
      return this.dim;
   }
}
