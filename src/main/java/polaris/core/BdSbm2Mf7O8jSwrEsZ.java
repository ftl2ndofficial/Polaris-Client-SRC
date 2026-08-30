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
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;

@Ml5nP
public final class BdSbm2Mf7O8jSwrEsZ {
   public final List<HpDtiqlfpGdGV> particles = new ArrayList<>();

   public void clear() {
      this.particles.clear();
   }

   public void render(float var1) {
      if (!this.particles.isEmpty()) {
         xgx4sJ2AaVFMtbjRZ.setMatrices(U40czXlVcs.lastProjMat, U40czXlVcs.lastModMat);
         xgx4sJ2AaVFMtbjRZ.begin();

         for (HpDtiqlfpGdGV var3 : this.particles) {
            double var4 = var3.gjEtAhIh(var1);
            double var6 = var3.D3zHROq5v(var1);
            double var8 = var3.c0ANEBI(var1);
            int var10 = var3.vRTbfH();
            xgx4sJ2AaVFMtbjRZ.glow(var4, var6, var8, var3.KRTQEjFJkk(), var10, var3.hDsuyOq() * 0.38F, 0.92F);
            xgx4sJ2AaVFMtbjRZ.core(var4, var6, var8, var3.KRTQEjFJkk() * 0.22F, var10, var3.hDsuyOq() * 0.9F);
         }

         xgx4sJ2AaVFMtbjRZ.end();
      }
   }

   public void tick() {
      if (!this.particles.isEmpty()) {
         Iterator var1 = this.particles.iterator();

         while (var1.hasNext()) {
            HpDtiqlfpGdGV var2 = (HpDtiqlfpGdGV)var1.next();
            if (var2.ZVuyk4B8Ycc()) {
               var1.remove();
            }
         }
      }
   }

   public void spawnBurst(Vec3d var1, int var2, int var3, float var4, int var5, float var6) {
      if (var1 != null) {
         int var7 = Math.max(1, var2);
         float var8 = var7 / 50.0F;
         float var9 = var4 / var8 * 1.12F;
         float var10 = var4 / var8 * 0.31F;

         for (int var11 = 0; var11 < var5; var11++) {
            int var12 = Math.max(1, lg2iJxzWMkOQ8.getRandom(var2, var3));
            this.particles.add(new HpDtiqlfpGdGV(var1, var12, var9, var10, var6));
         }
      }
   }
}
