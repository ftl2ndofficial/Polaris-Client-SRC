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
import java.util.function.Function;
import net.minecraft.text.Text;

@Ml5nP
@VaQXV
@nGBvL
public final class a8zuZnQyq4<T> {
   public int page = 1;
   public final int pageSize;
   public final List<T> items;

   public a8zuZnQyq4(List<T> var1) {
      this(var1, 8);
   }

   public a8zuZnQyq4(List<T> var1, int var2) {
      this.items = var1 == null ? List.of() : var1;
      this.pageSize = Math.max(1, var2);
   }

   public void setPage(int var1) {
      this.page = Math.max(1, var1);
   }

   public void display(Runnable var1, Function<T, Text> var2, String var3) {
      if (var1 != null) {
         var1.run();
      }

      int var4 = Math.max(1, (int)Math.ceil((double)this.items.size() / this.pageSize));
      int var5 = Math.min(this.page, var4);
      int var6 = (var5 - 1) * this.pageSize;
      int var7 = Math.min(this.items.size(), var6 + this.pageSize);
      PSLKbkgElrVvTGa var8 = PSLKbkgElrVvTGa.getInstance();

      for (int var9 = var6; var9 < var7; var9++) {
         Text var10 = (Text)var2.apply(this.items.get(var9));
         if (var8 != null) {
            var8.sendRaw(var10);
         }
      }

      if (var8 != null && var4 > 1) {
         var8.sendMessage("Page " + var5 + "/" + var4 + " | " + var3 + " <page>");
      }
   }
}
