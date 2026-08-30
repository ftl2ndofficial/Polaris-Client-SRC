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

@VaQXV
@Ml5nP
@SRt3sbY
@esYAbDw
public final class pssgMrl8nyF {
   public static final String FILE_NAME = "clickgui-new-preferences.json";
   public final phtQcxH8KgRtoXxWR<zNJowCZXRW> storage;
   public zNJowCZXRW preferences;

   public pssgMrl8nyF(Path var1) {
      this.storage = new phtQcxH8KgRtoXxWR<>(var1, zNJowCZXRW.class, zNJowCZXRW::new);
      this.preferences = new zNJowCZXRW();
   }

   public pssgMrl8nyF() {
      this(lOCoq7SFAn.rootDirectory().resolve("clickgui-new-preferences.json"));
   }

   public synchronized boolean save() {
      return this.storage.save(this.preferences);
   }

   public Path getFile() {
      return this.storage.file();
   }

   public zNJowCZXRW dzDHHmuQnL(zNJowCZXRW var1) {
      return var1 == null ? new zNJowCZXRW() : new zNJowCZXRW(var1.getPage(), var1.getCategory(), var1.getSearch(), var1.getScale());
   }

   public synchronized boolean save(zNJowCZXRW var1) {
      this.preferences = this.dzDHHmuQnL(var1);
      return this.save();
   }

   public synchronized zNJowCZXRW load() {
      zNJowCZXRW var1 = this.storage.load();
      this.preferences = this.dzDHHmuQnL(var1);
      return this.preferences;
   }

   public synchronized zNJowCZXRW get() {
      return this.preferences;
   }
}
