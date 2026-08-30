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


@VaQXV
public final class vFRCvhTyuWR0GjPqX {
   public Boolean sound;
   public Boolean dim;
   public Boolean rounded;
   public Boolean background;
   public Float uiScale;
   public Boolean blur;

   public vFRCvhTyuWR0GjPqX(g0g3x4IPNwdRi var1) {
      this.uiScale = var1.getUiScale();
      this.blur = var1.isBlur();
      this.background = var1.isBackground();
      this.dim = var1.isDim();
      this.rounded = var1.isRounded();
      this.sound = var1.isSound();
   }

   public vFRCvhTyuWR0GjPqX() {
   }

   public g0g3x4IPNwdRi srJrjqQH() {
      return new g0g3x4IPNwdRi(
         this.uiScale == null ? 1.0F : this.uiScale,
         this.blur == null ? true : this.blur,
         this.background == null ? true : this.background,
         this.dim == null ? true : this.dim,
         this.rounded == null ? true : this.rounded,
         this.sound == null ? true : this.sound
      );
   }
}
