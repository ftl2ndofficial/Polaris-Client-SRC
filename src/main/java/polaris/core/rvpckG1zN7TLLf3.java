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
import java.util.concurrent.ThreadLocalRandom;

@dtp3NYrM8Z
@SRt3sbY
@Ml5nP
@VaQXV
public final class rvpckG1zN7TLLf3 {
   private static final String[] NAME_PARTS = new String[]{
      "Nova",
      "Luna",
      "Pixel",
      "Ghost",
      "Frost",
      "Echo",
      "Raven",
      "Blade",
      "Polar",
      "Astra"
   };
   public final JDvVVpsZePIrGRJEJ accounts = new JDvVVpsZePIrGRJEJ();
   public uamBAzcFojAu sort = uamBAzcFojAu.LAST_USED;

   public fUENcloUyBCZ selected() {
      return this.accounts.getSelected();
   }

   public List<fUENcloUyBCZ> list() {
      return this.accounts.list(this.sort);
   }

   public boolean delete(String var1) {
      return this.accounts.delete(var1);
   }

   public void setSort(uamBAzcFojAu var1) {
      this.sort = var1 == null ? uamBAzcFojAu.LAST_USED : var1;
   }

   public String randomName() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      return NAME_PARTS[var1.nextInt(NAME_PARTS.length)] + var1.nextInt(100, 10000);
   }

   public boolean add(String var1) {
      return this.accounts.add(var1);
   }

   public uamBAzcFojAu sort() {
      return this.sort;
   }

   public boolean select(String var1) {
      if (iXzWqcL03a.switchTo(var1) && this.accounts.select(var1)) {
         vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.ACCOUNTSWITCH, 1.0F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   public boolean pin(String var1, boolean var2) {
      return this.accounts.pin(var1, var2);
   }
}
