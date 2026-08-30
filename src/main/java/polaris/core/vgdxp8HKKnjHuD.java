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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
@nGBvL
public class vgdxp8HKKnjHuD {
   public final Map<Integer, List<B5KBR2Ey6Kq06wz>> posChannels = new HashMap<>();
   public final Map<Integer, List<B5KBR2Ey6Kq06wz>> rotChannels = new HashMap<>();

   public vgdxp8HKKnjHuD() {
   }

   public List<B5KBR2Ey6Kq06wz> getRotChannel(int var1) {
      return this.rotChannels.computeIfAbsent(var1, var0 -> new ArrayList<>());
   }

   public List<B5KBR2Ey6Kq06wz> getPosChannel(int var1) {
      return this.posChannels.computeIfAbsent(var1, var0 -> new ArrayList<>());
   }
}
