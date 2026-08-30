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
import net.minecraft.util.Identifier;

@SRt3sbY
@esYAbDw
@Ml5nP
@dtp3NYrM8Z
public final class kSdL9t6H4kV {
   public final String id;
   public final RQd0pbVCaLUju2dDNV kind;
   public final int cosmeticId;
   public boolean previewLoaded;
   public final Path folder;
   public Identifier preview;
   public final String displayName;

   public kSdL9t6H4kV(Path var1, String var2, String var3, RQd0pbVCaLUju2dDNV var4) {
      this(var1, var2, var3, var4, -1, null);
   }

   public kSdL9t6H4kV(Path var1, String var2, String var3, RQd0pbVCaLUju2dDNV var4, int var5, Identifier var6) {
      this.folder = var1;
      this.id = var2;
      this.displayName = var3;
      this.kind = var4;
      this.cosmeticId = var5;
      if (var6 != null) {
         this.preview = var6;
         this.previewLoaded = true;
      }
   }

   public Identifier preview() {
      return this.preview;
   }

   public void setPreview(Identifier var1) {
      this.preview = var1;
      this.previewLoaded = true;
   }

   public String id() {
      return this.id;
   }

   public Path folder() {
      return this.folder;
   }

   public String displayName() {
      return this.displayName;
   }

   public RQd0pbVCaLUju2dDNV kind() {
      return this.kind;
   }

   public boolean previewLoaded() {
      return this.previewLoaded;
   }

   public int cosmeticId() {
      return this.cosmeticId;
   }
}
