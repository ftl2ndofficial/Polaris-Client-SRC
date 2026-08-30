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


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.world.chunk.WorldChunk;

@dtp3NYrM8Z
@SRt3sbY
@nGBvL
@Ml5nP
public final class WardenEspModule extends Module {
   public static final int MIN_Y = -60;
   public static final int MAX_X = -1921;
   public static final int MAX_Y = -35;
   public static final int MAX_Z = -1929;
   private final List<H8GtCWUTeMxMrOvJ> timers = new ArrayList<>();
   public static final Pattern TIMER = Pattern.compile("(\\d{2}):(\\d{2})");
   public static final int MIN_Z = -2076;
   public static final int MIN_X = -2070;

   public WardenEspModule() {
      super(
         "Warden ESP",
         "Shows warden-city chests and respawn timers.",
         Category.VISUAL
      );
   }

   @F2Bz9ynN4nZas
   public void kv7Lak5(Render3DEvent var1) {
      if (this.isEnabled() && mc.world != null && mc.player != null && this.eOAHVq()) {
         if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME || var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY) {
            List var2 = this.chests();
            this.EVAmAgdO2rk(var2);
            TbqiMNfauA var3 = cbVtGwBSrmoK0pSjvo.createProjectionContext(mc, var1.getPartialTicks());
            if (var3 != null) {
               for (BlockPos var5 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)var2) {
                  H8GtCWUTeMxMrOvJ var6 = this.IwMeNfbHNgJj(var5);
                  if (var6 != null) {
                     Vec3d var7 = Vec3d.ofCenter(var5).add(0.0, 1.0, 0.0);
                     j3vDeeXg4AL8wrx var8 = cbVtGwBSrmoK0pSjvo.projectWorldToScreenSpace(var7, var3);
                     if (var8 != null) {
                        int var9 = (int)(var6.zVuoSBeVut65() / 1000L);
                        String var10 = String.format(Locale.US, "%02d:%02d", var9 / 60, var9 % 60);
                        float var11 = 8.0F;
                        float var12 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var10, var11);
                        float var13 = (float)var8.x;
                        float var14 = (float)var8.y;
                        GuiRenderUtil.rect(var13 - var12 * 0.5F - 4.0F, var14 - 2.0F, var12 + 8.0F, 12.0F, 3.0F, ColorUtil.rgba(11, 11, 13, 200));
                        GuiRenderUtil.text(FontFamily.SEMIBOLD, var10, var13 - var12 * 0.5F, var14, var11, ColorUtil.rgba(240, 242, 248, 255));
                     }
                  }
               }
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void CIUNqdDBMhY(eCxp6c9nLhwvCfxAZ var1) {
      if (this.isEnabled() && mc.world != null && this.eOAHVq()) {
         int var2 = ColorUtil.rgba(255, 100, 100, 255);

         for (BlockPos var4 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)this.chests()) {
            if (this.IwMeNfbHNgJj(var4) == null) {
               Box var5 = new Box(var4);
               U40czXlVcs.drawBox(var5, var2, 1.0F, true, true, false);
               U40czXlVcs.drawBoxOverlay(var5, var2, 1.25F);
            }
         }
      }
   }

   public long remaining(BlockPos var1) {
      if (mc.world != null && var1 != null) {
         for (Entity var3 : mc.world.getEntities()) {
            if (var3 instanceof ArmorStandEntity var4
               && var4.getBlockPos().getX() == var1.getX()
               && var4.getBlockPos().getZ() == var1.getZ()) {
               Matcher var5 = TIMER.matcher(var4.getName().getString());
               if (var5.find()) {
                  return (Integer.parseInt(var5.group(1)) * 60L + Integer.parseInt(var5.group(2))) * 1000L;
               }
            }
         }

         H8GtCWUTeMxMrOvJ var6 = this.IwMeNfbHNgJj(var1);
         return var6 == null ? -1L : var6.zVuoSBeVut65();
      } else {
         return -1L;
      }
   }

   public static boolean inCity(BlockPos var0) {
      return var0.getY() >= -60
         && var0.getY() <= -35
         && var0.getX() >= -2070
         && var0.getX() <= -1921
         && var0.getZ() >= -2076
         && var0.getZ() <= -1929;
   }

   public static boolean inCity(double var0, double var2) {
      return var0 <= -1921.0 && var0 >= -2070.0 && var2 <= -1929.0 && var2 >= -2076.0;
   }

   public BlockPos RV5pkbKe4LEw(List<BlockPos> var1, BlockPos var2) {
      for (BlockPos var4 : (java.util.Collection<BlockPos>)(java.util.Collection<?>)var1) {
         if (var2.getX() == var4.getX() && var2.getZ() == var4.getZ()) {
            return var4;
         }
      }

      return null;
   }

   public void EVAmAgdO2rk(List<BlockPos> var1) {
      if (mc.world != null) {
         for (Entity var3 : mc.world.getEntities()) {
            if (var3 instanceof ArmorStandEntity var4) {
               Matcher var5 = TIMER.matcher(var4.getName().getString());
               if (var5.find()) {
                  long var6 = (Integer.parseInt(var5.group(1)) * 60L + Integer.parseInt(var5.group(2))) * 1000L;
                  BlockPos var8 = this.RV5pkbKe4LEw(var1, var4.getBlockPos());
                  if (var8 != null) {
                     H8GtCWUTeMxMrOvJ var9 = this.IwMeNfbHNgJj(var8);
                     if (var9 != null) {
                        var9.MiXxTAb(var6);
                     } else {
                        this.timers.add(new H8GtCWUTeMxMrOvJ(var8, var6));
                     }
                  }
               }
            }
         }

         this.timers.removeIf(var0 -> var0.zVuoSBeVut65() <= 0L);
      }
   }

   public H8GtCWUTeMxMrOvJ IwMeNfbHNgJj(BlockPos var1) {
      int var2 = buxJI5KPIcLGo.getAnarchyMode();

      for (H8GtCWUTeMxMrOvJ var4 : this.timers) {
         if (var4.pos.equals(var1) && var4.anarchy == var2) {
            return var4;
         }
      }

      return null;
   }

   public boolean eOAHVq() {
      return mc.world != null && "minecraft:overworld".equals(mc.world.getRegistryKey().getValue().toString());
   }

   public List<BlockPos> chests() {
      ArrayList var1 = new ArrayList();
      if (mc.world != null && this.eOAHVq()) {
         for (int var2 = -130; var2 <= -121; var2++) {
            for (int var3 = -130; var3 <= -121; var3++) {
               if (mc.world.getChunkManager().isChunkLoaded(var2, var3)) {
                  WorldChunk var4 = mc.world.getChunkManager().getWorldChunk(var2, var3);
                  if (var4 != null) {
                     for (BlockEntity var6 : var4.getBlockEntities().values()) {
                        BlockPos var7 = var6.getPos();
                        if (inCity(var7) && (var6.getType() == BlockEntityType.CHEST || var6.getType() == BlockEntityType.TRAPPED_CHEST)) {
                           var1.add(var7);
                        }
                     }
                  }
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }
}
