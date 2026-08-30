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
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.text.Text;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap.Type;

@dtp3NYrM8Z
@nGBvL
@Ml5nP
@SRt3sbY
public final class BlockEspModule extends Module {
   public final Set<BlockPos> notifiedBlocks;
   private final ListSetting color = this.register(
      new ListSetting("Color", "Block highlight color.", new Color(127, 242, 255, 136))
   );
   private final StringSetting range = this.register(
      new StringSetting("Range", "Search radius for blocks.", 32.0, 1.0, 128.0, 1.0)
   );
   public int checkCounter;
   private final Map<BlockPos, BlockState> renderBlocks;
   public final Set<String> blocksToHighlight;
   public static BlockEspModule instance;
   private final ModeSetting notifyInChat = this.register(
      new ModeSetting("Notify", "Show found blocks in chat.", false)
   );
   public long lastScanTime;

   public BlockEspModule() {
      super(
         "Block ESP",
         "Highlights selected blocks in the world.",
         Category.VISUAL
      );
      this.blocksToHighlight = new CopyOnWriteArraySet<>();
      this.renderBlocks = new HashMap<>();
      this.notifiedBlocks = new CopyOnWriteArraySet<>();
      instance = this;
   }

   @Override
   public void onEnable() {
      this.blocksToHighlight.clear();
      this.blocksToHighlight.addAll(PmyhmRjZOUfhNuJl.getInstance().getBlocks());
      this.renderBlocks.clear();
      this.notifiedBlocks.clear();
      this.lastScanTime = 0L;
      this.checkCounter = 0;
   }

   @Override
   public void onDisable() {
      this.renderBlocks.clear();
      this.notifiedBlocks.clear();
   }

   public void epbpnhZsqPWS(BlockPos var1, int var2, int var3, boolean var4) {
      if (mc.world != null && mc.player != null) {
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
                              double var23 = mc.player.squaredDistanceTo(var18 + 0.5, var22 + 0.5, var19 + 0.5);
                              if (!(var23 > var5)) {
                                 BlockState var25 = mc.world.getBlockState(var8);
                                 String var26 = Registries.BLOCK.getId(var25.getBlock()).toString();
                                 if (this.blocksToHighlight.contains(var26) && !this.renderBlocks.containsKey(var8)) {
                                    BlockPos var27 = var8.toImmutable();
                                    this.renderBlocks.put(var27, var25);
                                    if (this.notifyInChat.getValue() && !this.notifiedBlocks.contains(var8)) {
                                       this.UPoSetrPzIv(var27, var26);
                                       this.notifiedBlocks.add(var27);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void I9hsSSBq(int var1) {
      for (java.util.Map.Entry var3 : ((java.util.Map<?,?>)this.renderBlocks).entrySet()) {
         BlockPos var4 = (BlockPos)var3.getKey();
         BlockState var5 = (BlockState)var3.getValue();
         VoxelShape var6 = var5.getOutlineShape(mc.world, var4);
         if (var6.isEmpty()) {
            var6 = var5.getCollisionShape(mc.world, var4);
         }

         if (var6.isEmpty()) {
            Box var7 = new Box(var4);
            U40czXlVcs.drawBox(var7, var1, 1.0F);
            U40czXlVcs.drawBoxOverlay(var7, var1, 1.25F);
         } else if (var6 == VoxelShapes.fullCube()) {
            Box var8 = new Box(var4);
            U40czXlVcs.drawBox(var8, var1, 1.0F);
            U40czXlVcs.drawBoxOverlay(var8, var1, 1.25F);
         } else {
            U40czXlVcs.drawShapeAlternative(var4, var6, var1, 1.0F, true, false);
            U40czXlVcs.drawShapeOverlay(var4, var6, var1, 1.25F);
         }
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1 == null || var1.world == null || var1.player == null) {
         this.renderBlocks.clear();
      } else if (this.blocksToHighlight.isEmpty()) {
         this.renderBlocks.clear();
      } else {
         BlockPos var2 = var1.player.getBlockPos();
         long var3 = System.nanoTime() / 1000000L;
         if (var3 - this.lastScanTime >= 2000L) {
            this.epbpnhZsqPWS(var2, 2, 48, true);
            this.lastScanTime = var3;
            this.checkCounter = 0;
         }

         if (this.checkCounter % 5 == 0) {
            this.epbpnhZsqPWS(var2, 1, 24, false);
         }

         if (this.checkCounter % 60 == 0) {
            this.renderBlocks.entrySet().removeIf(var2x -> {
               BlockPos var3x = var2x.getKey();
               Block var4 = var1.world.getBlockState(var3x).getBlock();
               String var5 = Registries.BLOCK.getId(var4).toString();
               boolean var6 = !this.blocksToHighlight.contains(var5);
               if (var6) {
                  this.notifiedBlocks.remove(var3x);
               }

               return var6;
            });
         }

         this.checkCounter++;
      }
   }

   public static BlockEspModule getInstance() {
      return instance;
   }

   public void UPoSetrPzIv(BlockPos var1, String var2) {
      if (mc.player != null) {
         mc.player
            .sendMessage(
               vgyNmWZgGeCBq.blockesp()
                  .copy()
                  .append(Text.literal(" -> " + var2 + " @ " + var1.getX() + ", " + var1.getY() + ", " + var1.getZ())),
               false
            );
      }
   }

   @F2Bz9ynN4nZas
   public void yaT4tHTy9tjD(eCxp6c9nLhwvCfxAZ var1) {
      if (!this.isEnabled() || mc.world == null || mc.player == null) {
         this.renderBlocks.clear();
      } else if (this.blocksToHighlight.isEmpty()) {
         this.renderBlocks.clear();
      } else {
         this.I9hsSSBq(this.color.getValue().getRGB());
      }
   }

   public Set<String> getBlocksToHighlight() {
      return this.blocksToHighlight;
   }
}
