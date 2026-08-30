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


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;

@esYAbDw
@Ml5nP
public final class K6sRTqCPE4R0TefdS {
   public final List<RpucpMPARus> memories;
   public static final int MAX_MEMORIES = 12;
   public static final long CONFIRMED_DEATH_GRACE_MS = 300L;
   public final MinecraftClient minecraft = MinecraftClient.getInstance();
   public static final long MEMORY_LIFETIME_MS = 950L;

   public K6sRTqCPE4R0TefdS() {
      this.memories = new ArrayList<>();
   }

   public void tick(Consumer<LivingEntity> var1) {
      if (!this.memories.isEmpty()) {
         Iterator var2 = this.memories.iterator();

         while (var2.hasNext()) {
            RpucpMPARus var3 = (RpucpMPARus)var2.next();
            if (!var3.OWVAiU7()) {
               var2.remove();
            } else if (var3.geXwTr0nWU(this.minecraft)) {
               var2.remove();
            } else {
               if (!var3.triggered && var3.Yszrxkv()) {
                  var1.accept(var3.entity);
                  var3.pOJcyZ9ZIF();
               }

               if (!var3.OWVAiU7()) {
                  var2.remove();
               }
            }
         }
      }
   }

   public void clear() {
      this.memories.clear();
   }

   public void remember(LivingEntity var1, boolean var2) {
      if (var1 != null && var1 != this.minecraft.player && var1.age >= 2 && var1.isAlive()) {
         if (var2 || var1 instanceof PlayerEntity) {
            for (RpucpMPARus var4 : this.memories) {
               if (var4.cyjDah9FgjBf(var1)) {
                  var4.ldpmxTAvn(var1);
                  return;
               }
            }

            while (this.memories.size() >= 12) {
               this.memories.removeFirst();
            }

            this.memories.add(new RpucpMPARus(var1));
         }
      }
   }
}
