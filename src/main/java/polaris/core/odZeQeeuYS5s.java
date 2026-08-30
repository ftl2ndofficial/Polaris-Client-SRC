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


@SRt3sbY
public final class odZeQeeuYS5s {
   public static WWaMqo3gsU6pBaXFr background = WWaMqo3gsU6pBaXFr.NONE;
   public static boolean reduceShadows;
   public static float backgroundDim = 0.35F;
   public static boolean sound = true;
   public static int blurMode = 1;
   public static boolean lowPerformance;
   public static boolean cacheUi = true;

   public odZeQeeuYS5s() {
   }

   public static void setReduceShadows(boolean var0) {
      reduceShadows = var0;
   }

   public static void setBackground(WWaMqo3gsU6pBaXFr var0) {
      background = var0 == null ? WWaMqo3gsU6pBaXFr.NONE : var0;
   }

   public static void setSound(boolean var0) {
      sound = var0;
   }

   public static void setBackgroundDim(float var0) {
      backgroundDim = Math.max(0.0F, Math.min(1.0F, var0));
   }

   public static int blurMode() {
      return blurMode;
   }

   public static boolean lowPerformance() {
      return lowPerformance;
   }

   public static boolean sound() {
      return sound;
   }

   public static WWaMqo3gsU6pBaXFr background() {
      return background;
   }

   public static void setBlurMode(int var0) {
      blurMode = Math.max(0, Math.min(2, var0));
   }

   public static boolean reduceShadows() {
      return reduceShadows;
   }

   public static void setLowPerformance(boolean var0) {
      lowPerformance = var0;
   }

   public static boolean cacheUi() {
      return cacheUi;
   }

   public static float backgroundDim() {
      return backgroundDim;
   }

   public static void setCacheUi(boolean var0) {
      cacheUi = var0;
   }
}
