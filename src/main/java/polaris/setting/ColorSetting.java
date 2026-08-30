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
import com.google.gson.JsonNull;

@VaQXV
@SRt3sbY
@nGBvL
public class ColorSetting extends Setting<Runnable> {
   public ColorSetting(String var1, String var2, Runnable var3) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.BUTTON, false);
   }

   public void press() {
      if (this.getValue() != null) {
         this.getValue().run();
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
   }

   @Override
   public JsonElement toJson() {
      return JsonNull.INSTANCE;
   }
}
