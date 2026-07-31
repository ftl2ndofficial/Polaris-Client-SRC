package polaris.manager;

import java.util.Optional;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.command.CommandManager;
import polaris.api.config.ConfigManager;
import polaris.api.drag.core.ElementManager;
import polaris.api.events.Event;
import polaris.api.events.bus.EventBus;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.ai.AiRotationTrainer;
import polaris.api.module.impl.misc.ClickGuiModule;
import polaris.api.settings.bind.InputType;
import polaris.emotions.EmotionWheelManager;
import polaris.screens.clickgui.ClickGui;
import polaris.screens.clickgui.dropdown.DropDownScreen;
import polaris.screens.csgui.CsGui;
import polaris.screens.modernui.ClickGuiScreen;
import polaris.screens.modernui.impl.WorldAnimation;
import polaris.utils.inventory.item.ItemToolkit;
import polaris.utils.repository.blockesp.BlockESPConfig;
import polaris.utils.repository.friend.FriendUtils;
import polaris.utils.repository.macro.MacroRepository;
import polaris.utils.repository.staff.StaffUtils;
import polaris.utils.repository.way.WayRepository;

public class Manager {
    private static Manager instance;
    private EventBus eventBus;
    private ModuleManager moduleManager;
    private ConfigManager configManager;
    private CommandManager commandManager;
    private boolean clickGuiTextWarmed;

    public void initClient() {
        instance = this;
        this.eventBus = new EventBus();
        FriendUtils.load();
        StaffUtils.load();
        MacroRepository.getInstance().load();
        WayRepository.getInstance().load();
        BlockESPConfig.getInstance().load();
        this.moduleManager = new ModuleManager(this.eventBus);
        this.moduleManager.init();
        this.commandManager = new CommandManager();
        this.commandManager.init();
        this.eventBus.register(AngleConnection.INSTANCE);
        this.eventBus.register(EmotionWheelManager.create());
        this.configManager = new ConfigManager(this.moduleManager);
        this.moduleManager.setDirtyListener(this.configManager::markDirty);
        this.configManager.init();
        ElementManager.getInstance().load();
        this.configManager.loadAll();
        this.eventBus.register(this.configManager);
        this.eventBus.register(this.commandManager);
        this.eventBus.register(MacroRepository.getInstance());
        this.eventBus.register(WayRepository.getInstance());
        this.eventBus.register(ItemToolkit.INSTANCE);
        AiRotationTrainer.invoke12();
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            this.warmClickGuiText();
            WorldAnimation.tick();
            ClickGui.tickMovementKeys();
            Manager.postEvent(new TickEvent.Pre(client));
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> Manager.postEvent(new TickEvent.Post(client)));
    }

    public static Manager getInstance() {
        return instance;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public ModuleManager getModuleManager() {
        return this.moduleManager;
    }

    public ConfigManager getConfigManager() {
        return this.configManager;
    }

    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    public static ModuleManager getModules() {
        return instance == null ? null : Manager.instance.moduleManager;
    }

    public static <T extends Event> T postEvent(T event) {
        PacketEvent packetEvent;
        if (instance == null || Manager.instance.eventBus == null) {
            return event;
        }
        if (event instanceof PacketEvent && (packetEvent = (PacketEvent)event).isReceive() && !MinecraftClient.getInstance().isOnThread()) {
            return event;
        }
        return Manager.instance.eventBus.post(event);
    }

    public static void toggleClickGui(MinecraftClient client) {
        Optional<ClickGuiModule> clickGuiOpt;
        if (client == null) {
            return;
        }
        Screen screen2 = client.currentScreen;
        if (screen2 instanceof CsGui) {
            CsGui screen = (CsGui)screen2;
            screen.close();
            return;
        }
        if (client.currentScreen instanceof ClickGuiScreen) {
            client.currentScreen.close();
            return;
        }
        screen2 = client.currentScreen;
        if (screen2 instanceof DropDownScreen) {
            DropDownScreen dropDown = (DropDownScreen)screen2;
            dropDown.close();
            return;
        }
        if (WorldAnimation.isActive() && client.currentScreen == null) {
            return;
        }
        if (instance != null && Manager.instance.moduleManager != null && (clickGuiOpt = Manager.instance.moduleManager.getByType(ClickGuiModule.class)).isPresent()) {
            clickGuiOpt.get().openGui(client);
            return;
        }
        DropDownScreen.INSTANCE.openGui();
    }

    public static boolean handleClickGuiKeyPressed(MinecraftClient client, int key) {
        if (instance == null || Manager.instance.moduleManager == null || client == null) {
            return false;
        }
        return Manager.instance.moduleManager.getByType(ClickGuiModule.class).filter(module -> module.getBind().getType() == InputType.KEYBOARD && module.getBind().getCode() == key).map(module -> {
            Manager.toggleClickGui(client);
            return true;
        }).orElse(false);
    }

    private void warmClickGuiText() {
        if (this.clickGuiTextWarmed) {
            return;
        }
        this.clickGuiTextWarmed = true;
        ClickGui.warmupText();
    }
}

