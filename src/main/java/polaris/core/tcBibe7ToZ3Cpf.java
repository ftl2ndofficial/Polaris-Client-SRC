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


import net.minecraft.util.math.MathHelper;

@VaQXV
public final class tcBibe7ToZ3Cpf {
   public long lastSeenMillis;
   public boolean screenInitialized;
   public boolean initialized;
   public int displayDistance;
   public float distanceSlotWidth;
   public float screenY;
   public long lastScreenUpdateMillis;
   public float screenX;

   public tcBibe7ToZ3Cpf() {
   }

   public Wzxsu34DH5oSJ s4FcztWuwuYA(float var1, float var2, long var3, gKfXvnWjwq var5) {
      if (this.screenInitialized && Float.isFinite(this.screenX) && Float.isFinite(this.screenY)) {
         long var6 = Math.max(0L, var3 - this.lastScreenUpdateMillis);
         float var8 = var1 - this.screenX;
         float var9 = var2 - this.screenY;
         float var10 = MathHelper.sqrt(var8 * var8 + var9 * var9);
         if (var6 <= var5.screenResyncMillis && !(var10 >= var5.screenSnapDistance)) {
            this.lastScreenUpdateMillis = var3;
            double var11 = Math.min(var6 / 1000.0, 0.08);
            float var13 = (float)(1.0 - Math.exp(-Math.max(1.0, var5.screenSmoothingSpeed) * var11));
            this.screenX += var8 * var13;
            this.screenY += var9 * var13;
            return new Wzxsu34DH5oSJ(this.screenX, this.screenY);
         } else {
            return this.Ygb7xEQQddY(var1, var2, var3);
         }
      } else {
         return this.Ygb7xEQQddY(var1, var2, var3);
      }
   }

   public Wzxsu34DH5oSJ Ygb7xEQQddY(float var1, float var2, long var3) {
      this.screenInitialized = true;
      this.screenX = var1;
      this.screenY = var2;
      this.lastScreenUpdateMillis = var3;
      return new Wzxsu34DH5oSJ(this.screenX, this.screenY);
   }

   public float EtwJJxYx0(float var1) {
      this.distanceSlotWidth = Math.max(this.distanceSlotWidth, var1);
      return this.distanceSlotWidth;
   }

   public int MDcpppTUM(double var1, long var3, gKfXvnWjwq var5) {
      this.lastSeenMillis = var3;
      int var6 = Math.max(0, (int)Math.floor(var1));
      if (!this.initialized) {
         this.initialized = true;
         this.displayDistance = var6;
         return var6;
      }

      if (Math.abs(var6 - this.displayDistance) >= var5.distanceSnapBlocks) {
         this.displayDistance = var6;
      } else if (var6 > this.displayDistance && var1 >= this.displayDistance + 1.0 + var5.distanceHysteresis) {
         this.displayDistance = var6;
      } else if (var6 < this.displayDistance && var1 <= this.displayDistance - var5.distanceHysteresis) {
         this.displayDistance = var6;
      }

      return this.displayDistance;
   }
}
