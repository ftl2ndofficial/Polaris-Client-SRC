package polaris.event;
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


import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil.Type;

@esYAbDw
@Ml5nP
public class KeyEvent implements Event {
   public Screen screen;
   public Type type;
   public int key;
   public int action;

   public KeyEvent(Screen screen, Type type, int key, int action) {
      this.screen = screen;
      this.type = type;
      this.key = key;
      this.action = action;
   }
   public KeyEvent() {}

   public Screen screen() { return this.screen; }
   public Type type() { return this.type; }
   public int key() { return this.key; }
   public int action() { return this.action; }

}
