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


import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;

@nGBvL
@SRt3sbY
@esYAbDw
public class aUTu7tpddBsgFE {
   public final int[] spookyTicks;
   public final int[] defaultTicks;
   private final int[] funTimeTicks = new int[]{10, 11, 10, 12};
   public long lastClickTime;
   private final int[] funTimeFovTicks = new int[]{9, 10, 9, 11};

   public aUTu7tpddBsgFE() {
      this.spookyTicks = new int[]{10, 11, 12, 13, 12};
      this.defaultTicks = new int[]{10, 11};
      this.lastClickTime = System.currentTimeMillis();
   }

   public boolean oF4vNm0QLBy() {
      AuraModule var1 = AuraModule.getInstance();
      int var2 = var1 == null ? 0 : var1.getAttackHandlerRaw().getCount();
      if (var1 != null && var1.isEnabled()) {
         if ("FunTime".equals(var1.getMode().getValue())) {
            return this.hasTicksElapsedSinceLastClick(Math.max(1, this.funTimeTicks[var2 % this.funTimeTicks.length] - 1));
         }

         if ("FunTime FOV".equals(var1.getMode().getValue())) {
            return this.hasTicksElapsedSinceLastClick(Math.max(1, this.funTimeFovTicks[var2 % this.funTimeFovTicks.length] - 1));
         }

         if ("SpookyTime".equals(var1.getMode().getValue())) {
            return this.hasTicksElapsedSinceLastClick(Math.max(1, this.spookyTicks[var2 % this.spookyTicks.length] - 1));
         }
      }

      return this.hasTicksElapsedSinceLastClick(Math.max(1, this.defaultTicks[var2 % this.defaultTicks.length] - 1));
   }

   public long lastClickPassed() {
      return System.currentTimeMillis() - this.lastClickTime;
   }

   public boolean hasTicksElapsedSinceLastClick(int var1) {
      float var2 = Math.max(1.0F, AuraModule.activeTps());
      return (float)this.lastClickPassed() >= (float)(var1 * 50L) * (20.0F / var2);
   }

   public boolean k4cuskffy2II(MinecraftClient var1) {
      ItemStack var2 = var1.player.getMainHandStack();
      return var2.getItem().getTranslationKey().toLowerCase().contains("mace");
   }

   public void recalculate() {
      this.lastClickTime = System.currentTimeMillis();
   }

   public boolean isCooldownComplete(boolean var1, float var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.player != null) {
         boolean var4 = this.k4cuskffy2II(var3);
         float var5 = var2;
         float var6 = Math.max(1.0F, var3.player.getAttackCooldownProgressPerTick());
         if (var1) {
            float var7 = Math.max(1.0F, AuraModule.activeTps());
            float var8 = 20.0F / var7;
            var5 *= var8;
            var6 *= var8;
         }

         long var10 = Math.max(0L, Math.round(Math.max(0.0F, var6 * 0.82F - var5) * 50.0F));
         boolean var9 = var4 || var3.player.getAttackCooldownProgress(var5) > 0.82F;
         return var9 && this.lastClickPassed() >= var10 && this.oF4vNm0QLBy();
      } else {
         return false;
      }
   }
}
