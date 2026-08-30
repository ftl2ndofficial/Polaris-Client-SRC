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
@dtp3NYrM8Z
@esYAbDw
@VaQXV
public class tWkTHKkNyjDY {
   public String text;
   public boolean training;
   public boolean loadingModel;
   public long queuedRecords;
   public long writtenRecords;
   public long droppedRecords;
   public long updatedAtMs;

   public tWkTHKkNyjDY(String text, boolean training, boolean loadingModel, long queuedRecords, long writtenRecords, long droppedRecords, long updatedAtMs) {
      this.text = text;
      this.training = training;
      this.loadingModel = loadingModel;
      this.queuedRecords = queuedRecords;
      this.writtenRecords = writtenRecords;
      this.droppedRecords = droppedRecords;
      this.updatedAtMs = updatedAtMs;
   }
   public tWkTHKkNyjDY() {}

   public String text() { return this.text; }
   public boolean training() { return this.training; }
   public boolean loadingModel() { return this.loadingModel; }
   public long queuedRecords() { return this.queuedRecords; }
   public long writtenRecords() { return this.writtenRecords; }
   public long droppedRecords() { return this.droppedRecords; }
   public long updatedAtMs() { return this.updatedAtMs; }

   public static tWkTHKkNyjDY idle() {
      return new tWkTHKkNyjDY("AI idle", false, false, 0L, 0L, 0L, System.currentTimeMillis());
   }
}
