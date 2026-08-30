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


import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.ScreenRect;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
@nGBvL
public class Nd9TrRhskSpqv0 {
   public GuiRenderState state;
   public int layerSerial;
   public Identifier texture;
   public boolean nearestFilter;
   public NH5PxLYYHirpv2 pose;
   public ScreenRect scissorArea;

   public Nd9TrRhskSpqv0(GuiRenderState state, int layerSerial, Identifier texture, boolean nearestFilter, NH5PxLYYHirpv2 pose, ScreenRect scissorArea) {
      this.state = state;
      this.layerSerial = layerSerial;
      this.texture = texture;
      this.nearestFilter = nearestFilter;
      this.pose = pose;
      this.scissorArea = scissorArea;
   }
   public Nd9TrRhskSpqv0() {}

   public GuiRenderState state() { return this.state; }
   public int layerSerial() { return this.layerSerial; }
   public Identifier texture() { return this.texture; }
   public boolean nearestFilter() { return this.nearestFilter; }
   public NH5PxLYYHirpv2 pose() { return this.pose; }
   public ScreenRect scissorArea() { return this.scissorArea; }

}
