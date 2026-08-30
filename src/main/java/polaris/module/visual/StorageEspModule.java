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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap.Type;

@dtp3NYrM8Z
@nGBvL
@VaQXV
public final class StorageEspModule extends Module {
   public static StorageEspModule instance;
   private final Map<BlockPos, BlockState> renderBlocks;
   private static final String[] TARGETS = new String[]{
      "Chests",
      "Ender Chests",
      "Trapped Chests",
      "Shulkers",
      "Barrels",
      "Furnaces",
      "Blast Furnaces",
      "Smokers",
      "Hoppers",
      "Villagers"
   };
   private final BooleanSetting targets = this.register(
      new BooleanSetting(
         "Targets",
         "What to highlight.",
         TARGETS,
         "Chests",
         "Ender Chests",
         "Trapped Chests",
         "Shulkers",
         "Barrels",
         "Furnaces",
         "Blast Furnaces",
         "Smokers",
         "Hoppers",
         "Villagers"
      )
   );
   public final Set<String> blockIds;
   public final ListSetting villagerColor;
   public final StringSetting range;
   public final ModeSetting fill;
   public int checkCounter;
   public long lastScanTime;
   private final ListSetting storageColor = this.register(
      new ListSetting(
         "Storage Color", "Color for containers.", new Color(255, 200, 80, 140)
      )
   );

   public StorageEspModule() {
      super(
         "Storage ESP",
         "Highlights storages and villagers.",
         Category.VISUAL
      );
      this.villagerColor = this.register(
         new ListSetting(
            "Villager Color",
            "Color for villagers.",
            new Color(90, 220, 120, 150)
         )
      );
      this.range = this.register(
         new StringSetting("Range", "Search radius.", 48.0, 8.0, 128.0, 1.0)
      );
      this.fill = this.register(new ModeSetting("Fill", "Fill boxes.", true));
      this.renderBlocks = new HashMap<>();
      this.blockIds = new HashSet<>();
      instance = this;
      this.QXsJnFj();
      this.targets.addListener((var1, var2, var3) -> this.QXsJnFj());
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1 != null && var1.world != null && var1.player != null) {
         if (this.blockIds.isEmpty() && !this.targets.isSelected("Villagers")) {
            this.renderBlocks.clear();
         } else {
            BlockPos var2 = var1.player.getBlockPos();
            long var3 = System.nanoTime() / 1000000L;
            if (var3 - this.lastScanTime >= 2000L) {
               this.UHJtuT(var2, 2, 48, true);
               this.lastScanTime = var3;
               this.checkCounter = 0;
            }

            if (this.checkCounter % 5 == 0) {
               this.UHJtuT(var2, 1, 24, false);
            }

            if (this.checkCounter % 60 == 0) {
               this.renderBlocks.entrySet().removeIf(var2x -> {
                  Block var3x = var1.world.getBlockState(var2x.getKey()).getBlock();
                  return !this.blockIds.contains(Registries.BLOCK.getId(var3x).toString());
               });
            }

            this.checkCounter++;
         }
      } else {
         this.renderBlocks.clear();
      }
   }

   public static String eMbJtixTBUsK(Block var0) {
      return Registries.BLOCK.getId(var0).toString();
   }

   public void UHJtuT(BlockPos var1, int var2, int var3, boolean var4) {
      if (mc.world != null && mc.player != null && !this.blockIds.isEmpty()) {
         if (var4) {
            this.renderBlocks.clear();
         }

         double var5 = (double)this.range.getFloat() * this.range.getFloat();
         int var7 = mc.world.getBottomY();
         Mutable var8 = new Mutable();

         for (int var9 = -var2; var9 <= var2; var9++) {
            for (int var10 = -var2; var10 <= var2; var10++) {
               int var11 = (var1.getX() >> 4) + var9;
               int var12 = (var1.getZ() >> 4) + var10;
               if (mc.world.getChunkManager().isChunkLoaded(var11, var12)) {
                  WorldChunk var13 = mc.world.getChunkManager().getWorldChunk(var11, var12);
                  if (var13 != null) {
                     int var14 = var13.getPos().x << 4;
                     int var15 = var13.getPos().z << 4;

                     for (int var16 = 0; var16 < 16; var16++) {
                        for (int var17 = 0; var17 < 16; var17++) {
                           int var18 = var14 + var16;
                           int var19 = var15 + var17;
                           int var20 = Math.max(var7, var1.getY() - var3);
                           int var21 = Math.min(mc.world.getTopY(Type.WORLD_SURFACE, var18, var19), var1.getY() + var3);

                           for (int var22 = var20; var22 <= var21; var22++) {
                              var8.set(var18, var22, var19);
                              if (!(mc.player.squaredDistanceTo(var18 + 0.5, var22 + 0.5, var19 + 0.5) > var5)) {
                                 BlockState var23 = mc.world.getBlockState(var8);
                                 String var24 = Registries.BLOCK.getId(var23.getBlock()).toString();
                                 if (this.blockIds.contains(var24) && !this.renderBlocks.containsKey(var8)) {
                                    this.renderBlocks.put(var8.toImmutable(), var23);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         if (var4) {
            this.renderBlocks.clear();
         }
      }
   }

   @Override
   public void onEnable() {
      this.QXsJnFj();
      this.renderBlocks.clear();
      this.lastScanTime = 0L;
      this.checkCounter = 0;
   }

   @F2Bz9ynN4nZas
   public void R4R4tgUzrBa(eCxp6c9nLhwvCfxAZ var1) {
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         int var2 = this.storageColor.getValue().getRGB();

         for (java.util.Map.Entry var4 : ((java.util.Map<?,?>)this.renderBlocks).entrySet()) {
            BlockPos var5 = (BlockPos)var4.getKey();
            BlockState var6 = (BlockState)var4.getValue();
            VoxelShape var7 = var6.getOutlineShape(mc.world, var5);
            if (var7.isEmpty()) {
               var7 = var6.getCollisionShape(mc.world, var5);
            }

            if (!var7.isEmpty() && var7 != VoxelShapes.fullCube()) {
               U40czXlVcs.drawShapeAlternative(var5, var7, var2, 1.0F, true, false);
               U40czXlVcs.drawShapeOverlay(var5, var7, var2, 1.25F);
            } else {
               Box var8 = new Box(var5);
               U40czXlVcs.drawBox(var8, var2, 1.0F, true, this.fill.getValue(), false);
               U40czXlVcs.drawBoxOverlay(var8, var2, 1.25F);
            }
         }

         if (this.targets.isSelected("Villagers")) {
            int var11 = this.villagerColor.getValue().getRGB();
            double var12 = this.range.getFloat();
            double var13 = var12 * var12;

            for (MerchantEntity var9 : mc.world.getNonSpectatingEntities(MerchantEntity.class, mc.player.getBoundingBox().expand(var12))) {
               if (var9 != null && var9.isAlive() && !(mc.player.squaredDistanceTo(var9) > var13)) {
                  Box var10 = var9.getBoundingBox().expand(0.05);
                  U40czXlVcs.drawBox(var10, var11, 1.0F, true, this.fill.getValue(), false);
                  U40czXlVcs.drawBoxOverlay(var10, var11, 1.2F);
               }
            }
         }
      }
   }

   public void QXsJnFj() {
      this.blockIds.clear();
      if (this.targets.isSelected("Chests")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.CHEST));
      }

      if (this.targets.isSelected("Ender Chests")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.ENDER_CHEST));
      }

      if (this.targets.isSelected("Trapped Chests")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.TRAPPED_CHEST));
      }

      if (this.targets.isSelected("Barrels")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.BARREL));
      }

      if (this.targets.isSelected("Furnaces")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.FURNACE));
      }

      if (this.targets.isSelected("Blast Furnaces")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.BLAST_FURNACE));
      }

      if (this.targets.isSelected("Smokers")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.SMOKER));
      }

      if (this.targets.isSelected("Hoppers")) {
         this.blockIds.add(eMbJtixTBUsK(Blocks.HOPPER));
      }

      if (this.targets.isSelected("Shulkers")) {
         Registries.BLOCK.forEach(var1 -> {
            String var2 = Registries.BLOCK.getId(var1).getPath();
            if (var2.endsWith("shulker_box")) {
               this.blockIds.add(Registries.BLOCK.getId(var1).toString());
            }
         });
      }
   }

   @Override
   public void onDisable() {
      this.renderBlocks.clear();
   }

   public static StorageEspModule getInstance() {
      return instance;
   }
}
