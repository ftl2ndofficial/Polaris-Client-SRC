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


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;

@Ml5nP
@dtp3NYrM8Z
public final class cOqUO6qSTLDP {
   public final List<YiyZmUjJyr> items = new ArrayList<>();
   public boolean flag;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public static final cOqUO6qSTLDP INSTANCE = new cOqUO6qSTLDP();

   public cOqUO6qSTLDP() {
   }

   public synchronized boolean check2(String var1) {
      this.XGOIyfUDJYjB();
      boolean var2 = this.items.removeIf(var1x -> var1x.id().equals(var1));
      if (var2) {
         this.UPlZ7fuy73();
      }

      return var2;
   }

   public synchronized YiyZmUjJyr resolve3(String var1, String var2, Nxht0batnPKC var3) {
      this.XGOIyfUDJYjB();
      String var4 = jOLsMNjB2(var2);
      if (var1 != null && !var4.isEmpty() && var3 != null) {
         for (int var5 = 0; var5 < this.items.size(); var5++) {
            YiyZmUjJyr var6 = this.items.get(var5);
            if (var6.id().equals(var1)) {
               YiyZmUjJyr var7 = new YiyZmUjJyr(var6.id(), var4, var3.resolve4(), var6.createdAt(), System.currentTimeMillis());
               this.items.set(var5, var7);
               this.tNugUEXPvP();
               this.UPlZ7fuy73();
               return var7;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public synchronized YiyZmUjJyr resolve4(String var1) {
      this.XGOIyfUDJYjB();
      if (var1 == null) {
         return null;
      }

      for (YiyZmUjJyr var3 : this.items) {
         if (var3.id().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public synchronized List<YiyZmUjJyr> resolve() {
      this.XGOIyfUDJYjB();
      return List.copyOf(this.items);
   }

   public void tNugUEXPvP() {
      this.items.sort(Comparator.comparingLong(YiyZmUjJyr::updatedAt).reversed());
   }

   public static YiyZmUjJyr lMBKDUJ9XHmd(YiyZmUjJyr var0) {
      if (var0 != null && var0.key() != null && !var0.key().isBlank()) {
         String var1 = jOLsMNjB2(var0.name());
         if (var1.isEmpty()) {
            return null;
         }

         String var2 = var0.id() != null && !var0.id().isBlank() ? var0.id() : UUID.randomUUID().toString();
         long var3 = Math.max(0L, var0.createdAt());
         long var5 = Math.max(var3, var0.updatedAt());
         return new YiyZmUjJyr(var2, var1, var0.key().trim(), var3, var5);
      } else {
         return null;
      }
   }

   public synchronized YiyZmUjJyr resolve2(String var1, Nxht0batnPKC var2) {
      this.XGOIyfUDJYjB();
      String var3 = jOLsMNjB2(var1);
      if (!var3.isEmpty() && var2 != null) {
         long var4 = System.currentTimeMillis();
         YiyZmUjJyr var6 = new YiyZmUjJyr(UUID.randomUUID().toString(), var3, var2.resolve4(), var4, var4);
         this.items.add(0, var6);
         this.UPlZ7fuy73();
         return var6;
      } else {
         return null;
      }
   }

   public void XGOIyfUDJYjB() {
      if (!this.flag) {
         File var1 = SyQxrlwtsaEi();
         if (var1 != null) {
            this.flag = true;
            if (var1.isFile()) {
               try {
                  String var2 = Files.readString(var1.toPath(), StandardCharsets.UTF_8);
                  fIaWCiJosRfEkOy var3 = (fIaWCiJosRfEkOy)GSON.fromJson(var2, fIaWCiJosRfEkOy.class);
                  if (var3 == null || var3.presets == null) {
                     return;
                  }

                  for (YiyZmUjJyr var5 : var3.presets) {
                     YiyZmUjJyr var6 = lMBKDUJ9XHmd(var5);
                     if (var6 != null && this.items.stream().noneMatch(var1x -> var1x.id().equals(var6.id()))) {
                        this.items.add(var6);
                     }
                  }

                  this.tNugUEXPvP();
               } catch (Throwable var7) {
               }
            }
         }
      }
   }

   public void UPlZ7fuy73() {
      File var1 = SyQxrlwtsaEi();
      if (var1 != null) {
         try {
            File var2 = var1.getParentFile();
            if (var2 != null) {
               Files.createDirectories(var2.toPath());
            }

            Files.writeString(var1.toPath(), GSON.toJson(new fIaWCiJosRfEkOy(1, this.items)), StandardCharsets.UTF_8);
         } catch (Throwable var3) {
         }
      }
   }

   public static cOqUO6qSTLDP getINSTANCE() {
      return INSTANCE;
   }

   public synchronized boolean check(String var1) {
      YiyZmUjJyr var2 = this.resolve4(var1);
      return var2 != null && Nxht0batnPKC.check3(var2.key());
   }

   public static File SyQxrlwtsaEi() {
      File var0 = null;

      try {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.runDirectory != null) {
            var0 = new File(var1.runDirectory, "polaris/AI");
         }
      } catch (Throwable var2) {
      }

      if (var0 == null) {
         return null;
      }

      if (!var0.exists()) {
         var0.mkdirs();
      }

      return new File(var0, "custom-rotation-presets.json");
   }

   public static String jOLsMNjB2(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.replaceAll("\\p{Cntrl}", "").trim().replaceAll("\\s{2,}", " ");
      return var1.length() > 40 ? var1.substring(0, 40).trim() : var1;
   }
}
