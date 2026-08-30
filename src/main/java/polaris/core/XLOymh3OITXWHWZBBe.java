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
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

@Ml5nP
public final class XLOymh3OITXWHWZBBe {
   public static final List<nYtjeQsTLIHfwKdKK> FRIENDS = new ArrayList<>();

   public XLOymh3OITXWHWZBBe() {
   }

   public static void removeFriend(PlayerEntity var0) {
      if (var0 != null) {
         removeFriend(var0.getName().getString());
      }
   }

   public static List<String> getFriendNames() {
      return FRIENDS.stream().map(nYtjeQsTLIHfwKdKK::getName).collect(Collectors.toList());
   }

   public static void save() {
      bCg3TgNobM5lczCU.saveStringList("friends.cataclysm", "friends", getFriendNames());
   }

   public static void load() {
      setFriends(bCg3TgNobM5lczCU.loadStringList("friends.cataclysm", "friends"));
   }

   public static String normalizeName(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.replaceAll("\\p{Cf}", "").trim();
      return var1.replaceAll("\\s+", "");
   }

   public static void addFriendAndSave(String var0) {
      addFriend(var0);
      save();
   }

   public static void addFriend(PlayerEntity var0) {
      if (var0 != null) {
         addFriend(var0.getName().getString());
      }
   }

   public static void setFriends(List<String> var0) {
      FRIENDS.clear();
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
         FRIENDS.add(new nYtjeQsTLIHfwKdKK(var6));
      }
   }

   public static void removeFriendAndSave(String var0) {
      removeFriend(var0);
      save();
   }

   public static Set<String> friends() {
      return new LinkedHashSet<>(getFriendNames());
   }

   public static void addFriend(String var0) {
      String var1 = normalizeName(var0);
      if (!var1.isEmpty() && !isFriend(var1)) {
         FRIENDS.add(new nYtjeQsTLIHfwKdKK(var1));
      }
   }

   public static List<nYtjeQsTLIHfwKdKK> getFriends() {
      return FRIENDS;
   }

   public static void clear() {
      FRIENDS.clear();
   }

   public static int size() {
      return FRIENDS.size();
   }

   public static boolean isFriend(Entity var0) {
      return var0 instanceof PlayerEntity var1 && isFriend(var1.getName().getString());
   }

   public static boolean isFriend(String var0) {
      String var1 = normalizeName(var0);
      return !var1.isEmpty() && FRIENDS.stream().anyMatch(var1x -> var1x.getName().equalsIgnoreCase(var1));
   }

   public static void clearAndSave() {
      clear();
      save();
   }

   public static void removeFriend(String var0) {
      String var1 = normalizeName(var0);
      FRIENDS.removeIf(var1x -> var1x.getName().equalsIgnoreCase(var1));
   }
}
