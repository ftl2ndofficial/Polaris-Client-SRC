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

@nGBvL
@Ml5nP
@dtp3NYrM8Z
@SRt3sbY
public final class xyFubpIQYuzxWsD {
   public final List<IHEZsqBHCVKWeDb> friends = new ArrayList<>();
   public static final String FILE_NAME = "friends.json";
   public final wJxRFIyijPMATMkDZU<iMxp3hmQbS3> storage;
   public static final Comparator<IHEZsqBHCVKWeDb> LIST_ORDER = Comparator.comparing(IHEZsqBHCVKWeDb::isPinned)
      .reversed()
      .thenComparing(Comparator.comparingLong(IHEZsqBHCVKWeDb::getLastSeen).reversed())
      .thenComparing(IHEZsqBHCVKWeDb::getName, String.CASE_INSENSITIVE_ORDER);

   public xyFubpIQYuzxWsD() {
      this(fPSKPY0Fcj5cG1rN.directory().resolve("friends.json"));
   }

   public xyFubpIQYuzxWsD(Path var1) {
      this.storage = new wJxRFIyijPMATMkDZU<>(var1, iMxp3hmQbS3.class, iMxp3hmQbS3::new);
      this.load();
   }

   public Path getFile() {
      return this.storage.file();
   }

   public void F2ovDSmWnGbw(IHEZsqBHCVKWeDb var1, IHEZsqBHCVKWeDb var2) {
      this.friends.set(this.friends.indexOf(var1), var2);
   }

   public synchronized boolean markSeen(String var1) {
      IHEZsqBHCVKWeDb var2 = this.f59AvdzfiF(var1);
      if (var2 == null) {
         return false;
      }

      this.F2ovDSmWnGbw(var2, new IHEZsqBHCVKWeDb(var2.getName(), var2.isPinned(), var2.getCreatedAt(), System.currentTimeMillis()));
      return this.save();
   }

   public synchronized void load() {
      iMxp3hmQbS3 var1 = this.storage.load();
      LinkedHashMap var2 = new LinkedHashMap();
      if (var1.friends != null) {
         for (IHEZsqBHCVKWeDb var4 : var1.friends) {
            IHEZsqBHCVKWeDb var5 = W2gPZZVD(var4);
            if (var5 != null) {
               var2.putIfAbsent(yQYRv1(var5.getName()), var5);
            }
         }
      }

      this.friends.clear();
      this.friends.addAll(var2.values());
   }

   public static IHEZsqBHCVKWeDb W2gPZZVD(IHEZsqBHCVKWeDb var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = U41KGOlW(var0.getName());
      return var1.isEmpty() ? null : new IHEZsqBHCVKWeDb(var1, var0.isPinned(), Math.max(0L, var0.getCreatedAt()), Math.max(0L, var0.getLastSeen()));
   }

   public static String yQYRv1(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public IHEZsqBHCVKWeDb f59AvdzfiF(String var1) {
      String var2 = U41KGOlW(var1);

      for (IHEZsqBHCVKWeDb var4 : this.friends) {
         if (var4.getName().equalsIgnoreCase(var2)) {
            return var4;
         }
      }

      return null;
   }

   public synchronized boolean save() {
      return this.storage.save(new iMxp3hmQbS3(this.friends));
   }

   public synchronized List<IHEZsqBHCVKWeDb> list() {
      return this.friends.stream().sorted(LIST_ORDER).toList();
   }

   public synchronized boolean delete(String var1) {
      IHEZsqBHCVKWeDb var2 = this.f59AvdzfiF(var1);
      if (var2 == null) {
         return false;
      }

      this.friends.remove(var2);
      return this.save();
   }

   public static String U41KGOlW(String var0) {
      return var0 == null ? "" : var0.replaceAll("\\p{Cf}", "").trim();
   }

   public synchronized boolean pin(String var1, boolean var2) {
      IHEZsqBHCVKWeDb var3 = this.f59AvdzfiF(var1);
      if (var3 != null && var3.isPinned() != var2) {
         this.F2ovDSmWnGbw(var3, new IHEZsqBHCVKWeDb(var3.getName(), var2, var3.getCreatedAt(), var3.getLastSeen()));
         return this.save();
      } else {
         return false;
      }
   }

   public synchronized boolean add(String var1) {
      String var2 = U41KGOlW(var1);
      if (!var2.isEmpty() && this.f59AvdzfiF(var2) == null) {
         this.friends.add(new IHEZsqBHCVKWeDb(var2, false, System.currentTimeMillis(), 0L));
         return this.save();
      } else {
         return false;
      }
   }
}
