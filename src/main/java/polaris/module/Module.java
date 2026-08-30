package polaris.module;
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
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@dtp3NYrM8Z
@VaQXV
public abstract class Module implements MinecraftInstance {
   public String name;
   public Category category;
   private final List<Setting<?>> settings = new ArrayList<>();
   public final List<prlfgM5oTeJTSxv> listeners;
   public final BindSetting bindSetting;
   public boolean starred;
   private final List<Setting<?>> settingsView = Collections.unmodifiableList(this.settings);
   public EventBus eventBus;
   public boolean hidden;
   public String description;
   public boolean enabled;

   public Module(String var1, String var2, Category var3) {
      this();
      this.configure(var1, var2, var3);
   }

   public Module() {
      this.listeners = new CopyOnWriteArrayList<>();
      this.bindSetting = new BindSetting(
         "Bind", "Module key bind.", BGQxgKlDWAZ9mTia.NONE, false
      );
      this.bindSetting.addListener((var1, var2, var3) -> this.RqK3niD9bBHd());
   }

   public boolean showsInModuleList() {
      return true;
   }

   public final void configure(String var1, String var2, Category var3) {
      if (var1 != null && !var1.isBlank()) {
         this.name = var1;
         this.description = var2 == null ? "" : var2;
         this.category = var3 == null ? Category.MISC : var3;
      } else {
         throw new Ber5YeQUyft0YSOwx("Module name cannot be empty");
      }
   }

   public void onDisable() {
   }

   public void onTick(MinecraftClient var1) {
   }

   public final void initialize(EventBus var1) {
      this.eventBus = var1;
      if (this.enabled && var1 != null) {
         var1.register(this);
      }
   }

   public final boolean isEnabled() {
      return this.enabled;
   }

   public final void addStateListener(prlfgM5oTeJTSxv var1) {
      if (var1 != null) {
         this.listeners.add(var1);
      }
   }

   public final void setStarred(boolean var1) {
      if (this.starred != var1) {
         this.starred = var1;
         this.RqK3niD9bBHd();
      }
   }

   public final void toggle() {
      this.setEnabled(!this.enabled);
   }

   public final boolean isStarred() {
      return this.starred;
   }

   public final <S extends Setting<?>> S register(S var1) {
      if (var1 == null) {
         throw new Ber5YeQUyft0YSOwx("Cannot register null setting in " + this.name);
      }

      this.settings.add(var1);
      var1.addListener((var1x, var2, var3) -> this.RqK3niD9bBHd());
      return (S)var1;
   }

   public final String getDescription() {
      return this.description;
   }

   public final BindSetting getBindSetting() {
      return this.bindSetting;
   }

   public final void setBind(BGQxgKlDWAZ9mTia var1) {
      this.bindSetting.setValue(var1);
   }

   public final void setHidden(boolean var1) {
      if (this.hidden != var1) {
         this.hidden = var1;
         this.RqK3niD9bBHd();
      }
   }

   public final BGQxgKlDWAZ9mTia getBind() {
      return this.bindSetting.getValue();
   }

   public final boolean isHidden() {
      return this.hidden;
   }

   public void RqK3niD9bBHd() {
      for (prlfgM5oTeJTSxv var2 : this.listeners) {
         var2.onChanged(this);
      }
   }

   public final Category getCategory() {
      return this.category;
   }

   public final String getName() {
      return this.name;
   }

   public final void setEnabled(boolean var1) {
      if (this.enabled != var1) {
         this.enabled = var1;
         if (var1) {
            if (this.eventBus != null) {
               this.eventBus.register(this);
            }

            this.onEnable();
         } else {
            this.onDisable();
            if (this.eventBus != null) {
               this.eventBus.unregister(this);
            }
         }

         SEM94wVxyfftRmvERT.postEvent(new QLIn0KtinF(this, var1));
         KONRIsT2NnpPYhyL.notifyModuleToggle(this.name, var1);
         this.RqK3niD9bBHd();
      }
   }

   public void onEnable() {
   }

   public final List<Setting<?>> getSettings() {
      return this.settingsView;
   }
}
