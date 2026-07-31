package polaris.api.module.impl.visual;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class DamageParticles
extends Module {
    private static DamageParticles instance;
    private final NumberSetting textSize = this.register(new NumberSetting("Text Size", "Damage number size.", 9.0, 4.0, 22.0, 0.5));
    private final NumberSetting riseSpeed = this.register(new NumberSetting("Rise Speed", "How fast numbers rise.", 0.55, 0.1, 2.0, 0.05));
    private final NumberSetting lifetime = this.register(new NumberSetting("Lifetime", "Number lifetime ms.", 1400.0, 400.0, 4000.0, 50.0));
    private final NumberSetting spread = this.register(new NumberSetting("Spread", "Horizontal spawn spread.", 0.35, 0.0, 1.2, 0.05));
    private final BooleanSetting showHeal = this.register(new BooleanSetting("Show Heal", "Show heal numbers.", true));
    private final BooleanSetting showDamage = this.register(new BooleanSetting("Show Damage", "Show damage numbers.", true));
    private final BooleanSetting outline = this.register(new BooleanSetting("Outline", "Draw dark outline behind numbers.", true));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Track entities within blocks.", 48.0, 8.0, 96.0, 1.0));
    private final List<FloatingText> texts = new ArrayList<FloatingText>();
    private final Map<UUID, Float> prevHealth = new HashMap<UUID, Float>();
    private final Map<UUID, Float> prevAbsorption = new HashMap<UUID, Float>();
    private long lastFrameNs = System.nanoTime();

    public DamageParticles() {
        super("DamageParticles", "Floating damage/heal numbers.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static DamageParticles getInstance() {
        return instance;
    }

    @Override
    protected void onDisable() {
        this.texts.clear();
        this.prevHealth.clear();
        this.prevAbsorption.clear();
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        if (DamageParticles.mc.world == null || DamageParticles.mc.player == null) {
            this.prevHealth.clear();
            this.prevAbsorption.clear();
            this.texts.clear();
            return;
        }
        double r = (Double)this.range.getValue();
        for (LivingEntity entity : DamageParticles.mc.world.getEntitiesByClass(LivingEntity.class, DamageParticles.mc.player.getBoundingBox().expand(r), e -> e != null && e.isAlive())) {
            UUID id2 = entity.getUuid();
            float health = entity.getHealth();
            float absorption = entity.getAbsorptionAmount();
            float total = health + absorption;
            Float oldTotal = null;
            Float oldH = this.prevHealth.get(id2);
            Float oldA = this.prevAbsorption.get(id2);
            if (oldH != null && oldA != null) {
                oldTotal = Float.valueOf(oldH.floatValue() + oldA.floatValue());
            }
            if (oldTotal != null) {
                float amount;
                float diff = total - oldTotal.floatValue();
                if (diff < -0.05f && ((Boolean)this.showDamage.getValue()).booleanValue()) {
                    amount = -diff;
                    if (amount >= 0.25f) {
                        this.spawnText(entity, DamageParticles.formatAmount(amount, true), -46518, true);
                    }
                } else if (diff > 0.05f && ((Boolean)this.showHeal.getValue()).booleanValue() && (amount = diff) >= 0.25f) {
                    this.spawnText(entity, DamageParticles.formatAmount(amount, false), -11731078, false);
                }
            }
            this.prevHealth.put(id2, Float.valueOf(health));
            this.prevAbsorption.put(id2, Float.valueOf(absorption));
        }
        this.prevHealth.keySet().removeIf(id -> {
            if (DamageParticles.mc.world.getEntitiesByClass(LivingEntity.class, DamageParticles.mc.player.getBoundingBox().expand(r + 4.0), e -> e.getUuid().equals(id)).isEmpty()) {
                this.prevAbsorption.remove(id);
                return true;
            }
            return false;
        });
    }

    private static String formatAmount(float amount, boolean damage) {
        String sign;
        String string = sign = damage ? "-" : "+";
        if (amount >= 10.0f || Math.abs(amount - (float)Math.round(amount)) < 0.05f) {
            return sign + Math.round(amount);
        }
        return sign + String.format(Locale.US, "%.1f", Float.valueOf(amount));
    }

    private void spawnText(LivingEntity entity, String text, int color, boolean damage) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        double sp = (Double)this.spread.getValue();
        double x = entity.getX() + (rng.nextDouble() - 0.5) * sp * 2.0;
        double y = entity.getY() + (double)entity.getHeight() * (0.75 + rng.nextDouble() * 0.35);
        double z = entity.getZ() + (rng.nextDouble() - 0.5) * sp * 2.0;
        long life = ((Double)this.lifetime.getValue()).longValue() + rng.nextLong(0L, 280L);
        float vx = (float)((rng.nextDouble() - 0.5) * 0.25);
        float vz = (float)((rng.nextDouble() - 0.5) * 0.25);
        float pop = damage ? 1.18f : 1.08f;
        this.texts.add(new FloatingText(x, y, z, vx, vz, text, color, life, pop));
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (this.texts.isEmpty() || DamageParticles.mc.world == null || DamageParticles.mc.player == null) {
            return;
        }
        if (event.getLayer() != DrawEvent.Layer.GAME && event.getLayer() != DrawEvent.Layer.CHAT_OVERLAY) {
            return;
        }
        long now = System.nanoTime();
        float dt = Math.min(0.05f, (float)(now - this.lastFrameNs) / 1.0E9f);
        this.lastFrameNs = now;
        float rise = this.riseSpeed.getFloat() * dt;
        Iterator<FloatingText> it = this.texts.iterator();
        while (it.hasNext()) {
            FloatingText ft = it.next();
            ft.ageMs += dt * 1000.0f;
            ft.y += (double)rise;
            ft.x += (double)(ft.vx * dt);
            ft.z += (double)(ft.vz * dt);
            if (!(ft.ageMs >= ft.lifetimeMs)) continue;
            it.remove();
        }
        EspGeometry.ProjectionContext ctx = EspGeometry.createProjectionContext(mc, event.getPartialTicks());
        if (ctx == null) {
            return;
        }
        float size = this.textSize.getFloat();
        for (FloatingText ft : this.texts) {
            EspGeometry.ScreenPoint sp;
            float fadeOut;
            float progress = MathHelper.clamp((float)(ft.ageMs / ft.lifetimeMs), (float)0.0f, (float)1.0f);
            float fadeIn = MathHelper.clamp((float)(progress / 0.12f), (float)0.0f, (float)1.0f);
            float alpha = fadeIn * (fadeOut = 1.0f - MathHelper.clamp((float)((progress - 0.55f) / 0.45f), (float)0.0f, (float)1.0f));
            if (alpha <= 0.02f || (sp = EspGeometry.projectWorldToScreenSpace(ft.x, ft.y, ft.z, ctx)) == null) continue;
            float pop = 1.0f + (ft.popScale - 1.0f) * (1.0f - DamageParticles.easeOutCubic(Math.min(1.0f, progress / 0.2f)));
            float scale = size * pop * (1.0f - progress * 0.12f);
            float tw = Render2D.textWidth(FontType.SEMIBOLD, ft.text, scale);
            float tx = (float)sp.x() - tw * 0.5f;
            float ty = (float)sp.y() - scale * 0.5f - progress * 18.0f;
            int a = Math.round(255.0f * alpha);
            int col = ft.color & 0xFFFFFF | a << 24;
            if (((Boolean)this.outline.getValue()).booleanValue()) {
                int shadow = Math.round((float)a * 0.75f) << 24;
                Render2D.text(FontType.SEMIBOLD, ft.text, tx + 0.8f, ty + 0.8f, scale, shadow);
                Render2D.text(FontType.SEMIBOLD, ft.text, tx - 0.6f, ty, scale, shadow);
                Render2D.text(FontType.SEMIBOLD, ft.text, tx + 0.6f, ty, scale, shadow);
                Render2D.text(FontType.SEMIBOLD, ft.text, tx, ty - 0.6f, scale, shadow);
            }
            Render2D.text(FontType.SEMIBOLD, ft.text, tx, ty, scale, col);
        }
    }

    private static float easeOutCubic(float t) {
        float c = 1.0f - t;
        return 1.0f - c * c * c;
    }

    private static final class FloatingText {
        double x;
        double y;
        double z;
        float vx;
        float vz;
        final String text;
        final int color;
        final float lifetimeMs;
        final float popScale;
        float ageMs;

        FloatingText(double x, double y, double z, float vx, float vz, String text, int color, long lifetime, float popScale) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.vx = vx;
            this.vz = vz;
            this.text = text;
            this.color = color;
            this.lifetimeMs = lifetime;
            this.popScale = popScale;
        }
    }
}

