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

@esYAbDw
@nGBvL
public class Oj2RdzXtqbxWooPx {
   public String text;
   public Dzg3oSMhlqpSx3MlZy type;
   public Color overrideColor;
   public String overrideIcon;

   public Oj2RdzXtqbxWooPx(String text, Dzg3oSMhlqpSx3MlZy type, Color overrideColor, String overrideIcon) {
      this.text = text;
      this.type = type;
      this.overrideColor = overrideColor;
      this.overrideIcon = overrideIcon;
   }
   public Oj2RdzXtqbxWooPx() {}

   public String text() { return this.text; }
   public Dzg3oSMhlqpSx3MlZy type() { return this.type; }
   public Color overrideColor() { return this.overrideColor; }
   public String overrideIcon() { return this.overrideIcon; }

   public Oj2RdzXtqbxWooPx(String var1, Dzg3oSMhlqpSx3MlZy var2) {
      this(var1, var2, null, null);
   }

   public String icon() {
      return this.overrideIcon != null ? this.overrideIcon : this.type.icon();
   }

   public Color color1() {
      return this.overrideColor != null ? this.overrideColor : this.type.color1();
   }

   public Color color2() {
      return this.overrideColor != null ? KONRIsT2NnpPYhyL.lLS8ahkE(this.overrideColor, Color.BLACK, 0.3F) : this.type.color2();
   }
}
