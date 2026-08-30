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

@dtp3NYrM8Z
@esYAbDw
public enum Dzg3oSMhlqpSx3MlZy {
   SUCCESS(new Color(72, 201, 124), new Color(25, 138, 79), "cataclysm:textures/ui/elements/success.png"),
   INFO(new Color(255, 205, 87), new Color(234, 179, 8), "cataclysm:textures/ui/elements/info.png"),
   ERROR(new Color(255, 105, 105), new Color(190, 45, 45), "cataclysm:textures/ui/elements/error.png"),
   DEFAULT(new Color(120, 180, 255), new Color(60, 100, 180), null) {
      @Override
      public Color color1() {
         return HQYMOA2zFW.current().accentColor();
      }

      @Override
      public Color color2() {
         return KONRIsT2NnpPYhyL.lLS8ahkE(HQYMOA2zFW.current().accentColor(), Color.BLACK, 0.45F);
      }
   },
   WARNING(new Color(255, 205, 87), new Color(234, 179, 8), "cataclysm:textures/ui/elements/info.png");

   public final Color color2;
   public final String icon;
   public final Color color1;

   Dzg3oSMhlqpSx3MlZy(Color var3, Color var4, String var5) {
      this.color1 = var3;
      this.color2 = var4;
      this.icon = var5;
   }

   public String icon() {
      return this.icon;
   }

   public Color color() {
      return this.color1();
   }

   public Color color1() {
      return this.color1;
   }

   public Color color2() {
      return this.color2;
   }
}
