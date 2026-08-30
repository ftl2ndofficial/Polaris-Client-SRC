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

@VaQXV
@nGBvL
public class zMly4moA29wyD {
   public GuiRenderState state;
   public int layerSerial;
   public TextureSetup textureSetup;
   public lFX2eMzedQRU4C9mR pose;

   public zMly4moA29wyD(GuiRenderState state, int layerSerial, TextureSetup textureSetup, lFX2eMzedQRU4C9mR pose) {
      this.state = state;
      this.layerSerial = layerSerial;
      this.textureSetup = textureSetup;
      this.pose = pose;
   }
   public zMly4moA29wyD() {}

   public GuiRenderState state() { return this.state; }
   public int layerSerial() { return this.layerSerial; }
   public TextureSetup textureSetup() { return this.textureSetup; }
   public lFX2eMzedQRU4C9mR pose() { return this.pose; }

}
