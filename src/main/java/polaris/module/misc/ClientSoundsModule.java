package polaris.module.misc;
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


@nGBvL
@VaQXV
@Ml5nP
@SRt3sbY
public final class ClientSoundsModule extends Module {
   public final ModeSetting sliderSound;
   public final ModeSetting searchTypingSound;
   public final ModeSetting noSettingsSound;
   public final ModeSetting buttonClickSound;
   public final ModeSetting unknownCommandSound;
   public static ClientSoundsModule instance;
   public final StringSetting volume;
   public final StringSetting pitch;
   public final ModeSetting switchCategorySound;
   private final KeybindSetting soundType = this.register(
      new KeybindSetting(
         "Sound Type",
         "Client sound type.",
         "New",
         "New",
         "Old",
         "Alternative"
      )
   );

   public ClientSoundsModule() {
      super(
         "Client Sounds",
         "Client sounds for module and GUI actions.",
         Category.MISC
      );
      this.volume = this.register(
         new StringSetting("Volume", "Client sound volume.", 1.0, 0.0, 1.0, 0.05)
      );
      this.pitch = this.register(
         new StringSetting("Pitch", "Client sound pitch.", 1.0, 0.5, 2.0, 0.05)
      );
      this.searchTypingSound = this.register(
         new ModeSetting("Search Typing", "Search typing sound.", true)
      );
      this.sliderSound = this.register(
         new ModeSetting("Slider", "Slider move sound.", true)
      );
      this.switchCategorySound = this.register(
         new ModeSetting("Switch Category", "Category switch sound.", true)
      );
      this.noSettingsSound = this.register(
         new ModeSetting("No Settings", "No settings sound.", true)
      );
      this.buttonClickSound = this.register(
         new ModeSetting("Button", "Button click sound.", true)
      );
      this.unknownCommandSound = this.register(
         new ModeSetting("Unknown Command", "Unknown command sound.", true)
      );
      instance = this;
   }

   public static boolean allowButtonClickSound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.buttonClickSound.getValue();
   }

   public static boolean allowSwitchCategorySound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.switchCategorySound.getValue();
   }

   public static boolean allowNoSettingsSound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.noSettingsSound.getValue();
   }

   public static ClientSoundsModule getInstance() {
      return instance;
   }

   public void JpW2dT(boolean var1) {
      float var2 = this.volume.getFloat();
      float var3 = this.pitch.getFloat();
      if (this.soundType.is("Old")) {
         vqvJiHgFexTE4hcl.playSoundDirect(var1 ? vqvJiHgFexTE4hcl.ON : vqvJiHgFexTE4hcl.OFF, var2, var3);
      } else if (this.soundType.is("Alternative")) {
         vqvJiHgFexTE4hcl.playSoundDirect(var1 ? vqvJiHgFexTE4hcl.MODULE_ENABLE_TYPE2 : vqvJiHgFexTE4hcl.MODULE_DISABLE_TYPE2, var2, var3);
      } else {
         vqvJiHgFexTE4hcl.playSoundDirect(var1 ? vqvJiHgFexTE4hcl.MODULE_ENABLE : vqvJiHgFexTE4hcl.MODULE_DISABLE, var2, var3);
      }
   }

   public static boolean allowSearchTypingSound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.searchTypingSound.getValue();
   }

   public float getPitch() {
      return this.pitch.getFloat();
   }

   @F2Bz9ynN4nZas
   public void tlIEwgoOUlsX(QLIn0KtinF var1) {
      if (mc.player != null && mc.world != null && var1.getModule() != this) {
         this.JpW2dT(var1.isEnabled());
      }
   }

   public static boolean allowSliderSound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.sliderSound.getValue();
   }

   public static boolean allowUnknownCommandSound() {
      ClientSoundsModule var0 = instance;
      return var0 != null && var0.isEnabled() && var0.unknownCommandSound.getValue();
   }

   public float getVolume() {
      return this.volume.getFloat();
   }
}
