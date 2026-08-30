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


import java.util.Arrays;
import net.minecraft.client.gui.DrawContext;

@dtp3NYrM8Z
@SRt3sbY
@Ml5nP
public class eha1DUGJERJ {
   public float x;
   public float y;
   public float size;
   public float thickness;
   public float degree;
   public float rotation;
   public int[] colors;

   public eha1DUGJERJ(float x, float y, float size, float thickness, float degree, float rotation, int[] colors) {
      this.x = x;
      this.y = y;
      this.size = size;
      this.thickness = thickness;
      this.degree = degree;
      this.rotation = rotation;
      this.colors = colors;
   }
   public eha1DUGJERJ() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public float thickness() { return this.thickness; }
   public float degree() { return this.degree; }
   public float rotation() { return this.rotation; }
   public int[] colors() { return this.colors; }

   

   public eha1DUGJERJ(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this(var1, var2, var3, var4, var5, var6, new int[]{var7});
   }

   public boolean BXWwGm() {
      for (int var4 : this.colors) {
         if (var4 >>> 24 != 0) {
            return true;
         }
      }

      return false;
   }

   public boolean visible() {
      return this.size > 0.0F && this.thickness > 0.0F && this.degree > 0.0F && this.BXWwGm();
   }

   public void render(DrawContext var1) {
      d1Vwc9idovsWJcKuBk.getInstance().draw(var1, this);
   }

   private static int[] JImtt5O(int[] var0) {
      if (var0 != null && var0.length != 0) {
         if (var0.length == 1) {
            int var3 = var0[0];
            int[] var4 = new int[9];
            Arrays.fill(var4, var3);
            return var4;
         }

         int[] var1 = new int[9];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var2 < var0.length ? var0[var2] : var0[var0.length - 1];
         }

         return var1;
      } else {
         return new int[9];
      }
   }
}
