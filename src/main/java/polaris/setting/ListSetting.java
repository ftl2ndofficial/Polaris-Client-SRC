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
import com.google.gson.JsonObject;
import java.awt.Color;

@Ml5nP
@VaQXV
public class ListSetting extends Setting<Color> {
   private boolean syncTheme = false;

   public ListSetting(String var1, String var2, Color var3) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.COLOR);
   }

   public boolean isSyncTheme() {
      return this.syncTheme;
   }

   public int EHQadjENeBH(int var1) {
      return Math.max(0, Math.min(255, var1));
   }

   public Color getRawValue() {
      return (Color)super.getValue();
   }

   public Color getValue() {
      if (this.syncTheme) {
         try {
            int var1 = HQYMOA2zFW.current().accentColorRgb;
            int var2 = ((Color)super.getValue()).getAlpha();
            return new Color(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, var2);
         } catch (Throwable var3) {
            return (Color)super.getValue();
         }
      } else {
         return (Color)super.getValue();
      }
   }

   public void setSyncTheme(boolean var1) {
      if (this.syncTheme != var1) {
         this.syncTheme = var1;
         this.fireChanged();
      }
   }

   public Color normalize(Color var1) {
      return var1 == null ? new Color(255, 255, 255, 255) : var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         if (var2.has("syncTheme")) {
            this.syncTheme = var2.get("syncTheme").getAsBoolean();
         }

         if (var2.has("rgba")) {
            this.setValue(new Color(var2.get("rgba").getAsInt(), true));
         } else {
            int var3 = var2.has("red") ? var2.get("red").getAsInt() : ((Color)super.getValue()).getRed();
            int var4 = var2.has("green") ? var2.get("green").getAsInt() : ((Color)super.getValue()).getGreen();
            int var5 = var2.has("blue") ? var2.get("blue").getAsInt() : ((Color)super.getValue()).getBlue();
            int var6 = var2.has("alpha") ? var2.get("alpha").getAsInt() : ((Color)super.getValue()).getAlpha();
            this.setValue(new Color(this.EHQadjENeBH(var3), this.EHQadjENeBH(var4), this.EHQadjENeBH(var5), this.EHQadjENeBH(var6)));
         }
      }
   }

   @Override
   public JsonElement toJson() {
      Color var1 = (Color)super.getValue();
      JsonObject var2 = new JsonObject();
      var2.addProperty("red", var1.getRed());
      var2.addProperty("green", var1.getGreen());
      var2.addProperty("blue", var1.getBlue());
      var2.addProperty("alpha", var1.getAlpha());
      var2.addProperty("rgba", var1.getRGB());
      var2.addProperty("syncTheme", this.syncTheme);
      return var2;
   }
}
