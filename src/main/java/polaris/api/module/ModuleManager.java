package polaris.api.module;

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
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.bus.EventBus;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AimAssist;
import polaris.api.module.impl.combat.AimAssistV2;
import polaris.api.module.impl.combat.AntiBot;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.AutoCrystal;
import polaris.api.module.impl.combat.AutoGApple;
import polaris.api.module.impl.combat.AutoSwap;
import polaris.api.module.impl.combat.AutoTotem;
import polaris.api.module.impl.combat.Criticals;
import polaris.api.module.impl.combat.HitBoxModule;
import polaris.api.module.impl.combat.HitSound;
import polaris.api.module.impl.combat.LegitAura;
import polaris.api.module.impl.combat.MaceTarget;
import polaris.api.module.impl.combat.NoFriendDamage;
import polaris.api.module.impl.combat.NoInteract;
import polaris.api.module.impl.combat.Velocity;
import polaris.api.module.impl.misc.AutoAuth;
import polaris.api.module.impl.misc.AutoDuel;
import polaris.api.module.impl.misc.AutoLeave;
import polaris.api.module.impl.misc.AutoLes;
import polaris.api.module.impl.misc.AutoTpAccept;
import polaris.api.module.impl.misc.ClickGuiModule;
import polaris.api.module.impl.misc.ClientSounds;
import polaris.api.module.impl.misc.CustomSword;
import polaris.api.module.impl.misc.DeathCoords;
import polaris.api.module.impl.misc.ElytraHelper;
import polaris.api.module.impl.misc.JoinerHelper;
import polaris.api.module.impl.misc.ServerHelper;
import polaris.api.module.impl.misc.ServerRPSpoofer;
import polaris.api.module.impl.misc.UseTracker;
import polaris.api.module.impl.movement.AirStuck;
import polaris.api.module.impl.movement.AutoSprint;
import polaris.api.module.impl.movement.CastleFly;
import polaris.api.module.impl.movement.ElytraTarget;
import polaris.api.module.impl.movement.Fly;
import polaris.api.module.impl.movement.InventoryMove;
import polaris.api.module.impl.movement.NoSlow;
import polaris.api.module.impl.movement.NoWeb;
import polaris.api.module.impl.movement.Speed;
import polaris.api.module.impl.movement.Spider;
import polaris.api.module.impl.movement.Strafe;
import polaris.api.module.impl.movement.SuperFireWork;
import polaris.api.module.impl.movement.TargetStrafe;
import polaris.api.module.impl.player.AhHelper;
import polaris.api.module.impl.player.AutoBuy;
import polaris.api.module.impl.player.AutoRespawn;
import polaris.api.module.impl.player.AutoTool;
import polaris.api.module.impl.player.ChestStealer;
import polaris.api.module.impl.player.ClickPearl;
import polaris.api.module.impl.player.FakePing;
import polaris.api.module.impl.player.FakePlayer;
import polaris.api.module.impl.player.FastBreak;
import polaris.api.module.impl.player.FreeCam;
import polaris.api.module.impl.player.FreeLook;
import polaris.api.module.impl.player.ItemScroller;
import polaris.api.module.impl.player.NameProtect;
import polaris.api.module.impl.player.NoDelay;
import polaris.api.module.impl.player.NoEntityTrace;
import polaris.api.module.impl.player.NoPush;
import polaris.api.module.impl.player.OpenWalls;
import polaris.api.module.impl.player.WindJump;
import polaris.api.module.impl.visual.AfkCamera;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.Animations;
import polaris.api.module.impl.visual.Arrows;
import polaris.api.module.impl.visual.AspectRatio;
import polaris.api.module.impl.visual.BlockESP;
import polaris.api.module.impl.visual.BlockOutline;
import polaris.api.module.impl.visual.CameraSettings;
import polaris.api.module.impl.visual.ChinaHat;
import polaris.api.module.impl.visual.Cosmetics;
import polaris.api.module.impl.visual.DamageParticles;
import polaris.api.module.impl.visual.ESP;
import polaris.api.module.impl.visual.Emotions;
import polaris.api.module.impl.visual.FogBlur;
import polaris.api.module.impl.visual.GoldHPIndicator;
import polaris.api.module.impl.visual.HandTweaker;
import polaris.api.module.impl.visual.Hands;
import polaris.api.module.impl.visual.Hud;
import polaris.api.module.impl.visual.ItemHighlighter;
import polaris.api.module.impl.visual.ItemPhysics;
import polaris.api.module.impl.visual.KillEffect;
import polaris.api.module.impl.visual.MotionBlur;
import polaris.api.module.impl.visual.NoRender;
import polaris.api.module.impl.visual.Particles;
import polaris.api.module.impl.visual.Predictions;
import polaris.api.module.impl.visual.SeeInvisible;
import polaris.api.module.impl.visual.ShaderChams;
import polaris.api.module.impl.visual.ShaderFog;
import polaris.api.module.impl.visual.ShaderHand;
import polaris.api.module.impl.visual.StorageESP;
import polaris.api.module.impl.visual.SwingAnimation;
import polaris.api.module.impl.visual.TNTTimer;
import polaris.api.module.impl.visual.TargetESP;
import polaris.api.module.impl.visual.richdog.RichDog;
import polaris.api.settings.bind.KeyBind;
import polaris.utils.inventory.InventoryFlowManager;
import polaris.utils.network.Network;

public final class ModuleManager {
    private final EventBus eventBus;
    private final List<Module> modules = new ArrayList<Module>();
    private final Map<String, Module> byName = new HashMap<String, Module>();
    private final Map<Class<? extends Module>, Module> byType = new ConcurrentHashMap<Class<? extends Module>, Module>();
    private final Map<ModuleCategory, List<Module>> byCategory = new EnumMap<ModuleCategory, List<Module>>(ModuleCategory.class);
    private final Map<ModuleCategory, List<Module>> byCategoryViews = new EnumMap<ModuleCategory, List<Module>>(ModuleCategory.class);
    private Collection<Module> modulesView = List.of();
    private final Map<Module, Boolean> bindStates = new IdentityHashMap<Module, Boolean>();
    private Runnable dirtyListener = () -> {};

    public ModuleManager(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void init() {
        this.registerDefaults();
        this.eventBus.register(this);
    }

    public void setDirtyListener(Runnable dirtyListener) {
        this.dirtyListener = dirtyListener == null ? () -> {} : dirtyListener;
    }

    public void register(Module module) {
        String key = this.normalize(module.getName());
        if (this.byName.containsKey(key)) {
            return;
        }
        this.modules.add(module);
        this.byName.put(key, module);
        this.byType.putIfAbsent(module.getClass(), module);
        this.byCategory.computeIfAbsent(module.getCategory(), ignored -> new ArrayList()).add(module);
        module.addStateListener(changedModule -> this.dirtyListener.run());
        module.initialize(this.eventBus);
        this.sortViews();
    }

    public Collection<Module> getModules() {
        return this.modulesView;
    }

    public List<Module> getByCategory(ModuleCategory category) {
        return this.byCategoryViews.getOrDefault((Object)category, List.of());
    }

    public Optional<Module> getByName(String name) {
        return Optional.ofNullable(this.byName.get(this.normalize(name)));
    }

    public <T extends Module> Optional<T> getByType(Class<T> type) {
        Module module = this.byType.get(type);
        if (type.isInstance(module)) {
            return Optional.of((Module)type.cast(module));
        }
        for (Module candidate : this.modules) {
            if (!type.isInstance(candidate)) continue;
            this.byType.putIfAbsent(type, candidate);
            return Optional.of((Module)type.cast(candidate));
        }
        return Optional.empty();
    }

    public boolean isEnabled(Class<? extends Module> type) {
        return this.getByType(type).filter(Module::isEnabled).isPresent();
    }

    public Optional<AuraModule> getAura() {
        return this.getByType(AuraModule.class);
    }

    public Optional<AuraModule> getKillAura() {
        return this.getAura();
    }

    public Optional<HitBoxModule> getHitBox() {
        return this.getByType(HitBoxModule.class);
    }

    public boolean isHitBoxEnabled() {
        return this.isEnabled(HitBoxModule.class);
    }

    public Optional<NoInteract> getNoInteract() {
        return this.getByType(NoInteract.class);
    }

    public boolean isNoInteractEnabled() {
        return this.isEnabled(NoInteract.class);
    }

    public Optional<ServerRPSpoofer> getServerRPSpoofer() {
        return this.getByType(ServerRPSpoofer.class);
    }

    public boolean isServerRPSpooferEnabled() {
        return this.isEnabled(ServerRPSpoofer.class);
    }

    @SubscribeEvent
    private void onPreTick(TickEvent.Pre event) {
        InventoryFlowManager.update();
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        MinecraftClient client = event.getClient();
        Network.tick();
        this.handleBinds(client);
        for (Module module : this.modules) {
            if (!module.isEnabled()) continue;
            module.onTick(client);
        }
    }

    private void registerDefaults() {
        this.register(new AntiBot());
        this.register(new AuraModule());
        this.register(new AutoCrystal());
        this.register(new AutoGApple());
        this.register(new AutoSwap());
        this.register(new AutoTotem());
        this.register(new Criticals());
        this.register(new HitBoxModule());
        this.register(new MaceTarget());
        this.register(new HitSound());
        this.register(new NoFriendDamage());
        this.register(new NoInteract());
        this.register(new Velocity());
        this.register(new LegitAura());
        this.register(new AimAssist());
        this.register(new AimAssistV2());
        this.register(new AutoSprint());
        this.register(new Fly());
        this.register(new CastleFly());
        this.register(new ElytraTarget());
        this.register(new NoWeb());
        this.register(new NoSlow());
        this.register(new InventoryMove());
        this.register(new Spider());
        this.register(new Speed());
        this.register(new Strafe());
        this.register(new SuperFireWork());
        this.register(new TargetStrafe());
        this.register(new AirStuck());
        this.register(new Ambience());
        this.register(new Animations());
        this.register(new ChinaHat());
        this.register(new MotionBlur());
        this.register(new Arrows());
        this.register(new AspectRatio());
        this.register(new BlockESP());
        this.register(new StorageESP());
        this.register(new BlockOutline());
        this.register(new ESP());
        this.register(new FogBlur());
        this.register(new ShaderChams());
        this.register(new ShaderFog());
        this.register(new Hands());
        this.register(new ShaderHand());
        this.register(new Hud());
        this.register(new ItemPhysics());
        this.register(new KillEffect());
        this.register(new Particles());
        this.register(new GoldHPIndicator());
        this.register(new DamageParticles());
        this.register(new Predictions());
        this.register(new SeeInvisible());
        this.register(new SwingAnimation());
        this.register(new HandTweaker());
        this.register(new NoRender());
        this.register(new TargetESP());
        this.register(new RichDog());
        this.register(new ItemHighlighter());
        this.register(new Emotions());
        this.register(new CameraSettings());
        this.register(new AfkCamera());
        this.register(new Cosmetics());
        this.register(new TNTTimer());
        this.register(new WindJump());
        this.register(new OpenWalls());
        this.register(new NoPush());
        this.register(new NoEntityTrace());
        this.register(new NoDelay());
        this.register(new FastBreak());
        this.register(new FakePing());
        this.register(new NameProtect());
        this.register(new ItemScroller());
        this.register(new FreeLook());
        this.register(new FreeCam());
        this.register(new FakePlayer());
        this.register(new AhHelper());
        this.register(new AutoBuy());
        this.register(new AutoRespawn());
        this.register(new AutoTool());
        this.register(new ChestStealer());
        this.register(new JoinerHelper());
        this.register(new ServerRPSpoofer());
        this.register(new AutoAuth());
        this.register(new AutoDuel());
        this.register(new AutoLeave());
        this.register(new AutoTpAccept());
        this.register(new AutoLes());
        this.register(new ClientSounds());
        this.register(new ClickPearl());
        this.register(new CustomSword());
        this.register(new DeathCoords());
        this.register(new ElytraHelper());
        this.register(new ServerHelper());
        this.register(new UseTracker());
        this.register(new ClickGuiModule());
    }

    private void handleBinds(MinecraftClient client) {
        if (client == null || client.getWindow() == null || client.currentScreen != null) {
            this.bindStates.clear();
            return;
        }
        long handle = client.getWindow().getHandle();
        for (Module module : this.modules) {
            if (module instanceof ClickGuiModule) continue;
            KeyBind bind = module.getBind();
            boolean down = bind.isDown(handle);
            boolean wasDown = this.bindStates.getOrDefault(module, false);
            if (down && !wasDown) {
                module.toggle();
            }
            this.bindStates.put(module, down);
        }
    }

    private void sortViews() {
        this.modules.sort(Comparator.comparing(module -> module.getName().toLowerCase(Locale.ROOT)));
        for (List<Module> list : this.byCategory.values()) {
            list.sort(Comparator.comparing(module -> module.getName().toLowerCase(Locale.ROOT)));
        }
        this.modulesView = Collections.unmodifiableList(this.modules);
        this.byCategoryViews.clear();
        for (Map.Entry entry : this.byCategory.entrySet()) {
            this.byCategoryViews.put((ModuleCategory)((Object)entry.getKey()), Collections.unmodifiableList((List)entry.getValue()));
        }
    }

    private String normalize(String name) {
        return name == null ? "" : name.toLowerCase(Locale.ROOT).replace(" ", "");
    }
}

