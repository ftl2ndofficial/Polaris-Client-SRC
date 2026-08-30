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
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.math.RoundingMode;

@esYAbDw
@Ml5nP
@VaQXV
@dtp3NYrM8Z
@nGBvL
public class StringSetting extends Setting<Double> {
   public final double max;
   public final double step;
   public final double min;

   public StringSetting(String var1, String var2, double var3, double var5, double var7, double var9) {
      super(var1, var2, var3, C0Tmyn8tLH38TSMjmz.NUMBER);
      this.min = var5;
      this.max = var7;
      this.step = var9 <= 0.0 ? 0.1 : var9;
      this.setValue(var3);
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 != null && !var1.isJsonNull()) {
         try {
            if (var1.isJsonObject()) {
               JsonObject var2 = var1.getAsJsonObject();
               if (var2.has("value")) {
                  this.ESBFRuuE(var2.get("value"));
               }

               return;
            }

            this.ESBFRuuE(var1);
         } catch (Exception var3) {
         }
      }
   }

   public void ESBFRuuE(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         JsonPrimitive var2 = var1.getAsJsonPrimitive();
         if (var2.isNumber()) {
            this.setValue(var2.getAsDouble());
         } else {
            if (var2.isString()) {
               String var3 = var2.getAsString().trim();
               if (var3.isEmpty()) {
                  return;
               }

               if ("true".equalsIgnoreCase(var3) || "false".equalsIgnoreCase(var3)) {
                  return;
               }

               this.setValue(Double.parseDouble(var3));
            }
         }
      }
   }

   @Override
   public JsonElement toJson() {
      return new JsonPrimitive(this.getValue());
   }

   public double getStep() {
      return this.step;
   }

   public double getMin() {
      return this.min;
   }

   public double getMax() {
      return this.max;
   }

   public float getFloat() {
      return this.getValue().floatValue();
   }

   public Double normalize(Double var1) {
      double var2 = var1 == null ? this.min : var1;
      double var4 = Math.max(this.min, Math.min(this.max, var2));
      double var6 = this.min + Math.round((var4 - this.min) / this.step) * this.step;
      return lBzKULnTFxn(Math.max(this.min, Math.min(this.max, var6)));
   }

   public static double lBzKULnTFxn(double var0) {
      return !Double.isFinite(var0) ? var0 : BigDecimal.valueOf(var0).setScale(9, RoundingMode.HALF_UP).stripTrailingZeros().doubleValue();
   }
}
