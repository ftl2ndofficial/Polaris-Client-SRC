package polaris.api.module.impl.visual.cosmetics;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import polaris.IMinecraft;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;
import polaris.utils.repository.friend.FriendUtils;

public final class DashTrailEffect
implements IMinecraft {
    private static final Identifier CIRCLE = Identifier.of((String)"cataclysm", (String)"textures/masks/circle.png");
    private static final Identifier GLOW = Identifier.of((String)"cataclysm", (String)"textures/masks/glow.png");
    private static final Identifier BLOOM = Identifier.of((String)"cataclysm", (String)"textures/features/dashtrail/dashbloom.png");
    private static final double MIN_SPEED = 0.06;
    private static final int MAX_POINTS = 480;
    private static final int CLIENT_A = ColorUtil.rgba(127, 242, 255, 255);
    private static final int CLIENT_B = ColorUtil.rgba(255, 50, 150, 255);
    private final Random random = new Random();
    private final List<TrailPoint> points = new ArrayList<TrailPoint>();
    private final Map<Integer, Vec3d> lastPositions = new HashMap<Integer, Vec3d>();
    private final Set<Integer> seenIds = new HashSet<Integer>();
    private final Set<RenderLayer> usedTypes = new HashSet<RenderLayer>();
    private final BooleanSetting enabled = new BooleanSetting("Dash Trail", "3D circular trail behind moving players.", false);
    private final BooleanSetting self = new BooleanSetting("Dash Self", "Draw trail for you.", true);
    private final BooleanSetting players = new BooleanSetting("Dash Players", "Draw trail for other players.", false);
    private final BooleanSetting friends = new BooleanSetting("Dash Friends", "Draw trail for friends.", true);
    private final ModeSetting colorMode = new ModeSetting("Dash Color Mode", "Trail color mode.", "Client", "Client", "Custom", "Rainbow", "Random");
    private final ColorSetting customColor = new ColorSetting("Dash Color", "Custom trail color.", new Color(140, 200, 255, 255));
    private final NumberSetting lifetimeMs = new NumberSetting("Dash Lifetime", "How long each circle lives (ms).", 900.0, 200.0, 2500.0, 50.0);
    private final NumberSetting startSize = new NumberSetting("Dash Start Size", "Circle size at spawn.", 0.38, 0.12, 1.2, 0.02);
    private final NumberSetting endSize = new NumberSetting("Dash End Size", "Circle size at death (smaller = taper).", 0.06, 0.01, 0.6, 0.01);
    private final NumberSetting density = new NumberSetting("Dash Density", "How many circles spawn while moving.", 1.0, 0.3, 3.0, 0.1);
    private final NumberSetting spread = new NumberSetting("Dash Spread", "Random offset around the body.", 0.12, 0.0, 0.45, 0.01);
    private final NumberSetting height = new NumberSetting("Dash Height", "Vertical spawn bias (0 = feet, 1 = head).", 0.45, 0.0, 1.0, 0.05);
    private final NumberSetting maxDistance = new NumberSetting("Dash Max Distance", "Max distance to render others.", 30.0, 10.0, 100.0, 1.0);
    private final BooleanSetting softGlow = new BooleanSetting("Dash Soft Glow", "Extra bloom around circles.", true);
    private final BooleanSetting doubleLayer = new BooleanSetting("Dash Double Layer", "Core circle + outer glow.", true);
    private final NumberSetting opacity = new NumberSetting("Dash Opacity", "Overall trail opacity.", 0.9, 0.2, 1.0, 0.05);

    public DashTrailEffect() {
        this.colorMode.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.customColor.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.colorMode.is("Custom") && this.anyTarget());
        this.lifetimeMs.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.startSize.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.endSize.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.density.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.spread.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.height.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.maxDistance.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && ((Boolean)this.players.getValue() != false || (Boolean)this.friends.getValue() != false));
        this.softGlow.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.doubleLayer.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.opacity.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.anyTarget());
        this.self.visibleWhen(this.enabled::getValue);
        this.players.visibleWhen(this.enabled::getValue);
        this.friends.visibleWhen(this.enabled::getValue);
    }

    public List<Setting<?>> settings() {
        return List.of(this.enabled, this.self, this.players, this.friends, this.colorMode, this.customColor, this.lifetimeMs, this.startSize, this.endSize, this.density, this.spread, this.height, this.maxDistance, this.softGlow, this.doubleLayer, this.opacity);
    }

    public boolean isOn() {
        return (Boolean)this.enabled.getValue();
    }

    public void onDisable() {
        this.points.clear();
        this.lastPositions.clear();
        this.usedTypes.clear();
    }

    public void onTick(MinecraftClient client) {
        if (client == null || client.world == null || client.player == null) {
            this.points.clear();
            this.lastPositions.clear();
            return;
        }
        long now = System.currentTimeMillis();
        this.points.removeIf(p -> p.dead(now));
        if (!this.anyTarget()) {
            this.lastPositions.clear();
            return;
        }
        this.seenIds.clear();
        for (PlayerEntity player : client.world.getPlayers()) {
            if (!this.isTarget(player, client)) continue;
            this.seenIds.add(player.getId());
            this.track(player, now);
        }
        this.lastPositions.keySet().removeIf(id -> !this.seenIds.contains(id));
        for (TrailPoint p2 : this.points) {
            p2.tick();
        }
        this.trim();
    }

    public void onWorldRender(WorldRenderEvent event) {
        long now = System.currentTimeMillis();
        this.points.removeIf(p -> p.dead(now));
        if (this.points.isEmpty() || DashTrailEffect.mc.gameRenderer == null) {
            return;
        }
        MatrixStack stack = event.getStack();
        VertexConsumerProvider.Immediate provider = mc.getBufferBuilders().getEntityVertexConsumers();
        Vec3d cam = DashTrailEffect.mc.gameRenderer.getCamera().getCameraPos();
        Quaternionf camRot = DashTrailEffect.mc.gameRenderer.getCamera().getRotation();
        float pt = event.getPartialTicks();
        float globalAlpha = this.opacity.getFloat();
        this.usedTypes.clear();
        for (TrailPoint p2 : this.points) {
            float progress = p2.progress(now);
            float lifeAlpha = DashTrailEffect.lifeAlpha(progress) * globalAlpha;
            if (lifeAlpha <= 0.02f) continue;
            float size = MathHelper.lerp((float)progress, (float)this.startSize.getFloat(), (float)this.endSize.getFloat());
            if ((size *= p2.scale) <= 0.005f) continue;
            Vec3d pos = p2.renderPos(pt);
            int color = ColorUtil.multAlpha(p2.color, lifeAlpha);
            if (((Boolean)this.softGlow.getValue()).booleanValue()) {
                float glowSize = size * (1.85f + 0.35f * (1.0f - progress));
                int glowCol = ColorUtil.multAlpha(ColorUtil.lerpColor(p2.color, ColorUtil.WHITE, 0.15f), lifeAlpha * 0.28f);
                this.drawCircle(stack, provider, BLOOM, pos, cam, camRot, glowSize, glowCol);
            }
            if (((Boolean)this.doubleLayer.getValue()).booleanValue()) {
                int outer = ColorUtil.multAlpha(p2.color, lifeAlpha * 0.55f);
                this.drawCircle(stack, provider, GLOW, pos, cam, camRot, size * 1.15f, outer);
                int core = ColorUtil.multAlpha(ColorUtil.lerpColor(p2.color, ColorUtil.WHITE, 0.35f), lifeAlpha);
                this.drawCircle(stack, provider, CIRCLE, pos, cam, camRot, size * 0.72f, core);
                continue;
            }
            this.drawCircle(stack, provider, GLOW, pos, cam, camRot, size, color);
        }
        for (RenderLayer type : this.usedTypes) {
            provider.draw(type);
        }
        this.usedTypes.clear();
    }

    private void track(PlayerEntity player, long now) {
        Vec3d current = player.getEntityPos();
        Vec3d previous = this.lastPositions.put(player.getId(), current);
        if (previous == null) {
            return;
        }
        Vec3d delta = current.subtract(previous);
        double speedXZ = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
        if (speedXZ < 0.06 || delta.lengthSquared() > 36.0) {
            return;
        }
        float dens = this.density.getFloat();
        int count = MathHelper.clamp((int)((int)Math.ceil(delta.length() / 0.06 * (double)dens)), (int)1, (int)20);
        int life = Math.max(100, Math.round(this.lifetimeMs.getFloat()));
        double spr = (Double)this.spread.getValue();
        double hFrac = (Double)this.height.getValue();
        double bodyH = player.getHeight();
        for (int i = 0; i < count; ++i) {
            float t = count == 1 ? 0.5f : (float)i / (float)count;
            double x = current.x - delta.x * (double)t + (this.random.nextDouble() - 0.5) * spr * 2.0;
            double y = current.y + bodyH * hFrac + (this.random.nextDouble() - 0.5) * spr * 0.8;
            double z = current.z - delta.z * (double)t + (this.random.nextDouble() - 0.5) * spr * 2.0;
            Vec3d motion = delta.multiply(0.02).add((this.random.nextDouble() - 0.5) * 0.01, (this.random.nextDouble() - 0.3) * 0.008, (this.random.nextDouble() - 0.5) * 0.01);
            float scale = 0.85f + this.random.nextFloat() * 0.3f;
            int pointLife = Math.round((float)life * (0.85f + this.random.nextFloat() * 0.3f));
            this.points.add(new TrailPoint(new Vec3d(x, y, z), motion, this.nextColor(), pointLife, scale));
        }
        this.trim();
    }

    private void drawCircle(MatrixStack stack, VertexConsumerProvider.Immediate provider, Identifier texture, Vec3d pos, Vec3d cam, Quaternionf camRot, float diameter, int color) {
        if (diameter <= 0.001f || ColorUtil.getAlpha(color) <= 0) {
            return;
        }
        RenderLayer type = ClientPipelines.WORLD_PARTICLES_GLOW.apply(texture);
        this.usedTypes.add(type);
        VertexConsumer vc = provider.getBuffer(type);
        float half = diameter * 0.5f;
        stack.push();
        stack.translate(pos.x - cam.x, pos.y - cam.y, pos.z - cam.z);
        stack.multiply((Quaternionfc)camRot);
        MatrixStack.Entry pose = stack.peek();
        WorldVertex.textured(vc, pose, -half, -half, 0.0f, 0.0f, 0.0f, color);
        WorldVertex.textured(vc, pose, half, -half, 0.0f, 1.0f, 0.0f, color);
        WorldVertex.textured(vc, pose, half, half, 0.0f, 1.0f, 1.0f, color);
        WorldVertex.textured(vc, pose, -half, half, 0.0f, 0.0f, 1.0f, color);
        WorldVertex.textured(vc, pose, -half, half, 0.0f, 0.0f, 1.0f, color);
        WorldVertex.textured(vc, pose, half, half, 0.0f, 1.0f, 1.0f, color);
        WorldVertex.textured(vc, pose, half, -half, 0.0f, 1.0f, 0.0f, color);
        WorldVertex.textured(vc, pose, -half, -half, 0.0f, 0.0f, 0.0f, color);
        stack.pop();
    }

    private boolean isTarget(PlayerEntity player, MinecraftClient client) {
        if (player == null || !player.isAlive()) {
            return false;
        }
        if (player == client.player) {
            return (Boolean)this.self.getValue();
        }
        double max = (Double)this.maxDistance.getValue();
        if (client.player.squaredDistanceTo((Entity)player) > max * max) {
            return false;
        }
        return FriendUtils.isFriend((Entity)player) ? (Boolean)this.friends.getValue() : (Boolean)this.players.getValue();
    }

    private boolean anyTarget() {
        return (Boolean)this.self.getValue() != false || (Boolean)this.players.getValue() != false || (Boolean)this.friends.getValue() != false;
    }

    private int nextColor() {
        if (this.colorMode.is("Custom")) {
            return this.customColor.getValue().getRGB() | 0xFF000000;
        }
        if (this.colorMode.is("Rainbow")) {
            float hue = (float)(System.currentTimeMillis() % 2000L) / 2000.0f;
            return Color.HSBtoRGB(hue, 0.85f, 1.0f) | 0xFF000000;
        }
        if (this.colorMode.is("Random")) {
            return Color.getHSBColor(this.random.nextFloat(), 0.9f, 1.0f).getRGB() | 0xFF000000;
        }
        float wave = (MathHelper.sin((double)((float)System.currentTimeMillis() / 520.0f)) + 1.0f) * 0.5f;
        return ColorUtil.lerpColor(CLIENT_A, CLIENT_B, wave);
    }

    private void trim() {
        int overflow = this.points.size() - 480;
        if (overflow > 0) {
            this.points.subList(0, overflow).clear();
        }
    }

    private static float lifeAlpha(float progress) {
        float p = MathHelper.clamp((float)progress, (float)0.0f, (float)1.0f);
        if (p < 0.08f) {
            return p / 0.08f;
        }
        if (p > 0.65f) {
            return 1.0f - (p - 0.65f) / 0.35f;
        }
        return 1.0f;
    }

    private static final class TrailPoint {
        private final long born = System.currentTimeMillis();
        private final int lifetime;
        private final int color;
        private final float scale;
        private Vec3d pos;
        private Vec3d prev;
        private Vec3d motion;

        private TrailPoint(Vec3d pos, Vec3d motion, int color, int lifetime, float scale) {
            this.pos = pos;
            this.prev = pos;
            this.motion = motion;
            this.color = color;
            this.lifetime = Math.max(50, lifetime);
            this.scale = scale;
        }

        private void tick() {
            this.prev = this.pos;
            this.motion = this.motion.multiply(0.88);
            this.pos = this.pos.add(this.motion);
        }

        private Vec3d renderPos(float pt) {
            return this.prev.lerp(this.pos, (double)MathHelper.clamp((float)pt, (float)0.0f, (float)1.0f));
        }

        private float progress(long now) {
            return MathHelper.clamp((float)((float)(now - this.born) / (float)this.lifetime), (float)0.0f, (float)1.0f);
        }

        private boolean dead(long now) {
            return this.progress(now) >= 1.0f;
        }
    }
}

