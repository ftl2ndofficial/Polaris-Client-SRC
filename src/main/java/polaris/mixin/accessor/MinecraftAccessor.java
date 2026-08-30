package polaris.mixin.accessor;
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


import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftAccessor {
   @Invoker("doAttack")
   boolean cataclysm$startAttack();

   @Invoker("doItemUse")
   void cataclysm$startUseItem();

   @Invoker("method_76796")
   void cataclysm$updateLevelInEngines(ClientWorld var1);

   @Accessor("itemUseCooldown")
   void cataclysm$setRightClickDelay(int var1);

   @Accessor("session")
   @Mutable
   void cataclysm$setUser(Session var1);

   @Accessor("gameProfileFuture")
   @Mutable
   void cataclysm$setProfileFuture(CompletableFuture<ProfileResult> var1);
}
