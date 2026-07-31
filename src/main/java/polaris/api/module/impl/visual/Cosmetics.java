package polaris.api.module.impl.visual;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.visual.cosmetics.DashTrailEffect;
import polaris.api.module.impl.visual.cosmetics.JumpCircleEffect;
import polaris.api.module.impl.visual.cosmetics.TotemAngelEffect;
import polaris.api.module.impl.visual.cosmetics.TrailEffect;
import polaris.api.module.impl.visual.cosmetics.WingsEffect;
import polaris.api.settings.Setting;

public final class Cosmetics
extends Module {
    private final JumpCircleEffect jumpCircle = new JumpCircleEffect();
    private final TrailEffect trail = new TrailEffect();
    private final DashTrailEffect dashTrail = new DashTrailEffect();
    private final WingsEffect wings = new WingsEffect();
    private final TotemAngelEffect totemAngel = new TotemAngelEffect();

    public Cosmetics() {
        super("Cosmetics", "Jump circle, trails, dash trail, wings and totem angel.", ModuleCategory.VISUAL);
        this.registerAll(this.jumpCircle.settings());
        this.registerAll(this.trail.settings());
        this.registerAll(this.dashTrail.settings());
        this.registerAll(this.wings.settings());
        this.registerAll(this.totemAngel.settings());
    }

    private void registerAll(List<Setting<?>> settings) {
        for (Setting<?> setting : settings) {
            this.register(setting);
        }
    }

    @Override
    protected void onEnable() {
        this.jumpCircle.onEnable();
    }

    @Override
    protected void onDisable() {
        this.jumpCircle.onDisable();
        this.trail.onDisable();
        this.dashTrail.onDisable();
        this.wings.onDisable();
        this.totemAngel.onDisable();
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (this.dashTrail.isOn()) {
            this.dashTrail.onTick(client);
        }
    }

    @SubscribeEvent
    private void onTickPost(TickEvent.Post event) {
        if (this.jumpCircle.isOn()) {
            this.jumpCircle.onTick(event);
        }
        if (this.trail.isOn()) {
            this.trail.onTick(event);
        }
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (this.totemAngel.isOn()) {
            this.totemAngel.onPacket(event);
        }
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        if (this.jumpCircle.isOn()) {
            this.jumpCircle.onWorldRender(event);
        }
        if (this.trail.isOn()) {
            this.trail.onWorldRender(event);
        }
        if (this.dashTrail.isOn()) {
            this.dashTrail.onWorldRender(event);
        }
        if (this.wings.isOn()) {
            this.wings.onWorldRender(event);
        }
        if (this.totemAngel.isOn()) {
            this.totemAngel.onWorldRender(event);
        }
    }
}

