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


@dtp3NYrM8Z
@Ml5nP
public enum RDsu7hLryr {
   BODYWEAR("Тело", "bodywear"),
   CAPES("Плащи", "cape"),
   WINGS("Крылья", "wings"),
   AVATARS("Аватары", "avatar"),
   PETS("Питомцы", "pet"),
   HATS("Шапки", "hat"),
   GRAFFITI("Граффити", "graffiti");

   public final String title;
   public final String apiType;

   RDsu7hLryr(String var3, String var4) {
      this.title = var3;
      this.apiType = var4;
   }

   public String title() {
      return this.title;
   }

   public String apiType() {
      return this.apiType;
   }
}
