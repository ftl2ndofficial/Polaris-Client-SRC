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


import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef.HWND;
import java.util.Locale;
import org.lwjgl.glfw.GLFWNativeWin32;

@dtp3NYrM8Z
@Ml5nP
@VaQXV
public final class YGhNxxBCJBIUg {
   public static final int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;

   public YGhNxxBCJBIUg() {
   }

   public static void setDarkMode(long var0, boolean var2) {
      if (yPnIxW9hMZ0() && var0 != 0L) {
         long var3 = GLFWNativeWin32.glfwGetWin32Window(var0);
         if (var3 != 0L) {
            Memory var5 = new Memory(4L);
            var5.setInt(0L, var2 ? 1 : 0);
            gmwGhPBWrsDX.INSTANCE.DwmSetWindowAttribute(new HWND(new Pointer(var3)), 20, var5, 4);
         }
      }
   }

   public static boolean yPnIxW9hMZ0() {
      String var0 = System.getProperty("os.name", "");
      return var0.toLowerCase(Locale.ROOT).contains("win");
   }
}
