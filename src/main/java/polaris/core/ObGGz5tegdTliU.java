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


import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

@Ml5nP
public final class ObGGz5tegdTliU {
   public static final List<q4Qf8dguctd> STAFF = new ArrayList<>();

   public ObGGz5tegdTliU() {
   }

   public static void load() {
      setStaff(bCg3TgNobM5lczCU.loadStringList("staff.cataclysm", "staff"));
   }

   public static void setStaff(List<String> var0) {
      STAFF.clear();
      LinkedHashSet var1 = new LinkedHashSet();
      if (var0 != null) {
         for (String var3 : var0) {
            String var4 = normalizeName(var3);
            if (!var4.isEmpty()) {
               var1.add(var4);
            }
         }
      }

      for (String var6 : (List<String>)(List<?>)var1) {
         STAFF.add(new q4Qf8dguctd(var6));
      }
   }

   public static void save() {
      bCg3TgNobM5lczCU.saveStringList("staff.cataclysm", "staff", getStaffNames());
   }

   public static void clear() {
      STAFF.clear();
   }

   public static void removeStaffAndSave(String var0) {
      removeStaff(var0);
      save();
   }

   public static void removeStaff(String var0) {
      String var1 = normalizeName(var0);
      STAFF.removeIf(var1x -> var1x.getName().equalsIgnoreCase(var1));
   }

   public static List<String> getStaffNames() {
      return STAFF.stream().map(q4Qf8dguctd::getName).collect(Collectors.toList());
   }

   public static boolean isStaff(String var0) {
      String var1 = normalizeName(var0);
      return !var1.isEmpty() && STAFF.stream().anyMatch(var1x -> var1x.getName().equalsIgnoreCase(var1));
   }

   public static void addStaff(String var0) {
      String var1 = normalizeName(var0);
      if (!var1.isEmpty() && !isStaff(var1)) {
         STAFF.add(new q4Qf8dguctd(var1));
      }
   }

   public static void addStaffAndSave(String var0) {
      addStaff(var0);
      save();
   }

   public static List<q4Qf8dguctd> getStaffList() {
      return STAFF;
   }

   public static void clearAndSave() {
      clear();
      save();
   }

   public static boolean isStaff(Entity var0) {
      return var0 instanceof PlayerEntity var1 && isStaff(var1.getName().getString());
   }

   public static String normalizeName(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.replaceAll("\\p{Cf}", "").trim();
      return var1.replaceAll("\\s+", "");
   }

   public static int size() {
      return STAFF.size();
   }
}
