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


import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;

@nGBvL
public class y1bvkiAcJZN4HW extends wTtMjzFDowzSrcf {
   public float switchHeight;
   public final ModeSetting setting;
   public boolean enabled;
   public final zxqxHGXdTV toggleAnimation = new zxqxHGXdTV();
   public float switchY;
   public float switchWidth;
   public float switchX;

   public y1bvkiAcJZN4HW(ModeSetting var1) {
      super(var1.getName());
      this.setting = var1;
      this.enabled = var1.getValue();
      this.toggleAnimation.set(this.enabled ? 1.0 : 0.0);
   }

   public void jKFEQgu(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      GuiRenderUtil.glass(
         var1,
         var2,
         var3,
         var4,
         var5,
         this.color(255, 255, 255, 72, var6),
         0.64F * var6,
         42.0F,
         this.color(255, 255, 255, 150, var6),
         0.16F * var6,
         true,
         0.22F,
         0.003F,
         1.0F,
         0.0F
      );
      GuiRenderUtil.glassOutline(
         var1,
         var2,
         var3,
         var4,
         var5,
         0.9F,
         this.color(255, 255, 255, 176, var6),
         1.0F,
         35.0F,
         this.color(168, 168, 174, 118, var6),
         0.42F * var6,
         false,
         0.45F,
         0.0015F,
         1.0F,
         0.0F
      );
   }

   @Override
   public void renderControl(DrawContext var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.enabled = this.setting.getValue();
      this.switchWidth = 22.0F * var6;
      this.switchHeight = 12.0F * var6;
      this.switchX = var2 + var4 - this.switchWidth - 6.0F * var6;
      this.switchY = var3 + 6.0F * var6;
      this.toggleAnimation.run(this.enabled ? 1.0 : 0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT, true);
      this.toggleAnimation.update();
      float var8 = this.toggleAnimation.get();
      float var9 = this.switchX + (2.0F + 10.0F * var8) * var6;
      this.jKFEQgu(this.switchX, this.switchY, this.switchWidth, this.switchHeight, 5.0F * var6, var7, var8);
      GuiRenderUtil.rect(var9, this.switchY + 2.0F * var6, 8.0F * var6, 8.0F * var6, 3.0F * var6, this.color(255, 255, 255, 245, var7));
      float var10 = 15.0F;
      this.renderGuiIcon("T", var2 + 3.5F * var6, this.switchY - 4.0F * var6, var10, var6);
      this.renderOptionLabel(var1, "boolean", var2 + 15.5F * var6, this.switchY + 1.0F * var6, 7.2F, this.switchX - 4.0F * var6, var3, var5);
   }

   @Override
   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() != 0) {
         return false;
      } else if (this.hovered(
         var1.x(),
         var1.y(),
         this.switchX - 2.0F * this.scale,
         this.switchY - 2.0F * this.scale,
         this.switchWidth + 4.0F * this.scale,
         this.switchHeight + 4.0F * this.scale
      )) {
         this.enabled = !this.enabled;
         this.setting.setValue(this.enabled);
         this.toggleAnimation.run(this.enabled ? 1.0 : 0.0, 0.18, iWqUxwe7xRJ2JQOd.CUBIC_OUT);
         return true;
      } else {
         return false;
      }
   }
}
