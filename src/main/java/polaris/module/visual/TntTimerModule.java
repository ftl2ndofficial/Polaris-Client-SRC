package polaris.module.visual;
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


import java.util.Locale;
import net.minecraft.entity.Entity;
import net.minecraft.entity.TntEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@dtp3NYrM8Z
@nGBvL
@SRt3sbY
@esYAbDw
@VaQXV
public final class TntTimerModule extends Module {
   public TntTimerModule() {
      super(
         "TNT Timer",
         "Shows TNT fuse time and estimated damage.",
         Category.VISUAL
      );
   }

   @F2Bz9ynN4nZas
   public void tiDiAKKzNYYd(Render3DEvent var1) {
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME || var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY) {
            TbqiMNfauA var2 = cbVtGwBSrmoK0pSjvo.createProjectionContext(mc, var1.getPartialTicks());
            if (var2 != null) {
               for (Entity var4 : mc.world.getEntities()) {
                  if (var4 instanceof TntEntity var5) {
                     float var6 = var5.getFuse() / 20.0F;
                     String var7 = String.format(Locale.US, "%.1f сек", var6);
                     Vec3d var8 = var5.getLerpedPos(var1.getPartialTicks()).add(0.0, var5.getHeight() + 0.45, 0.0);
                     j3vDeeXg4AL8wrx var9 = cbVtGwBSrmoK0pSjvo.projectWorldToScreenSpace(var8, var2);
                     if (var9 != null) {
                        float var10 = (float)var9.x;
                        float var11 = (float)var9.y;
                        double var12 = this.BSa7HIaSGS(var5);
                        boolean var14 = var12 > 0.0 && mc.player.getHealth() + mc.player.getAbsorptionAmount() < var12;
                        float var15 = 8.0F;
                        float var16 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var7, var15);
                        float var17 = 4.0F;
                        float var18 = 11.0F;
                        float var19 = var12 > 0.0 ? 12.0F : 0.0F;
                        GuiRenderUtil.rect(
                           var10 - var16 * 0.5F - var17, var11 - var19 - 1.5F, var16 + var17 * 2.0F, var18, 3.0F, ColorUtil.rgba(14, 17, 21, 200)
                        );
                        GuiRenderUtil.text(FontFamily.SEMIBOLD, var7, var10 - var16 * 0.5F, var11 - var19, var15, ColorUtil.rgba(240, 242, 248, 255));
                        if (var12 > 0.0) {
                           String var20 = var14 ? "Смертельно!" : (int)var12 + " урона";
                           float var21 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var20, var15);
                           int var22 = var14 ? ColorUtil.rgba(180, 40, 40, 210) : ColorUtil.rgba(14, 17, 21, 200);
                           int var23 = var14 ? ColorUtil.rgba(255, 255, 255, 255) : ColorUtil.rgba(235, 237, 242, 255);
                           GuiRenderUtil.rect(var10 - var21 * 0.5F - var17, var11 + 2.5F, var21 + var17 * 2.0F, var18, 3.0F, var22);
                           GuiRenderUtil.text(FontFamily.SEMIBOLD, var20, var10 - var21 * 0.5F, var11 + 4.0F, var15, var23);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public double BSa7HIaSGS(TntEntity var1) {
      float var2 = 4.0F;
      Vec3d var3 = var1.getEntityPos();
      double var4 = Math.sqrt(mc.player.squaredDistanceTo(var3));
      if (var4 >= var2 * 2.0) {
         return 0.0;
      }

      boolean var6 = mc.world
            .raycast(new RaycastContext(var3, mc.player.getEyePos(), ShapeType.COLLIDER, FluidHandling.NONE, mc.player))
            .getType()
         != net.minecraft.util.hit.HitResult.Type.MISS;
      double var7 = var6 ? 0.35 : 1.0;
      double var9 = (1.0 - var4 / (var2 * 2.0)) * var7;
      return var9 <= 0.0 ? 0.0 : (int)((var9 * var9 + var9) / 2.0 * 7.0 * var2 + 1.0);
   }
}
