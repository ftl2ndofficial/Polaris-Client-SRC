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


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@VaQXV
@dtp3NYrM8Z
@esYAbDw
public final class soinFbHLQvKvW {
   public static final double REACH = 6.0;
   public static TxymchKsJp1UvFe preview;
   public static final float INSET = 0.012F;
   public static final float SIZE = 0.92F;
   public static final int MAX_STAMPS = 96;
   public static final String FILE_NAME = "graffiti_world.polaris";
   public static int selectedId;
   public static final String SELECTED_FILE = "graffiti_selected.polaris";
   public static boolean loaded;
   public static final List<TxymchKsJp1UvFe> stamps = new CopyOnWriteArrayList<>();

   public soinFbHLQvKvW() {
   }

   public static String dimensionId(World var0) {
      if (var0 == null) {
         return "";
      }

      Identifier var1 = var0.getRegistryKey().getValue();
      return var1.toString();
   }

   public static void place(TxymchKsJp1UvFe var0) {
      if (var0 != null) {
         load();
         stamps.removeIf(var1 -> var1.sameFace(var0));
         stamps.add(var0);

         while (stamps.size() > 96) {
            stamps.remove(0);
         }

         save();
      }
   }

   public static boolean removeFromHit(BlockHitResult var0) {
      TxymchKsJp1UvFe var1 = findAtHit(var0);
      if (var1 == null) {
         return false;
      }

      load();
      boolean var2 = stamps.removeIf(var1x -> var1x.sameFace(var1));
      if (var2) {
         save();
      }

      preview = null;
      return var2;
   }

   public static TxymchKsJp1UvFe preview() {
      return preview;
   }

   public static boolean isSelected(int var0) {
      return var0 > 0 && getSelectedId() == var0;
   }

   public static synchronized void load() {
      if (!loaded) {
         loaded = true;
         stamps.clear();
         selectedId = 0;

         try {
            JsonObject var0 = bCg3TgNobM5lczCU.readObject("graffiti_selected.polaris");
            if (var0.has("id")) {
               selectedId = var0.get("id").getAsInt();
            }
         } catch (Throwable var5) {
         }

         try {
            JsonObject var7 = bCg3TgNobM5lczCU.readObject("graffiti_world.polaris");
            if (var7.has("stamps") && var7.get("stamps").isJsonArray()) {
               for (JsonElement var2 : var7.getAsJsonArray("stamps")) {
                  if (var2 != null && var2.isJsonObject()) {
                     JsonObject var3 = var2.getAsJsonObject();
                     TxymchKsJp1UvFe var4 = lXfzNVN2NXf(var3);
                     if (var4 != null) {
                        stamps.add(var4);
                     }
                  }
               }
            }
         } catch (Throwable var6) {
         }
      }
   }

   public static boolean matchesDimension(TxymchKsJp1UvFe var0, World var1) {
      return var0 != null && var0.dimension().equals(dimensionId(var1));
   }

   public static TxymchKsJp1UvFe qB2MykM5(boolean var0) {
      return J9WKR0(var0 ? getSelectedId() : 0, var0);
   }

   public static int getSelectedId() {
      load();
      return selectedId;
   }

   public static TxymchKsJp1UvFe snapshotFromCrosshair() {
      return J9WKR0(getSelectedId(), true);
   }

   public static int yawToRotation(float var0) {
      int var1 = Math.round(var0 / 90.0F);
      var1 %= 4;
      if (var1 < 0) {
         var1 += 4;
      }

      return var1;
   }

   public static BlockHitResult WDjBLclwT(MinecraftClient var0) {
      if (var0.crosshairTarget instanceof BlockHitResult var2 && var2.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && var0.player.squaredDistanceTo(var2.getPos()) <= 36.0
         )
       {
         return var2;
      } else {
         Vec3d var6 = var0.player.getEyePos();
         Vec3d var3 = var0.player.getRotationVector();
         Vec3d var4 = var6.add(var3.multiply(6.0));
         BlockHitResult var5 = var0.world.raycast(new RaycastContext(var6, var4, ShapeType.OUTLINE, FluidHandling.NONE, var0.player));
         return var5 != null && var5.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK ? var5 : null;
      }
   }

   public static boolean canSprayAtCrosshair() {
      return J9WKR0(getSelectedId(), true) != null;
   }

   public static TxymchKsJp1UvFe lXfzNVN2NXf(JsonObject var0) {
      try {
         int var1 = var0.get("x").getAsInt();
         int var2 = var0.get("y").getAsInt();
         int var3 = var0.get("z").getAsInt();
         Direction var4 = Direction.valueOf(var0.get("face").getAsString().trim().toUpperCase(Locale.ROOT));
         int var5 = var0.get("id").getAsInt();
         String var6 = var0.has("dimension") ? var0.get("dimension").getAsString() : "minecraft:overworld";
         int var7 = var0.has("rotation") ? var0.get("rotation").getAsInt() : 0;
         return new TxymchKsJp1UvFe(new BlockPos(var1, var2, var3), var4, var5, var6, var7);
      } catch (Throwable var8) {
         return null;
      }
   }

   public static void commitPreview() {
      TxymchKsJp1UvFe var0 = preview != null ? preview : snapshotFromCrosshair();
      preview = null;
      if (var0 != null && zWpzjkb6W1vIMhg.texture(var0.graffitiId()) != null) {
         place(var0);
      }
   }

   public static TxymchKsJp1UvFe J9WKR0(int var0, boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var2.world != null) {
         if (!var1 || var0 > 0 && zWpzjkb6W1vIMhg.get(var0) != null) {
            BlockHitResult var3 = WDjBLclwT(var2);
            if (var3 == null) {
               return null;
            }

            BlockPos var4 = var3.getBlockPos();
            if (var2.world.getBlockState(var4).isAir()) {
               return null;
            }

            Direction var5 = var3.getSide();
            if (var5 == null) {
               return null;
            }

            int var6 = 0;
            if (var5.getAxis() == Axis.Y) {
               var6 = yawToRotation(var2.player.getYaw());
            }

            int var7 = var1 ? var0 : Math.max(0, var0);
            return new TxymchKsJp1UvFe(var4.toImmutable(), var5, var7, dimensionId(var2.world), var6);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean hasAtHit(BlockHitResult var0) {
      return findAtHit(var0) != null;
   }

   public static void clearPreview() {
      preview = null;
   }

   public static TxymchKsJp1UvFe captureLook() {
      return J9WKR0(0, false);
   }

   public static boolean placeOnLook(TxymchKsJp1UvFe var0, int var1) {
      if (var1 > 0 && zWpzjkb6W1vIMhg.texture(var1) != null) {
         setSelectedId(var1);
         TxymchKsJp1UvFe var2 = var0 != null ? var0 : J9WKR0(var1, true);
         if (var2 == null) {
            return false;
         }

         place(new TxymchKsJp1UvFe(var2.pos(), var2.face(), var1, var2.dimension(), var2.rotation()));
         return true;
      } else {
         return false;
      }
   }

   public static void setSelectedId(int var0) {
      load();
      selectedId = Math.max(0, var0);
      save();
   }

   public static void updatePreviewFromCrosshair() {
      preview = snapshotFromCrosshair();
   }

   public static TxymchKsJp1UvFe findAtHit(BlockHitResult var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.world != null && var0 != null && var0.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK) {
         load();
         BlockPos var2 = var0.getBlockPos();
         Direction var3 = var0.getSide();
         if (var2 != null && var3 != null) {
            String var4 = dimensionId(var1.world);

            for (TxymchKsJp1UvFe var6 : (java.util.Collection<TxymchKsJp1UvFe>)(java.util.Collection<?>)stamps) {
               if (var6.pos().equals(var2) && var6.face() == var3 && var6.dimension().equals(var4)) {
                  return var6;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static synchronized void save() {
      load();

      try {
         JsonObject var0 = new JsonObject();
         var0.addProperty("id", selectedId);
         bCg3TgNobM5lczCU.write("graffiti_selected.polaris", var0);
      } catch (Throwable var5) {
      }

      try {
         JsonObject var7 = new JsonObject();
         JsonArray var1 = new JsonArray();

         for (TxymchKsJp1UvFe var3 : (java.util.Collection<TxymchKsJp1UvFe>)(java.util.Collection<?>)stamps) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("x", var3.pos().getX());
            var4.addProperty("y", var3.pos().getY());
            var4.addProperty("z", var3.pos().getZ());
            var4.addProperty("face", var3.face().name());
            var4.addProperty("id", var3.graffitiId());
            var4.addProperty("dimension", var3.dimension());
            var4.addProperty("rotation", var3.rotation());
            var1.add(var4);
         }

         var7.add("stamps", var1);
         bCg3TgNobM5lczCU.write("graffiti_world.polaris", var7);
      } catch (Throwable var6) {
      }
   }

   public static List<TxymchKsJp1UvFe> stamps() {
      load();
      return stamps;
   }

   public static boolean removeAtCrosshair() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 == null) {
         return false;
      } else if (var0.crosshairTarget instanceof BlockHitResult var2 && removeFromHit(var2)) {
         return true;
      } else {
         TxymchKsJp1UvFe var4 = captureLook();
         if (var4 == null) {
            return false;
         }

         load();
         boolean var3 = stamps.removeIf(var1 -> var1.sameFace(var4));
         if (var3) {
            save();
         }

         preview = null;
         return var3;
      }
   }

   public static boolean placeAtCrosshair(int var0) {
      if (var0 > 0 && zWpzjkb6W1vIMhg.texture(var0) != null) {
         setSelectedId(var0);
         TxymchKsJp1UvFe var1 = J9WKR0(var0, true);
         if (var1 == null) {
            return false;
         }

         place(var1);
         return true;
      } else {
         return false;
      }
   }
}
