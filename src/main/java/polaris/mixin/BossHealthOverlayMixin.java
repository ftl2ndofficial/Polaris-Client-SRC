package polaris.mixin;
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


import polaris.core.KONRIsT2NnpPYhyL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.mixin.accessor.BossHealthOverlayAccessor;

@Mixin(BossBarHud.class)
public abstract class BossHealthOverlayMixin {
   @Unique
   private final List<Entry<UUID, ClientBossBar>> cataclysm$hidden = new ArrayList<>();
   @Unique
   private boolean cataclysm$pushed;

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), require = 0)
   private void cataclysm$beforeBossBars(DrawContext graphics, CallbackInfo ci) {
      this.cataclysm$restoreHidden();
      this.cataclysm$pushed = false;
      if (KONRIsT2NnpPYhyL.isLive()) {
         try {
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)this).cataclysm$getEvents();
            if (events != null && !events.isEmpty()) {
               Iterator<Entry<UUID, ClientBossBar>> it = events.entrySet().iterator();

               while (it.hasNext()) {
                  Entry<UUID, ClientBossBar> entry = it.next();
                  if (KONRIsT2NnpPYhyL.isIntegratedBossbar(entry.getValue())) {
                     this.cataclysm$hidden.add(Map.entry(entry.getKey(), entry.getValue()));
                     it.remove();
                  }
               }
            }

            float offset = KONRIsT2NnpPYhyL.bossbarPushDown();
            if (offset > 0.5F) {
               graphics.getMatrices().pushMatrix();
               graphics.getMatrices().translate(0.0F, offset);
               this.cataclysm$pushed = true;
            }
         } catch (Throwable throwable) {
            this.cataclysm$restoreHidden();
            this.cataclysm$pushed = false;
         }
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("RETURN"), require = 0)
   private void cataclysm$afterBossBars(DrawContext graphics, CallbackInfo ci) {
      if (this.cataclysm$pushed) {
         this.cataclysm$pushed = false;

         try {
            graphics.getMatrices().popMatrix();
         } catch (Throwable var4) {
         }
      }

      this.cataclysm$restoreHidden();
   }

   @Unique
   private void cataclysm$restoreHidden() {
      if (!this.cataclysm$hidden.isEmpty()) {
         try {
            Map<UUID, ClientBossBar> events = ((BossHealthOverlayAccessor)this).cataclysm$getEvents();
            if (events != null) {
               for (Entry<UUID, ClientBossBar> entry : this.cataclysm$hidden) {
                  events.putIfAbsent(entry.getKey(), entry.getValue());
               }
            }
         } catch (Throwable var4) {
         }

         this.cataclysm$hidden.clear();
      }
   }
}
