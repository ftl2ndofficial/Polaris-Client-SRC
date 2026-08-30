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


import net.minecraft.client.gl.Framebuffer;

@nGBvL
public class FogBlurModule extends Module {
   public final StringSetting distance;
   private final StringSetting strength = this.register(
      new StringSetting(
         "Strength", "Strength of the distance blur.", 15.0, 5.0, 20.0, 1.0
      )
   );
   public static FogBlurModule instance;
   public final KeybindSetting quality;

   public FogBlurModule() {
      super(
         "Fog Blur",
         "Blurs distant world pixels using depth, like Schizoid fog blur.",
         Category.VISUAL
      );
      this.distance = new StringSetting(
         "Distance",
         "Distance in blocks where the fog blur becomes visible.",
         250.0,
         100.0,
         250.0,
         1.0
      );
      this.quality = this.register(
         new KeybindSetting(
            "Quality",
            "Render scale and pass limit.",
            "Balanced",
            "Balanced",
            "Quality"
         )
      );
      instance = this;
   }

   public int E8zJfYFUEii() {
      return this.quality.is("Quality") ? 3 : 2;
   }

   public float lC1ZWo5xGpN() {
      return this.quality.is("Quality") ? 0.68F : 0.52F;
   }

   public void onAfterTranslucent(Framebuffer var1) {
      if (mc.player != null && mc.world != null && mc.gameRenderer != null) {
         if (!pCfJ30VBYaZE2khYWp.isDisabledAfterError()) {
            pCfJ30VBYaZE2khYWp.apply(var1, this.strength.getFloat(), this.distance.getFloat(), 100.0F, this.lC1ZWo5xGpN(), this.E8zJfYFUEii());
         }
      }
   }

   @Override
   public void onDisable() {
      pCfJ30VBYaZE2khYWp.clear();
   }

   public static FogBlurModule getInstance() {
      return instance;
   }
}
