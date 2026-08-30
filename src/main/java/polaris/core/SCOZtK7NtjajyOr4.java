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
import net.minecraft.client.gl.Framebuffer;

@esYAbDw
@nGBvL
public final class SCOZtK7NtjajyOr4 extends Module {
   public final KeybindSetting mode;
   public final StringSetting lightningRate;
   public final ListSetting secondColor;
   public final ModeSetting lightning;
   private static final String[] MODES = new String[]{
      "Gradient",
      "Galaxy",
      "Aqua",
      "Purple",
      "Overcast"
   };
   public final StringSetting timeSpeed;
   public final ListSetting firstColor;
   public final StringSetting worldFlash;
   public final StringSetting lightningPower;
   public final StringSetting intensity;
   public final ListSetting purpleColor;
   public static SCOZtK7NtjajyOr4 instance;

   public SCOZtK7NtjajyOr4() {
      super(
         "ShaderFog",
         "Replaces the sky with Gradient / Galaxy / Aqua / Purple / Overcast (not world fog).",
         Category.VISUAL
      );
      this.mode = this.register(
         new KeybindSetting(
            "Mode", "Sky shader style.", "Gradient", MODES
         )
      );
      this.firstColor = this.register(
         new ListSetting(
            "First Color", "Gradient first sky color.", new Color(86, 162, 255, 255)
         )
      );
      this.secondColor = this.register(
         new ListSetting(
            "Second Color", "Gradient second sky color.", new Color(190, 112, 255, 255)
         )
      );
      this.purpleColor = this.register(
         new ListSetting(
            "Purple Color", "Purple sky tint.", new Color(185, 56, 195, 255)
         )
      );
      this.intensity = this.register(
         new StringSetting(
            "Intensity", "How strongly sky is replaced (0–1).", 1.0, 0.0, 1.5, 0.05
         )
      );
      this.timeSpeed = this.register(
         new StringSetting("Time Speed", "Animation speed.", 0.1, 0.0, 5.0, 0.05)
      );
      this.lightning = this.register(
         new ModeSetting(
            "Lightning", "Lightning bolts and flashes in the storm sky.", true
         )
      );
      this.lightningPower = this.register(
         new StringSetting(
            "Bolt Power",
            "Brightness of the bolt and its flash %.",
            100.0,
            10.0,
            200.0,
            5.0
         )
      );
      this.lightningRate = this.register(
         new StringSetting(
            "Strike Interval",
            "Seconds between strike attempts. Roughly half of them fire.",
            9.0,
            2.0,
            45.0,
            0.5
         )
      );
      this.worldFlash = this.register(
         new StringSetting(
            "World Flash",
            "How much a strike lights up the terrain %. 0 keeps the world completely untouched.",
            35.0,
            0.0,
            100.0,
            5.0
         )
      );
      instance = this;
      this.firstColor.visibleWhen(() -> this.mode.is("Gradient"));
      this.secondColor.visibleWhen(() -> this.mode.is("Gradient"));
      this.purpleColor.visibleWhen(() -> this.mode.is("Purple"));
      this.timeSpeed.visibleWhen(() -> !this.mode.is("Gradient"));
      this.lightning.visibleWhen(() -> this.mode.is("Overcast"));
      this.lightningPower.visibleWhen(() -> this.mode.is("Overcast") && this.lightning.getValue());
      this.lightningRate.visibleWhen(() -> this.mode.is("Overcast") && this.lightning.getValue());
      this.worldFlash.visibleWhen(() -> this.mode.is("Overcast") && this.lightning.getValue());
   }

   public void onAfterTranslucent(Framebuffer var1) {
      if (mc.player != null && mc.world != null && mc.gameRenderer != null) {
         if (!PjhCszauFou.isDisabledAfterError()) {
            int var2 = 0;

            for (int var3 = 0; var3 < MODES.length; var3++) {
               if (this.mode.is(MODES[var3])) {
                  var2 = var3;
                  break;
               }
            }

            PjhCszauFou.apply(
               var1,
               var2,
               this.intensity.getFloat(),
               this.timeSpeed.getFloat(),
               this.firstColor.getValue().getRGB(),
               this.secondColor.getValue().getRGB(),
               this.purpleColor.getValue().getRGB(),
               this.lightning.getValue() ? this.lightningPower.getFloat() / 100.0F : 0.0F,
               this.lightningRate.getFloat(),
               this.worldFlash.getFloat() / 100.0F
            );
         }
      }
   }

   public static SCOZtK7NtjajyOr4 getInstance() {
      return instance;
   }

   @Override
   public void onDisable() {
      PjhCszauFou.clear();
   }
}
