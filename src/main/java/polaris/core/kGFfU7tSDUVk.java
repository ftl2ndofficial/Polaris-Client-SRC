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


import net.minecraft.client.util.Window;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

@VaQXV
@SRt3sbY
@nGBvL
public final class kGFfU7tSDUVk {
   public static final float DESIGN_GUI_SCALE = 2.0F;
   public static final ThreadLocal<UWRUdIr9TKXr> POSE_CACHE = ThreadLocal.withInitial(UWRUdIr9TKXr::new);

   public kGFfU7tSDUVk() {
   }

   public static float guiIndependentScale() {
      return 2.0F / guiScale();
   }

   public static int toGuiInt(float var0) {
      return Math.round(toGui(var0));
   }

   public static Matrix3x2f pose(DrawContext var0) {
      Matrix3x2fStack var1 = var0.getMatrices();
      float var2 = guiIndependentScale();
      UWRUdIr9TKXr var3 = POSE_CACHE.get();
      if (var3.XrqaRhU(var0, var1, var2)) {
         return var3.pose;
      }

      Matrix3x2f var4 = new Matrix3x2f(var1);
      if (var2 != 1.0F) {
         var4.scale(var2);
      }

      var3.aXASz2u(var0, var1, var2, var4);
      return var4;
   }

   public static int guiScale() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 == null) {
         return 1;
      }

      Window var1 = var0.getWindow();
      return var1 == null ? 1 : Math.max(1, var1.getScaleFactor());
   }

   public static float designGuiScale() {
      return 2.0F;
   }

   public static void applyGuiScaleIndependence(Matrix3x2f var0) {
      float var1 = guiIndependentScale();
      if (var1 != 1.0F) {
         var0.scale(var1);
      }
   }

   public static float toGui(float var0) {
      return var0 * guiIndependentScale();
   }
}
