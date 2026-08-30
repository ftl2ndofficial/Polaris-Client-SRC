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
@SRt3sbY
@VaQXV
@Ml5nP
public final class pb2kdRnOjhXDVXvCp {
   public float width;
   public int colorTopLeft;
   public float radiusBottomLeft;
   public float y;
   public int colorTopRight;
   public float blurRadius;
   public float radiusTopRight;
   public float height;
   public int colorBottomLeft;
   public int colorBottomRight;
   public float radiusBottomRight;
   public float radiusTopLeft;
   public float x;
   public float smoothness = 1.0F;

   public pb2kdRnOjhXDVXvCp() {
      this.blurRadius = 16.0F;
      this.colorTopLeft = ColorUtil.WHITE;
      this.colorTopRight = ColorUtil.WHITE;
      this.colorBottomRight = ColorUtil.WHITE;
      this.colorBottomLeft = ColorUtil.WHITE;
   }

   public pb2kdRnOjhXDVXvCp blurRadius(float var1) {
      this.blurRadius = var1;
      return this;
   }

   public pb2kdRnOjhXDVXvCp radius(float var1) {
      this.radiusTopLeft = var1;
      this.radiusTopRight = var1;
      this.radiusBottomRight = var1;
      this.radiusBottomLeft = var1;
      return this;
   }

   public GKtZViVewNPta6 build() {
      return new GKtZViVewNPta6(
         this.x,
         this.y,
         this.width,
         this.height,
         this.radiusTopLeft,
         this.radiusTopRight,
         this.radiusBottomRight,
         this.radiusBottomLeft,
         this.smoothness,
         this.blurRadius,
         this.colorTopLeft,
         this.colorTopRight,
         this.colorBottomRight,
         this.colorBottomLeft
      );
   }

   public pb2kdRnOjhXDVXvCp smoothness(float var1) {
      this.smoothness = var1;
      return this;
   }

   public pb2kdRnOjhXDVXvCp color(int var1) {
      return this.colors(var1, var1, var1, var1);
   }

   public pb2kdRnOjhXDVXvCp rectangle(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
      return this;
   }

   public pb2kdRnOjhXDVXvCp colors(int var1, int var2, int var3, int var4) {
      this.colorTopLeft = var1;
      this.colorTopRight = var2;
      this.colorBottomRight = var3;
      this.colorBottomLeft = var4;
      return this;
   }

   public pb2kdRnOjhXDVXvCp rectangle(float var1, float var2, float var3, float var4, float var5) {
      return this.rectangle(var1, var2, var3, var4).radius(var5);
   }

   public pb2kdRnOjhXDVXvCp radius(float var1, float var2, float var3, float var4) {
      this.radiusTopLeft = var1;
      this.radiusTopRight = var2;
      this.radiusBottomRight = var3;
      this.radiusBottomLeft = var4;
      return this;
   }
}
