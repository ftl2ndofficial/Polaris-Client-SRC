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


import java.util.Locale;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

@esYAbDw
@nGBvL
public final class r6BVESrdXQYOOLmm6x extends Module {
   public final GroupSetting password = this.register(
      new GroupSetting(
         "Password",
         "Server auth password.",
         "cataclysmPass123",
         64
      )
   );

   public r6BVESrdXQYOOLmm6x() {
      super("Auto Auth", "Automatically sends /login and /register commands.", Category.MISC);
   }

   @F2Bz9ynN4nZas
   public void QUEvUTH(YTg1JxEMt7 var1) {
      if (var1.isReceive() && mc.player != null && mc.world != null && mc.player.networkHandler != null) {
         if (var1.getPacket() instanceof GameMessageS2CPacket var2) {
            String var5 = this.password.getValue() == null ? "" : this.password.getValue().trim();
            if (var5.length() >= 4) {
               String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
               if (!var4.contains("войдите") && !var4.contains("/login")) {
                  if (var4.contains("зарегистрируйтесь")
                     || var4.contains("регистрация")
                     || var4.contains("/reg")) {
                     mc.player.networkHandler.sendChatCommand("reg " + var5 + " " + var5);
                  }
               } else {
                  mc.player.networkHandler.sendChatCommand("login " + var5);
               }
            }
         }
      }
   }
}
