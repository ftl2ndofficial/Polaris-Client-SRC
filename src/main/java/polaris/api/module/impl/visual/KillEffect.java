package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import org.joml.Matrix4f;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.AttackEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.ModuleManager;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.visual.frageffect.FragEffectDeathMemoryTracker;
import polaris.api.module.impl.visual.frageffect.FragEffectEasing;
import polaris.api.module.impl.visual.frageffect.FragEffectParticleSystem;
import polaris.api.module.impl.visual.frageffect.FragEffectScanRenderer;
import polaris.api.module.impl.visual.frageffect.FragEffectSoundQueue;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.manager.Manager;
import polaris.utils.render.RenderCompatibility;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.repository.friend.FriendUtils;
import polaris.utils.sounds.SoundManager;

public class KillEffect
extends Module {
    private static final long BASE_EFFECT_DURATION_MS = 5200L;
    private static final String VIGNETTE_TEXTURE = "cataclysm:textures/effects/frag/lightarroundscreen_alpha.png";
    private static KillEffect instance;
    private final FragEffectSoundQueue soundQueue = new FragEffectSoundQueue();
    private final FragEffectDeathMemoryTracker deathMemoryTracker = new FragEffectDeathMemoryTracker();
    private final FragEffectParticleSystem particleSystem = new FragEffectParticleSystem();
    private final NumberSetting speed = this.register(new NumberSetting("Speed", "Controls effect playback speed.", 100.0, 25.0, 200.0, 1.0));
    private final ColorSetting effectColor = this.register(new ColorSetting("Color", "Primary kill effect color.", new Color(-50116, true)));
    private final MultiModeSetting effectTargets = this.register(new MultiModeSetting("Targets", "Entities that can trigger the kill effect.", new String[]{"Players", "Friends", "Mobs", "Animals"}, "Players", "Friends", "Mobs", "Animals"));
    private final BooleanSetting screenOverlay = this.register(new BooleanSetting("Screen Overlay", "Shows the screen vignette during the kill effect.", true));
    private final BooleanSetting scanlines = this.register(new BooleanSetting("Scanlines", "Shows scan stripes inside the wave.", true));
    private final BooleanSetting changeSaturation = this.register(new BooleanSetting("Change Saturation", "Temporarily lowers world saturation during the effect.", false));
    private boolean animate;
    private long effectStartMillis = System.currentTimeMillis();
    private float activeEffectSpeedMultiplier = 1.0f;

    public KillEffect() {
        super("Kill Effect", "Kill effect with vignette, scan wave, particles and sounds.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static KillEffect getInstance() {
        return instance;
    }

    public static KillEffect getInstanceIfReady() {
        ModuleManager modules = Manager.getModules();
        if (modules == null) {
            return null;
        }
        return modules.getByType(KillEffect.class).orElse(instance);
    }

    @SubscribeEvent
    private void onAttack(AttackEvent event) {
        Entity entity = event.getTarget();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        LivingEntity target = (LivingEntity)entity;
        if (!target.isAlive() || target.getHealth() <= 0.0f || !this.shouldTriggerFor(target)) {
            return;
        }
        this.deathMemoryTracker.remember(target, true);
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        if (KillEffect.mc.player == null || KillEffect.mc.world == null) {
            this.resetState();
            return;
        }
        LivingEntity auraTarget = AuraModule.target;
        if (auraTarget != null && auraTarget.isAlive() && auraTarget.getHealth() > 0.0f && this.shouldTriggerFor(auraTarget)) {
            this.deathMemoryTracker.remember(auraTarget, true);
        }
        this.deathMemoryTracker.tick(this::onTrackedKill);
        this.particleSystem.tick();
        this.soundQueue.tick();
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        this.particleSystem.render(event.getPartialTicks());
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        this.drawVignette();
    }

    @Override
    protected void onDisable() {
        this.resetState();
    }

    public void onAfterTranslucent(Framebuffer renderTarget, Matrix4f projectionMatrix, Matrix4f positionMatrix, Vec3d cameraPos) {
        if (!this.isEnabled()) {
            return;
        }
        if (RenderCompatibility.shouldDisableFragEffectScanShader() || FragEffectScanRenderer.isDisabledAfterError()) {
            return;
        }
        FragEffectScanRenderer.render(renderTarget, projectionMatrix, positionMatrix, cameraPos, this.activeEffectSpeedMultiplier, this.c1(), this.c2(), this.c3(), this.c4(), this.c5(), this.c6(), this.c7(), this.c8());
    }

    public static float getWorldSaturationMultiplier() {
        KillEffect module = KillEffect.getInstanceIfReady();
        if (module == null || !module.isEnabled() || !((Boolean)module.changeSaturation.getValue()).booleanValue()) {
            return 1.0f;
        }
        float pulse = module.transientEnvelope(1950L, 260L, 760L);
        if (pulse <= 0.0f) {
            return 1.0f;
        }
        return Math.clamp(1.0f - pulse, 0.0f, 1.0f);
    }

    private void drawVignette() {
        if (!((Boolean)this.screenOverlay.getValue()).booleanValue()) {
            return;
        }
        float effectProgress = this.effectProgress();
        if (effectProgress <= 0.0f) {
            return;
        }
        float alphaProgress = this.effectEnvelope(380L, 1100L);
        if (alphaProgress <= 0.0f) {
            return;
        }
        float scaleAnimation = FragEffectEasing.quintOut(effectProgress);
        float scaleProgress = Math.min((scaleAnimation > 0.5f ? 1.0f - scaleAnimation : scaleAnimation) * 4.25f, 1.0f);
        float width = mc.getWindow().getScaledWidth();
        float height = mc.getWindow().getScaledHeight();
        float extendX = width * 0.5f * (1.0f - scaleProgress);
        float extendY = height * 0.5f * (1.0f - scaleProgress);
        int color = ColorUtil.withAlpha(ColorUtil.interpolateColor(KillEffect.lighten(this.accent(), 0.22f), ColorUtil.WHITE, effectProgress), Math.round(80.0f * alphaProgress));
        Render2D.image(VIGNETTE_TEXTURE, -extendX, -extendY, width + extendX * 2.0f, height + extendY * 2.0f, 0.0f, color);
    }

    private void onTrackedKill(LivingEntity entity) {
        if (!this.matchesEffectTarget(entity)) {
            return;
        }
        Vec3d killPosition = entity.getEyePos();
        float effectSpeed = this.speedMultiplier();
        this.restartEffect(effectSpeed);
        FragEffectScanRenderer.ping(killPosition, effectSpeed);
        this.particleSystem.spawnBurst(killPosition, 480, 900, 1.9f, 22, 0.012f);
        this.scheduleCharmSounds();
    }

    private void scheduleCharmSounds() {
        long offset = this.scaleDuration(150L);
        this.soundQueue.schedule(SoundManager.FRAG_EFFECT_PULSE, 0L, 1.0f);
        this.soundQueue.schedule(SoundManager.FRAG_EFFECT_KNOCK_MAIN, offset, 1.0f);
        this.soundQueue.schedule(SoundManager.FRAG_EFFECT_SPARKS_COLLISION, offset * 2L, 0.2f);
        this.soundQueue.schedule(SoundManager.FRAG_EFFECT_ECHO_MAIN, offset * 3L, 0.6f);
    }

    private void restartEffect(float effectSpeedMultiplier) {
        this.animate = true;
        this.activeEffectSpeedMultiplier = Math.clamp(effectSpeedMultiplier, 0.25f, 2.0f);
        this.effectStartMillis = System.currentTimeMillis();
    }

    private boolean shouldTriggerFor(LivingEntity entity) {
        return entity != null && entity != KillEffect.mc.player && entity.isAlive() && entity.getHealth() > 0.0f && this.matchesEffectTarget(entity);
    }

    private boolean matchesEffectTarget(LivingEntity entity) {
        if (entity == null || entity == KillEffect.mc.player) {
            return false;
        }
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity)entity;
            if (FriendUtils.isFriend((Entity)player)) {
                return this.effectTargets.isSelected("Friends");
            }
            return this.effectTargets.isSelected("Players");
        }
        if (entity instanceof AnimalEntity) {
            return this.effectTargets.isSelected("Animals");
        }
        if (entity instanceof MobEntity) {
            return this.effectTargets.isSelected("Mobs");
        }
        return false;
    }

    private float effectProgress() {
        float progress;
        long duration = this.effectDurationMs();
        float f = progress = this.animate ? Math.min((float)this.elapsedMillis() / (float)duration, 1.0f) : 0.0f;
        if (progress >= 1.0f) {
            this.animate = false;
        }
        return progress;
    }

    private float effectEnvelope(long attackMs, long releaseMs) {
        if (!this.animate) {
            return 0.0f;
        }
        long duration = this.effectDurationMs();
        long elapsed = Math.min(this.elapsedMillis(), duration);
        if (elapsed <= 0L) {
            return 0.0f;
        }
        long attack = Math.clamp(this.scaleDuration(attackMs), 1L, duration);
        long release = Math.clamp(this.scaleDuration(releaseMs), 1L, duration);
        long releaseStart = Math.max(duration - release, attack);
        if (elapsed < attack) {
            return FragEffectEasing.sineOut((float)elapsed / (float)attack);
        }
        if (elapsed >= releaseStart) {
            float releaseProgress = Math.clamp((float)(elapsed - releaseStart) / (float)release, 0.0f, 1.0f);
            return 1.0f - FragEffectEasing.sineInOut(releaseProgress);
        }
        return 1.0f;
    }

    private float transientEnvelope(long totalMs, long attackMs, long releaseMs) {
        if (!this.animate) {
            return 0.0f;
        }
        long duration = this.effectDurationMs();
        long total = Math.clamp(this.scaleDuration(totalMs), 1L, duration);
        long elapsed = Math.min(this.elapsedMillis(), total);
        if (elapsed <= 0L) {
            return 0.0f;
        }
        long attack = Math.clamp(this.scaleDuration(attackMs), 1L, total);
        long release = Math.clamp(this.scaleDuration(releaseMs), 1L, total);
        long releaseStart = Math.max(total - release, attack);
        if (elapsed < attack) {
            return FragEffectEasing.sineOut((float)elapsed / (float)attack);
        }
        if (elapsed >= releaseStart) {
            float releaseProgress = Math.clamp((float)(elapsed - releaseStart) / (float)release, 0.0f, 1.0f);
            return 1.0f - FragEffectEasing.sineInOut(releaseProgress);
        }
        return 1.0f;
    }

    private void resetState() {
        this.animate = false;
        this.activeEffectSpeedMultiplier = this.speedMultiplier();
        this.soundQueue.clear();
        this.deathMemoryTracker.clear();
        this.particleSystem.clear();
        FragEffectScanRenderer.clear();
    }

    private long elapsedMillis() {
        return System.currentTimeMillis() - this.effectStartMillis;
    }

    private int accent() {
        Color color = this.effectColor.getValue();
        return ColorUtil.rgba(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    private float speedMultiplier() {
        return Math.clamp(this.speed.getFloat() / 100.0f, 0.25f, 2.0f);
    }

    private long effectDurationMs() {
        return this.scaleDuration(5200L);
    }

    private long scaleDuration(long durationMs) {
        return this.scaleDuration(durationMs, this.activeEffectSpeedMultiplier);
    }

    private long scaleDuration(long durationMs, float speedMultiplier) {
        if (durationMs <= 0L) {
            return 0L;
        }
        return Math.max(1L, (long)Math.round((float)durationMs / Math.clamp(speedMultiplier, 0.25f, 2.0f)));
    }

    private int c1() {
        return KillEffect.lighten(this.accent(), 0.45f);
    }

    private int c2() {
        return KillEffect.lighten(this.accent(), 0.18f);
    }

    private int c3() {
        return KillEffect.darken(this.accent(), 0.18f);
    }

    private int c4() {
        return (Boolean)this.scanlines.getValue() != false ? KillEffect.lighten(this.accent(), 0.6f) : 0;
    }

    private int c5() {
        return KillEffect.lighten(this.accent(), 0.7f);
    }

    private int c6() {
        return ColorUtil.interpolateColor(this.accent(), ColorUtil.WHITE, 0.28f);
    }

    private int c7() {
        return KillEffect.darken(this.accent(), 0.08f);
    }

    private int c8() {
        return (Boolean)this.scanlines.getValue() != false ? KillEffect.darken(this.accent(), 0.35f) : 0;
    }

    private static int lighten(int color, float amount) {
        float clamped = Math.clamp(amount, 0.0f, 1.0f);
        int red = ColorUtil.getRed(color);
        int green = ColorUtil.getGreen(color);
        int blue = ColorUtil.getBlue(color);
        int alpha = ColorUtil.getAlpha(color);
        return ColorUtil.rgba(Math.clamp((long)Math.round((float)red + (float)(255 - red) * clamped), 0, 255), Math.clamp((long)Math.round((float)green + (float)(255 - green) * clamped), 0, 255), Math.clamp((long)Math.round((float)blue + (float)(255 - blue) * clamped), 0, 255), alpha);
    }

    private static int darken(int color, float amount) {
        float factor = 1.0f - Math.clamp(amount, 0.0f, 1.0f);
        return ColorUtil.rgba(Math.clamp((long)Math.round((float)ColorUtil.getRed(color) * factor), 0, 255), Math.clamp((long)Math.round((float)ColorUtil.getGreen(color) * factor), 0, 255), Math.clamp((long)Math.round((float)ColorUtil.getBlue(color) * factor), 0, 255), ColorUtil.getAlpha(color));
    }
}

