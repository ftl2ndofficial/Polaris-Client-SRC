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


import net.minecraft.client.MinecraftClient;

@Ml5nP
@dtp3NYrM8Z
@VaQXV
@SRt3sbY
@esYAbDw
public final class MotionblurModule extends Module {
   public static MotionblurModule instance;
   public final ModeSetting cutProtection;
   private final StringSetting smoothness = this.register(
      new StringSetting(
         "Smoothness",
         "How much of the previous frames is kept (%).",
         68.0,
         0.0,
         100.0,
         1.0
      )
   );

   public MotionblurModule() {
      super(
         "MotionBlur",
         "Physically-flavoured motion blur, makes the picture read smoother.",
         Category.VISUAL
      );
      this.cutProtection = this.register(
         new ModeSetting(
            "Cut Protection",
            "Drop the trail where the image changes drastically.",
            true
         )
      );
      instance = this;
   }

   @Override
   public void onEnable() {
      s9AI3qoJKCTj.clearError();
   }

   @Override
   public void onDisable() {
      s9AI3qoJKCTj.reset();
   }

   public static MotionblurModule getInstance() {
      return instance;
   }

   public static void applyIfActive() {
      MotionblurModule var0 = instance;
      if (var0 != null && var0.isEnabled() && !s9AI3qoJKCTj.isDisabledAfterError()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.world != null && var1.player != null) {
            float var2 = Math.clamp(var0.smoothness.getFloat() / 100.0F, 0.0F, 1.0F);
            float var3 = var2 * var2 * (3.0F - 2.0F * var2);
            float var4 = var3 * 0.95F;
            float var5 = var0.cutProtection.getValue() ? 0.55F : 10.0F;
            s9AI3qoJKCTj.apply(var4, var5);
         } else {
            s9AI3qoJKCTj.reset();
         }
      }
   }
}
