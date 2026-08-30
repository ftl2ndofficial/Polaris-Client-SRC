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
@Ml5nP
public class ModeSetting extends Setting<Boolean> {
   public ModeSetting(String var1, String var2, boolean var3) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.BOOLEAN);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.getValue());
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            JsonPrimitive var2 = var1.getAsJsonPrimitive();
            if (var2.isBoolean()) {
               this.setValue(var2.getAsBoolean());
            } else if (var2.isNumber()) {
               this.setValue(var2.getAsDouble() != 0.0);
            } else if (var2.isString()) {
               String var3 = var2.getAsString().trim();
               if ("true".equalsIgnoreCase(var3) || "1".equals(var3)) {
                  this.setValue(true);
               } else if ("false".equalsIgnoreCase(var3) || "0".equals(var3)) {
                  this.setValue(false);
               }
            }
         } catch (Exception var4) {
         }
      }
   }

      public String[] getModes() {
      return new String[0];
   }

   public boolean isEnabled() {
      return Boolean.TRUE.equals(this.getValue());
   }
}
