package polaris.module.player;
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


import net.minecraft.client.MinecraftClient;

@nGBvL
@VaQXV
public final class NameProtectModule extends Module {
   private final GroupSetting nameSetting = this.register(
      new GroupSetting(
         "Name",
         "Replacement nickname.",
         "cataclysm-dlc.tech",
         32
      )
   );
   private final ModeSetting friendsSetting = this.register(
      new ModeSetting(
         "Friends",
         "Hide friend nicknames when friend repository is available.",
         true
      )
   );

   public NameProtectModule() {
      super(
         "Name Protect",
         "Hides your nickname in rendered text.",
         Category.PLAYER
      );
   }

   @F2Bz9ynN4nZas
   public void auiR7XWO2H(xDaNVXyDSCdoe var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getSession() != null) {
         var1.replaceText(var2.getSession().getUsername(), this.nameSetting.getValue());
      }
   }
}
