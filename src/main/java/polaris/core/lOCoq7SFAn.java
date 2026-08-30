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
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

@VaQXV
public final class lOCoq7SFAn {
   public static final String CONFIG_EXTENSION = ".polaris";
   public static final long AUTO_SAVE_RETRY_DELAY_MS = 5000L;
   public final Path modulesFile;
   public final kOpsaK6ewVhCEG moduleStorage;
   public boolean dirty;
   public static final String USER_CONFIG_FOLDER = "config";
   public long dirtySince;
   public static final String ROOT_FOLDER = "Polaris";
   public static final String SYSTEM_FOLDER = "system";
   public final Path systemDirectory;
   public final Gson gson = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public static final long AUTO_SAVE_DELAY_MS = 1000L;

   public lOCoq7SFAn(uwxDcxudgh var1) {
      this.systemDirectory = systemDirectory();
      this.modulesFile = this.systemDirectory.resolve("modules.polaris");
      this.moduleStorage = new kOpsaK6ewVhCEG(var1);
   }

   @F2Bz9ynN4nZas
   public void um39JXOo3j(x5k0diISQJim5igAr var1) {
      if (this.dirty && System.currentTimeMillis() - this.dirtySince >= 1000L) {
         try {
            this.saveAll();
         } catch (Exception var3) {
            this.dirtySince = System.currentTimeMillis() + 5000L - 1000L;
            System.err.println("[Polaris] Auto-save failed, retrying in 5s: " + var3.getMessage());
            var3.printStackTrace();
         }
      }
   }

   public boolean deletePreset(String var1) {
      String var2 = this.ZZOLYS41jGy(var1);
      if (var2 == null) {
         return false;
      }

      Path var3 = userConfigDirectory().resolve(var2 + ".polaris");

      try {
         return Files.deleteIfExists(var3);
      } catch (IOException var5) {
         return false;
      }
   }

   public void m0eOPj() {
      Path var1 = this.HHrmmS();
      if (!Files.exists(var1)) {
         this.kujEtZcRwOH();
      } else {
         try (BufferedReader var2 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
            JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
            this.moduleStorage.load(var3);
         } catch (Exception var7) {
            System.err.println("[Polaris] Failed to load module config (" + var1 + "): " + var7.getMessage());
            var7.printStackTrace();
         }
      }
   }

   public String ZZOLYS41jGy(String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.trim();
      if (var2.isEmpty()) {
         return null;
      }

      var2 = var2.replaceAll("[\\\\/:*?\"<>|]", "_");
      return var2.isEmpty() ? null : var2;
   }

   public void saveAll() {
      this.kujEtZcRwOH();
      this.dirty = false;
   }

   public boolean loadPreset(String var1) {
      String var2 = this.ZZOLYS41jGy(var1);
      if (var2 == null) {
         return false;
      }

      Path var3 = userConfigDirectory().resolve(var2 + ".polaris");
      if (!Files.exists(var3)) {
         return false;
      }

      try {
         Files.createDirectories(this.systemDirectory);
         Files.copy(var3, this.modulesFile, StandardCopyOption.REPLACE_EXISTING);
         this.loadAll();
         return true;
      } catch (IOException var5) {
         return false;
      }
   }

   public void init() {
      try {
         Files.createDirectories(userConfigDirectory());
         Files.createDirectories(this.systemDirectory);
      } catch (IOException var2) {
         throw new SNImF04YFC("Failed to create config directories under: " + rootDirectory(), var2);
      }
   }

   public Path HHrmmS() {
      if (Files.exists(this.modulesFile)) {
         return this.modulesFile;
      }

      Path var1 = legacyDirectory().resolve("modules.json");
      return Files.exists(var1) ? var1 : this.modulesFile;
   }

   public void kujEtZcRwOH() {
      try {
         Files.createDirectories(this.systemDirectory);
         Path var1 = this.modulesFile.resolveSibling(this.modulesFile.getFileName() + ".tmp");

         try (BufferedWriter var2 = Files.newBufferedWriter(var1, StandardCharsets.UTF_8)) {
            this.gson.toJson(this.moduleStorage.save(), var2);
         }

         try {
            Files.move(var1, this.modulesFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var6) {
            Files.move(var1, this.modulesFile, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (IOException var8) {
         throw new SNImF04YFC("Failed to save module config: " + this.modulesFile, var8);
      }
   }

   public void loadAll() {
      this.m0eOPj();

      try {
         HudModule var1 = HudModule.getInstance();
         if (var1 != null) {
            mxTJbLZB2KW.get().loadFromHud(var1);
         }
      } catch (Throwable var2) {
         System.err.println("[Polaris] Failed to rebuild theme from HUD settings: " + var2);
         var2.printStackTrace();
      }

      this.dirty = false;
   }

   public static Path systemDirectory() {
      return rootDirectory().resolve("system");
   }

   public static Path legacyDirectory() {
      return FabricLoader.getInstance().getConfigDir().resolve("cataclysm");
   }

   public static Path rootDirectory() {
      return FabricLoader.getInstance().getGameDir().resolve("Polaris");
   }

   public List<String> listUserConfigs() {
      try {
         Files.createDirectories(userConfigDirectory());
         ArrayList var1 = new ArrayList();

         try (Stream var2 = Files.list(userConfigDirectory())) {
            ((java.util.stream.Stream<java.nio.file.Path>)var2).filter(var0 -> java.nio.file.Files.isRegularFile(var0))
               .map(var0x -> ((java.nio.file.Path)var0x).getFileName())
               .map(Path::toString)
               .filter(var0 -> var0.endsWith(".polaris"))
               .map(var0 -> var0.substring(0, var0.length() - ".polaris".length()))
               .sorted(String.CASE_INSENSITIVE_ORDER)
               .forEach(var1::add);
         }

         return var1;
      } catch (IOException var7) {
         return List.of();
      }
   }

   public boolean savePreset(String var1) {
      String var2 = this.ZZOLYS41jGy(var1);
      if (var2 == null) {
         return false;
      }

      this.saveAll();
      Path var3 = userConfigDirectory().resolve(var2 + ".polaris");

      try {
         Files.createDirectories(userConfigDirectory());
         Files.copy(this.modulesFile, var3, StandardCopyOption.REPLACE_EXISTING);
         return true;
      } catch (IOException var5) {
         return false;
      }
   }

   public static Path userConfigDirectory() {
      return rootDirectory().resolve("config");
   }

   public void markDirty() {
      if (!this.dirty) {
         this.dirtySince = System.currentTimeMillis();
      }

      this.dirty = true;
   }
}
