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


import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;

@dtp3NYrM8Z
@SRt3sbY
public final class O3tujZUJnU extends kmuTHKFfuPhF {
   public O3tujZUJnU() {
      super("config", "Configuration management", "cfg");
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "Saves current config or opens config directories.",
         "Usage:",
         "> config save",
         "> config dir",
         "> config system"
      );
   }

   public void BpPVRwczG(Path var1) throws IOException {
      String var2 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
      ProcessBuilder var3 = var2.contains("win")
         ? new ProcessBuilder("explorer.exe", var1.toAbsolutePath().toString())
         : (
            var2.contains("mac")
               ? new ProcessBuilder("open", var1.toAbsolutePath().toString())
               : new ProcessBuilder("xdg-open", var1.toAbsolutePath().toString())
         );
      var3.start();
   }

   @Override
   public void execute(String var1, String[] var2) {
      String var3 = var2.length > 0 ? var2[0].toLowerCase(Locale.ROOT) : "save";
      switch (var3) {
         case "save":
            if (SEM94wVxyfftRmvERT.getInstance() != null && SEM94wVxyfftRmvERT.getInstance().getConfigManager() != null) {
               SEM94wVxyfftRmvERT.getInstance().getConfigManager().saveAll();
            }

            this.logDirect("Config saved.", Formatting.GREEN);
            break;
         case "dir":
            try {
               this.BpPVRwczG(lOCoq7SFAn.userConfigDirectory());
               this.logDirect("Config folder opened.", Formatting.GREEN);
            } catch (IOException var8) {
               this.logDirect("Failed to open config folder: " + var8.getMessage(), Formatting.RED);
            }
            break;
         case "system":
            try {
               this.BpPVRwczG(bCg3TgNobM5lczCU.root());
               this.logDirect("System folder opened.", Formatting.GREEN);
            } catch (IOException var7) {
               this.logDirect("Failed to open system folder: " + var7.getMessage(), Formatting.RED);
            }
            break;
         default:
            this.logDirect("Usage: config save | config dir | config system");
      }
   }

   @Override
   public Stream<String> tabComplete(String var1, String[] var2) {
      return var2.length == 1 ? Stream.of("save", "dir", "system").filter(var1x -> var1x.startsWith(var2[0].toLowerCase())) : Stream.empty();
   }
}
