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


@nGBvL
@dtp3NYrM8Z
@Ml5nP
@VaQXV
@SRt3sbY
public final class QOIWdmvtIXpo {
   public boolean forward;
   public int durationMs;
   public long startMs = System.currentTimeMillis();
   public GFy3RtFPl30 ease;

   public QOIWdmvtIXpo() {
      this.durationMs = 300;
      this.ease = GFy3RtFPl30.OUT_CIRC;
   }

   public float UffgFc3rA(float var1) {
      return switch (this.ease) {
         case OUT_CIRC -> (float)Math.sqrt(1.0 - Math.pow(var1 - 1.0, 2.0));
         case BOTH_SINE -> (float)(-(Math.cos(Math.PI * var1) - 1.0) / 2.0);
      };
   }

   public QOIWdmvtIXpo setForward(boolean var1) {
      if (this.forward == var1) {
         return this;
      }

      float var2 = this.getLinear();
      this.forward = var1;
      float var3 = var1 ? var2 : 1.0F - var2;
      var3 = Math.max(0.0F, Math.min(1.0F, var3));
      this.startMs = System.currentTimeMillis() - (long)(var3 * this.durationMs);
      return this;
   }

   public float getLinear() {
      float var1 = Math.min(1.0F, (float)this.ZULPDiI2tIb() / this.durationMs);
      return this.forward ? var1 : 1.0F - var1;
   }

   public boolean finished(boolean var1) {
      return this.ZULPDiI2tIb() >= this.durationMs && this.forward == var1;
   }

   public boolean finished() {
      return this.ZULPDiI2tIb() >= this.durationMs && this.forward;
   }

   public QOIWdmvtIXpo ease(GFy3RtFPl30 var1) {
      this.ease = var1 == null ? GFy3RtFPl30.OUT_CIRC : var1;
      return this;
   }

   public boolean isForward() {
      return this.forward;
   }

   public long ZULPDiI2tIb() {
      return System.currentTimeMillis() - this.startMs;
   }

   public QOIWdmvtIXpo finishAt(boolean var1) {
      this.forward = var1;
      this.startMs = System.currentTimeMillis() - this.durationMs;
      return this;
   }

   public float get() {
      float var1 = Math.min(1.0F, (float)this.ZULPDiI2tIb() / this.durationMs);
      float var2 = this.UffgFc3rA(var1);
      return this.forward ? var2 : 1.0F - var2;
   }

   public QOIWdmvtIXpo duration(int var1) {
      this.durationMs = Math.max(1, var1);
      return this;
   }
}
