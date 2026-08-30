package polaris.core;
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


import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@nGBvL
@dtp3NYrM8Z
@SRt3sbY
@VaQXV
@esYAbDw
public final class mxTJbLZB2KW {
   public final List<Y94RGUqEsnEYi22n> builtins;
   public static final int MAX_CUSTOM = 24;
   public final List<Y94RGUqEsnEYi22n> customs = new CopyOnWriteArrayList<>();
   public static final mxTJbLZB2KW INSTANCE = new mxTJbLZB2KW();
   public volatile String activePresetId;
   public boolean loadedFromHud;
   public volatile B1FkJBSGtXLmHCn6nG active = B1FkJBSGtXLmHCn6nG.defaults();

   public mxTJbLZB2KW() {
      this.activePresetId = "ocean";
      this.builtins = List.copyOf(webMMqmJHA.create());
      if (!this.builtins.isEmpty()) {
         this.active = this.builtins.get(0).state().copy();
         this.activePresetId = this.builtins.get(0).id();
      }
   }

   public synchronized void writeToHud() {
      HudModule var1 = HudModule.getInstance();
      if (var1 != null) {
         DNnwaNHpVq(var1, this.active);
      }
   }

   public static void DNnwaNHpVq(HudModule var0, B1FkJBSGtXLmHCn6nG var1) {
      var0.accentSetting().setValue(new Color(var1.accent.getRed(), var1.accent.getGreen(), var1.accent.getBlue(), 255));
      var0.backgroundSetting().setValue(new Color(var1.background.getRed(), var1.background.getGreen(), var1.background.getBlue(), 255));
      var0.styleSetting().setValue(var1.style.toHudMode());
      var0.blurStrengthSetting().setValue((double)var1.blurRadius);
      var0.opacitySetting().setValue((double)Math.round(var1.opacity * 100.0F));
      var0.roundingSetting().setValue((double)var1.rounding);
      var0.glassStrengthSetting().setValue((double)var1.glassStrength);
      var0.glassDistortionSetting().setValue((double)var1.glassDistortion);
      var0.shineSetting().setValue(var1.shine);
      var0.shineIntensitySetting().setValue((double)Math.round(var1.shineIntensity * 100.0F));
   }

   public boolean isLoadedFromHud() {
      return this.loadedFromHud;
   }

   public synchronized void mutate(B1FkJBSGtXLmHCn6nG var1) {
      this.setActive(var1);
   }

   public synchronized void setActive(B1FkJBSGtXLmHCn6nG var1) {
      if (var1 != null) {
         this.active = var1.copy();
         this.activePresetId = this.nXy7pAQy(this.active);
         this.writeToHud();
      }
   }

   public List<Y94RGUqEsnEYi22n> customs() {
      return Collections.unmodifiableList(this.customs);
   }

   public List<Y94RGUqEsnEYi22n> allPresets() {
      ArrayList var1 = new ArrayList(this.builtins.size() + this.customs.size());
      var1.addAll(this.builtins);
      var1.addAll(this.customs);
      return var1;
   }

   public String activePresetId() {
      return this.activePresetId;
   }

   public synchronized void loadFromHud(HudModule var1) {
      if (var1 != null) {
         this.customs.clear();
         this.customs.addAll(TbwNNDsvdjCh.loadCustoms());
         this.active = NrWVOiZ4j(var1);
         this.activePresetId = this.nXy7pAQy(this.active);
         this.loadedFromHud = true;
      }
   }

   public B1FkJBSGtXLmHCn6nG active() {
      return this.active;
   }

   public static B1FkJBSGtXLmHCn6nG NrWVOiZ4j(HudModule var0) {
      Color var1 = var0.accentSetting().getRawValue();
      Color var2 = var0.backgroundSetting().getRawValue();
      OtwE5WEsMJpsgf var3 = OtwE5WEsMJpsgf.fromHud(var0.styleSetting().getValue());
      float var4 = (float)(var0.opacitySetting().getValue() / 100.0);
      float var5 = (float)(var0.shineIntensitySetting().getValue() / 100.0);
      return new B1FkJBSGtXLmHCn6nG(
         var1,
         var2,
         Color.WHITE,
         B1FkJBSGtXLmHCn6nG.deriveOutline(var1),
         var3,
         var0.blurStrengthSetting().getFloat(),
         var4,
         var0.roundingSetting().getFloat(),
         var0.glassStrengthSetting().getFloat(),
         var0.glassDistortionSetting().getFloat(),
         var0.shineSetting().getValue(),
         var5
      );
   }

   public String nXy7pAQy(B1FkJBSGtXLmHCn6nG var1) {
      for (Y94RGUqEsnEYi22n var3 : this.allPresets()) {
         if (var3.state().equals(var1)) {
            return var3.id();
         }
      }

      return "";
   }

   public synchronized boolean deleteCustom(String var1) {
      boolean var2 = this.customs.removeIf(var1x -> !var1x.builtIn() && var1x.id().equals(var1));
      if (var2) {
         if (var1.equals(this.activePresetId)) {
            this.activePresetId = this.nXy7pAQy(this.active);
         }

         TbwNNDsvdjCh.saveCustoms(this.customs);
      }

      return var2;
   }

   public static mxTJbLZB2KW get() {
      return INSTANCE;
   }

   public String HOqYIv9Qh() {
      int var1 = 1;

      label18:
      while (true) {
         String var2 = "Своя " + var1;

         for (Y94RGUqEsnEYi22n var4 : this.customs) {
            if (var4.name().equalsIgnoreCase(var2)) {
               var1++;
               continue label18;
            }
         }

         return var2;
      }
   }

   public Y94RGUqEsnEYi22n findPreset(String var1) {
      if (var1 == null) {
         return null;
      }

      for (Y94RGUqEsnEYi22n var3 : this.builtins) {
         if (var3.id().equals(var1)) {
            return var3;
         }
      }

      for (Y94RGUqEsnEYi22n var5 : this.customs) {
         if (var5.id().equals(var1)) {
            return var5;
         }
      }

      return null;
   }

   public synchronized Y94RGUqEsnEYi22n saveCustom(String var1) {
      String var2 = var1 != null && !var1.isBlank() ? var1.trim() : this.HOqYIv9Qh();
      Y94RGUqEsnEYi22n var3 = Y94RGUqEsnEYi22n.custom(var2, this.active.copy());
      this.customs.removeIf(var1x -> !var1x.builtIn() && var1x.name().equalsIgnoreCase(var2));

      while (this.customs.size() >= 24) {
         this.customs.remove(0);
      }

      this.customs.add(var3);
      this.activePresetId = var3.id();
      this.writeToHud();
      TbwNNDsvdjCh.saveCustoms(this.customs);
      return var3;
   }

   public synchronized void applyPreset(String var1) {
      Y94RGUqEsnEYi22n var2 = this.findPreset(var1);
      if (var2 != null) {
         this.active = var2.state().copy();
         this.activePresetId = var2.id();
         this.writeToHud();
      }
   }

   public List<Y94RGUqEsnEYi22n> builtins() {
      return this.builtins;
   }
}
