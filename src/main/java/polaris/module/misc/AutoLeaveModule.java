package polaris.module.misc;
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


import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

@esYAbDw
@dtp3NYrM8Z
public final class AutoLeaveModule extends Module {
   public final StringSetting hp;
   private final KeybindSetting leaveType = this.register(
      new KeybindSetting(
         "Leave Type",
         "Leave action.",
         "Disconnect",
         "Hub",
         "Disconnect"
      )
   );
   private final BooleanSetting triggers = this.register(
      new BooleanSetting(
         "Triggers",
         "Auto leave triggers.",
         new String[]{"Players", "Staff", "HP"},
         "Players",
         "Staff"
      )
   );
   private final StringSetting distance = this.register(
      new StringSetting(
         "Max Distance", "Player trigger distance.", 10.0, 5.0, 40.0, 1.0
      )
   );

   public AutoLeaveModule() {
      super(
         "Auto Leave",
         "Leaves the server when selected danger triggers fire.",
         Category.MISC
      );
      this.hp = this.register(
         new StringSetting(
            "Minimum HP", "Health trigger threshold.", 8.0, 1.0, 40.0, 1.0
         )
      );
      this.distance.visibleWhen(() -> this.triggers.isSelected("Players"));
      this.hp.visibleWhen(() -> this.triggers.isSelected("HP"));
   }

   public void ic1qdV(Text var1) {
      if (mc.getNetworkHandler() != null) {
         if (this.leaveType.is("Hub")) {
            mc.getNetworkHandler().sendChatCommand("hub");
         } else {
            mc.getNetworkHandler().getConnection().disconnect(Text.of("[Auto Leave]\n").copy().append(var1));
         }

         this.setEnabled(false);
      }
   }

   @F2Bz9ynN4nZas
   public void lMUS0Kd0(TickEvent var1) {
      if (mc.player != null && mc.world != null && mc.getNetworkHandler() != null) {
         if (this.triggers.isSelected("HP")) {
            float var2 = buxJI5KPIcLGo.getResolvedHealth(mc.player, true);
            if (var2 > 0.0F && var2 <= this.hp.getFloat()) {
               this.ic1qdV(Text.literal(" - HP dropped to " + buxJI5KPIcLGo.formatHealthValue(var2)));
               return;
            }
         }

         if (!buxJI5KPIcLGo.isPvp()) {
            if (this.triggers.isSelected("Players")) {
               for (PlayerEntity var3 : mc.world.getPlayers()) {
                  if (var3 != mc.player && !XLOymh3OITXWHWZBBe.isFriend(var3) && !(mc.player.distanceTo(var3) >= this.distance.getFloat())) {
                     this.ic1qdV(var3.getName().copy().append(" - appeared nearby " + Math.round(mc.player.distanceTo(var3)) + "m"));
                     return;
                  }
               }
            }
         }
      }
   }
}
