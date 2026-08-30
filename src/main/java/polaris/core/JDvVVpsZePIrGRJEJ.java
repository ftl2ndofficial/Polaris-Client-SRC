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


import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Ml5nP
@esYAbDw
@nGBvL
public final class JDvVVpsZePIrGRJEJ {
   public static final Comparator<fUENcloUyBCZ> PINNED_FIRST = Comparator.comparing(fUENcloUyBCZ::isPinned).reversed();
   public final wJxRFIyijPMATMkDZU<ARETd8uFfq> storage;
   public final List<fUENcloUyBCZ> accounts = new ArrayList<>();
   public UUID selectedUuid;
   public static final String FILE_NAME = "accounts.json";

   public JDvVVpsZePIrGRJEJ(Path var1) {
      this.storage = new wJxRFIyijPMATMkDZU<>(var1, ARETd8uFfq.class, () -> new ARETd8uFfq());
      this.load();
   }

   public JDvVVpsZePIrGRJEJ() {
      this(fPSKPY0Fcj5cG1rN.directory().resolve("accounts.json"));
   }

   public synchronized boolean pin(UUID var1, boolean var2) {
      fUENcloUyBCZ var3 = this.zyxTGTmp(var1);
      if (var3 != null && var3.isPinned() != var2) {
         this.S18gXqD(var3, new fUENcloUyBCZ(var3.getName(), var3.getUuid(), var2, var3.getCreatedAt(), var3.getLastUsed()));
         return this.save();
      } else {
         return false;
      }
   }

   public synchronized boolean pin(String var1, boolean var2) {
      fUENcloUyBCZ var3 = this.KfoQFE(var1);
      return var3 != null && this.pin(var3.getUuid(), var2);
   }

   public fUENcloUyBCZ KfoQFE(String var1) {
      String var2 = Z4qAB2(var1);

      for (fUENcloUyBCZ var4 : this.accounts) {
         if (var4.getName().equalsIgnoreCase(var2)) {
            return var4;
         }
      }

      return null;
   }

   public synchronized boolean select(String var1) {
      fUENcloUyBCZ var2 = this.KfoQFE(var1);
      return var2 != null && this.select(var2.getUuid());
   }

   public Path getFile() {
      return this.storage.file();
   }

   public synchronized boolean delete(UUID var1) {
      fUENcloUyBCZ var2 = this.zyxTGTmp(var1);
      if (var2 == null) {
         return false;
      }

      this.accounts.remove(var2);
      if (var1.equals(this.selectedUuid)) {
         this.selectedUuid = null;
      }

      return this.save();
   }

   public static String AgyCGyAUKK(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public synchronized boolean select(UUID var1) {
      fUENcloUyBCZ var2 = this.zyxTGTmp(var1);
      if (var2 == null) {
         return false;
      }

      this.selectedUuid = var2.getUuid();
      this.S18gXqD(var2, new fUENcloUyBCZ(var2.getName(), var2.getUuid(), var2.isPinned(), var2.getCreatedAt(), System.currentTimeMillis()));
      return this.save();
   }

   public synchronized boolean add(String var1) {
      String var2 = Z4qAB2(var1);
      if (gCuSMp2(var2) && this.KfoQFE(var2) == null) {
         long var3 = System.currentTimeMillis();
         UUID var5 = znCkjw(var2);
         this.accounts.add(new fUENcloUyBCZ(var2, var5, false, var3, 0L));
         return this.save();
      } else {
         return false;
      }
   }

   public static boolean gCuSMp2(String var0) {
      return var0 != null && var0.matches("^[a-zA-Z0-9_]{3,16}$");
   }

   public synchronized void load() {
      ARETd8uFfq var1 = this.storage.load();
      LinkedHashMap var2 = new LinkedHashMap();
      if (var1.accounts != null) {
         for (fUENcloUyBCZ var4 : var1.accounts) {
            fUENcloUyBCZ var5 = je0l2aID(var4);
            if (var5 != null) {
               var2.putIfAbsent(AgyCGyAUKK(var5.getName()), var5);
            }
         }
      }

      this.accounts.clear();
      this.accounts.addAll(var2.values());
      this.selectedUuid = this.zyxTGTmp(var1.selectedUuid) == null ? null : var1.selectedUuid;
   }

   public static String Z4qAB2(String var0) {
      return var0 == null ? "" : var0.replaceAll("\\p{Cf}", "").trim();
   }

   public fUENcloUyBCZ zyxTGTmp(UUID var1) {
      if (var1 == null) {
         return null;
      }

      for (fUENcloUyBCZ var3 : this.accounts) {
         if (var1.equals(var3.getUuid())) {
            return var3;
         }
      }

      return null;
   }

   public synchronized boolean save() {
      return this.storage.save(new ARETd8uFfq(this.accounts, this.selectedUuid));
   }

   public static UUID znCkjw(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   public synchronized List<fUENcloUyBCZ> list(uamBAzcFojAu var1) {
      uamBAzcFojAu var2 = var1 == null ? uamBAzcFojAu.LAST_USED : var1;

      Comparator var3 = switch (var2) {
         case NAME -> Comparator.comparing(var0x -> ((fUENcloUyBCZ)var0x).getName(), String.CASE_INSENSITIVE_ORDER);
         case CREATED_AT -> Comparator.comparingLong(fUENcloUyBCZ::getCreatedAt).reversed();
         case LAST_USED -> Comparator.comparingLong(fUENcloUyBCZ::getLastUsed)
            .reversed()
            .thenComparing(Comparator.comparingLong(fUENcloUyBCZ::getCreatedAt).reversed());
      };
      return this.accounts.stream().sorted(PINNED_FIRST.thenComparing(var3).thenComparing(var0x -> ((fUENcloUyBCZ)var0x).getName(), String.CASE_INSENSITIVE_ORDER)).toList();
   }

   public synchronized List<fUENcloUyBCZ> list() {
      return this.list(uamBAzcFojAu.LAST_USED);
   }

   public static fUENcloUyBCZ je0l2aID(fUENcloUyBCZ var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = Z4qAB2(var0.getName());
      if (!gCuSMp2(var1)) {
         return null;
      }

      UUID var2 = var0.getUuid() == null ? znCkjw(var1) : var0.getUuid();
      return new fUENcloUyBCZ(var1, var2, var0.isPinned(), Math.max(0L, var0.getCreatedAt()), Math.max(0L, var0.getLastUsed()));
   }

   public void S18gXqD(fUENcloUyBCZ var1, fUENcloUyBCZ var2) {
      this.accounts.set(this.accounts.indexOf(var1), var2);
   }

   public synchronized boolean delete(String var1) {
      fUENcloUyBCZ var2 = this.KfoQFE(var1);
      return var2 != null && this.delete(var2.getUuid());
   }

   public synchronized fUENcloUyBCZ getSelected() {
      return this.zyxTGTmp(this.selectedUuid);
   }
}
