package polaris.api.module.impl.visual.cosmetics;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import polaris.IMinecraft;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class TrailEffect
implements IMinecraft {
    private static final Identifier FIREFLY = Identifier.of((String)"cataclysm", (String)"textures/features/particles/firefly.png");
    private static final Identifier STAR = Identifier.of((String)"cataclysm", (String)"textures/features/particles/star.png");
    private static final Identifier HEART = Identifier.of((String)"cataclysm", (String)"textures/features/particles/heart.png");
    private static final Identifier SNOW = Identifier.of((String)"cataclysm", (String)"textures/features/particles/snowflake.png");
    private static final Identifier GLOW = Identifier.of((String)"cataclysm", (String)"textures/features/jumpcircle/glowboost.png");
    private final BooleanSetting enabled = new BooleanSetting("Trail", "Glowing trail behind you while moving.", false);
    private final ModeSetting mode = new ModeSetting("Trail Mode", "Trail style.", "Trails", "Particles", "Trails");
    private final ModeSetting particleTexture = new ModeSetting("Trail Particle Texture", "Sprite for particle mode.", "Firefly", "Firefly", "Star", "Heart", "Snow");
    private final BooleanSetting hideFirstPerson = new BooleanSetting("Trail Hide First Person", "Hide trail in first person.", false);
    private final NumberSetting length = new NumberSetting("Trail Length", "Trail point capacity.", 150.0, 50.0, 300.0, 10.0);
    private final NumberSetting pointSize = new NumberSetting("Trail Point Size", "Trail sprite size.", 0.5, 0.1, 2.0, 0.1);
    private final NumberSetting opacity = new NumberSetting("Trail Opacity", "Trail opacity %.", 100.0, 10.0, 100.0, 5.0);
    private final NumberSetting particleCount = new NumberSetting("Trail Particle Count", "Spawn count while moving.", 5.0, 1.0, 10.0, 1.0);
    private final NumberSetting particleSize = new NumberSetting("Trail Particle Size", "Particle scale.", 0.2, 0.1, 3.0, 0.1);
    private final NumberSetting particleSpeed = new NumberSetting("Trail Particle Speed", "Particle velocity.", 1.3, 0.1, 3.0, 0.1);
    private final NumberSetting particleLifetime = new NumberSetting("Trail Particle Lifetime", "Lifetime in ticks.", 40.0, 10.0, 100.0, 5.0);
    private final ModeSetting colorMode = new ModeSetting("Trail Color", "Color mode.", "Rainbow", "Rainbow", "Custom");
    private final ColorSetting customColor = new ColorSetting("Trail Custom Color", "Trail color.", new Color(120, 200, 255, 255));
    private final Deque<Vec3d> trail = new ArrayDeque<Vec3d>();
    private final List<TrailParticle> particles = new ArrayList<TrailParticle>();
    private final Set<RenderLayer> used = new HashSet<RenderLayer>();
    private Vec3d lastPoint;
    private int idleTicks;
    private int moveTicks;

    public TrailEffect() {
        this.particleTexture.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Particles"));
        this.length.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Trails"));
        this.pointSize.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Trails"));
        this.opacity.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Trails"));
        this.particleCount.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Particles"));
        this.particleSize.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Particles"));
        this.particleSpeed.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Particles"));
        this.particleLifetime.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.mode.is("Particles"));
        this.customColor.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.colorMode.is("Custom"));
        this.mode.visibleWhen(this.enabled::getValue);
        this.hideFirstPerson.visibleWhen(this.enabled::getValue);
        this.colorMode.visibleWhen(this.enabled::getValue);
    }

    public List<Setting<?>> settings() {
        return List.of(this.enabled, this.mode, this.particleTexture, this.hideFirstPerson, this.length, this.pointSize, this.opacity, this.particleCount, this.particleSize, this.particleSpeed, this.particleLifetime, this.colorMode, this.customColor);
    }

    public boolean isOn() {
        return (Boolean)this.enabled.getValue();
    }

    public void onDisable() {
        this.trail.clear();
        this.particles.clear();
        this.lastPoint = null;
        this.idleTicks = 0;
        this.moveTicks = 0;
    }

    public void onTick(TickEvent.Post e) {
        if (TrailEffect.mc.player == null || TrailEffect.mc.world == null) {
            return;
        }
        if (this.mode.is("Particles")) {
            this.tickParticles();
        } else {
            this.tickTrail();
        }
    }

    public void onWorldRender(WorldRenderEvent e) {
        if (!((Boolean)this.enabled.getValue()).booleanValue() || TrailEffect.mc.player == null) {
            return;
        }
        if (((Boolean)this.hideFirstPerson.getValue()).booleanValue() && TrailEffect.mc.options.getPerspective().isFirstPerson()) {
            return;
        }
        this.used.clear();
        VertexConsumerProvider.Immediate buf = mc.getBufferBuilders().getEntityVertexConsumers();
        if (this.mode.is("Particles")) {
            this.renderParticles(e.getStack(), buf, e.getPartialTicks());
        } else if (this.trail.size() >= 2) {
            this.renderTrail(e.getStack(), buf);
        }
        for (RenderLayer type : this.used) {
            buf.draw(type);
        }
        this.used.clear();
    }

    private void tickTrail() {
        block6: {
            block5: {
                int max = ((Double)this.length.getValue()).intValue();
                Vec3d now = TrailEffect.mc.player.getEntityPos().add(0.0, (double)TrailEffect.mc.player.getHeight() * 0.5, 0.0);
                if (this.lastPoint == null) {
                    this.trail.addLast(now);
                    this.lastPoint = now;
                    this.idleTicks = 0;
                    return;
                }
                double distSq = this.lastPoint.squaredDistanceTo(now);
                if (!(distSq > 9.0E-6)) break block5;
                int steps = Math.max(1, (int)(distSq / 0.02));
                if (steps > 1000) {
                    steps = 0;
                }
                for (int i = 1; i <= steps; ++i) {
                    this.trail.addLast(this.lastPoint.lerp(now, (double)i / (double)steps));
                }
                this.lastPoint = now;
                this.idleTicks = 0;
                while (this.trail.size() > max) {
                    this.trail.pollFirst();
                }
                break block6;
            }
            ++this.idleTicks;
            if (this.idleTicks <= 2) break block6;
            for (int i = 0; i < 3 && !this.trail.isEmpty(); ++i) {
                this.trail.pollFirst();
            }
        }
    }

    private void tickParticles() {
        boolean moving;
        Vec3d center = TrailEffect.mc.player.getBoundingBox().getCenter();
        Vec3d motion = TrailEffect.mc.player.getVelocity();
        boolean bl = moving = Math.abs(motion.x) > 0.05 || Math.abs(motion.z) > 0.05 || Math.abs(motion.y) > 0.15;
        if (moving) {
            ++this.moveTicks;
            if (this.moveTicks >= 2) {
                this.moveTicks = 0;
                this.spawnParticles(center, motion);
            }
        }
        Iterator<TrailParticle> it = this.particles.iterator();
        while (it.hasNext()) {
            TrailParticle p = it.next();
            p.prev = p.pos;
            --p.life;
            if (p.life <= 0 || p.pos.y <= (double)TrailEffect.mc.world.getBottomY()) {
                it.remove();
                continue;
            }
            float age = 1.0f - (float)p.life / (float)p.maxLife;
            Vec3d vel = p.vel;
            if (age > 0.6f) {
                float t = (age - 0.6f) / 0.4f;
                vel = new Vec3d(vel.x * 0.98, vel.y - 0.003 * (double)t, vel.z * 0.98);
            } else {
                vel = vel.multiply(0.98);
            }
            p.vel = vel;
            p.pos = p.pos.add(vel);
            p.spin += p.spinSpeed;
        }
    }

    private void spawnParticles(Vec3d center, Vec3d motion) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        int n = ((Double)this.particleCount.getValue()).intValue();
        float speed = this.particleSpeed.getFloat();
        Vec3d back = motion.lengthSquared() > 1.0E-6 ? motion.normalize().multiply(-1.0) : Vec3d.ZERO;
        Identifier tex = this.particleTex();
        int lifeBase = ((Double)this.particleLifetime.getValue()).intValue();
        for (int i = 0; i < n; ++i) {
            double ox = r.nextDouble(-0.3, 0.3);
            double oy = r.nextDouble((double)(-TrailEffect.mc.player.getHeight()) / 2.1, (double)TrailEffect.mc.player.getHeight() / 2.0);
            double oz = r.nextDouble(-0.3, 0.3);
            Vec3d pos = center.add(back.x * 0.3 + ox, oy, back.z * 0.3 + oz);
            double a = r.nextDouble(0.0, Math.PI * 2);
            double p = r.nextDouble(-0.7853981633974483, 0.7853981633974483);
            double cp = Math.cos(p);
            double sp = Math.sin(p);
            Vec3d vel = new Vec3d(Math.cos(a) * cp * r.nextDouble(0.02, 0.06) * (double)speed, sp * r.nextDouble(0.02, 0.06) * (double)speed, Math.sin(a) * cp * r.nextDouble(0.02, 0.06) * (double)speed);
            int life = r.nextInt(Math.max(1, lifeBase / 2), Math.max(2, lifeBase));
            float size = this.particleSize.getFloat() * r.nextFloat(0.7f, 1.3f);
            this.particles.add(new TrailParticle(pos, vel, life, size, this.color(i * 10), tex, r.nextFloat(360.0f), r.nextFloat(-2.0f, 2.0f)));
        }
    }

    private void renderTrail(MatrixStack stack, VertexConsumerProvider.Immediate buf) {
        Camera camera = TrailEffect.mc.gameRenderer.getCamera();
        Vec3d cam = camera.getCameraPos();
        Quaternionf rot = camera.getRotation();
        float size = this.pointSize.getFloat();
        float op = this.opacity.getFloat() / 100.0f * 0.85f;
        int i = 0;
        int total = this.trail.size();
        for (Vec3d point : this.trail) {
            float t = (float)i / (float)Math.max(1, total);
            float a = t * t * op;
            if (a >= 0.02f) {
                float s = size * (0.2f + t * 0.8f);
                int col = ColorUtil.multAlpha(this.color(i * 2), a);
                this.billboard(stack, buf, FIREFLY, point.subtract(cam), rot, s * 1.8f, ColorUtil.multAlpha(col, 0.4f));
                this.billboard(stack, buf, FIREFLY, point.subtract(cam), rot, s, col);
            }
            ++i;
        }
    }

    private void renderParticles(MatrixStack stack, VertexConsumerProvider.Immediate buf, float pt) {
        Camera camera = TrailEffect.mc.gameRenderer.getCamera();
        Vec3d cam = camera.getCameraPos();
        Quaternionf rot = camera.getRotation();
        for (TrailParticle p : this.particles) {
            float age = 1.0f - (float)p.life / (float)p.maxLife;
            float a = age < 0.2f ? age / 0.2f : (age > 0.75f ? (1.0f - age) / 0.25f : 1.0f);
            Vec3d pos = p.prev.lerp(p.pos, (double)pt).subtract(cam);
            int col = ColorUtil.multAlpha(p.color, Math.max(0.0f, Math.min(1.0f, a)));
            this.billboard(stack, buf, GLOW, pos, rot, p.size * 1.7f, ColorUtil.multAlpha(col, 0.25f));
            this.billboardSpin(stack, buf, p.tex, pos, rot, p.size, col, p.spin);
        }
    }

    private void billboard(MatrixStack stack, VertexConsumerProvider.Immediate buf, Identifier tex, Vec3d rel, Quaternionf rot, float half, int color) {
        stack.push();
        stack.translate(rel.x, rel.y, rel.z);
        stack.multiply((Quaternionfc)rot);
        this.quad(buf, stack.peek(), tex, half, color);
        stack.pop();
    }

    private void billboardSpin(MatrixStack stack, VertexConsumerProvider.Immediate buf, Identifier tex, Vec3d rel, Quaternionf rot, float half, int color, float spin) {
        stack.push();
        stack.translate(rel.x, rel.y, rel.z);
        stack.multiply((Quaternionfc)rot);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(spin));
        this.quad(buf, stack.peek(), tex, half, color);
        stack.pop();
    }

    private void quad(VertexConsumerProvider.Immediate buf, MatrixStack.Entry pose, Identifier tex, float half, int color) {
        if (half <= 1.0E-4f || ColorUtil.getAlpha(color) <= 0) {
            return;
        }
        RenderLayer type = ClientPipelines.WORLD_PARTICLES_GLOW.apply(tex);
        this.used.add(type);
        VertexConsumer c = buf.getBuffer(type);
        WorldVertex.textured(c, pose, -half, -half, 0.0f, 0.0f, 0.0f, color);
        WorldVertex.textured(c, pose, half, -half, 0.0f, 1.0f, 0.0f, color);
        WorldVertex.textured(c, pose, half, half, 0.0f, 1.0f, 1.0f, color);
        WorldVertex.textured(c, pose, -half, half, 0.0f, 0.0f, 1.0f, color);
    }

    private Identifier particleTex() {
        return switch ((String)this.particleTexture.getValue()) {
            case "Star" -> STAR;
            case "Heart" -> HEART;
            case "Snow" -> SNOW;
            default -> FIREFLY;
        };
    }

    private int color(int offset) {
        if (this.colorMode.is("Custom")) {
            return this.customColor.getValue().getRGB();
        }
        float hue = (float)((System.currentTimeMillis() + (long)offset * 20L) % 3000L) / 3000.0f;
        return Color.HSBtoRGB(hue, 0.7f, 1.0f) | 0xFF000000;
    }

    private static final class TrailParticle {
        Vec3d pos;
        Vec3d prev;
        Vec3d vel;
        int life;
        final int maxLife;
        final float size;
        final int color;
        final Identifier tex;
        float spin;
        final float spinSpeed;

        TrailParticle(Vec3d pos, Vec3d vel, int life, float size, int color, Identifier tex, float spin, float spinSpeed) {
            this.pos = pos;
            this.prev = pos;
            this.vel = vel;
            this.life = life;
            this.maxLife = life;
            this.size = size;
            this.color = color;
            this.tex = tex;
            this.spin = spin;
            this.spinSpeed = spinSpeed;
        }
    }
}

