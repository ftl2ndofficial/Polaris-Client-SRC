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
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;

@nGBvL
@esYAbDw
@Ml5nP
public abstract class Setting<T> {
   public T value;
   public final String name;
   private final List<u8APyNZAA8wJt<T>> listeners = new CopyOnWriteArrayList<>();
   public final C0Tmyn8tLH38TSMjmz type;
   public final String description;
   private BooleanSupplier visible = () -> true;
   public final T defaultValue;
   public final boolean persistent;

   public Setting(String var1, String var2, T var3, C0Tmyn8tLH38TSMjmz var4) {
      this(var1, var2, (T)var3, var4, true);
   }

   public Setting(String var1, String var2, T var3, C0Tmyn8tLH38TSMjmz var4, boolean var5) {
      if (var1 != null && !var1.isBlank()) {
         this.name = var1;
         this.description = var2 == null ? "" : var2;
         this.defaultValue = (T)var3;
         this.value = (T)var3;
         this.type = var4;
         this.persistent = var5;
      } else {
         throw new joTwrOrMHTUt("Setting name cannot be empty");
      }
   }

   public void fireChanged() {
      this.HmqppliEge(this.value, this.value);
   }

   public void addListener(u8APyNZAA8wJt<T> var1) {
      if (var1 != null) {
         this.listeners.add(var1);
      }
   }

   public T normalize(T var1) {
      return (T)var1;
   }

   public Setting<T> setVisible(boolean var1) {
      return this.visibleWhen(() -> var1);
   }

   public Setting<T> visibleWhen(BooleanSupplier var1) {
      this.visible = var1 == null ? () -> true : var1;
      return this;
   }

   public Setting<T> setVisible(BooleanSupplier var1) {
      return this.visibleWhen(var1);
   }

   public Setting<T> visible(BooleanSupplier var1) {
      return this.visibleWhen(var1);
   }

   public T getValue() {
      return this.value;
   }

   public C0Tmyn8tLH38TSMjmz getType() {
      return this.type;
   }

   public boolean isPersistent() {
      return this.persistent;
   }

   public String getName() {
      return this.name;
   }

   public abstract void fromJson(JsonElement var1);

   public String getDescription() {
      return this.description;
   }

   public void HmqppliEge(T var1, T var2) {
      for (u8APyNZAA8wJt var4 : this.listeners) {
         var4.onChanged(this, (T)var1, (T)var2);
      }
   }

   public void setValue(T var1) {
      Object var2 = this.normalize((T)var1);
      Object var3 = this.value;
      if (!Objects.equals(var3, var2)) {
         this.value = (T)var2;
         this.HmqppliEge((T)var3, (T)var2);
      }
   }

   public boolean isVisible() {
      return this.visible.getAsBoolean();
   }

   public void reset() {
      this.setValue(this.defaultValue);
   }

   public abstract JsonElement toJson();

   public T getDefaultValue() {
      return this.normalize(this.defaultValue);
   }
}
