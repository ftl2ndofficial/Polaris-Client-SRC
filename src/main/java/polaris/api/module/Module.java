package polaris.api.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import polaris.IMinecraft;
import polaris.api.drag.impl.DynamicIsland;
import polaris.api.events.bus.EventBus;
import polaris.api.events.impl.ModuleToggleEvent;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleStateListener;
import polaris.api.module.exception.ModuleException;
import polaris.api.settings.Setting;
import polaris.api.settings.bind.KeyBind;
import polaris.api.settings.impl.BindSetting;
import polaris.manager.Manager;

public abstract class Module
implements IMinecraft {
    private String name;
    private String description;
    private ModuleCategory category;
    private final List<Setting<?>> settings = new ArrayList();
    private final List<Setting<?>> settingsView = Collections.unmodifiableList(this.settings);
    private final List<ModuleStateListener> listeners = new CopyOnWriteArrayList<ModuleStateListener>();
    private final BindSetting bindSetting = new BindSetting("Bind", "Module key bind.", KeyBind.NONE, false);
    private EventBus eventBus;
    private boolean enabled;
    private boolean hidden;
    private boolean starred;

    protected Module() {
        this.bindSetting.addListener((changedSetting, oldValue, newValue) -> this.notifyChanged());
    }

    protected Module(String name, String description, ModuleCategory category) {
        this();
        this.configure(name, description, category);
    }

    final void configure(String name, String description, ModuleCategory category) {
        if (name == null || name.isBlank()) {
            throw new ModuleException("Module name cannot be empty");
        }
        this.name = name;
        this.description = description == null ? "" : description;
        this.category = category == null ? ModuleCategory.MISC : category;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final List<Setting<?>> getSettings() {
        return this.settingsView;
    }

    public final BindSetting getBindSetting() {
        return this.bindSetting;
    }

    public final KeyBind getBind() {
        return (KeyBind)this.bindSetting.getValue();
    }

    public final void setBind(KeyBind bind) {
        this.bindSetting.setValue(bind);
    }

    public final boolean isEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean enabled) {
        if (this.enabled == enabled) {
            return;
        }
        this.enabled = enabled;
        if (enabled) {
            if (this.eventBus != null) {
                this.eventBus.register(this);
            }
            this.onEnable();
        } else {
            this.onDisable();
            if (this.eventBus != null) {
                this.eventBus.unregister(this);
            }
        }
        Manager.postEvent(new ModuleToggleEvent(this, enabled));
        DynamicIsland.notifyModuleToggle(this.name, enabled);
        this.notifyChanged();
    }

    public final void toggle() {
        this.setEnabled(!this.enabled);
    }

    public final boolean isHidden() {
        return this.hidden;
    }

    public final void setHidden(boolean hidden) {
        if (this.hidden == hidden) {
            return;
        }
        this.hidden = hidden;
        this.notifyChanged();
    }

    public final boolean isStarred() {
        return this.starred;
    }

    public final void setStarred(boolean starred) {
        if (this.starred == starred) {
            return;
        }
        this.starred = starred;
        this.notifyChanged();
    }

    public final void addStateListener(ModuleStateListener listener) {
        if (listener != null) {
            this.listeners.add(listener);
        }
    }

    public final void initialize(EventBus eventBus) {
        this.eventBus = eventBus;
        if (this.enabled && eventBus != null) {
            eventBus.register(this);
        }
    }

    public void onTick(MinecraftClient client) {
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    protected final <S extends Setting<?>> S register(S setting) {
        if (setting == null) {
            throw new ModuleException("Cannot register null setting in " + this.name);
        }
        this.settings.add(setting);
        setting.addListener((changedSetting, oldValue, newValue) -> this.notifyChanged());
        return setting;
    }

    private void notifyChanged() {
        for (ModuleStateListener listener : this.listeners) {
            listener.onChanged(this);
        }
    }
}

