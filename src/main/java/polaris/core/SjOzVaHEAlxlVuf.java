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


import com.mojang.authlib.GameProfile;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;

@Ml5nP
@nGBvL
public final class SjOzVaHEAlxlVuf {
   public static final float FACE_RIGHT = 0.25F;
   public static final float FACE_BOTTOM = 0.25F;
   public static final float FACE_LEFT = 0.125F;
   public static final float HAT_LEFT = 0.625F;
   public static final float FACE_TOP = 0.125F;
   public static final Map<String, Supplier<SkinTextures>> LOOKUPS = new ConcurrentHashMap<>();

   public SjOzVaHEAlxlVuf() {
   }

   public static String ugu4Htjy(String var0) {
      try {
         MinecraftClient var1 = MinecraftClient.getInstance();
         UUID var2 = TehWvxqR4(var0);
         Supplier var3 = LOOKUPS.computeIfAbsent(var0, var3x -> var1.getSkinProvider().supplySkinTextures(new GameProfile(var2, var0), true));
         SkinTextures var4 = (SkinTextures)var3.get();
         if (var4 != null && var4.body() != null && var4.body().texturePath() != null) {
            return var4.body().texturePath().toString();
         }

         SkinTextures var5 = DefaultSkinHelper.getSkinTextures(var2);
         if (var5 != null && var5.body() != null) {
            return var5.body().texturePath().toString();
         }
      } catch (Throwable var6) {
      }

      return null;
   }

   public static boolean isOnline(String var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.getNetworkHandler() != null && var1.getNetworkHandler().getPlayerList() != null) {
         for (PlayerListEntry var3 : var1.getNetworkHandler().getPlayerList()) {
            if (var3.getProfile() != null && var3.getProfile().name() != null && var3.getProfile().name().equalsIgnoreCase(var0)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static void draw(r7DHQIEpDxNakpKZ var0, String var1, float var2, float var3, float var4, int var5, float var6) {
      String var7 = ugu4Htjy(var1);
      if (var7 == null) {
         GuiRenderUtil.rect(
            var0.sx(var2), var0.sy(var3), var0.px(var4), var0.px(var4), var0.px(6.0F), ColorUtil.multAlpha(ColorUtil.rgba(50, 54, 64, 255), var6)
         );
      } else {
         float var8 = var0.sx(var2);
         float var9 = var0.sy(var3);
         float var10 = var0.px(var4);
         float var11 = var0.px(6.0F);
         int var12 = ColorUtil.multAlpha(var5, var6);
         GuiRenderUtil.imageUvNearest(var7, var8, var9, var10, var10, var11, 0.8F, 0.125F, 0.125F, 0.25F, 0.25F, var12);
         GuiRenderUtil.imageUvNearest(var7, var8, var9, var10, var10, var11, 0.8F, 0.625F, 0.125F, 0.75F, 0.25F, var12);
      }
   }

   public static UUID TehWvxqR4(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }
}
