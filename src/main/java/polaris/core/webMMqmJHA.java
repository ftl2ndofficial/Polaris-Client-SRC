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


import java.awt.Color;
import java.util.List;

@nGBvL
@VaQXV
@Ml5nP
public final class webMMqmJHA {
   public webMMqmJHA() {
   }

   public static List<Y94RGUqEsnEYi22n> create() {
      return List.of(
         HKixndjE7("ocean", "Ocean", new Color(120, 180, 255), new Color(7, 7, 9), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("violet", "Violet", new Color(123, 92, 250), new Color(12, 10, 18), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("crimson", "Crimson", new Color(255, 90, 120), new Color(14, 8, 10), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("emerald", "Emerald", new Color(80, 220, 160), new Color(7, 12, 10), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("amber", "Amber", new Color(255, 170, 60), new Color(14, 12, 8), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("midnight", "Midnight", new Color(90, 140, 255), new Color(6, 8, 14), OtwE5WEsMJpsgf.GLASS),
         HKixndjE7("snow", "Snow", new Color(220, 230, 255), new Color(18, 18, 22), OtwE5WEsMJpsgf.BLUR),
         HKixndjE7("magenta", "Magenta", new Color(230, 120, 255), new Color(14, 8, 16), OtwE5WEsMJpsgf.GLASS)
      );
   }

   public static Y94RGUqEsnEYi22n HKixndjE7(String var0, String var1, Color var2, Color var3, OtwE5WEsMJpsgf var4) {
      B1FkJBSGtXLmHCn6nG var5 = new B1FkJBSGtXLmHCn6nG(
         var2,
         var3,
         Color.WHITE,
         B1FkJBSGtXLmHCn6nG.deriveOutline(var2),
         var4,
         var4 == OtwE5WEsMJpsgf.GLASS ? 18.0F : 26.0F,
         0.94F,
         7.0F,
         var4 == OtwE5WEsMJpsgf.GLASS ? 32.0F : 25.0F,
         0.08F,
         true,
         0.32F
      );
      return Y94RGUqEsnEYi22n.builtin(var0, var1, var5);
   }
}
