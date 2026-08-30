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


import java.awt.Color;
import java.util.List;
import java.util.Set;

@nGBvL
@SRt3sbY
public interface mTLiVBFDiqoL<T> {
   T value();

   default double min() {
      return 0.0;
   }

   default Color color() {
      return Color.WHITE;
   }

   default void selected(String var1, boolean var2) {
   }

   default double max() {
      return 1.0;
   }

   default void color(Color var1) {
   }

   default void press() {
   }

   void value(T var1);

   default void bind(BGQxgKlDWAZ9mTia var1) {
   }

   default double step() {
      return 0.1;
   }

   C0Tmyn8tLH38TSMjmz type();

   String description();

   String name();

   default Set<String> selections() {
      return Set.of();
   }

   default List<String> options() {
      return List.of();
   }

   default BGQxgKlDWAZ9mTia bind() {
      return BGQxgKlDWAZ9mTia.NONE;
   }

   boolean visible();
}
