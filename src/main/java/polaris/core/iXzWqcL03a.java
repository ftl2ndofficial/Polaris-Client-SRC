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
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import polaris.mixin.accessor.MinecraftAccessor;

@VaQXV
@SRt3sbY
public final class iXzWqcL03a {
   public iXzWqcL03a() {
   }

   public static boolean switchTo(String var0) {
      if (!isValidName(var0)) {
         return false;
      }

      MinecraftClient var1 = MinecraftClient.getInstance();
      UUID var2 = offlineUuid(var0);
      Session var3 = new Session(var0, var2, "0", Optional.empty(), Optional.empty());
      MinecraftAccessor var4 = (MinecraftAccessor)var1;
      var4.cataclysm$setUser(var3);
      var4.cataclysm$setProfileFuture(CompletableFuture.completedFuture(new ProfileResult(new GameProfile(var2, var0))));
      var1.updateWindowTitle();
      return true;
   }

   public static UUID offlineUuid(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   public static boolean isValidName(String var0) {
      return var0 != null && var0.matches("^[a-zA-Z0-9_]{3,16}$");
   }
}
