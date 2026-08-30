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


import net.minecraft.block.Blocks;
import net.minecraft.block.Block;

@Ml5nP
@esYAbDw
public final class NoPushModule extends Module {
   private final BooleanSetting ignoreSetting = this.register(
      new BooleanSetting(
         "Ignore",
         "Push sources to ignore.",
         new String[]{
            "Water",
            "Blocks",
            "Entity Collision",
            "Powder Snow",
            "Berries"
         },
         "Water",
         "Blocks",
         "Entity Collision"
      )
   );

   public NoPushModule() {
      super(
         "No Push",
         "Disables selected push interactions.",
         Category.PLAYER
      );
   }

   @F2Bz9ynN4nZas
   public void nPA6MB3olp(sM8XnPGtsEZy var1) {
      switch (var1.getType()) {
         case COLLISION:
            var1.setCancelled(this.ignoreSetting.isSelected("Entity Collision"));
            break;
         case WATER:
            var1.setCancelled(this.ignoreSetting.isSelected("Water"));
            break;
         case BLOCK:
            var1.setCancelled(this.ignoreSetting.isSelected("Blocks"));
      }
   }

   @F2Bz9ynN4nZas
   public void TEBYJWLdTn(uAfSRDQ8yjhMsUyex var1) {
      Block var2 = var1.getBlock();
      if (var2 == Blocks.POWDER_SNOW) {
         var1.setCancelled(this.ignoreSetting.isSelected("Powder Snow"));
      } else if (var2 == Blocks.SWEET_BERRY_BUSH) {
         var1.setCancelled(this.ignoreSetting.isSelected("Berries"));
      }
   }
}
