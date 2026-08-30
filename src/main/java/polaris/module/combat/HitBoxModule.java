package polaris.module.combat;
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


import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@SRt3sbY
@dtp3NYrM8Z
@esYAbDw
public class HitBoxModule extends Module {
   public final StringSetting yExpand;
   private final StringSetting xzExpand = this.register(
      new StringSetting("Expand XZ", "Expand target hitbox on X/Z.", 0.2, 0.0, 3.0, 0.05)
   );

   public HitBoxModule() {
      super("Hit Box", "Expands target hitboxes.", Category.COMBAT);
      this.yExpand = this.register(
         new StringSetting("Expand Y", "Expand target hitbox on Y.", 0.0, 0.0, 3.0, 0.05)
      );
   }

   public static Box apply(LivingEntity var0, Box var1) {
      Module var2 = SEM94wVxyfftRmvERT.getModules() == null ? null : SEM94wVxyfftRmvERT.getModules().getHitBox().orElse(null);
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var2 instanceof HitBoxModule var4 && var2.isEnabled() && var0 != var3.player && !XLOymh3OITXWHWZBBe.isFriend(var0)) {
         double var5 = var4.xzExpand.getValue() * 0.5;
         double var7 = var4.yExpand.getValue() * 0.5;
         return new Box(
            var1.minX - var5, var1.minY - var7, var1.minZ - var5, var1.maxX + var5, var1.maxY + var7, var1.maxZ + var5
         );
      } else {
         return var1;
      }
   }
}
