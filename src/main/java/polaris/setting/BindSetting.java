package polaris.setting;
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


import com.google.gson.JsonElement;

@SRt3sbY
@Ml5nP
@esYAbDw
public class BindSetting extends Setting<BGQxgKlDWAZ9mTia> {
   public BindSetting(String var1, String var2, BGQxgKlDWAZ9mTia var3, boolean var4) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.BIND, var4);
   }

   public BindSetting(String var1, String var2, BGQxgKlDWAZ9mTia var3) {
      this(var1, var2, var3, true);
   }

   public BGQxgKlDWAZ9mTia normalize(BGQxgKlDWAZ9mTia var1) {
      return var1 == null ? BGQxgKlDWAZ9mTia.NONE : var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      this.setValue(BGQxgKlDWAZ9mTia.fromJson(var1));
   }

   @Override
   public JsonElement toJson() {
      return this.getValue().toJson();
   }
}
