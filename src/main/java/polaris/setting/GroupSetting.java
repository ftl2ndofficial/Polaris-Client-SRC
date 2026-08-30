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
import com.google.gson.JsonPrimitive;

@SRt3sbY
@nGBvL
@VaQXV
@Ml5nP
public class GroupSetting extends Setting<String> {
   public final int maxLength;

   public GroupSetting(String var1, String var2, String var3, int var4) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.STRING);
      this.maxLength = Math.max(1, var4);
      this.setValue(var3);
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.setValue(var1.getAsString());
      }
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.getValue());
   }

   public String normalize(String var1) {
      String var2 = var1 == null ? "" : var1;
      return var2.length() > this.maxLength ? var2.substring(0, this.maxLength) : var2;
   }
}
