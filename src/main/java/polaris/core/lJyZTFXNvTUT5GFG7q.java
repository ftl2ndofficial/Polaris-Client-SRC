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

@nGBvL
public final class lJyZTFXNvTUT5GFG7q {
   public static final String FILE_NAME = "preferences.json";
   public g0g3x4IPNwdRi preferences = new g0g3x4IPNwdRi();
   public final wJxRFIyijPMATMkDZU<vFRCvhTyuWR0GjPqX> storage;

   public lJyZTFXNvTUT5GFG7q(Path var1) {
      this.storage = new wJxRFIyijPMATMkDZU<>(var1, vFRCvhTyuWR0GjPqX.class, vFRCvhTyuWR0GjPqX::new);
      this.load();
   }

   public lJyZTFXNvTUT5GFG7q() {
      this(fPSKPY0Fcj5cG1rN.directory().resolve("preferences.json"));
   }

   public synchronized boolean update(float var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return this.save(new g0g3x4IPNwdRi(var1, var2, var3, var4, var5, var6));
   }

   public static g0g3x4IPNwdRi PxIkKODk(g0g3x4IPNwdRi var0) {
      return var0 == null
         ? new g0g3x4IPNwdRi()
         : new g0g3x4IPNwdRi(var0.getUiScale(), var0.isBlur(), var0.isBackground(), var0.isDim(), var0.isRounded(), var0.isSound());
   }

   public Path getFile() {
      return this.storage.file();
   }

   public synchronized g0g3x4IPNwdRi get() {
      return this.preferences;
   }

   public synchronized g0g3x4IPNwdRi load() {
      this.preferences = PxIkKODk(this.storage.load().srJrjqQH());
      return this.preferences;
   }

   public synchronized boolean save(g0g3x4IPNwdRi var1) {
      g0g3x4IPNwdRi var2 = this.preferences;
      this.preferences = PxIkKODk(var1);
      if (this.storage.save(new vFRCvhTyuWR0GjPqX(this.preferences))) {
         return true;
      }

      this.preferences = var2;
      return false;
   }
}
