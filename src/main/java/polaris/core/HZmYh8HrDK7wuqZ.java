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


import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

@esYAbDw
@nGBvL
@SRt3sbY
public final class HZmYh8HrDK7wuqZ {
   public static final String FILE_NAME = "clickgui-new-accounts.json";
   public String selectedName;
   public static final Comparator<yernlwfLkwNChu> PINNED_FIRST = Comparator.comparing(yernlwfLkwNChu::isPinned).reversed();
   public final phtQcxH8KgRtoXxWR<SRwBbtOd8gQLmb8t> storage;
   public final List<yernlwfLkwNChu> accounts = new ArrayList<>();
   public Q0EW3GvvPhtch sort = Q0EW3GvvPhtch.MANUAL;

   public HZmYh8HrDK7wuqZ(Path var1) {
      this.storage = new phtQcxH8KgRtoXxWR<>(var1, SRwBbtOd8gQLmb8t.class, SRwBbtOd8gQLmb8t::new);
   }

   public HZmYh8HrDK7wuqZ() {
      this(lOCoq7SFAn.rootDirectory().resolve("clickgui-new-accounts.json"));
   }

   public synchronized List<yernlwfLkwNChu> getAccounts() {
      return List.copyOf(this.accounts);
   }

   public void XmBYjmBVpL(yernlwfLkwNChu var1, yernlwfLkwNChu var2) {
      this.accounts.set(this.accounts.indexOf(var1), var2);
   }

   public yernlwfLkwNChu XbzqyJfOp(String var1) {
      String var2 = KAQDXsbXhqQ(var1);

      for (yernlwfLkwNChu var4 : this.accounts) {
         if (BH7XbltghVz(var4.getName(), var2)) {
            return var4;
         }
      }

      return null;
   }

   public static String KAQDXsbXhqQ(String var0) {
      return var0 == null ? "" : var0.replaceAll("\\p{Cf}", "").trim().replaceAll("\\s+", "");
   }

   public Path getFile() {
      return this.storage.file();
   }

   public synchronized boolean add(String var1) {
      String var2 = KAQDXsbXhqQ(var1);
      if (!var2.isEmpty() && this.XbzqyJfOp(var2) == null) {
         long var3 = System.currentTimeMillis();
         this.accounts.add(new yernlwfLkwNChu(var2, false, var3, 0L));
         this.JgsRZJHXy();
         return this.save();
      } else {
         return false;
      }
   }

   public String tscMyZvSFsa(String var1) {
      yernlwfLkwNChu var2 = this.XbzqyJfOp(var1);
      return var2 == null ? null : var2.getName();
   }

   public static boolean BH7XbltghVz(String var0, String var1) {
      return var0 != null && var1 != null && var0.equalsIgnoreCase(var1);
   }

   public static String wegSEZ5x4(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public void JgsRZJHXy() {
      Comparator var1 = switch (this.sort) {
         case MANUAL -> null;
         case NAME -> Comparator.comparing(var0x -> ((yernlwfLkwNChu)var0x).getName(), String.CASE_INSENSITIVE_ORDER);
         case NEWEST -> Comparator.comparingLong(yernlwfLkwNChu::getCreatedAt).reversed();
         case LAST_USED -> Comparator.comparingLong(yernlwfLkwNChu::getLastUsedAt).reversed();
      };
      if (var1 != null) {
         this.accounts.sort(PINNED_FIRST.thenComparing(var1).thenComparing(var0x -> ((yernlwfLkwNChu)var0x).getName(), String.CASE_INSENSITIVE_ORDER));
      }
   }

   public synchronized String getSelectedName() {
      return this.selectedName;
   }

   public synchronized boolean save() {
      return this.storage.save(new SRwBbtOd8gQLmb8t(this.accounts, this.selectedName, this.sort));
   }

   public synchronized boolean pin(String var1, boolean var2) {
      yernlwfLkwNChu var3 = this.XbzqyJfOp(var1);
      if (var3 != null && var3.isPinned() != var2) {
         this.XmBYjmBVpL(var3, new yernlwfLkwNChu(var3.getName(), var2, var3.getCreatedAt(), var3.getLastUsedAt()));
         this.JgsRZJHXy();
         return this.save();
      } else {
         return false;
      }
   }

   public synchronized boolean delete(String var1) {
      yernlwfLkwNChu var2 = this.XbzqyJfOp(var1);
      if (var2 == null) {
         return false;
      }

      this.accounts.remove(var2);
      if (BH7XbltghVz(this.selectedName, var2.getName())) {
         this.selectedName = null;
      }

      return this.save();
   }

   public synchronized boolean select(String var1) {
      yernlwfLkwNChu var2 = this.XbzqyJfOp(var1);
      if (var2 == null) {
         return false;
      }

      this.selectedName = var2.getName();
      this.XmBYjmBVpL(var2, new yernlwfLkwNChu(var2.getName(), var2.isPinned(), var2.getCreatedAt(), System.currentTimeMillis()));
      this.JgsRZJHXy();
      return this.save();
   }

   public synchronized Q0EW3GvvPhtch getSort() {
      return this.sort;
   }

   public static yernlwfLkwNChu HzxLth(yernlwfLkwNChu var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = KAQDXsbXhqQ(var0.getName());
      return var1.isEmpty() ? null : new yernlwfLkwNChu(var1, var0.isPinned(), Math.max(0L, var0.getCreatedAt()), Math.max(0L, var0.getLastUsedAt()));
   }

   public synchronized void load() {
      SRwBbtOd8gQLmb8t var1 = this.storage.load();
      this.accounts.clear();
      LinkedHashMap var2 = new LinkedHashMap();
      if (var1.accounts != null) {
         for (yernlwfLkwNChu var4 : var1.accounts) {
            yernlwfLkwNChu var5 = HzxLth(var4);
            if (var5 != null) {
               var2.putIfAbsent(wegSEZ5x4(var5.getName()), var5);
            }
         }
      }

      this.accounts.addAll(var2.values());
      this.sort = var1.sort == null ? Q0EW3GvvPhtch.MANUAL : var1.sort;
      this.selectedName = this.tscMyZvSFsa(var1.selectedName);
      this.JgsRZJHXy();
   }

   public synchronized boolean sort(Q0EW3GvvPhtch var1) {
      if (var1 == null) {
         return false;
      }

      this.sort = var1;
      this.JgsRZJHXy();
      return this.save();
   }
}
