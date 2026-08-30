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


import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType.Default;

@Ml5nP
@dtp3NYrM8Z
public class PAerBEGkchf2cWgB {
   public long getPrice(ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ClientPlayerEntity var3 = var2.player;
      if (var3 != null && var1 != null && !var1.isEmpty()) {
         try {
            List var4 = var1.getTooltip(
               TooltipContext.create(var2.world), var3, var2.options.advancedItemTooltips ? Default.ADVANCED : Default.BASIC
            );

            for (int var5 = 1; var5 < var4.size(); var5++) {
               String var6 = ((Text)var4.get(var5)).getString();
               if (var6.toLowerCase(Locale.ROOT).replace('e', 'е').replace('a', 'а').contains("цена")) {
                  String var7 = var6.chars()
                     .filter(var0 -> var0 >= 48 && var0 <= 57)
                     .mapToObj(var0 -> String.valueOf((char)var0))
                     .collect(Collectors.joining());
                  if (!var7.isEmpty()) {
                     return Long.parseLong(var7);
                  }
               }
            }
         } catch (Throwable var8) {
         }

         return -1L;
      } else {
         return -1L;
      }
   }
}
