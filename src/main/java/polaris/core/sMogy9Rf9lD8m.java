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
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import net.minecraft.util.Hand;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.Entity;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.Packet;
import net.minecraft.block.BlockState;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityPose;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;

@esYAbDw
@nGBvL
@SRt3sbY
@dtp3NYrM8Z
public final class sMogy9Rf9lD8m implements MinecraftInstance {
   public sMogy9Rf9lD8m() {
   }

   public static void interactItem(Hand var0, AoE3L6jZfsNi4Co var1) {
      if (var1 == null) {
         interactItem(var0);
      } else {
         KZapcWnjSNNlJ.sendUsePacket(var0, var1.getYaw(), var1.getPitch());
      }
   }

   public static List<BlockPos> getCube(BlockPos var0, float var1) {
      return getCube(var0, var1, var1, true);
   }

   public static Type getKeyType(int var0) {
      return var0 < 8 ? Type.MOUSE : Type.KEYSYM;
   }

   public static void sendPacketWithOutEvent(Packet<?> var0) {
      mc.getNetworkHandler().getConnection().send(var0, null);
   }

   public static List<BlockPos> getCube(BlockPos var0, float var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      int var5 = var0.getX();
      int var6 = var0.getY();
      int var7 = var0.getZ();
      int var8 = var3 ? var6 - (int)var2 : var6;

      for (int var9 = var5 - (int)var1; var9 <= var5 + var1; var9++) {
         for (int var10 = var7 - (int)var1; var10 <= var7 + var1; var10++) {
            for (int var11 = var8; var11 <= var6 + var2; var11++) {
               var4.add(new BlockPos(var9, var11, var10));
            }
         }
      }

      return var4;
   }

   public static void sendSequencedPacket(SequencedPacketCreator var0) {
      if (mc.world != null && mc.getNetworkHandler() != null) {
         mc.getNetworkHandler().sendPacket(var0.predict(0));
      }
   }

   public static void grimSuperBypass$$$(double var0, AoE3L6jZfsNi4Co var2) {
      mc.player
         .networkHandler
         .sendPacket(
            new Full(
               mc.player.getX(),
               mc.player.getY() + var0,
               mc.player.getZ(),
               var2.getYaw(),
               var2.getPitch(),
               mc.player.isOnGround(),
               mc.player.horizontalCollision
            )
         );
   }

   public static boolean canChangeIntoPose(EntityPose var0, Vec3d var1) {
      return mc.player.getEntityWorld().isSpaceEmpty(mc.player, mc.player.getDimensions(var0).getBoxAt(var1).contract(1.0E-7));
   }

   public static boolean isBox(Box var0, Predicate<BlockPos> var1) {
      return BlockPos.stream(var0).anyMatch(var1);
   }

   public static void interactItem(Hand var0) {
      interactItem(var0, OFww0FhIhm17IKBU.cameraAngle());
   }

   public static void interactEntity(Entity var0) {
      if (mc.interactionManager != null && mc.player != null && var0 != null) {
         mc.interactionManager.interactEntity(mc.player, var0, Hand.MAIN_HAND);
      }
   }

   public static boolean isAir(BlockPos var0) {
      return isAir(mc.world.getBlockState(var0));
   }

   public static boolean isBoxInBlocks(Box var0, List<Block> var1) {
      return isBox(var0, var1x -> var1.contains(mc.world.getBlockState(var1x).getBlock()));
   }

   public static List<BlockPos> getCube(BlockPos var0, BlockPos var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = var0.getX(); var3 <= var1.getX(); var3++) {
         for (int var4 = var0.getZ(); var4 <= var1.getZ(); var4++) {
            for (int var5 = var0.getY(); var5 <= var1.getY(); var5++) {
               var2.add(new BlockPos(var3, var5, var4));
            }
         }
      }

      return var2;
   }

   public static boolean isKey(KeyBinding var0) {
      return isKey(var0.getDefaultKey().getCategory(), var0.getDefaultKey().getCode());
   }

   public static boolean isChat(Screen var0) {
      return var0 instanceof ChatScreen;
   }

   public static boolean isKey(Type var0, int var1) {
      if (var1 != -1) {
         switch (var0) {
            case KEYSYM:
               return GLFW.glfwGetKey(mc.getWindow().getHandle(), var1) == 1;
            case MOUSE:
               return GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), var1) == 1;
         }
      }

      return false;
   }

   public static boolean isAir(BlockState var0) {
      return var0.isAir() || var0.getBlock().equals(Blocks.CAVE_AIR) || var0.getBlock().equals(Blocks.VOID_AIR);
   }

   public static boolean isKey(BindSetting var0) {
      BGQxgKlDWAZ9mTia var1 = var0.getValue();
      return mc.currentScreen == null && var0.isVisible() && var1 != null && mc.getWindow() != null && var1.isDown(mc.getWindow().getHandle());
   }

   public static boolean isBoxInBlock(Box var0, Block var1) {
      return isBox(var0, var1x -> mc.world.getBlockState(var1x).getBlock().equals(var1));
   }

   public static String getHealthString(float var0) {
      return String.format("%.1f", var0).replace(",", ".").replace(".0", "");
   }

   public static void jump() {
      if (mc.player.isSprinting()) {
         float var0 = mc.player.getYaw() * (float) (Math.PI / 180.0);
         mc.player.addVelocityInternal(new Vec3d(-MathHelper.sin(var0) * 0.2F, 0.0, MathHelper.cos(var0) * 0.2F));
      }

      mc.player.knockedBack = true;
   }

   public static List<BlockPos> getCube(BlockPos var0, float var1, float var2) {
      return getCube(var0, var1, var2, true);
   }

   public static boolean isPotionActive(RegistryEntry<StatusEffect> var0) {
      return mc.player.getActiveStatusEffects().containsKey(var0);
   }

   public static Stream<Entity> streamEntities() {
      return StreamSupport.stream(mc.world.getEntities().spliterator(), false);
   }

   public static boolean nullCheck() {
      return mc.player == null || mc.world == null;
   }

   public static boolean isPlayerInBlock(Block var0) {
      return isBoxInBlock(mc.player.getBoundingBox().expand(-0.001), var0);
   }
}
