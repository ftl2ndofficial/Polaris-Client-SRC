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


import java.util.Locale;
import net.minecraft.text.Text;
import net.minecraft.text.MutableText;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.text.ClickEvent.CopyToClipboard;

@dtp3NYrM8Z
public final class DeathCoordsModule extends Module {
   public DeathCoordsModule() {
      super(
         "Death Coords",
         "Prints death coordinates to chat.",
         Category.MISC
      );
   }

   @F2Bz9ynN4nZas
   public void RHUNi5QHUc(YTg1JxEMt7 var1) {
      if (var1.isReceive() && mc.player != null && mc.world != null) {
         if (var1.getPacket() instanceof DeathMessageS2CPacket) {
            String var2 = String.format(
               Locale.ROOT,
               "%.0f %.0f %.0f",
               mc.player.getX(),
               mc.player.getY(),
               mc.player.getZ()
            );
            MutableText var3 = Text.literal(var2).styled(var1x -> var1x.withClickEvent(new CopyToClipboard(var2)));
            mc.player.sendMessage(var3, false);
         }
      }
   }
}
