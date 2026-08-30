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


import org.joml.Matrix4f;

@dtp3NYrM8Z
@SRt3sbY
@VaQXV
@esYAbDw
public final class uaoiPQ3YqaiWkDVKY implements kU5nbXLeJYDx {
   public final Matrix4f matrix;
   public final float fixedWidth;
   public final float fixedHeight;

   public uaoiPQ3YqaiWkDVKY(Matrix4f var1, float var2, float var3) {
      this.matrix = var1;
      this.fixedWidth = var2;
      this.fixedHeight = var3;
   }

   @Override
   public hYvHIE8xmwDZ project(float var1, float var2) {
      float var3 = this.matrix.m00() * var1 + this.matrix.m10() * var2 + this.matrix.m30();
      float var4 = this.matrix.m01() * var1 + this.matrix.m11() * var2 + this.matrix.m31();
      float var5 = this.matrix.m03() * var1 + this.matrix.m13() * var2 + this.matrix.m33();
      if (var5 <= 0.05F) {
         return null;
      }

      float var6 = 1.0F / var5;
      float var7 = var3 * var6;
      float var8 = var4 * var6;
      return new hYvHIE8xmwDZ((var7 * 0.5F + 0.5F) * this.fixedWidth, (1.0F - (var8 * 0.5F + 0.5F)) * this.fixedHeight);
   }
}
