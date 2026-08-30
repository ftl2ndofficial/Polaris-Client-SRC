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


import java.util.List;

@SRt3sbY
@dtp3NYrM8Z
public final class Okq2GoyxnAKjWGD {
   public boolean load(String var1) {
      lOCoq7SFAn var2 = this.JmObqtOFq7u();
      return var2 != null && var2.loadPreset(var1);
   }

   public List<String> list() {
      lOCoq7SFAn var1 = this.JmObqtOFq7u();
      return var1 == null ? List.of() : var1.listUserConfigs();
   }

   public boolean save(String var1) {
      lOCoq7SFAn var2 = this.JmObqtOFq7u();
      return var2 != null && var2.savePreset(var1);
   }

   public lOCoq7SFAn JmObqtOFq7u() {
      SEM94wVxyfftRmvERT var1 = SEM94wVxyfftRmvERT.getInstance();
      return var1 == null ? null : var1.getConfigManager();
   }

   public boolean delete(String var1) {
      lOCoq7SFAn var2 = this.JmObqtOFq7u();
      return var2 != null && var2.deletePreset(var1);
   }
}
