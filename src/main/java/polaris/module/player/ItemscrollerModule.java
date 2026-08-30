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


import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@nGBvL
@SRt3sbY
@esYAbDw
public final class ItemscrollerModule extends Module {
   private final HoHb6zipGTKw stopWatch = new HoHb6zipGTKw();
   private final StringSetting scrollDelay = this.register(
      new StringSetting(
         "Scroll Delay",
         "Delay between item scroll clicks.",
         50.0,
         0.0,
         200.0,
         1.0
      )
   );

   public ItemscrollerModule() {
      super("ItemScroller", "Item Scroller", Category.PLAYER);
   }

   @F2Bz9ynN4nZas
   public void qDH7mkhZEwIx(CV11LCO2PtUEtCO var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.interactionManager != null) {
         int var3 = var1.getSlotId();
         if (var3 >= 0 && var3 < var2.player.currentScreenHandler.slots.size()) {
            Slot var4 = var2.player.currentScreenHandler.getSlot(var3);
            if (var4.hasStack()) {
               Item var5 = var4.getStack().getItem();
               if (var5 != null
                  && sMogy9Rf9lD8m.isKey(var2.options.sneakKey)
                  && sMogy9Rf9lD8m.isKey(var2.options.sprintKey)
                  && this.stopWatch.every(50.0)) {
                  xAMMaal5bV.slots()
                     .filter(var2x -> var2x.hasStack() && var2x.getStack().getItem().equals(var5) && var2x.inventory.equals(var4.inventory))
                     .forEach(var2x -> {
                        int var3x = xAMMaal5bV.getMenuSlotId(var2x);
                        if (var3x != -1) {
                           var2.interactionManager.clickSlot(var2.player.currentScreenHandler.syncId, var3x, 1, var1.getActionType(), var2.player);
                        }
                     });
               }
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void vCxh5pGiBeN(AAaBk6iFwK6UeF var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.interactionManager != null) {
         Slot var3 = var1.getSlotHover();
         SlotActionType var4 = sMogy9Rf9lD8m.isKey(var2.options.dropKey)
            ? SlotActionType.THROW
            : (sMogy9Rf9lD8m.isKey(var2.options.attackKey) ? SlotActionType.QUICK_MOVE : null);
         if (sMogy9Rf9lD8m.isKey(var2.options.sneakKey)
            && !sMogy9Rf9lD8m.isKey(var2.options.sprintKey)
            && var3 != null
            && var3.hasStack()
            && var4 != null
            && this.stopWatch.every(this.scrollDelay.getValue())) {
            int var5 = xAMMaal5bV.getMenuSlotId(var3);
            if (var5 != -1) {
               var2.interactionManager.clickSlot(var2.player.currentScreenHandler.syncId, var5, var4 == SlotActionType.THROW ? 1 : 0, var4, var2.player);
            }
         }
      }
   }
}
