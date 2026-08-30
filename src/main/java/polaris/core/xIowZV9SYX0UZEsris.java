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


import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.gui.ScreenRect;

@nGBvL
public final class xIowZV9SYX0UZEsris {
   public static final ThreadLocal<Deque<ScreenRect>> STACK = ThreadLocal.withInitial(ArrayDeque::new);

   public xIowZV9SYX0UZEsris() {
   }

   public static void pop() {
      Deque var0 = STACK.get();
      if (!var0.isEmpty()) {
         var0.pop();
      }

      if (var0.isEmpty()) {
         STACK.remove();
      }
   }

   public static void push(int var0, int var1, int var2, int var3) {
      int var4 = Math.min(var0, var2);
      int var5 = Math.min(var1, var3);
      int var6 = Math.max(var0, var2);
      int var7 = Math.max(var1, var3);
      ScreenRect var8 = new ScreenRect(var4, var5, Math.max(0, var6 - var4), Math.max(0, var7 - var5));
      ScreenRect var9 = current();
      if (var9 != null) {
         var8 = var9.intersection(var8);
         if (var8 == null) {
            var8 = new ScreenRect(var4, var5, 0, 0);
         }
      }

      STACK.get().push(var8);
   }

   public static ScreenRect current() {
      Deque var0 = STACK.get();
      return var0.isEmpty() ? null : (ScreenRect)var0.peek();
   }
}
