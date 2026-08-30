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


import net.minecraft.util.Arm;
import net.minecraft.client.MinecraftClient;

@VaQXV
public final class ShaderhandModule extends Module {
   public static final float HAND_MOTION_LEFT_X = 0.28F;
   public final StringSetting timeSpeed;
   public final StringSetting patternSpeed;
   public final KeybindSetting mode;
   public final StringSetting effectAlpha;
   public final ModeSetting animation;
   public static final float HAND_MOTION_Y = 0.22F;
   public static final float HAND_MOTION_RIGHT_X = 0.72F;
   private static final String[] MODES = UQRVzWVCNjYDE.displayNames();
   public final StringSetting shift;

   public ShaderhandModule() {
      super(
         "ShaderHand",
         "Zenith Sirius shader material on the first-person hands.",
         Category.VISUAL
      );
      this.mode = this.register(
         new KeybindSetting(
            "Mode",
            "Sirius shader painted over the hands.",
            UQRVzWVCNjYDE.AQUA.displayName(),
            MODES
         )
      );
      this.animation = this.register(
         new ModeSetting(
            "Animation",
            "Advance the shader clock. Off freezes the pattern in place.",
            true
         )
      );
      this.timeSpeed = this.register(
         new StringSetting(
            "Time Speed",
            "How fast the shader clock runs.",
            1.0,
            0.0,
            5.0,
            0.05
         )
      );
      this.effectAlpha = this.register(
         new StringSetting(
            "Effect Alpha",
            "Opacity of the effect over the hands.",
            100.0,
            0.0,
            100.0,
            1.0
         )
      );
      this.patternSpeed = this.register(
         new StringSetting(
            "Pattern Speed",
            "Pattern movement speed.",
            1.0,
            0.0,
            5.0,
            0.05
         )
      );
      this.shift = this.register(
         new StringSetting("Shift", "Pattern shift.", 1.6, 0.0, 24.0, 0.1)
      );
      this.timeSpeed.visibleWhen(this.animation::getValue);
      this.patternSpeed.visibleWhen(this::HKfeXOGWXkEc);
      this.shift.visibleWhen(this::HKfeXOGWXkEc);
   }

   public boolean HKfeXOGWXkEc() {
      return this.wvmrl7UT().isPatterned();
   }

   public void ykWvwP() {
      float var1 = 0.72F;
      if (mc != null && mc.player != null && mc.player.getMainArm() == Arm.LEFT) {
         var1 = 0.28F;
      }

      hlJkknzulyglW5F4K.configure(
         this.wvmrl7UT().ordinal(),
         this.animation.getValue(),
         this.timeSpeed.getFloat(),
         this.effectAlpha.getFloat(),
         this.patternSpeed.getFloat(),
         this.shift.getFloat(),
         var1,
         0.22F
      );
   }

   @Override
   public void onEnable() {
      hlJkknzulyglW5F4K.setEnabled(true);
      this.ykWvwP();
   }

   @Override
   public void onDisable() {
      hlJkknzulyglW5F4K.setEnabled(false);
   }

   public UQRVzWVCNjYDE wvmrl7UT() {
      return UQRVzWVCNjYDE.byDisplayName(this.mode.getValue());
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.ykWvwP();
   }
}
