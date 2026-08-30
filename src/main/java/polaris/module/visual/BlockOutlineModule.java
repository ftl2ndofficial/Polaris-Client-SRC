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


import java.awt.Color;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;

@dtp3NYrM8Z
public final class BlockOutlineModule extends Module {
   public final ModeSetting customColor;
   private final StringSetting opacity = this.register(
      new StringSetting("Opacity", "Outline shader opacity.", 0.85, 0.1, 1.0, 0.05)
   );
   public final ListSetting tintColor;
   public final StringSetting tintAmount;
   public final StringSetting inflate;
   private final StringSetting speed = this.register(
      new StringSetting("Speed", "Shader animation speed.", 1.0, 0.0, 5.0, 0.1)
   );
   public static BlockOutlineModule instance;

   public BlockOutlineModule() {
      super(
         "Block Outline",
         "Draws a shader-powered outline on the targeted block.",
         Category.VISUAL
      );
      this.inflate = this.register(
         new StringSetting(
            "Inflate", "How much to expand the outline.", 0.01, 0.0, 0.1, 0.005
         )
      );
      this.customColor = this.register(
         new ModeSetting(
            "Custom Color", "Tint the shader with a custom color.", false
         )
      );
      this.tintColor = this.register(
         new ListSetting("Color", "Outline tint color.", new Color(64, 224, 208, 255))
      );
      this.tintAmount = this.register(
         new StringSetting(
            "Tint Amount",
            "How strongly the tint replaces the original palette.",
            1.0,
            0.0,
            1.0,
            0.05
         )
      );
      this.tintColor.visibleWhen(this.customColor::getValue);
      this.tintAmount.visibleWhen(this.customColor::getValue);
      instance = this;
   }

   public static BlockOutlineModule getInstance() {
      return instance;
   }

   public boolean isActive() {
      return instance != null && instance.isEnabled();
   }

   @F2Bz9ynN4nZas
   public void TXOIf7PAI(eCxp6c9nLhwvCfxAZ var1) {
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         HitResult var2 = mc.crosshairTarget;
         if (var2 instanceof BlockHitResult var3 && var2.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
            BlockPos var4 = var3.getBlockPos();
            BlockState var5 = mc.world.getBlockState(var4);
            if (!var5.isAir()) {
               VoxelShape var6 = var5.getOutlineShape(mc.world, var4);
               if (!var6.isEmpty()) {
                  float var7 = this.inflate.getFloat();
                  List var8 = var6.getBoundingBoxes();
                  SR6rsMZhryt.begin();

                  for (Box var10 : (java.util.List<Box>)(java.util.List<?>)var8) {
                     Box var11 = var10.offset(var4.getX(), var4.getY(), var4.getZ()).expand(var7);
                     SR6rsMZhryt.box(var11);
                  }

                  float var12 = this.customColor.getValue() ? this.tintAmount.getFloat() : 0.0F;
                  SR6rsMZhryt.end(this.opacity.getFloat(), this.speed.getFloat(), this.tintColor.getValue().getRGB(), var12);
               }
            }
         }
      }
   }
}
