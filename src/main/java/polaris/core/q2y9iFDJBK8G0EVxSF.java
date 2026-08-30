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


import net.minecraft.client.MinecraftClient;

@Ml5nP
@VaQXV
@esYAbDw
public class q2y9iFDJBK8G0EVxSF {
   public float width;
   public float height;
   public float coordinateScale;

   public q2y9iFDJBK8G0EVxSF(float width, float height, float coordinateScale) {
      this.width = width;
      this.height = height;
      this.coordinateScale = coordinateScale;
   }
   public q2y9iFDJBK8G0EVxSF() {}

   public float width() { return this.width; }
   public float height() { return this.height; }
   public float coordinateScale() { return this.coordinateScale; }

   public float clampY(float var1, float var2, float var3) {
      float var4 = Math.max(var3, this.height - var2 - var3);
      return NjjYYilRlCNI(var1, var3, var4);
   }

   public boolean valid() {
      return this.width > 0.0F && this.height > 0.0F && Float.isFinite(this.width) && Float.isFinite(this.height);
   }

   public float clampX(float var1, float var2, float var3) {
      float var4 = Math.max(var3, this.width - var2 - var3);
      return NjjYYilRlCNI(var1, var3, var4);
   }

   public static q2y9iFDJBK8G0EVxSF current() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.getWindow() != null) {
         float var1 = kGFfU7tSDUVk.guiIndependentScale();
         float var2 = Math.max(1.0E-4F, var1);
         return new q2y9iFDJBK8G0EVxSF(Math.max(1.0F, var0.getWindow().getScaledWidth() / var2), Math.max(1.0F, var0.getWindow().getScaledHeight() / var2), var1);
      } else {
         return new q2y9iFDJBK8G0EVxSF(1.0F, 1.0F, 1.0F);
      }
   }

   public static float NjjYYilRlCNI(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }
}
