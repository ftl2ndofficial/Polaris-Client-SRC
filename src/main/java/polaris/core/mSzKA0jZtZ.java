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


import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

@Ml5nP
public final class mSzKA0jZtZ extends Module {
   public final gvpVe0cXMtAd7 tabFade;
   public long chatCloseStart;
   public static final String TAB = "Tab";
   public static final long CLOSE_TIMEOUT_MS = 400L;
   public static final String INVENTORY = "Inventory";
   public final StringSetting containerSpeed;
   public Screen animatedScreen;
   public boolean chatReleased;
   public static final long TAB_CLOSE_MS = 240L;
   public boolean screenClosing;
   public final StringSetting tabSpeed;
   public boolean screenReleased;
   public final StringSetting inventorySpeed;
   public static final String BUTTONS = "Buttons";
   public final StringSetting perspectiveSpeed;
   public static final long CHAT_OPEN_MS = 240L;
   public boolean chatClosing;
   public static final float CHAT_SLIDE = 30.0F;
   public static final long CHAT_CLOSE_MS = 220L;
   public final gvpVe0cXMtAd7 screenFade;
   public static final String CHAT = "Chat";
   public final KeybindSetting easing;
   public static final long SCREEN_CLOSE_MS = 120L;
   public long screenCloseStart;
   public static final String CONTAINERS = "Containers";
   public final gvpVe0cXMtAd7 chatFade;
   public final StringSetting chatSpeed;
   public static final long SCREEN_OPEN_MS = 140L;
   public static mSzKA0jZtZ instance;
   public final BooleanSetting targets = this.register(
      new BooleanSetting(
         "Animate",
         "Interfaces to animate.",
         new String[]{
            "Chat",
            "Tab",
            "Inventory",
            "Containers",
            "Buttons",
            "Perspective"
         },
         "Chat",
         "Tab",
         "Inventory",
         "Containers",
         "Perspective"
      )
   );
   public static final long TAB_OPEN_MS = 300L;
   public final StringSetting buttonSpeed;
   public static final String PERSPECTIVE = "Perspective";

   public mSzKA0jZtZ() {
      super("Animations", "Open / close animations for chat, tab, inventory and widgets.", Category.VISUAL);
      this.easing = this.register(
         new KeybindSetting(
            "Easing",
            "Animation curve.",
            "Ease Out Back",
            "Linear",
            "Ease Out Quad",
            "Ease Out Cubic",
            "Ease Out Quart",
            "Ease Out Expo",
            "Ease Out Back",
            "Ease Out Elastic",
            "Ease Out Bounce"
         )
      );
      this.chatSpeed = this.register(
         new StringSetting("Chat Speed", "Chat animation speed.", 1.0, 0.1, 3.0, 0.1)
      );
      this.tabSpeed = this.register(
         new StringSetting(
            "Tab Speed", "Tab list animation speed.", 1.0, 0.1, 3.0, 0.1
         )
      );
      this.inventorySpeed = this.register(
         new StringSetting(
            "Inventory Speed", "Inventory animation speed.", 1.0, 0.1, 3.0, 0.1
         )
      );
      this.containerSpeed = this.register(
         new StringSetting(
            "Container Speed", "Container animation speed.", 1.0, 0.1, 3.0, 0.1
         )
      );
      this.buttonSpeed = this.register(
         new StringSetting("Button Speed", "Widget hover speed.", 1.0, 0.1, 3.0, 0.1)
      );
      this.perspectiveSpeed = this.register(
         new StringSetting("F5 Speed", "Perspective switch speed.", 1.0, 0.1, 3.0, 0.1)
      );
      this.chatFade = new gvpVe0cXMtAd7();
      this.tabFade = new gvpVe0cXMtAd7();
      this.screenFade = new gvpVe0cXMtAd7();
      this.chatSpeed.visibleWhen(() -> this.targets.isSelected("Chat"));
      this.tabSpeed.visibleWhen(() -> this.targets.isSelected("Tab"));
      this.inventorySpeed.visibleWhen(() -> this.targets.isSelected("Inventory"));
      this.containerSpeed.visibleWhen(() -> this.targets.isSelected("Containers"));
      this.buttonSpeed.visibleWhen(() -> this.targets.isSelected("Buttons"));
      this.perspectiveSpeed.visibleWhen(() -> this.targets.isSelected("Perspective"));
      instance = this;
   }

   public void VJFQyU() {
      this.animatedScreen = null;
      this.screenClosing = false;
      this.screenCloseStart = 0L;
      this.screenReleased = false;
      this.screenFade.reset(0.0F);
   }

   public static boolean isScreenCloseReleased() {
      mSzKA0jZtZ var0 = instance;
      return var0 != null && var0.screenReleased;
   }

   @F2Bz9ynN4nZas
   public void mZO3mmwZVL(x5k0diISQJim5igAr var1) {
      if (this.chatClosing && this.UVB7pikfwTpv()) {
         Screen var2 = mc.currentScreen;
         this.RtyJaYtrtYO();
         if (var2 instanceof ChatScreen) {
            this.chatReleased = true;

            try {
               var2.close();
            } finally {
               this.chatReleased = false;
            }
         }
      }

      if (this.screenClosing && this.xwltjQ19MTLs()) {
         Screen var11 = this.animatedScreen;
         this.VJFQyU();
         if (var11 != null && mc.currentScreen == var11) {
            this.screenReleased = true;

            try {
               var11.close();
            } finally {
               this.screenReleased = false;
            }
         }
      }
   }

   public static float perspectiveRate() {
      mSzKA0jZtZ var0 = instance;
      return var0 == null ? 1.0F : UlNIsRH(var0.perspectiveSpeed);
   }

   public boolean xwltjQ19MTLs() {
      long var1 = QO4gQ3(120L, this.GOH6ij2(this.animatedScreen));
      return System.currentTimeMillis() - this.screenCloseStart >= var1 + 400L ? true : this.screenFade.value() <= 0.001F;
   }

   public static float ggEanD(float var0) {
      float var1 = 7.5625F;
      float var2 = 2.75F;
      if (var0 < 1.0F / var2) {
         return var1 * var0 * var0;
      } else if (var0 < 2.0F / var2) {
         float var5 = var0 - 1.5F / var2;
         return var1 * var5 * var5 + 0.75F;
      } else if (var0 < 2.5F / var2) {
         float var4 = var0 - 2.25F / var2;
         return var1 * var4 * var4 + 0.9375F;
      } else {
         float var3 = var0 - 2.625F / var2;
         return var1 * var3 * var3 + 0.984375F;
      }
   }

   public static boolean perspectiveEnabled() {
      return YqcV6aiKTj("Perspective");
   }

   public boolean UVB7pikfwTpv() {
      long var1 = QO4gQ3(220L, this.chatSpeed);
      return System.currentTimeMillis() - this.chatCloseStart >= var1 + 400L ? true : this.chatFade.value() <= 0.001F;
   }

   public static float UoQanzD7(float var0) {
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public static mSzKA0jZtZ getInstance() {
      return instance;
   }

   public static boolean YqcV6aiKTj(String var0) {
      mSzKA0jZtZ var1 = instance;
      return var1 != null && var1.isEnabled() && var1.targets.isSelected(var0);
   }

   public static void resetScreenState() {
      mSzKA0jZtZ var0 = instance;
      if (var0 != null) {
         var0.VJFQyU();
      }
   }

   public static float tabScale() {
      mSzKA0jZtZ var0 = instance;
      return var0 != null && tabEnabled() ? Math.max(0.0F, var0.saqXGhgi(var0.tabFade.value())) : 1.0F;
   }

   public static void resetChatState() {
      mSzKA0jZtZ var0 = instance;
      if (var0 != null) {
         var0.RtyJaYtrtYO();
      }
   }

   public static boolean chatEnabled() {
      return YqcV6aiKTj("Chat");
   }

   public static boolean keepTabVisible(boolean var0) {
      mSzKA0jZtZ var1 = instance;
      if (var1 != null && tabEnabled()) {
         long var2 = var0 ? QO4gQ3(300L, var1.tabSpeed) : QO4gQ3(240L, var1.tabSpeed);
         float var4 = var1.tabFade.update(var2, !var0);
         return var0 || var4 > 0.001F;
      } else {
         return var0;
      }
   }

   public static float UlNIsRH(StringSetting var0) {
      if (var0 == null) {
         return 1.0F;
      }

      float var1 = var0.getFloat();
      return Float.isFinite(var1) && var1 > 0.0F ? var1 : 1.0F;
   }

   public static boolean buttonsEnabled() {
      return YqcV6aiKTj("Buttons");
   }

   public static boolean deferChatClose() {
      mSzKA0jZtZ var0 = instance;
      if (var0 == null || !chatEnabled() || var0.chatReleased) {
         return false;
      } else if (var0.chatClosing) {
         var0.RtyJaYtrtYO();
         return false;
      } else {
         var0.chatClosing = true;
         var0.chatCloseStart = System.currentTimeMillis();
         return true;
      }
   }

   public void RtyJaYtrtYO() {
      this.chatClosing = false;
      this.chatCloseStart = 0L;
      this.chatFade.reset(0.0F);
   }

   public static float kD8OUnVot(float var0) {
      if (!(var0 <= 0.0F) && !(var0 >= 1.0F)) {
         double var1 = Math.PI * 2.0 / 3.0;
         return (float)(Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * var1) + 1.0);
      } else {
         return var0;
      }
   }

   public static float buttonRate() {
      mSzKA0jZtZ var0 = instance;
      float var1 = var0 == null ? 1.0F : UlNIsRH(var0.buttonSpeed);
      return 12.0F * var1;
   }

   public static float chatOffset() {
      mSzKA0jZtZ var0 = instance;
      if (var0 != null && chatEnabled()) {
         long var1 = var0.chatClosing ? QO4gQ3(220L, var0.chatSpeed) : QO4gQ3(240L, var0.chatSpeed);
         float var3 = var0.chatFade.update(var1, var0.chatClosing);
         return (1.0F - var0.saqXGhgi(var3)) * 30.0F;
      } else {
         return 0.0F;
      }
   }

   @Override
   public void onDisable() {
      this.RtyJaYtrtYO();
      this.VJFQyU();
      this.tabFade.reset(0.0F);
   }

   public static long QO4gQ3(long var0, StringSetting var2) {
      return Math.max(1L, Math.round((float)var0 / UlNIsRH(var2)));
   }

   public float saqXGhgi(float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));

      return switch ((String)this.easing.getValue()) {
         case "Linear" -> var2;
         case "Ease Out Quad" -> 1.0F - (1.0F - var2) * (1.0F - var2);
         case "Ease Out Cubic" -> 1.0F - (float)Math.pow(1.0F - var2, 3.0);
         case "Ease Out Quart" -> 1.0F - (float)Math.pow(1.0F - var2, 4.0);
         case "Ease Out Expo" -> var2 >= 1.0F ? 1.0F : 1.0F - (float)Math.pow(2.0, -10.0 * var2);
         case "Ease Out Elastic" -> kD8OUnVot(var2);
         case "Ease Out Bounce" -> ggEanD(var2);
         default -> UoQanzD7(var2);
      };
   }

   public StringSetting GOH6ij2(Screen var1) {
      return var1 instanceof InventoryScreen ? this.inventorySpeed : this.containerSpeed;
   }

   public static boolean tabEnabled() {
      return YqcV6aiKTj("Tab");
   }

   public static boolean deferScreenClose(Screen var0) {
      mSzKA0jZtZ var1 = instance;
      if (var1 == null || !screenEnabled(var0) || var1.screenReleased) {
         return false;
      } else if (var1.screenClosing) {
         var1.VJFQyU();
         return false;
      } else {
         var1.animatedScreen = var0;
         var1.screenClosing = true;
         var1.screenCloseStart = System.currentTimeMillis();
         return true;
      }
   }

   public static float screenScale(Screen var0) {
      mSzKA0jZtZ var1 = instance;
      if (var1 != null && screenEnabled(var0)) {
         if (var1.animatedScreen != var0) {
            var1.animatedScreen = var0;
            var1.screenClosing = false;
            var1.screenCloseStart = 0L;
            var1.screenReleased = false;
            var1.screenFade.reset(0.0F);
         }

         long var2 = var1.screenClosing ? QO4gQ3(120L, var1.GOH6ij2(var0)) : QO4gQ3(140L, var1.GOH6ij2(var0));
         float var4 = var1.screenFade.update(var2, var1.screenClosing);
         return 0.75F + 0.25F * var1.saqXGhgi(var4);
      } else {
         return 1.0F;
      }
   }

   public static boolean screenEnabled(Screen var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0 instanceof InventoryScreen
            ? YqcV6aiKTj("Inventory")
            : YqcV6aiKTj("Containers");
      }
   }
}
