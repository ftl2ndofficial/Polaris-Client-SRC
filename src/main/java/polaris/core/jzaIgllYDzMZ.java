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


@nGBvL
@Ml5nP
@VaQXV
public final class jzaIgllYDzMZ {
   public jzaIgllYDzMZ() {
   }

   public static RangeSetting<?> create(Setting<?> var0) {
      if (var0 instanceof KeybindSetting var8) {
         return new RaVOgXjP9i(var8);
      } else if (var0 instanceof BooleanSetting var7) {
         return new TdzWPLlZrv4T(var7);
      } else if (var0 instanceof StringSetting var6) {
         return new zIcZpjXROZ9mYd5nY(var6);
      } else if (var0 instanceof ModeSetting var5) {
         return new EbNlkQHfM1ksoS(var5);
      } else if (var0 instanceof ListSetting var4) {
         return new hu3RBW6TDitXQ2QglE(var4);
      } else if (var0 instanceof BindSetting var3) {
         return new K4Dx3SFWGMG(var3);
      } else if (var0 instanceof GroupSetting var2) {
         return new PDa4FDuyozBzFK7(var2);
      } else {
         return var0 instanceof ColorSetting var1 ? new fY4yFOYLGph2XjCE6M(var1) : null;
      }
   }
}
