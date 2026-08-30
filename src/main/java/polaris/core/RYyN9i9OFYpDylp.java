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


import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.ScreenRect;

@dtp3NYrM8Z
@VaQXV
@SRt3sbY
public class RYyN9i9OFYpDylp {
   public GuiRenderState state;
   public int layerSerial;
   public rv7aPxym0rygnGWTwz page;
   public cRp4F7m1hgkzdk pose;
   public ScreenRect scissorArea;
   public RenderPipeline pipeline;

   public RYyN9i9OFYpDylp(GuiRenderState state, int layerSerial, rv7aPxym0rygnGWTwz page, cRp4F7m1hgkzdk pose, ScreenRect scissorArea, RenderPipeline pipeline) {
      this.state = state;
      this.layerSerial = layerSerial;
      this.page = page;
      this.pose = pose;
      this.scissorArea = scissorArea;
      this.pipeline = pipeline;
   }
   public RYyN9i9OFYpDylp() {}

   public GuiRenderState state() { return this.state; }
   public int layerSerial() { return this.layerSerial; }
   public rv7aPxym0rygnGWTwz page() { return this.page; }
   public cRp4F7m1hgkzdk pose() { return this.pose; }
   public ScreenRect scissorArea() { return this.scissorArea; }
   public RenderPipeline pipeline() { return this.pipeline; }

}
