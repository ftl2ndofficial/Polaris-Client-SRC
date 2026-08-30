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


import net.minecraft.util.math.Vec3d;
import net.minecraft.client.util.math.MatrixStack.Entry;

@Ml5nP
@VaQXV
@SRt3sbY
public class vONkeGIUMVuF {
   public Entry entry;
   public Vec3d start;
   public Vec3d end;
   public int colorStart;
   public int colorEnd;
   public float width;

   public vONkeGIUMVuF(Entry entry, Vec3d start, Vec3d end, int colorStart, int colorEnd, float width) {
      this.entry = entry;
      this.start = start;
      this.end = end;
      this.colorStart = colorStart;
      this.colorEnd = colorEnd;
      this.width = width;
   }
   public vONkeGIUMVuF() {}

   public Entry entry() { return this.entry; }
   public Vec3d start() { return this.start; }
   public Vec3d end() { return this.end; }
   public int colorStart() { return this.colorStart; }
   public int colorEnd() { return this.colorEnd; }
   public float width() { return this.width; }

}
