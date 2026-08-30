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


@Ml5nP
public enum LgsA1fQPhxcXOUUWR {
   FONTS("Загрузка шрифтов"),
   IMAGES("Загрузка картинок"),
   CLIENT("Загрузка клиента");

   public static LgsA1fQPhxcXOUUWR current;
   public final QOIWdmvtIXpo readyAnim;
   public final QOIWdmvtIXpo activeAnim;
   public static final XjZ2MDWaOtl afterReady = new XjZ2MDWaOtl();
   public final String title;
   public volatile String stage = "";

   LgsA1fQPhxcXOUUWR(String var3) {
      this.activeAnim = new QOIWdmvtIXpo().duration(420).finishAt(false);
      this.readyAnim = new QOIWdmvtIXpo().duration(420).finishAt(false);
      this.title = var3;
   }

   public static void stage(String var0) {
      if (current != null) {
         current.stage = var0;
      }
   }

   public QOIWdmvtIXpo getReadyAnim() {
      return this.readyAnim;
   }

   public static void resetAll() {
      current = null;
      afterReady.reset();

      for (LgsA1fQPhxcXOUUWR var3 : values()) {
         var3.stage = "";
         var3.activeAnim.finishAt(false);
         var3.readyAnim.finishAt(false);
      }
   }

   public String getTitle() {
      return this.title;
   }

   public void setStage(String var1) {
      this.stage = var1 == null ? "" : var1;
   }

   public String getStage() {
      return this.stage == null ? "" : this.stage;
   }

   public QOIWdmvtIXpo getActiveAnim() {
      return this.activeAnim;
   }

   public void activate() {
      if (current != null) {
         current.stage = "Готово!";
         current.readyAnim.setForward(true);
         afterReady.reset();
      }

      this.activeAnim.setForward(true);
      current = this;
   }
}
