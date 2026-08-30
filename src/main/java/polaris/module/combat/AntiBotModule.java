package polaris.module.combat;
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
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;

@Ml5nP
@esYAbDw
@SRt3sbY
public class AntiBotModule extends Module {
   public static AntiBotModule instance;
   public static final Set<UUID> BOT_SET = new HashSet<>();
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   private final Set<UUID> suspectSet = new HashSet<>();
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Bot detection mode.",
         "ReallyWorld",
         "Matrix",
         "ReallyWorld"
      )
   );

   public AntiBotModule() {
      super(
         "Anti Bot", "Filters fake server-side entities.", Category.COMBAT
      );
      instance = this;
   }

   public void bxDinAbX() {
      this.suspectSet.clear();
      BOT_SET.clear();
   }

   public boolean jmbYMHLpS0(Entity var1) {
      String var2 = var1.getName().getString();
      return var1.isInvisible()
         && !var2.contains("NPC")
         && !var2.startsWith("[ZNPC]")
         && !var1.getUuid().equals(UUID.nameUUIDFromBytes(("OfflinePlayer:" + var2).getBytes(StandardCharsets.UTF_8)));
   }

   public static boolean isKnownBot(UUID var0) {
      return BOT_SET.contains(var0);
   }

   @h18MEQrWdH8Bdum
   public void t8qIFOiJC() {
      if (MC.world != null) {
         for (UUID var2 : Set.copyOf(this.suspectSet)) {
            PlayerEntity var3 = MC.world.getPlayerByUuid(var2);
            if (var3 != null && (this.jxMLfGRSVg(var3) || hasForeignUuid(var3) || this.zSAQJV(var3))) {
               BOT_SET.add(var2);
            }

            this.suspectSet.remove(var2);
         }

         if (MC.player != null && MC.player.age % 100 == 0) {
            BOT_SET.removeIf(var0 -> MC.world.getPlayerByUuid(var0) == null);
         }
      }
   }

   public boolean bXhp68v(GameProfile var1) {
      return MC.getNetworkHandler() != null
         && MC.getNetworkHandler()
               .getPlayerList()
               .stream()
               .filter(var1x -> var1x.getProfile().name().equals(var1.name()) && !var1x.getProfile().id().equals(var1.id()))
               .count()
            >= 1L;
   }

   public boolean isBot(PlayerEntity var1) {
      return var1 != null && (BOT_SET.contains(var1.getUuid()) || this.zSAQJV(var1) || this.jmbYMHLpS0(var1) || hasForeignUuid(var1));
   }

   @F2Bz9ynN4nZas
   public void Q9pN2crNI4(YTg1JxEMt7 var1) {
      if (var1.isReceive()) {
         switch (var1.getPacket()) {
            case PlayerListS2CPacket var4:
               var4.getPlayerAdditionEntries().forEach(this::vZveCOMh);
               break;
            case PlayerRemoveS2CPacket var5:
               var5.profileIds().forEach(var1x -> {
                  this.suspectSet.remove(var1x);
                  BOT_SET.remove(var1x);
               });
               break;
            default:
         }
      }
   }

   public static UUID wRqeHAUUZi(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   public boolean zSAQJV(PlayerEntity var1) {
      String var2 = var1.getName().getString();
      return var2.startsWith("CIT-")
         && !var2.contains("NPC")
         && !var2.startsWith("[ZNPC]");
   }

   @h18MEQrWdH8Bdum
   public void GQOwSTZ5st() {
      if (MC.world != null) {
         for (PlayerEntity var2 : MC.world.getPlayers()) {
            if (var2 != MC.player && hasForeignUuid(var2)) {
               BOT_SET.add(var2.getUuid());
            }
         }
      }
   }

   public static boolean shouldIgnore(PlayerEntity var0) {
      return instance != null && instance.isEnabled() && instance.isBot(var0);
   }

   @Override
   public void onTick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         if (this.mode.is("Matrix")) {
            this.t8qIFOiJC();
         } else {
            this.GQOwSTZ5st();
         }
      } else {
         this.bxDinAbX();
      }
   }

   public static boolean LfGXEDtYoPa() {
      return MC.player == null ? false : MC.player.getUuid().equals(wRqeHAUUZi(MC.player.getName().getString()));
   }

   public static boolean hasForeignUuid(PlayerEntity var0) {
      if (var0 != null && LfGXEDtYoPa()) {
         String var1 = var0.getName().getString();
         return !var1.contains("NPC") && !var1.startsWith("[ZNPC]")
            ? !var0.getUuid().equals(wRqeHAUUZi(var1))
            : false;
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.bxDinAbX();
   }

   public void vZveCOMh(Entry var1) {
      GameProfile var2 = var1.profile();
      if (var2 != null && var1.latency() >= 2 && (var2.properties() == null || var2.properties().isEmpty())) {
         if (this.bXhp68v(var2)) {
            BOT_SET.add(var2.id());
         } else {
            this.suspectSet.add(var2.id());
         }
      }
   }

   public boolean jxMLfGRSVg(PlayerEntity var1) {
      for (EquipmentSlot var5 : ARMOR_SLOTS) {
         ItemStack var6 = var1.getEquippedStack(var5);
         EquippableComponent var7 = (EquippableComponent)var6.get(DataComponentTypes.EQUIPPABLE);
         if (var6.isEmpty() || var7 == null || var6.hasEnchantments()) {
            return false;
         }
      }

      return true;
   }
}
