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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@esYAbDw
public class BooleanSetting extends Setting<Set<String>> {
   public final List<String> modes;
   public final boolean renderDescription;

   public BooleanSetting(String var1, String var2, String[] var3, String... var4) {
      this(var1, var2, true, var3, var4);
   }

   public BooleanSetting(String var1, String var2, boolean var3, String[] var4, String... var5) {
      super(var1, var2, new LinkedHashSet<>(Arrays.asList(var5)), C0Tmyn8tLH38TSMjmz.MULTI_MODE);
      this.modes = List.of(var4);
      this.renderDescription = var3;
      this.setValue(new LinkedHashSet<>(Arrays.asList(var5)));
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && var1.isJsonArray()) {
         LinkedHashSet var2 = new LinkedHashSet();

         for (JsonElement var4 : var1.getAsJsonArray()) {
            if (var4.isJsonPrimitive()) {
               String var5 = this.XnMzvGrg21VX(var4.getAsString());
               if (!var5.isEmpty()) {
                  var2.add(var5);
               }
            }
         }

         this.setValue(var2);
      }
   }

   public Set<String> normalize(Set<String> var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      if (var1 == null) {
         return var2;
      }

      for (String var4 : var1) {
         String var5 = this.XnMzvGrg21VX(var4);
         if (!var5.isEmpty()) {
            var2.add(var5);
         }
      }

      return var2;
   }

   public boolean shouldRenderDescription() {
      return this.renderDescription;
   }

   public String XnMzvGrg21VX(String var1) {
      if (var1 == null) {
         return "";
      }

      for (String var3 : this.modes) {
         if (var3.equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return "";
   }

   public void setSelected(String var1, boolean var2) {
      LinkedHashSet var3 = new LinkedHashSet<>(this.getValue());
      String var4 = this.XnMzvGrg21VX(var1);
      if (var2) {
         var3.add(var4);
      } else {
         var3.remove(var4);
      }

      this.setValue(var3);
   }

   public List<String> getModes() {
      return this.modes;
   }

   @Override
   public JsonElement toJson() {
      JsonArray var1 = new JsonArray();

      for (String var3 : this.getValue()) {
         var1.add(var3);
      }

      return var1;
   }

   public boolean isSelected(String var1) {
      return this.getValue().contains(this.XnMzvGrg21VX(var1));
   }

   public int selectedCount() {
      return this.getValue().size();
   }
}
