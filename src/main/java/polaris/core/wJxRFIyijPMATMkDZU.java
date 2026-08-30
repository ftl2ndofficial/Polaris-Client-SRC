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
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.function.Supplier;

@Ml5nP
@dtp3NYrM8Z
@nGBvL
public final class wJxRFIyijPMATMkDZU<T> {
   public final Supplier<T> defaults;
   public final Path file;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public final Class<T> type;

   public wJxRFIyijPMATMkDZU(Path var1, Class<T> var2, Supplier<T> var3) {
      this.file = Objects.requireNonNull(var1, "file");
      this.type = Objects.requireNonNull(var2, "type");
      this.defaults = Objects.requireNonNull(var3, "defaults");
   }

   public T load() {
      if (!Files.isRegularFile(this.file)) {
         return this.defaults.get();
      }

      try (BufferedReader var1 = Files.newBufferedReader(this.file, StandardCharsets.UTF_8)) {
         JsonElement var2 = JsonParser.parseReader(var1);
         if (var2 != null && var2.isJsonObject()) {
            Object var8 = GSON.fromJson(var2, this.type);
            return (T)(var8 == null ? this.defaults.get() : var8);
         } else {
            return this.defaults.get();
         }
      } catch (Exception var7) {
         System.err.println("[Polaris] Failed to load " + this.file + ": " + var7.getMessage());
         return this.defaults.get();
      }
   }

   public boolean save(T var1) {
      Path var2 = this.file.getParent();
      Path var3 = this.file.resolveSibling(this.file.getFileName() + ".tmp");

      try {
         if (var2 != null) {
            Files.createDirectories(var2);
         }

         try (BufferedWriter var4 = Files.newBufferedWriter(var3, StandardCharsets.UTF_8)) {
            GSON.toJson(var1, var4);
         }

         try {
            Files.move(var3, this.file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var9) {
            Files.move(var3, this.file, StandardCopyOption.REPLACE_EXISTING);
         }

         return true;
      } catch (Exception var11) {
         try {
            Files.deleteIfExists(var3);
         } catch (Exception var7) {
         }

         System.err.println("[Polaris] Failed to save " + this.file + ": " + var11.getMessage());
         return false;
      }
   }

   public Path file() {
      return this.file;
   }
}
