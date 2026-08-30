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


import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

@esYAbDw
@nGBvL
@dtp3NYrM8Z
public final class dUaKMDTkmwPIK6ONB extends Module {
   public final StringSetting blur;
   public final StringSetting noise = this.register(new StringSetting("Noise", "", 5.0, 1.0, 10.0, 1.0));
   public final List<NA4AdbE9dkvBuIjKqy> toruses;
   public final StringSetting size;
   public final StringSetting reflect = this.register(new StringSetting("Reflect", "", 100.0, 50.0, 100.0, 5.0));

   public dUaKMDTkmwPIK6ONB() {
      super("HitTorus", "", Category.VISUAL);
      this.blur = this.register(new StringSetting("Blur", "", 0.0, 0.0, 10.0, 1.0));
      this.size = this.register(new StringSetting("Size", "", 0.5, 0.5, 1.5, 0.1));
      this.toruses = new ArrayList<>();
   }

   @F2Bz9ynN4nZas
   public void t7CQZrqv(eCxp6c9nLhwvCfxAZ var1) {
      if (this.isEnabled() && mc.player != null && mc.world != null) {
         long var2 = System.currentTimeMillis();
         this.toruses.removeIf(var2x -> var2x.shouldRemove(var2));
         if (!this.toruses.isEmpty()) {
            float var4 = this.size.getFloat();
            float var5 = this.noise.getFloat();
            float var6 = this.reflect.getFloat();
            float var7 = this.blur.getFloat() * 5.0F;
            GBX6FjzYhfiCLDV.setMatrices(U40czXlVcs.lastProjMat, U40czXlVcs.lastModMat);
            GBX6FjzYhfiCLDV.begin();

            for (NA4AdbE9dkvBuIjKqy var9 : this.toruses) {
               float var10 = var9.sizing(var2);
               float var11 = var10 * var4;
               float var12 = (var4 - var10 * var4) * var11;
               float var13 = var10 * var11;
               GBX6FjzYhfiCLDV.renderRockstar(var9.pos, var9.yaw, var9.pitch, var13, Math.max(0.0F, var12), var5, var6, var7);
            }

            GBX6FjzYhfiCLDV.end();
         }
      }
   }

   @Override
   public void onDisable() {
      this.toruses.clear();
   }

   @F2Bz9ynN4nZas
   public void nAVhAFi(yWEoGzoRQFHKL5 var1) {
      if (mc.player != null) {
         Entity var2 = var1.getTarget();
         if (var2 instanceof LivingEntity && var2 != mc.player) {
            Vec3d var3 = var2.getBoundingBox().getCenter();
            this.toruses.add(new NA4AdbE9dkvBuIjKqy(this, var3));
         }
      }
   }
}
