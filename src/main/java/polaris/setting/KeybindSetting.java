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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@nGBvL
@Ml5nP
@esYAbDw
public class KeybindSetting extends Setting<String> {
   public final boolean renderDescription;
   public final List<String> modes;
   private final Set<String> warnedUnknown = new HashSet<>();

   public KeybindSetting(String var1, String var2, String var3, String... var4) {
      this(var1, var2, true, var3, var4);
   }

   public KeybindSetting(String var1, String var2, boolean var3, String var4, String... var5) {
      super(var1, var2, var4, C0Tmyn8tLH38TSMjmz.MODE);
      this.modes = List.of(var5);
      this.renderDescription = var3;
      this.setValue(var4);
   }

   public List<String> getModes() {
      return this.modes;
   }

   public boolean isSelected(String var1) {
      return this.is(var1);
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.getValue());
   }

   public String normalize(String var1) {
      if (this.modes.isEmpty()) {
         return "";
      }

      if (var1 == null) {
         return this.modes.getFirst();
      }

      for (String var3 : this.modes) {
         if (var3.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      if ("FunTimeSnap".equalsIgnoreCase(var1)) {
         for (String var5 : this.modes) {
            if ("FunTime".equalsIgnoreCase(var5)) {
               return var5;
            }
         }
      }

      if (this.warnedUnknown.add(var1)) {
         System.err
            .println(
               "[Polaris] Unknown mode '"
                  + var1
                  + "' for setting '"
                  + this.getName()
                  + "' — falling back to '"
                  + this.modes.getFirst()
                  + "'. Known modes: "
                  + this.modes
            );
      }

      return this.modes.getFirst();
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.setValue(var1.getAsString());
      }
   }

   public boolean shouldRenderDescription() {
      return this.renderDescription;
   }

   public boolean is(String var1) {
      return this.getValue().equals(this.normalize(var1));
   }
}
