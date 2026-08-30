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
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;

@dtp3NYrM8Z
@esYAbDw
public final class uwxDcxudgh {
   public Runnable dirtyListener;
   public Collection<Module> modulesView;
   public final Map<Class<? extends Module>, Module> byType;
   public final List<Module> modules = new ArrayList<>();
   public final Map<Module, Boolean> bindStates;
   public final Map<Category, List<Module>> byCategory;
   public final Map<Category, List<Module>> byCategoryViews;
   public final EventBus eventBus;
   public final Map<String, Module> byName = new HashMap<>();

   public uwxDcxudgh(EventBus var1) {
      this.byType = new ConcurrentHashMap<>();
      this.byCategory = new EnumMap<>(Category.class);
      this.byCategoryViews = new EnumMap<>(Category.class);
      this.modulesView = List.of();
      this.bindStates = new IdentityHashMap<>();
      this.dirtyListener = () -> {};
      this.eventBus = var1;
   }

   public Optional<AuraModule> getAura() {
      return this.getByType(AuraModule.class);
   }

   public boolean isEnabled(Class<? extends Module> var1) {
      return this.getByType((Class)var1).filter(var0x -> ((Module)var0x).isEnabled()).isPresent();
   }

   public boolean isHitBoxEnabled() {
      return this.isEnabled(HitBoxModule.class);
   }

   public boolean isServerRPSpooferEnabled() {
      return this.isEnabled(ServerRpSpoofModule.class);
   }

   public Optional<AuraModule> getKillAura() {
      return this.getAura();
   }

   public Optional<NoInteractModule> getNoInteract() {
      return this.getByType(NoInteractModule.class);
   }

   public void register(Module var1) {
      String var2 = this.JQZacaz(var1.getName());
      if (!this.byName.containsKey(var2)) {
         this.modules.add(var1);
         this.byName.put(var2, var1);
         this.byType.putIfAbsent((Class<? extends Module>)var1.getClass(), var1);
         if (var1.showsInModuleList()) {
            this.byCategory.computeIfAbsent(var1.getCategory(), var0 -> new ArrayList<>()).add(var1);
         }

         var1.addStateListener(var1x -> this.dirtyListener.run());
         var1.initialize(this.eventBus);
         this.sRwZAs();
      }
   }

   public void ubpily(MinecraftClient var1) {
      if (var1 != null && var1.getWindow() != null && var1.currentScreen == null) {
         long var2 = var1.getWindow().getHandle();

         for (Module var5 : this.modules) {
            BGQxgKlDWAZ9mTia var6 = var5.getBind();
            boolean var7 = var6.isDown(var2);
            boolean var8 = this.bindStates.getOrDefault(var5, false);
            if (var7 && !var8) {
               var5.toggle();
            }

            this.bindStates.put(var5, var7);
         }
      } else {
         this.bindStates.clear();
      }
   }

   public void sRwZAs() {
      this.modules.sort(Comparator.comparing(var0 -> var0.getName().toLowerCase(Locale.ROOT)));

      for (List var2 : this.byCategory.values()) {
         var2.sort(Comparator.comparing(var0 -> ((polaris.module.Module)var0).getName().toLowerCase(Locale.ROOT)));
      }

      this.modulesView = Collections.unmodifiableList(this.modules);
      this.byCategoryViews.clear();

      for (java.util.Map.Entry var4 : ((java.util.Map<?,?>)this.byCategory).entrySet()) {
         this.byCategoryViews.put((Category)var4.getKey(), Collections.unmodifiableList((List<? extends Module>)var4.getValue()));
      }
   }

   public Optional<ServerRpSpoofModule> getServerRPSpoofer() {
      return this.getByType(ServerRpSpoofModule.class);
   }

   @F2Bz9ynN4nZas
   public void ulj3KaXFjpDt(x5k0diISQJim5igAr var1) {
      MinecraftClient var2 = var1.getClient();
      buxJI5KPIcLGo.tick();
      this.ubpily(var2);

      for (Module var4 : this.modules) {
         if (var4.isEnabled()) {
            var4.onTick(var2);
         }
      }
   }

   public void init() {
      this.Dwcb6ka();
      this.eventBus.register(this);
   }

   public List<Module> getByCategory(Category var1) {
      return this.byCategoryViews.getOrDefault(var1, List.of());
   }

   public <T extends Module> Optional<T> getByType(Class<T> var1) {
      Module var2 = this.byType.get(var1);
      if (var1.isInstance(var2)) {
         return Optional.of((T)var1.cast(var2));
      }

      for (Module var4 : this.modules) {
         if (var1.isInstance(var4)) {
            this.byType.putIfAbsent(var1, var4);
            return Optional.of((T)var1.cast(var4));
         }
      }

      return Optional.empty();
   }

   public boolean isNoInteractEnabled() {
      return this.isEnabled(NoInteractModule.class);
   }

   public Optional<HitBoxModule> getHitBox() {
      return this.getByType(HitBoxModule.class);
   }

   @F2Bz9ynN4nZas
   public void Id8A8g(FKPigiXjLUwOf0 var1) {
      dnDbeO1iju1PmjV.update();
   }

   public String JQZacaz(String var1) {
      return var1 == null ? "" : var1.toLowerCase(Locale.ROOT).replace(" ", "");
   }

   public void Dwcb6ka() {
      this.register(new AntiBotModule());
      this.register(new AuraModule());
      this.register(new AutoCrystalModule());
      this.register(new AutoGappleModule());
      this.register(new AutoswapModule());
      this.register(new AutoTotemModule());
      this.register(new CriticalsModule());
      this.register(new HitBoxModule());
      this.register(new MaceTargetModule());
      this.register(new HitSoundModule());
      this.register(new NoFriendDamageModule());
      this.register(new NoInteractModule());
      this.register(new VelocityModule());
      this.register(new LegitauraModule());
      this.register(new AimAssistModule());
      this.register(new AutoSprintModule());
      this.register(new FlyModule());
      this.register(new psGaQuwjBAArBleL());
      this.register(new ElytratargetModule());
      this.register(new NoWebModule());
      this.register(new NoSlowModule());
      this.register(new InventoryMoveModule());
      this.register(new SpiderModule());
      this.register(new SpeedModule());
      this.register(new StrafeModule());
      this.register(new SuperFireWorkModule());
      this.register(new TargetStrafeModule());
      this.register(new AirstuckModule());
      this.register(new AmbienceModule());
      this.register(new mSzKA0jZtZ());
      this.register(new ChinahatModule());
      this.register(new MotionblurModule());
      this.register(new ArrowsModule());
      this.register(new AspectRatioModule());
      this.register(new BlockEspModule());
      this.register(new StorageEspModule());
      this.register(new BlockOutlineModule());
      this.register(new EspModule());
      this.register(new FogBlurModule());
      this.register(new LJxSQlCZbhXeRqHNVT());
      this.register(new SCOZtK7NtjajyOr4());
      this.register(new HandsModule());
      this.register(new ShaderhandModule());
      this.register(new HudModule());
      this.register(new ItemPhysicsModule());
      this.register(new KillEffectModule());
      this.register(new gSo1ZE72zgfdho());
      this.register(new GoldhpindicatorModule());
      this.register(new LEIcf0MF99wWm2U());
      this.register(new PredictionsModule());
      this.register(new SeeInvisibleModule());
      this.register(new SwingAnimationModule());
      this.register(new HandtweakerModule());
      this.register(new NoRenderModule());
      this.register(new TargetEspModule());
      this.register(new RichiDogModule());
      this.register(new ItemHighlighterModule());
      this.register(new CameraSettingsModule());
      this.register(new AfkCameraModule());
      this.register(new CosmeticsModule());
      this.register(new GraffitiwheelModule());
      this.register(new TntTimerModule());
      this.register(new WindJumpModule());
      this.register(new OpenWallsModule());
      this.register(new NoPushModule());
      this.register(new NoEntityTraceModule());
      this.register(new NoDelayModule());
      this.register(new FastBreakModule());
      this.register(new FakePingModule());
      this.register(new NameProtectModule());
      this.register(new ItemscrollerModule());
      this.register(new FreeLookModule());
      this.register(new FreeCamModule());
      this.register(new FakeplayerModule());
      this.register(new AhHelperModule());
      this.register(new AutoAuctionBot());
      this.register(new CollectorModule());
      this.register(new WardenEspModule());
      this.register(new AutoRespawnModule());
      this.register(new AutoToolModule());
      this.register(new ChestStealerModule());
      this.register(new JoinerHelperModule());
      this.register(new ServerRpSpoofModule());
      this.register(new r6BVESrdXQYOOLmm6x());
      this.register(new AutoDuelModule());
      this.register(new AutoLeaveModule());
      this.register(new AutoAcceptModule());
      this.register(new mTnSrcfJnPbMjoML());
      this.register(new ClientSoundsModule());
      this.register(new ClickpearlModule());
      this.register(new CustomSwordModule());
      this.register(new DeathCoordsModule());
      this.register(new ElytraHelperModule());
      this.register(new ServerHelperModule());
      this.register(new UsetrackerModule());
   }

   public Optional<Module> getByName(String var1) {
      return Optional.ofNullable(this.byName.get(this.JQZacaz(var1)));
   }

   public Collection<Module> getModules() {
      return this.modulesView;
   }

   public void setDirtyListener(Runnable var1) {
      this.dirtyListener = var1 == null ? () -> {} : var1;
   }
}
