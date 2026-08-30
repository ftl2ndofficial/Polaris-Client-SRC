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


import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

@nGBvL
public final class ILXNaB5Ob5vTFLV {
   public static boolean scanned;
   public static final String FOLDER = "cosmetics";
   public static final String HEAD_PREFIX = "head-";
   public static final String WEAPON_PREFIX = "weapon-";
   public static final List<kSdL9t6H4kV> entries = new ArrayList<>();
   public static final String AVATAR_FILE = "avatar.json";
   public static final String PREVIEW_FILE = "avatar.png";

   public ILXNaB5Ob5vTFLV() {
   }

   public static kSdL9t6H4kV byId(String var0) {
      if (var0 != null && !var0.isBlank()) {
         for (kSdL9t6H4kV var2 : all()) {
            if (var2.id().equals(var0)) {
               return var2;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static Identifier preview(kSdL9t6H4kV var0) {
      if (var0 == null) {
         return null;
      }

      if (var0.previewLoaded()) {
         return var0.preview();
      }

      if (var0.folder() == null) {
         return var0.preview();
      }

      var0.setPreview(null);
      Path var1 = var0.folder().resolve("avatar.png");
      if (!Files.isRegularFile(var1)) {
         return null;
      }

      try (InputStream var2 = Files.newInputStream(var1)) {
         NativeImage var3 = NativeImage.read(var2);
         Identifier var4 = Identifier.of("cataclysm", "cosmetics/" + QPh7MVTO(var0.id()));
         MinecraftClient.getInstance().getTextureManager().registerTexture(var4, new NativeImageBackedTexture(var0::id, var3));
         GuiRenderUtil.invalidateImageTexture(var4);
         var0.setPreview(var4);
         return var4;
      } catch (Throwable var8) {
         return null;
      }
   }

   public static void rescan() {
      scanned = true;
      entries.clear();
      Path var0 = directory();
      if (Files.isDirectory(var0)) {
         try (Stream var1 = Files.list(var0)) {
            ((java.util.stream.Stream<java.nio.file.Path>)var1).filter(var0x -> java.nio.file.Files.isDirectory(var0x))
               .filter(var0x -> java.nio.file.Files.isRegularFile(((java.nio.file.Path)var0x).resolve("avatar.json")))
               .forEach(var0x -> entries.add(jIv69WQZ43(var0x)));
         } catch (Throwable var7) {
         }
      } else {
         try {
            Files.createDirectories(var0);
         } catch (Throwable var5) {
         }
      }

      a6PEQWgORg var8 = a6PEQWgORg.getInstance();
      if (!var8.isLoaded()) {
         var8.loadAll();
      }

      entries.sort(
         Comparator.<kSdL9t6H4kV, Integer>comparing(var0x -> var0x.kind().ordinal()).thenComparing(var0x -> var0x.displayName().toLowerCase(Locale.ROOT))
      );
   }

   public static List<kSdL9t6H4kV> of(RQd0pbVCaLUju2dDNV var0) {
      ArrayList var1 = new ArrayList();

      for (kSdL9t6H4kV var3 : all()) {
         if (var3.kind() == var0) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static kSdL9t6H4kV jIv69WQZ43(Path var0) {
      String var1 = var0.getFileName().toString();
      String var2 = var1.toLowerCase(Locale.ROOT);
      RQd0pbVCaLUju2dDNV var3;
      String var4;
      if (var2.startsWith("head-")) {
         var3 = RQd0pbVCaLUju2dDNV.HEAD;
         var4 = var1.substring("head-".length());
      } else if (var2.startsWith("weapon-")) {
         var3 = RQd0pbVCaLUju2dDNV.WEAPON;
         var4 = var1.substring("weapon-".length());
      } else {
         var3 = RQd0pbVCaLUju2dDNV.MODEL;
         var4 = var1;
      }

      int var5 = var4.indexOf(" - ");
      if (var5 > 0) {
         var4 = var4.substring(0, var5);
      }

      return new kSdL9t6H4kV(var0, var1, var4.replace('_', ' ').trim(), var3);
   }

   public static List<kSdL9t6H4kV> all() {
      if (!scanned) {
         rescan();
      }

      return entries;
   }

   public static String QPh7MVTO(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (char var5 : var0.toLowerCase(Locale.ROOT).toCharArray()) {
         var1.append((var5 < 'a' || var5 > 'z') && (var5 < '0' || var5 > '9') && var5 != '_' && var5 != '.' && var5 != '-' ? '_' : var5);
      }

      return var1.toString();
   }

   public static Path directory() {
      return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve("cosmetics");
   }
}
