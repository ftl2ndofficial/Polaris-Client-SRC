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


import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.ScreenRect;

@SRt3sbY
public class ys8esEGpmoIlCZbg {
   public GuiRenderState state;
   public int layerSerial;
   public gqShJmIXzgyvdzy pose;
   public ScreenRect scissorArea;
   public TextureSetup textureSetup;

   public ys8esEGpmoIlCZbg(GuiRenderState state, int layerSerial, gqShJmIXzgyvdzy pose, ScreenRect scissorArea, TextureSetup textureSetup) {
      this.state = state;
      this.layerSerial = layerSerial;
      this.pose = pose;
      this.scissorArea = scissorArea;
      this.textureSetup = textureSetup;
   }
   public ys8esEGpmoIlCZbg() {}

   public GuiRenderState state() { return this.state; }
   public int layerSerial() { return this.layerSerial; }
   public gqShJmIXzgyvdzy pose() { return this.pose; }
   public ScreenRect scissorArea() { return this.scissorArea; }
   public TextureSetup textureSetup() { return this.textureSetup; }

}
