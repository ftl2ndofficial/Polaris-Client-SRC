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
import java.util.List;

@esYAbDw
@nGBvL
@VaQXV
public final class hQq3LALbAP7VKX2ah {
   public hQq3LALbAP7VKX2ah() {
   }

   public static List<LjcgbSdTEnGHbJ8oG> createRows(List<Setting<?>> var0) {
      ArrayList var1 = new ArrayList();

      for (Setting var3 : var0) {
         LjcgbSdTEnGHbJ8oG var4 = create(null, var3);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static LjcgbSdTEnGHbJ8oG create(String var0, Setting<?> var1) {
      LjcgbSdTEnGHbJ8oG var2 = null;
      if (var1 instanceof ModeSetting) {
         var2 = new MGjkuLsr4pVsiB((ModeSetting)var1);
      } else if (var1 instanceof ColorSetting) {
         var2 = new BdxOFVFwqpuQeaSP((ColorSetting)var1);
      } else if (var1 instanceof StringSetting) {
         var2 = new XrYRHXdfd9W91aSha((StringSetting)var1);
      } else if (var1 instanceof KeybindSetting) {
         var2 = new JJfUFmLYCcip((KeybindSetting)var1);
      } else if (var1 instanceof BooleanSetting) {
         var2 = new JJfUFmLYCcip((BooleanSetting)var1);
      } else if (var1 instanceof ListSetting) {
         var2 = new LGDJZgjMeZlfT0z((ListSetting)var1);
      } else if (var1 instanceof GroupSetting) {
         var2 = new ALKmEJlYRf((GroupSetting)var1);
      } else if (var1 instanceof BindSetting) {
         var2 = new kKyoa1jzdNwMVuHB((BindSetting)var1);
      }

      return var2 == null ? null : var2.context(var0);
   }
}
