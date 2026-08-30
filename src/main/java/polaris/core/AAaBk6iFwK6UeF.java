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


import net.minecraft.screen.slot.Slot;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
@Ml5nP
@nGBvL
public final class AAaBk6iFwK6UeF implements Event {
   public final VnloTr8LOXRrrBt phase;
   public final Slot slotHover;
   public final int imageHeight;
   public final DrawContext graphics;
   public final int imageWidth;

   public AAaBk6iFwK6UeF(Slot var1, int var2, int var3) {
      this(VnloTr8LOXRrrBt.POST, null, var1, var2, var3);
   }

   public AAaBk6iFwK6UeF(VnloTr8LOXRrrBt var1, DrawContext var2, Slot var3, int var4, int var5) {
      this.phase = var1 == null ? VnloTr8LOXRrrBt.POST : var1;
      this.graphics = var2;
      this.slotHover = var3;
      this.imageWidth = var4;
      this.imageHeight = var5;
   }

   public AAaBk6iFwK6UeF(DrawContext var1, Slot var2, int var3, int var4) {
      this(VnloTr8LOXRrrBt.POST, var1, var2, var3, var4);
   }

   public Slot getSlotHover() {
      return this.slotHover;
   }

   public DrawContext getGraphics() {
      return this.graphics;
   }

   public boolean isPost() {
      return this.phase == VnloTr8LOXRrrBt.POST;
   }

   public int getImageWidth() {
      return this.imageWidth;
   }

   public VnloTr8LOXRrrBt getPhase() {
      return this.phase;
   }

   public boolean isSlotsBackground() {
      return this.phase == VnloTr8LOXRrrBt.SLOTS_BACKGROUND;
   }

   public int getImageHeight() {
      return this.imageHeight;
   }
}
