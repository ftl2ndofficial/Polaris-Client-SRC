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


import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

@Ml5nP
public final class HcY9pqyxa3C0jHE2s {
   public static final int SCROLL_UP_BIND = 1000;
   public static final int MIDDLE_MOUSE_BIND = 1002;
   public static final int SCROLL_DOWN_BIND = 1001;

   public HcY9pqyxa3C0jHE2s() {
   }

   public static boolean matchesScroll(UrHI40hxoTZhRF7K var0, BindSetting var1) {
      if (var0 != null && var1 != null) {
         BGQxgKlDWAZ9mTia var2 = var1.getValue();
         if (var2 == null || var2.getType() != n8tdNl90Tm5sp.NONE) {
            return false;
         } else {
            return var2.getCode() == 1000 && var0.getVertical() > 0.0 ? true : var2.getCode() == 1001 && var0.getVertical() < 0.0;
         }
      } else {
         return false;
      }
   }

   public static boolean isHeld(MinecraftClient var0, BindSetting var1) {
      if (var0 != null && var0.getWindow() != null && var1 != null) {
         BGQxgKlDWAZ9mTia var2 = var1.getValue();
         if (var2 != null && var2.isBound()) {
            return var2.getCode() == 1002 ? GLFW.glfwGetMouseButton(var0.getWindow().getHandle(), 2) == 1 : var2.isDown(var0.getWindow().getHandle());
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
