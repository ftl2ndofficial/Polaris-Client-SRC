package polaris.module.visual;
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


import java.util.List;
import net.minecraft.client.MinecraftClient;

@VaQXV
@dtp3NYrM8Z
@SRt3sbY
@esYAbDw
public final class CosmeticsModule extends Module {
   public final eCxwQbKURSpYP5gcI3 wings;
   public final fVWGPAhiUXTqxbYHsC dashTrail;
   public final aCnahVYdAgHm5c trail;
   public final f0Vub3o6JiZAF3Vx totemAngel;
   private final R0IS3zYNJy7YuS jumpCircle = new R0IS3zYNJy7YuS();

   public CosmeticsModule() {
      super(
         "Cosmetics",
         "Jump circle, trails, dash trail, wings and totem angel.",
         Category.VISUAL
      );
      this.trail = new aCnahVYdAgHm5c();
      this.dashTrail = new fVWGPAhiUXTqxbYHsC();
      this.wings = new eCxwQbKURSpYP5gcI3();
      this.totemAngel = new f0Vub3o6JiZAF3Vx();
      this.Ho4AbR4(this.jumpCircle.settings());
      this.Ho4AbR4(this.trail.settings());
      this.Ho4AbR4(this.dashTrail.settings());
      this.Ho4AbR4(this.wings.settings());
      this.Ho4AbR4(this.totemAngel.settings());
   }

   public void Ho4AbR4(List<Setting<?>> var1) {
      for (Setting var3 : var1) {
         this.register(var3);
      }
   }

   @F2Bz9ynN4nZas
   public void i5Iw6OmM2VE3(eCxp6c9nLhwvCfxAZ var1) {
      if (this.jumpCircle.isOn()) {
         this.jumpCircle.onWorldRender(var1);
      }

      if (this.trail.isOn()) {
         this.trail.onWorldRender(var1);
      }

      if (this.dashTrail.isOn()) {
         this.dashTrail.onWorldRender(var1);
      }

      if (this.wings.isOn()) {
         this.wings.onWorldRender(var1);
      }

      if (this.totemAngel.isOn()) {
         this.totemAngel.onWorldRender(var1);
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (this.dashTrail.isOn()) {
         this.dashTrail.onTick(var1);
      }
   }

   @Override
   public void onEnable() {
      this.jumpCircle.onEnable();
   }

   @Override
   public void onDisable() {
      this.jumpCircle.onDisable();
      this.trail.onDisable();
      this.dashTrail.onDisable();
      this.wings.onDisable();
      this.totemAngel.onDisable();
   }

   @F2Bz9ynN4nZas
   public void gzVJty(YTg1JxEMt7 var1) {
      if (this.totemAngel.isOn()) {
         this.totemAngel.onPacket(var1);
      }
   }

   @F2Bz9ynN4nZas
   public void vooPMl3jDO0h(x5k0diISQJim5igAr var1) {
      if (this.jumpCircle.isOn()) {
         this.jumpCircle.onTick(var1);
      }

      if (this.trail.isOn()) {
         this.trail.onTick(var1);
      }
   }
}
