package polaris.module.visual;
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
import net.minecraft.client.MinecraftClient;

@VaQXV
public class HandsModule extends Module {
   public final StringSetting length;
   public static final int CLIENT_COLOR_SECOND = ColorUtil.rgba(255, 50, 150, 230);
   private final ModeSetting onlyItems = new ModeSetting(
      "Only Items", "Draw hands flame only when an item is held.", false
   );
   public final StringSetting riseSpeed;
   public final ListSetting color;
   private final KeybindSetting colorMode = this.register(
      new KeybindSetting(
         "Color Mode",
         "Hands flame color mode.",
         "Item",
         "Item",
         "Custom",
         "Client",
         "Rainbow"
      )
   );
   public static final int CLIENT_COLOR_FIRST = ColorUtil.rgba(127, 242, 255, 230);
   public final StringSetting strength;
   public final StringSetting brightness;
   public final StringSetting wobble;

   public HandsModule() {
      super(
         "Hands",
         "Draws a shader flame effect around first-person hands.",
         Category.VISUAL
      );
      this.color = this.register(
         new ListSetting(
            "Color", "Custom hands flame color.", new Color(255, 255, 255, 230)
         )
      );
      this.strength = this.register(
         new StringSetting("Strength", "Hands flame intensity.", 0.85, 0.0, 2.0, 0.05)
      );
      this.riseSpeed = this.register(
         new StringSetting(
            "Rise Speed", "Hands flame upward speed.", 0.0, 0.0, 2.0, 0.05
         )
      );
      this.wobble = this.register(
         new StringSetting(
            "Wobble", "Hands flame side turbulence.", 0.65, 0.0, 2.0, 0.05
         )
      );
      this.length = this.register(
         new StringSetting("Length", "Hands flame trail length.", 0.95, 0.1, 2.5, 0.05)
      );
      this.brightness = this.register(
         new StringSetting(
            "Brightness", "Hands flame brightness.", 0.9, 0.0, 2.0, 0.05
         )
      );
      this.color.visibleWhen(() -> this.colorMode.is("Custom"));
   }

   public void avl0LxxGrGO() {
      int var1 = this.colorMode.is("Item") ? 0 : 1;
      devxKshsN9Sw8.configure(
         this.strength.getFloat(),
         this.riseSpeed.getFloat(),
         this.wobble.getFloat(),
         this.length.getFloat(),
         this.brightness.getFloat(),
         var1,
         this.rJbbTe(),
         this.onlyItems.getValue()
      );
   }

   @Override
   public void onDisable() {
      devxKshsN9Sw8.setFlameEnabled(false);
   }

   public int rJbbTe() {
      if (this.colorMode.is("Custom")) {
         return this.color.getValue().getRGB();
      } else if (this.colorMode.is("Client")) {
         float var2 = (float)((Math.sin(System.currentTimeMillis() / 520.0) + 1.0) * 0.5);
         return ColorUtil.lerpColor(CLIENT_COLOR_FIRST, CLIENT_COLOR_SECOND, var2);
      } else if (this.colorMode.is("Rainbow")) {
         float var1 = (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
         return -436207616 | Color.HSBtoRGB(var1, 0.72F, 1.0F) & 16777215;
      } else {
         return this.color.getValue().getRGB();
      }
   }

   @Override
   public void onEnable() {
      this.avl0LxxGrGO();
      devxKshsN9Sw8.setFlameEnabled(true);
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.avl0LxxGrGO();
   }
}
