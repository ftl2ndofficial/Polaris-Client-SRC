package polaris.module.movement;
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


import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import org.lwjgl.glfw.GLFW;

@VaQXV
@esYAbDw
@SRt3sbY
@Ml5nP
public final class AutoSprintModule extends Module {
   public AutoSprintModule() {
      super(
         "Auto Sprint",
         "Keeps sprint enabled while moving.",
         Category.MOVEMENT
      );
   }

   public boolean IaalLru(MinecraftClient var1, KeyBinding var2) {
      Key var3 = InputUtil.fromTranslationKey(var2.getBoundKeyTranslationKey());
      long var4 = var1.getWindow().getHandle();

      return switch (var3.getCategory()) {
         case KEYSYM -> InputUtil.isKeyPressed(var1.getWindow(), var3.getCode());
         case MOUSE -> GLFW.glfwGetMouseButton(var4, var3.getCode()) == 1;
         default -> false;
      };
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.options != null && var1.getWindow() != null) {
         if (var1.currentScreen != null) {
            boolean var3 = var1.currentScreen instanceof rmQUkw6BvfSi
               && (
                  this.IaalLru(var1, var1.options.forwardKey)
                     || this.IaalLru(var1, var1.options.backKey)
                     || this.IaalLru(var1, var1.options.leftKey)
                     || this.IaalLru(var1, var1.options.rightKey)
               );
            var1.options.sprintKey.setPressed(var3);
            if (var1.player.isSprinting() != var3) {
               var1.player.setSprinting(var3);
            }
         } else {
            boolean var2 = this.IaalLru(var1, var1.options.forwardKey)
               || this.IaalLru(var1, var1.options.backKey)
               || this.IaalLru(var1, var1.options.leftKey)
               || this.IaalLru(var1, var1.options.rightKey);
            var1.options.sprintKey.setPressed(var2);
            if (!var2 && var1.currentScreen != null && var1.player.isSprinting()) {
               var1.player.setSprinting(false);
            }
         }
      }
   }
}
