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
import org.lwjgl.glfw.GLFW;

@SRt3sbY
@esYAbDw
public final class GraffitiwheelModule extends Module {
   private final BindSetting wheelBind = this.register(
      new BindSetting(
         "Клавиша колеса",
         "Клавиша для вызова колеса граффити",
         BGQxgKlDWAZ9mTia.keyboard(86)
      )
   );
   public boolean lastBindDown;

   public GraffitiwheelModule() {
      super(
         "GraffitiWheel",
         "Opens a radial wheel to pick graffiti and stamp it on a block face.",
         Category.VISUAL
      );
      this.setEnabled(true);
   }

   @F2Bz9ynN4nZas
   public void mUaWd5NECR(FKPigiXjLUwOf0 var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 == null || var2.player == null || var2.getWindow() == null || !this.isEnabled()) {
         this.lastBindDown = false;
      } else if (var2.currentScreen != null) {
         this.lastBindDown = false;
      } else {
         BGQxgKlDWAZ9mTia var3 = this.wheelBind.getValue();
         if (!var3.isBound()) {
            this.lastBindDown = false;
         } else {
            boolean var4 = switch (var3.getType()) {
               case KEYBOARD -> GLFW.glfwGetKey(var2.getWindow().getHandle(), var3.getCode()) == 1;
               case MOUSE -> GLFW.glfwGetMouseButton(var2.getWindow().getHandle(), var3.getCode()) == 1;
               case NONE -> false;
            };
            if (var4 && !this.lastBindDown) {
               var2.setScreen(new GMINOb7PzoC(var3));
            }

            this.lastBindDown = var4;
         }
      }
   }

   public BindSetting getWheelBind() {
      return this.wheelBind;
   }
}
