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

@dtp3NYrM8Z
@Ml5nP
@SRt3sbY
public class ljoH388M0JbQVpu {
   public List<T6vV4BYfCRya> pages;
   public float width;
   public float height;

   public ljoH388M0JbQVpu(List<T6vV4BYfCRya> pages, float width, float height) {
      this.pages = pages;
      this.width = width;
      this.height = height;
   }
   public ljoH388M0JbQVpu() {}

   public List<T6vV4BYfCRya> pages() { return this.pages; }
   public float width() { return this.width; }
   public float height() { return this.height; }

   public static final ljoH388M0JbQVpu EMPTY = new ljoH388M0JbQVpu(List.of(), 0.0F, 0.0F);

   

   public boolean empty() {
      return this.pages.isEmpty();
   }
}
