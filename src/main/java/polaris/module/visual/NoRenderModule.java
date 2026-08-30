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


import net.minecraft.block.BushBlock;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.CropBlock;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.block.FlowerBlock;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.MushroomPlantBlock;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.ShortPlantBlock;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.block.AbstractPlantBlock;

@SRt3sbY
@VaQXV
public class NoRenderModule extends Module {
   public boolean plantsReloadState;
   public static NoRenderModule instance;
   private final BooleanSetting elements = this.register(
      new BooleanSetting(
         "Elements",
         "Render elements to hide.",
         new String[]{
            "Fire",
            "Lava",
            "Hit Particles",
            "Bad Effects",
            "Block Overlay",
            "Plants",
            "Sky Background",
            "Fog",
            "Darkness",
            "Damage",
            "Nausea",
            "Scoreboard",
            "Bossbar",
            "Wither Hearts",
            "Totem Animation",
            "No Glow"
         },
         "Fire",
         "Bad Effects",
         "Block Overlay",
         "Darkness",
         "Damage",
         "Nausea",
         "Wither Hearts",
         "Totem Animation"
      )
   );

   public NoRenderModule() {
      super(
         "No Render",
         "Hides selected visual effects.",
         Category.VISUAL
      );
      instance = this;
   }

   @Override
   public void onTick(MinecraftClient var1) {
      boolean var2 = this.shouldHidePlants();
      if (var2 != this.plantsReloadState) {
         this.plantsReloadState = var2;
         this.SS3KFkkkGeH();
      }
   }

   public static boolean isActive(String var0) {
      return instance != null && instance.isEnabled() && instance.elements.isSelected(var0);
   }

   public boolean shouldHideSkyBackground() {
      return this.isEnabled() && this.elements.isSelected("Sky Background");
   }

   @Override
   public void onEnable() {
      this.plantsReloadState = this.shouldHidePlants();
      if (this.plantsReloadState) {
         this.SS3KFkkkGeH();
      }
   }

   public static NoRenderModule getInstance() {
      return instance;
   }

   @Override
   public void onDisable() {
      boolean var1 = this.plantsReloadState;
      this.plantsReloadState = false;
      if (var1) {
         this.SS3KFkkkGeH();
      }
   }

   public boolean isPlantState(BlockState var1) {
      return var1 == null
         ? false
         : var1.getBlock() instanceof PlantBlock
            || var1.getBlock() instanceof BushBlock
            || var1.getBlock() instanceof AbstractPlantBlock
            || var1.getBlock() instanceof CropBlock
            || var1.getBlock() instanceof SaplingBlock
            || var1.getBlock() instanceof MushroomPlantBlock
            || var1.getBlock() instanceof SweetBerryBushBlock
            || var1.getBlock() instanceof ShortPlantBlock
            || var1.getBlock() instanceof TallPlantBlock
            || var1.getBlock() instanceof FlowerBlock
            || var1.getBlock() instanceof FlowerPotBlock
            || var1.isIn(BlockTags.FLOWERS)
            || var1.isIn(BlockTags.SAPLINGS);
   }

   public boolean shouldHidePlants() {
      return this.isEnabled() && this.elements.isSelected("Plants");
   }

   public boolean shouldHideHitParticles() {
      return this.isEnabled() && this.elements.isSelected("Hit Particles");
   }

   public void SS3KFkkkGeH() {
      if (mc.world != null && mc.worldRenderer != null) {
         mc.worldRenderer.reload();
      }
   }

   public static boolean shouldHideGlow() {
      return instance != null && instance.isEnabled() && instance.elements.isSelected("No Glow");
   }
}
