package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.post.shaderchams.ShaderChamsRenderer;

public final class ShaderChams
extends Module {
    private static ShaderChams instance;
    private static final String[] MODES;
    private static final int MASK_PLAYER = -65536;
    private static final int MASK_MOB = -16711936;
    private static final int MASK_OTHER = -16776961;
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "Chams shader style.", "Fill", MODES));
    private final BooleanSetting players = this.register(new BooleanSetting("Players", "Apply chams to other players.", true));
    private final BooleanSetting mobs = this.register(new BooleanSetting("Mobs", "Apply chams to mobs and animals.", true));
    private final BooleanSetting others = this.register(new BooleanSetting("Other Entities", "Apply chams to items, arrows, crystals, etc.", false));
    private final BooleanSetting self = this.register(new BooleanSetting("Self", "Apply chams to yourself in third person.", false));
    private final ColorSetting playerColor = this.register(new ColorSetting("Player Color", "Chams color for players.", new Color(120, 60, 255, 255)));
    private final ColorSetting mobColor = this.register(new ColorSetting("Mob Color", "Chams color for mobs.", new Color(60, 255, 170, 255)));
    private final ColorSetting otherColor = this.register(new ColorSetting("Other Color", "Chams color for other entities.", new Color(255, 200, 60, 255)));
    private final NumberSetting outlineWidth = this.register(new NumberSetting("Outline Width", "Outline thickness in pixels.", 2.0, 1.0, 6.0, 0.5));
    private final NumberSetting glowRadius = this.register(new NumberSetting("Glow Radius", "Halo radius in pixels.", 16.0, 4.0, 48.0, 1.0));
    private final NumberSetting glowStrength = this.register(new NumberSetting("Glow Strength", "Halo brightness %.", 100.0, 10.0, 200.0, 5.0));
    private final NumberSetting fillOpacity = this.register(new NumberSetting("Fill Opacity", "Silhouette fill opacity %.", 100.0, 0.0, 100.0, 5.0));
    private final NumberSetting speed = this.register(new NumberSetting("Speed", "Animation speed.", 1.0, 0.0, 5.0, 0.1));

    public ShaderChams() {
        super("ShaderChams", "Shader chams through walls: Glow / Outline / Neon / Rainbow / Ghost / Pulse / Glass / Fill / Gradient / Fresnel.", ModuleCategory.VISUAL);
        instance = this;
        this.playerColor.visibleWhen(() -> !this.mode.is("Rainbow") && (Boolean)this.players.getValue() != false);
        this.mobColor.visibleWhen(() -> !this.mode.is("Rainbow") && (Boolean)this.mobs.getValue() != false);
        this.otherColor.visibleWhen(() -> !this.mode.is("Rainbow") && (Boolean)this.others.getValue() != false);
        this.outlineWidth.visibleWhen(() -> !this.mode.is("Glow") && !this.mode.is("Pulse") && !this.mode.is("Fill"));
        this.glowRadius.visibleWhen(() -> !this.mode.is("Outline") && !this.mode.is("Fill"));
        this.glowStrength.visibleWhen(() -> !this.mode.is("Outline") && !this.mode.is("Fill"));
        this.fillOpacity.visibleWhen(() -> !this.mode.is("Fill"));
        this.speed.visibleWhen(this::isAnimated);
    }

    private boolean isAnimated() {
        return this.mode.is("Rainbow") || this.mode.is("Ghost") || this.mode.is("Pulse");
    }

    public static ShaderChams getInstance() {
        return instance;
    }

    public static boolean isActive() {
        ShaderChams chams = instance;
        return chams != null && chams.isEnabled() && !ShaderChamsRenderer.isDisabledAfterError();
    }

    public static boolean shouldForceGlow(Entity entity) {
        ShaderChams chams = instance;
        if (chams == null || !chams.isEnabled() || entity == null) {
            return false;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || client.world == null) {
            return false;
        }
        if (entity == client.player) {
            return (Boolean)chams.self.getValue() != false && !client.options.getPerspective().isFirstPerson();
        }
        if (entity instanceof PlayerEntity) {
            return (Boolean)chams.players.getValue();
        }
        if (entity instanceof LivingEntity) {
            return (Boolean)chams.mobs.getValue();
        }
        return (Boolean)chams.others.getValue();
    }

    public static int maskColor(Entity entity) {
        if (!ShaderChams.shouldForceGlow(entity)) {
            return 0;
        }
        if (entity instanceof PlayerEntity) {
            return -65536;
        }
        if (entity instanceof LivingEntity) {
            return -16711936;
        }
        return -16776961;
    }

    @Override
    protected void onDisable() {
        ShaderChamsRenderer.clear();
    }

    public void onComposite(Framebuffer main, Framebuffer outlineMask) {
        if (main == null || outlineMask == null || ShaderChams.mc.player == null || ShaderChams.mc.world == null) {
            return;
        }
        int modeId = 0;
        for (int i = 0; i < MODES.length; ++i) {
            if (!this.mode.is(MODES[i])) continue;
            modeId = i;
            break;
        }
        ShaderChamsRenderer.apply(main, outlineMask, modeId, this.isAnimated() ? this.speed.getFloat() : 1.0f, this.playerColor.getValue().getRGB(), this.mobColor.getValue().getRGB(), this.otherColor.getValue().getRGB(), this.outlineWidth.getFloat(), this.glowRadius.getFloat(), this.glowStrength.getFloat() / 100.0f, this.fillOpacity.getFloat() / 100.0f, 0.35f);
    }

    static {
        MODES = new String[]{"Glow", "Outline", "Neon", "Rainbow", "Ghost", "Pulse", "Glass", "Fill", "Gradient", "Fresnel"};
    }
}

