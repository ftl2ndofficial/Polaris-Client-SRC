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


import net.minecraft.client.gui.DrawContext;

@VaQXV
@Ml5nP
@dtp3NYrM8Z
public class CLEwIgl3PLJr {
   public float x;
   public float y;
   public float width;
   public float height;
   public float radiusTopLeft;
   public float radiusTopRight;
   public float radiusBottomRight;
   public float radiusBottomLeft;
   public int color;
   public float globalAlpha;
   public float fresnelPower;
   public int fresnelColor;
   public float baseAlpha;
   public boolean fresnelInvert;
   public float fresnelMix;
   public float distortStrength;
   public float squirt;
   public float z;

   public CLEwIgl3PLJr(float x, float y, float width, float height, float radiusTopLeft, float radiusTopRight, float radiusBottomRight, float radiusBottomLeft, int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
      this.radiusTopLeft = radiusTopLeft;
      this.radiusTopRight = radiusTopRight;
      this.radiusBottomRight = radiusBottomRight;
      this.radiusBottomLeft = radiusBottomLeft;
      this.color = color;
      this.globalAlpha = globalAlpha;
      this.fresnelPower = fresnelPower;
      this.fresnelColor = fresnelColor;
      this.baseAlpha = baseAlpha;
      this.fresnelInvert = fresnelInvert;
      this.fresnelMix = fresnelMix;
      this.distortStrength = distortStrength;
      this.squirt = squirt;
      this.z = z;
   }
   public CLEwIgl3PLJr() {}

   public float x() { return this.x; }
   public float y() { return this.y; }
   public float width() { return this.width; }
   public float height() { return this.height; }
   public float radiusTopLeft() { return this.radiusTopLeft; }
   public float radiusTopRight() { return this.radiusTopRight; }
   public float radiusBottomRight() { return this.radiusBottomRight; }
   public float radiusBottomLeft() { return this.radiusBottomLeft; }
   public int color() { return this.color; }
   public float globalAlpha() { return this.globalAlpha; }
   public float fresnelPower() { return this.fresnelPower; }
   public int fresnelColor() { return this.fresnelColor; }
   public float baseAlpha() { return this.baseAlpha; }
   public boolean fresnelInvert() { return this.fresnelInvert; }
   public float fresnelMix() { return this.fresnelMix; }
   public float distortStrength() { return this.distortStrength; }
   public float squirt() { return this.squirt; }
   public float z() { return this.z; }

   public CLEwIgl3PLJr(
      float var1,
      float var2,
      float var3,
      float var4,
      float[] var5,
      int var6,
      float var7,
      float var8,
      int var9,
      float var10,
      boolean var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         cpmmkYYFRFL(var5, 0),
         cpmmkYYFRFL(var5, 1),
         cpmmkYYFRFL(var5, 2),
         cpmmkYYFRFL(var5, 3),
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15
      );
   }

   public boolean visible() {
      return this.width > 0.0F && this.height > 0.0F && this.globalAlpha > 0.0F && (this.baseAlpha > 0.0F || this.fresnelColor >>> 24 != 0);
   }

   public static float cpmmkYYFRFL(float[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0.0F;
   }

   public void render(DrawContext var1) {
      nMLdqTOGAvMdW.getInstance().draw(var1, this);
   }
}
